package p108F;

import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13019q;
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

/* JADX INFO: renamed from: F.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1186M<E> extends C1198Z<E> implements InterfaceC21669e {

    /* JADX INFO: renamed from: b */
    public final C1185L<E> f3514b;

    /* JADX INFO: renamed from: F.M$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<E>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public int f3515a = -1;

        /* JADX INFO: renamed from: b */
        public final C1461j f3516b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C1186M<E> f3517c;

        /* JADX INFO: renamed from: F.M$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.collection.MutableSetWrapper$iterator$1$iterator$1", m24904f = "ScatterSet.kt", m24905l = {1188}, m24906m = "invokeSuspend")
        public static final class C25962a extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super E>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public a f3518a;

            /* JADX INFO: renamed from: b */
            public C1186M f3519b;

            /* JADX INFO: renamed from: c */
            public long[] f3520c;

            /* JADX INFO: renamed from: d */
            public int f3521d;

            /* JADX INFO: renamed from: e */
            public int f3522e;

            /* JADX INFO: renamed from: f */
            public int f3523f;

            /* JADX INFO: renamed from: g */
            public int f3524g;

            /* JADX INFO: renamed from: h */
            public long f3525h;

            /* JADX INFO: renamed from: j */
            public int f3526j;

            /* JADX INFO: renamed from: k */
            public /* synthetic */ Object f3527k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ C1186M<E> f3528l;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ a f3529x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C25962a(C1186M<E> c1186m, a aVar, Continuation<? super C25962a> continuation) {
                super(2, continuation);
                this.f3528l = c1186m;
                this.f3529x = aVar;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C25962a c25962a = new C25962a(this.f3528l, this.f3529x, continuation);
                c25962a.f3527k = obj;
                return c25962a;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
                return ((C25962a) create((AbstractC1462k) obj, continuation)).invokeSuspend(Unit.f64582a);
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
            @Override // gi.AbstractC18773a
            public final java.lang.Object invokeSuspend(java.lang.Object r22) {
                /*
                    r21 = this;
                    r0 = r21
                    fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
                    int r2 = r0.f3526j
                    r3 = 1
                    r5 = 8
                    if (r2 == 0) goto L2e
                    if (r2 != r3) goto L26
                    int r2 = r0.f3524g
                    int r6 = r0.f3523f
                    long r7 = r0.f3525h
                    int r9 = r0.f3522e
                    int r10 = r0.f3521d
                    long[] r11 = r0.f3520c
                    F.M r12 = r0.f3519b
                    F.M$a r13 = r0.f3518a
                    java.lang.Object r14 = r0.f3527k
                    Fj.k r14 = (p128Fj.AbstractC1462k) r14
                    ai.C8541r.m11034b(r22)
                    goto L97
                L26:
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                    r0.<init>(r1)
                    throw r0
                L2e:
                    ai.C8541r.m11034b(r22)
                    java.lang.Object r2 = r0.f3527k
                    Fj.k r2 = (p128Fj.AbstractC1462k) r2
                    F.M<E> r6 = r0.f3528l
                    F.L<E> r7 = r6.f3514b
                    long[] r7 = r7.f3564a
                    int r8 = r7.length
                    int r8 = r8 + (-2)
                    if (r8 < 0) goto La7
                    F.M$a r9 = r0.f3529x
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
                    r13.f3515a = r15
                    F.L<E> r4 = r12.f3514b
                    java.lang.Object[] r4 = r4.f3565b
                    r4 = r4[r15]
                    r0.f3527k = r14
                    r0.f3518a = r13
                    r0.f3519b = r12
                    r0.f3520c = r11
                    r0.f3521d = r10
                    r0.f3522e = r9
                    r0.f3525h = r7
                    r0.f3523f = r6
                    r0.f3524g = r2
                    r0.f3526j = r3
                    fi.a r4 = r14.mo2501a(r4, r0)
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
                    kotlin.Unit r0 = kotlin.Unit.f64582a
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: p108F.C1186M.a.C25962a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public a(C1186M<E> c1186m) {
            this.f3517c = c1186m;
            this.f3516b = C13019q.m16764l(new C25962a(c1186m, this, null));
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f3516b.hasNext();
        }

        @Override // java.util.Iterator
        public final E next() {
            return (E) this.f3516b.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            int i10 = this.f3515a;
            if (i10 != -1) {
                this.f3517c.f3514b.m2056m(i10);
                this.f3515a = -1;
            }
        }
    }

    public C1186M(C1185L<E> c1185l) {
        super(c1185l);
        this.f3514b = c1185l;
    }

    @Override // p108F.C1198Z, java.util.Set, java.util.Collection
    public final boolean add(E e10) {
        return this.f3514b.m2047d(e10);
    }

    @Override // p108F.C1198Z, java.util.Set, java.util.Collection
    public final boolean addAll(Collection<? extends E> elements) {
        C19981l.m26525g(elements, "elements");
        C1185L<E> c1185l = this.f3514b;
        c1185l.getClass();
        int i10 = c1185l.f3567d;
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            c1185l.m2054k((E) it.next());
        }
        return i10 != c1185l.f3567d;
    }

    @Override // p108F.C1198Z, java.util.Set, java.util.Collection
    public final void clear() {
        this.f3514b.m2048e();
    }

    @Override // p108F.C1198Z, java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return new a(this);
    }

    @Override // p108F.C1198Z, java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f3514b.m2055l(obj);
    }

    @Override // p108F.C1198Z, java.util.Set, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> elements) {
        C19981l.m26525g(elements, "elements");
        C1185L<E> c1185l = this.f3514b;
        c1185l.getClass();
        int i10 = c1185l.f3567d;
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            c1185l.m2052i((E) it.next());
        }
        return i10 != c1185l.f3567d;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0059 A[LOOP:0: B:5:0x001b->B:17:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x005c A[EDGE_INSN: B:24:0x005c->B:18:0x005c BREAK  A[LOOP:0: B:5:0x001b->B:17:0x0059], SYNTHETIC] */
    @Override // p108F.C1198Z, java.util.Set, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> elements) {
        C19981l.m26525g(elements, "elements");
        C1185L<E> c1185l = this.f3514b;
        c1185l.getClass();
        Object[] objArr = c1185l.f3565b;
        int i10 = c1185l.f3567d;
        long[] jArr = c1185l.f3564a;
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
                            if (!C10083v.m14436T(elements, objArr[i14])) {
                                c1185l.m2056m(i14);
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
        return i10 != c1185l.f3567d;
    }
}
