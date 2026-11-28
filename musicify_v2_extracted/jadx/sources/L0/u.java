package L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u implements s, Rf.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11357b;

    public /* synthetic */ u(Object obj, Object obj2) {
        this.f11356a = obj;
        this.f11357b = obj2;
    }

    @Override // L0.s
    public Object a(w wVar, Object obj) {
        return ((p308oi.p) this.f11356a).invoke(wVar, obj);
    }

    @Override // Rf.s
    public /* bridge */ /* synthetic */ Object o() {
        return new Mf.g((Mf.p) ((Rf.p) this.f11356a).o(), (Mf.t) ((Rf.p) this.f11357b).o());
    }
}
