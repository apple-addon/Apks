package com.apple.mediaservices.amskit.logging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0002\u000b\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/logging/Logger;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AMSCoreLogger;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AMSCoreLogger;)V", "setLoggingLevel", "", "level", "Lcom/apple/mediaservices/amskit/logging/Logger$Level;", "getLoggingLevel", "Level", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Logger {
    public static final com.apple.mediaservices.amskit.logging.Logger.Companion Companion = null;
    private final com.apple.mediaservices.amskit.bindings.AMSCoreLogger internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/logging/Logger$Companion;", "", "<init>", "()V", "get", "Lcom/apple/mediaservices/amskit/logging/Logger;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.mediaservices.amskit.logging.Logger get() {
                r2 = this;
                com.apple.mediaservices.amskit.logging.Logger r2 = new com.apple.mediaservices.amskit.logging.Logger
                com.apple.mediaservices.amskit.bindings.AMSCoreLogger r0 = com.apple.mediaservices.amskit.bindings.AMSCoreLogger.get()
                java.lang.String r1 = "get(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                r1 = 0
                r2.<init>(r0, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/logging/Logger$Level;", "", "value", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;", "<init>", "(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;)V", "getValue", "()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;", "Verbose", "Debug", "Info", "Warn", "Error", "Fatal", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Level extends java.lang.Enum<com.apple.mediaservices.amskit.logging.Logger.Level> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.logging.Logger.Level[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.logging.Logger.Level Debug = null;
        public static final com.apple.mediaservices.amskit.logging.Logger.Level Error = null;
        public static final com.apple.mediaservices.amskit.logging.Logger.Level Fatal = null;
        public static final com.apple.mediaservices.amskit.logging.Logger.Level Info = null;
        public static final com.apple.mediaservices.amskit.logging.Logger.Level Verbose = null;
        public static final com.apple.mediaservices.amskit.logging.Logger.Level Warn = null;
        private final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.logging.Logger.Level[] $values() {
                com.apple.mediaservices.amskit.logging.Logger$Level r0 = com.apple.mediaservices.amskit.logging.Logger.Level.Verbose
                com.apple.mediaservices.amskit.logging.Logger$Level r1 = com.apple.mediaservices.amskit.logging.Logger.Level.Debug
                com.apple.mediaservices.amskit.logging.Logger$Level r2 = com.apple.mediaservices.amskit.logging.Logger.Level.Info
                com.apple.mediaservices.amskit.logging.Logger$Level r3 = com.apple.mediaservices.amskit.logging.Logger.Level.Warn
                com.apple.mediaservices.amskit.logging.Logger$Level r4 = com.apple.mediaservices.amskit.logging.Logger.Level.Error
                com.apple.mediaservices.amskit.logging.Logger$Level r5 = com.apple.mediaservices.amskit.logging.Logger.Level.Fatal
                com.apple.mediaservices.amskit.logging.Logger$Level[] r0 = new com.apple.mediaservices.amskit.logging.Logger.Level[]{r0, r1, r2, r3, r4, r5}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.logging.Logger$Level r0 = new com.apple.mediaservices.amskit.logging.Logger$Level
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.verbose
                java.lang.String r2 = "Verbose"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.logging.Logger.Level.Verbose = r0
                com.apple.mediaservices.amskit.logging.Logger$Level r0 = new com.apple.mediaservices.amskit.logging.Logger$Level
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.debug
                java.lang.String r2 = "Debug"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.logging.Logger.Level.Debug = r0
                com.apple.mediaservices.amskit.logging.Logger$Level r0 = new com.apple.mediaservices.amskit.logging.Logger$Level
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.info
                java.lang.String r2 = "Info"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.logging.Logger.Level.Info = r0
                com.apple.mediaservices.amskit.logging.Logger$Level r0 = new com.apple.mediaservices.amskit.logging.Logger$Level
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.warn
                java.lang.String r2 = "Warn"
                r3 = 3
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.logging.Logger.Level.Warn = r0
                com.apple.mediaservices.amskit.logging.Logger$Level r0 = new com.apple.mediaservices.amskit.logging.Logger$Level
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.error
                java.lang.String r2 = "Error"
                r3 = 4
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.logging.Logger.Level.Error = r0
                com.apple.mediaservices.amskit.logging.Logger$Level r0 = new com.apple.mediaservices.amskit.logging.Logger$Level
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.fatal
                java.lang.String r2 = "Fatal"
                r3 = 5
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.logging.Logger.Level.Fatal = r0
                com.apple.mediaservices.amskit.logging.Logger$Level[] r0 = $values()
                com.apple.mediaservices.amskit.logging.Logger.Level.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.logging.Logger.Level.$ENTRIES = r0
                return
        }

        private Level(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.logging.Logger.Level> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.logging.Logger.Level.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.logging.Logger.Level valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.logging.Logger$Level> r0 = com.apple.mediaservices.amskit.logging.Logger.Level.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.logging.Logger$Level r1 = (com.apple.mediaservices.amskit.logging.Logger.Level) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.logging.Logger.Level[] values() {
                com.apple.mediaservices.amskit.logging.Logger$Level[] r0 = com.apple.mediaservices.amskit.logging.Logger.Level.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.logging.Logger$Level[] r0 = (com.apple.mediaservices.amskit.logging.Logger.Level[]) r0
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level getValue() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r0 = r0.value
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.logging.Logger$Companion r0 = new com.apple.mediaservices.amskit.logging.Logger$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.logging.Logger.Companion = r0
            return
    }

    private Logger(com.apple.mediaservices.amskit.bindings.AMSCoreLogger r1) {
            r0 = this;
            r0.<init>()
            r0.internal = r1
            return
    }

    public /* synthetic */ Logger(com.apple.mediaservices.amskit.bindings.AMSCoreLogger r1, kotlin.jvm.internal.C5263g r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static final com.apple.mediaservices.amskit.logging.Logger get() {
            com.apple.mediaservices.amskit.logging.Logger$Companion r0 = com.apple.mediaservices.amskit.logging.Logger.Companion
            com.apple.mediaservices.amskit.logging.Logger r0 = r0.get()
            return r0
    }

    public final com.apple.mediaservices.amskit.logging.Logger.Level getLoggingLevel() {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.AMSCoreLogger r3 = r3.internal
            byte r3 = r3.getLoggingLevel()
            hi.a r0 = com.apple.mediaservices.amskit.logging.Logger.Level.getEntries()
            java.util.Iterator r0 = r0.iterator()
        Le:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L23
            java.lang.Object r1 = r0.next()
            com.apple.mediaservices.amskit.logging.Logger$Level r1 = (com.apple.mediaservices.amskit.logging.Logger.Level) r1
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r2 = r1.getValue()
            byte r2 = r2.value
            if (r2 != r3) goto Le
            return r1
        L23:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            java.lang.String r0 = "Collection contains no element matching the predicate."
            r3.<init>(r0)
            throw r3
    }

    public final void setLoggingLevel(com.apple.mediaservices.amskit.logging.Logger.Level r2) {
            r1 = this;
            java.lang.String r0 = "level"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.AMSCoreLogger r1 = r1.internal
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r2 = r2.getValue()
            byte r2 = r2.value
            r1.setLoggingLevel(r2)
            return
    }
}
