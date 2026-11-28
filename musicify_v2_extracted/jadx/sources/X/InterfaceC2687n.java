package X;

/* JADX INFO: renamed from: X.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2687n {

    /* JADX INFO: renamed from: X.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC2687n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f25326a;

        public a(float f10) {
            this.f25326a = f10;
        }

        @Override // X.InterfaceC2687n
        public final int a(W.W w, int i10) {
            return w.x0(this.f25326a);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            return O1.f.e(this.f25326a, ((a) obj).f25326a);
        }

        public final int hashCode() {
            return Float.hashCode(this.f25326a);
        }
    }

    int a(W.W w, int i10);
}
