package com.apple.android.music.player.mediarouter.cast;

import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9165e0;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$special$$inlined$activityViewModels$default$3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"Landroidx/lifecycle/b0;", "VM", "Landroidx/lifecycle/e0$c;", "invoke", "()Landroidx/lifecycle/e0$c;", "<anonymous>"}, m26488k = 3, m26489mv = {2, 1, 0})
public final class C13840x8dc67ceb extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
    final /* synthetic */ ComponentCallbacksC9028o $this_activityViewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13840x8dc67ceb(ComponentCallbacksC9028o componentCallbacksC9028o) {
        super(0);
        this.$this_activityViewModels = componentCallbacksC9028o;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p803oi.InterfaceC21222a
    public final C9165e0.c invoke() {
        C9165e0.c defaultViewModelProviderFactory = this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
        C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
        return defaultViewModelProviderFactory;
    }
}
