package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8309c;

    public /* synthetic */ V2(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f8307a = r2
            r0.f8308b = r1
            r0.f8309c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            java.lang.Object r0 = r6.f8309c
            java.lang.Object r1 = r6.f8308b
            int r6 = r6.f8307a
            switch(r6) {
                case 0: goto L45;
                default: goto L9;
            }
        L9:
            K3.x$b r1 = (K3.C1620x.b) r1
            K3.y r6 = r1.f10463d
            if (r6 != 0) goto L10
            goto L44
        L10:
            K3.x$a r6 = r1.f10461b
            K3.E$b r6 = (K3.E.b) r6
            K3.E r6 = r6.f10155a
            K3.c r6 = r6.f10147i
            if (r6 == 0) goto L44
            android.media.AudioDeviceInfo r0 = (android.media.AudioDeviceInfo) r0
            android.media.AudioDeviceInfo r1 = r6.f10334i
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L25
            goto L44
        L25:
            r6.f10334i = r0
            z3.f r1 = r6.f10335j
            Uf.l0 r2 = r6.a()
            Uf.l0 r3 = K3.C1598a.f10312e
            android.content.IntentFilter r3 = new android.content.IntentFilter
            java.lang.String r4 = "android.media.action.HDMI_AUDIO_PLUG"
            r3.<init>(r4)
            android.content.Context r4 = r6.f10326a
            r5 = 0
            android.content.Intent r3 = r4.registerReceiver(r5, r3)
            K3.a r0 = K3.C1598a.b(r4, r3, r1, r0, r2)
            r6.b(r0)
        L44:
            return
        L45:
            J4.a3 r1 = (J4.C1373a3) r1
            J4.n4 r0 = (J4.n4) r0
            K4.C r6 = r1.E(r0)
            K4.A r2 = r1.l
            r2.b(r6)
            z3.F$a r6 = r0.L()
            r2 = 17
            boolean r6 = r6.a(r2)
            if (r6 == 0) goto L63
            z3.M r6 = r0.getCurrentTimeline()
            goto L65
        L63:
            z3.M$a r6 = p509z3.M.f86495a
        L65:
            J4.a3$d r0 = r1.f8391h
            r0.v(r6)
            return
    }
}
