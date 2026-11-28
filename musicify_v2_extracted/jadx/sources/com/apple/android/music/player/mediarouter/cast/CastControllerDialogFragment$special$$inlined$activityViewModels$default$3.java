package com.apple.android.music.player.mediarouter.cast;

import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/b0;", "VM", "Landroidx/lifecycle/e0$c;", "invoke", "()Landroidx/lifecycle/e0$c;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
public final class CastControllerDialogFragment$special$$inlined$activityViewModels$default$3 extends n implements p308oi.a<e0.c> {
    final /* synthetic */ ComponentCallbacksC2867o $this_activityViewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastControllerDialogFragment$special$$inlined$activityViewModels$default$3(ComponentCallbacksC2867o componentCallbacksC2867o) {
        super(0);
        this.$this_activityViewModels = componentCallbacksC2867o;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p308oi.a
    public final e0.c invoke() {
        e0.c defaultViewModelProviderFactory = this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
        l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
        return defaultViewModelProviderFactory;
    }
}
