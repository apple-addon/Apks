package Fi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements Fi.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bi.m f4453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p087dj.c f4454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Map<p087dj.f, p190ij.g<?>> f4455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f4456d;

    public k(Bi.m r2, p087dj.c r3, java.util.Map r4) {
            r1 = this;
            java.lang.String r0 = "builtIns"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f4453a = r2
            r1.f4454b = r3
            r1.f4455c = r4
            ai.m r2 = p020ai.m.PUBLICATION
            Fi.j r3 = new Fi.j
            r4 = 0
            r3.<init>(r1, r4)
            ai.k r2 = p020ai.l.a(r2, r3)
            r1.f4456d = r2
            return
    }

    @Override // Fi.b
    public final java.util.Map<p087dj.f, p190ij.g<?>> a() {
            r0 = this;
            java.util.Map<dj.f, ij.g<?>> r0 = r0.f4455c
            return r0
    }

    @Override // Fi.b
    public final p087dj.c c() {
            r0 = this;
            dj.c r0 = r0.f4454b
            return r0
    }

    @Override // Fi.b
    public final p426uj.AbstractC6333z getType() {
            r1 = this;
            java.lang.Object r1 = r1.f4456d
            java.lang.Object r1 = r1.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            uj.z r1 = (p426uj.AbstractC6333z) r1
            return r1
    }

    @Override // Fi.b
    public final Ei.b0 h() {
            r0 = this;
            Ei.b0$a r0 = Ei.b0.f3431a
            return r0
    }
}
