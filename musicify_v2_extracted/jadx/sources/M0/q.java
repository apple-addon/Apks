package M0;

import Ck.W;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Unit;
import kotlin.jvm.internal.C5262f;
import p506z0.K0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class q<T> implements Parcelable, w, List<T>, RandomAccess, p328pi.c {
    public static final Parcelable.Creator<q<Object>> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v f11920a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.ClassLoaderCreator<q<Object>> {
        public static q a(Parcel parcel, ClassLoader classLoader) {
            if (classLoader == null) {
                classLoader = a.class.getClassLoader();
            }
            int i10 = parcel.readInt();
            if (i10 == 0) {
                return new q();
            }
            D0.h hVarQ = D0.l.f2486b.q();
            for (int i11 = 0; i11 < i10; i11++) {
                hVarQ.add(parcel.readValue(classLoader));
            }
            return new q(hVarQ.f());
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final /* bridge */ /* synthetic */ q<Object> createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return a(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i10) {
            return new q[i10];
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return a(parcel, null);
        }
    }

    public q(D0.c cVar) {
        g gVarJ = n.j();
        v vVar = new v(gVarJ.g(), cVar);
        if (!(gVarJ instanceof C1639a)) {
            vVar.f11956b = new v(1, cVar);
        }
        this.f11920a = vVar;
    }

    @Override // M0.w
    public final y L() {
        return this.f11920a;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(T t9) {
        int i10;
        D0.c cVar;
        g gVarJ;
        boolean zB;
        do {
            synchronized (r.f11921a) {
                v vVar = this.f11920a;
                kotlin.jvm.internal.l.e(vVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                v vVar2 = (v) n.h(vVar);
                i10 = vVar2.f11952d;
                cVar = vVar2.f11951c;
                Unit unit = Unit.f62964a;
            }
            kotlin.jvm.internal.l.d(cVar);
            D0.c cVarF = cVar.f(t9);
            if (cVarF.equals(cVar)) {
                return false;
            }
            v vVar3 = this.f11920a;
            kotlin.jvm.internal.l.e(vVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f11908c) {
                gVarJ = n.j();
                zB = r.b((v) n.w(vVar3, this, gVarJ), i10, cVarF, true);
            }
            n.n(gVarJ, this);
        } while (!zB);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection<? extends T> collection) {
        return r.e(this, new p(i10, collection));
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        g gVarJ;
        v vVar = this.f11920a;
        kotlin.jvm.internal.l.e(vVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
        synchronized (n.f11908c) {
            gVarJ = n.j();
            v vVar2 = (v) n.w(vVar, this, gVarJ);
            synchronized (r.f11921a) {
                vVar2.f11951c = D0.l.f2486b;
                vVar2.f11952d++;
                vVar2.f11953e++;
            }
        }
        n.n(gVarJ, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return r.c(this).f11951c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        return r.c(this).f11951c.containsAll(collection);
    }

    @Override // M0.w
    public final void d(y yVar) {
        yVar.f11956b = this.f11920a;
        this.f11920a = (v) yVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void f(int i10, int i11) {
        int i12;
        D0.c cVar;
        g gVarJ;
        boolean zB;
        do {
            synchronized (r.f11921a) {
                v vVar = this.f11920a;
                kotlin.jvm.internal.l.e(vVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                v vVar2 = (v) n.h(vVar);
                i12 = vVar2.f11952d;
                cVar = vVar2.f11951c;
                Unit unit = Unit.f62964a;
            }
            kotlin.jvm.internal.l.d(cVar);
            D0.h hVarQ = cVar.q();
            hVarQ.subList(i10, i11).clear();
            D0.c cVarF = hVarQ.f();
            if (kotlin.jvm.internal.l.c(cVarF, cVar)) {
                return;
            }
            v vVar3 = this.f11920a;
            kotlin.jvm.internal.l.e(vVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f11908c) {
                gVarJ = n.j();
                zB = r.b((v) n.w(vVar3, this, gVarJ), i12, cVarF, true);
            }
            n.n(gVarJ, this);
        } while (!zB);
    }

    @Override // java.util.List
    public final T get(int i10) {
        return (T) r.c(this).f11951c.get(i10);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return r.c(this).f11951c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return r.c(this).f11951c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return r.c(this).f11951c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator() {
        return new u(this, 0);
    }

    @Override // java.util.List
    public final T remove(int i10) {
        int i11;
        D0.c cVar;
        g gVarJ;
        boolean zB;
        T t9 = get(i10);
        do {
            synchronized (r.f11921a) {
                v vVar = this.f11920a;
                kotlin.jvm.internal.l.e(vVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                v vVar2 = (v) n.h(vVar);
                i11 = vVar2.f11952d;
                cVar = vVar2.f11951c;
                Unit unit = Unit.f62964a;
            }
            kotlin.jvm.internal.l.d(cVar);
            D0.c cVarU = cVar.u(i10);
            if (cVarU.equals(cVar)) {
                break;
            }
            v vVar3 = this.f11920a;
            kotlin.jvm.internal.l.e(vVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f11908c) {
                gVarJ = n.j();
                zB = r.b((v) n.w(vVar3, this, gVarJ), i11, cVarU, true);
            }
            n.n(gVarJ, this);
        } while (!zB);
        return t9;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        int i10;
        D0.c cVar;
        g gVarJ;
        boolean zB;
        int i11 = 0;
        do {
            synchronized (r.f11921a) {
                v vVar = this.f11920a;
                kotlin.jvm.internal.l.e(vVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                v vVar2 = (v) n.h(vVar);
                i10 = vVar2.f11952d;
                cVar = vVar2.f11951c;
                Unit unit = Unit.f62964a;
            }
            kotlin.jvm.internal.l.d(cVar);
            cVar.getClass();
            D0.c cVarS = cVar.s(new D0.b(collection, i11));
            if (kotlin.jvm.internal.l.c(cVarS, cVar)) {
                return false;
            }
            v vVar3 = this.f11920a;
            kotlin.jvm.internal.l.e(vVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f11908c) {
                gVarJ = n.j();
                zB = r.b((v) n.w(vVar3, this, gVarJ), i10, cVarS, true);
            }
            n.n(gVarJ, this);
        } while (!zB);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        return r.e(this, new W(collection, 1));
    }

    @Override // java.util.List
    public final T set(int i10, T t9) {
        int i11;
        D0.c cVar;
        g gVarJ;
        boolean zB;
        T t10 = get(i10);
        do {
            synchronized (r.f11921a) {
                v vVar = this.f11920a;
                kotlin.jvm.internal.l.e(vVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                v vVar2 = (v) n.h(vVar);
                i11 = vVar2.f11952d;
                cVar = vVar2.f11951c;
                Unit unit = Unit.f62964a;
            }
            kotlin.jvm.internal.l.d(cVar);
            D0.c cVarY = cVar.y(i10, t9);
            if (cVarY.equals(cVar)) {
                break;
            }
            v vVar3 = this.f11920a;
            kotlin.jvm.internal.l.e(vVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f11908c) {
                gVarJ = n.j();
                zB = r.b((v) n.w(vVar3, this, gVarJ), i11, cVarY, false);
            }
            n.n(gVarJ, this);
        } while (!zB);
        return t10;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return r.c(this).f11951c.size();
    }

    @Override // java.util.List
    public final List<T> subList(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= size())) {
            K0.a("fromIndex or toIndex are out of bounds");
        }
        return new z(this, i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return C5262f.a(this);
    }

    public final String toString() {
        v vVar = this.f11920a;
        kotlin.jvm.internal.l.e(vVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((v) n.h(vVar)).f11951c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        D0.c cVar = r.c(this).f11951c;
        int size = cVar.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeValue(cVar.get(i11));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends T> collection) {
        int i10;
        D0.c cVar;
        g gVarJ;
        boolean zB;
        do {
            synchronized (r.f11921a) {
                v vVar = this.f11920a;
                kotlin.jvm.internal.l.e(vVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                v vVar2 = (v) n.h(vVar);
                i10 = vVar2.f11952d;
                cVar = vVar2.f11951c;
                Unit unit = Unit.f62964a;
            }
            kotlin.jvm.internal.l.d(cVar);
            D0.c cVarG = cVar.g(collection);
            if (kotlin.jvm.internal.l.c(cVarG, cVar)) {
                return false;
            }
            v vVar3 = this.f11920a;
            kotlin.jvm.internal.l.e(vVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f11908c) {
                gVarJ = n.j();
                zB = r.b((v) n.w(vVar3, this, gVarJ), i10, cVarG, true);
            }
            n.n(gVarJ, this);
        } while (!zB);
        return true;
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator(int i10) {
        return new u(this, i10);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) C5262f.b(this, tArr);
    }

    public q() {
        this(D0.l.f2486b);
    }

    @Override // java.util.List
    public final void add(int i10, T t9) {
        int i11;
        D0.c cVar;
        g gVarJ;
        boolean zB;
        do {
            synchronized (r.f11921a) {
                v vVar = this.f11920a;
                kotlin.jvm.internal.l.e(vVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                v vVar2 = (v) n.h(vVar);
                i11 = vVar2.f11952d;
                cVar = vVar2.f11951c;
                Unit unit = Unit.f62964a;
            }
            kotlin.jvm.internal.l.d(cVar);
            D0.c cVarE = cVar.e(i10, t9);
            if (cVarE.equals(cVar)) {
                return;
            }
            v vVar3 = this.f11920a;
            kotlin.jvm.internal.l.e(vVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f11908c) {
                gVarJ = n.j();
                zB = r.b((v) n.w(vVar3, this, gVarJ), i11, cVarE, true);
            }
            n.n(gVarJ, this);
        } while (!zB);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i10;
        D0.c cVar;
        g gVarJ;
        boolean zB;
        do {
            synchronized (r.f11921a) {
                v vVar = this.f11920a;
                kotlin.jvm.internal.l.e(vVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                v vVar2 = (v) n.h(vVar);
                i10 = vVar2.f11952d;
                cVar = vVar2.f11951c;
                Unit unit = Unit.f62964a;
            }
            kotlin.jvm.internal.l.d(cVar);
            int iIndexOf = cVar.indexOf(obj);
            D0.c cVarU = iIndexOf != -1 ? cVar.u(iIndexOf) : cVar;
            if (kotlin.jvm.internal.l.c(cVarU, cVar)) {
                return false;
            }
            v vVar3 = this.f11920a;
            kotlin.jvm.internal.l.e(vVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f11908c) {
                gVarJ = n.j();
                zB = r.b((v) n.w(vVar3, this, gVarJ), i10, cVarU, true);
            }
            n.n(gVarJ, this);
        } while (!zB);
        return true;
    }
}
