package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L extends H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient G f53970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f53971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f53972f;

    public L(G g10, Object[] objArr, int i10) {
        this.f53970d = g10;
        this.f53971e = objArr;
        this.f53972f = i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f53970d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int d(Object[] objArr) {
        return g().d(objArr);
    }

    @Override // com.google.android.gms.internal.play_billing.H, com.google.android.gms.internal.play_billing.AbstractC4839z, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return g().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    /* JADX INFO: renamed from: n */
    public final S iterator() {
        return g().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f53972f;
    }

    @Override // com.google.android.gms.internal.play_billing.H
    public final D u() {
        return new K(this);
    }
}
