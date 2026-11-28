package vj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends p426uj.AbstractC6315g {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends vj.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final vj.g.a f77905a = null;

        static {
                vj.g$a r0 = new vj.g$a
                r0.<init>()
                vj.g.a.f77905a = r0
                return
        }

        @Override // vj.g
        public final void d(p087dj.b r1) {
                r0 = this;
                return
        }

        @Override // vj.g
        public final void e(Ei.D r1) {
                r0 = this;
                return
        }

        @Override // vj.g
        public final void f(Ei.InterfaceC1078k r1) {
                r0 = this;
                java.lang.String r0 = "descriptor"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }

        @Override // vj.g
        public final java.util.Collection<p426uj.AbstractC6333z> g(Ei.InterfaceC1072e r1) {
                r0 = this;
                java.lang.String r0 = "classDescriptor"
                kotlin.jvm.internal.l.g(r1, r0)
                uj.Y r0 = r1.i()
                java.util.Collection r0 = r0.b()
                java.lang.String r1 = "getSupertypes(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                return r0
        }

        @Override // vj.g
        public final p426uj.AbstractC6333z h(p484xj.f r1) {
                r0 = this;
                java.lang.String r0 = "type"
                kotlin.jvm.internal.l.g(r1, r0)
                uj.z r1 = (p426uj.AbstractC6333z) r1
                return r1
        }
    }

    public g() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p426uj.AbstractC6315g
    public /* bridge */ /* synthetic */ p426uj.AbstractC6333z c(p484xj.f r1) {
            r0 = this;
            uj.z r0 = r0.h(r1)
            return r0
    }

    public abstract void d(p087dj.b r1);

    public abstract void e(Ei.D r1);

    public abstract void f(Ei.InterfaceC1078k r1);

    public abstract java.util.Collection<p426uj.AbstractC6333z> g(Ei.InterfaceC1072e r1);

    public abstract p426uj.AbstractC6333z h(p484xj.f r1);
}
