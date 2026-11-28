package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17710D extends AbstractC17736c<String> implements InterfaceC17711E, RandomAccess {

    /* JADX INFO: renamed from: b */
    public final ArrayList f56853b;

    static {
        new C17710D(10).f56893a = false;
    }

    public C17710D(int i10) {
        this((ArrayList<Object>) new ArrayList(i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17711E
    /* JADX INFO: renamed from: C */
    public final Object mo22601C(int i10) {
        return this.f56853b.get(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17711E
    /* JADX INFO: renamed from: D0 */
    public final void mo22602D0(AbstractC17746h abstractC17746h) {
        m22688d();
        this.f56853b.add(abstractC17746h);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        m22688d();
        this.f56853b.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(this.f56853b.size(), collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m22688d();
        this.f56853b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        ArrayList arrayList = this.f56853b;
        Object obj = arrayList.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC17746h) {
            AbstractC17746h abstractC17746h = (AbstractC17746h) obj;
            abstractC17746h.getClass();
            String strMo22795A = abstractC17746h.size() == 0 ? "" : abstractC17746h.mo22795A(C17776y.f57012a);
            if (abstractC17746h.mo22800q()) {
                arrayList.set(i10, strMo22795A);
            }
            return strMo22795A;
        }
        byte[] bArr = (byte[]) obj;
        String str = new String(bArr, C17776y.f57012a);
        C17765q0.b bVar = C17765q0.f56992a;
        if (C17765q0.f56992a.m22981c(bArr, 0, bArr.length)) {
            arrayList.set(i10, str);
        }
        return str;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17711E
    /* JADX INFO: renamed from: h */
    public final List<?> mo22603h() {
        return Collections.unmodifiableList(this.f56853b);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C17776y.d
    /* JADX INFO: renamed from: k */
    public final C17776y.d mo22604k(int i10) {
        ArrayList arrayList = this.f56853b;
        if (i10 < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i10);
        arrayList2.addAll(arrayList);
        return new C17710D((ArrayList<Object>) arrayList2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17711E
    /* JADX INFO: renamed from: o */
    public final InterfaceC17711E mo22605o() {
        return this.f56893a ? new C17761o0(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m22688d();
        Object objRemove = this.f56853b.remove(i10);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof AbstractC17746h)) {
            return new String((byte[]) objRemove, C17776y.f57012a);
        }
        AbstractC17746h abstractC17746h = (AbstractC17746h) objRemove;
        abstractC17746h.getClass();
        return abstractC17746h.size() == 0 ? "" : abstractC17746h.mo22795A(C17776y.f57012a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        m22688d();
        Object obj2 = this.f56853b.set(i10, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof AbstractC17746h)) {
            return new String((byte[]) obj2, C17776y.f57012a);
        }
        AbstractC17746h abstractC17746h = (AbstractC17746h) obj2;
        abstractC17746h.getClass();
        return abstractC17746h.size() == 0 ? "" : abstractC17746h.mo22795A(C17776y.f57012a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f56853b.size();
    }

    public C17710D(ArrayList<Object> arrayList) {
        this.f56853b = arrayList;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17736c, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends String> collection) {
        m22688d();
        if (collection instanceof InterfaceC17711E) {
            collection = ((InterfaceC17711E) collection).mo22603h();
        }
        boolean zAddAll = this.f56853b.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
