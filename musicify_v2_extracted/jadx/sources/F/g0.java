package F;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5262f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g0<K, V> implements Collection<V>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V<K, V> f3624a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.collection.Values$iterator$1", f = "ScatterMap.kt", l = {1446}, m = "invokeSuspend")
    public static final class a extends p150gi.h implements p308oi.p<Fj.k<? super V>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object[] f3625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long[] f3626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3627c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3628d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3629e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3630f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f3631g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3632h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public /* synthetic */ Object f3633j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ g0<K, V> f3634k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(g0<K, V> g0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f3634k = g0Var;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f3634k, continuation);
            aVar.f3633j = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((a) create((Fj.k) obj, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0051  */
        /* JADX WARN: Code duplicated, block: B:21:0x008e A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:22:0x0090  */
        /* JADX WARN: Code duplicated, block: B:24:0x0096  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:23:0x0094). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0051 -> B:14:0x0062). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006b -> B:20:0x008b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0088 -> B:20:0x008b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                r20 = this;
                r0 = r20
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f3632h
                r3 = 1
                r4 = 0
                r5 = 8
                if (r2 == 0) goto L2c
                if (r2 != r3) goto L24
                int r2 = r0.f3630f
                int r6 = r0.f3629e
                long r7 = r0.f3631g
                int r9 = r0.f3628d
                int r10 = r0.f3627c
                long[] r11 = r0.f3626b
                java.lang.Object[] r12 = r0.f3625a
                java.lang.Object r13 = r0.f3633j
                Fj.k r13 = (Fj.k) r13
                p020ai.r.b(r21)
                goto L8b
            L24:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L2c:
                p020ai.r.b(r21)
                java.lang.Object r2 = r0.f3633j
                Fj.k r2 = (Fj.k) r2
                F.g0<K, V> r6 = r0.f3634k
                F.V<K, V> r6 = r6.f3624a
                java.lang.Object[] r7 = r6.f3549c
                long[] r6 = r6.f3547a
                int r8 = r6.length
                int r8 = r8 + (-2)
                if (r8 < 0) goto L99
                r9 = r4
            L41:
                r10 = r6[r9]
                long r12 = ~r10
                r14 = 7
                long r12 = r12 << r14
                long r12 = r12 & r10
                r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r12 = r12 & r14
                int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r12 == 0) goto L94
                int r12 = r9 - r8
                int r12 = ~r12
                int r12 = r12 >>> 31
                int r12 = 8 - r12
                r13 = r2
                r2 = r4
                r18 = r10
                r11 = r6
                r10 = r8
                r6 = r12
                r12 = r7
                r7 = r18
            L62:
                if (r2 >= r6) goto L8e
                r14 = 255(0xff, double:1.26E-321)
                long r14 = r14 & r7
                r16 = 128(0x80, double:6.3E-322)
                int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r14 >= 0) goto L8b
                int r14 = r9 << 3
                int r14 = r14 + r2
                r14 = r12[r14]
                r0.f3633j = r13
                r0.f3625a = r12
                r0.f3626b = r11
                r0.f3627c = r10
                r0.f3628d = r9
                r0.f3631g = r7
                r0.f3629e = r6
                r0.f3630f = r2
                r0.f3632h = r3
                fi.a r14 = r13.a(r14, r0)
                if (r14 != r1) goto L8b
                return r1
            L8b:
                long r7 = r7 >> r5
                int r2 = r2 + r3
                goto L62
            L8e:
                if (r6 != r5) goto L99
                r8 = r10
                r6 = r11
                r7 = r12
                r2 = r13
            L94:
                if (r9 == r8) goto L99
                int r9 = r9 + 1
                goto L41
            L99:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: F.g0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public g0(V<K, V> parent) {
        kotlin.jvm.internal.l.g(parent, "parent");
        this.f3624a = parent;
    }

    @Override // java.util.Collection
    public final boolean add(V v9) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection<? extends V> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f3624a.c(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection<? extends Object> elements) {
        kotlin.jvm.internal.l.g(elements, "elements");
        Collection<? extends Object> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f3624a.c((V) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f3624a.e();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        return com.apple.android.music.library3.librarypin.q.l(new a(this, null));
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate<? super V> predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f3624a.f3551e;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C5262f.a(this);
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] array) {
        kotlin.jvm.internal.l.g(array, "array");
        return (T[]) C5262f.b(this, array);
    }
}
