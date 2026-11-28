package Aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class y implements Aj.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<Bi.m, p426uj.AbstractC6333z> f566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f567b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Aj.y {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Aj.y.a f568c = null;

        static {
                Aj.y$a r0 = new Aj.y$a
                Aj.x r1 = Aj.x.f565a
                java.lang.String r2 = "Boolean"
                r0.<init>(r2, r1)
                Aj.y.a.f568c = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Aj.y {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Aj.y.b f569c = null;

        static {
                Aj.y$b r0 = new Aj.y$b
                Aj.z r1 = Aj.z.f571a
                java.lang.String r2 = "Int"
                r0.<init>(r2, r1)
                Aj.y.b.f569c = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Aj.y {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Aj.y.c f570c = null;

        static {
                Aj.y$c r0 = new Aj.y$c
                Aj.A r1 = Aj.A.f496a
                java.lang.String r2 = "Unit"
                r0.<init>(r2, r1)
                Aj.y.c.f570c = r0
                return
        }
    }

    public y(java.lang.String r1, p308oi.l r2) {
            r0 = this;
            r0.<init>()
            r0.f566a = r2
            java.lang.String r2 = "must return "
            java.lang.String r1 = r2.concat(r1)
            r0.f567b = r1
            return
    }

    @Override // Aj.f
    public final java.lang.String a(Pi.e r1) {
            r0 = this;
            java.lang.String r0 = Aj.f.a.a(r0, r1)
            return r0
    }

    @Override // Aj.f
    public final boolean b(Pi.e r2) {
            r1 = this;
            uj.z r0 = r2.f6354g
            oi.l<Bi.m, uj.z> r1 = r1.f566a
            Bi.m r2 = p232kj.d.e(r2)
            java.lang.Object r1 = r1.invoke(r2)
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            return r1
    }

    @Override // Aj.f
    public final java.lang.String getDescription() {
            r0 = this;
            java.lang.String r0 = r0.f567b
            return r0
    }
}
