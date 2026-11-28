package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import com.apple.android.music.common.MainActivity;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11945l extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MainActivity f42954a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11945l(MainActivity mainActivity) {
        super(0);
        this.f42954a = mainActivity;
    }

    @Override // p803oi.InterfaceC21222a
    public final AbstractC23015a invoke() {
        return this.f42954a.getDefaultViewModelCreationExtras();
    }
}
