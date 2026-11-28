package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberCustomBottomSheetState$4$1", f = "CustomBottomSheet.kt", l = {170}, m = "invokeSuspend")
public final class C4107k0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q<com.apple.android.music.ui.modal.EnumC4126u0> f50935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<com.apple.android.music.ui.modal.EnumC4126u0> f50936c;

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.k0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberCustomBottomSheetState$4$1$2", f = "CustomBottomSheet.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<com.apple.android.music.ui.modal.EnumC4126u0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<com.apple.android.music.ui.modal.EnumC4126u0> f50938b;

        public a(p506z0.InterfaceC7000t0<com.apple.android.music.ui.modal.EnumC4126u0> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.ui.modal.C4107k0.a> r2) {
                r0 = this;
                r0.f50938b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.ui.modal.k0$a r0 = new com.apple.android.music.ui.modal.k0$a
                z0.t0<com.apple.android.music.ui.modal.u0> r1 = r1.f50938b
                r0.<init>(r1, r3)
                r0.f50937a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(com.apple.android.music.ui.modal.EnumC4126u0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                com.apple.android.music.ui.modal.u0 r1 = (com.apple.android.music.ui.modal.EnumC4126u0) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.ui.modal.k0$a r0 = (com.apple.android.music.ui.modal.C4107k0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r2 = r1.f50937a
                com.apple.android.music.ui.modal.u0 r2 = (com.apple.android.music.ui.modal.EnumC4126u0) r2
                float r0 = com.apple.android.music.ui.modal.C4117p0.f50993a
                z0.t0<com.apple.android.music.ui.modal.u0> r1 = r1.f50938b
                r1.setValue(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public C4107k0(p482xh.Q<com.apple.android.music.ui.modal.EnumC4126u0> r1, p506z0.InterfaceC7000t0<com.apple.android.music.ui.modal.EnumC4126u0> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.ui.modal.C4107k0> r3) {
            r0 = this;
            r0.f50935b = r1
            r0.f50936c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.ui.modal.k0 r2 = new com.apple.android.music.ui.modal.k0
            xh.Q<com.apple.android.music.ui.modal.u0> r0 = r1.f50935b
            z0.t0<com.apple.android.music.ui.modal.u0> r1 = r1.f50936c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.ui.modal.k0 r0 = (com.apple.android.music.ui.modal.C4107k0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f50934a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L35
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            O4.z r6 = new O4.z
            xh.Q<com.apple.android.music.ui.modal.u0> r1 = r5.f50935b
            r3 = 5
            r6.<init>(r1, r3)
            Qj.m0 r6 = C4.f.l(r6)
            com.apple.android.music.ui.modal.k0$a r1 = new com.apple.android.music.ui.modal.k0$a
            z0.t0<com.apple.android.music.ui.modal.u0> r3 = r5.f50936c
            r4 = 0
            r1.<init>(r3, r4)
            r5.f50934a = r2
            java.lang.Object r5 = com.apple.android.music.library3.Q0.k(r6, r1, r5)
            if (r5 != r0) goto L35
            return r0
        L35:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
