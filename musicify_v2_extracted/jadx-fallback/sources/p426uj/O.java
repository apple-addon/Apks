package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O extends p426uj.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ei.g0 f77012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f77013b;

    public O(Ei.g0 r2) {
            r1 = this;
            java.lang.String r0 = "typeParameter"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f77012a = r2
            ai.m r2 = p020ai.m.PUBLICATION
            uj.N r0 = new uj.N
            r0.<init>(r1)
            ai.k r2 = p020ai.l.a(r2, r0)
            r1.f77013b = r2
            return
    }

    @Override // p426uj.d0
    public final p426uj.d0 a(vj.g r2) {
            r1 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r2, r0)
            return r1
    }

    @Override // p426uj.d0
    public final boolean b() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p426uj.d0
    public final p426uj.p0 c() {
            r0 = this;
            uj.p0 r0 = p426uj.p0.OUT_VARIANCE
            return r0
    }

    @Override // p426uj.d0
    public final p426uj.AbstractC6333z getType() {
            r0 = this;
            java.lang.Object r0 = r0.f77013b
            java.lang.Object r0 = r0.getValue()
            uj.z r0 = (p426uj.AbstractC6333z) r0
            return r0
    }
}
