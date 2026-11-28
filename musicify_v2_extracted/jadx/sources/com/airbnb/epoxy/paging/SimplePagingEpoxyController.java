package com.airbnb.epoxy.paging;

import com.airbnb.epoxy.AbstractC3245w;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class SimplePagingEpoxyController<T> extends PagingEpoxyController<T> {
    public abstract AbstractC3245w<?> buildModel(T t9);

    @Override // com.airbnb.epoxy.paging.PagingEpoxyController
    public final void buildModels(List<T> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            add(buildModel(it.next()));
        }
    }
}
