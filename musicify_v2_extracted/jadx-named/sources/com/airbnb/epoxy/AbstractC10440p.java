package com.airbnb.epoxy;

import java.util.List;

/* JADX INFO: renamed from: com.airbnb.epoxy.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10440p extends AbstractC10420f {

    /* JADX INFO: renamed from: i */
    public final C10407Z f38102i;

    public AbstractC10440p() {
        new C10399Q();
        this.f38102i = new C10407Z();
    }

    @Override // com.airbnb.epoxy.AbstractC10420f
    /* JADX INFO: renamed from: x */
    public final List<AbstractC10469w<?>> mo14951x() {
        return this.f38102i;
    }

    @Override // com.airbnb.epoxy.AbstractC10420f
    /* JADX INFO: renamed from: y */
    public final AbstractC10469w<?> mo14952y(int i10) {
        AbstractC10469w<?> abstractC10469w = this.f38102i.get(i10);
        abstractC10469w.getClass();
        return abstractC10469w;
    }
}
