package com.google.protobuf;

import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4876a.AbstractC0645a;
import com.google.protobuf.InterfaceC4895j0;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z0<MType extends AbstractC4876a, BType extends AbstractC4876a.AbstractC0645a, IType extends InterfaceC4895j0> implements AbstractC4876a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I.c f56487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<MType> f56488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f56489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f56490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f56491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b<MType, BType, IType> f56492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a<MType, BType, IType> f56493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c<MType, BType, IType> f56494h;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<MType extends AbstractC4876a, BType extends AbstractC4876a.AbstractC0645a, IType extends InterfaceC4895j0> extends AbstractList<BType> implements List<BType>, RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z0<MType, BType, IType> f56495a;

        public a(z0<MType, BType, IType> z0Var) {
            this.f56495a = z0Var;
        }

        public final void d() {
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i10) {
            return this.f56495a.k(i10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f56495a.f56488b.size();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<MType extends AbstractC4876a, BType extends AbstractC4876a.AbstractC0645a, IType extends InterfaceC4895j0> extends AbstractList<MType> implements List<MType>, RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z0<MType, BType, IType> f56496a;

        public b(z0<MType, BType, IType> z0Var) {
            this.f56496a = z0Var;
        }

        public final void d() {
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i10) {
            return this.f56496a.m(i10, false);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f56496a.f56488b.size();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c<MType extends AbstractC4876a, BType extends AbstractC4876a.AbstractC0645a, IType extends InterfaceC4895j0> extends AbstractList<IType> implements List<IType>, RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z0<MType, BType, IType> f56497a;

        public c(z0<MType, BType, IType> z0Var) {
            this.f56497a = z0Var;
        }

        public final void d() {
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i10) {
            return this.f56497a.o(i10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f56497a.f56488b.size();
        }
    }

    public z0(List list, boolean z10, I.c cVar, boolean z11) {
        this.f56488b = list;
        this.f56489c = z10;
        this.f56487a = cVar;
        this.f56491e = z11;
    }

    @Override // com.google.protobuf.AbstractC4876a.b
    public final void a() {
        r();
    }

    public final void b(Iterable iterable) {
        int size;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AbstractC4876a abstractC4876a = (AbstractC4876a) it.next();
            Charset charset = K.f55772a;
            abstractC4876a.getClass();
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.isEmpty()) {
                return;
            } else {
                size = collection.size();
            }
        } else {
            size = -1;
        }
        j();
        if (size >= 0) {
            List<MType> list = this.f56488b;
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            }
        }
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            f((AbstractC4876a) it2.next());
        }
        r();
        q();
    }

    public final AbstractC4876a.AbstractC0645a c(int i10, I i11) {
        j();
        i();
        C0 c10 = new C0(i11, this, this.f56491e);
        this.f56488b.add(i10, null);
        this.f56490d.add(i10, c10);
        r();
        q();
        return c10.d();
    }

    public final AbstractC4876a.AbstractC0645a d(I i10) {
        j();
        i();
        C0 c10 = new C0(i10, this, this.f56491e);
        this.f56488b.add(null);
        this.f56490d.add(c10);
        r();
        q();
        return c10.d();
    }

    public final void e(int i10, AbstractC4876a abstractC4876a) {
        Charset charset = K.f55772a;
        abstractC4876a.getClass();
        j();
        this.f56488b.add(i10, abstractC4876a);
        ArrayList arrayList = this.f56490d;
        if (arrayList != null) {
            arrayList.add(i10, null);
        }
        r();
        q();
    }

    public final void f(AbstractC4876a abstractC4876a) {
        Charset charset = K.f55772a;
        abstractC4876a.getClass();
        j();
        this.f56488b.add(abstractC4876a);
        ArrayList arrayList = this.f56490d;
        if (arrayList != null) {
            arrayList.add(null);
        }
        r();
        q();
    }

    public final List<MType> g() {
        this.f56491e = true;
        boolean z10 = this.f56489c;
        if (!z10 && this.f56490d == null) {
            return this.f56488b;
        }
        if (!z10) {
            for (int i10 = 0; i10 < this.f56488b.size(); i10++) {
                MType mtype = this.f56488b.get(i10);
                C0 c10 = (C0) this.f56490d.get(i10);
                if (c10 == null || c10.b() == mtype) {
                }
            }
            return this.f56488b;
        }
        j();
        for (int i11 = 0; i11 < this.f56488b.size(); i11++) {
            this.f56488b.set(i11, (MType) m(i11, true));
        }
        List<MType> listUnmodifiableList = Collections.unmodifiableList(this.f56488b);
        this.f56488b = listUnmodifiableList;
        this.f56489c = false;
        return listUnmodifiableList;
    }

    public final void h() {
        this.f56488b = Collections.EMPTY_LIST;
        this.f56489c = false;
        ArrayList<C0> arrayList = this.f56490d;
        if (arrayList != null) {
            for (C0 c10 : arrayList) {
                if (c10 != null) {
                    c10.f55632a = null;
                }
            }
            this.f56490d = null;
        }
        r();
        q();
    }

    public final void i() {
        if (this.f56490d == null) {
            this.f56490d = new ArrayList(this.f56488b.size());
            for (int i10 = 0; i10 < this.f56488b.size(); i10++) {
                this.f56490d.add(null);
            }
        }
    }

    public final void j() {
        if (this.f56489c) {
            return;
        }
        this.f56488b = new ArrayList(this.f56488b);
        this.f56489c = true;
    }

    public final BType k(int i10) {
        i();
        C0 c10 = (C0) this.f56490d.get(i10);
        if (c10 == null) {
            C0 c11 = new C0(this.f56488b.get(i10), this, this.f56491e);
            this.f56490d.set(i10, c11);
            c10 = c11;
        }
        return (BType) c10.d();
    }

    public final a l() {
        if (this.f56493g == null) {
            this.f56493g = new a<>(this);
        }
        return this.f56493g;
    }

    public final MType m(int i10, boolean z10) {
        ArrayList arrayList = this.f56490d;
        if (arrayList == null) {
            return this.f56488b.get(i10);
        }
        C0 c10 = (C0) arrayList.get(i10);
        if (c10 == null) {
            return this.f56488b.get(i10);
        }
        return z10 ? (MType) c10.b() : (MType) c10.e();
    }

    public final b n() {
        if (this.f56492f == null) {
            this.f56492f = new b<>(this);
        }
        return this.f56492f;
    }

    public final IType o(int i10) {
        ArrayList arrayList = this.f56490d;
        if (arrayList == null) {
            return this.f56488b.get(i10);
        }
        C0 c10 = (C0) arrayList.get(i10);
        return c10 == null ? this.f56488b.get(i10) : (IType) c10.f();
    }

    public final c p() {
        if (this.f56494h == null) {
            this.f56494h = new c<>(this);
        }
        return this.f56494h;
    }

    public final void q() {
        b<MType, BType, IType> bVar = this.f56492f;
        if (bVar != null) {
            bVar.d();
        }
        a<MType, BType, IType> aVar = this.f56493g;
        if (aVar != null) {
            aVar.d();
        }
        c<MType, BType, IType> cVar = this.f56494h;
        if (cVar != null) {
            cVar.d();
        }
    }

    public final void r() {
        I.c cVar;
        if (!this.f56491e || (cVar = this.f56487a) == null) {
            return;
        }
        cVar.a();
        this.f56491e = false;
    }

    public final void s(int i10) {
        C0 c10;
        j();
        this.f56488b.remove(i10);
        ArrayList arrayList = this.f56490d;
        if (arrayList != null && (c10 = (C0) arrayList.remove(i10)) != null) {
            c10.f55632a = null;
        }
        r();
        q();
    }

    public final void t(int i10, AbstractC4876a abstractC4876a) {
        C0 c10;
        Charset charset = K.f55772a;
        abstractC4876a.getClass();
        j();
        this.f56488b.set(i10, abstractC4876a);
        ArrayList arrayList = this.f56490d;
        if (arrayList != null && (c10 = (C0) arrayList.set(i10, null)) != null) {
            c10.f55632a = null;
        }
        r();
        q();
    }
}
