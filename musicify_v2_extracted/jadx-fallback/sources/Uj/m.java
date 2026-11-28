package Uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f22943a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f22944b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f22945c = null;
    private volatile /* synthetic */ java.lang.Object _next$volatile;
    private volatile /* synthetic */ java.lang.Object _prev$volatile;
    private volatile /* synthetic */ java.lang.Object _removedRef$volatile;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.v {
        @Override // kotlin.jvm.internal.v, p445vi.m
        public final java.lang.Object get() {
                r0 = this;
                java.lang.Object r0 = r0.receiver
                java.lang.Class r0 = r0.getClass()
                java.lang.String r0 = r0.getSimpleName()
                return r0
        }
    }

    static {
            java.lang.String r0 = "_next$volatile"
            java.lang.Class<Uj.m> r1 = Uj.m.class
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Uj.m.f22943a = r0
            java.lang.String r0 = "_prev$volatile"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Uj.m.f22944b = r0
            java.lang.String r0 = "_removedRef$volatile"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Uj.m.f22945c = r0
            return
    }

    public m() {
            r0 = this;
            r0.<init>()
            r0._next$volatile = r0
            r0._prev$volatile = r0
            return
    }

    public final boolean c(Uj.m r5, int r6) {
            r4 = this;
        L0:
            Uj.m r0 = r4.d()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Uj.m.f22944b
            if (r0 != 0) goto L1c
            java.lang.Object r0 = r1.get(r4)
            Uj.m r0 = (Uj.m) r0
        Le:
            boolean r2 = r0.g()
            if (r2 != 0) goto L15
            goto L1c
        L15:
            java.lang.Object r0 = r1.get(r0)
            Uj.m r0 = (Uj.m) r0
            goto Le
        L1c:
            boolean r2 = r0 instanceof Uj.k
            r3 = 1
            if (r2 == 0) goto L32
            r4 = r0
            Uj.k r4 = (Uj.k) r4
            int r4 = r4.f22942d
            r4 = r4 & r6
            if (r4 != 0) goto L30
            boolean r4 = r0.c(r5, r6)
            if (r4 == 0) goto L30
            return r3
        L30:
            r4 = 0
            return r4
        L32:
            r1.set(r5, r0)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Uj.m.f22943a
            r1.set(r5, r4)
        L3a:
            boolean r2 = r1.compareAndSet(r0, r4, r5)
            if (r2 == 0) goto L44
            r5.e(r4)
            return r3
        L44:
            java.lang.Object r2 = r1.get(r0)
            if (r2 == r4) goto L3a
            goto L0
    }

    public final Uj.m d() {
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Uj.m.f22944b
            java.lang.Object r1 = r0.get(r9)
            Uj.m r1 = (Uj.m) r1
            r2 = 0
            r3 = r1
        La:
            r4 = r2
        Lb:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = Uj.m.f22943a
            java.lang.Object r6 = r5.get(r3)
            if (r6 != r9) goto L24
            if (r1 != r3) goto L16
            return r3
        L16:
            boolean r2 = r0.compareAndSet(r9, r1, r3)
            if (r2 == 0) goto L1d
            return r3
        L1d:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r1) goto L16
            goto L0
        L24:
            boolean r7 = r9.g()
            if (r7 == 0) goto L2b
            return r2
        L2b:
            boolean r7 = r6 instanceof Uj.s
            if (r7 == 0) goto L4b
            if (r4 == 0) goto L44
            Uj.s r6 = (Uj.s) r6
            Uj.m r6 = r6.f22959a
        L35:
            boolean r7 = r5.compareAndSet(r4, r3, r6)
            if (r7 == 0) goto L3d
            r3 = r4
            goto La
        L3d:
            java.lang.Object r7 = r5.get(r4)
            if (r7 == r3) goto L35
            goto L0
        L44:
            java.lang.Object r3 = r0.get(r3)
            Uj.m r3 = (Uj.m) r3
            goto Lb
        L4b:
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.l.e(r6, r4)
            r4 = r6
            Uj.m r4 = (Uj.m) r4
            r8 = r4
            r4 = r3
            r3 = r8
            goto Lb
    }

    public final void e(Uj.m r4) {
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Uj.m.f22944b
            java.lang.Object r1 = r0.get(r4)
            Uj.m r1 = (Uj.m) r1
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = Uj.m.f22943a
            java.lang.Object r2 = r2.get(r3)
            if (r2 == r4) goto L11
            goto L20
        L11:
            boolean r2 = r0.compareAndSet(r4, r1, r3)
            if (r2 == 0) goto L21
            boolean r3 = r3.g()
            if (r3 == 0) goto L20
            r4.d()
        L20:
            return
        L21:
            java.lang.Object r2 = r0.get(r4)
            if (r2 == r1) goto L11
            goto L0
    }

    public final Uj.m f() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Uj.m.f22943a
            java.lang.Object r1 = r0.get(r1)
            boolean r0 = r1 instanceof Uj.s
            if (r0 == 0) goto Le
            r0 = r1
            Uj.s r0 = (Uj.s) r0
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 == 0) goto L17
            Uj.m r0 = r0.f22959a
            if (r0 != 0) goto L16
            goto L17
        L16:
            return r0
        L17:
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.l.e(r1, r0)
            Uj.m r1 = (Uj.m) r1
            return r1
    }

    public boolean g() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Uj.m.f22943a
            java.lang.Object r1 = r0.get(r1)
            boolean r1 = r1 instanceof Uj.s
            return r1
    }

    public java.lang.String toString() {
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            Uj.m$a r1 = new Uj.m$a
            java.lang.Class<Nj.K> r3 = Nj.K.class
            java.lang.String r4 = "classSimpleName"
            java.lang.String r5 = "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;"
            r6 = 1
            r2 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r0.append(r1)
            r7 = 64
            r0.append(r7)
            java.lang.String r7 = Nj.K.e(r2)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            return r7
    }
}
