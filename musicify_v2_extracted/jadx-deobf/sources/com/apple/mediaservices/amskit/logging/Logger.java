package com.apple.mediaservices.amskit.logging;

import com.apple.mediaservices.amskit.bindings.AMSCoreLogger;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0002\u000b\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/logging/Logger;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AMSCoreLogger;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AMSCoreLogger;)V", "setLoggingLevel", "", "level", "Lcom/apple/mediaservices/amskit/logging/Logger$Level;", "getLoggingLevel", "Level", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Logger {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AMSCoreLogger internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/logging/Logger$Companion;", "", "<init>", "()V", "get", "Lcom/apple/mediaservices/amskit/logging/Logger;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final Logger get() {
            AMSCoreLogger aMSCoreLogger = AMSCoreLogger.get();
            C19981l.m26524f(aMSCoreLogger, "get(...)");
            return new Logger(aMSCoreLogger, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/logging/Logger$Level;", "", "value", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;", "<init>", "(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;)V", "getValue", "()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;", "Verbose", "Debug", "Info", "Warn", "Error", "Fatal", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Level {
        Verbose(AppleMediaServicesCore.Level.verbose),
        Debug(AppleMediaServicesCore.Level.debug),
        Info(AppleMediaServicesCore.Level.info),
        Warn(AppleMediaServicesCore.Level.warn),
        Error(AppleMediaServicesCore.Level.error),
        Fatal(AppleMediaServicesCore.Level.fatal);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final AppleMediaServicesCore.Level value;

        Level(AppleMediaServicesCore.Level level) {
            this.value = level;
        }

        public static InterfaceC18961a<Level> getEntries() {
            return $ENTRIES;
        }

        public final AppleMediaServicesCore.Level getValue() {
            return this.value;
        }
    }

    public /* synthetic */ Logger(AMSCoreLogger aMSCoreLogger, C19976g c19976g) {
        this(aMSCoreLogger);
    }

    public static final Logger get() {
        return INSTANCE.get();
    }

    public final Level getLoggingLevel() {
        byte loggingLevel = this.internal.getLoggingLevel();
        for (Level level : Level.getEntries()) {
            if (level.getValue().value == loggingLevel) {
                return level;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final void setLoggingLevel(Level level) {
        C19981l.m26525g(level, "level");
        this.internal.setLoggingLevel(level.getValue().value);
    }

    private Logger(AMSCoreLogger aMSCoreLogger) {
        this.internal = aMSCoreLogger;
    }
}
