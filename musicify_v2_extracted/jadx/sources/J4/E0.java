package J4;

import C3.C1004w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E0 implements C1004w.a, Pd.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8039b;

    public /* synthetic */ E0(Object obj, Object obj2) {
        this.f8038a = obj;
        this.f8039b = obj2;
    }

    @Override // Pd.b.a
    public Object d() {
        return ((Nd.l) this.f8038a).f13410c.V((Hd.l) this.f8039b);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        m4 m4Var = (m4) this.f8038a;
        ((z3.F.c) obj).onTimelineChanged(m4Var.f8806j, ((Integer) this.f8039b).intValue());
    }
}
