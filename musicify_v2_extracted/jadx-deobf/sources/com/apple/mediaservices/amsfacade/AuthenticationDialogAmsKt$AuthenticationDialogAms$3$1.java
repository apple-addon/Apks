package com.apple.mediaservices.amsfacade;

import com.apple.mediaservices.amsuikit.pageview.PageViewKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import kotlin.Metadata;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
    final /* synthetic */ AmsAuthViewModel $authViewModel;
    final /* synthetic */ InterfaceC21222a<Unit> $onDismiss;
    final /* synthetic */ PageViewState $state;

    public AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1(PageViewState pageViewState, AmsAuthViewModel amsAuthViewModel, InterfaceC21222a<Unit> interfaceC21222a) {
        this.$state = pageViewState;
        this.$authViewModel = amsAuthViewModel;
        this.$onDismiss = interfaceC21222a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(AmsAuthViewModel amsAuthViewModel, InterfaceC21222a interfaceC21222a) {
        amsAuthViewModel.userClosedPageView();
        interfaceC21222a.invoke();
        return Unit.f64582a;
    }

    @Override // p803oi.InterfaceC21237p
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        invoke(interfaceC25604n, num.intValue());
        return Unit.f64582a;
    }

    public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
        if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
            interfaceC25604n.mo31803I();
            return;
        }
        PageViewState pageViewState = this.$state;
        interfaceC25604n.mo31810P(-1445617995);
        boolean zMo31797C = interfaceC25604n.mo31797C(this.$authViewModel) | interfaceC25604n.mo31809O(this.$onDismiss);
        final AmsAuthViewModel amsAuthViewModel = this.$authViewModel;
        final InterfaceC21222a<Unit> interfaceC21222a = this.$onDismiss;
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsfacade.c
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1.invoke$lambda$1$lambda$0(amsAuthViewModel, interfaceC21222a);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        PageViewKt.PageView(pageViewState, (InterfaceC21222a) objMo31795A, null, interfaceC25604n, PageViewState.$stable, 4);
    }
}
