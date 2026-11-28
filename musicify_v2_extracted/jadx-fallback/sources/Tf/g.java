package Tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f21489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Tf.g.a.C0226a f21490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Tf.g.a.C0226a f21491c;

        /* JADX INFO: renamed from: Tf.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0226a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public java.lang.Object f21492a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Tf.g.a.C0226a f21493b;
        }

        public a(java.lang.String r2) {
                r1 = this;
                r1.<init>()
                Tf.g$a$a r0 = new Tf.g$a$a
                r0.<init>()
                r1.f21490b = r0
                r1.f21491c = r0
                r1.f21489a = r2
                return
        }

        public final java.lang.String toString() {
                r4 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r1 = 32
                r0.<init>(r1)
                java.lang.String r1 = r4.f21489a
                r0.append(r1)
                r1 = 123(0x7b, float:1.72E-43)
                r0.append(r1)
                Tf.g$a$a r4 = r4.f21490b
                Tf.g$a$a r4 = r4.f21493b
                java.lang.String r1 = ""
            L17:
                if (r4 == 0) goto L44
                java.lang.Object r2 = r4.f21492a
                r0.append(r1)
                if (r2 == 0) goto L3c
                java.lang.Class r1 = r2.getClass()
                boolean r1 = r1.isArray()
                if (r1 == 0) goto L3c
                java.lang.Object[] r1 = new java.lang.Object[]{r2}
                java.lang.String r1 = java.util.Arrays.deepToString(r1)
                int r2 = r1.length()
                r3 = 1
                int r2 = r2 - r3
                r0.append(r1, r3, r2)
                goto L3f
            L3c:
                r0.append(r2)
            L3f:
                Tf.g$a$a r4 = r4.f21493b
                java.lang.String r1 = ", "
                goto L17
            L44:
                r4 = 125(0x7d, float:1.75E-43)
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                return r4
        }
    }

    public static <T> T a(T r0, T r1) {
            if (r0 == 0) goto L3
            return r0
        L3:
            if (r1 == 0) goto L6
            return r1
        L6:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Both parameters are null"
            r0.<init>(r1)
            throw r0
    }
}
