// JEP 511 — Module Import Declarations (Java 25 preview)
// import module java.base;  // <-- uncomment when running on Java 25+
// The above brings in ALL public types from java.base module.

package edge;

import java.util.*;
import java.util.stream.*;

/**
 * Tests that rules scanning imports via safeReferenceAsString
 * still work correctly when module imports are present.
 *
 * Rules affected:
 * - TestCaseWithoutTests (antipattern) — scans for JUnit imports
 * - TestClassShouldBePackagePrivate (antipattern) — scans for JUnit imports
 * - UnnecessaryImports (antipattern) — scans all imports
 * - BadRandomUtil (security) — scans for Apache Commons imports
 * - BadSingleArgRequestMappingSpring (security) — scans for Spring imports
 * - HttpSecurityURLPatternShouldBeInOrder (security) — scans for Spring imports
 * - PersistenceEntityUsedAsArgument (security) — scans for Spring imports
 * - SAMLConfigAllowsComments (security) — scans for SAML imports
 * - UnmarkedJunitTestMethods (bugrisk) — scans for JUnit/TestNG imports
 * - WrongArgumentOrderInAssertion (style) — scans for JUnit/AssertJ imports
 * - WrongThreadForSwingMethodCall (bugrisk) — scans for Swing imports
 */
public class ModuleImportEdgeCases {

    // When module imports are used, explicit imports may be absent.
    // Rules that check `import.safeReferenceAsString?.startsWith("org.junit")`
    // would find NO matching imports, causing false negatives.
    //
    // This is acceptable: module imports don't import org.junit types.
    // Framework-specific types still need explicit imports.

    // Placeholder — real test requires Java 25 --enable-preview
    public static void main(String[] args) {
        List<String> items = List.of("a", "b", "c");
        items.stream().map(String::toUpperCase).forEach(System.out::println);
    }
}
