package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K4.g.j f10644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f10645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f10646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p067d.b f10647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K4.g.i f10648e;

    public v(K4.g.i r1, K4.g.j r2, java.lang.String r3, android.os.Bundle r4, p067d.b r5) {
            r0 = this;
            r0.<init>()
            r0.f10648e = r1
            r0.f10644a = r2
            r0.f10645b = r3
            r0.f10646c = r4
            r0.f10647d = r5
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            K4.g$j r0 = r5.f10644a
            android.os.Messenger r0 = r0.f10603a
            android.os.IBinder r0 = r0.getBinder()
            K4.g$i r1 = r5.f10648e
            K4.g r2 = r1.f10602a
            F.a<android.os.IBinder, K4.g$c> r2 = r2.f10569e
            java.lang.Object r0 = r2.get(r0)
            K4.g$c r0 = (K4.g.c) r0
            android.os.Bundle r2 = r5.f10646c
            java.lang.String r3 = r5.f10645b
            if (r0 != 0) goto L34
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "sendCustomAction for callback that isn't registered action="
            r5.<init>(r0)
            r5.append(r3)
            java.lang.String r0 = ", extras="
            r5.append(r0)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            C3.C1005x.g(r5)
            return
        L34:
            K4.g r1 = r1.f10602a
            r1.getClass()
            K4.j r4 = new K4.j
            d.b r5 = r5.f10647d
            r4.<init>(r3, r5)
            r1.f10570f = r0
            if (r2 != 0) goto L47
            android.os.Bundle r5 = android.os.Bundle.EMPTY
            goto L48
        L47:
            r5 = r2
        L48:
            r1.b(r3, r5, r4)
            r5 = 0
            r1.f10570f = r5
            boolean r5 = r4.b()
            if (r5 == 0) goto L55
            return
        L55:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onCustomAction must call detach() or sendResult() or sendError() before returning for action="
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r1 = " extras="
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
    }
}
