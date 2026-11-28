package com.airbnb.epoxy;

import java.util.List;

/* JADX INFO: renamed from: com.airbnb.epoxy.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3239p extends AbstractC3229f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Z f37514i;

    public AbstractC3239p() {
        new Q();
        this.f37514i = new Z();
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final List<AbstractC3245w<?>> x() {
        return this.f37514i;
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final AbstractC3245w<?> y(int i10) {
        AbstractC3245w<?> abstractC3245w = this.f37514i.get(i10);
        abstractC3245w.getClass();
        return abstractC3245w;
    }
}
