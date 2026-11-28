package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2372b;

    public /* synthetic */ k0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2371a = r2
            r0.f2372b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r7.f2372b
            int r7 = r7.f2371a
            switch(r7) {
                case 0: goto L2b9;
                case 1: goto L2af;
                case 2: goto L2a0;
                case 3: goto L61;
                case 4: goto L57;
                case 5: goto L45;
                case 6: goto L36;
                case 7: goto L25;
                default: goto L9;
            }
        L9:
            o1.L0 r8 = (p291o1.L0) r8
            java.lang.String r7 = "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode"
            kotlin.jvm.internal.l.e(r8, r7)
            x0.j0 r8 = (p466x0.C6741j0) r8
            r8.f82620M = r1
            x0.z r7 = r8.f82619L
            w1.L r2 = (p447w1.L) r2
            r7.invoke(r2)
            o1.E r7 = p291o1.C5571k.g(r8)
            r7.Q()
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            return r7
        L25:
            i1.x r8 = (p173i1.x) r8
            long r0 = Oc.c.m(r8, r0)
            b0.m1 r2 = (p024b0.InterfaceC3024m1) r2
            r2.e(r0)
            r8.a()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L36:
            z0.S r8 = (p506z0.S) r8
            g0.b r2 = (p132g0.C4984b) r2
            M0.t r7 = r2.f58396e
            r7.d()
            g0.g r7 = new g0.g
            r7.<init>(r2)
            return r7
        L45:
            android.net.Uri r8 = (android.net.Uri) r8
            float r7 = com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment.f50041g
            java.lang.String r7 = "uri"
            kotlin.jvm.internal.l.g(r8, r7)
            com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment r2 = (com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment) r2
            r7 = 0
            com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment.h1(r2, r7, r8, r1)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L57:
            U0.c r8 = (U0.c) r8
            oi.a r2 = (p308oi.a) r2
            r2.invoke()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L61:
            java.lang.Integer r8 = (java.lang.Integer) r8
            com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment) r2
            if (r8 != 0) goto L68
            goto L77
        L68:
            int r7 = r8.intValue()
            if (r7 != r1) goto L77
            com.apple.android.music.common.views.Loader r7 = r2.f38792d
            if (r7 == 0) goto L29d
            r7.e(r1)
            goto L29d
        L77:
            if (r8 != 0) goto L7a
            goto Lb6
        L7a:
            int r7 = r8.intValue()
            r3 = 7
            if (r7 != r3) goto Lb6
            com.apple.android.music.common.views.Loader r7 = r2.f38792d
            if (r7 == 0) goto L88
            r7.b()
        L88:
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r7 = r2.f38789a
            if (r7 == 0) goto La3
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r8 = r2.d1()
            com.apple.android.music.model.Playlist r8 = r8.getPlaylistCollectionItemView()
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r2.d1()
            androidx.lifecycle.H r0 = r0.getManageCollabLiveData()
            java.lang.Object r0 = r0.getValue()
            r7.setData(r8, r0)
        La3:
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r7 = r2.d1()
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            java.lang.String r0 = "refresh_pl_metadata"
            r8.putBoolean(r0, r1)
            r7.setResultBundle(r8)
            goto L29d
        Lb6:
            if (r8 != 0) goto Lb9
            goto Ld9
        Lb9:
            int r7 = r8.intValue()
            r3 = 8
            if (r7 != r3) goto Ld9
            com.apple.android.music.common.views.Loader r7 = r2.f38792d
            if (r7 == 0) goto Lc8
            r7.b()
        Lc8:
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r7 = r2.d1()
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r8 = r2.d1()
            boolean r8 = r8.isHost()
            r7.queryPlaylistCollaborators(r8)
            goto L29d
        Ld9:
            if (r8 != 0) goto Ldc
            goto L128
        Ldc:
            int r7 = r8.intValue()
            r3 = 9
            if (r7 != r3) goto L128
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r7 = r2.d1()
            com.apple.android.music.model.Playlist r7 = r7.getPlaylistCollectionItemView()
            java.lang.String r7 = r7.getCollaborationInviteUrl()
            java.lang.String r8 = "qrcode_url"
            android.os.Bundle r7 = F9.g.d(r8, r7)
            r8 = 2132017983(0x7f14033f, float:1.967426E38)
            java.lang.String r8 = r2.getString(r8)
            java.lang.String r0 = "qrcode_title"
            r7.putString(r0, r8)
            r8 = 2132017982(0x7f14033e, float:1.9674258E38)
            java.lang.String r8 = r2.getString(r8)
            java.lang.String r0 = "qrcode_subtitle"
            r7.putString(r0, r8)
            java.lang.String r8 = "qrcode_height"
            r0 = 500(0x1f4, float:7.0E-43)
            r7.putInt(r8, r0)
            com.apple.android.music.common.QRCodeFragment r8 = new com.apple.android.music.common.QRCodeFragment
            r8.<init>()
            r8.setArguments(r7)
            androidx.fragment.app.G r7 = r2.getParentFragmentManager()
            java.lang.String r0 = "QRCOdeFragment"
            r8.show(r7, r0)
            goto L29d
        L128:
            if (r8 != 0) goto L12b
            goto L18e
        L12b:
            int r7 = r8.intValue()
            r3 = 10
            if (r7 != r3) goto L18e
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r7 = r2.d1()
            com.apple.android.music.model.Playlist r7 = r7.getPlaylistCollectionItemView()
            java.lang.String r7 = r7.getCollaborationInviteUrl()
            if (r7 == 0) goto L29d
            android.content.Intent r8 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.SEND"
            r8.<init>(r0)
            java.lang.String r0 = "text/plain"
            r8.setType(r0)
            java.lang.String r0 = "android.intent.extra.TEXT"
            r8.putExtra(r0, r7)
            java.lang.String r0 = "android.intent.extra.SUBJECT"
            java.lang.String r1 = ""
            r8.putExtra(r0, r1)
            java.lang.String r0 = "sms_body"
            r8.putExtra(r0, r7)
            java.lang.String r0 = "label"
            android.content.ClipData r7 = android.content.ClipData.newPlainText(r0, r7)
            r8.setClipData(r7)
            r7 = 2132017990(0x7f140346, float:1.9674274E38)
            java.lang.String r7 = r2.getString(r7)
            android.content.Intent r7 = android.content.Intent.createChooser(r8, r7)
            r0 = 268435456(0x10000000, float:2.524355E-29)
            r7.addFlags(r0)
            android.content.Context r0 = r2.requireContext()
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            android.content.ComponentName r8 = r8.resolveActivity(r0)
            if (r8 == 0) goto L29d
            android.content.Context r8 = r2.requireContext()
            r8.startActivity(r7)
            goto L29d
        L18e:
            r7 = 2132017813(0x7f140295, float:1.9673915E38)
            r3 = 2
            java.lang.String r4 = "b"
            if (r8 != 0) goto L197
            goto L1ea
        L197:
            int r5 = r8.intValue()
            r6 = 4
            if (r5 != r6) goto L1ea
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>(r3)
            com.apple.android.music.commerce.fragments.b$d r0 = new com.apple.android.music.commerce.fragments.b$d
            java.lang.String r7 = r2.getString(r7)
            com.apple.android.music.collection.mediaapi.fragment.V r1 = new com.apple.android.music.collection.mediaapi.fragment.V
            r1.<init>()
            r0.<init>(r7, r1)
            r8.add(r0)
            com.apple.android.music.commerce.fragments.b$d r7 = new com.apple.android.music.commerce.fragments.b$d
            r0 = 2132017992(0x7f140348, float:1.9674278E38)
            java.lang.String r0 = r2.getString(r0)
            com.apple.android.music.collection.mediaapi.fragment.W r1 = new com.apple.android.music.collection.mediaapi.fragment.W
            r1.<init>(r2)
            r7.<init>(r0, r1)
            com.apple.android.music.commerce.fragments.b$c r7 = I6.P.d(r8, r7)
            r0 = 2132018640(0x7f1405d0, float:1.9675592E38)
            java.lang.String r0 = r2.getString(r0)
            r7.f40223a = r0
            r0 = 2132018639(0x7f1405cf, float:1.967559E38)
            java.lang.String r0 = r2.getString(r0)
            r7.f40224b = r0
            r7.f40225c = r8
            com.apple.android.music.commerce.fragments.b r7 = com.apple.android.music.commerce.fragments.C3368b.e1(r7)
            androidx.fragment.app.G r8 = r2.getChildFragmentManager()
            r7.show(r8, r4)
            goto L29d
        L1ea:
            if (r8 != 0) goto L1ed
            goto L23f
        L1ed:
            int r5 = r8.intValue()
            r6 = 6
            if (r5 != r6) goto L23f
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>(r3)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            java.lang.String r7 = r2.getString(r7)
            com.apple.android.music.collection.mediaapi.fragment.V r3 = new com.apple.android.music.collection.mediaapi.fragment.V
            r3.<init>()
            r1.<init>(r7, r3)
            r8.add(r1)
            com.apple.android.music.commerce.fragments.b$d r7 = new com.apple.android.music.commerce.fragments.b$d
            r1 = 2132017991(0x7f140347, float:1.9674276E38)
            java.lang.String r1 = r2.getString(r1)
            com.apple.android.music.collection.mediaapi.fragment.X r3 = new com.apple.android.music.collection.mediaapi.fragment.X
            r3.<init>(r2, r0)
            r7.<init>(r1, r3)
            com.apple.android.music.commerce.fragments.b$c r7 = I6.P.d(r8, r7)
            r0 = 2132018341(0x7f1404a5, float:1.9674986E38)
            java.lang.String r0 = r2.getString(r0)
            r7.f40223a = r0
            r0 = 2132018340(0x7f1404a4, float:1.9674984E38)
            java.lang.String r0 = r2.getString(r0)
            r7.f40224b = r0
            r7.f40225c = r8
            com.apple.android.music.commerce.fragments.b r7 = com.apple.android.music.commerce.fragments.C3368b.e1(r7)
            androidx.fragment.app.G r8 = r2.getChildFragmentManager()
            r7.show(r8, r4)
            goto L29d
        L23f:
            if (r8 != 0) goto L242
            goto L259
        L242:
            int r7 = r8.intValue()
            r0 = 11
            if (r7 != r0) goto L259
            gc.d r7 = p144gc.d.d()
            android.content.Context r8 = r2.getContext()
            r7.getClass()
            p144gc.d.i(r8)
            goto L29d
        L259:
            if (r8 != 0) goto L25c
            goto L29d
        L25c:
            int r7 = r8.intValue()
            r8 = 12
            if (r7 != r8) goto L29d
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r1)
            com.apple.android.music.commerce.fragments.b$d r8 = new com.apple.android.music.commerce.fragments.b$d
            r0 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r0 = r2.getString(r0)
            com.apple.android.music.collection.mediaapi.fragment.V r1 = new com.apple.android.music.collection.mediaapi.fragment.V
            r1.<init>()
            r8.<init>(r0, r1)
            com.apple.android.music.commerce.fragments.b$c r8 = I6.P.d(r7, r8)
            r0 = 2132017952(0x7f140320, float:1.9674197E38)
            java.lang.String r0 = r2.getString(r0)
            r8.f40223a = r0
            r0 = 2132017945(0x7f140319, float:1.9674183E38)
            java.lang.String r0 = r2.getString(r0)
            r8.f40224b = r0
            r8.f40225c = r7
            com.apple.android.music.commerce.fragments.b r7 = com.apple.android.music.commerce.fragments.C3368b.e1(r8)
            androidx.fragment.app.G r8 = r2.getChildFragmentManager()
            r7.show(r8, r4)
        L29d:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L2a0:
            w1.L r8 = (p447w1.L) r8
            java.lang.String r7 = "$this$semantics"
            kotlin.jvm.internal.l.g(r8, r7)
            java.lang.String r2 = (java.lang.String) r2
            p447w1.H.h(r2, r8)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L2af:
            m1.y0$a r8 = (m1.y0.a) r8
            m1.y0 r2 = (p252m1.y0) r2
            m1.y0.a.k(r8, r2, r0, r0)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L2b9:
            V0.M r8 = (V0.M) r8
            java.lang.String r7 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r8, r7)
            Ck.r0 r2 = (Ck.r0) r2
            I.c<U0.c, I.p> r7 = r2.f2236t
            java.lang.Object r7 = r7.d()
            U0.c r7 = (U0.c) r7
            long r0 = r7.f21743a
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r7 = (int) r0
            float r7 = java.lang.Float.intBitsToFloat(r7)
            r8.F(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
