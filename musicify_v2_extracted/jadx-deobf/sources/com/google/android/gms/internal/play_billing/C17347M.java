package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17347M extends AbstractC17327H {

    /* JADX INFO: renamed from: d */
    public final transient C17355O f55419d;

    /* JADX INFO: renamed from: e */
    public final transient C17351N f55420e;

    public C17347M(C17355O c17355o, C17351N c17351n) {
        this.f55419d = c17355o;
        this.f55420e = c17351n;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f55419d.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: d */
    public final int mo21803d(Object[] objArr) {
        return this.f55420e.mo21803d(objArr);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17327H, com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: g */
    public final AbstractC17311D mo21804g() {
        return this.f55420e;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17327H, com.google.android.gms.internal.play_billing.AbstractC17520z, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return this.f55420e.listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: n */
    public final AbstractC17370S iterator() {
        return this.f55420e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f55419d.f55434f;
    }
}
