package com.apple.mediaservices.amsfacade;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ com.apple.mediaservices.amsfacade.AmsAuthViewModel $authViewModel;
    final /* synthetic */ p308oi.a<kotlin.Unit> $onDismiss;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState $state;

    public AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1(com.apple.mediaservices.amsuikit.pageview.PageViewState r1, com.apple.mediaservices.amsfacade.AmsAuthViewModel r2, p308oi.a<kotlin.Unit> r3) {
            r0 = this;
            r0.$state = r1
            r0.$authViewModel = r2
            r0.$onDismiss = r3
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsfacade.AmsAuthViewModel r0, p308oi.a r1) {
            kotlin.Unit r0 = invoke$lambda$1$lambda$0(r0, r1)
            return r0
    }

    private static final kotlin.Unit invoke$lambda$1$lambda$0(com.apple.mediaservices.amsfacade.AmsAuthViewModel r0, p308oi.a r1) {
            r0.userClosedPageView()
            r1.invoke()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
            r0 = this;
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r0.invoke(r1, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public final void invoke(p506z0.InterfaceC6988n r7, int r8) {
            r6 = this;
            r8 = r8 & 3
            r0 = 2
            if (r8 != r0) goto L10
            boolean r8 = r7.j()
            if (r8 != 0) goto Lc
            goto L10
        Lc:
            r7.I()
            return
        L10:
            com.apple.mediaservices.amsuikit.pageview.PageViewState r0 = r6.$state
            r8 = -1445617995(0xffffffffa9d59eb5, float:-9.4866315E-14)
            r7.P(r8)
            com.apple.mediaservices.amsfacade.AmsAuthViewModel r8 = r6.$authViewModel
            boolean r8 = r7.C(r8)
            oi.a<kotlin.Unit> r1 = r6.$onDismiss
            boolean r1 = r7.O(r1)
            r8 = r8 | r1
            com.apple.mediaservices.amsfacade.AmsAuthViewModel r1 = r6.$authViewModel
            oi.a<kotlin.Unit> r6 = r6.$onDismiss
            java.lang.Object r2 = r7.A()
            if (r8 != 0) goto L33
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r8) goto L3b
        L33:
            com.apple.mediaservices.amsfacade.c r2 = new com.apple.mediaservices.amsfacade.c
            r2.<init>(r1, r6)
            r7.t(r2)
        L3b:
            r1 = r2
            oi.a r1 = (p308oi.a) r1
            r7.J()
            int r4 = com.apple.mediaservices.amsuikit.pageview.PageViewState.$stable
            r5 = 4
            r2 = 0
            r3 = r7
            com.apple.mediaservices.amsuikit.pageview.PageViewKt.PageView(r0, r1, r2, r3, r4, r5)
            return
    }
}
