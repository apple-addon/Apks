package O;

import Nj.C1699g;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p173i1.C5058o;
import p173i1.EnumC5059p;
import p242la.C5335f0;
import p291o1.AbstractC5575m;
import p291o1.C5567i;
import p291o1.C5571k;
import p291o1.InterfaceC5565h;
import p312p1.C5675o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class T extends AbstractC5575m implements p291o1.D0, p112f1.d, InterfaceC5565h {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public D0 f13855Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p308oi.l<? super p173i1.I, Boolean> f13856T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f13857U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Q.k f13858V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Pj.c f13859W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public Q.b f13860X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f13861Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f13862Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public E.a f13863a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public E.d f13864b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public E.c f13865c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public E.b f13866d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public E f13867e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Wi.v f13868f0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public x1 f13870h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public C1757j0 f13871i0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f13869g0 = 9205357640488583168L;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f13872j0 = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13873a;

        static {
            int[] iArr = new int[E.a.EnumC0136a.values().length];
            try {
                iArr[E.a.EnumC0136a.NotInitialized.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f13873a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1", f = "Draggable.kt", l = {499, 501, 503, 510, 512, 515}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.F f13874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public kotlin.jvm.internal.F f13875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13876c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f13877d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1", f = "Draggable.kt", l = {506}, m = "invokeSuspend", v = 1)
        public static final class a extends p150gi.i implements p308oi.p<p308oi.l<? super F.b, ? extends Unit>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public kotlin.jvm.internal.F f13879a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f13880b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f13881c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.F<F> f13882d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ T f13883e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(kotlin.jvm.internal.F<F> f10, T t9, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f13882d = f10;
                this.f13883e = t9;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f13882d, this.f13883e, continuation);
                aVar.f13881c = obj;
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(p308oi.l<? super F.b, ? extends Unit> lVar, Continuation<? super Unit> continuation) {
                return ((a) create(lVar, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002b  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0041 -> B:25:0x0053). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x004d -> B:24:0x0050). Please report as a decompilation issue!!! */
            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                p308oi.l lVar;
                kotlin.jvm.internal.F<F> f10;
                F f11;
                T t9;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f13880b;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    lVar = (p308oi.l) this.f13881c;
                    f10 = this.f13882d;
                    f11 = f10.f62969a;
                    if (!(f11 instanceof F.d) || (f11 instanceof F.a)) {
                        return Unit.f62964a;
                    }
                    t9 = 0;
                    F.b bVar = f11 instanceof F.b ? (F.b) f11 : null;
                    if (bVar != null) {
                        lVar.invoke(bVar);
                    }
                    Pj.c cVar = this.f13883e.f13859W;
                    if (cVar != null) {
                        this.f13881c = lVar;
                        this.f13879a = f10;
                        this.f13880b = 1;
                        obj = cVar.F(this);
                        if (obj == aVar) {
                            return aVar;
                        }
                    }
                    f10.f62969a = t9;
                    f10 = this.f13882d;
                    f11 = f10.f62969a;
                    if (f11 instanceof F.d) {
                    }
                    return Unit.f62964a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f10 = this.f13879a;
                lVar = (p308oi.l) this.f13881c;
                p020ai.r.b(obj);
                t9 = (F) obj;
                f10.f62969a = t9;
                f10 = this.f13882d;
                f11 = f10.f62969a;
                if (f11 instanceof F.d) {
                }
                return Unit.f62964a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = T.this.new b(continuation);
            bVar.f13877d = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0032 A[PHI: r1 r4
          0x0032: PHI (r1v11 kotlin.jvm.internal.F) = (r1v3 kotlin.jvm.internal.F), (r1v16 kotlin.jvm.internal.F) binds: [B:13:0x002f, B:36:0x00a8] A[DONT_GENERATE, DONT_INLINE]
          0x0032: PHI (r4v6 Nj.G) = (r4v4 Nj.G), (r4v7 Nj.G) binds: [B:13:0x002f, B:36:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:19:0x0056 A[PHI: r5
          0x0056: PHI (r5v7 Nj.G) = (r5v0 Nj.G), (r5v3 Nj.G), (r5v3 Nj.G), (r5v3 Nj.G), (r5v5 Nj.G), (r5v8 Nj.G) binds: [B:18:0x004e, B:45:0x00ca, B:47:0x00d7, B:41:0x00c3, B:30:0x0082, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:21:0x005c  */
        /* JADX WARN: Code duplicated, block: B:23:0x0065  */
        /* JADX WARN: Code duplicated, block: B:26:0x0076  */
        /* JADX WARN: Code duplicated, block: B:31:0x0084  */
        /* JADX WARN: Code duplicated, block: B:34:0x0096  */
        /* JADX WARN: Code duplicated, block: B:44:0x00c8 A[Catch: CancellationException -> 0x00c6, TryCatch #2 {CancellationException -> 0x00c6, blocks: (B:38:0x00ab, B:40:0x00b1, B:44:0x00c8, B:46:0x00cc), top: B:59:0x00ab }] */
        /* JADX WARN: Code duplicated, block: B:46:0x00cc A[Catch: CancellationException -> 0x00c6, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00c6, blocks: (B:38:0x00ab, B:40:0x00b1, B:44:0x00c8, B:46:0x00cc), top: B:59:0x00ab }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0082 -> B:19:0x0056). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00c3 -> B:19:0x0056). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ca -> B:19:0x0056). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00d7 -> B:19:0x0056). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00e5 -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                Method dump skipped, instruction units count: 254
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: O.T.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public T(p308oi.l<? super p173i1.I, Boolean> lVar, boolean z10, Q.k kVar, D0 d10) {
        this.f13855Q = d10;
        this.f13856T = lVar;
        this.f13857U = z10;
        this.f13858V = kVar;
    }

    public static void B2(T t9, p173i1.x xVar, long j10, long j11, int i10) {
        if ((i10 & 4) != 0) {
            j11 = 0;
        }
        E.c cVar = t9.f13865c0;
        if (cVar == null) {
            cVar = new E.c();
            cVar.f13735a = null;
            cVar.f13736b = Long.MAX_VALUE;
            cVar.f13737c = false;
            t9.f13865c0 = cVar;
        }
        cVar.f13735a = xVar;
        cVar.f13736b = j10;
        x1 x1Var = t9.f13870h0;
        if (x1Var == null) {
            t9.f13870h0 = new x1(t9.f13855Q);
        } else {
            x1Var.f14313a = t9.f13855Q;
            x1Var.f14314b = j11;
        }
        cVar.f13737c = false;
        t9.f13867e0 = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object u2(T t9, p150gi.c cVar) {
        U u9;
        t9.getClass();
        if (cVar instanceof U) {
            u9 = (U) cVar;
            int i10 = u9.f13890c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                u9.f13890c = i10 - Integer.MIN_VALUE;
            } else {
                u9 = new U(t9, cVar);
            }
        } else {
            u9 = new U(t9, cVar);
        }
        Object obj = u9.f13888a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = u9.f13890c;
        if (i11 == 0) {
            p020ai.r.b(obj);
            Q.b bVar = t9.f13860X;
            if (bVar != null) {
                Q.k kVar = t9.f13858V;
                if (kVar != null) {
                    Q.a aVar2 = new Q.a(bVar);
                    u9.f13890c = 1;
                    if (kVar.b(aVar2, u9) == aVar) {
                        return aVar;
                    }
                }
            }
            t9.E2(new F.d(0L, false));
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        t9.f13860X = null;
        t9.E2(new F.d(0L, false));
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object v2(T t9, F.c cVar, p150gi.c cVar2) {
        V v9;
        Q.k kVar;
        Q.b bVar;
        F.c cVar3;
        Q.b bVar2;
        t9.getClass();
        if (cVar2 instanceof V) {
            v9 = (V) cVar2;
            int i10 = v9.f13900e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                v9.f13900e = i10 - Integer.MIN_VALUE;
            } else {
                v9 = new V(t9, cVar2);
            }
        } else {
            v9 = new V(t9, cVar2);
        }
        Object obj = v9.f13898c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = v9.f13900e;
        if (i11 == 0) {
            p020ai.r.b(obj);
            Q.b bVar3 = t9.f13860X;
            if (bVar3 != null && (kVar = t9.f13858V) != null) {
                Q.a aVar2 = new Q.a(bVar3);
                v9.f13896a = cVar;
                v9.f13900e = 1;
                if (kVar.b(aVar2, v9) != aVar) {
                }
                return aVar;
            }
            t9.f13860X = bVar;
            t9.D2(cVar.f13742a);
            return Unit.f62964a;
        }
        if (i11 == 1) {
            cVar = v9.f13896a;
            p020ai.r.b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar2 = v9.f13897b;
            cVar3 = v9.f13896a;
            p020ai.r.b(obj);
        }
        bVar = bVar2;
        cVar = cVar3;
        t9.f13860X = bVar;
        t9.D2(cVar.f13742a);
        return Unit.f62964a;
        bVar = new Q.b();
        Q.k kVar2 = t9.f13858V;
        if (kVar2 != null) {
            v9.f13896a = cVar;
            v9.f13897b = bVar;
            v9.f13900e = 2;
            if (kVar2.b(bVar, v9) != aVar) {
                cVar3 = cVar;
                bVar2 = bVar;
                bVar = bVar2;
                cVar = cVar3;
            }
            return aVar;
        }
        t9.f13860X = bVar;
        t9.D2(cVar.f13742a);
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object w2(T t9, F.d dVar, p150gi.c cVar) {
        W w;
        t9.getClass();
        if (cVar instanceof W) {
            w = (W) cVar;
            int i10 = w.f13910d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w.f13910d = i10 - Integer.MIN_VALUE;
            } else {
                w = new W(t9, cVar);
            }
        } else {
            w = new W(t9, cVar);
        }
        Object obj = w.f13908b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = w.f13910d;
        if (i11 == 0) {
            p020ai.r.b(obj);
            Q.b bVar = t9.f13860X;
            if (bVar != null) {
                Q.k kVar = t9.f13858V;
                if (kVar != null) {
                    Q.c cVar2 = new Q.c(bVar);
                    w.f13907a = dVar;
                    w.f13910d = 1;
                    if (kVar.b(cVar2, w) == aVar) {
                        return aVar;
                    }
                }
            }
            t9.E2(dVar);
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dVar = w.f13907a;
        p020ai.r.b(obj);
        t9.f13860X = null;
        t9.E2(dVar);
        return Unit.f62964a;
    }

    public final void A2(p173i1.x xVar, long j10, x1 x1Var) {
        E.b bVar = this.f13866d0;
        if (bVar == null) {
            bVar = new E.b();
            bVar.f13733a = null;
            bVar.f13734b = Long.MAX_VALUE;
            this.f13866d0 = bVar;
        }
        bVar.f13733a = xVar;
        bVar.f13734b = j10;
        x1Var.f14314b = 0L;
        this.f13867e0 = bVar;
    }

    @Override // p112f1.d
    public final void C1() {
        C1757j0 c1757j0 = this.f13871i0;
        if (c1757j0 != null) {
            c1757j0.a();
            T t9 = c1757j0.f14049a;
            if (t9.f13861Y) {
                t9.C2(F.a.f13739a);
            }
            c1757j0.f14055g = null;
            C0 c10 = c1757j0.f14059k;
            c10.f13714a = 0;
            c10.f13715b.clear();
        }
    }

    public final void C2(F f10) {
        if ((f10 instanceof F.c) && !this.f13861Y) {
            this.f13861Y = true;
            K2();
        }
        F2().e(f10);
    }

    public abstract void D2(long j10);

    public abstract void E2(F.d dVar);

    public final Pj.h<F> F2() {
        Pj.c cVar = this.f13859W;
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalArgumentException("Events channel not initialized.");
    }

    public final Wi.v G2() {
        Wi.v vVar = this.f13868f0;
        if (vVar != null) {
            return vVar;
        }
        throw new IllegalArgumentException("Velocity Tracker not initialized.");
    }

    public final void H2(p173i1.x xVar, long j10) {
        long jY = C5571k.f(this.f14367a).y(0L);
        if (!U0.c.b(this.f13869g0, 9205357640488583168L) && !U0.c.b(jY, this.f13869g0)) {
            this.f13872j0 = U0.c.f(this.f13872j0, U0.c.e(jY, this.f13869g0));
        }
        this.f13869g0 = jY;
        com.apple.android.music.library3.librarypin.p.c(G2(), xVar, this.f13872j0);
        F2().e(new F.b(j10, false));
    }

    public final void I2(p173i1.x xVar, p173i1.x xVar2, long j10) {
        if (this.f13868f0 == null) {
            this.f13868f0 = new Wi.v(1);
        }
        com.apple.android.music.library3.librarypin.p.c(G2(), xVar, 0L);
        long jE = U0.c.e(xVar2.f59533c, j10);
        this.f13872j0 = 0L;
        if (this.f13856T.invoke(new p173i1.I(xVar.f59539i)).booleanValue()) {
            if (!this.f13861Y) {
                if (this.f13859W == null) {
                    this.f13859W = Pj.k.a(Log.LOG_LEVEL_OFF, 6, null);
                }
                K2();
            }
            this.f13869g0 = C5571k.f(this).y(0L);
            F2().e(new F.c(jE));
        }
    }

    public abstract boolean J2();

    public final void K2() {
        this.f13861Y = true;
        if (this.f13859W == null) {
            this.f13859W = Pj.k.a(Log.LOG_LEVEL_OFF, 6, null);
        }
        C1699g.c(f2(), null, null, new b(null), 3);
    }

    public final void L2(p308oi.l<? super p173i1.I, Boolean> lVar, boolean z10, Q.k kVar, D0 d10, boolean z11) {
        this.f13856T = lVar;
        boolean z12 = true;
        if (this.f13857U != z10) {
            this.f13857U = z10;
            if (!z10) {
                x2();
                this.f13871i0 = null;
            }
            z11 = true;
        }
        if (!kotlin.jvm.internal.l.c(this.f13858V, kVar)) {
            x2();
            this.f13858V = kVar;
        }
        if (this.f13855Q != d10) {
            this.f13855Q = d10;
        } else {
            z12 = z11;
        }
        if (z12) {
            if (this.f13862Z) {
                z2();
                if (this.f13861Y) {
                    F2().e(F.a.f13739a);
                }
                this.f13868f0 = null;
            }
            C1757j0 c1757j0 = this.f13871i0;
            if (c1757j0 != null) {
                c1757j0.a();
                T t9 = c1757j0.f14049a;
                if (t9.f13861Y) {
                    t9.C2(F.a.f13739a);
                }
                c1757j0.f14055g = null;
                C0 c10 = c1757j0.f14059k;
                c10.f13714a = 0;
                c10.f13715b.clear();
            }
        }
    }

    @Override // p112f1.d
    public final void V0(p112f1.a aVar, EnumC5059p enumC5059p) {
        Object obj;
        Object obj2;
        boolean z10;
        float f10;
        Object obj3;
        p112f1.c cVar;
        long j10;
        float fIntBitsToFloat;
        Object obj4;
        Object obj5;
        C1757j0.a.C0138a.EnumC0139a enumC0139a;
        if (this.f13857U) {
            if (this.f13871i0 == null) {
                this.f13871i0 = new C1757j0(this);
            }
            C1757j0 c1757j0 = this.f13871i0;
            if (c1757j0 != null) {
                int i10 = 0;
                if (c1757j0.f14054f == null) {
                    C1757j0.a.C0138a c0138a = c1757j0.f14050b;
                    if (c0138a == null) {
                        c0138a = new C1757j0.a.C0138a(0);
                        c1757j0.f14050b = c0138a;
                    }
                    c1757j0.f14054f = c0138a;
                }
                C1757j0.a aVar2 = c1757j0.f14054f;
                if (aVar2 == null) {
                    throw new IllegalArgumentException("currentDragState should not be null");
                }
                boolean z11 = aVar2 instanceof C1757j0.a.C0138a;
                int i11 = aVar.f57473b;
                ArrayList arrayList = aVar.f57472a;
                T t9 = c1757j0.f14049a;
                if (z11) {
                    C1757j0.a.C0138a c0138a2 = (C1757j0.a.C0138a) aVar2;
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    int size = arrayList.size();
                    while (i10 < size) {
                        p112f1.c cVar2 = (p112f1.c) arrayList.get(i10);
                        if (cVar2.f57483h || !cVar2.f57479d) {
                            return;
                        } else {
                            i10++;
                        }
                    }
                    p112f1.c cVar3 = (p112f1.c) p042bi.v.b0(arrayList);
                    if (C1757j0.b.f14068a[c0138a2.f14060a.ordinal()] == 1) {
                        enumC0139a = !t9.J2() ? C1757j0.a.C0138a.EnumC0139a.Yes : C1757j0.a.C0138a.EnumC0139a.No;
                    } else {
                        enumC0139a = c0138a2.f14060a;
                    }
                    c0138a2.f14060a = enumC0139a;
                    if (enumC5059p == EnumC5059p.Initial && enumC0139a == C1757j0.a.C0138a.EnumC0139a.No) {
                        cVar3.f57484i = true;
                        c0138a2.f14061b = true;
                    }
                    if (enumC5059p == EnumC5059p.Main) {
                        if (enumC0139a == C1757j0.a.C0138a.EnumC0139a.Yes) {
                            C1757j0.c(c1757j0, cVar3, cVar3.f57476a, 0L, 12);
                            return;
                        }
                        if (c0138a2.f14061b) {
                            c1757j0.f(cVar3, cVar3, new p112f1.b(i11), 0L);
                            c1757j0.e(cVar3, new p112f1.b(i11), 0L);
                            C1757j0.a.d dVar = c1757j0.f14051c;
                            if (dVar == null) {
                                dVar = new C1757j0.a.d();
                                dVar.f14067a = Long.MAX_VALUE;
                                c1757j0.f14051c = dVar;
                            }
                            dVar.f14067a = cVar3.f57476a;
                            c1757j0.f14054f = dVar;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!(aVar2 instanceof C1757j0.a.c)) {
                    if (aVar2 instanceof C1757j0.a.b) {
                        C1757j0.a.b bVar = (C1757j0.a.b) aVar2;
                        if (enumC5059p != EnumC5059p.Final) {
                            return;
                        }
                        int size2 = arrayList.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 >= size2) {
                                z10 = true;
                                break;
                            } else {
                                if (((p112f1.c) arrayList.get(i12)).f57484i) {
                                    z10 = false;
                                    break;
                                }
                                i12++;
                            }
                        }
                        int size3 = arrayList.size();
                        while (i10 < size3) {
                            if (((p112f1.c) arrayList.get(i10)).f57479d) {
                                if (arrayList.isEmpty()) {
                                    break;
                                }
                                if (z10) {
                                    long jO = B3.h.o((p112f1.c) p042bi.v.b0(arrayList), t9.f13855Q, new p112f1.b(i11));
                                    p112f1.c cVar4 = bVar.f14062a;
                                    kotlin.jvm.internal.l.d(cVar4);
                                    long jE = U0.c.e(jO, B3.h.o(cVar4, t9.f13855Q, new p112f1.b(i11)));
                                    p112f1.c cVar5 = bVar.f14062a;
                                    if (cVar5 == null) {
                                        throw new IllegalArgumentException("AwaitGesturePickup.initialDown was not initialized.");
                                    }
                                    C1757j0.c(c1757j0, cVar5, bVar.f14063b, jE, 8);
                                    return;
                                }
                                return;
                            }
                            i10++;
                        }
                        c1757j0.a();
                        return;
                    }
                    if (!(aVar2 instanceof C1757j0.a.d)) {
                        throw new p020ai.n();
                    }
                    C1757j0.a.d dVar2 = (C1757j0.a.d) aVar2;
                    if (enumC5059p != EnumC5059p.Main) {
                        return;
                    }
                    long j11 = dVar2.f14067a;
                    int size4 = arrayList.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 >= size4) {
                            obj = null;
                            break;
                        }
                        obj = arrayList.get(i13);
                        if (p173i1.w.a(((p112f1.c) obj).f57476a, j11)) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                    p112f1.c cVar6 = (p112f1.c) obj;
                    if (cVar6 == null) {
                        return;
                    }
                    if (!B3.h.d(cVar6)) {
                        if (cVar6.f57484i) {
                            t9.C2(F.a.f13739a);
                            return;
                        }
                        D0 d10 = t9.f13855Q;
                        p112f1.b bVar2 = new p112f1.b(i11);
                        if (U0.c.c(U0.c.e(B3.h.o(cVar6, d10, bVar2), B3.h.p(cVar6, d10, bVar2))) == 0.0f) {
                            return;
                        }
                        D0 d11 = t9.f13855Q;
                        p112f1.b bVar3 = new p112f1.b(i11);
                        c1757j0.e(cVar6, new p112f1.b(i11), cVar6.f57484i ? 0L : U0.c.e(B3.h.o(cVar6, d11, bVar3), B3.h.p(cVar6, d11, bVar3)));
                        cVar6.f57484i = true;
                        return;
                    }
                    int size5 = arrayList.size();
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size5) {
                            obj2 = null;
                            break;
                        }
                        obj2 = arrayList.get(i14);
                        if (((p112f1.c) obj2).f57479d) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                    p112f1.c cVar7 = (p112f1.c) obj2;
                    if (cVar7 != null) {
                        dVar2.f14067a = cVar7.f57476a;
                        return;
                    }
                    if (cVar6.f57484i || !B3.h.d(cVar6)) {
                        t9.C2(F.a.f13739a);
                    } else {
                        B3.h.c(c1757j0.d(), cVar6, t9.f13855Q, new p112f1.b(i11), c1757j0.f14058j, c1757j0.l);
                        float f11 = ((p312p1.p1) C5567i.a(t9, C5675o0.f67976s)).f();
                        long jC = c1757j0.d().c(Ji.e.b(f11, f11));
                        p193j1.b bVar4 = (p193j1.b) c1757j0.d().f25150c;
                        p193j1.d dVar3 = bVar4.f59982a;
                        p193j1.a[] aVarArr = dVar3.f59990d;
                        C5335f0.v(aVarArr, null, 0, aVarArr.length);
                        dVar3.f59991e = 0;
                        p193j1.d dVar4 = bVar4.f59983b;
                        p193j1.a[] aVarArr2 = dVar4.f59990d;
                        C5335f0.v(aVarArr2, null, 0, aVarArr2.length);
                        dVar4.f59991e = 0;
                        bVar4.f59984c = 0L;
                        t9.C2(new F.d(C1737a0.b(jC), true));
                    }
                    c1757j0.a();
                    return;
                }
                C1757j0.a.c cVar8 = (C1757j0.a.c) aVar2;
                if (enumC5059p == EnumC5059p.Initial) {
                    return;
                }
                int size6 = arrayList.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size6) {
                        f10 = 0.0f;
                        obj3 = null;
                        break;
                    } else {
                        obj3 = arrayList.get(i15);
                        f10 = 0.0f;
                        if (p173i1.w.a(((p112f1.c) obj3).f57476a, cVar8.f14065b)) {
                            break;
                        } else {
                            i15++;
                        }
                    }
                }
                p112f1.c cVar9 = (p112f1.c) obj3;
                if (cVar9 == null) {
                    int size7 = arrayList.size();
                    int i16 = 0;
                    while (true) {
                        if (i16 >= size7) {
                            obj5 = null;
                            break;
                        }
                        obj5 = arrayList.get(i16);
                        if (((p112f1.c) obj5).f57479d) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                    cVar9 = (p112f1.c) obj5;
                    if (cVar9 == null) {
                        c1757j0.a();
                        return;
                    }
                    cVar8.f14065b = cVar9.f57476a;
                }
                if (enumC5059p != EnumC5059p.Main) {
                    cVar = cVar9;
                } else if (cVar9.f57484i) {
                    cVar = cVar9;
                    p112f1.c cVar10 = cVar8.f14064a;
                    if (cVar10 == null) {
                        throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
                    }
                    long j12 = cVar8.f14065b;
                    x1 x1Var = c1757j0.f14057i;
                    if (x1Var == null) {
                        throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
                    }
                    c1757j0.b(cVar10, j12, x1Var);
                } else if (B3.h.d(cVar9)) {
                    int size8 = arrayList.size();
                    int i17 = 0;
                    while (true) {
                        if (i17 >= size8) {
                            obj4 = null;
                            break;
                        }
                        Object obj6 = arrayList.get(i17);
                        if (((p112f1.c) obj6).f57479d) {
                            obj4 = obj6;
                            break;
                        }
                        i17++;
                    }
                    p112f1.c cVar11 = (p112f1.c) obj4;
                    if (cVar11 == null) {
                        c1757j0.a();
                    } else {
                        cVar8.f14065b = cVar11.f57476a;
                    }
                    cVar = cVar9;
                } else {
                    p312p1.p1 p1Var = (p312p1.p1) C5567i.a(t9, C5675o0.f67976s);
                    float f12 = S.f13850a;
                    float fG = p1Var.g();
                    x1 x1Var2 = c1757j0.f14057i;
                    if (x1Var2 == null) {
                        throw new IllegalArgumentException("Touch slop detector not initialized.");
                    }
                    long jO2 = B3.h.o(cVar9, t9.f13855Q, new p112f1.b(i11));
                    D0 d12 = t9.f13855Q;
                    long jFloatToRawIntBits = cVar9.f57482g;
                    if (d12 != null) {
                        if (i11 == 1) {
                            fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                            j10 = 4294967295L;
                        } else {
                            j10 = 4294967295L;
                            if (i11 == 2) {
                                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                            }
                        }
                        if (d12 == D0.Horizontal) {
                            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(f10)) & j10);
                        } else {
                            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j10);
                        }
                    }
                    long jA = x1Var2.a(jO2, jFloatToRawIntBits, fG);
                    if ((9223372034707292159L & jA) != 9205357640488583168L) {
                        cVar9.f57484i = true;
                        p112f1.c cVar12 = cVar8.f14064a;
                        kotlin.jvm.internal.l.d(cVar12);
                        cVar = cVar9;
                        c1757j0.f(cVar12, cVar, new p112f1.b(i11), jA);
                        c1757j0.e(cVar, new p112f1.b(i11), jA);
                        C1757j0.a.d dVar5 = c1757j0.f14051c;
                        if (dVar5 == null) {
                            dVar5 = new C1757j0.a.d();
                            dVar5.f14067a = Long.MAX_VALUE;
                            c1757j0.f14051c = dVar5;
                        }
                        dVar5.f14067a = cVar.f57476a;
                        c1757j0.f14054f = dVar5;
                    } else {
                        cVar = cVar9;
                        cVar8.f14066c = true;
                    }
                }
                if (enumC5059p == EnumC5059p.Final && cVar8.f14066c) {
                    if (!cVar.f57484i) {
                        cVar8.f14066c = false;
                        return;
                    }
                    p112f1.c cVar13 = cVar8.f14064a;
                    if (cVar13 == null) {
                        throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
                    }
                    long j13 = cVar8.f14065b;
                    x1 x1Var3 = c1757j0.f14057i;
                    if (x1Var3 == null) {
                        throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
                    }
                    c1757j0.b(cVar13, j13, x1Var3);
                }
            }
        }
    }

    @Override // O0.i.c
    public final void k2() {
        this.f13861Y = false;
        x2();
        this.f13872j0 = 0L;
    }

    @Override // p291o1.D0
    public final void m1() {
        if (this.f13862Z) {
            z2();
            if (this.f13861Y) {
                F2().e(F.a.f13739a);
            }
            this.f13868f0 = null;
        }
        this.f13862Z = false;
    }

    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v26, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v41, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.lang.Object, java.util.List] */
    @Override // p291o1.D0
    public void p0(C5058o c5058o, EnumC5059p enumC5059p, long j10) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        boolean z10 = true;
        this.f13862Z = true;
        if (this.f13857U) {
            if (this.f13867e0 == null) {
                E.a aVar = this.f13863a0;
                if (aVar == null) {
                    aVar = new E.a(0);
                    this.f13863a0 = aVar;
                }
                this.f13867e0 = aVar;
            }
            E e10 = this.f13867e0;
            if (e10 == null) {
                throw new IllegalArgumentException("currentDragState should not be null");
            }
            if (e10 instanceof E.a) {
                E.a aVar2 = (E.a) e10;
                if (!c5058o.f59518a.isEmpty() && n1.f(c5058o, false)) {
                    p173i1.x xVar = (p173i1.x) p042bi.v.b0(c5058o.f59518a);
                    E.a.EnumC0136a enumC0136a = a.f13873a[aVar2.f13731a.ordinal()] == 1 ? !J2() ? E.a.EnumC0136a.Yes : E.a.EnumC0136a.No : aVar2.f13731a;
                    aVar2.f13731a = enumC0136a;
                    if (enumC5059p == EnumC5059p.Initial && enumC0136a == E.a.EnumC0136a.No) {
                        xVar.a();
                        aVar2.f13732b = true;
                    }
                    if (enumC5059p == EnumC5059p.Main) {
                        if (enumC0136a == E.a.EnumC0136a.Yes) {
                            B2(this, xVar, xVar.f59531a, 0L, 12);
                            return;
                        }
                        if (aVar2.f13732b) {
                            I2(xVar, xVar, 0L);
                            H2(xVar, 0L);
                            E.d dVar = this.f13864b0;
                            if (dVar == null) {
                                dVar = new E.d();
                                dVar.f13738a = Long.MAX_VALUE;
                                this.f13864b0 = dVar;
                            }
                            dVar.f13738a = xVar.f59531a;
                            this.f13867e0 = dVar;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (e10 instanceof E.c) {
                E.c cVar = (E.c) e10;
                if (enumC5059p == EnumC5059p.Initial) {
                    return;
                }
                ?? r10 = c5058o.f59518a;
                int size = ((Collection) r10).size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        obj3 = null;
                        break;
                    }
                    Object obj6 = r10.get(i10);
                    if (p173i1.w.a(((p173i1.x) obj6).f59531a, cVar.f13736b)) {
                        obj3 = obj6;
                        break;
                    }
                    i10++;
                }
                p173i1.x xVar2 = (p173i1.x) obj3;
                ?? r11 = c5058o.f59518a;
                if (xVar2 == null) {
                    int size2 = ((Collection) r11).size();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size2) {
                            obj5 = null;
                            break;
                        }
                        obj5 = r11.get(i11);
                        if (((p173i1.x) obj5).f59534d) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                    xVar2 = (p173i1.x) obj5;
                    if (xVar2 == null) {
                        z2();
                        return;
                    }
                    cVar.f13736b = xVar2.f59531a;
                }
                if (enumC5059p == EnumC5059p.Main) {
                    if (xVar2.b()) {
                        p173i1.x xVar3 = cVar.f13735a;
                        if (xVar3 == null) {
                            throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
                        }
                        long j11 = cVar.f13736b;
                        x1 x1Var = this.f13870h0;
                        if (x1Var == null) {
                            throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
                        }
                        A2(xVar3, j11, x1Var);
                    } else if (Oc.c.g(xVar2)) {
                        int size3 = ((Collection) r11).size();
                        int i12 = 0;
                        while (true) {
                            if (i12 >= size3) {
                                obj4 = null;
                                break;
                            }
                            Object obj7 = r11.get(i12);
                            if (((p173i1.x) obj7).f59534d) {
                                obj4 = obj7;
                                break;
                            }
                            i12++;
                        }
                        p173i1.x xVar4 = (p173i1.x) obj4;
                        if (xVar4 == null) {
                            z2();
                        } else {
                            cVar.f13736b = xVar4.f59531a;
                        }
                    } else {
                        float fI = S.i((p312p1.p1) C5567i.a(this, C5675o0.f67976s), xVar2.f59539i);
                        x1 x1Var2 = this.f13870h0;
                        if (x1Var2 == null) {
                            throw new IllegalArgumentException("Touch slop detector not initialized.");
                        }
                        long jA = x1Var2.a(xVar2.f59533c, xVar2.f59537g, fI);
                        if ((9223372034707292159L & jA) != 9205357640488583168L) {
                            xVar2.a();
                            p173i1.x xVar5 = cVar.f13735a;
                            kotlin.jvm.internal.l.d(xVar5);
                            I2(xVar5, xVar2, jA);
                            H2(xVar2, jA);
                            E.d dVar2 = this.f13864b0;
                            if (dVar2 == null) {
                                dVar2 = new E.d();
                                dVar2.f13738a = Long.MAX_VALUE;
                                this.f13864b0 = dVar2;
                            }
                            dVar2.f13738a = xVar2.f59531a;
                            this.f13867e0 = dVar2;
                        } else {
                            cVar.f13737c = true;
                        }
                    }
                }
                if (enumC5059p == EnumC5059p.Final && cVar.f13737c) {
                    if (!xVar2.b()) {
                        cVar.f13737c = false;
                        return;
                    }
                    p173i1.x xVar6 = cVar.f13735a;
                    if (xVar6 == null) {
                        throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
                    }
                    long j12 = cVar.f13736b;
                    x1 x1Var3 = this.f13870h0;
                    if (x1Var3 == null) {
                        throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
                    }
                    A2(xVar6, j12, x1Var3);
                    return;
                }
                return;
            }
            if (e10 instanceof E.b) {
                E.b bVar = (E.b) e10;
                if (enumC5059p != EnumC5059p.Final) {
                    return;
                }
                ?? r12 = c5058o.f59518a;
                int size4 = ((Collection) r12).size();
                for (int i13 = 0; i13 < size4; i13++) {
                    if (((p173i1.x) r12.get(i13)).b()) {
                        z10 = false;
                        break;
                    }
                }
                ?? r13 = c5058o.f59518a;
                int size5 = ((Collection) r13).size();
                for (int i14 = 0; i14 < size5; i14++) {
                    if (((p173i1.x) r13.get(i14)).f59534d) {
                        if (r13.isEmpty()) {
                            break;
                        }
                        if (z10) {
                            long j13 = ((p173i1.x) p042bi.v.b0(r13)).f59533c;
                            p173i1.x xVar7 = bVar.f13733a;
                            kotlin.jvm.internal.l.d(xVar7);
                            long jE = U0.c.e(j13, xVar7.f59533c);
                            p173i1.x xVar8 = bVar.f13733a;
                            if (xVar8 == null) {
                                throw new IllegalArgumentException("AwaitGesturePickup.initialDown was not initialized.");
                            }
                            B2(this, xVar8, bVar.f13734b, jE, 8);
                            return;
                        }
                        return;
                    }
                }
                z2();
                return;
            }
            if (!(e10 instanceof E.d)) {
                throw new p020ai.n();
            }
            E.d dVar3 = (E.d) e10;
            if (enumC5059p != EnumC5059p.Main) {
                return;
            }
            long j14 = dVar3.f13738a;
            ?? r14 = c5058o.f59518a;
            int size6 = ((Collection) r14).size();
            int i15 = 0;
            while (true) {
                if (i15 >= size6) {
                    obj = null;
                    break;
                }
                obj = r14.get(i15);
                if (p173i1.w.a(((p173i1.x) obj).f59531a, j14)) {
                    break;
                } else {
                    i15++;
                }
            }
            p173i1.x xVar9 = (p173i1.x) obj;
            if (xVar9 == null) {
                return;
            }
            if (!Oc.c.g(xVar9)) {
                if (xVar9.b()) {
                    F2().e(F.a.f13739a);
                    return;
                } else {
                    if (U0.c.c(Oc.c.m(xVar9, true)) == 0.0f) {
                        return;
                    }
                    H2(xVar9, Oc.c.m(xVar9, false));
                    xVar9.a();
                    return;
                }
            }
            ?? r15 = c5058o.f59518a;
            int size7 = ((Collection) r15).size();
            int i16 = 0;
            while (true) {
                if (i16 >= size7) {
                    obj2 = null;
                    break;
                }
                obj2 = r15.get(i16);
                if (((p173i1.x) obj2).f59534d) {
                    break;
                } else {
                    i16++;
                }
            }
            p173i1.x xVar10 = (p173i1.x) obj2;
            if (xVar10 != null) {
                dVar3.f13738a = xVar10.f59531a;
                return;
            }
            if (xVar9.b() || !Oc.c.g(xVar9)) {
                F2().e(F.a.f13739a);
            } else {
                com.apple.android.music.library3.librarypin.p.c(G2(), xVar9, 0L);
                float f10 = ((p312p1.p1) C5567i.a(this, C5675o0.f67976s)).f();
                long jC = G2().c(Ji.e.b(f10, f10));
                p193j1.b bVar2 = (p193j1.b) G2().f25150c;
                p193j1.d dVar4 = bVar2.f59982a;
                p193j1.a[] aVarArr = dVar4.f59990d;
                C5335f0.v(aVarArr, null, 0, aVarArr.length);
                dVar4.f59991e = 0;
                p193j1.d dVar5 = bVar2.f59983b;
                p193j1.a[] aVarArr2 = dVar5.f59990d;
                C5335f0.v(aVarArr2, null, 0, aVarArr2.length);
                dVar5.f59991e = 0;
                bVar2.f59984c = 0L;
                F2().e(new F.d(C1737a0.b(jC), false));
                this.f13862Z = false;
            }
            z2();
        }
    }

    public final void x2() {
        Q.b bVar = this.f13860X;
        if (bVar != null) {
            Q.k kVar = this.f13858V;
            if (kVar != null) {
                kVar.a(new Q.a(bVar));
            }
            this.f13860X = null;
        }
    }

    public abstract Object y2(b.a aVar, b bVar);

    public final void z2() {
        E.a aVar = this.f13863a0;
        if (aVar == null) {
            aVar = new E.a(0);
            this.f13863a0 = aVar;
        }
        aVar.f13731a = E.a.EnumC0136a.NotInitialized;
        aVar.f13732b = false;
        this.f13867e0 = aVar;
    }
}
