package Vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class A0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23710b;

    public /* synthetic */ A0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f23709a = r2
            r0.f23710b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r19) {
            r18 = this;
            r0 = r18
            r1 = 0
            java.lang.String r2 = "$this$graphicsLayer"
            r3 = 0
            r4 = 1
            r5 = 0
            java.lang.Object r6 = r0.f23710b
            int r0 = r0.f23709a
            switch(r0) {
                case 0: goto L1b7;
                case 1: goto Lec;
                case 2: goto Le0;
                case 3: goto Ld5;
                case 4: goto L6c;
                case 5: goto L4e;
                case 6: goto L22;
                default: goto Lf;
            }
        Lf:
            r0 = r19
            V0.M r0 = (V0.M) r0
            kotlin.jvm.internal.l.g(r0, r2)
            z0.q0 r6 = (p506z0.InterfaceC6995q0) r6
            float r1 = r6.a()
            r0.F(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L22:
            r0 = r19
            V0.M r0 = (V0.M) r0
            kotlin.jvm.internal.l.g(r0, r2)
            oi.a r6 = (p308oi.a) r6
            java.lang.Object r2 = r6.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r3 = 1028443341(0x3d4ccccd, float:0.05)
            float r3 = r3 * r2
            r4 = 1065353216(0x3f800000, float:1.0)
            float r3 = r3 + r4
            r0.r0(r3)
            r0.f1(r3)
            float r2 = r4 - r2
            float r1 = p425ui.j.g(r2, r1, r4)
            r0.r(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L4e:
            r0 = r19
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            int r1 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            if (r0 == 0) goto L69
            com.apple.android.music.settings2.fragment.SettingsFragment r6 = (com.apple.android.music.settings2.fragment.SettingsFragment) r6
            androidx.lifecycle.x r0 = E.a.g(r6)
            com.apple.android.music.settings2.fragment.SettingsFragment$f r1 = new com.apple.android.music.settings2.fragment.SettingsFragment$f
            r1.<init>(r6, r5)
            r2 = 3
            Nj.C1699g.c(r0, r5, r5, r1, r2)
        L69:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L6c:
            r0 = r19
            com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse r0 = (com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse) r0
            java.util.Objects.toString(r0)
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog r6 = (com.apple.android.music.settings.fragment.GiftCardRedeemDialog) r6
            if (r0 == 0) goto L85
            boolean r1 = r0.isSuccess()
            if (r1 == 0) goto L85
            com.apple.android.music.amplify.AmplifyLoadingViewModel r0 = r6.d1()
            r0.postRedeemCodeDetails()
            goto Ld2
        L85:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r4)
            com.apple.android.music.commerce.fragments.b$d r2 = new com.apple.android.music.commerce.fragments.b$d
            android.content.Context r7 = r6.getContext()
            if (r7 == 0) goto L9a
            r8 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r7 = r7.getString(r8)
            goto L9b
        L9a:
            r7 = r5
        L9b:
            com.apple.android.music.search.fragments.viewpager.l r8 = new com.apple.android.music.search.fragments.viewpager.l
            r8.<init>(r6, r4)
            r2.<init>(r7, r8)
            r1.add(r2)
            androidx.fragment.app.t r2 = r6.getActivity()
            boolean r4 = r2 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r4 == 0) goto Lb1
            com.apple.android.music.common.activity.BaseActivity r2 = (com.apple.android.music.common.activity.BaseActivity) r2
            goto Lb2
        Lb1:
            r2 = r5
        Lb2:
            if (r0 == 0) goto Lb7
            r0.getUserPresentableErrorMessage()
        Lb7:
            r6.e1(r3)
            if (r2 == 0) goto Ld2
            com.apple.android.music.commerce.fragments.b$c r4 = new com.apple.android.music.commerce.fragments.b$c
            r4.<init>()
            r4.f40223a = r5
            r4.f40225c = r1
            if (r0 == 0) goto Lcb
            java.lang.String r5 = r0.getUserPresentableErrorMessage()
        Lcb:
            r4.f40224b = r5
            r4.f40226d = r3
            r2.l0(r4)
        Ld2:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Ld5:
            com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider r6 = (com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider) r6
            r0 = r19
            com.apple.android.music.common.v0 r0 = (com.apple.android.music.common.v0) r0
            kotlin.Unit r0 = com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.a(r6, r0)
            return r0
        Le0:
            r0 = r19
            z0.S r0 = (p506z0.S) r0
            b0.H r0 = new b0.H
            m0.q r6 = (p251m0.q) r6
            r0.<init>(r6)
            return r0
        Lec:
            r0 = r19
            java.lang.Float r0 = (java.lang.Float) r0
            float r2 = r0.floatValue()
            X.U r6 = (X.U) r6
            r6.getClass()
            long r7 = J2.a.c(r6)
            float r9 = r6.f25240i
            float r9 = r9 + r2
            double r10 = (double) r9
            long r10 = p347qi.a.c(r10)
            float r12 = (float) r10
            float r9 = r9 - r12
            r6.f25240i = r9
            float r9 = java.lang.Math.abs(r2)
            r12 = 953267991(0x38d1b717, float:1.0E-4)
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r9 >= 0) goto L116
            goto L1b2
        L116:
            long r12 = r7 + r10
            long r14 = r6.f25239h
            long r9 = r6.f25238g
            r16 = r9
            long r9 = p425ui.j.j(r12, r14, r16)
            int r2 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r2 == 0) goto L128
            r2 = r4
            goto L129
        L128:
            r2 = r3
        L129:
            long r9 = r9 - r7
            float r7 = (float) r9
            r6.f25241j = r7
            long r11 = java.lang.Math.abs(r9)
            r13 = 0
            int r8 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r8 == 0) goto L155
            int r8 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r8 <= 0) goto L13d
            r8 = r4
            goto L13e
        L13d:
            r8 = r3
        L13e:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            z0.C0 r11 = r6.f25230H
            r11.setValue(r8)
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r7 >= 0) goto L14c
            r3 = r4
        L14c:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            z0.C0 r7 = r6.f25231I
            r7.setValue(r3)
        L155:
            z0.C0 r3 = r6.f25246p
            java.lang.Object r3 = r3.getValue()
            X.J r3 = (X.J) r3
            int r7 = (int) r9
            int r8 = -r7
            X.J r3 = r3.m(r8)
            if (r3 == 0) goto L171
            X.J r11 = r6.f25233b
            if (r11 == 0) goto L171
            X.J r8 = r11.m(r8)
            if (r8 == 0) goto L172
            r6.f25233b = r8
        L171:
            r5 = r3
        L172:
            if (r5 == 0) goto L17f
            boolean r1 = r6.f25232a
            r6.h(r5, r1, r4)
            z0.t0<kotlin.Unit> r1 = r6.f25226D
            W.B0.b(r1)
            goto L1a8
        L17f:
            X.M r3 = r6.f25235d
            X.U r4 = r3.f25200a
            int r5 = r4.q()
            if (r5 != 0) goto L18a
            goto L191
        L18a:
            float r1 = (float) r7
            int r4 = r4.q()
            float r4 = (float) r4
            float r1 = r1 / r4
        L191:
            z0.z0 r3 = r3.f25202c
            float r4 = r3.a()
            float r4 = r4 + r1
            r3.o(r4)
            z0.C0 r1 = r6.f25255z
            java.lang.Object r1 = r1.getValue()
            m1.C0 r1 = (p252m1.C0) r1
            if (r1 == 0) goto L1a8
            r1.f()
        L1a8:
            if (r2 == 0) goto L1ae
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
        L1ae:
            float r2 = r0.floatValue()
        L1b2:
            java.lang.Float r0 = java.lang.Float.valueOf(r2)
            return r0
        L1b7:
            r0 = r19
            w1.L r0 = (p447w1.L) r0
            java.lang.String r1 = "$this$semantics"
            kotlin.jvm.internal.l.g(r0, r1)
            p447w1.H.n(r0, r3)
            java.lang.String r6 = (java.lang.String) r6
            p447w1.H.h(r6, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
