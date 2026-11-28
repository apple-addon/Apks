package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1629c;

    public /* synthetic */ H(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1627a = r2
            r0.f1628b = r1
            r0.f1629c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r9 = this;
            int r0 = r9.f1627a
            switch(r0) {
                case 0: goto L21;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r9.f1628b
            androidx.media3.exoplayer.h$a r0 = (androidx.media3.exoplayer.h.a) r0
            androidx.media3.exoplayer.h r0 = r0.f32020b
            J3.a r0 = r0.f32015h
            java.lang.Object r9 = r9.f1629c
            android.util.Pair r9 = (android.util.Pair) r9
            java.lang.Object r1 = r9.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            java.lang.Object r9 = r9.second
            R3.v$b r9 = (R3.InterfaceC1871v.b) r9
            r0.onDrmSessionReleased(r1, r9)
            return
        L21:
            java.lang.Object r0 = r9.f1628b
            C3.F$c r0 = (C3.F.c) r0
            C3.F r0 = r0.f1625a
            r0.getClass()
            java.lang.Object r9 = r9.f1629c
            android.content.Context r9 = (android.content.Context) r9
            java.lang.String r1 = "connectivity"
            java.lang.Object r1 = r9.getSystemService(r1)
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1
            r2 = 5
            r3 = 0
            if (r1 != 0) goto L3b
            goto L75
        L3b:
            android.net.NetworkInfo r1 = r1.getActiveNetworkInfo()     // Catch: java.lang.SecurityException -> L75
            r3 = 1
            if (r1 == 0) goto L75
            boolean r4 = r1.isConnected()
            if (r4 != 0) goto L49
            goto L75
        L49:
            int r4 = r1.getType()
            r5 = 2
            r6 = 9
            r7 = 6
            r8 = 4
            if (r4 == 0) goto L67
            if (r4 == r3) goto L65
            if (r4 == r8) goto L67
            if (r4 == r2) goto L67
            if (r4 == r7) goto L63
            if (r4 == r6) goto L61
            r3 = 8
            goto L75
        L61:
            r3 = 7
            goto L75
        L63:
            r3 = r2
            goto L75
        L65:
            r3 = r5
            goto L75
        L67:
            int r1 = r1.getSubtype()
            switch(r1) {
                case 1: goto L74;
                case 2: goto L74;
                case 3: goto L72;
                case 4: goto L72;
                case 5: goto L72;
                case 6: goto L72;
                case 7: goto L72;
                case 8: goto L72;
                case 9: goto L72;
                case 10: goto L72;
                case 11: goto L72;
                case 12: goto L72;
                case 13: goto L63;
                case 14: goto L72;
                case 15: goto L72;
                case 16: goto L6e;
                case 17: goto L72;
                case 18: goto L65;
                case 19: goto L6e;
                case 20: goto L70;
                default: goto L6e;
            }
        L6e:
            r3 = r7
            goto L75
        L70:
            r3 = r6
            goto L75
        L72:
            r3 = r8
            goto L75
        L74:
            r3 = 3
        L75:
            int r1 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            if (r1 < r4) goto L9a
            if (r3 != r2) goto L9a
            java.lang.String r1 = "phone"
            java.lang.Object r9 = r9.getSystemService(r1)     // Catch: java.lang.RuntimeException -> L96
            android.telephony.TelephonyManager r9 = (android.telephony.TelephonyManager) r9     // Catch: java.lang.RuntimeException -> L96
            r9.getClass()     // Catch: java.lang.RuntimeException -> L96
            C3.E r1 = new C3.E     // Catch: java.lang.RuntimeException -> L96
            r1.<init>(r0)     // Catch: java.lang.RuntimeException -> L96
            java.util.concurrent.Executor r3 = r0.f1617a     // Catch: java.lang.RuntimeException -> L96
            C3.C.c(r9, r3, r1)     // Catch: java.lang.RuntimeException -> L96
            C3.D.e(r9, r1)     // Catch: java.lang.RuntimeException -> L96
            goto L9d
        L96:
            r0.c(r2)
            goto L9d
        L9a:
            r0.c(r3)
        L9d:
            return
    }
}
