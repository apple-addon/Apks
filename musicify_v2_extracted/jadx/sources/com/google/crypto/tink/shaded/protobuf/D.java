package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends AbstractC4852c<String> implements E, RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f55380b;

    static {
        new D(10).f55419a = false;
    }

    public D(int i10) {
        this((ArrayList<Object>) new ArrayList(i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final Object C(int i10) {
        return this.f55380b.get(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final void D0(AbstractC4857h abstractC4857h) {
        d();
        this.f55380b.add(abstractC4857h);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        d();
        this.f55380b.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(this.f55380b.size(), collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.f55380b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        ArrayList arrayList = this.f55380b;
        Object obj = arrayList.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC4857h) {
            AbstractC4857h abstractC4857h = (AbstractC4857h) obj;
            abstractC4857h.getClass();
            String strA = abstractC4857h.size() == 0 ? "" : abstractC4857h.A(C4873y.f55538a);
            if (abstractC4857h.q()) {
                arrayList.set(i10, strA);
            }
            return strA;
        }
        byte[] bArr = (byte[]) obj;
        String str = new String(bArr, C4873y.f55538a);
        q0.b bVar = q0.f55518a;
        if (q0.f55518a.c(bArr, 0, bArr.length)) {
            arrayList.set(i10, str);
        }
        return str;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final List<?> h() {
        return Collections.unmodifiableList(this.f55380b);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C4873y.d
    public final C4873y.d k(int i10) {
        ArrayList arrayList = this.f55380b;
        if (i10 < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i10);
        arrayList2.addAll(arrayList);
        return new D((ArrayList<Object>) arrayList2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final E o() {
        return this.f55419a ? new o0(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        d();
        Object objRemove = this.f55380b.remove(i10);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof AbstractC4857h)) {
            return new String((byte[]) objRemove, C4873y.f55538a);
        }
        AbstractC4857h abstractC4857h = (AbstractC4857h) objRemove;
        abstractC4857h.getClass();
        return abstractC4857h.size() == 0 ? "" : abstractC4857h.A(C4873y.f55538a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        d();
        Object obj2 = this.f55380b.set(i10, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof AbstractC4857h)) {
            return new String((byte[]) obj2, C4873y.f55538a);
        }
        AbstractC4857h abstractC4857h = (AbstractC4857h) obj2;
        abstractC4857h.getClass();
        return abstractC4857h.size() == 0 ? "" : abstractC4857h.A(C4873y.f55538a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55380b.size();
    }

    public D(ArrayList<Object> arrayList) {
        this.f55380b = arrayList;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends String> collection) {
        d();
        if (collection instanceof E) {
            collection = ((E) collection).h();
        }
        boolean zAddAll = this.f55380b.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
