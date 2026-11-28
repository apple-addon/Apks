package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K4.g.j f10639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f10640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f10641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p067d.b f10642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K4.g.i f10643e;

    public u(K4.g.i r1, K4.g.j r2, java.lang.String r3, android.os.Bundle r4, p067d.b r5) {
            r0 = this;
            r0.<init>()
            r0.f10643e = r1
            r0.f10639a = r2
            r0.f10640b = r3
            r0.f10641c = r4
            r0.f10642d = r5
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            K4.g$j r0 = r5.f10639a
            android.os.Messenger r0 = r0.f10603a
            android.os.IBinder r0 = r0.getBinder()
            K4.g$i r1 = r5.f10643e
            K4.g r2 = r1.f10602a
            F.a<android.os.IBinder, K4.g$c> r2 = r2.f10569e
            java.lang.Object r0 = r2.get(r0)
            K4.g$c r0 = (K4.g.c) r0
            java.lang.String r2 = r5.f10640b
            if (r0 != 0) goto L1e
            java.lang.String r5 = "search for callback that isn't registered query="
            C3.C0993k.g(r5, r2)
            return
        L1e:
            K4.g r1 = r1.f10602a
            r1.getClass()
            K4.i r3 = new K4.i
            d.b r4 = r5.f10642d
            r3.<init>(r2, r4)
            r1.f10570f = r0
            android.os.Bundle r5 = r5.f10641c
            r1.g(r2, r5, r3)
            r5 = 0
            r1.f10570f = r5
            boolean r5 = r3.b()
            if (r5 == 0) goto L3b
            return
        L3b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "onSearch must call detach() or sendResult() before returning for query="
            java.lang.String r0 = A.b.e(r0, r2)
            r5.<init>(r0)
            throw r5
    }
}
