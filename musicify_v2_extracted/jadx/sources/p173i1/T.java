package p173i1;

import Nj.C1699g;
import Nj.C1709l;
import Nj.G;
import Nj.I;
import Nj.J0;
import O0.i;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.library3.W;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.n;
import p020ai.r;
import p108ei.e;
import p108ei.f;
import p108ei.g;
import p291o1.C5571k;
import p308oi.l;
import p308oi.p;
import p312p1.p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T extends i.c implements O, E, O1.c {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Object f59456L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Object f59457M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Object[] f59458Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public PointerInputEventHandler f59459T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public J0 f59460U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public C5058o f59461V = M.f59444a;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final B0.c<a<?>> f59462W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final B0.c f59463X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final B0.c<a<?>> f59464Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public C5058o f59465Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f59466a0;

    /* JADX INFO: compiled from: MusicApp */
    public final class a<R> implements InterfaceC5046c, O1.c, Continuation<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ T f59467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1709l f59468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C1709l f59469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public EnumC5059p f59470d = EnumC5059p.Main;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final f f59471e = f.f57341a;

        public a(C1709l c1709l) {
            this.f59467a = T.this;
            this.f59468b = c1709l;
        }

        @Override // O1.c
        public final float A1(float f10) {
            return this.f59467a.getDensity() * f10;
        }

        @Override // O1.c
        public final long B(float f10) {
            return this.f59467a.B(f10);
        }

        @Override // O1.c
        public final long C(long j10) {
            return this.f59467a.C(j10);
        }

        @Override // O1.c
        public final float H0(long j10) {
            return this.f59467a.H0(j10);
        }

        @Override // p173i1.InterfaceC5046c
        public final Object H1(EnumC5059p enumC5059p, p150gi.a aVar) throws Throwable {
            C1709l c1709l = new C1709l(1, W.c(aVar));
            c1709l.s();
            this.f59470d = enumC5059p;
            this.f59469c = c1709l;
            Object objR = c1709l.r();
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            return objR;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p173i1.InterfaceC5046c
        public final Object J(long j10, p pVar, p150gi.a aVar) throws Throwable {
            S s10;
            if (aVar instanceof S) {
                s10 = (S) aVar;
                int i10 = s10.f59455c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    s10.f59455c = i10 - Integer.MIN_VALUE;
                } else {
                    s10 = new S(this, aVar);
                }
            } else {
                s10 = new S(this, aVar);
            }
            Object obj = s10.f59453a;
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = s10.f59455c;
            try {
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                    return obj;
                }
                r.b(obj);
                s10.f59455c = 1;
                Object objC1 = c1(j10, pVar, s10);
                return objC1 == aVar2 ? aVar2 : objC1;
            } catch (C5060q unused) {
                return null;
            }
        }

        @Override // O1.c
        public final float K(long j10) {
            return this.f59467a.K(j10);
        }

        @Override // p173i1.InterfaceC5046c
        public final C5058o R0() {
            return T.this.f59461V;
        }

        @Override // O1.c
        public final long U(float f10) {
            return this.f59467a.U(f10);
        }

        @Override // O1.c
        public final long U1(long j10) {
            return this.f59467a.U1(j10);
        }

        @Override // p173i1.InterfaceC5046c
        public final long a() {
            return T.this.f59466a0;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p173i1.InterfaceC5046c
        public final Object c1(long j10, p pVar, p150gi.a aVar) throws Throwable {
            P p8;
            Throwable th2;
            J0 j11;
            C1709l c1709l;
            if (aVar instanceof P) {
                p8 = (P) aVar;
                int i10 = p8.f59449d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    p8.f59449d = i10 - Integer.MIN_VALUE;
                } else {
                    p8 = new P(this, aVar);
                }
            } else {
                p8 = new P(this, aVar);
            }
            Object objInvoke = p8.f59447b;
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = p8.f59449d;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j11 = p8.f59446a;
                try {
                    r.b(objInvoke);
                    j11.a(C5047d.f59478b);
                    return objInvoke;
                } catch (Throwable th3) {
                    th2 = th3;
                    j11.a(C5047d.f59478b);
                    throw th2;
                }
            }
            r.b(objInvoke);
            if (j10 <= 0 && (c1709l = this.f59469c) != null) {
                c1709l.resumeWith(r.a(new C5060q(j10)));
            }
            J0 j0C = C1699g.c(T.this.f2(), null, null, new Q(j10, this, null), 3);
            try {
                p8.f59446a = j0C;
                p8.f59449d = 1;
                objInvoke = pVar.invoke(this, p8);
                if (objInvoke == aVar2) {
                    return aVar2;
                }
                j11 = j0C;
                j11.a(C5047d.f59478b);
                return objInvoke;
            } catch (Throwable th4) {
                th2 = th4;
                j11 = j0C;
                j11.a(C5047d.f59478b);
                throw th2;
            }
        }

        @Override // kotlin.coroutines.Continuation
        public final e getContext() {
            return this.f59471e;
        }

        @Override // O1.c
        public final float getDensity() {
            return this.f59467a.getDensity();
        }

        @Override // p173i1.InterfaceC5046c
        public final p1 getViewConfiguration() {
            T t9 = T.this;
            t9.getClass();
            return C5571k.g(t9).f66485d0;
        }

        @Override // O1.c
        public final float q1(int i10) {
            return this.f59467a.q1(i10);
        }

        @Override // O1.c
        public final float r1(float f10) {
            return f10 / this.f59467a.getDensity();
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
            T t9 = T.this;
            synchronized (t9.f59463X) {
                t9.f59462W.s(this);
                Unit unit = Unit.f62964a;
            }
            this.f59468b.resumeWith(obj);
        }

        @Override // p173i1.InterfaceC5046c
        public final long s0() {
            T t9 = T.this;
            t9.getClass();
            long jU1 = t9.U1(C5571k.g(t9).f66485d0.e());
            long j10 = t9.f59466a0;
            return (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jU1 >> 32)) - ((int) (j10 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jU1 & 4294967295L)) - ((int) (j10 & 4294967295L))) / 2.0f)) & 4294967295L);
        }

        @Override // O1.c
        public final int x0(float f10) {
            return this.f59467a.x0(f10);
        }

        @Override // O1.c
        public final float y1() {
            return this.f59467a.y1();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59473a;

        static {
            int[] iArr = new int[EnumC5059p.values().length];
            try {
                iArr[EnumC5059p.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5059p.Final.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5059p.Main.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f59473a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements l<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a<R> f59474a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(a<R> aVar) {
            super(1);
            this.f59474a = aVar;
        }

        @Override // p308oi.l
        public final Unit invoke(Throwable th2) {
            Throwable th3 = th2;
            a<R> aVar = this.f59474a;
            C1709l c1709l = aVar.f59469c;
            if (c1709l != null) {
                c1709l.q(th3);
            }
            aVar.f59469c = null;
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$onPointerEvent$1", f = "SuspendingPointerInputFilter.kt", l = {718, 720}, m = "invokeSuspend", v = 1)
    public static final class d extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f59475a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return T.this.new d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f59475a;
            if (i10 == 0) {
                r.b(obj);
                T t9 = T.this;
                t9.getClass();
                PointerInputEventHandler pointerInputEventHandler = t9.f59459T;
                this.f59475a = 2;
                if (pointerInputEventHandler.invoke(t9, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public T(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.f59456L = obj;
        this.f59457M = obj2;
        this.f59458Q = objArr;
        this.f59459T = pointerInputEventHandler;
        B0.c<a<?>> cVar = new B0.c<>(0, new a[16]);
        this.f59462W = cVar;
        this.f59463X = cVar;
        this.f59464Y = new B0.c<>(0, new a[16]);
        this.f59466a0 = 0L;
    }

    @Override // p173i1.E
    public final <R> Object F0(p<? super InterfaceC5046c, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super R> continuation) {
        C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        a aVar = new a(c1709l);
        synchronized (this.f59463X) {
            this.f59462W.e(aVar);
            new g(W.c(W.b(aVar, aVar, pVar)), p129fi.a.COROUTINE_SUSPENDED).resumeWith(Unit.f62964a);
        }
        c1709l.u(new c(aVar));
        return c1709l.r();
    }

    @Override // p173i1.O
    public final void M0() {
        J0 j10 = this.f59460U;
        if (j10 != null) {
            j10.Q(new D("Pointer input was reset", 2));
            this.f59460U = null;
        }
    }

    @Override // p291o1.D0
    public final void W1() {
        M0();
    }

    @Override // O1.c
    public final float getDensity() {
        return C5571k.g(this).f66481b0.getDensity();
    }

    @Override // p173i1.E
    public final p1 getViewConfiguration() {
        return C5571k.g(this).f66485d0;
    }

    @Override // O0.i.c
    public final void k2() {
        M0();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p291o1.D0
    public final void m1() {
        C5058o c5058o = this.f59465Z;
        if (c5058o == null) {
            return;
        }
        ?? r10 = c5058o.f59518a;
        int size = ((Collection) r10).size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((x) r10.get(i10)).f59534d) {
                ArrayList arrayList = new ArrayList(r10.size());
                int size2 = ((Collection) r10).size();
                for (int i11 = 0; i11 < size2; i11++) {
                    x xVar = (x) r10.get(i11);
                    long j10 = xVar.f59531a;
                    boolean z10 = xVar.f59534d;
                    int i12 = xVar.f59539i;
                    long j11 = xVar.f59532b;
                    long j12 = xVar.f59533c;
                    arrayList.add(new x(j10, j11, j12, false, xVar.f59535e, j11, j12, z10, z10, i12, 0L));
                }
                C5058o c5058o2 = new C5058o(arrayList, null);
                this.f59461V = c5058o2;
                r2(c5058o2, EnumC5059p.Initial);
                r2(c5058o2, EnumC5059p.Main);
                r2(c5058o2, EnumC5059p.Final);
                this.f59465Z = null;
                return;
            }
        }
    }

    @Override // p291o1.InterfaceC5569j, p291o1.D0
    public final void p() {
        M0();
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    @Override // p291o1.D0
    public final void p0(C5058o c5058o, EnumC5059p enumC5059p, long j10) {
        this.f59466a0 = j10;
        if (enumC5059p == EnumC5059p.Initial) {
            this.f59461V = c5058o;
        }
        if (this.f59460U == null) {
            this.f59460U = C1699g.c(f2(), null, I.UNDISPATCHED, new d(null), 1);
        }
        r2(c5058o, enumC5059p);
        ?? r10 = c5058o.f59518a;
        int size = ((Collection) r10).size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!Oc.c.g((x) r10.get(i10))) {
                this.f59465Z = c5058o;
            }
        }
        c5058o = null;
        this.f59465Z = c5058o;
    }

    public final void r2(C5058o c5058o, EnumC5059p enumC5059p) {
        C1709l c1709l;
        C1709l c1709l2;
        synchronized (this.f59463X) {
            B0.c<a<?>> cVar = this.f59464Y;
            cVar.f(cVar.f757c, this.f59462W);
        }
        try {
            int i10 = b.f59473a[enumC5059p.ordinal()];
            if (i10 == 1 || i10 == 2) {
                B0.c<a<?>> cVar2 = this.f59464Y;
                a<?>[] aVarArr = cVar2.f755a;
                int i11 = cVar2.f757c;
                for (int i12 = 0; i12 < i11; i12++) {
                    a<?> aVar = aVarArr[i12];
                    if (enumC5059p == aVar.f59470d && (c1709l = aVar.f59469c) != null) {
                        aVar.f59469c = null;
                        c1709l.resumeWith(c5058o);
                    }
                }
            } else {
                if (i10 != 3) {
                    throw new p020ai.n();
                }
                B0.c<a<?>> cVar3 = this.f59464Y;
                int i13 = cVar3.f757c - 1;
                a<?>[] aVarArr2 = cVar3.f755a;
                if (i13 < aVarArr2.length) {
                    while (i13 >= 0) {
                        a<?> aVar2 = aVarArr2[i13];
                        if (enumC5059p == aVar2.f59470d && (c1709l2 = aVar2.f59469c) != null) {
                            aVar2.f59469c = null;
                            c1709l2.resumeWith(c5058o);
                        }
                        i13--;
                    }
                }
            }
            this.f59464Y.o();
        } catch (Throwable th2) {
            this.f59464Y.o();
            throw th2;
        }
    }

    @Override // O1.c
    public final float y1() {
        return C5571k.g(this).f66481b0.y1();
    }
}
