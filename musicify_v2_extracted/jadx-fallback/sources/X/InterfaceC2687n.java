package X;

/* JADX INFO: renamed from: X.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2687n {

    /* JADX INFO: renamed from: X.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements X.InterfaceC2687n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f25326a;

        public a(float r1) {
                r0 = this;
                r0.<init>()
                r0.f25326a = r1
                return
        }

        @Override // X.InterfaceC2687n
        public final int a(W.W r1, int r2) {
                r0 = this;
                float r0 = r0.f25326a
                int r0 = r1.x0(r0)
                return r0
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L4
                r1 = 1
                return r1
            L4:
                boolean r0 = r2 instanceof X.InterfaceC2687n.a
                if (r0 != 0) goto La
                r1 = 0
                return r1
            La:
                X.n$a r2 = (X.InterfaceC2687n.a) r2
                float r2 = r2.f25326a
                float r1 = r1.f25326a
                boolean r1 = O1.f.e(r1, r2)
                return r1
        }

        public final int hashCode() {
                r0 = this;
                float r0 = r0.f25326a
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }
    }

    int a(W.W r1, int r2);
}
