package S1;

/* JADX INFO: renamed from: S1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2117l implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f19058a;

    public C2117l(L l) {
        this.f19058a = l;
    }

    @Override // p506z0.Q
    public final void dispose() {
        L l = this.f19058a;
        l.d();
        Jc.a.e(l, null);
        l.f18999M.removeViewImmediate(l);
    }
}
