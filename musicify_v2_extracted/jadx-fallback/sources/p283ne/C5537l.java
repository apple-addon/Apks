package p283ne;

/* JADX INFO: renamed from: ne.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5537l {

    /* JADX INFO: renamed from: ne.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f66032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Object f66033b;

        public /* synthetic */ a(java.lang.Object r1) {
                r0 = this;
                r0.<init>()
                r0.f66033b = r1
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r0.f66032a = r1
                return
        }

        public final void a(java.lang.Object r4, java.lang.String r5) {
                r3 = this;
                int r0 = r5.length()
                java.lang.String r4 = java.lang.String.valueOf(r4)
                int r1 = r4.length()
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                int r0 = r0 + 1
                int r0 = r0 + r1
                r2.<init>(r0)
                java.lang.String r0 = "="
                java.lang.String r4 = F9.k.c(r2, r5, r0, r4)
                java.util.ArrayList r3 = r3.f66032a
                r3.add(r4)
                return
        }

        public final java.lang.String toString() {
                r4 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r1 = 100
                r0.<init>(r1)
                java.lang.Object r1 = r4.f66033b
                java.lang.Class r1 = r1.getClass()
                java.lang.String r1 = r1.getSimpleName()
                r0.append(r1)
                r1 = 123(0x7b, float:1.72E-43)
                r0.append(r1)
                java.util.ArrayList r4 = r4.f66032a
                int r1 = r4.size()
                r2 = 0
            L20:
                if (r2 >= r1) goto L37
                java.lang.Object r3 = r4.get(r2)
                java.lang.String r3 = (java.lang.String) r3
                r0.append(r3)
                int r3 = r1 + (-1)
                if (r2 >= r3) goto L34
                java.lang.String r3 = ", "
                r0.append(r3)
            L34:
                int r2 = r2 + 1
                goto L20
            L37:
                r4 = 125(0x7d, float:1.75E-43)
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                return r4
        }
    }

    public static boolean a(java.lang.Object r2, java.lang.Object r3) {
            r0 = 1
            if (r2 == r3) goto Le
            r1 = 0
            if (r2 == 0) goto Ld
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto Ld
            return r0
        Ld:
            return r1
        Le:
            return r0
    }
}
