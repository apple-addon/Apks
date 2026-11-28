package p434Uf;

import com.google.android.exoplayer2.C16311C;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import p035Bd.C0354c;
import p112F3.C1255m;
import p195J3.C2519q;

/* JADX INFO: renamed from: Uf.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6772L<E> extends AbstractC6763C<E> implements Set<E> {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f22997c = 0;

    /* JADX INFO: renamed from: b */
    public transient AbstractC6765E<E> f22998b;

    /* JADX INFO: renamed from: Uf.L$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<E> extends AbstractC6763C.a<E> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p434Uf.AbstractC6763C.b
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ AbstractC6763C.b mo9116a(Object obj) {
            m9155g(obj);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a<E> m9155g(E e10) {
            e10.getClass();
            m9111c(e10);
            return this;
        }

        /* JADX INFO: renamed from: h */
        public AbstractC6772L<E> m9156h() {
            int i10 = this.f22958b;
            if (i10 == 0) {
                int i11 = AbstractC6772L.f22997c;
                return C6815o0.f23141k;
            }
            if (i10 != 1) {
                AbstractC6772L<E> abstractC6772LM9152u = AbstractC6772L.m9152u(i10, this.f22957a);
                this.f22958b = abstractC6772LM9152u.size();
                this.f22959c = true;
                return abstractC6772LM9152u;
            }
            Object obj = this.f22957a[0];
            Objects.requireNonNull(obj);
            int i12 = AbstractC6772L.f22997c;
            return new C6831w0(obj);
        }
    }

    /* JADX INFO: renamed from: Uf.L$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        public final Object[] f22999a;

        public b(Object[] objArr) {
            this.f22999a = objArr;
        }

        public Object readResolve() {
            int i10 = AbstractC6772L.f22997c;
            Object[] objArr = this.f22999a;
            int length = objArr.length;
            if (length != 0) {
                return length != 1 ? AbstractC6772L.m9152u(objArr.length, (Object[]) objArr.clone()) : new C6831w0(objArr[0]);
            }
            return C6815o0.f23141k;
        }
    }

    @SafeVarargs
    /* JADX INFO: renamed from: B */
    public static <E> AbstractC6772L<E> m9150B(E e10, E e11, E e12, E e13, E e14, E e15, E... eArr) {
        C1255m.m2199m("the total number of elements must fit in an int", eArr.length <= 2147483641);
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e10;
        objArr[1] = e11;
        objArr[2] = e12;
        objArr[3] = e13;
        objArr[4] = e14;
        objArr[5] = e15;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return m9152u(length, objArr);
    }

    /* JADX INFO: renamed from: s */
    public static int m9151s(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            C1255m.m2199m("collection too large", iMax < 1073741824);
            return C16311C.BUFFER_FLAG_ENCRYPTED;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: u */
    public static <E> AbstractC6772L<E> m9152u(int i10, Object... objArr) {
        if (i10 == 0) {
            return C6815o0.f23141k;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new C6831w0(obj);
        }
        int iM9151s = m9151s(i10);
        Object[] objArr2 = new Object[iM9151s];
        int i11 = iM9151s - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object obj2 = objArr[i14];
            if (obj2 == null) {
                throw new NullPointerException(C2519q.m4020b(20, i14, "at index "));
            }
            int iHashCode = obj2.hashCode();
            int iM570n = C0354c.m570n(iHashCode);
            while (true) {
                int i15 = iM570n & i11;
                Object obj3 = objArr2[i15];
                if (obj3 == null) {
                    objArr[i13] = obj2;
                    objArr2[i15] = obj2;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iM570n++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new C6831w0(obj4);
        }
        if (m9151s(i13) < iM9151s / 2) {
            return m9152u(i13, objArr);
        }
        int length = objArr.length;
        if (i13 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new C6815o0(i12, i11, i13, objArr, objArr2);
    }

    /* JADX INFO: renamed from: y */
    public static <E> AbstractC6772L<E> m9153y(Collection<? extends E> collection) {
        if ((collection instanceof AbstractC6772L) && !(collection instanceof SortedSet)) {
            AbstractC6772L<E> abstractC6772L = (AbstractC6772L) collection;
            if (!abstractC6772L.mo9109q()) {
                return abstractC6772L;
            }
        }
        Object[] array = collection.toArray();
        return m9152u(array.length, array);
    }

    /* JADX INFO: renamed from: A */
    public AbstractC6765E<E> mo9154A() {
        Object[] array = toArray(AbstractC6763C.f22956a);
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        return AbstractC6765E.m9123s(array.length, array);
    }

    @Override // p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: d */
    public AbstractC6765E<E> mo9104d() {
        AbstractC6765E<E> abstractC6765E = this.f22998b;
        if (abstractC6765E != null) {
            return abstractC6765E;
        }
        AbstractC6765E<E> abstractC6765EMo9154A = mo9154A();
        this.f22998b = abstractC6765EMo9154A;
        return abstractC6765EMo9154A;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC6772L) && (this instanceof C6815o0)) {
            AbstractC6772L abstractC6772L = (AbstractC6772L) obj;
            abstractC6772L.getClass();
            if ((abstractC6772L instanceof C6815o0) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        return C6829v0.m9232a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return C6829v0.m9234c(this);
    }

    @Override // p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // p434Uf.AbstractC6763C
    public Object writeReplace() {
        return new b(toArray(AbstractC6763C.f22956a));
    }
}
