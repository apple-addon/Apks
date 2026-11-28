package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9572a;

    public /* synthetic */ Z0(int r1) {
            r0 = this;
            r0.f9572a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            r0 = 0
            int r7 = r7.f9572a
            switch(r7) {
                case 0: goto L86;
                case 1: goto L7a;
                case 2: goto L6f;
                case 3: goto L68;
                case 4: goto L61;
                case 5: goto L47;
                default: goto L6;
            }
        L6:
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"
            kotlin.jvm.internal.l.e(r8, r7)
            java.util.List r8 = (java.util.List) r8
            r7 = 0
            java.lang.Object r7 = r8.get(r7)
            if (r7 == 0) goto L17
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            goto L18
        L17:
            r7 = r0
        L18:
            kotlin.jvm.internal.l.d(r7)
            boolean r7 = r7.booleanValue()
            r1 = 1
            java.lang.Object r8 = r8.get(r1)
            L0.u r1 = p507z1.K.f86277b
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            boolean r2 = kotlin.jvm.internal.l.c(r8, r2)
            if (r2 == 0) goto L2f
            goto L3c
        L2f:
            if (r8 == 0) goto L3c
            java.lang.Object r0 = r1.f11357b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r8 = r0.invoke(r8)
            r0 = r8
            z1.m r0 = (p507z1.C7025m) r0
        L3c:
            kotlin.jvm.internal.l.d(r0)
            z1.B r8 = new z1.B
            int r0 = r0.f86381a
            r8.<init>(r0, r7)
            return r8
        L47:
            J4.x r8 = (J4.C1483x) r8
            java.lang.String r7 = "it"
            kotlin.jvm.internal.l.g(r8, r7)
            long r0 = r8.getCurrentPosition()
            r2 = 30000(0x7530, double:1.4822E-319)
            long r0 = r0 - r2
            r2 = 0
            long r0 = java.lang.Math.max(r2, r0)
            r8.seekTo(r0)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L61:
            com.apple.mediaservices.amskit.dialoghandling.DialogResult r8 = (com.apple.mediaservices.amskit.dialoghandling.DialogResult) r8
            com.apple.mediaservices.amsuikit.pageview.PageViewResult$DialogResult r7 = com.apple.mediaservices.amsuikit.pageview.PageViewStateKt.b(r8)
            return r7
        L68:
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$OTPResponse r8 = (com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse) r8
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$OTPResponse r7 = com.apple.mediaservices.amskit.fairplay.AnisetteProvider.a(r8)
            return r7
        L6f:
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r7 = r8.intValue()
            java.lang.CharSequence r7 = com.apple.android.music.data.emoji.db.dao.EmojiDao.c(r7)
            return r7
        L7a:
            w1.L r8 = (p447w1.L) r8
            java.util.HashMap<java.lang.String, java.lang.String> r7 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            java.lang.String r7 = "$this$clearAndSetSemantics"
            kotlin.jvm.internal.l.g(r8, r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L86:
            z0.D r8 = (p506z0.D) r8
            int r7 = K.C1559t.f9799a
            z0.E1 r7 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r7 = r8.n(r7)
            r2 = r7
            android.content.Context r2 = (android.content.Context) r2
            z0.E1 r7 = p312p1.C5675o0.f67966h
            java.lang.Object r7 = r8.n(r7)
            r3 = r7
            O1.c r3 = (O1.c) r3
            z0.T r7 = K.W0.f9557a
            java.lang.Object r7 = r8.n(r7)
            K.U0 r7 = (K.U0) r7
            if (r7 != 0) goto La7
            goto Lb1
        La7:
            K.l r1 = new K.l
            long r4 = r7.f9551a
            S.T0 r6 = r7.f9552b
            r1.<init>(r2, r3, r4, r6)
            r0 = r1
        Lb1:
            return r0
    }
}
