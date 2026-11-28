package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import com.apple.android.music.common.MainActivity;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11941h extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MainActivity f42949a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11941h(MainActivity mainActivity) {
        super(0);
        this.f42949a = mainActivity;
    }

    @Override // p803oi.InterfaceC21222a
    public final AbstractC23015a invoke() {
        return this.f42949a.getDefaultViewModelCreationExtras();
    }
}
