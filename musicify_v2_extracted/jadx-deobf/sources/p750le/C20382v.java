package p750le;

/* JADX INFO: renamed from: le.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20382v implements ComponentCallbacks2C20354b.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20360e f66099a;

    public C20382v(C20360e c20360e) {
        this.f66099a = c20360e;
    }

    @Override // p750le.ComponentCallbacks2C20354b.a
    /* JADX INFO: renamed from: a */
    public final void mo26421a(boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        C20360e c20360e = this.f66099a;
        c20360e.f66046H.sendMessage(c20360e.f66046H.obtainMessage(1, boolValueOf));
    }
}
