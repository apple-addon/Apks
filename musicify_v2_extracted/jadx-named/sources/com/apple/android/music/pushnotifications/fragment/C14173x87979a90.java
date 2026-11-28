package com.apple.android.music.pushnotifications.fragment;

import ai.InterfaceC8534k;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment$special$$inlined$viewModels$default$5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"Landroidx/lifecycle/b0;", "VM", "Landroidx/lifecycle/e0$c;", "invoke", "()Landroidx/lifecycle/e0$c;", "<anonymous>"}, m26488k = 3, m26489mv = {2, 1, 0})
public final class C14173x87979a90 extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
    final /* synthetic */ InterfaceC8534k $owner$delegate;
    final /* synthetic */ ComponentCallbacksC9028o $this_viewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14173x87979a90(ComponentCallbacksC9028o componentCallbacksC9028o, InterfaceC8534k interfaceC8534k) {
        super(0);
        this.$this_viewModels = componentCallbacksC9028o;
        this.$owner$delegate = interfaceC8534k;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p803oi.InterfaceC21222a
    public final C9165e0.c invoke() {
        C9165e0.c defaultViewModelProviderFactory;
        InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.$owner$delegate.getValue();
        InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
        if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
            return defaultViewModelProviderFactory;
        }
        C9165e0.c defaultViewModelProviderFactory2 = this.$this_viewModels.getDefaultViewModelProviderFactory();
        C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
        return defaultViewModelProviderFactory2;
    }
}
