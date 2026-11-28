package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17959P extends AbstractC17981d<String> implements InterfaceC17961Q, RandomAccess {

    /* JADX INFO: renamed from: c */
    public static final C17959P f57279c;

    /* JADX INFO: renamed from: b */
    public final ArrayList f57280b;

    static {
        C17959P c17959p = new C17959P();
        c17959p.f57326a = false;
        f57279c = c17959p;
    }

    public C17959P() {
        this(10);
    }

    @Override // com.google.protobuf.InterfaceC17961Q
    /* JADX INFO: renamed from: C */
    public final Object mo23335C(int i10) {
        return this.f57280b.get(i10);
    }

    @Override // com.google.protobuf.InterfaceC17961Q
    /* JADX INFO: renamed from: G */
    public final void mo23336G(AbstractC17989h abstractC17989h) {
        m23429d();
        this.f57280b.add(abstractC17989h);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        m23429d();
        this.f57280b.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(this.f57280b.size(), collection);
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m23429d();
        this.f57280b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        ArrayList arrayList = this.f57280b;
        Object obj = arrayList.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC17989h) {
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                arrayList.set(i10, strM23438B);
            }
            return strM23438B;
        }
        byte[] bArr = (byte[]) obj;
        String str = new String(bArr, C17949K.f57250a);
        C17965S0.b bVar = C17965S0.f57296a;
        if (C17965S0.f57296a.m23396e(bArr, 0, bArr.length)) {
            arrayList.set(i10, str);
        }
        return str;
    }

    @Override // com.google.protobuf.InterfaceC17961Q
    /* JADX INFO: renamed from: h */
    public final List<?> mo23337h() {
        return Collections.unmodifiableList(this.f57280b);
    }

    @Override // com.google.protobuf.C17949K.j
    /* JADX INFO: renamed from: k */
    public final C17949K.j mo23218k(int i10) {
        ArrayList arrayList = this.f57280b;
        if (i10 < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i10);
        arrayList2.addAll(arrayList);
        return new C17959P((ArrayList<Object>) arrayList2);
    }

    @Override // com.google.protobuf.InterfaceC17961Q
    /* JADX INFO: renamed from: o */
    public final InterfaceC17961Q mo23338o() {
        return this.f57326a ? new C17962Q0(this) : this;
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m23429d();
        Object objRemove = this.f57280b.remove(i10);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof AbstractC17989h)) {
            return new String((byte[]) objRemove, C17949K.f57250a);
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) objRemove;
        abstractC17989h.getClass();
        return abstractC17989h.m23438B(C17949K.f57250a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        m23429d();
        Object obj2 = this.f57280b.set(i10, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof AbstractC17989h)) {
            return new String((byte[]) obj2, C17949K.f57250a);
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj2;
        abstractC17989h.getClass();
        return abstractC17989h.m23438B(C17949K.f57250a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f57280b.size();
    }

    @Override // com.google.protobuf.InterfaceC17961Q
    /* JADX INFO: renamed from: t */
    public final AbstractC17989h mo23339t(int i10) {
        AbstractC17989h abstractC17989hM23435f;
        ArrayList arrayList = this.f57280b;
        Object obj = arrayList.get(i10);
        if (obj instanceof AbstractC17989h) {
            abstractC17989hM23435f = (AbstractC17989h) obj;
        } else if (obj instanceof String) {
            abstractC17989hM23435f = AbstractC17989h.m23436g((String) obj);
        } else {
            byte[] bArr = (byte[]) obj;
            AbstractC17989h.h hVar = AbstractC17989h.f57332b;
            abstractC17989hM23435f = AbstractC17989h.m23435f(bArr, 0, bArr.length);
        }
        if (abstractC17989hM23435f != obj) {
            arrayList.set(i10, abstractC17989hM23435f);
        }
        return abstractC17989hM23435f;
    }

    public C17959P(int i10) {
        this((ArrayList<Object>) new ArrayList(i10));
    }

    public C17959P(InterfaceC17961Q interfaceC17961Q) {
        this.f57280b = new ArrayList(interfaceC17961Q.size());
        addAll(interfaceC17961Q);
    }

    @Override // com.google.protobuf.AbstractC17981d, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends String> collection) {
        m23429d();
        if (collection instanceof InterfaceC17961Q) {
            collection = ((InterfaceC17961Q) collection).mo23337h();
        }
        boolean zAddAll = this.f57280b.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    public C17959P(ArrayList<Object> arrayList) {
        this.f57280b = arrayList;
    }
}
