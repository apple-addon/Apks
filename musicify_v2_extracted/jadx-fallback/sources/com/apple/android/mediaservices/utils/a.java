package com.apple.android.mediaservices.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.mediaservices.javanative.utils.SVErrorReporter.SVErrorReporterPtr f37833a;

    /* JADX INFO: renamed from: com.apple.android.mediaservices.utils.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0459a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37834a = null;

        static {
                com.apple.android.mediaservices.utils.a$b[] r0 = com.apple.android.mediaservices.utils.a.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.mediaservices.utils.a.C0459a.f37834a = r0
                com.apple.android.mediaservices.utils.a$b r1 = com.apple.android.mediaservices.utils.a.b.NONE     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.mediaservices.utils.a.C0459a.f37834a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.mediaservices.utils.a$b r1 = com.apple.android.mediaservices.utils.a.b.CRASHLYTICS_ERROR_REPORTER     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.mediaservices.utils.a.C0459a.f37834a     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.mediaservices.utils.a$b r1 = com.apple.android.mediaservices.utils.a.b.CRASHLYTICS_ERROR_REPORTER_NOT_NATIVE     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.apple.android.mediaservices.utils.a.b> {
        private static final /* synthetic */ com.apple.android.mediaservices.utils.a.b[] $VALUES = null;
        public static final com.apple.android.mediaservices.utils.a.b CRASHLYTICS_ERROR_REPORTER = null;
        public static final com.apple.android.mediaservices.utils.a.b CRASHLYTICS_ERROR_REPORTER_NOT_NATIVE = null;
        public static final com.apple.android.mediaservices.utils.a.b NONE = null;
        int type;

        static {
                com.apple.android.mediaservices.utils.a$b r0 = new com.apple.android.mediaservices.utils.a$b
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.mediaservices.utils.a.b.NONE = r0
                com.apple.android.mediaservices.utils.a$b r1 = new com.apple.android.mediaservices.utils.a$b
                java.lang.String r2 = "CRASHLYTICS_ERROR_REPORTER"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.apple.android.mediaservices.utils.a.b.CRASHLYTICS_ERROR_REPORTER = r1
                com.apple.android.mediaservices.utils.a$b r2 = new com.apple.android.mediaservices.utils.a$b
                java.lang.String r3 = "CRASHLYTICS_ERROR_REPORTER_NOT_NATIVE"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.apple.android.mediaservices.utils.a.b.CRASHLYTICS_ERROR_REPORTER_NOT_NATIVE = r2
                com.apple.android.mediaservices.utils.a$b[] r0 = new com.apple.android.mediaservices.utils.a.b[]{r0, r1, r2}
                com.apple.android.mediaservices.utils.a.b.$VALUES = r0
                return
        }

        public b(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.type = r3
                return
        }

        public static com.apple.android.mediaservices.utils.a.b valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.mediaservices.utils.a$b> r0 = com.apple.android.mediaservices.utils.a.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.mediaservices.utils.a$b r1 = (com.apple.android.mediaservices.utils.a.b) r1
                return r1
        }

        public static com.apple.android.mediaservices.utils.a.b[] values() {
                com.apple.android.mediaservices.utils.a$b[] r0 = com.apple.android.mediaservices.utils.a.b.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.mediaservices.utils.a$b[] r0 = (com.apple.android.mediaservices.utils.a.b[]) r0
                return r0
        }
    }

    public static com.apple.android.mediaservices.utils.a a(com.apple.android.mediaservices.utils.a.b r3) {
            com.apple.android.mediaservices.utils.a r0 = new com.apple.android.mediaservices.utils.a
            r0.<init>()
            int[] r1 = com.apple.android.mediaservices.utils.a.C0459a.f37834a
            int r2 = r3.ordinal()
            r1 = r1[r2]
            r2 = 2
            if (r1 == r2) goto L11
            return r0
        L11:
            int r3 = r3.type
            com.apple.android.mediaservices.javanative.utils.SVErrorReporter$SVErrorReporterPtr r3 = com.apple.android.mediaservices.javanative.utils.SVErrorReporterFactory.create(r3)
            r0.f37833a = r3
            return r0
    }
}
