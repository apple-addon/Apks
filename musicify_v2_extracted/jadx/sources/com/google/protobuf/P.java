package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P extends AbstractC4882d<String> implements Q, RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final P f55801c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f55802b;

    static {
        P p8 = new P();
        p8.f55848a = false;
        f55801c = p8;
    }

    public P() {
        this(10);
    }

    @Override // com.google.protobuf.Q
    public final Object C(int i10) {
        return this.f55802b.get(i10);
    }

    @Override // com.google.protobuf.Q
    public final void G(AbstractC4890h abstractC4890h) {
        d();
        this.f55802b.add(abstractC4890h);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        d();
        this.f55802b.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(this.f55802b.size(), collection);
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.f55802b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        ArrayList arrayList = this.f55802b;
        Object obj = arrayList.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC4890h) {
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                arrayList.set(i10, strB);
            }
            return strB;
        }
        byte[] bArr = (byte[]) obj;
        String str = new String(bArr, K.f55772a);
        S0.b bVar = S0.f55818a;
        if (S0.f55818a.e(bArr, 0, bArr.length)) {
            arrayList.set(i10, str);
        }
        return str;
    }

    @Override // com.google.protobuf.Q
    public final List<?> h() {
        return Collections.unmodifiableList(this.f55802b);
    }

    @Override // com.google.protobuf.K.j
    public final K.j k(int i10) {
        ArrayList arrayList = this.f55802b;
        if (i10 < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i10);
        arrayList2.addAll(arrayList);
        return new P((ArrayList<Object>) arrayList2);
    }

    @Override // com.google.protobuf.Q
    public final Q o() {
        return this.f55848a ? new Q0(this) : this;
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        Object objRemove = this.f55802b.remove(i10);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof AbstractC4890h)) {
            return new String((byte[]) objRemove, K.f55772a);
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) objRemove;
        abstractC4890h.getClass();
        return abstractC4890h.B(K.f55772a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        d();
        Object obj2 = this.f55802b.set(i10, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof AbstractC4890h)) {
            return new String((byte[]) obj2, K.f55772a);
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj2;
        abstractC4890h.getClass();
        return abstractC4890h.B(K.f55772a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55802b.size();
    }

    @Override // com.google.protobuf.Q
    public final AbstractC4890h t(int i10) {
        AbstractC4890h abstractC4890hF;
        ArrayList arrayList = this.f55802b;
        Object obj = arrayList.get(i10);
        if (obj instanceof AbstractC4890h) {
            abstractC4890hF = (AbstractC4890h) obj;
        } else if (obj instanceof String) {
            abstractC4890hF = AbstractC4890h.g((String) obj);
        } else {
            byte[] bArr = (byte[]) obj;
            AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
            abstractC4890hF = AbstractC4890h.f(bArr, 0, bArr.length);
        }
        if (abstractC4890hF != obj) {
            arrayList.set(i10, abstractC4890hF);
        }
        return abstractC4890hF;
    }

    public P(int i10) {
        this((ArrayList<Object>) new ArrayList(i10));
    }

    public P(Q q2) {
        this.f55802b = new ArrayList(q2.size());
        addAll(q2);
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends String> collection) {
        d();
        if (collection instanceof Q) {
            collection = ((Q) collection).h();
        }
        boolean zAddAll = this.f55802b.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    public P(ArrayList<Object> arrayList) {
        this.f55802b = arrayList;
    }
}
