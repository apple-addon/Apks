package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1089b;

    public /* synthetic */ c0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1088a = r2
            r0.f1089b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            r0 = 1
            r1 = 2
            java.lang.String r2 = "it"
            java.lang.Object r3 = r12.f1089b
            int r12 = r12.f1088a
            switch(r12) {
                case 0: goto L17c;
                case 1: goto L15e;
                case 2: goto L116;
                case 3: goto L10a;
                case 4: goto Lfb;
                case 5: goto Le1;
                case 6: goto Ld7;
                case 7: goto L8b;
                case 8: goto L3d;
                case 9: goto L33;
                case 10: goto L24;
                default: goto Lb;
            }
        Lb:
            r5 = r13
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r12 = "query"
            kotlin.jvm.internal.l.g(r5, r12)
            K9.a r7 = K9.a.QUERY
            r10 = 16
            r11 = 0
            r4 = r3
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r4
            r8 = 0
            r9 = 0
            r6 = r5
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.doAnthemQuery$default(r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L24:
            z0.S r13 = (p506z0.S) r13
            java.lang.String r12 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r13, r12)
            la.I$c r12 = new la.I$c
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = (com.apple.android.music.viewmodel.FloatingElementsViewModel) r3
            r12.<init>(r3)
            return r12
        L33:
            E1.j r13 = (E1.InterfaceC1051j) r13
            l0.F0 r3 = (p233l0.F0) r3
            r3.b(r13)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L3d:
            r0 = r13
            X0.e r0 = (X0.e) r0
            java.lang.String r12 = "$this$Canvas"
            kotlin.jvm.internal.l.g(r0, r12)
            r12 = r1
            long r1 = V0.C2558y.f23307e
            z0.q0 r3 = (p506z0.InterfaceC6995q0) r3
            float r13 = r3.a()
            r7 = 1112014848(0x42480000, float:50.0)
            float r13 = r13 - r7
            float r12 = (float) r12
            float r13 = r13 / r12
            float r4 = r3.a()
            float r4 = r4 / r12
            float r3 = r3.a()
            float r3 = r3 / r12
            int r12 = java.lang.Float.floatToRawIntBits(r4)
            long r4 = (long) r12
            int r12 = java.lang.Float.floatToRawIntBits(r3)
            long r8 = (long) r12
            r12 = 32
            long r3 = r4 << r12
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r8
            long r10 = r3 | r5
            X0.j r4 = new X0.j
            r5 = 0
            r6 = 0
            r8 = 0
            r9 = 30
            r4.<init>(r5, r6, r7, r8, r9)
            r7 = 0
            r8 = 15
            r9 = 40
            r3 = r13
            r6 = r4
            r4 = r10
            X0.e.k1(r0, r1, r3, r4, r6, r7, r8, r9)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L8b:
            java.lang.Float r13 = (java.lang.Float) r13
            float r12 = r13.floatValue()
            com.apple.android.music.common.views.VocalAttenuationControl r3 = (com.apple.android.music.common.views.VocalAttenuationControl) r3
            float r13 = r3.f42511k
            r0 = 1065353216(0x3f800000, float:1.0)
            float r13 = p242la.C5335f0.D(r0, r13, r12)
            float r1 = r3.f42510j
            float r0 = p242la.C5335f0.D(r0, r1, r12)
            float r1 = com.apple.android.music.common.views.VocalAttenuationControl.f42489c0
            float r2 = com.apple.android.music.common.views.VocalAttenuationControl.f42490d0
            float r2 = r2 + r1
            float r12 = p242la.C5335f0.D(r1, r2, r12)
            r3.setScaleX(r13)
            r3.setScaleY(r0)
            q8.eg r1 = r3.f42506e
            com.google.android.material.card.MaterialCardView r2 = r1.f72270X
            r2.setRadius(r12)
            float r12 = com.apple.android.music.common.views.VocalAttenuationControl.f42491e0
            float r13 = r12 / r13
            int r13 = p347qi.a.b(r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            com.apple.android.music.common.views.MaskingView r1 = r1.f72273a0
            r1.setMaskWidth(r13)
            float r12 = r12 / r0
            int r12 = p347qi.a.b(r12)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r1.setMaskHeight(r12)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Ld7:
            java.lang.Integer r13 = (java.lang.Integer) r13
            androidx.recyclerview.widget.RecyclerView r3 = (androidx.recyclerview.widget.RecyclerView) r3
            r3.S()
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Le1:
            android.view.View r13 = (android.view.View) r13
            kotlin.jvm.internal.l.g(r13, r2)
            com.apple.android.music.common.ReactionsFragment r3 = (com.apple.android.music.common.ReactionsFragment) r3
            q8.i5 r12 = r3.f40628a
            if (r12 == 0) goto Lf4
            androidx.constraintlayout.widget.ConstraintLayout r12 = r12.f72585Y
            r12.removeView(r13)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Lf4:
            java.lang.String r12 = "binding"
            kotlin.jvm.internal.l.m(r12)
            r12 = 0
            throw r12
        Lfb:
            java.lang.String r13 = (java.lang.String) r13
            kotlin.jvm.internal.l.g(r13, r2)
            java.util.HashMap<java.lang.String, java.lang.String> r12 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            r3.setValue(r13)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L10a:
            android.graphics.drawable.Drawable r13 = (android.graphics.drawable.Drawable) r13
            java.lang.String r12 = com.apple.android.music.collection.fragment.DialogHostFragment.f38410d
            q8.q4 r3 = (p338q8.AbstractC6074q4) r3
            r3.s0(r13)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L116:
            r12 = r1
            com.apple.android.music.playback.model.PlayerQueueItem r13 = (com.apple.android.music.playback.model.PlayerQueueItem) r13
            java.lang.String r1 = "item"
            kotlin.jvm.internal.l.g(r13, r1)
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r13.getItem()
            java.lang.String r2 = "getItem(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            Y9.f r3 = (Y9.f) r3
            r3.getClass()
            int r2 = r1.getPlaybackEndpointType()
            if (r2 != r12) goto L140
            java.lang.String r12 = r1.getSubscriptionStoreId()
            if (r12 == 0) goto L13e
            int r12 = r12.length()
            if (r12 != 0) goto L140
        L13e:
            r12 = r0
            goto L141
        L140:
            r12 = 0
        L141:
            r0 = r0 ^ r12
            if (r12 == 0) goto L159
            com.apple.android.music.playback.model.PlayerMediaItem r12 = r13.getItem()
            r12.getType()
            com.apple.android.music.playback.model.PlayerMediaItem r12 = r13.getItem()
            r12.getPlaybackEndpointType()
            com.apple.android.music.playback.model.PlayerMediaItem r12 = r13.getItem()
            r12.getSubscriptionStoreId()
        L159:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r0)
            return r12
        L15e:
            java.lang.String r13 = (java.lang.String) r13
            kotlin.jvm.internal.l.g(r13, r2)
            boolean r12 = Gj.A.Q(r13)
            java.lang.String r3 = (java.lang.String) r3
            if (r12 == 0) goto L177
            int r12 = r13.length()
            int r0 = r3.length()
            if (r12 >= r0) goto L17b
            r13 = r3
            goto L17b
        L177:
            java.lang.String r13 = A.c.d(r3, r13)
        L17b:
            return r13
        L17c:
            r0 = r13
            X0.e r0 = (X0.e) r0
            java.lang.String r12 = "$this$drawBehind"
            kotlin.jvm.internal.l.g(r0, r12)
            Ba.l0 r3 = (Ba.l0) r3
            oi.a<java.lang.Integer> r12 = r3.f1162b
            java.lang.Object r12 = r12.invoke()
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            long r12 = F3.m.c(r12)
            boolean r1 = r3.f1161a
            if (r1 == 0) goto L19d
            float r1 = Ba.j0.f1145c
            goto L19f
        L19d:
            float r1 = Ba.j0.f1144b
        L19f:
            long r1 = V0.C2558y.b(r12, r1)
            float[] r12 = V0.A.a()
            r13 = 1074580685(0x400ccccd, float:2.2)
            V0.A.b(r13, r12)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            V0.B r7 = new V0.B
            r7.<init>(r12)
            r6 = 0
            r8 = 0
            r3 = 0
            r4 = 0
            r9 = 94
            X0.e.k1(r0, r1, r3, r4, r6, r7, r8, r9)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
