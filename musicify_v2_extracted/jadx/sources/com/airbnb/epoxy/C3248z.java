package com.airbnb.epoxy;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.airbnb.epoxy.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3248z implements A.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A f37601a;

    public C3248z(A a10) {
        this.f37601a = a10;
    }

    @Override // com.airbnb.epoxy.A.b
    public final void a(AbstractC3245w abstractC3245w, J j10, int i10) {
        A.J(j10, abstractC3245w);
        ArrayList arrayList = this.f37601a.f37362k;
        if (i10 < arrayList.size()) {
            AbstractC3245w<?> abstractC3245w2 = (AbstractC3245w) arrayList.get(i10);
            if (abstractC3245w2.f37592a == abstractC3245w.f37592a) {
                j10.t(abstractC3245w, abstractC3245w2, Collections.EMPTY_LIST, i10);
                return;
            }
        }
        j10.t(abstractC3245w, null, Collections.EMPTY_LIST, i10);
    }
}
