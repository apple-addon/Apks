package D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface A extends p506z0.D1<java.lang.Object> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements D1.A {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f2492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f2493b;

        public a(android.graphics.Typeface r1) {
                r0 = this;
                r0.<init>()
                r0.f2492a = r1
                r1 = 1
                r0.f2493b = r1
                return
        }

        @Override // D1.A
        public final boolean c() {
                r0 = this;
                boolean r0 = r0.f2493b
                return r0
        }

        @Override // p506z0.D1
        public final java.lang.Object getValue() {
                r0 = this;
                java.lang.Object r0 = r0.f2492a
                return r0
        }
    }

    boolean c();
}
