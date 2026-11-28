package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E0 implements C3.C1004w.a, Pd.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8039b;

    public /* synthetic */ E0(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f8038a = r1
            r0.f8039b = r2
            r0.<init>()
            return
    }

    @Override // Pd.b.a
    public java.lang.Object d() {
            r1 = this;
            java.lang.Object r0 = r1.f8038a
            Nd.l r0 = (Nd.l) r0
            Od.d r0 = r0.f13410c
            java.lang.Object r1 = r1.f8039b
            Hd.l r1 = (Hd.l) r1
            java.lang.Iterable r1 = r0.V(r1)
            return r1
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            z3.F$c r2 = (z3.F.c) r2
            java.lang.Object r0 = r1.f8038a
            J4.m4 r0 = (J4.m4) r0
            java.lang.Object r1 = r1.f8039b
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            z3.M r0 = r0.f8806j
            r2.onTimelineChanged(r0, r1)
            return
    }
}
