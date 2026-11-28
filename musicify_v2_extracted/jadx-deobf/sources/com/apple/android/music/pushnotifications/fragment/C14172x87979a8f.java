package com.apple.android.music.pushnotifications.fragment;

import ai.InterfaceC8534k;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment$special$$inlined$viewModels$default$4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"Landroidx/lifecycle/b0;", "VM", "Ls3/a;", "invoke", "()Ls3/a;", "<anonymous>"}, m26488k = 3, m26489mv = {2, 1, 0})
public final class C14172x87979a8f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
    final /* synthetic */ InterfaceC21222a $extrasProducer;
    final /* synthetic */ InterfaceC8534k $owner$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14172x87979a8f(InterfaceC21222a interfaceC21222a, InterfaceC8534k interfaceC8534k) {
        super(0);
        this.$extrasProducer = interfaceC21222a;
        this.$owner$delegate = interfaceC8534k;
    }

    @Override // p803oi.InterfaceC21222a
    public final AbstractC23015a invoke() {
        AbstractC23015a abstractC23015a;
        InterfaceC21222a interfaceC21222a = this.$extrasProducer;
        if (interfaceC21222a != null && (abstractC23015a = (AbstractC23015a) interfaceC21222a.invoke()) != null) {
            return abstractC23015a;
        }
        InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.$owner$delegate.getValue();
        InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
        return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
    }
}
