package com.apple.android.music.pushnotifications.fragment;

import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.e0;
import androidx.lifecycle.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p020ai.k;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/b0;", "VM", "Landroidx/lifecycle/e0$c;", "invoke", "()Landroidx/lifecycle/e0$c;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
public final class NotificationsUpsellFragment$special$$inlined$viewModels$default$5 extends n implements a<e0.c> {
    final /* synthetic */ k $owner$delegate;
    final /* synthetic */ ComponentCallbacksC2867o $this_viewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationsUpsellFragment$special$$inlined$viewModels$default$5(ComponentCallbacksC2867o componentCallbacksC2867o, k kVar) {
        super(0);
        this.$this_viewModels = componentCallbacksC2867o;
        this.$owner$delegate = kVar;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p308oi.a
    public final e0.c invoke() {
        e0.c defaultViewModelProviderFactory;
        g0 g0Var = (g0) this.$owner$delegate.getValue();
        InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
        if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
            return defaultViewModelProviderFactory;
        }
        e0.c defaultViewModelProviderFactory2 = this.$this_viewModels.getDefaultViewModelProviderFactory();
        l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
        return defaultViewModelProviderFactory2;
    }
}
