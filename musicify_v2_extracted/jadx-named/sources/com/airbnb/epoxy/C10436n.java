package com.airbnb.epoxy;

import java.util.Collections;
import java.util.List;
import p108F.C1226u;

/* JADX INFO: renamed from: com.airbnb.epoxy.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10436n {

    /* JADX INFO: renamed from: a */
    public final AbstractC10469w<?> f38092a;

    /* JADX INFO: renamed from: b */
    public final C1226u<AbstractC10469w<?>> f38093b;

    public C10436n() {
        throw null;
    }

    public C10436n(AbstractC10469w<?> abstractC10469w) {
        List<AbstractC10469w<?>> listSingletonList = Collections.singletonList(abstractC10469w);
        if (listSingletonList.isEmpty()) {
            throw new IllegalStateException("Models must not be empty");
        }
        int size = listSingletonList.size();
        if (size == 1) {
            this.f38092a = (AbstractC10469w) listSingletonList.get(0);
            this.f38093b = null;
            return;
        }
        this.f38092a = null;
        this.f38093b = new C1226u<>(size);
        for (AbstractC10469w<?> abstractC10469w2 : listSingletonList) {
            this.f38093b.m2129i(abstractC10469w2.f38181a, abstractC10469w2);
        }
    }
}
