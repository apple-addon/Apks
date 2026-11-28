package com.apple.mediaservices.amsfacade;

import com.apple.mediaservices.amsuikit.pageview.PageViewKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import kotlin.Metadata;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1 implements p<InterfaceC6988n, Integer, Unit> {
    final /* synthetic */ AmsAuthViewModel $authViewModel;
    final /* synthetic */ p308oi.a<Unit> $onDismiss;
    final /* synthetic */ PageViewState $state;

    public AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1(PageViewState pageViewState, AmsAuthViewModel amsAuthViewModel, p308oi.a<Unit> aVar) {
        this.$state = pageViewState;
        this.$authViewModel = amsAuthViewModel;
        this.$onDismiss = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(AmsAuthViewModel amsAuthViewModel, p308oi.a aVar) {
        amsAuthViewModel.userClosedPageView();
        aVar.invoke();
        return Unit.f62964a;
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        invoke(interfaceC6988n, num.intValue());
        return Unit.f62964a;
    }

    public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
        if ((i10 & 3) == 2 && interfaceC6988n.j()) {
            interfaceC6988n.I();
            return;
        }
        PageViewState pageViewState = this.$state;
        interfaceC6988n.P(-1445617995);
        boolean zC = interfaceC6988n.C(this.$authViewModel) | interfaceC6988n.O(this.$onDismiss);
        final AmsAuthViewModel amsAuthViewModel = this.$authViewModel;
        final p308oi.a<Unit> aVar = this.$onDismiss;
        Object objA = interfaceC6988n.A();
        if (zC || objA == InterfaceC6988n.a.f86081a) {
            objA = new p308oi.a() { // from class: com.apple.mediaservices.amsfacade.c
                @Override // p308oi.a
                public final Object invoke() {
                    return AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1.invoke$lambda$1$lambda$0(amsAuthViewModel, aVar);
                }
            };
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        PageViewKt.PageView(pageViewState, (p308oi.a) objA, null, interfaceC6988n, PageViewState.$stable, 4);
    }
}
