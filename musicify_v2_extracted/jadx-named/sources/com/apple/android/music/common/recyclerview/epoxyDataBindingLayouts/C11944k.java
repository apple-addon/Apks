package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import androidx.lifecycle.C9167f0;
import com.apple.android.music.common.MainActivity;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11944k extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MainActivity f42953a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11944k(MainActivity mainActivity) {
        super(0);
        this.f42953a = mainActivity;
    }

    @Override // p803oi.InterfaceC21222a
    public final C9167f0 invoke() {
        return this.f42953a.getViewModelStore();
    }
}
