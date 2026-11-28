package Fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class p extends com.apple.android.music.library3.librarypin.q {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Fj.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.Iterator f4501a;

        public a(java.util.Iterator r1) {
                r0 = this;
                r0.<init>()
                r0.f4501a = r1
                return
        }

        @Override // Fj.i
        public final java.util.Iterator<T> iterator() {
                r0 = this;
                java.util.Iterator r0 = r0.f4501a
                return r0
        }
    }

    public static <T> Fj.i<T> t(java.util.Iterator<? extends T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            Fj.p$a r0 = new Fj.p$a
            r0.<init>(r1)
            Fj.i r1 = u(r0)
            return r1
    }

    public static <T> Fj.i<T> u(Fj.i<? extends T> r1) {
            boolean r0 = r1 instanceof Fj.a
            if (r0 == 0) goto L5
            return r1
        L5:
            Fj.a r0 = new Fj.a
            r0.<init>(r1)
            return r0
    }

    public static final Fj.f v(Fj.i r3, p308oi.l r4) {
            boolean r0 = r3 instanceof Fj.x
            if (r0 == 0) goto L10
            Fj.x r3 = (Fj.x) r3
            Fj.f r0 = new Fj.f
            Fj.i<T> r1 = r3.f4521a
            oi.l<T, R> r3 = r3.f4522b
            r0.<init>(r1, r3, r4)
            return r0
        L10:
            Fj.f r0 = new Fj.f
            K.o r1 = new K.o
            r2 = 1
            r1.<init>(r2)
            r0.<init>(r3, r1, r4)
            return r0
    }

    public static <T> Fj.i<T> w(p308oi.a<? extends T> r3) {
            java.lang.String r0 = "nextFunction"
            kotlin.jvm.internal.l.g(r3, r0)
            Fj.g r0 = new Fj.g
            Fj.n r1 = new Fj.n
            r2 = 0
            r1.<init>(r3, r2)
            r0.<init>(r3, r1)
            Fj.i r3 = u(r0)
            return r3
    }

    public static Fj.i x(p308oi.l r3, java.lang.Object r4) {
            java.lang.String r0 = "nextFunction"
            kotlin.jvm.internal.l.g(r3, r0)
            if (r4 != 0) goto La
            Fj.d r3 = Fj.d.f4468a
            return r3
        La:
            Fj.g r0 = new Fj.g
            Fj.m r1 = new Fj.m
            r2 = 0
            r1.<init>(r4, r2)
            r0.<init>(r1, r3)
            return r0
    }
}
