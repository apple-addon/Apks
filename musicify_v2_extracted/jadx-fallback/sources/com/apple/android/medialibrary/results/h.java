package com.apple.android.medialibrary.results;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.medialibrary.results.h.a f37822a;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.medialibrary.results.h.a> {
        private static final /* synthetic */ com.apple.android.medialibrary.results.h.a[] $VALUES = null;
        public static final com.apple.android.medialibrary.results.h.a InitialLoadContainersFailed = null;
        public static final com.apple.android.medialibrary.results.h.a InitialLoadItemsFailed = null;
        public static final com.apple.android.medialibrary.results.h.a InitialLoadLikesFailed = null;
        public static final com.apple.android.medialibrary.results.h.a InitialLoadLyricsFailed = null;
        public static final com.apple.android.medialibrary.results.h.a NoReason = null;
        public static final com.apple.android.medialibrary.results.h.a ResourcesFailed = null;
        public static final com.apple.android.medialibrary.results.h.a ValidationFailed = null;
        int failedReason;

        static {
                com.apple.android.medialibrary.results.h$a r0 = new com.apple.android.medialibrary.results.h$a
                java.lang.String r1 = "NoReason"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.medialibrary.results.h.a.NoReason = r0
                com.apple.android.medialibrary.results.h$a r1 = new com.apple.android.medialibrary.results.h$a
                java.lang.String r2 = "InitialLoadItemsFailed"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.apple.android.medialibrary.results.h.a.InitialLoadItemsFailed = r1
                com.apple.android.medialibrary.results.h$a r2 = new com.apple.android.medialibrary.results.h$a
                java.lang.String r3 = "InitialLoadContainersFailed"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.apple.android.medialibrary.results.h.a.InitialLoadContainersFailed = r2
                com.apple.android.medialibrary.results.h$a r3 = new com.apple.android.medialibrary.results.h$a
                java.lang.String r4 = "InitialLoadLyricsFailed"
                r5 = 3
                r3.<init>(r4, r5, r5)
                com.apple.android.medialibrary.results.h.a.InitialLoadLyricsFailed = r3
                com.apple.android.medialibrary.results.h$a r4 = new com.apple.android.medialibrary.results.h$a
                java.lang.String r5 = "InitialLoadLikesFailed"
                r6 = 4
                r4.<init>(r5, r6, r6)
                com.apple.android.medialibrary.results.h.a.InitialLoadLikesFailed = r4
                com.apple.android.medialibrary.results.h$a r5 = new com.apple.android.medialibrary.results.h$a
                java.lang.String r6 = "ValidationFailed"
                r7 = 5
                r5.<init>(r6, r7, r7)
                com.apple.android.medialibrary.results.h.a.ValidationFailed = r5
                com.apple.android.medialibrary.results.h$a r6 = new com.apple.android.medialibrary.results.h$a
                java.lang.String r7 = "ResourcesFailed"
                r8 = 6
                r6.<init>(r7, r8, r8)
                com.apple.android.medialibrary.results.h.a.ResourcesFailed = r6
                com.apple.android.medialibrary.results.h$a[] r0 = new com.apple.android.medialibrary.results.h.a[]{r0, r1, r2, r3, r4, r5, r6}
                com.apple.android.medialibrary.results.h.a.$VALUES = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.failedReason = r3
                return
        }

        public static com.apple.android.medialibrary.results.h.a a(int r5) {
                com.apple.android.medialibrary.results.h$a[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L12
                r3 = r0[r2]
                int r4 = r3.failedReason
                if (r4 != r5) goto Lf
                return r3
            Lf:
                int r2 = r2 + 1
                goto L6
            L12:
                com.apple.android.medialibrary.results.h$a r5 = com.apple.android.medialibrary.results.h.a.NoReason
                return r5
        }

        public static com.apple.android.medialibrary.results.h.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.medialibrary.results.h$a> r0 = com.apple.android.medialibrary.results.h.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.medialibrary.results.h$a r1 = (com.apple.android.medialibrary.results.h.a) r1
                return r1
        }

        public static com.apple.android.medialibrary.results.h.a[] values() {
                com.apple.android.medialibrary.results.h$a[] r0 = com.apple.android.medialibrary.results.h.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.medialibrary.results.h$a[] r0 = (com.apple.android.medialibrary.results.h.a[]) r0
                return r0
        }
    }

    public h(com.apple.android.medialibrary.results.h.a r1) {
            r0 = this;
            r0.<init>()
            r0.f37822a = r1
            return
    }
}
