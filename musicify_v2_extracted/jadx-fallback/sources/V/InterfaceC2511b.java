package V;

/* JADX INFO: renamed from: V.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2511b {

    /* JADX INFO: renamed from: V.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements V.InterfaceC2511b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23113a;

        public a(int r1) {
                r0 = this;
                r0.<init>()
                r0.f23113a = r1
                if (r1 <= 0) goto L9
                r0 = 1
                goto La
            L9:
                r0 = 0
            La:
                if (r0 != 0) goto L11
                java.lang.String r0 = "Provided count should be larger than zero"
                R.d.a(r0)
            L11:
                return
        }

        @Override // V.InterfaceC2511b
        public final java.util.ArrayList a(int r5, int r6) {
                r4 = this;
                int r4 = r4.f23113a
                int r0 = r4 + (-1)
                int r0 = r0 * r6
                int r5 = r5 - r0
                int r6 = r5 / r4
                int r5 = r5 % r4
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>(r4)
                r1 = 0
                r2 = r1
            L10:
                if (r2 >= r4) goto L22
                if (r2 >= r5) goto L16
                r3 = 1
                goto L17
            L16:
                r3 = r1
            L17:
                int r3 = r3 + r6
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r0.add(r3)
                int r2 = r2 + 1
                goto L10
            L22:
                return r0
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof V.InterfaceC2511b.a
                if (r0 == 0) goto Le
                V.b$a r2 = (V.InterfaceC2511b.a) r2
                int r2 = r2.f23113a
                int r1 = r1.f23113a
                if (r1 != r2) goto Le
                r1 = 1
                return r1
            Le:
                r1 = 0
                return r1
        }

        public final int hashCode() {
                r0 = this;
                int r0 = r0.f23113a
                int r0 = -r0
                return r0
        }
    }

    java.util.ArrayList a(int r1, int r2);
}
