package p085Dj;

import bi.AbstractC10070i;
import bi.C10060L;
import bi.C10075n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Dj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0908e<T> extends AbstractC10070i<T> {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f2987c = 0;

    /* JADX INFO: renamed from: a */
    public Object f2988a;

    /* JADX INFO: renamed from: b */
    public int f2989b;

    /* JADX INFO: renamed from: Dj.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Iterator<T>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final C19971b f2990a;

        public a(T[] array) {
            C19981l.m26525g(array, "array");
            this.f2990a = C0748c.m1378s(array);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f2990a.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            return (T) this.f2990a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: Dj.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Iterator<T>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final T f2991a;

        /* JADX INFO: renamed from: b */
        public boolean f2992b = true;

        public b(T t9) {
            this.f2991a = t9;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f2992b;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.f2992b) {
                throw new NoSuchElementException();
            }
            this.f2992b = false;
            return this.f2991a;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(T t9) {
        Object obj;
        if (mo1568d() == 0) {
            this.f2988a = t9;
        } else if (mo1568d() == 1) {
            if (C19981l.m26521c(this.f2988a, t9)) {
                return false;
            }
            this.f2988a = new Object[]{this.f2988a, t9};
        } else if (mo1568d() < 5) {
            Object obj2 = this.f2988a;
            C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj2;
            if (C10075n.m14354N(objArr, t9)) {
                return false;
            }
            if (mo1568d() == 4) {
                LinkedHashSet linkedHashSetM14334q = C10060L.m14334q(Arrays.copyOf(objArr, objArr.length));
                linkedHashSetM14334q.add(t9);
                obj = linkedHashSetM14334q;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, mo1568d() + 1);
                C19981l.m26524f(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = t9;
                obj = objArrCopyOf;
            }
            this.f2988a = obj;
        } else {
            Object obj3 = this.f2988a;
            C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!C19968J.m26505c(obj3).add(t9)) {
                return false;
            }
        }
        this.f2989b = mo1568d() + 1;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f2988a = null;
        this.f2989b = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (mo1568d() == 0) {
            return false;
        }
        if (mo1568d() == 1) {
            return C19981l.m26521c(this.f2988a, obj);
        }
        if (mo1568d() < 5) {
            Object obj2 = this.f2988a;
            C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return C10075n.m14354N((Object[]) obj2, obj);
        }
        Object obj3 = this.f2988a;
        C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // bi.AbstractC10070i
    /* JADX INFO: renamed from: d */
    public final int mo1568d() {
        return this.f2989b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<T> iterator() {
        int i10 = this.f2989b;
        if (i10 == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        if (i10 == 1) {
            return new b(this.f2988a);
        }
        if (i10 < 5) {
            Object obj = this.f2988a;
            C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new a((Object[]) obj);
        }
        Object obj2 = this.f2988a;
        C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return C19968J.m26505c(obj2).iterator();
    }
}
