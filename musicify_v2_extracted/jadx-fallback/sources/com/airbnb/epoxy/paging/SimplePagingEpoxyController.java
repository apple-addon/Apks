package com.airbnb.epoxy.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class SimplePagingEpoxyController<T> extends com.airbnb.epoxy.paging.PagingEpoxyController<T> {
    public SimplePagingEpoxyController() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract com.airbnb.epoxy.AbstractC3245w<?> buildModel(T r1);

    @Override // com.airbnb.epoxy.paging.PagingEpoxyController
    public final void buildModels(java.util.List<T> r2) {
            r1 = this;
            java.util.Iterator r2 = r2.iterator()
        L4:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r2.next()
            com.airbnb.epoxy.w r0 = r1.buildModel(r0)
            r1.add(r0)
            goto L4
        L16:
            return
    }
}
