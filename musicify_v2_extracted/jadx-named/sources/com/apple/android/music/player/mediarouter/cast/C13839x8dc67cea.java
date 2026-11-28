package com.apple.android.music.player.mediarouter.cast;

import androidx.fragment.app.ComponentCallbacksC9028o;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$special$$inlined$activityViewModels$default$2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"Landroidx/lifecycle/b0;", "VM", "Ls3/a;", "invoke", "()Ls3/a;", "<anonymous>"}, m26488k = 3, m26489mv = {2, 1, 0})
public final class C13839x8dc67cea extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
    final /* synthetic */ InterfaceC21222a $extrasProducer;
    final /* synthetic */ ComponentCallbacksC9028o $this_activityViewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13839x8dc67cea(InterfaceC21222a interfaceC21222a, ComponentCallbacksC9028o componentCallbacksC9028o) {
        super(0);
        this.$extrasProducer = interfaceC21222a;
        this.$this_activityViewModels = componentCallbacksC9028o;
    }

    @Override // p803oi.InterfaceC21222a
    public final AbstractC23015a invoke() {
        AbstractC23015a abstractC23015a;
        InterfaceC21222a interfaceC21222a = this.$extrasProducer;
        return (interfaceC21222a == null || (abstractC23015a = (AbstractC23015a) interfaceC21222a.invoke()) == null) ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : abstractC23015a;
    }
}
