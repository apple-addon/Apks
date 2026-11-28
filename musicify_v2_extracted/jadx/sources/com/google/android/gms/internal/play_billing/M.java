package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M extends H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient O f53974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient N f53975e;

    public M(O o10, N n10) {
        this.f53974d = o10;
        this.f53975e = n10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f53974d.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int d(Object[] objArr) {
        return this.f53975e.d(objArr);
    }

    @Override // com.google.android.gms.internal.play_billing.H, com.google.android.gms.internal.play_billing.AbstractC4839z
    public final D g() {
        return this.f53975e;
    }

    @Override // com.google.android.gms.internal.play_billing.H, com.google.android.gms.internal.play_billing.AbstractC4839z, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return this.f53975e.listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    /* JADX INFO: renamed from: n */
    public final S iterator() {
        return this.f53975e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f53974d.f53989f;
    }
}
