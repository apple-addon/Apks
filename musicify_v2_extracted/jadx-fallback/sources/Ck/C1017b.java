package Ck;

/* JADX INFO: renamed from: Ck.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1017b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2299b;

    /* JADX INFO: renamed from: Ck.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: Ck.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0022a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f2300a = null;

            static {
                    O.D0[] r0 = O.D0.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    O.D0 r1 = O.D0.Vertical     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    O.D0 r1 = O.D0.Horizontal     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    Ck.C1017b.a.C0022a.f2300a = r0
                    return
            }
        }

        public static Ck.C1017b a(O.D0 r2, Ck.C1015a r3, boolean r4) {
                java.lang.String r0 = "orientation"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "padding"
                kotlin.jvm.internal.l.g(r3, r0)
                int[] r0 = Ck.C1017b.a.C0022a.f2300a
                int r2 = r2.ordinal()
                r2 = r0[r2]
                r0 = 1
                if (r2 == r0) goto L28
                r1 = 2
                if (r2 != r1) goto L22
                Ck.b r2 = new Ck.b
                float r1 = r3.f2293a
                float r3 = r3.f2294b
                r2.<init>(r1, r3)
                goto L31
            L22:
                ai.n r2 = new ai.n
                r2.<init>()
                throw r2
            L28:
                Ck.b r2 = new Ck.b
                float r1 = r3.f2295c
                float r3 = r3.f2296d
                r2.<init>(r1, r3)
            L31:
                if (r4 != r0) goto L3d
                Ck.b r3 = new Ck.b
                float r4 = r2.f2299b
                float r2 = r2.f2298a
                r3.<init>(r4, r2)
                return r3
            L3d:
                if (r4 != 0) goto L40
                return r2
            L40:
                ai.n r2 = new ai.n
                r2.<init>()
                throw r2
        }
    }

    static {
            return
    }

    public C1017b(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f2298a = r1
            r0.f2299b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Ck.C1017b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Ck.b r5 = (Ck.C1017b) r5
            float r1 = r5.f2298a
            float r3 = r4.f2298a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r4 = r4.f2299b
            float r5 = r5.f2299b
            int r4 = java.lang.Float.compare(r4, r5)
            if (r4 == 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f2298a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r1.f2299b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CollectionScrollPadding(start="
            r0.<init>(r1)
            float r1 = r2.f2298a
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            float r2 = r2.f2299b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
