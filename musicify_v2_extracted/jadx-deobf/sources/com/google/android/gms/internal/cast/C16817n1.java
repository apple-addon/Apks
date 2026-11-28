package com.google.android.gms.internal.cast;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.n1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16817n1 extends AbstractC16745f1 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C16826o1 f54652c;

    public C16817n1(C16826o1 c16826o1) {
        Objects.requireNonNull(c16826o1);
        this.f54652c = c16826o1;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i10) {
        C16826o1 c16826o1 = this.f54652c;
        C16667W0.m20463b(i10, c16826o1.f54665f);
        int i11 = i10 + i10;
        Object[] objArr = c16826o1.f54664e;
        Object obj = objArr[i11];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i11 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54652c.f54665f;
    }
}
