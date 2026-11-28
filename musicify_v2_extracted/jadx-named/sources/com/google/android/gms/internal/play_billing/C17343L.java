package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17343L extends AbstractC17327H {

    /* JADX INFO: renamed from: d */
    public final transient AbstractC17323G f55415d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f55416e;

    /* JADX INFO: renamed from: f */
    public final transient int f55417f;

    public C17343L(AbstractC17323G abstractC17323G, Object[] objArr, int i10) {
        this.f55415d = abstractC17323G;
        this.f55416e = objArr;
        this.f55417f = i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f55415d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: d */
    public final int mo21803d(Object[] objArr) {
        return mo21804g().mo21803d(objArr);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17327H, com.google.android.gms.internal.play_billing.AbstractC17520z, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return mo21804g().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: n */
    public final AbstractC17370S iterator() {
        return mo21804g().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f55417f;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17327H
    /* JADX INFO: renamed from: u */
    public final AbstractC17311D mo21822u() {
        return new C17339K(this);
    }
}
