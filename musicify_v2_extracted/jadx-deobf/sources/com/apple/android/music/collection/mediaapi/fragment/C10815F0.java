package com.apple.android.music.collection.mediaapi.fragment;

import ai.InterfaceC8534k;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10815F0 extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f39898a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10815F0(InterfaceC8534k interfaceC8534k) {
        super(0);
        this.f39898a = interfaceC8534k;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final C9167f0 invoke() {
        return ((InterfaceC9169g0) this.f39898a.getValue()).getViewModelStore();
    }
}
