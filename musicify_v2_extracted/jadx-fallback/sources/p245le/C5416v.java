package p245le;

/* JADX INFO: renamed from: le.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5416v implements p245le.ComponentCallbacks2C5397b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p245le.C5400e f64455a;

    public C5416v(p245le.C5400e r1) {
            r0 = this;
            r0.<init>()
            r0.f64455a = r1
            return
    }

    @Override // p245le.ComponentCallbacks2C5397b.a
    public final void a(boolean r3) {
            r2 = this;
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            le.e r2 = r2.f64455a
            Ge.f r0 = r2.f64403H
            r1 = 1
            android.os.Message r3 = r0.obtainMessage(r1, r3)
            Ge.f r2 = r2.f64403H
            r2.sendMessage(r3)
            return
    }
}
