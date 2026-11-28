package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberPlaylistEditBottomSheetState$2$1", f = "CustomBottomSheet.kt", l = {226}, m = "invokeSuspend")
public final class C4109l0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f50952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T0.InterfaceC2347o f50953c;

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.l0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberPlaylistEditBottomSheetState$2$1$2", f = "CustomBottomSheet.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f50954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ T0.InterfaceC2347o f50955b;

        public a(T0.InterfaceC2347o r1, kotlin.coroutines.Continuation<? super com.apple.android.music.ui.modal.C4109l0.a> r2) {
                r0 = this;
                r0.f50955b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.ui.modal.l0$a r0 = new com.apple.android.music.ui.modal.l0$a
                T0.o r1 = r1.f50955b
                r0.<init>(r1, r3)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r1 = r2.booleanValue()
                r0.f50954a = r1
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                r1.booleanValue()
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.ui.modal.l0$a r0 = (com.apple.android.music.ui.modal.C4109l0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                boolean r2 = r1.f50954a
                if (r2 != 0) goto Lf
                r2 = 0
                T0.o r1 = r1.f50955b
                r1.x(r2)
            Lf:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public C4109l0(boolean r1, T0.InterfaceC2347o r2, kotlin.coroutines.Continuation<? super com.apple.android.music.ui.modal.C4109l0> r3) {
            r0 = this;
            r0.f50952b = r1
            r0.f50953c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.ui.modal.l0 r2 = new com.apple.android.music.ui.modal.l0
            boolean r0 = r1.f50952b
            T0.o r1 = r1.f50953c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.ui.modal.l0 r0 = (com.apple.android.music.ui.modal.C4109l0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f50951a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L34
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            com.apple.android.music.ui.modal.e0 r6 = new com.apple.android.music.ui.modal.e0
            boolean r1 = r5.f50952b
            r6.<init>(r1)
            Qj.m0 r6 = C4.f.l(r6)
            com.apple.android.music.ui.modal.l0$a r1 = new com.apple.android.music.ui.modal.l0$a
            T0.o r3 = r5.f50953c
            r4 = 0
            r1.<init>(r3, r4)
            r5.f50951a = r2
            java.lang.Object r5 = com.apple.android.music.library3.Q0.k(r6, r1, r5)
            if (r5 != r0) goto L34
            return r0
        L34:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
