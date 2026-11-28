package F;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5262f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class U<E> implements Set<E>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f3540a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.collection.OrderedSetWrapper$iterator$1", f = "OrderedScatterSet.kt", l = {1454}, m = "invokeSuspend")
    public static final class a extends p150gi.h implements p308oi.p<Fj.k<? super E>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object[] f3541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long[] f3542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3543c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3544d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f3545e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ U<E> f3546f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(U<E> u9, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f3546f = u9;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f3546f, continuation);
            aVar.f3545e = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((a) create((Fj.k) obj, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            int i10;
            Object[] objArr;
            long[] jArr;
            Fj.k kVar;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = this.f3544d;
            if (i11 == 0) {
                p020ai.r.b(obj);
                Fj.k kVar2 = (Fj.k) this.f3545e;
                I i12 = this.f3546f.f3540a;
                Object[] objArr2 = i12.f3532b;
                long[] jArr2 = i12.f3533c;
                i10 = i12.f3535e;
                objArr = objArr2;
                jArr = jArr2;
                kVar = kVar2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.f3543c;
                jArr = this.f3542b;
                objArr = this.f3541a;
                kVar = (Fj.k) this.f3545e;
                p020ai.r.b(obj);
            }
            while (i10 != Integer.MAX_VALUE) {
                int i13 = (int) ((jArr[i10] >> 31) & 2147483647L);
                Object obj2 = objArr[i10];
                this.f3545e = kVar;
                this.f3541a = objArr;
                this.f3542b = jArr;
                this.f3543c = i13;
                this.f3544d = 1;
                if (kVar.a(obj2, this) == aVar) {
                    return aVar;
                }
                i10 = i13;
            }
            return Unit.f62964a;
        }
    }

    public U(I parent) {
        kotlin.jvm.internal.l.g(parent, "parent");
        this.f3540a = parent;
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
        return this.f3540a.a(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> elements) {
        kotlin.jvm.internal.l.g(elements, "elements");
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            if (!this.f3540a.a(it.next())) {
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
        return kotlin.jvm.internal.l.c(this.f3540a, ((U) obj).f3540a);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.f3540a.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f3540a.f3537g == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return com.apple.android.music.library3.librarypin.q.l(new a(this, null));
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
        return this.f3540a.f3537g;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return C5262f.a(this);
    }

    public final String toString() {
        return this.f3540a.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final <T> T[] toArray(T[] array) {
        kotlin.jvm.internal.l.g(array, "array");
        return (T[]) C5262f.b(this, array);
    }
}
