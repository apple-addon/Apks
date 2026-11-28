package F;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J<E> extends U<E> implements p328pi.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I<E> f3491b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<E>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3492a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Fj.j f3493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J<E> f3494c;

        /* JADX INFO: renamed from: F.J$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.collection.MutableOrderedSetWrapper$iterator$1$iterator$1", f = "OrderedScatterSet.kt", l = {1489}, m = "invokeSuspend")
        public static final class C0043a extends p150gi.h implements p308oi.p<Fj.k<? super E>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public a f3495a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public J f3496b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public long[] f3497c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f3498d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f3499e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public /* synthetic */ Object f3500f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ J<E> f3501g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ a f3502h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0043a(J<E> j10, a aVar, Continuation<? super C0043a> continuation) {
                super(2, continuation);
                this.f3501g = j10;
                this.f3502h = aVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0043a c0043a = new C0043a(this.f3501g, this.f3502h, continuation);
                c0043a.f3500f = obj;
                return c0043a;
            }

            @Override // p308oi.p
            public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
                return ((C0043a) create((Fj.k) obj, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                J<E> j10;
                long[] jArr;
                int i10;
                a aVar;
                Fj.k kVar;
                p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = this.f3499e;
                if (i11 == 0) {
                    p020ai.r.b(obj);
                    Fj.k kVar2 = (Fj.k) this.f3500f;
                    j10 = this.f3501g;
                    I<E> i12 = j10.f3491b;
                    jArr = i12.f3533c;
                    i10 = i12.f3535e;
                    aVar = this.f3502h;
                    kVar = kVar2;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i13 = this.f3498d;
                    long[] jArr2 = this.f3497c;
                    J<E> j11 = this.f3496b;
                    aVar = this.f3495a;
                    kVar = (Fj.k) this.f3500f;
                    p020ai.r.b(obj);
                    i10 = i13;
                    j10 = j11;
                    jArr = jArr2;
                }
                while (i10 != Integer.MAX_VALUE) {
                    int i14 = (int) ((jArr[i10] >> 31) & 2147483647L);
                    aVar.f3492a = i10;
                    Object obj2 = j10.f3491b.f3532b[i10];
                    this.f3500f = kVar;
                    this.f3495a = aVar;
                    this.f3496b = j10;
                    this.f3497c = jArr;
                    this.f3498d = i14;
                    this.f3499e = 1;
                    if (kVar.a(obj2, this) == aVar2) {
                        return aVar2;
                    }
                    i10 = i14;
                }
                return Unit.f62964a;
            }
        }

        public a(J<E> j10) {
            this.f3494c = j10;
            this.f3493b = com.apple.android.music.library3.librarypin.q.l(new C0043a(j10, this, null));
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f3493b.hasNext();
        }

        @Override // java.util.Iterator
        public final E next() {
            return (E) this.f3493b.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            int i10 = this.f3492a;
            if (i10 != -1) {
                this.f3494c.f3491b.h(i10);
                this.f3492a = -1;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(I<E> parent) {
        super(parent);
        kotlin.jvm.internal.l.g(parent, "parent");
        this.f3491b = parent;
    }

    @Override // F.U, java.util.Set, java.util.Collection
    public final boolean add(E e10) {
        return this.f3491b.b(e10);
    }

    @Override // F.U, java.util.Set, java.util.Collection
    public final boolean addAll(Collection<? extends E> elements) {
        kotlin.jvm.internal.l.g(elements, "elements");
        I<E> i10 = this.f3491b;
        i10.getClass();
        int i11 = i10.f3537g;
        for (Object obj : elements) {
            int iD = i10.d((E) obj);
            i10.f3532b[iD] = obj;
            long[] jArr = i10.f3533c;
            int i12 = i10.f3534d;
            jArr[iD] = (((long) i12) & 2147483647L) | 4611686016279904256L;
            if (i12 != Integer.MAX_VALUE) {
                jArr[i12] = ((((long) iD) & 2147483647L) << 31) | (jArr[i12] & (-4611686016279904257L));
            }
            i10.f3534d = iD;
            if (i10.f3535e == Integer.MAX_VALUE) {
                i10.f3535e = iD;
            }
        }
        return i11 != i10.f3537g;
    }

    @Override // F.U, java.util.Set, java.util.Collection
    public final void clear() {
        this.f3491b.c();
    }

    @Override // F.U, java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return new a(this);
    }

    @Override // F.U, java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f3491b.g(obj);
    }

    @Override // F.U, java.util.Set, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> elements) {
        int iNumberOfTrailingZeros;
        kotlin.jvm.internal.l.g(elements, "elements");
        I<E> i10 = this.f3491b;
        i10.getClass();
        int i11 = i10.f3537g;
        Iterator<T> it = elements.iterator();
        while (true) {
            int i12 = 1;
            int i13 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int iHashCode = (next != null ? next.hashCode() : 0) * (-862048943);
            int i14 = iHashCode ^ (iHashCode << 16);
            int i15 = i14 & 127;
            int i16 = i10.f3536f;
            int i17 = (i14 >>> 7) & i16;
            while (true) {
                long[] jArr = i10.f3531a;
                int i18 = i17 >> 3;
                int i19 = (i17 & 7) << 3;
                long j10 = ((jArr[i18 + i12] << (64 - i19)) & ((-i19) >> 63)) | (jArr[i18] >>> i19);
                long j11 = (((long) i15) * 72340172838076673L) ^ j10;
                long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L);
                while (j12 != 0) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i17) & i16;
                    int i20 = i12;
                    if (kotlin.jvm.internal.l.c(i10.f3532b[iNumberOfTrailingZeros], next)) {
                        break;
                    }
                    j12 &= j12 - 1;
                    i12 = i20;
                }
                int i21 = i12;
                if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i13 += 8;
                i17 = (i17 + i13) & i16;
                i12 = i21;
            }
            if (iNumberOfTrailingZeros >= 0) {
                i10.h(iNumberOfTrailingZeros);
            }
        }
        return i11 != i10.f3537g;
    }

    @Override // F.U, java.util.Set, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> elements) {
        kotlin.jvm.internal.l.g(elements, "elements");
        return this.f3491b.i(elements);
    }
}
