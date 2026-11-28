package F;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M<E> extends Z<E> implements p328pi.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L<E> f3505b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<E>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3506a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Fj.j f3507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ M<E> f3508c;

        /* JADX INFO: renamed from: F.M$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.collection.MutableSetWrapper$iterator$1$iterator$1", f = "ScatterSet.kt", l = {1188}, m = "invokeSuspend")
        public static final class C0044a extends p150gi.h implements p308oi.p<Fj.k<? super E>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public a f3509a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public M f3510b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public long[] f3511c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f3512d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f3513e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f3514f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int f3515g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public long f3516h;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public int f3517j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public /* synthetic */ Object f3518k;
            public final /* synthetic */ M<E> l;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public final /* synthetic */ a f3519x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0044a(M<E> m10, a aVar, Continuation<? super C0044a> continuation) {
                super(2, continuation);
                this.l = m10;
                this.f3519x = aVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0044a c0044a = new C0044a(this.l, this.f3519x, continuation);
                c0044a.f3518k = obj;
                return c0044a;
            }

            @Override // p308oi.p
            public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
                return ((C0044a) create((Fj.k) obj, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code duplicated, block: B:13:0x0053  */
            /* JADX WARN: Code duplicated, block: B:21:0x009a A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:22:0x009c  */
            /* JADX WARN: Code duplicated, block: B:24:0x00a4  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0051 -> B:23:0x00a2). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0053 -> B:14:0x0066). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006f -> B:20:0x0097). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0094 -> B:20:0x0097). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r22) {
                /*
                    r21 = this;
                    r0 = r21
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f3517j
                    r3 = 1
                    r5 = 8
                    if (r2 == 0) goto L2e
                    if (r2 != r3) goto L26
                    int r2 = r0.f3515g
                    int r6 = r0.f3514f
                    long r7 = r0.f3516h
                    int r9 = r0.f3513e
                    int r10 = r0.f3512d
                    long[] r11 = r0.f3511c
                    F.M r12 = r0.f3510b
                    F.M$a r13 = r0.f3509a
                    java.lang.Object r14 = r0.f3518k
                    Fj.k r14 = (Fj.k) r14
                    p020ai.r.b(r22)
                    goto L97
                L26:
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                    r0.<init>(r1)
                    throw r0
                L2e:
                    p020ai.r.b(r22)
                    java.lang.Object r2 = r0.f3518k
                    Fj.k r2 = (Fj.k) r2
                    F.M<E> r6 = r0.l
                    F.L<E> r7 = r6.f3505b
                    long[] r7 = r7.f3554a
                    int r8 = r7.length
                    int r8 = r8 + (-2)
                    if (r8 < 0) goto La7
                    F.M$a r9 = r0.f3519x
                    r10 = 0
                L43:
                    r11 = r7[r10]
                    long r13 = ~r11
                    r15 = 7
                    long r13 = r13 << r15
                    long r13 = r13 & r11
                    r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                    long r13 = r13 & r15
                    int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                    if (r13 == 0) goto La2
                    int r13 = r10 - r8
                    int r13 = ~r13
                    int r13 = r13 >>> 31
                    int r13 = 8 - r13
                    r14 = r2
                    r2 = 0
                    r19 = r11
                    r12 = r6
                    r11 = r7
                    r6 = r13
                    r13 = r9
                    r9 = r10
                    r10 = r8
                    r7 = r19
                L66:
                    if (r2 >= r6) goto L9a
                    r15 = 255(0xff, double:1.26E-321)
                    long r15 = r15 & r7
                    r17 = 128(0x80, double:6.3E-322)
                    int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
                    if (r15 >= 0) goto L97
                    int r15 = r9 << 3
                    int r15 = r15 + r2
                    r13.f3506a = r15
                    F.L<E> r4 = r12.f3505b
                    java.lang.Object[] r4 = r4.f3555b
                    r4 = r4[r15]
                    r0.f3518k = r14
                    r0.f3509a = r13
                    r0.f3510b = r12
                    r0.f3511c = r11
                    r0.f3512d = r10
                    r0.f3513e = r9
                    r0.f3516h = r7
                    r0.f3514f = r6
                    r0.f3515g = r2
                    r0.f3517j = r3
                    fi.a r4 = r14.a(r4, r0)
                    if (r4 != r1) goto L97
                    return r1
                L97:
                    long r7 = r7 >> r5
                    int r2 = r2 + r3
                    goto L66
                L9a:
                    if (r6 != r5) goto La7
                    r8 = r10
                    r7 = r11
                    r6 = r12
                    r2 = r14
                    r10 = r9
                    r9 = r13
                La2:
                    if (r10 == r8) goto La7
                    int r10 = r10 + 1
                    goto L43
                La7:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: F.M.a.C0044a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public a(M<E> m10) {
            this.f3508c = m10;
            this.f3507b = com.apple.android.music.library3.librarypin.q.l(new C0044a(m10, this, null));
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f3507b.hasNext();
        }

        @Override // java.util.Iterator
        public final E next() {
            return (E) this.f3507b.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            int i10 = this.f3506a;
            if (i10 != -1) {
                this.f3508c.f3505b.m(i10);
                this.f3506a = -1;
            }
        }
    }

    public M(L<E> l) {
        super(l);
        this.f3505b = l;
    }

    @Override // F.Z, java.util.Set, java.util.Collection
    public final boolean add(E e10) {
        return this.f3505b.d(e10);
    }

    @Override // F.Z, java.util.Set, java.util.Collection
    public final boolean addAll(Collection<? extends E> elements) {
        kotlin.jvm.internal.l.g(elements, "elements");
        L<E> l = this.f3505b;
        l.getClass();
        int i10 = l.f3557d;
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            l.k((E) it.next());
        }
        return i10 != l.f3557d;
    }

    @Override // F.Z, java.util.Set, java.util.Collection
    public final void clear() {
        this.f3505b.e();
    }

    @Override // F.Z, java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return new a(this);
    }

    @Override // F.Z, java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f3505b.l(obj);
    }

    @Override // F.Z, java.util.Set, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> elements) {
        kotlin.jvm.internal.l.g(elements, "elements");
        L<E> l = this.f3505b;
        l.getClass();
        int i10 = l.f3557d;
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            l.i((E) it.next());
        }
        return i10 != l.f3557d;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0059 A[LOOP:0: B:5:0x001b->B:17:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x005c A[EDGE_INSN: B:24:0x005c->B:18:0x005c BREAK  A[LOOP:0: B:5:0x001b->B:17:0x0059], SYNTHETIC] */
    @Override // F.Z, java.util.Set, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> elements) {
        kotlin.jvm.internal.l.g(elements, "elements");
        L<E> l = this.f3505b;
        l.getClass();
        Object[] objArr = l.f3555b;
        int i10 = l.f3557d;
        long[] jArr = l.f3554a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i11 != length) {
                        break;
                        break;
                    }
                    i11++;
                } else {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128) {
                            int i14 = (i11 << 3) + i13;
                            if (!p042bi.v.T(elements, objArr[i14])) {
                                l.m(i14);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                    if (i11 != length) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return i10 != l.f3557d;
    }
}
