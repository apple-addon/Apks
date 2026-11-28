package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$2$1", f = "UIKitView.kt", l = {232}, m = "invokeSuspend")
public final class UIKitView$TrackLifecycle$2$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ O1.c $density;
    final /* synthetic */ S.t1 $insets;
    int label;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView this$0;


    public UIKitView$TrackLifecycle$2$1(S.t1 r1, O1.c r2, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$2$1> r4) {
            r0 = this;
            r0.$insets = r1
            r0.$density = r2
            r0.this$0 = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    public static /* synthetic */ java.util.List c(S.t1 r0, O1.c r1) {
            java.util.List r0 = invokeSuspend$lambda$0(r0, r1)
            return r0
    }

    private static final java.util.List invokeSuspend$lambda$0(S.t1 r3, O1.c r4) {
            O1.n r0 = O1.n.Ltr
            int r1 = r3.c(r4, r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r3.d(r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r0 = r3.b(r4, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r3 = r3.a(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer[] r3 = new java.lang.Integer[]{r1, r2, r0, r3}
            java.util.List r3 = p042bi.o.t(r3)
            return r3
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$2$1 r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$2$1
            S.t1 r0 = r2.$insets
            O1.c r1 = r2.$density
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2 = r2.this$0
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$2$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$2$1) r0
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
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L3d
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            S.t1 r5 = r4.$insets
            O1.c r1 = r4.$density
            com.apple.mediaservices.amsuikit.pageview.webcontainer.Q r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.Q
            r3.<init>(r5, r1)
            Qj.m0 r5 = C4.f.l(r3)
            Qj.g r5 = com.apple.android.music.library3.Q0.o(r5)
            Qj.D r5 = com.apple.android.music.library3.Q0.p(r5, r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$2$1$2 r1 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$2$1$2
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r3 = r4.this$0
            r1.<init>(r3)
            r4.label = r2
            java.lang.Object r4 = r5.collect(r1, r4)
            if (r4 != r0) goto L3d
            return r0
        L3d:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
