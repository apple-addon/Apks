package com.google.android.gms.internal.cast;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16844q1 extends AbstractC16745f1 {

    /* JADX INFO: renamed from: c */
    public final transient Object[] f54689c;

    /* JADX INFO: renamed from: d */
    public final transient int f54690d;

    /* JADX INFO: renamed from: e */
    public final transient int f54691e;

    public C16844q1(Object[] objArr, int i10, int i11) {
        this.f54689c = objArr;
        this.f54690d = i10;
        this.f54691e = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C16667W0.m20463b(i10, this.f54691e);
        Object obj = this.f54689c[i10 + i10 + this.f54690d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54691e;
    }
}
