package p683i1;

import ai.C8537n;
import ai.C8541r;
import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18773a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import p022B0.C0212c;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.C4111l;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p306Oc.C4446c;
import p625ei.C18311f;
import p625ei.C18312g;
import p625ei.InterfaceC18310e;
import p786o1.C21008k;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21475p1;

/* JADX INFO: renamed from: i1.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19057T extends InterfaceC4280i.c implements InterfaceC19053O, InterfaceC19043E, InterfaceC4289c {

    /* JADX INFO: renamed from: L */
    public Object f61018L;

    /* JADX INFO: renamed from: M */
    public Object f61019M;

    /* JADX INFO: renamed from: Q */
    public Object[] f61020Q;

    /* JADX INFO: renamed from: T */
    public PointerInputEventHandler f61021T;

    /* JADX INFO: renamed from: U */
    public C4059J0 f61022U;

    /* JADX INFO: renamed from: V */
    public C19072o f61023V = C19051M.f61006a;

    /* JADX INFO: renamed from: W */
    public final C0212c<a<?>> f61024W;

    /* JADX INFO: renamed from: X */
    public final C0212c f61025X;

    /* JADX INFO: renamed from: Y */
    public final C0212c<a<?>> f61026Y;

    /* JADX INFO: renamed from: Z */
    public C19072o f61027Z;

    /* JADX INFO: renamed from: a0 */
    public long f61028a0;

    /* JADX INFO: renamed from: i1.T$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a<R> implements InterfaceC19060c, InterfaceC4289c, Continuation<R> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19057T f61029a;

        /* JADX INFO: renamed from: b */
        public final C4111l f61030b;

        /* JADX INFO: renamed from: c */
        public C4111l f61031c;

        /* JADX INFO: renamed from: d */
        public EnumC19073p f61032d = EnumC19073p.Main;

        /* JADX INFO: renamed from: e */
        public final C18311f f61033e = C18311f.f58862a;

        public a(C4111l c4111l) {
            this.f61029a = C19057T.this;
            this.f61030b = c4111l;
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: A1 */
        public final float mo6312A1(float f10) {
            return this.f61029a.getDensity() * f10;
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: B */
        public final long mo6313B(float f10) {
            return this.f61029a.mo6313B(f10);
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: C */
        public final long mo6314C(long j10) {
            return this.f61029a.mo6314C(j10);
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: H0 */
        public final float mo6315H0(long j10) {
            return this.f61029a.mo6315H0(j10);
        }

        @Override // p683i1.InterfaceC19060c
        /* JADX INFO: renamed from: H1 */
        public final Object mo25269H1(EnumC19073p enumC19073p, AbstractC18773a abstractC18773a) throws Throwable {
            C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18773a));
            c4111l.m6245s();
            this.f61032d = enumC19073p;
            this.f61031c = c4111l;
            Object objM6244r = c4111l.m6244r();
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            return objM6244r;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p683i1.InterfaceC19060c
        /* JADX INFO: renamed from: J */
        public final Object mo25270J(long j10, InterfaceC21237p interfaceC21237p, AbstractC18773a abstractC18773a) throws Throwable {
            C19056S c19056s;
            if (abstractC18773a instanceof C19056S) {
                c19056s = (C19056S) abstractC18773a;
                int i10 = c19056s.f61017c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c19056s.f61017c = i10 - Integer.MIN_VALUE;
                } else {
                    c19056s = new C19056S(this, abstractC18773a);
                }
            } else {
                c19056s = new C19056S(this, abstractC18773a);
            }
            Object obj = c19056s.f61015a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c19056s.f61017c;
            try {
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                C8541r.m11034b(obj);
                c19056s.f61017c = 1;
                Object objMo25273c1 = mo25273c1(j10, interfaceC21237p, c19056s);
                return objMo25273c1 == enumC18475a ? enumC18475a : objMo25273c1;
            } catch (C19074q unused) {
                return null;
            }
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: K */
        public final float mo6316K(long j10) {
            return this.f61029a.mo6316K(j10);
        }

        @Override // p683i1.InterfaceC19060c
        /* JADX INFO: renamed from: R0 */
        public final C19072o mo25271R0() {
            return C19057T.this.f61023V;
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: U */
        public final long mo6317U(float f10) {
            return this.f61029a.mo6317U(f10);
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: U1 */
        public final long mo6318U1(long j10) {
            return this.f61029a.mo6318U1(j10);
        }

        @Override // p683i1.InterfaceC19060c
        /* JADX INFO: renamed from: a */
        public final long mo25272a() {
            return C19057T.this.f61028a0;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p683i1.InterfaceC19060c
        /* JADX INFO: renamed from: c1 */
        public final Object mo25273c1(long j10, InterfaceC21237p interfaceC21237p, AbstractC18773a abstractC18773a) throws Throwable {
            C19054P c19054p;
            Throwable th2;
            C4059J0 c4059j0;
            C4111l c4111l;
            if (abstractC18773a instanceof C19054P) {
                c19054p = (C19054P) abstractC18773a;
                int i10 = c19054p.f61011d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c19054p.f61011d = i10 - Integer.MIN_VALUE;
                } else {
                    c19054p = new C19054P(this, abstractC18773a);
                }
            } else {
                c19054p = new C19054P(this, abstractC18773a);
            }
            Object objInvoke = c19054p.f61009b;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c19054p.f61011d;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c4059j0 = c19054p.f61008a;
                try {
                    C8541r.m11034b(objInvoke);
                    c4059j0.mo6132a(C19061d.f61040b);
                    return objInvoke;
                } catch (Throwable th3) {
                    th2 = th3;
                    c4059j0.mo6132a(C19061d.f61040b);
                    throw th2;
                }
            }
            C8541r.m11034b(objInvoke);
            if (j10 <= 0 && (c4111l = this.f61031c) != null) {
                c4111l.resumeWith(C8541r.m11033a(new C19074q(j10)));
            }
            C4059J0 c4059j0M6221c = C4101g.m6221c(C19057T.this.m6437f2(), null, null, new C19055Q(j10, this, null), 3);
            try {
                c19054p.f61008a = c4059j0M6221c;
                c19054p.f61011d = 1;
                objInvoke = interfaceC21237p.invoke(this, c19054p);
                if (objInvoke == enumC18475a) {
                    return enumC18475a;
                }
                c4059j0 = c4059j0M6221c;
                c4059j0.mo6132a(C19061d.f61040b);
                return objInvoke;
            } catch (Throwable th4) {
                th2 = th4;
                c4059j0 = c4059j0M6221c;
                c4059j0.mo6132a(C19061d.f61040b);
                throw th2;
            }
        }

        @Override // kotlin.coroutines.Continuation
        public final InterfaceC18310e getContext() {
            return this.f61033e;
        }

        @Override // p295O1.InterfaceC4289c
        public final float getDensity() {
            return this.f61029a.getDensity();
        }

        @Override // p683i1.InterfaceC19060c
        public final InterfaceC21475p1 getViewConfiguration() {
            C19057T c19057t = C19057T.this;
            c19057t.getClass();
            return C21008k.m27770g(c19057t).f68154d0;
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: q1 */
        public final float mo6322q1(int i10) {
            return this.f61029a.mo6322q1(i10);
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: r1 */
        public final float mo6323r1(float f10) {
            return f10 / this.f61029a.getDensity();
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
            C19057T c19057t = C19057T.this;
            synchronized (c19057t.f61025X) {
                c19057t.f61024W.m411s(this);
                Unit unit = Unit.f64582a;
            }
            this.f61030b.resumeWith(obj);
        }

        @Override // p683i1.InterfaceC19060c
        /* JADX INFO: renamed from: s0 */
        public final long mo25274s0() {
            C19057T c19057t = C19057T.this;
            c19057t.getClass();
            long jMo6318U1 = c19057t.mo6318U1(C21008k.m27770g(c19057t).f68154d0.mo27612e());
            long j10 = c19057t.f61028a0;
            return (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jMo6318U1 >> 32)) - ((int) (j10 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jMo6318U1 & 4294967295L)) - ((int) (j10 & 4294967295L))) / 2.0f)) & 4294967295L);
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: x0 */
        public final int mo6324x0(float f10) {
            return this.f61029a.mo6324x0(f10);
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: y1 */
        public final float mo6325y1() {
            return this.f61029a.mo6325y1();
        }
    }

    /* JADX INFO: renamed from: i1.T$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61035a;

        static {
            int[] iArr = new int[EnumC19073p.values().length];
            try {
                iArr[EnumC19073p.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC19073p.Final.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC19073p.Main.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f61035a = iArr;
        }
    }

    /* JADX INFO: renamed from: i1.T$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21233l<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ a<R> f61036a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(a<R> aVar) {
            super(1);
            this.f61036a = aVar;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Throwable th2) {
            Throwable th3 = th2;
            a<R> aVar = this.f61036a;
            C4111l c4111l = aVar.f61031c;
            if (c4111l != null) {
                c4111l.mo6231q(th3);
            }
            aVar.f61031c = null;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: i1.T$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$onPointerEvent$1", m24904f = "SuspendingPointerInputFilter.kt", m24905l = {718, 720}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f61037a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C19057T.this.new d(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f61037a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19057T c19057t = C19057T.this;
                c19057t.getClass();
                PointerInputEventHandler pointerInputEventHandler = c19057t.f61021T;
                this.f61037a = 2;
                if (pointerInputEventHandler.invoke(c19057t, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    public C19057T(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.f61018L = obj;
        this.f61019M = obj2;
        this.f61020Q = objArr;
        this.f61021T = pointerInputEventHandler;
        C0212c<a<?>> c0212c = new C0212c<>(0, new a[16]);
        this.f61024W = c0212c;
        this.f61025X = c0212c;
        this.f61026Y = new C0212c<>(0, new a[16]);
        this.f61028a0 = 0L;
    }

    @Override // p683i1.InterfaceC19043E
    /* JADX INFO: renamed from: F0 */
    public final <R> Object mo25258F0(InterfaceC21237p<? super InterfaceC19060c, ? super Continuation<? super R>, ? extends Object> interfaceC21237p, Continuation<? super R> continuation) {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        a aVar = new a(c4111l);
        synchronized (this.f61025X) {
            this.f61024W.m403e(aVar);
            new C18312g(C12957W.m16698c(C12957W.m16697b(aVar, aVar, interfaceC21237p)), EnumC18475a.COROUTINE_SUSPENDED).resumeWith(Unit.f64582a);
        }
        c4111l.m6247u(new c(aVar));
        return c4111l.m6244r();
    }

    @Override // p683i1.InterfaceC19053O
    /* JADX INFO: renamed from: M0 */
    public final void mo25266M0() {
        C4059J0 c4059j0 = this.f61022U;
        if (c4059j0 != null) {
            c4059j0.mo6280Q(new C19042D("Pointer input was reset", 2));
            this.f61022U = null;
        }
    }

    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: W1 */
    public final void mo25267W1() {
        mo25266M0();
    }

    @Override // p295O1.InterfaceC4289c
    public final float getDensity() {
        return C21008k.m27770g(this).f68150b0.getDensity();
    }

    @Override // p683i1.InterfaceC19043E
    public final InterfaceC21475p1 getViewConfiguration() {
        return C21008k.m27770g(this).f68154d0;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        mo25266M0();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: m1 */
    public final void mo4807m1() {
        C19072o c19072o = this.f61027Z;
        if (c19072o == null) {
            return;
        }
        ?? r10 = c19072o.f61080a;
        int size = ((Collection) r10).size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((C19081x) r10.get(i10)).f61096d) {
                ArrayList arrayList = new ArrayList(r10.size());
                int size2 = ((Collection) r10).size();
                for (int i11 = 0; i11 < size2; i11++) {
                    C19081x c19081x = (C19081x) r10.get(i11);
                    long j10 = c19081x.f61093a;
                    boolean z10 = c19081x.f61096d;
                    int i12 = c19081x.f61101i;
                    long j11 = c19081x.f61094b;
                    long j12 = c19081x.f61095c;
                    arrayList.add(new C19081x(j10, j11, j12, false, c19081x.f61097e, j11, j12, z10, z10, i12, 0L));
                }
                C19072o c19072o2 = new C19072o(arrayList, null);
                this.f61023V = c19072o2;
                m25268r2(c19072o2, EnumC19073p.Initial);
                m25268r2(c19072o2, EnumC19073p.Main);
                m25268r2(c19072o2, EnumC19073p.Final);
                this.f61027Z = null;
                return;
            }
        }
    }

    @Override // p786o1.InterfaceC21006j, p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: p */
    public final void mo6368p() {
        mo25266M0();
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: p0 */
    public final void mo4808p0(C19072o c19072o, EnumC19073p enumC19073p, long j10) {
        this.f61028a0 = j10;
        if (enumC19073p == EnumC19073p.Initial) {
            this.f61023V = c19072o;
        }
        if (this.f61022U == null) {
            this.f61022U = C4101g.m6221c(m6437f2(), null, EnumC4056I.UNDISPATCHED, new d(null), 1);
        }
        m25268r2(c19072o, enumC19073p);
        ?? r10 = c19072o.f61080a;
        int size = ((Collection) r10).size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!C4446c.m6769g((C19081x) r10.get(i10))) {
                this.f61027Z = c19072o;
            }
        }
        c19072o = null;
        this.f61027Z = c19072o;
    }

    /* JADX INFO: renamed from: r2 */
    public final void m25268r2(C19072o c19072o, EnumC19073p enumC19073p) {
        C4111l c4111l;
        C4111l c4111l2;
        synchronized (this.f61025X) {
            C0212c<a<?>> c0212c = this.f61026Y;
            c0212c.m404f(c0212c.f734c, this.f61024W);
        }
        try {
            int i10 = b.f61035a[enumC19073p.ordinal()];
            if (i10 == 1 || i10 == 2) {
                C0212c<a<?>> c0212c2 = this.f61026Y;
                a<?>[] aVarArr = c0212c2.f732a;
                int i11 = c0212c2.f734c;
                for (int i12 = 0; i12 < i11; i12++) {
                    a<?> aVar = aVarArr[i12];
                    if (enumC19073p == aVar.f61032d && (c4111l = aVar.f61031c) != null) {
                        aVar.f61031c = null;
                        c4111l.resumeWith(c19072o);
                    }
                }
            } else {
                if (i10 != 3) {
                    throw new C8537n();
                }
                C0212c<a<?>> c0212c3 = this.f61026Y;
                int i13 = c0212c3.f734c - 1;
                a<?>[] aVarArr2 = c0212c3.f732a;
                if (i13 < aVarArr2.length) {
                    while (i13 >= 0) {
                        a<?> aVar2 = aVarArr2[i13];
                        if (enumC19073p == aVar2.f61032d && (c4111l2 = aVar2.f61031c) != null) {
                            aVar2.f61031c = null;
                            c4111l2.resumeWith(c19072o);
                        }
                        i13--;
                    }
                }
            }
            this.f61026Y.m408o();
        } catch (Throwable th2) {
            this.f61026Y.m408o();
            throw th2;
        }
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: y1 */
    public final float mo6325y1() {
        return C21008k.m27770g(this).f68150b0.mo6325y1();
    }
}
