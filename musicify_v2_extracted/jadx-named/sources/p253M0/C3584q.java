package p253M0;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Unit;
import kotlin.jvm.internal.C19975f;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0674W;
import p066D0.AbstractC0733c;
import p066D0.C0732b;
import p066D0.C0738h;
import p066D0.C0742l;
import p819pi.InterfaceC21667c;
import p984z0.C25535K0;

/* JADX INFO: renamed from: M0.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C3584q<T> implements Parcelable, InterfaceC3590w, List<T>, RandomAccess, InterfaceC21667c {
    public static final Parcelable.Creator<C3584q<Object>> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public C3589v f12060a;

    /* JADX INFO: renamed from: M0.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.ClassLoaderCreator<C3584q<Object>> {
        /* JADX INFO: renamed from: a */
        public static C3584q m5555a(Parcel parcel, ClassLoader classLoader) {
            if (classLoader == null) {
                classLoader = a.class.getClassLoader();
            }
            int i10 = parcel.readInt();
            if (i10 == 0) {
                return new C3584q();
            }
            C0738h c0738hMo1302q = C0742l.f2485b.mo1302q();
            for (int i11 = 0; i11 < i10; i11++) {
                c0738hMo1302q.add(parcel.readValue(classLoader));
            }
            return new C3584q(c0738hMo1302q.m1341f());
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final /* bridge */ /* synthetic */ C3584q<Object> createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return m5555a(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i10) {
            return new C3584q[i10];
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return m5555a(parcel, null);
        }
    }

    public C3584q(AbstractC0733c abstractC0733c) {
        AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
        C3589v c3589v = new C3589v(abstractC3574gM5537j.mo5487g(), abstractC0733c);
        if (!(abstractC3574gM5537j instanceof C3568a)) {
            c3589v.f12097b = new C3589v(1, abstractC0733c);
        }
        this.f12060a = c3589v;
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: L */
    public final AbstractC3592y mo5552L() {
        return this.f12060a;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(T t9) {
        int i10;
        AbstractC0733c abstractC0733c;
        AbstractC3574g abstractC3574gM5537j;
        boolean zM5557b;
        do {
            synchronized (C3585r.f12061a) {
                C3589v c3589v = this.f12060a;
                C19981l.m26523e(c3589v, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C3589v c3589v2 = (C3589v) C3581n.m5535h(c3589v);
                i10 = c3589v2.f12093d;
                abstractC0733c = c3589v2.f12092c;
                Unit unit = Unit.f64582a;
            }
            C19981l.m26522d(abstractC0733c);
            AbstractC0733c abstractC0733cMo1300f = abstractC0733c.mo1300f(t9);
            if (abstractC0733cMo1300f.equals(abstractC0733c)) {
                return false;
            }
            C3589v c3589v3 = this.f12060a;
            C19981l.m26523e(c3589v3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (C3581n.f12048c) {
                abstractC3574gM5537j = C3581n.m5537j();
                zM5557b = C3585r.m5557b((C3589v) C3581n.m5550w(c3589v3, this, abstractC3574gM5537j), i10, abstractC0733cMo1300f, true);
            }
            C3581n.m5541n(abstractC3574gM5537j, this);
        } while (!zM5557b);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection<? extends T> collection) {
        return C3585r.m5560e(this, new C3583p(i10, collection));
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        AbstractC3574g abstractC3574gM5537j;
        C3589v c3589v = this.f12060a;
        C19981l.m26523e(c3589v, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
        synchronized (C3581n.f12048c) {
            abstractC3574gM5537j = C3581n.m5537j();
            C3589v c3589v2 = (C3589v) C3581n.m5550w(c3589v, this, abstractC3574gM5537j);
            synchronized (C3585r.f12061a) {
                c3589v2.f12092c = C0742l.f2485b;
                c3589v2.f12093d++;
                c3589v2.f12094e++;
            }
        }
        C3581n.m5541n(abstractC3574gM5537j, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return C3585r.m5558c(this).f12092c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        return C3585r.m5558c(this).f12092c.containsAll(collection);
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: d */
    public final void mo5553d(AbstractC3592y abstractC3592y) {
        abstractC3592y.f12097b = this.f12060a;
        this.f12060a = (C3589v) abstractC3592y;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public final void m5554f(int i10, int i11) {
        int i12;
        AbstractC0733c abstractC0733c;
        AbstractC3574g abstractC3574gM5537j;
        boolean zM5557b;
        do {
            synchronized (C3585r.f12061a) {
                C3589v c3589v = this.f12060a;
                C19981l.m26523e(c3589v, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C3589v c3589v2 = (C3589v) C3581n.m5535h(c3589v);
                i12 = c3589v2.f12093d;
                abstractC0733c = c3589v2.f12092c;
                Unit unit = Unit.f64582a;
            }
            C19981l.m26522d(abstractC0733c);
            C0738h c0738hMo1302q = abstractC0733c.mo1302q();
            c0738hMo1302q.subList(i10, i11).clear();
            AbstractC0733c abstractC0733cM1341f = c0738hMo1302q.m1341f();
            if (C19981l.m26521c(abstractC0733cM1341f, abstractC0733c)) {
                return;
            }
            C3589v c3589v3 = this.f12060a;
            C19981l.m26523e(c3589v3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (C3581n.f12048c) {
                abstractC3574gM5537j = C3581n.m5537j();
                zM5557b = C3585r.m5557b((C3589v) C3581n.m5550w(c3589v3, this, abstractC3574gM5537j), i12, abstractC0733cM1341f, true);
            }
            C3581n.m5541n(abstractC3574gM5537j, this);
        } while (!zM5557b);
    }

    @Override // java.util.List
    public final T get(int i10) {
        return (T) C3585r.m5558c(this).f12092c.get(i10);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return C3585r.m5558c(this).f12092c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return C3585r.m5558c(this).f12092c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return C3585r.m5558c(this).f12092c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator() {
        return new C3588u(this, 0);
    }

    @Override // java.util.List
    public final T remove(int i10) {
        int i11;
        AbstractC0733c abstractC0733c;
        AbstractC3574g abstractC3574gM5537j;
        boolean zM5557b;
        T t9 = get(i10);
        do {
            synchronized (C3585r.f12061a) {
                C3589v c3589v = this.f12060a;
                C19981l.m26523e(c3589v, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C3589v c3589v2 = (C3589v) C3581n.m5535h(c3589v);
                i11 = c3589v2.f12093d;
                abstractC0733c = c3589v2.f12092c;
                Unit unit = Unit.f64582a;
            }
            C19981l.m26522d(abstractC0733c);
            AbstractC0733c abstractC0733cMo1304u = abstractC0733c.mo1304u(i10);
            if (abstractC0733cMo1304u.equals(abstractC0733c)) {
                break;
            }
            C3589v c3589v3 = this.f12060a;
            C19981l.m26523e(c3589v3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (C3581n.f12048c) {
                abstractC3574gM5537j = C3581n.m5537j();
                zM5557b = C3585r.m5557b((C3589v) C3581n.m5550w(c3589v3, this, abstractC3574gM5537j), i11, abstractC0733cMo1304u, true);
            }
            C3581n.m5541n(abstractC3574gM5537j, this);
        } while (!zM5557b);
        return t9;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        int i10;
        AbstractC0733c abstractC0733c;
        AbstractC3574g abstractC3574gM5537j;
        boolean zM5557b;
        int i11 = 0;
        do {
            synchronized (C3585r.f12061a) {
                C3589v c3589v = this.f12060a;
                C19981l.m26523e(c3589v, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C3589v c3589v2 = (C3589v) C3581n.m5535h(c3589v);
                i10 = c3589v2.f12093d;
                abstractC0733c = c3589v2.f12092c;
                Unit unit = Unit.f64582a;
            }
            C19981l.m26522d(abstractC0733c);
            abstractC0733c.getClass();
            AbstractC0733c abstractC0733cMo1303s = abstractC0733c.mo1303s(new C0732b(collection, i11));
            if (C19981l.m26521c(abstractC0733cMo1303s, abstractC0733c)) {
                return false;
            }
            C3589v c3589v3 = this.f12060a;
            C19981l.m26523e(c3589v3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (C3581n.f12048c) {
                abstractC3574gM5537j = C3581n.m5537j();
                zM5557b = C3585r.m5557b((C3589v) C3581n.m5550w(c3589v3, this, abstractC3574gM5537j), i10, abstractC0733cMo1303s, true);
            }
            C3581n.m5541n(abstractC3574gM5537j, this);
        } while (!zM5557b);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        return C3585r.m5560e(this, new C0674W(collection, 1));
    }

    @Override // java.util.List
    public final T set(int i10, T t9) {
        int i11;
        AbstractC0733c abstractC0733c;
        AbstractC3574g abstractC3574gM5537j;
        boolean zM5557b;
        T t10 = get(i10);
        do {
            synchronized (C3585r.f12061a) {
                C3589v c3589v = this.f12060a;
                C19981l.m26523e(c3589v, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C3589v c3589v2 = (C3589v) C3581n.m5535h(c3589v);
                i11 = c3589v2.f12093d;
                abstractC0733c = c3589v2.f12092c;
                Unit unit = Unit.f64582a;
            }
            C19981l.m26522d(abstractC0733c);
            AbstractC0733c abstractC0733cMo1305y = abstractC0733c.mo1305y(i10, t9);
            if (abstractC0733cMo1305y.equals(abstractC0733c)) {
                break;
            }
            C3589v c3589v3 = this.f12060a;
            C19981l.m26523e(c3589v3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (C3581n.f12048c) {
                abstractC3574gM5537j = C3581n.m5537j();
                zM5557b = C3585r.m5557b((C3589v) C3581n.m5550w(c3589v3, this, abstractC3574gM5537j), i11, abstractC0733cMo1305y, false);
            }
            C3581n.m5541n(abstractC3574gM5537j, this);
        } while (!zM5557b);
        return t10;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return C3585r.m5558c(this).f12092c.size();
    }

    @Override // java.util.List
    public final List<T> subList(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= size())) {
            C25535K0.m31694a("fromIndex or toIndex are out of bounds");
        }
        return new C3593z(this, i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return C19975f.m26517a(this);
    }

    public final String toString() {
        C3589v c3589v = this.f12060a;
        C19981l.m26523e(c3589v, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((C3589v) C3581n.m5535h(c3589v)).f12092c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        AbstractC0733c abstractC0733c = C3585r.m5558c(this).f12092c;
        int size = abstractC0733c.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeValue(abstractC0733c.get(i11));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends T> collection) {
        int i10;
        AbstractC0733c abstractC0733c;
        AbstractC3574g abstractC3574gM5537j;
        boolean zM5557b;
        do {
            synchronized (C3585r.f12061a) {
                C3589v c3589v = this.f12060a;
                C19981l.m26523e(c3589v, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C3589v c3589v2 = (C3589v) C3581n.m5535h(c3589v);
                i10 = c3589v2.f12093d;
                abstractC0733c = c3589v2.f12092c;
                Unit unit = Unit.f64582a;
            }
            C19981l.m26522d(abstractC0733c);
            AbstractC0733c abstractC0733cMo1301g = abstractC0733c.mo1301g(collection);
            if (C19981l.m26521c(abstractC0733cMo1301g, abstractC0733c)) {
                return false;
            }
            C3589v c3589v3 = this.f12060a;
            C19981l.m26523e(c3589v3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (C3581n.f12048c) {
                abstractC3574gM5537j = C3581n.m5537j();
                zM5557b = C3585r.m5557b((C3589v) C3581n.m5550w(c3589v3, this, abstractC3574gM5537j), i10, abstractC0733cMo1301g, true);
            }
            C3581n.m5541n(abstractC3574gM5537j, this);
        } while (!zM5557b);
        return true;
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator(int i10) {
        return new C3588u(this, i10);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) C19975f.m26518b(this, tArr);
    }

    public C3584q() {
        this(C0742l.f2485b);
    }

    @Override // java.util.List
    public final void add(int i10, T t9) {
        int i11;
        AbstractC0733c abstractC0733c;
        AbstractC3574g abstractC3574gM5537j;
        boolean zM5557b;
        do {
            synchronized (C3585r.f12061a) {
                C3589v c3589v = this.f12060a;
                C19981l.m26523e(c3589v, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C3589v c3589v2 = (C3589v) C3581n.m5535h(c3589v);
                i11 = c3589v2.f12093d;
                abstractC0733c = c3589v2.f12092c;
                Unit unit = Unit.f64582a;
            }
            C19981l.m26522d(abstractC0733c);
            AbstractC0733c abstractC0733cMo1299e = abstractC0733c.mo1299e(i10, t9);
            if (abstractC0733cMo1299e.equals(abstractC0733c)) {
                return;
            }
            C3589v c3589v3 = this.f12060a;
            C19981l.m26523e(c3589v3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (C3581n.f12048c) {
                abstractC3574gM5537j = C3581n.m5537j();
                zM5557b = C3585r.m5557b((C3589v) C3581n.m5550w(c3589v3, this, abstractC3574gM5537j), i11, abstractC0733cMo1299e, true);
            }
            C3581n.m5541n(abstractC3574gM5537j, this);
        } while (!zM5557b);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i10;
        AbstractC0733c abstractC0733c;
        AbstractC3574g abstractC3574gM5537j;
        boolean zM5557b;
        do {
            synchronized (C3585r.f12061a) {
                C3589v c3589v = this.f12060a;
                C19981l.m26523e(c3589v, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C3589v c3589v2 = (C3589v) C3581n.m5535h(c3589v);
                i10 = c3589v2.f12093d;
                abstractC0733c = c3589v2.f12092c;
                Unit unit = Unit.f64582a;
            }
            C19981l.m26522d(abstractC0733c);
            int iIndexOf = abstractC0733c.indexOf(obj);
            AbstractC0733c abstractC0733cMo1304u = iIndexOf != -1 ? abstractC0733c.mo1304u(iIndexOf) : abstractC0733c;
            if (C19981l.m26521c(abstractC0733cMo1304u, abstractC0733c)) {
                return false;
            }
            C3589v c3589v3 = this.f12060a;
            C19981l.m26523e(c3589v3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (C3581n.f12048c) {
                abstractC3574gM5537j = C3581n.m5537j();
                zM5557b = C3585r.m5557b((C3589v) C3581n.m5550w(c3589v3, this, abstractC3574gM5537j), i10, abstractC0733cMo1304u, true);
            }
            C3581n.m5541n(abstractC3574gM5537j, this);
        } while (!zM5557b);
        return true;
    }
}
