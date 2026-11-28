package com.airbnb.epoxy;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.airbnb.epoxy.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10383E extends AbstractC19983n implements InterfaceC21222a<RecyclerView.C9419t> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ EpoxyRecyclerView f37964a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10383E(EpoxyRecyclerView epoxyRecyclerView) {
        super(0);
        this.f37964a = epoxyRecyclerView;
    }

    @Override // p803oi.InterfaceC21222a
    public final RecyclerView.C9419t invoke() {
        this.f37964a.getClass();
        return new C10433l0();
    }
}
