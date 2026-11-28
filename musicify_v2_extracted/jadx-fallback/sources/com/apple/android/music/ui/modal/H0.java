package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.ModalBottomSheetDialogKt$ModalBottomSheetDialog$2$1", f = "ModalBottomSheetDialog.kt", l = {}, m = "invokeSuspend")
public final class H0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q<com.apple.android.music.ui.modal.EnumC4126u0> f50694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f50696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f50697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50698e;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50699a = null;

        static {
                com.apple.android.music.ui.modal.u0[] r0 = com.apple.android.music.ui.modal.EnumC4126u0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.ui.modal.u0 r1 = com.apple.android.music.ui.modal.EnumC4126u0.EXPANDED     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.ui.modal.u0 r1 = com.apple.android.music.ui.modal.EnumC4126u0.COLLAPSED     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.ui.modal.u0 r1 = com.apple.android.music.ui.modal.EnumC4126u0.HALF_EXPANDED     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.ui.modal.H0.a.f50699a = r0
                return
        }
    }

    public H0(p482xh.Q<com.apple.android.music.ui.modal.EnumC4126u0> r1, p506z0.InterfaceC7000t0<java.lang.Boolean> r2, p308oi.a<kotlin.Unit> r3, p308oi.a<kotlin.Unit> r4, p506z0.InterfaceC7000t0<java.lang.Boolean> r5, kotlin.coroutines.Continuation<? super com.apple.android.music.ui.modal.H0> r6) {
            r0 = this;
            r0.f50694a = r1
            r0.f50695b = r2
            r0.f50696c = r3
            r0.f50697d = r4
            r0.f50698e = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.android.music.ui.modal.H0 r0 = new com.apple.android.music.ui.modal.H0
            oi.a<kotlin.Unit> r4 = r7.f50697d
            z0.t0<java.lang.Boolean> r5 = r7.f50698e
            xh.Q<com.apple.android.music.ui.modal.u0> r1 = r7.f50694a
            z0.t0<java.lang.Boolean> r2 = r7.f50695b
            oi.a<kotlin.Unit> r3 = r7.f50696c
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
            com.apple.android.music.ui.modal.H0 r0 = (com.apple.android.music.ui.modal.H0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            xh.Q<com.apple.android.music.ui.modal.u0> r3 = r2.f50694a
            java.lang.Object r3 = r3.b()
            com.apple.android.music.ui.modal.u0 r3 = (com.apple.android.music.ui.modal.EnumC4126u0) r3
            int[] r0 = com.apple.android.music.ui.modal.H0.a.f50699a
            int r3 = r3.ordinal()
            r3 = r0[r3]
            r0 = 1
            z0.t0<java.lang.Boolean> r1 = r2.f50695b
            if (r3 == r0) goto L51
            r0 = 2
            if (r3 == r0) goto L27
            r2 = 3
            if (r3 != r2) goto L21
            goto L56
        L21:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L27:
            java.lang.Object r3 = r1.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L56
            z0.t0<java.lang.Boolean> r3 = r2.f50698e
            java.lang.Object r0 = r3.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L56
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3.setValue(r0)
            oi.a<kotlin.Unit> r3 = r2.f50696c
            r3.invoke()
            oi.a<kotlin.Unit> r2 = r2.f50697d
            r2.invoke()
            goto L56
        L51:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.setValue(r2)
        L56:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
