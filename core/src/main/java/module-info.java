import com.garciat.typeclasses.processor.WitnessResolutionChecker;

import javax.annotation.processing.Processor;

module com.garciat.typeclasses.core {
    requires jdk.compiler;

    exports com.garciat.typeclasses;
    exports com.garciat.typeclasses.api;
    exports com.garciat.typeclasses.api.hkt;

    provides Processor with WitnessResolutionChecker;
}
