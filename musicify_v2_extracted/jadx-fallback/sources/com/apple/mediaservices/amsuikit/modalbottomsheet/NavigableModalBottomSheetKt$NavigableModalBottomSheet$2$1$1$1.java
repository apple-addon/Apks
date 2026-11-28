package com.apple.mediaservices.amsuikit.modalbottomsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1", f = "NavigableModalBottomSheet.kt", l = {}, m = "invokeSuspend")
public final class NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<PageState, R> $modal;
    final /* synthetic */ p308oi.a<kotlin.Unit> $onClose;
    final /* synthetic */ I.C1230b0<java.lang.Boolean> $sheetState;
    final /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<PageState, R> $state;
    int label;

    public NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<PageState, R> r1, I.C1230b0<java.lang.Boolean> r2, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<PageState, R> r3, p308oi.a<kotlin.Unit> r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1> r5) {
            r0 = this;
            r0.$modal = r1
            r0.$sheetState = r2
            r0.$state = r3
            r0.$onClose = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1 r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<PageState, R> r1 = r6.$modal
            I.b0<java.lang.Boolean> r2 = r6.$sheetState
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<PageState, R> r3 = r6.$state
            oi.a<kotlin.Unit> r4 = r6.$onClose
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1 r0 = (com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r1.label
            if (r0 != 0) goto L4d
            p020ai.r.b(r2)
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<PageState, R> r2 = r1.$modal
            z0.D1 r2 = r2.isClosing$AMSUIKit_release()
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L4a
            I.b0<java.lang.Boolean> r2 = r1.$sheetState
            z0.C0 r2 = r2.f6712b
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L4a
            I.b0<java.lang.Boolean> r2 = r1.$sheetState
            z0.C0 r2 = r2.f6713c
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L4a
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<PageState, R> r2 = r1.$state
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<PageState, R> r0 = r1.$modal
            boolean r2 = r2.remove$AMSUIKit_release(r0)
            if (r2 == 0) goto L4a
            oi.a<kotlin.Unit> r1 = r1.$onClose
            r1.invoke()
        L4a:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L4d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
    }
}
