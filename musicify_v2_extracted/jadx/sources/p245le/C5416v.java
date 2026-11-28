package p245le;

/* JADX INFO: renamed from: le.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5416v implements ComponentCallbacks2C5397b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5400e f64455a;

    public C5416v(C5400e c5400e) {
        this.f64455a = c5400e;
    }

    @Override // p245le.ComponentCallbacks2C5397b.a
    public final void a(boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        C5400e c5400e = this.f64455a;
        c5400e.f64403H.sendMessage(c5400e.f64403H.obtainMessage(1, boolValueOf));
    }
}
