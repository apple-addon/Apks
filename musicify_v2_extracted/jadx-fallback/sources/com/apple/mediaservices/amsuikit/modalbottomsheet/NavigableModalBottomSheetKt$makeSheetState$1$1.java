package com.apple.mediaservices.amsuikit.modalbottomsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$makeSheetState$1$1", f = "NavigableModalBottomSheet.kt", l = {}, m = "invokeSuspend")
public final class NavigableModalBottomSheetKt$makeSheetState$1$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> $initialState$delegate;
    final /* synthetic */ I.C1230b0<java.lang.Boolean> $sheetState;
    int label;

    public NavigableModalBottomSheetKt$makeSheetState$1$1(I.C1230b0<java.lang.Boolean> r1, p506z0.InterfaceC7000t0<java.lang.Boolean> r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$makeSheetState$1$1> r3) {
            r0 = this;
            r0.$sheetState = r1
            r0.$initialState$delegate = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$makeSheetState$1$1 r2 = new com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$makeSheetState$1$1
            I.b0<java.lang.Boolean> r0 = r1.$sheetState
            z0.t0<java.lang.Boolean> r1 = r1.$initialState$delegate
            r2.<init>(r0, r1, r3)
            return r2
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$makeSheetState$1$1 r0 = (com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$makeSheetState$1$1) r0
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
            if (r0 != 0) goto L22
            p020ai.r.b(r2)
            I.b0<java.lang.Boolean> r2 = r1.$sheetState
            z0.C0 r2 = r2.f6713c
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L1f
            z0.t0<java.lang.Boolean> r1 = r1.$initialState$delegate
            r2 = 1
            com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.access$makeSheetState$lambda$11(r1, r2)
        L1f:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L22:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
    }
}
