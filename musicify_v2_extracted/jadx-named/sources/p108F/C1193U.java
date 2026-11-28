package p108F;

import ai.C8541r;
import com.apple.android.music.library3.librarypin.C13019q;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19975f;
import kotlin.jvm.internal.C19981l;
import p128Fj.AbstractC1462k;
import p803oi.InterfaceC21237p;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: F.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1193U<E> implements Set<E>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C1182I f3550a;

    /* JADX INFO: renamed from: F.U$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.collection.OrderedSetWrapper$iterator$1", m24904f = "OrderedScatterSet.kt", m24905l = {1454}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super E>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public Object[] f3551a;

        /* JADX INFO: renamed from: b */
        public long[] f3552b;

        /* JADX INFO: renamed from: c */
        public int f3553c;

        /* JADX INFO: renamed from: d */
        public int f3554d;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f3555e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C1193U<E> f3556f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1193U<E> c1193u, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f3556f = c1193u;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f3556f, continuation);
            aVar.f3555e = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((a) create((AbstractC1462k) obj, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            int i10;
            Object[] objArr;
            long[] jArr;
            AbstractC1462k abstractC1462k;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = this.f3554d;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                AbstractC1462k abstractC1462k2 = (AbstractC1462k) this.f3555e;
                C1182I c1182i = this.f3556f.f3550a;
                Object[] objArr2 = c1182i.f3542b;
                long[] jArr2 = c1182i.f3543c;
                i10 = c1182i.f3545e;
                objArr = objArr2;
                jArr = jArr2;
                abstractC1462k = abstractC1462k2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.f3553c;
                jArr = this.f3552b;
                objArr = this.f3551a;
                abstractC1462k = (AbstractC1462k) this.f3555e;
                C8541r.m11034b(obj);
            }
            while (i10 != Integer.MAX_VALUE) {
                int i12 = (int) ((jArr[i10] >> 31) & 2147483647L);
                Object obj2 = objArr[i10];
                this.f3555e = abstractC1462k;
                this.f3551a = objArr;
                this.f3552b = jArr;
                this.f3553c = i12;
                this.f3554d = 1;
                if (abstractC1462k.mo2501a(obj2, this) == enumC18475a) {
                    return enumC18475a;
                }
                i10 = i12;
            }
            return Unit.f64582a;
        }
    }

    public C1193U(C1182I parent) {
        C19981l.m26525g(parent, "parent");
        this.f3550a = parent;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f3550a.m2068a(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> elements) {
        C19981l.m26525g(elements, "elements");
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            if (!this.f3550a.m2068a(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C19981l.m26521c(this.f3550a, ((C1193U) obj).f3550a);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.f3550a.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f3550a.f3547g == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return C13019q.m16764l(new a(this, null));
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f3550a.f3547g;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return C19975f.m26517a(this);
    }

    public final String toString() {
        return this.f3550a.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final <T> T[] toArray(T[] array) {
        C19981l.m26525g(array, "array");
        return (T[]) C19975f.m26518b(this, array);
    }
}
