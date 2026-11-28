package A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements C3.C1004w.a, W0.i, Dh.e, com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate, Tf.e {
    public static int a(int r0, int r1, int r2, int r3) {
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            int r0 = r0 + r1
            int r0 = r0 + r2
            int r0 = r0 + r3
            return r0
    }

    public static android.os.Bundle b(android.view.View r0) {
            kotlin.jvm.internal.l.d(r0)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            return r0
    }

    public static java.lang.Object c(p506z0.InterfaceC6988n r0, int r1) {
            r0.J()
            r0.P(r1)
            java.lang.Object r0 = r0.A()
            return r0
    }

    public static java.lang.String d(java.lang.String r1, androidx.fragment.app.ComponentCallbacksC2867o r2, java.lang.String r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            r0.append(r3)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static java.lang.String e(java.lang.String r1, java.lang.String r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static void f(int r0, java.util.HashMap r1, java.lang.String r2, int r3, java.lang.String r4) {
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.put(r2, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1.put(r4, r0)
            return
    }

    public static boolean g() {
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            boolean r0 = r0.isLoggedIn()
            return r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            com.apple.android.music.model.SocialProfileFollowResponse r1 = (com.apple.android.music.model.SocialProfileFollowResponse) r1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r3) {
            r2 = this;
            z3.I r3 = (p509z3.I) r3
            r3.getClass()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            int r0 = r3.f86486a
            if (r0 == 0) goto L13
            java.lang.String r1 = p509z3.I.f86483d
            r2.putInt(r1, r0)
        L13:
            int r0 = r3.f86487b
            if (r0 == 0) goto L1c
            java.lang.String r1 = p509z3.I.f86484e
            r2.putInt(r1, r0)
        L1c:
            int r3 = r3.f86488c
            if (r3 == 0) goto L25
            java.lang.String r0 = p509z3.I.f86485f
            r2.putInt(r0, r3)
        L25:
            return r2
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate
    public boolean evaluate(int r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            boolean r0 = com.google.android.exoplayer2.metadata.id3.Id3Decoder.a(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // W0.i
    public double h(double r5) {
            r4 = this;
            r0 = 0
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r4 >= 0) goto L8
            double r0 = -r5
            goto L9
        L8:
            r0 = r5
        L9:
            r2 = 4585990280393462802(0x3fa4b5dcc63f1412, double:0.04045)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L28
            r2 = 4606712849170623328(0x3fee54edcd0aeb60, double:0.9478672985781991)
            double r2 = r2 * r0
            r0 = 4587673935106099715(0x3faab1232f514a03, double:0.05213270142180095)
            double r2 = r2 + r0
            r0 = 4612586738352862003(0x4003333333333333, double:2.4)
            double r0 = java.lang.Math.pow(r2, r0)
            goto L2e
        L28:
            r2 = 4590241633823995264(0x3fb3d0722149b580, double:0.07739938080495357)
            double r0 = r0 * r2
        L2e:
            double r4 = java.lang.Math.copySign(r0, r5)
            return r4
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
