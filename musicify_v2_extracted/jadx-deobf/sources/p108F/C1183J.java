package p108F;

import ai.C8541r;
import com.apple.android.music.library3.librarypin.C13019q;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p128Fj.AbstractC1462k;
import p128Fj.C1461j;
import p803oi.InterfaceC21237p;
import p819pi.InterfaceC21665a;
import p819pi.InterfaceC21669e;

/* JADX INFO: renamed from: F.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1183J<E> extends C1193U<E> implements InterfaceC21669e {

    /* JADX INFO: renamed from: b */
    public final C1182I<E> f3500b;

    /* JADX INFO: renamed from: F.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<E>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public int f3501a = -1;

        /* JADX INFO: renamed from: b */
        public final C1461j f3502b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C1183J<E> f3503c;

        /* JADX INFO: renamed from: F.J$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.collection.MutableOrderedSetWrapper$iterator$1$iterator$1", m24904f = "OrderedScatterSet.kt", m24905l = {1489}, m24906m = "invokeSuspend")
        public static final class C25961a extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super E>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public a f3504a;

            /* JADX INFO: renamed from: b */
            public C1183J f3505b;

            /* JADX INFO: renamed from: c */
            public long[] f3506c;

            /* JADX INFO: renamed from: d */
            public int f3507d;

            /* JADX INFO: renamed from: e */
            public int f3508e;

            /* JADX INFO: renamed from: f */
            public /* synthetic */ Object f3509f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C1183J<E> f3510g;

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ a f3511h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C25961a(C1183J<E> c1183j, a aVar, Continuation<? super C25961a> continuation) {
                super(2, continuation);
                this.f3510g = c1183j;
                this.f3511h = aVar;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C25961a c25961a = new C25961a(this.f3510g, this.f3511h, continuation);
                c25961a.f3509f = obj;
                return c25961a;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
                return ((C25961a) create((AbstractC1462k) obj, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                C1183J<E> c1183j;
                long[] jArr;
                int i10;
                a aVar;
                AbstractC1462k abstractC1462k;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = this.f3508e;
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    AbstractC1462k abstractC1462k2 = (AbstractC1462k) this.f3509f;
                    c1183j = this.f3510g;
                    C1182I<E> c1182i = c1183j.f3500b;
                    jArr = c1182i.f3543c;
                    i10 = c1182i.f3545e;
                    aVar = this.f3511h;
                    abstractC1462k = abstractC1462k2;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i12 = this.f3507d;
                    long[] jArr2 = this.f3506c;
                    C1183J<E> c1183j2 = this.f3505b;
                    aVar = this.f3504a;
                    abstractC1462k = (AbstractC1462k) this.f3509f;
                    C8541r.m11034b(obj);
                    i10 = i12;
                    c1183j = c1183j2;
                    jArr = jArr2;
                }
                while (i10 != Integer.MAX_VALUE) {
                    int i13 = (int) ((jArr[i10] >> 31) & 2147483647L);
                    aVar.f3501a = i10;
                    Object obj2 = c1183j.f3500b.f3542b[i10];
                    this.f3509f = abstractC1462k;
                    this.f3504a = aVar;
                    this.f3505b = c1183j;
                    this.f3506c = jArr;
                    this.f3507d = i13;
                    this.f3508e = 1;
                    if (abstractC1462k.mo2501a(obj2, this) == enumC18475a) {
                        return enumC18475a;
                    }
                    i10 = i13;
                }
                return Unit.f64582a;
            }
        }

        public a(C1183J<E> c1183j) {
            this.f3503c = c1183j;
            this.f3502b = C13019q.m16764l(new C25961a(c1183j, this, null));
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f3502b.hasNext();
        }

        @Override // java.util.Iterator
        public final E next() {
            return (E) this.f3502b.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            int i10 = this.f3501a;
            if (i10 != -1) {
                this.f3503c.f3500b.m2038h(i10);
                this.f3501a = -1;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1183J(C1182I<E> parent) {
        super(parent);
        C19981l.m26525g(parent, "parent");
        this.f3500b = parent;
    }

    @Override // p108F.C1193U, java.util.Set, java.util.Collection
    public final boolean add(E e10) {
        return this.f3500b.m2032b(e10);
    }

    @Override // p108F.C1193U, java.util.Set, java.util.Collection
    public final boolean addAll(Collection<? extends E> elements) {
        C19981l.m26525g(elements, "elements");
        C1182I<E> c1182i = this.f3500b;
        c1182i.getClass();
        int i10 = c1182i.f3547g;
        for (Object obj : elements) {
            int iM2034d = c1182i.m2034d((E) obj);
            c1182i.f3542b[iM2034d] = obj;
            long[] jArr = c1182i.f3543c;
            int i11 = c1182i.f3544d;
            jArr[iM2034d] = (((long) i11) & 2147483647L) | 4611686016279904256L;
            if (i11 != Integer.MAX_VALUE) {
                jArr[i11] = ((((long) iM2034d) & 2147483647L) << 31) | (jArr[i11] & (-4611686016279904257L));
            }
            c1182i.f3544d = iM2034d;
            if (c1182i.f3545e == Integer.MAX_VALUE) {
                c1182i.f3545e = iM2034d;
            }
        }
        return i10 != c1182i.f3547g;
    }

    @Override // p108F.C1193U, java.util.Set, java.util.Collection
    public final void clear() {
        this.f3500b.m2033c();
    }

    @Override // p108F.C1193U, java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return new a(this);
    }

    @Override // p108F.C1193U, java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f3500b.m2037g(obj);
    }

    @Override // p108F.C1193U, java.util.Set, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> elements) {
        int iNumberOfTrailingZeros;
        C19981l.m26525g(elements, "elements");
        C1182I<E> c1182i = this.f3500b;
        c1182i.getClass();
        int i10 = c1182i.f3547g;
        Iterator<T> it = elements.iterator();
        while (true) {
            int i11 = 1;
            int i12 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int iHashCode = (next != null ? next.hashCode() : 0) * (-862048943);
            int i13 = iHashCode ^ (iHashCode << 16);
            int i14 = i13 & 127;
            int i15 = c1182i.f3546f;
            int i16 = (i13 >>> 7) & i15;
            while (true) {
                long[] jArr = c1182i.f3541a;
                int i17 = i16 >> 3;
                int i18 = (i16 & 7) << 3;
                long j10 = ((jArr[i17 + i11] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
                long j11 = (((long) i14) * 72340172838076673L) ^ j10;
                long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L);
                while (j12 != 0) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i16) & i15;
                    int i19 = i11;
                    if (C19981l.m26521c(c1182i.f3542b[iNumberOfTrailingZeros], next)) {
                        break;
                    }
                    j12 &= j12 - 1;
                    i11 = i19;
                }
                int i20 = i11;
                if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i12 += 8;
                i16 = (i16 + i12) & i15;
                i11 = i20;
            }
            if (iNumberOfTrailingZeros >= 0) {
                c1182i.m2038h(iNumberOfTrailingZeros);
            }
        }
        return i10 != c1182i.f3547g;
    }

    @Override // p108F.C1193U, java.util.Set, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> elements) {
        C19981l.m26525g(elements, "elements");
        return this.f3500b.m2039i(elements);
    }
}
