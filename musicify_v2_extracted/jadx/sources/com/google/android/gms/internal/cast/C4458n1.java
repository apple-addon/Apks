package com.google.android.gms.internal.cast;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4458n1 extends AbstractC4394f1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4466o1 f53213c;

    public C4458n1(C4466o1 c4466o1) {
        Objects.requireNonNull(c4466o1);
        this.f53213c = c4466o1;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i10) {
        C4466o1 c4466o1 = this.f53213c;
        W0.b(i10, c4466o1.f53226f);
        int i11 = i10 + i10;
        Object[] objArr = c4466o1.f53225e;
        Object obj = objArr[i11];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i11 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53213c.f53226f;
    }
}
