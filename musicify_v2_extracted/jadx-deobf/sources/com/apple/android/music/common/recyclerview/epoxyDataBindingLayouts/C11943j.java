package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import androidx.lifecycle.C9165e0;
import com.apple.android.music.common.MainActivity;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11943j extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MainActivity f42952a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11943j(MainActivity mainActivity) {
        super(0);
        this.f42952a = mainActivity;
    }

    @Override // p803oi.InterfaceC21222a
    public final C9165e0.c invoke() {
        return this.f42952a.getDefaultViewModelProviderFactory();
    }
}
