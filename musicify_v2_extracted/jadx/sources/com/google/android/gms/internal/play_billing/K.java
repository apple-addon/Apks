package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ L f53969c;

    public K(L l) {
        Objects.requireNonNull(l);
        this.f53969c = l;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        L l = this.f53969c;
        r.a(i10, l.f53972f);
        int i11 = i10 + i10;
        Object[] objArr = l.f53971e;
        Object obj = objArr[i11];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i11 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final boolean q() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53969c.f53972f;
    }
}
