package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberPlaylistEditBottomSheetState$4$1", f = "CustomBottomSheet.kt", l = {290, 291}, m = "invokeSuspend")
public final class C4113n0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f50978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f50979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50982f;

    public C4113n0(boolean r1, boolean r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4, p506z0.InterfaceC7000t0 r5, kotlin.coroutines.Continuation r6) {
            r0 = this;
            r0.f50978b = r1
            r0.f50979c = r2
            r0.f50980d = r3
            r0.f50981e = r4
            r0.f50982f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.android.music.ui.modal.n0 r0 = new com.apple.android.music.ui.modal.n0
            z0.t0 r4 = r7.f50981e
            z0.t0 r5 = r7.f50982f
            boolean r2 = r7.f50979c
            z0.t0<java.lang.Boolean> r3 = r7.f50980d
            boolean r1 = r7.f50978b
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.ui.modal.n0 r0 = (com.apple.android.music.ui.modal.C4113n0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f50977a
            z0.t0<java.lang.Boolean> r2 = r6.f50980d
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r7)
            goto L75
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            p020ai.r.b(r7)
            goto L60
        L1e:
            p020ai.r.b(r7)
            boolean r7 = r6.f50978b
            if (r7 == 0) goto L7a
            float r7 = com.apple.android.music.ui.modal.C4117p0.f50993a
            z0.t0 r7 = r6.f50981e
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            int r7 = r7.length()
            if (r7 != 0) goto L7a
            boolean r7 = r6.f50979c
            if (r7 == 0) goto L7a
            java.lang.Object r7 = r2.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L7a
            mb.a r7 = p080dc.d.a()
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r7 = r7.g(r1)
            if (r7 == 0) goto L7a
            r6.f50977a = r4
            r4 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r7 = Nj.S.b(r4, r6)
            if (r7 != r0) goto L60
            goto L74
        L60:
            float r7 = com.apple.android.music.ui.modal.C4117p0.f50993a
            z0.t0 r7 = r6.f50982f
            java.lang.Object r7 = r7.getValue()
            xh.Q r7 = (p482xh.Q) r7
            com.apple.android.music.ui.modal.u0 r1 = com.apple.android.music.ui.modal.EnumC4126u0.HALF_EXPANDED
            r6.f50977a = r3
            java.lang.Object r6 = p482xh.Q.a(r7, r1, r6)
            if (r6 != r0) goto L75
        L74:
            return r0
        L75:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r2.setValue(r6)
        L7a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
