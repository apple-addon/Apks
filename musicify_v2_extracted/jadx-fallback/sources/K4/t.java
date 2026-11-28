package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K4.g.j f10637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K4.g.i f10638b;

    public t(K4.g.i r1, K4.g.j r2) {
            r0 = this;
            r0.<init>()
            r0.f10638b = r1
            r0.f10637a = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            K4.g$j r0 = r2.f10637a
            android.os.Messenger r0 = r0.f10603a
            android.os.IBinder r0 = r0.getBinder()
            K4.g$i r2 = r2.f10638b
            K4.g r2 = r2.f10602a
            F.a<android.os.IBinder, K4.g$c> r2 = r2.f10569e
            java.lang.Object r2 = r2.remove(r0)
            K4.g$c r2 = (K4.g.c) r2
            if (r2 == 0) goto L1a
            r1 = 0
            r0.unlinkToDeath(r2, r1)
        L1a:
            return
    }
}
