package p426uj;

/* JADX INFO: renamed from: uj.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6314f extends p426uj.AbstractC6319k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.i<p426uj.AbstractC6314f.a> f77047b;

    /* JADX INFO: renamed from: uj.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Collection<p426uj.AbstractC6333z> f77048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.List<? extends p426uj.AbstractC6333z> f77049b;

        public a(java.util.Collection<? extends p426uj.AbstractC6333z> r2) {
                r1 = this;
                java.lang.String r0 = "allSupertypes"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f77048a = r2
                wj.i r2 = wj.l.f82364d
                java.util.List r2 = Bd.c.l(r2)
                r1.f77049b = r2
                return
        }
    }

    public AbstractC6314f(p408tj.l r4) {
            r3 = this;
            java.lang.String r0 = "storageManager"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>()
            Bi.q r0 = new Bi.q
            r1 = 2
            r0.<init>(r3, r1)
            Vi.y r1 = new Vi.y
            r2 = 1
            r1.<init>(r3, r2)
            tj.e r4 = r4.a(r0, r1)
            r3.f77047b = r4
            return
    }

    @Override // p426uj.Y
    public final /* bridge */ /* synthetic */ java.util.Collection b() {
            r0 = this;
            java.util.List r0 = r0.l()
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }

    public abstract java.util.Collection<p426uj.AbstractC6333z> g();

    public p426uj.AbstractC6333z h() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.util.Collection<p426uj.AbstractC6333z> i(boolean r1) {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    public abstract Ei.e0 k();

    public final java.util.List<p426uj.AbstractC6333z> l() {
            r0 = this;
            tj.i<uj.f$a> r0 = r0.f77047b
            java.lang.Object r0 = r0.invoke()
            uj.f$a r0 = (p426uj.AbstractC6314f.a) r0
            java.util.List<? extends uj.z> r0 = r0.f77049b
            return r0
    }

    public java.util.List<p426uj.AbstractC6333z> m(java.util.List<p426uj.AbstractC6333z> r1) {
            r0 = this;
            return r1
    }

    public void n(p426uj.AbstractC6333z r1) {
            r0 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }
}
