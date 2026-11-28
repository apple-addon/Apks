package com.google.android.gms.internal.cast;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.o1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16826o1 extends AbstractC16772i1 {

    /* JADX INFO: renamed from: d */
    public final transient AbstractC16763h1 f54663d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f54664e;

    /* JADX INFO: renamed from: f */
    public final transient int f54665f;

    public C16826o1(AbstractC16763h1 abstractC16763h1, Object[] objArr, int i10) {
        this.f54663d = abstractC16763h1;
        this.f54664e = objArr;
        this.f54665f = i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f54663d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16718c1
    /* JADX INFO: renamed from: g */
    public final int mo20501g(Object[] objArr) {
        AbstractC16745f1 abstractC16745f1M20628s = this.f54601b;
        if (abstractC16745f1M20628s == null) {
            abstractC16745f1M20628s = m20628s();
            this.f54601b = abstractC16745f1M20628s;
        }
        return abstractC16745f1M20628s.mo20501g(objArr);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16772i1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AbstractC16745f1 abstractC16745f1M20628s = this.f54601b;
        if (abstractC16745f1M20628s == null) {
            abstractC16745f1M20628s = m20628s();
            this.f54601b = abstractC16745f1M20628s;
        }
        return abstractC16745f1M20628s.listIterator(0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16772i1
    /* JADX INFO: renamed from: n */
    public final AbstractC16880u1 iterator() {
        AbstractC16745f1 abstractC16745f1M20628s = this.f54601b;
        if (abstractC16745f1M20628s == null) {
            abstractC16745f1M20628s = m20628s();
            this.f54601b = abstractC16745f1M20628s;
        }
        return abstractC16745f1M20628s.listIterator(0);
    }

    /* JADX INFO: renamed from: s */
    public final AbstractC16745f1 m20628s() {
        return new C16817n1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f54665f;
    }
}
