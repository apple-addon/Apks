package com.google.protobuf;

import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17975a.a;
import com.google.protobuf.InterfaceC17994j0;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18026z0<MType extends AbstractC17975a, BType extends AbstractC17975a.a, IType extends InterfaceC17994j0> implements AbstractC17975a.b {

    /* JADX INFO: renamed from: a */
    public AbstractC17945I.c f57984a;

    /* JADX INFO: renamed from: b */
    public List<MType> f57985b;

    /* JADX INFO: renamed from: c */
    public boolean f57986c;

    /* JADX INFO: renamed from: d */
    public ArrayList f57987d;

    /* JADX INFO: renamed from: e */
    public boolean f57988e;

    /* JADX INFO: renamed from: f */
    public b<MType, BType, IType> f57989f;

    /* JADX INFO: renamed from: g */
    public a<MType, BType, IType> f57990g;

    /* JADX INFO: renamed from: h */
    public c<MType, BType, IType> f57991h;

    /* JADX INFO: renamed from: com.google.protobuf.z0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<MType extends AbstractC17975a, BType extends AbstractC17975a.a, IType extends InterfaceC17994j0> extends AbstractList<BType> implements List<BType>, RandomAccess {

        /* JADX INFO: renamed from: a */
        public final C18026z0<MType, BType, IType> f57992a;

        public a(C18026z0<MType, BType, IType> c18026z0) {
            this.f57992a = c18026z0;
        }

        /* JADX INFO: renamed from: d */
        public final void m24012d() {
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i10) {
            return this.f57992a.m24002k(i10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f57992a.f57985b.size();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.z0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<MType extends AbstractC17975a, BType extends AbstractC17975a.a, IType extends InterfaceC17994j0> extends AbstractList<MType> implements List<MType>, RandomAccess {

        /* JADX INFO: renamed from: a */
        public final C18026z0<MType, BType, IType> f57993a;

        public b(C18026z0<MType, BType, IType> c18026z0) {
            this.f57993a = c18026z0;
        }

        /* JADX INFO: renamed from: d */
        public final void m24013d() {
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i10) {
            return this.f57993a.m24004m(i10, false);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f57993a.f57985b.size();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.z0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c<MType extends AbstractC17975a, BType extends AbstractC17975a.a, IType extends InterfaceC17994j0> extends AbstractList<IType> implements List<IType>, RandomAccess {

        /* JADX INFO: renamed from: a */
        public final C18026z0<MType, BType, IType> f57994a;

        public c(C18026z0<MType, BType, IType> c18026z0) {
            this.f57994a = c18026z0;
        }

        /* JADX INFO: renamed from: d */
        public final void m24014d() {
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i10) {
            return this.f57994a.m24006o(i10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f57994a.f57985b.size();
        }
    }

    public C18026z0(List list, boolean z10, AbstractC17945I.c cVar, boolean z11) {
        this.f57985b = list;
        this.f57986c = z10;
        this.f57984a = cVar;
        this.f57988e = z11;
    }

    @Override // com.google.protobuf.AbstractC17975a.b
    /* JADX INFO: renamed from: a */
    public final void mo23145a() {
        m24009r();
    }

    /* JADX INFO: renamed from: b */
    public final void m23993b(Iterable iterable) {
        int size;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AbstractC17975a abstractC17975a = (AbstractC17975a) it.next();
            Charset charset = C17949K.f57250a;
            abstractC17975a.getClass();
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
        m24001j();
        if (size >= 0) {
            List<MType> list = this.f57985b;
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            }
        }
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            m23997f((AbstractC17975a) it2.next());
        }
        m24009r();
        m24008q();
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC17975a.a m23994c(int i10, AbstractC17945I abstractC17945I) {
        m24001j();
        m24000i();
        C17934C0 c17934c0 = new C17934C0(abstractC17945I, this, this.f57988e);
        this.f57985b.add(i10, null);
        this.f57987d.add(i10, c17934c0);
        m24009r();
        m24008q();
        return c17934c0.m23148d();
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC17975a.a m23995d(AbstractC17945I abstractC17945I) {
        m24001j();
        m24000i();
        C17934C0 c17934c0 = new C17934C0(abstractC17945I, this, this.f57988e);
        this.f57985b.add(null);
        this.f57987d.add(c17934c0);
        m24009r();
        m24008q();
        return c17934c0.m23148d();
    }

    /* JADX INFO: renamed from: e */
    public final void m23996e(int i10, AbstractC17975a abstractC17975a) {
        Charset charset = C17949K.f57250a;
        abstractC17975a.getClass();
        m24001j();
        this.f57985b.add(i10, abstractC17975a);
        ArrayList arrayList = this.f57987d;
        if (arrayList != null) {
            arrayList.add(i10, null);
        }
        m24009r();
        m24008q();
    }

    /* JADX INFO: renamed from: f */
    public final void m23997f(AbstractC17975a abstractC17975a) {
        Charset charset = C17949K.f57250a;
        abstractC17975a.getClass();
        m24001j();
        this.f57985b.add(abstractC17975a);
        ArrayList arrayList = this.f57987d;
        if (arrayList != null) {
            arrayList.add(null);
        }
        m24009r();
        m24008q();
    }

    /* JADX INFO: renamed from: g */
    public final List<MType> m23998g() {
        this.f57988e = true;
        boolean z10 = this.f57986c;
        if (!z10 && this.f57987d == null) {
            return this.f57985b;
        }
        if (!z10) {
            for (int i10 = 0; i10 < this.f57985b.size(); i10++) {
                MType mtype = this.f57985b.get(i10);
                C17934C0 c17934c0 = (C17934C0) this.f57987d.get(i10);
                if (c17934c0 == null || c17934c0.m23146b() == mtype) {
                }
            }
            return this.f57985b;
        }
        m24001j();
        for (int i11 = 0; i11 < this.f57985b.size(); i11++) {
            this.f57985b.set(i11, (MType) m24004m(i11, true));
        }
        List<MType> listUnmodifiableList = Collections.unmodifiableList(this.f57985b);
        this.f57985b = listUnmodifiableList;
        this.f57986c = false;
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: h */
    public final void m23999h() {
        this.f57985b = Collections.EMPTY_LIST;
        this.f57986c = false;
        ArrayList<C17934C0> arrayList = this.f57987d;
        if (arrayList != null) {
            for (C17934C0 c17934c0 : arrayList) {
                if (c17934c0 != null) {
                    c17934c0.f57109a = null;
                }
            }
            this.f57987d = null;
        }
        m24009r();
        m24008q();
    }

    /* JADX INFO: renamed from: i */
    public final void m24000i() {
        if (this.f57987d == null) {
            this.f57987d = new ArrayList(this.f57985b.size());
            for (int i10 = 0; i10 < this.f57985b.size(); i10++) {
                this.f57987d.add(null);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m24001j() {
        if (this.f57986c) {
            return;
        }
        this.f57985b = new ArrayList(this.f57985b);
        this.f57986c = true;
    }

    /* JADX INFO: renamed from: k */
    public final BType m24002k(int i10) {
        m24000i();
        C17934C0 c17934c0 = (C17934C0) this.f57987d.get(i10);
        if (c17934c0 == null) {
            C17934C0 c17934c1 = new C17934C0(this.f57985b.get(i10), this, this.f57988e);
            this.f57987d.set(i10, c17934c1);
            c17934c0 = c17934c1;
        }
        return (BType) c17934c0.m23148d();
    }

    /* JADX INFO: renamed from: l */
    public final a m24003l() {
        if (this.f57990g == null) {
            this.f57990g = new a<>(this);
        }
        return this.f57990g;
    }

    /* JADX INFO: renamed from: m */
    public final MType m24004m(int i10, boolean z10) {
        ArrayList arrayList = this.f57987d;
        if (arrayList == null) {
            return this.f57985b.get(i10);
        }
        C17934C0 c17934c0 = (C17934C0) arrayList.get(i10);
        if (c17934c0 == null) {
            return this.f57985b.get(i10);
        }
        return z10 ? (MType) c17934c0.m23146b() : (MType) c17934c0.m23149e();
    }

    /* JADX INFO: renamed from: n */
    public final b m24005n() {
        if (this.f57989f == null) {
            this.f57989f = new b<>(this);
        }
        return this.f57989f;
    }

    /* JADX INFO: renamed from: o */
    public final IType m24006o(int i10) {
        ArrayList arrayList = this.f57987d;
        if (arrayList == null) {
            return this.f57985b.get(i10);
        }
        C17934C0 c17934c0 = (C17934C0) arrayList.get(i10);
        return c17934c0 == null ? this.f57985b.get(i10) : (IType) c17934c0.m23150f();
    }

    /* JADX INFO: renamed from: p */
    public final c m24007p() {
        if (this.f57991h == null) {
            this.f57991h = new c<>(this);
        }
        return this.f57991h;
    }

    /* JADX INFO: renamed from: q */
    public final void m24008q() {
        b<MType, BType, IType> bVar = this.f57989f;
        if (bVar != null) {
            bVar.m24013d();
        }
        a<MType, BType, IType> aVar = this.f57990g;
        if (aVar != null) {
            aVar.m24012d();
        }
        c<MType, BType, IType> cVar = this.f57991h;
        if (cVar != null) {
            cVar.m24014d();
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m24009r() {
        AbstractC17945I.c cVar;
        if (!this.f57988e || (cVar = this.f57984a) == null) {
            return;
        }
        cVar.mo23145a();
        this.f57988e = false;
    }

    /* JADX INFO: renamed from: s */
    public final void m24010s(int i10) {
        C17934C0 c17934c0;
        m24001j();
        this.f57985b.remove(i10);
        ArrayList arrayList = this.f57987d;
        if (arrayList != null && (c17934c0 = (C17934C0) arrayList.remove(i10)) != null) {
            c17934c0.f57109a = null;
        }
        m24009r();
        m24008q();
    }

    /* JADX INFO: renamed from: t */
    public final void m24011t(int i10, AbstractC17975a abstractC17975a) {
        C17934C0 c17934c0;
        Charset charset = C17949K.f57250a;
        abstractC17975a.getClass();
        m24001j();
        this.f57985b.set(i10, abstractC17975a);
        ArrayList arrayList = this.f57987d;
        if (arrayList != null && (c17934c0 = (C17934C0) arrayList.set(i10, null)) != null) {
            c17934c0.f57109a = null;
        }
        m24009r();
        m24008q();
    }
}
