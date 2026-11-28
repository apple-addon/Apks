package Y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Z0.c implements p506z0.InterfaceC6961c1 {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final Y5.b.a f26711W = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public p308oi.l<? super Y5.b.AbstractC0289b, kotlin.Unit> f26712H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p252m1.InterfaceC5453k f26713L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f26714M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f26715Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p506z0.C0 f26716T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p506z0.C0 f26717U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final p506z0.C0 f26718V;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uj.C2505d f26719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qj.y0 f26720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.C0 f26721h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p506z0.C7012z0 f26722j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p506z0.C0 f26723k;
    public Y5.b.AbstractC0289b l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Z0.c f26724x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p308oi.l<? super Y5.b.AbstractC0289b, ? extends Y5.b.AbstractC0289b> f26725y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<Y5.b.AbstractC0289b, Y5.b.AbstractC0289b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Y5.b.a f26726a = null;

        static {
                Y5.b$a r0 = new Y5.b$a
                r1 = 1
                r0.<init>(r1)
                Y5.b.a.f26726a = r0
                return
        }

        @Override // p308oi.l
        public final Y5.b.AbstractC0289b invoke(Y5.b.AbstractC0289b r1) {
                r0 = this;
                Y5.b$b r1 = (Y5.b.AbstractC0289b) r1
                return r1
        }
    }

    /* JADX INFO: renamed from: Y5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0289b {

        /* JADX INFO: renamed from: Y5.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends Y5.b.AbstractC0289b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final Y5.b.AbstractC0289b.a f26727a = null;

            static {
                    Y5.b$b$a r0 = new Y5.b$b$a
                    r0.<init>()
                    Y5.b.AbstractC0289b.a.f26727a = r0
                    return
            }

            @Override // Y5.b.AbstractC0289b
            public final Z0.c a() {
                    r0 = this;
                    r0 = 0
                    return r0
            }

            public final boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof Y5.b.AbstractC0289b.a
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    return r0
            }

            public final int hashCode() {
                    r0 = this;
                    r0 = -1515560141(0xffffffffa5aa6333, float:-2.955752E-16)
                    return r0
            }

            public final java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "Empty"
                    return r0
            }
        }

        /* JADX INFO: renamed from: Y5.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0290b extends Y5.b.AbstractC0289b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Z0.c f26728a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final p178i6.e f26729b;

            public C0290b(Z0.c r1, p178i6.e r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f26728a = r1
                    r0.f26729b = r2
                    return
            }

            @Override // Y5.b.AbstractC0289b
            public final Z0.c a() {
                    r0 = this;
                    Z0.c r0 = r0.f26728a
                    return r0
            }

            public final boolean equals(java.lang.Object r5) {
                    r4 = this;
                    r0 = 1
                    if (r4 != r5) goto L4
                    return r0
                L4:
                    boolean r1 = r5 instanceof Y5.b.AbstractC0289b.C0290b
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    Y5.b$b$b r5 = (Y5.b.AbstractC0289b.C0290b) r5
                    Z0.c r1 = r5.f26728a
                    Z0.c r3 = r4.f26728a
                    boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                    if (r1 != 0) goto L17
                    return r2
                L17:
                    i6.e r4 = r4.f26729b
                    i6.e r5 = r5.f26729b
                    boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                    if (r4 != 0) goto L22
                    return r2
                L22:
                    return r0
            }

            public final int hashCode() {
                    r1 = this;
                    Z0.c r0 = r1.f26728a
                    if (r0 != 0) goto L6
                    r0 = 0
                    goto La
                L6:
                    int r0 = r0.hashCode()
                La:
                    int r0 = r0 * 31
                    i6.e r1 = r1.f26729b
                    int r1 = r1.hashCode()
                    int r1 = r1 + r0
                    return r1
            }

            public final java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "Error(painter="
                    r0.<init>(r1)
                    Z0.c r1 = r2.f26728a
                    r0.append(r1)
                    java.lang.String r1 = ", result="
                    r0.append(r1)
                    i6.e r2 = r2.f26729b
                    r0.append(r2)
                    r2 = 41
                    r0.append(r2)
                    java.lang.String r2 = r0.toString()
                    return r2
            }
        }

        /* JADX INFO: renamed from: Y5.b$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends Y5.b.AbstractC0289b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Z0.c f26730a;

            public c(Z0.c r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f26730a = r1
                    return
            }

            @Override // Y5.b.AbstractC0289b
            public final Z0.c a() {
                    r0 = this;
                    Z0.c r0 = r0.f26730a
                    return r0
            }

            public final boolean equals(java.lang.Object r4) {
                    r3 = this;
                    r0 = 1
                    if (r3 != r4) goto L4
                    return r0
                L4:
                    boolean r1 = r4 instanceof Y5.b.AbstractC0289b.c
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    Y5.b$b$c r4 = (Y5.b.AbstractC0289b.c) r4
                    Z0.c r3 = r3.f26730a
                    Z0.c r4 = r4.f26730a
                    boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                    if (r3 != 0) goto L17
                    return r2
                L17:
                    return r0
            }

            public final int hashCode() {
                    r0 = this;
                    Z0.c r0 = r0.f26730a
                    if (r0 != 0) goto L6
                    r0 = 0
                    return r0
                L6:
                    int r0 = r0.hashCode()
                    return r0
            }

            public final java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "Loading(painter="
                    r0.<init>(r1)
                    Z0.c r2 = r2.f26730a
                    r0.append(r2)
                    r2 = 41
                    r0.append(r2)
                    java.lang.String r2 = r0.toString()
                    return r2
            }
        }

        /* JADX INFO: renamed from: Y5.b$b$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends Y5.b.AbstractC0289b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Z0.c f26731a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final p178i6.o f26732b;

            public d(Z0.c r1, p178i6.o r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f26731a = r1
                    r0.f26732b = r2
                    return
            }

            @Override // Y5.b.AbstractC0289b
            public final Z0.c a() {
                    r0 = this;
                    Z0.c r0 = r0.f26731a
                    return r0
            }

            public final boolean equals(java.lang.Object r5) {
                    r4 = this;
                    r0 = 1
                    if (r4 != r5) goto L4
                    return r0
                L4:
                    boolean r1 = r5 instanceof Y5.b.AbstractC0289b.d
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    Y5.b$b$d r5 = (Y5.b.AbstractC0289b.d) r5
                    Z0.c r1 = r5.f26731a
                    Z0.c r3 = r4.f26731a
                    boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                    if (r1 != 0) goto L17
                    return r2
                L17:
                    i6.o r4 = r4.f26732b
                    i6.o r5 = r5.f26732b
                    boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                    if (r4 != 0) goto L22
                    return r2
                L22:
                    return r0
            }

            public final int hashCode() {
                    r1 = this;
                    Z0.c r0 = r1.f26731a
                    int r0 = r0.hashCode()
                    int r0 = r0 * 31
                    i6.o r1 = r1.f26732b
                    int r1 = r1.hashCode()
                    int r1 = r1 + r0
                    return r1
            }

            public final java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "Success(painter="
                    r0.<init>(r1)
                    Z0.c r1 = r2.f26731a
                    r0.append(r1)
                    java.lang.String r1 = ", result="
                    r0.append(r1)
                    i6.o r2 = r2.f26732b
                    r0.append(r2)
                    r2 = 41
                    r0.append(r2)
                    java.lang.String r2 = r0.toString()
                    return r2
            }
        }

        public AbstractC0289b() {
                r0 = this;
                r0.<init>()
                return
        }

        public abstract Z0.c a();
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "coil.compose.AsyncImagePainter$onRemembered$1", f = "AsyncImagePainter.kt", l = {307}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y5.b f26734b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends kotlin.jvm.internal.n implements p308oi.a<p178i6.g> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Y5.b f26735a;

            public a(Y5.b r1) {
                    r0 = this;
                    r0.f26735a = r1
                    r1 = 0
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.a
            public final p178i6.g invoke() {
                    r0 = this;
                    Y5.b r0 = r0.f26735a
                    z0.C0 r0 = r0.f26717U
                    java.lang.Object r0 = r0.getValue()
                    i6.g r0 = (p178i6.g) r0
                    return r0
            }
        }

        /* JADX INFO: renamed from: Y5.b$c$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "coil.compose.AsyncImagePainter$onRemembered$1$2", f = "AsyncImagePainter.kt", l = {306}, m = "invokeSuspend")
        public static final class C0291b extends p150gi.i implements p308oi.p<p178i6.g, kotlin.coroutines.Continuation<? super Y5.b.AbstractC0289b>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f26736a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f26737b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Y5.b f26738c;

            public C0291b(Y5.b r1, kotlin.coroutines.Continuation<? super Y5.b.c.C0291b> r2) {
                    r0 = this;
                    r0.f26738c = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    Y5.b$c$b r0 = new Y5.b$c$b
                    Y5.b r1 = r1.f26738c
                    r0.<init>(r1, r3)
                    r0.f26737b = r2
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(p178i6.g r1, kotlin.coroutines.Continuation<? super Y5.b.AbstractC0289b> r2) {
                    r0 = this;
                    i6.g r1 = (p178i6.g) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Y5.b$c$b r0 = (Y5.b.c.C0291b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.f26736a
                    r2 = 1
                    if (r1 == 0) goto L1a
                    if (r1 != r2) goto L12
                    java.lang.Object r7 = r7.f26737b
                    Y5.b r7 = (Y5.b) r7
                    p020ai.r.b(r8)
                    goto L84
                L12:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L1a:
                    p020ai.r.b(r8)
                    java.lang.Object r8 = r7.f26737b
                    i6.g r8 = (p178i6.g) r8
                    Y5.b r1 = r7.f26738c
                    z0.C0 r3 = r1.f26718V
                    java.lang.Object r3 = r3.getValue()
                    X5.g r3 = (X5.g) r3
                    i6.g$a r4 = p178i6.g.a(r8)
                    Y5.c r5 = new Y5.c
                    r5.<init>(r1)
                    r4.f59617d = r5
                    r4.c()
                    i6.d r8 = r8.f59588D
                    j6.h r5 = r8.f59575a
                    if (r5 != 0) goto L49
                    Y5.e r5 = new Y5.e
                    r5.<init>(r1)
                    r4.f59631s = r5
                    r4.c()
                L49:
                    j6.f r5 = r8.f59576b
                    if (r5 != 0) goto L6a
                    m1.k r5 = r1.f26713L
                    j6.d r6 = Y5.w.f26788b
                    m1.k$a$e r6 = p252m1.InterfaceC5453k.a.f64980b
                    boolean r6 = kotlin.jvm.internal.l.c(r5, r6)
                    if (r6 == 0) goto L5b
                    r5 = r2
                    goto L61
                L5b:
                    m1.k$a$f r6 = p252m1.InterfaceC5453k.a.f64983e
                    boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
                L61:
                    if (r5 == 0) goto L66
                    j6.f r5 = p198j6.f.FIT
                    goto L68
                L66:
                    j6.f r5 = p198j6.f.FILL
                L68:
                    r4.f59632t = r5
                L6a:
                    j6.c r5 = p198j6.c.EXACT
                    j6.c r8 = r8.f59578d
                    if (r8 == r5) goto L74
                    j6.c r8 = p198j6.c.INEXACT
                    r4.f59619f = r8
                L74:
                    i6.g r8 = r4.a()
                    r7.f26737b = r1
                    r7.f26736a = r2
                    java.lang.Object r8 = r3.b(r8, r7)
                    if (r8 != r0) goto L83
                    return r0
                L83:
                    r7 = r1
                L84:
                    i6.h r8 = (p178i6.h) r8
                    Y5.b$a r0 = Y5.b.f26711W
                    r7.getClass()
                    boolean r0 = r8 instanceof p178i6.o
                    if (r0 == 0) goto L9d
                    Y5.b$b$d r0 = new Y5.b$b$d
                    i6.o r8 = (p178i6.o) r8
                    android.graphics.drawable.Drawable r1 = r8.f59657a
                    Z0.c r7 = r7.j(r1)
                    r0.<init>(r7, r8)
                    return r0
                L9d:
                    boolean r0 = r8 instanceof p178i6.e
                    if (r0 == 0) goto Lb6
                    Y5.b$b$b r0 = new Y5.b$b$b
                    r1 = r8
                    i6.e r1 = (p178i6.e) r1
                    android.graphics.drawable.Drawable r1 = r1.f59580a
                    if (r1 == 0) goto Laf
                    Z0.c r7 = r7.j(r1)
                    goto Lb0
                Laf:
                    r7 = 0
                Lb0:
                    i6.e r8 = (p178i6.e) r8
                    r0.<init>(r7, r8)
                    return r0
                Lb6:
                    ai.n r7 = new ai.n
                    r7.<init>()
                    throw r7
            }
        }

        /* JADX INFO: renamed from: Y5.b$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0292c implements Qj.InterfaceC1833h, kotlin.jvm.internal.InterfaceC5264h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Y5.b f26739a;

            public C0292c(Y5.b r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f26739a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    Y5.b$b r1 = (Y5.b.AbstractC0289b) r1
                    Y5.b$a r2 = Y5.b.f26711W
                    Y5.b r0 = r0.f26739a
                    r0.k(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    return r0
            }

            public final boolean equals(java.lang.Object r3) {
                    r2 = this;
                    boolean r0 = r3 instanceof Qj.InterfaceC1833h
                    r1 = 0
                    if (r0 == 0) goto L18
                    boolean r0 = r3 instanceof kotlin.jvm.internal.InterfaceC5264h
                    if (r0 == 0) goto L18
                    ai.f r2 = r2.getFunctionDelegate()
                    kotlin.jvm.internal.h r3 = (kotlin.jvm.internal.InterfaceC5264h) r3
                    ai.f r3 = r3.getFunctionDelegate()
                    boolean r2 = r2.equals(r3)
                    return r2
                L18:
                    return r1
            }

            @Override // kotlin.jvm.internal.InterfaceC5264h
            public final p020ai.InterfaceC2826f<?> getFunctionDelegate() {
                    r7 = this;
                    kotlin.jvm.internal.a r0 = new kotlin.jvm.internal.a
                    java.lang.String r5 = "updateState(Lcoil/compose/AsyncImagePainter$State;)V"
                    r6 = 4
                    r1 = 2
                    Y5.b r2 = r7.f26739a
                    java.lang.Class<Y5.b> r3 = Y5.b.class
                    java.lang.String r4 = "updateState"
                    r0.<init>(r1, r2, r3, r4, r5, r6)
                    return r0
            }

            public final int hashCode() {
                    r0 = this;
                    ai.f r0 = r0.getFunctionDelegate()
                    int r0 = r0.hashCode()
                    return r0
            }
        }

        public c(Y5.b r1, kotlin.coroutines.Continuation<? super Y5.b.c> r2) {
                r0 = this;
                r0.f26734b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                Y5.b$c r1 = new Y5.b$c
                Y5.b r0 = r0.f26734b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Y5.b$c r0 = (Y5.b.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f26733a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L3b
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                Y5.b$c$a r6 = new Y5.b$c$a
                Y5.b r1 = r5.f26734b
                r6.<init>(r1)
                Qj.m0 r6 = C4.f.l(r6)
                Y5.b$c$b r3 = new Y5.b$c$b
                r4 = 0
                r3.<init>(r1, r4)
                Rj.k r6 = com.apple.android.music.library3.Q0.C(r6, r3)
                Y5.b$c$c r3 = new Y5.b$c$c
                r3.<init>(r1)
                r5.f26733a = r2
                java.lang.Object r5 = r6.collect(r3, r5)
                if (r5 != r0) goto L3b
                return r0
            L3b:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    static {
            Y5.b$a r0 = Y5.b.a.f26726a
            Y5.b.f26711W = r0
            return
    }

    public b(p178i6.g r4, X5.g r5) {
            r3 = this;
            r3.<init>()
            U0.f r0 = new U0.f
            r1 = 0
            r0.<init>(r1)
            Qj.y0 r0 = Qj.z0.a(r0)
            r3.f26720g = r0
            r0 = 0
            z0.C0 r1 = C4.f.h(r0)
            r3.f26721h = r1
            z0.z0 r1 = new z0.z0
            r2 = 1065353216(0x3f800000, float:1.0)
            r1.<init>(r2)
            r3.f26722j = r1
            z0.C0 r0 = C4.f.h(r0)
            r3.f26723k = r0
            Y5.b$b$a r0 = Y5.b.AbstractC0289b.a.f26727a
            r3.l = r0
            Y5.b$a r1 = Y5.b.f26711W
            r3.f26725y = r1
            m1.k$a$e r1 = p252m1.InterfaceC5453k.a.f64980b
            r3.f26713L = r1
            r1 = 1
            r3.f26714M = r1
            z0.C0 r0 = C4.f.h(r0)
            r3.f26716T = r0
            z0.C0 r4 = C4.f.h(r4)
            r3.f26717U = r4
            z0.C0 r4 = C4.f.h(r5)
            r3.f26718V = r4
            return
    }

    @Override // Z0.c
    public final boolean a(float r1) {
            r0 = this;
            z0.z0 r0 = r0.f26722j
            r0.o(r1)
            r0 = 1
            return r0
    }

    @Override // Z0.c
    public final boolean b(V0.C2559z r1) {
            r0 = this;
            z0.C0 r0 = r0.f26723k
            r0.setValue(r1)
            r0 = 1
            return r0
    }

    @Override // p506z0.InterfaceC6961c1
    public final void d() {
            r5 = this;
            Uj.d r0 = r5.f26719f
            if (r0 == 0) goto L5
            return
        L5:
            Nj.L0 r0 = Gj.p.c()
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            Oj.e r1 = r1.z0()
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            Uj.d r0 = Nj.H.a(r0)
            r5.f26719f = r0
            Z0.c r1 = r5.f26724x
            boolean r2 = r1 instanceof p506z0.InterfaceC6961c1
            r3 = 0
            if (r2 == 0) goto L25
            z0.c1 r1 = (p506z0.InterfaceC6961c1) r1
            goto L26
        L25:
            r1 = r3
        L26:
            if (r1 == 0) goto L2b
            r1.d()
        L2b:
            boolean r1 = r5.f26715Q
            if (r1 == 0) goto L6b
            z0.C0 r0 = r5.f26717U
            java.lang.Object r0 = r0.getValue()
            i6.g r0 = (p178i6.g) r0
            i6.g$a r0 = p178i6.g.a(r0)
            z0.C0 r1 = r5.f26718V
            java.lang.Object r1 = r1.getValue()
            X5.g r1 = (X5.g) r1
            i6.c r1 = r1.a()
            r0.f59615b = r1
            r0.w = r3
            i6.g r0 = r0.a()
            Y5.b$b$c r1 = new Y5.b$b$c
            i6.c r2 = r0.f59589E
            r2.getClass()
            android.graphics.drawable.ColorDrawable r2 = r0.f59585A
            java.lang.Integer r4 = r0.f59613z
            android.graphics.drawable.Drawable r0 = p276n6.f.b(r0, r2, r4)
            if (r0 == 0) goto L64
            Z0.c r3 = r5.j(r0)
        L64:
            r1.<init>(r3)
            r5.k(r1)
            return
        L6b:
            Y5.b$c r1 = new Y5.b$c
            r1.<init>(r5, r3)
            r5 = 3
            Nj.C1699g.c(r0, r3, r3, r1, r5)
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
            r2 = this;
            Uj.d r0 = r2.f26719f
            r1 = 0
            if (r0 == 0) goto L8
            Nj.H.d(r0, r1)
        L8:
            r2.f26719f = r1
            Z0.c r2 = r2.f26724x
            boolean r0 = r2 instanceof p506z0.InterfaceC6961c1
            if (r0 == 0) goto L13
            r1 = r2
            z0.c1 r1 = (p506z0.InterfaceC6961c1) r1
        L13:
            if (r1 == 0) goto L18
            r1.e()
        L18:
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void f() {
            r2 = this;
            Uj.d r0 = r2.f26719f
            r1 = 0
            if (r0 == 0) goto L8
            Nj.H.d(r0, r1)
        L8:
            r2.f26719f = r1
            Z0.c r2 = r2.f26724x
            boolean r0 = r2 instanceof p506z0.InterfaceC6961c1
            if (r0 == 0) goto L13
            r1 = r2
            z0.c1 r1 = (p506z0.InterfaceC6961c1) r1
        L13:
            if (r1 == 0) goto L18
            r1.f()
        L18:
            return
    }

    @Override // Z0.c
    public final long h() {
            r2 = this;
            z0.C0 r2 = r2.f26721h
            java.lang.Object r2 = r2.getValue()
            Z0.c r2 = (Z0.c) r2
            if (r2 == 0) goto Lf
            long r0 = r2.h()
            return r0
        Lf:
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            return r0
    }

    @Override // Z0.c
    public final void i(X0.e r8) {
            r7 = this;
            long r0 = r8.c()
            U0.f r2 = new U0.f
            r2.<init>(r0)
            Qj.y0 r0 = r7.f26720g
            r0.getClass()
            r1 = 0
            r0.j(r1, r2)
            z0.C0 r0 = r7.f26721h
            java.lang.Object r0 = r0.getValue()
            r1 = r0
            Z0.c r1 = (Z0.c) r1
            if (r1 == 0) goto L34
            long r3 = r8.c()
            z0.z0 r0 = r7.f26722j
            float r5 = r0.a()
            z0.C0 r7 = r7.f26723k
            java.lang.Object r7 = r7.getValue()
            r6 = r7
            V0.z r6 = (V0.C2559z) r6
            r2 = r8
            r1.g(r2, r3, r5, r6)
        L34:
            return
    }

    public final Z0.c j(android.graphics.drawable.Drawable r2) {
            r1 = this;
            boolean r0 = r2 instanceof android.graphics.drawable.BitmapDrawable
            if (r0 == 0) goto L16
            android.graphics.drawable.BitmapDrawable r2 = (android.graphics.drawable.BitmapDrawable) r2
            android.graphics.Bitmap r2 = r2.getBitmap()
            V0.g r0 = new V0.g
            r0.<init>(r2)
            int r1 = r1.f26714M
            Z0.a r1 = Z0.b.a(r0, r1)
            return r1
        L16:
            Cd.a r1 = new Cd.a
            android.graphics.drawable.Drawable r2 = r2.mutate()
            r1.<init>(r2)
            return r1
    }

    public final void k(Y5.b.AbstractC0289b r13) {
            r12 = this;
            Y5.b$b r0 = r12.l
            oi.l<? super Y5.b$b, ? extends Y5.b$b> r1 = r12.f26725y
            java.lang.Object r13 = r1.invoke(r13)
            Y5.b$b r13 = (Y5.b.AbstractC0289b) r13
            r12.l = r13
            z0.C0 r1 = r12.f26716T
            r1.setValue(r13)
            boolean r1 = r13 instanceof Y5.b.AbstractC0289b.d
            r2 = 0
            if (r1 == 0) goto L1c
            r1 = r13
            Y5.b$b$d r1 = (Y5.b.AbstractC0289b.d) r1
            i6.o r1 = r1.f26732b
            goto L25
        L1c:
            boolean r1 = r13 instanceof Y5.b.AbstractC0289b.C0290b
            if (r1 == 0) goto L60
            r1 = r13
            Y5.b$b$b r1 = (Y5.b.AbstractC0289b.C0290b) r1
            i6.e r1 = r1.f26729b
        L25:
            i6.g r3 = r1.b()
            m6.c$a r3 = r3.f59597h
            Y5.f$a r4 = Y5.f.f26747a
            m6.c r3 = r3.a(r4, r1)
            boolean r4 = r3 instanceof p257m6.a
            if (r4 == 0) goto L60
            Z0.c r4 = r0.a()
            boolean r5 = r0 instanceof Y5.b.AbstractC0289b.c
            if (r5 == 0) goto L3f
            r7 = r4
            goto L40
        L3f:
            r7 = r2
        L40:
            Z0.c r8 = r13.a()
            m1.k r9 = r12.f26713L
            m6.a r3 = (p257m6.a) r3
            boolean r4 = r1 instanceof p178i6.o
            if (r4 == 0) goto L56
            i6.o r1 = (p178i6.o) r1
            boolean r1 = r1.f59663g
            if (r1 != 0) goto L53
            goto L56
        L53:
            r1 = 0
        L54:
            r11 = r1
            goto L58
        L56:
            r1 = 1
            goto L54
        L58:
            Y5.l r6 = new Y5.l
            int r10 = r3.f65107c
            r6.<init>(r7, r8, r9, r10, r11)
            goto L61
        L60:
            r6 = r2
        L61:
            if (r6 == 0) goto L64
            goto L68
        L64:
            Z0.c r6 = r13.a()
        L68:
            r12.f26724x = r6
            z0.C0 r1 = r12.f26721h
            r1.setValue(r6)
            Uj.d r1 = r12.f26719f
            if (r1 == 0) goto L9e
            Z0.c r1 = r0.a()
            Z0.c r3 = r13.a()
            if (r1 == r3) goto L9e
            Z0.c r0 = r0.a()
            boolean r1 = r0 instanceof p506z0.InterfaceC6961c1
            if (r1 == 0) goto L88
            z0.c1 r0 = (p506z0.InterfaceC6961c1) r0
            goto L89
        L88:
            r0 = r2
        L89:
            if (r0 == 0) goto L8e
            r0.f()
        L8e:
            Z0.c r0 = r13.a()
            boolean r1 = r0 instanceof p506z0.InterfaceC6961c1
            if (r1 == 0) goto L99
            r2 = r0
            z0.c1 r2 = (p506z0.InterfaceC6961c1) r2
        L99:
            if (r2 == 0) goto L9e
            r2.d()
        L9e:
            oi.l<? super Y5.b$b, kotlin.Unit> r12 = r12.f26712H
            if (r12 == 0) goto La5
            r12.invoke(r13)
        La5:
            return
    }
}
