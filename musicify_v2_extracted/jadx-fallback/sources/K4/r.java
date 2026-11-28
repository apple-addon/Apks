package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K4.g.j f10628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f10629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p067d.b f10630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K4.g.i f10631d;

    public r(K4.g.i r1, K4.g.j r2, java.lang.String r3, p067d.b r4) {
            r0 = this;
            r0.<init>()
            r0.f10631d = r1
            r0.f10628a = r2
            r0.f10629b = r3
            r0.f10630c = r4
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            K4.g$j r0 = r4.f10628a
            android.os.Messenger r0 = r0.f10603a
            android.os.IBinder r0 = r0.getBinder()
            K4.g$i r1 = r4.f10631d
            K4.g r2 = r1.f10602a
            F.a<android.os.IBinder, K4.g$c> r2 = r2.f10569e
            java.lang.Object r0 = r2.get(r0)
            K4.g$c r0 = (K4.g.c) r0
            java.lang.String r2 = r4.f10629b
            if (r0 != 0) goto L1e
            java.lang.String r4 = "getMediaItem for callback that isn't registered id="
            C3.C0993k.g(r4, r2)
            return
        L1e:
            K4.g r1 = r1.f10602a
            r1.getClass()
            K4.h r3 = new K4.h
            d.b r4 = r4.f10630c
            r3.<init>(r2, r4)
            r1.f10570f = r0
            r1.f(r2, r3)
            r4 = 0
            r1.f10570f = r4
            boolean r4 = r3.b()
            if (r4 == 0) goto L39
            return
        L39:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "onLoadItem must call detach() or sendResult() before returning for id="
            java.lang.String r0 = A.b.e(r0, r2)
            r4.<init>(r0)
            throw r4
    }
}
