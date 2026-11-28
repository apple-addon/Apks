package X2;

/* JADX INFO: renamed from: X2.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2702d extends s.b {

    /* JADX INFO: renamed from: X2.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC2702d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p254m3.d f25507a;

        public a(p254m3.d dVar) {
            this.f25507a = dVar;
        }

        public final String toString() {
            return "BackgroundModifier(colorProvider=" + this.f25507a + ')';
        }
    }

    /* JADX INFO: renamed from: X2.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC2702d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final E f25508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C2704f f25510c;

        public b(E e10, int i10, C2704f c2704f) {
            this.f25508a = e10;
            this.f25509b = i10;
            this.f25510c = c2704f;
        }

        public final String toString() {
            return "BackgroundModifier(colorFilter=" + this.f25510c + ", imageProvider=" + this.f25508a + ", contentScale=" + ((Object) p135g3.m.a(this.f25509b)) + ", alpha=null)";
        }
    }
}
