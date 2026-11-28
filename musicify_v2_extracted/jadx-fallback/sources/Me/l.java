package Me;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends Me.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Me.m f12469b;

    public l(Me.m r1) {
            r0 = this;
            r0.f12469b = r1
            r0.<init>()
            return
    }

    @Override // Me.e
    public final void b() {
            r4 = this;
            Me.m r4 = r4.f12469b
            Me.n r4 = r4.f12470a
            Me.d r0 = r4.f12473b
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "unlinkToDeath"
            r0.c(r3, r2)
            Lf.b r0 = r4.f12483m
            android.os.IBinder r0 = r0.asBinder()
            Me.f r2 = r4.f12481j
            r0.unlinkToDeath(r2, r1)
            r0 = 0
            r4.f12483m = r0
            r4.f12478g = r1
            return
    }
}
