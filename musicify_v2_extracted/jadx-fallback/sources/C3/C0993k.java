package C3;

/* JADX INFO: renamed from: C3.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0993k implements Dh.g, C3.C1004w.a, W0.i, com.airbnb.epoxy.g0, p468x2.InterfaceC6773q, Dh.e {
    public static int a(int r0, int r1, int r2) {
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            int r0 = r0 + r1
            int r0 = r0 + r2
            return r0
    }

    public static java.lang.String b(p506z0.InterfaceC6988n r0, int r1, int r2, p506z0.InterfaceC6988n r3) {
            r0.P(r1)
            java.lang.String r1 = O1.q.s(r3, r2)
            r0.J()
            return r1
    }

    public static p413u3.d c(androidx.lifecycle.e0.c r0, java.lang.String r1, androidx.lifecycle.f0 r2, androidx.lifecycle.e0.c r3, p374s3.a r4) {
            kotlin.jvm.internal.l.g(r0, r1)
            u3.d r0 = new u3.d
            r0.<init>(r2, r3, r4)
            return r0
    }

    public static void e() {
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            r0.fillInStackTrace()
            return
    }

    public static void g(java.lang.String r1, java.lang.String r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = r0.toString()
            C3.C1005x.g(r1)
            return
    }

    public static void i(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = r0.toString()
            com.google.android.exoplayer2.util.Log.w(r3, r1)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController.a(r1)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            if (r1 == 0) goto L10
            int r0 = r1.getItemCount()
            r1.release()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L10:
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.k1 r1 = (com.apple.android.music.C3614k1) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController.k(r1, r2)
            return
    }

    @Override // p468x2.InterfaceC6773q
    public p468x2.V f(android.view.View r4, p468x2.V r5) {
            r3 = this;
            java.util.ArrayList r3 = com.apple.android.music.shows.ShowsFragment.f50007f
            android.content.res.Resources r3 = r4.getResources()
            r0 = 2131034119(0x7f050007, float:1.7678747E38)
            boolean r3 = r3.getBoolean(r0)
            if (r3 == 0) goto L24
            int r3 = r5.b()
            int r0 = r5.d()
            int r1 = r5.c()
            r2 = 0
            x2.V r3 = r5.f(r3, r0, r1, r2)
            p468x2.E.g(r4, r3)
            return r5
        L24:
            p468x2.E.g(r4, r5)
            return r5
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
            r2 = 4569365567241691235(0x3f69a5c61c57a063, double:0.0031308049535603718)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L28
            r2 = 4601177619296856747(0x3fdaaaaaaaaaaaab, double:0.4166666666666667)
            double r0 = java.lang.Math.pow(r0, r2)
            r2 = 4587673935106099715(0x3faab1232f514a03, double:0.05213270142180095)
            double r0 = r0 - r2
            r2 = 4606712849170623328(0x3fee54edcd0aeb60, double:0.9478672985781991)
        L26:
            double r0 = r0 / r2
            goto L2e
        L28:
            r2 = 4590241633823995264(0x3fb3d0722149b580, double:0.07739938080495357)
            goto L26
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
