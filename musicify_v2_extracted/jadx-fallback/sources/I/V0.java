package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6684a;

    public /* synthetic */ V0(int r1) {
            r0 = this;
            r0.f6684a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r2 = r2.f6684a
            switch(r2) {
                case 0: goto L5e;
                case 1: goto L56;
                case 2: goto L43;
                case 3: goto L3e;
                case 4: goto L2a;
                case 5: goto L23;
                case 6: goto L1c;
                default: goto L5;
            }
        L5:
            J4.x r3 = (J4.C1483x) r3
            java.lang.String r2 = "it"
            kotlin.jvm.internal.l.g(r3, r2)
            boolean r2 = r3.isPlaying()
            if (r2 == 0) goto L16
            r3.pause()
            goto L19
        L16:
            r3.play()
        L19:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1c:
            gk.y r3 = (gk.y) r3
            java.lang.Integer r2 = com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTaskKt.a(r3)
            return r2
        L23:
            com.apple.mediaservices.amskit.bindings.HTTPResponse r3 = (com.apple.mediaservices.amskit.bindings.HTTPResponse) r3
            com.apple.mediaservices.amskit.network.HTTPResponse r2 = com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask.a(r3)
            return r2
        L2a:
            O1.h r3 = (O1.h) r3
            long r0 = r3.f14399a
            float r2 = O1.h.c(r0)
            long r0 = r3.f14399a
            float r3 = O1.h.b(r0)
            float r3 = r3 * r2
            java.lang.Float r2 = java.lang.Float.valueOf(r3)
            return r2
        L3e:
            m1.y0$a r3 = (m1.y0.a) r3
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L43:
            V0.M r3 = (V0.M) r3
            java.lang.String r2 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r3, r2)
            r2 = 1066024305(0x3f8a3d71, float:1.08)
            r3.r0(r2)
            r3.f1(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L56:
            java.lang.Float r3 = (java.lang.Float) r3
            r3.floatValue()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L5e:
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r2 = r3.intValue()
            I.o r3 = new I.o
            float r2 = (float) r2
            r3.<init>(r2)
            return r3
    }
}
