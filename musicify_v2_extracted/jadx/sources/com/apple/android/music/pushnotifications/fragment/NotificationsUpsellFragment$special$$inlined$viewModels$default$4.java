package com.apple.android.music.pushnotifications.fragment;

import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.n;
import p020ai.k;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/b0;", "VM", "Ls3/a;", "invoke", "()Ls3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
public final class NotificationsUpsellFragment$special$$inlined$viewModels$default$4 extends n implements a<p374s3.a> {
    final /* synthetic */ a $extrasProducer;
    final /* synthetic */ k $owner$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationsUpsellFragment$special$$inlined$viewModels$default$4(a aVar, k kVar) {
        super(0);
        this.$extrasProducer = aVar;
        this.$owner$delegate = kVar;
    }

    @Override // p308oi.a
    public final p374s3.a invoke() {
        p374s3.a aVar;
        a aVar2 = this.$extrasProducer;
        if (aVar2 != null && (aVar = (p374s3.a) aVar2.invoke()) != null) {
            return aVar;
        }
        g0 g0Var = (g0) this.$owner$delegate.getValue();
        InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
        return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
    }
}
