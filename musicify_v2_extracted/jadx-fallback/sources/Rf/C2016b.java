package Rf;

/* JADX INFO: renamed from: Rf.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2016b extends Rf.C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Rf.ServiceConnectionC2017c f18256b;

    public C2016b(Rf.ServiceConnectionC2017c r1) {
            r0 = this;
            r0.f18256b = r1
            r0.<init>()
            return
    }

    @Override // Rf.C
    public final void b() {
            r4 = this;
            Rf.c r4 = r4.f18256b
            Rf.d r4 = r4.f18257a
            Rf.B r0 = r4.f18260b
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "unlinkToDeath"
            r0.b(r3, r2)
            Rf.y r0 = r4.f18271n
            android.os.IBinder r0 = r0.asBinder()
            Rf.D r2 = r4.f18269k
            r0.unlinkToDeath(r2, r1)
            r0 = 0
            r4.f18271n = r0
            r4.f18265g = r1
            return
    }
}
