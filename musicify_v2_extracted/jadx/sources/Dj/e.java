package Dj;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.C5258b;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.l;
import p042bi.AbstractC3145i;
import p042bi.L;
import p042bi.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> extends AbstractC3145i<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f2984c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2986b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C5258b f2987a;

        public a(T[] array) {
            l.g(array, "array");
            this.f2987a = D1.c.s(array);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f2987a.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            return (T) this.f2987a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f2988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2989b = true;

        public b(T t9) {
            this.f2988a = t9;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f2989b;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.f2989b) {
                throw new NoSuchElementException();
            }
            this.f2989b = false;
            return this.f2988a;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(T t9) {
        Object obj;
        if (d() == 0) {
            this.f2985a = t9;
        } else if (d() == 1) {
            if (l.c(this.f2985a, t9)) {
                return false;
            }
            this.f2985a = new Object[]{this.f2985a, t9};
        } else if (d() < 5) {
            Object obj2 = this.f2985a;
            l.e(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj2;
            if (n.N(objArr, t9)) {
                return false;
            }
            if (d() == 4) {
                LinkedHashSet linkedHashSetQ = L.q(Arrays.copyOf(objArr, objArr.length));
                linkedHashSetQ.add(t9);
                obj = linkedHashSetQ;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, d() + 1);
                l.f(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = t9;
                obj = objArrCopyOf;
            }
            this.f2985a = obj;
        } else {
            Object obj3 = this.f2985a;
            l.e(obj3, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!J.c(obj3).add(t9)) {
                return false;
            }
        }
        this.f2986b = d() + 1;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f2985a = null;
        this.f2986b = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (d() == 0) {
            return false;
        }
        if (d() == 1) {
            return l.c(this.f2985a, obj);
        }
        if (d() < 5) {
            Object obj2 = this.f2985a;
            l.e(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return n.N((Object[]) obj2, obj);
        }
        Object obj3 = this.f2985a;
        l.e(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // p042bi.AbstractC3145i
    public final int d() {
        return this.f2986b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<T> iterator() {
        int i10 = this.f2986b;
        if (i10 == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        if (i10 == 1) {
            return new b(this.f2985a);
        }
        if (i10 < 5) {
            Object obj = this.f2985a;
            l.e(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new a((Object[]) obj);
        }
        Object obj2 = this.f2985a;
        l.e(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return J.c(obj2).iterator();
    }
}
