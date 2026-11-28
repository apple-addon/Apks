package com.airbnb.epoxy;

import F.C1112u;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.airbnb.epoxy.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3237n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3245w<?> f37504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1112u<AbstractC3245w<?>> f37505b;

    public C3237n() {
        throw null;
    }

    public C3237n(AbstractC3245w<?> abstractC3245w) {
        List<AbstractC3245w<?>> listSingletonList = Collections.singletonList(abstractC3245w);
        if (listSingletonList.isEmpty()) {
            throw new IllegalStateException("Models must not be empty");
        }
        int size = listSingletonList.size();
        if (size == 1) {
            this.f37504a = (AbstractC3245w) listSingletonList.get(0);
            this.f37505b = null;
            return;
        }
        this.f37504a = null;
        this.f37505b = new C1112u<>(size);
        for (AbstractC3245w<?> abstractC3245w2 : listSingletonList) {
            this.f37505b.i(abstractC3245w2.f37592a, abstractC3245w2);
        }
    }
}
