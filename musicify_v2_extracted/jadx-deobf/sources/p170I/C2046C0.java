package p170I;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p253M0.C3584q;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p837qi.C22829a;
import p984z0.C25509B0;
import p984z0.C25512C0;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25602m0;
import p984z0.C25613q;
import p984z0.C25641z0;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: I.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2046C0<S> {

    /* JADX INFO: renamed from: a */
    public final C2096b0 f6622a;

    /* JADX INFO: renamed from: b */
    public final C2046C0<?> f6623b;

    /* JADX INFO: renamed from: c */
    public final String f6624c;

    /* JADX INFO: renamed from: d */
    public final C25512C0 f6625d;

    /* JADX INFO: renamed from: e */
    public final C25512C0 f6626e;

    /* JADX INFO: renamed from: f */
    public final C25509B0 f6627f;

    /* JADX INFO: renamed from: g */
    public final C25509B0 f6628g;

    /* JADX INFO: renamed from: h */
    public final C25512C0 f6629h;

    /* JADX INFO: renamed from: i */
    public final C3584q<C2046C0<S>.d<?, ?>> f6630i;

    /* JADX INFO: renamed from: j */
    public final C3584q<C2046C0<?>> f6631j;

    /* JADX INFO: renamed from: k */
    public final C25512C0 f6632k;

    /* JADX INFO: renamed from: I.C0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a<T, V extends AbstractC2146s> {

        /* JADX INFO: renamed from: a */
        public final C2079T0 f6633a;

        /* JADX INFO: renamed from: b */
        public final C25512C0 f6634b = C0558f.m1093h(null);

        /* JADX INFO: renamed from: I.C0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C25966a<T, V extends AbstractC2146s> implements InterfaceC25516D1<T> {

            /* JADX INFO: renamed from: a */
            public final C2046C0<S>.d<T, V> f6636a;

            /* JADX INFO: renamed from: b */
            public AbstractC19983n f6637b;

            /* JADX INFO: renamed from: c */
            public AbstractC19983n f6638c;

            /* JADX WARN: Multi-variable type inference failed */
            public C25966a(C2046C0<S>.d<T, V> dVar, InterfaceC21233l<? super b<S>, ? extends InterfaceC2049E<T>> interfaceC21233l, InterfaceC21233l<? super S, ? extends T> interfaceC21233l2) {
                this.f6636a = dVar;
                this.f6637b = (AbstractC19983n) interfaceC21233l;
                this.f6638c = (AbstractC19983n) interfaceC21233l2;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX INFO: renamed from: d */
            public final void m3405d(b<S> bVar) {
                Object objInvoke = this.f6638c.invoke(bVar.mo3055b());
                boolean zM3399f = C2046C0.this.m3399f();
                C2046C0<S>.d<T, V> dVar = this.f6636a;
                if (!zM3399f) {
                    dVar.m3411j((T) objInvoke, (InterfaceC2049E) this.f6637b.invoke(bVar));
                } else {
                    dVar.m3410h((T) this.f6638c.invoke(bVar.mo3056e()), (T) objInvoke, (InterfaceC2049E) this.f6637b.invoke(bVar));
                }
            }

            @Override // p984z0.InterfaceC25516D1
            public final T getValue() {
                m3405d(C2046C0.this.m3398e());
                return this.f6636a.f6649h.getValue();
            }
        }

        public a(C2079T0 c2079t0, String str) {
            this.f6633a = c2079t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final C25966a m3404a(InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2) {
            C25512C0 c25512c0 = this.f6634b;
            C25966a c25966a = (C25966a) c25512c0.getValue();
            C2046C0<S> c2046c0 = C2046C0.this;
            if (c25966a == null) {
                Object objInvoke = interfaceC21233l2.invoke(c2046c0.f6622a.f6777b.getValue());
                Object objInvoke2 = interfaceC21233l2.invoke(c2046c0.f6622a.f6777b.getValue());
                C2079T0 c2079t0 = this.f6633a;
                AbstractC2146s abstractC2146s = (AbstractC2146s) c2079t0.mo3465a().invoke(objInvoke2);
                abstractC2146s.mo3517d();
                C2046C0<S>.d<?, ?> dVar = c2046c0.new d<>(objInvoke, abstractC2146s, c2079t0);
                c25966a = new C25966a(dVar, interfaceC21233l, interfaceC21233l2);
                c25512c0.setValue(c25966a);
                c2046c0.f6630i.add(dVar);
            }
            c25966a.f6638c = (AbstractC19983n) interfaceC21233l2;
            c25966a.f6637b = (AbstractC19983n) interfaceC21233l;
            c25966a.m3405d(c2046c0.m3398e());
            return c25966a;
        }
    }

    /* JADX INFO: renamed from: I.C0$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<S> {
        /* JADX INFO: renamed from: b */
        S mo3055b();

        /* JADX INFO: renamed from: d */
        default boolean m3406d(Enum r10, Enum r11) {
            return C19981l.m26521c(r10, mo3056e()) && C19981l.m26521c(r11, mo3055b());
        }

        /* JADX INFO: renamed from: e */
        S mo3056e();
    }

    /* JADX INFO: renamed from: I.C0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<S> implements b<S> {

        /* JADX INFO: renamed from: a */
        public final S f6640a;

        /* JADX INFO: renamed from: b */
        public final S f6641b;

        public c(S s10, S s11) {
            this.f6640a = s10;
            this.f6641b = s11;
        }

        @Override // p170I.C2046C0.b
        /* JADX INFO: renamed from: b */
        public final S mo3055b() {
            return this.f6641b;
        }

        @Override // p170I.C2046C0.b
        /* JADX INFO: renamed from: e */
        public final S mo3056e() {
            return this.f6640a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (C19981l.m26521c(this.f6640a, bVar.mo3056e())) {
                return C19981l.m26521c(this.f6641b, bVar.mo3055b());
            }
            return false;
        }

        public final int hashCode() {
            S s10 = this.f6640a;
            int iHashCode = (s10 != null ? s10.hashCode() : 0) * 31;
            S s11 = this.f6641b;
            return iHashCode + (s11 != null ? s11.hashCode() : 0);
        }
    }

    /* JADX INFO: renamed from: I.C0$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d<T, V extends AbstractC2146s> implements InterfaceC25516D1<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC2077S0<T, V> f6642a;

        /* JADX INFO: renamed from: b */
        public final C25512C0 f6643b;

        /* JADX INFO: renamed from: c */
        public final C25512C0 f6644c;

        /* JADX INFO: renamed from: d */
        public final C25512C0 f6645d;

        /* JADX INFO: renamed from: e */
        public final C25512C0 f6646e;

        /* JADX INFO: renamed from: f */
        public final C25641z0 f6647f;

        /* JADX INFO: renamed from: g */
        public boolean f6648g;

        /* JADX INFO: renamed from: h */
        public final C25512C0 f6649h;

        /* JADX INFO: renamed from: j */
        public V f6650j;

        /* JADX INFO: renamed from: k */
        public final C25509B0 f6651k;

        /* JADX INFO: renamed from: l */
        public boolean f6652l;

        /* JADX INFO: renamed from: x */
        public final C2126l0 f6653x;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Object, java.util.Map] */
        public d(Object obj, AbstractC2146s abstractC2146s, InterfaceC2077S0 interfaceC2077S0) {
            this.f6642a = interfaceC2077S0;
            C25512C0 c25512c0M1093h = C0558f.m1093h(obj);
            this.f6643b = c25512c0M1093h;
            T tInvoke = null;
            C25512C0 c25512c0M1093h2 = C0558f.m1093h(C2128m.m3508e(0.0f, 0.0f, null, 7));
            this.f6644c = c25512c0M1093h2;
            this.f6645d = C0558f.m1093h(new C2159w0((InterfaceC2049E) c25512c0M1093h2.getValue(), interfaceC2077S0, obj, c25512c0M1093h.getValue(), abstractC2146s));
            this.f6646e = C0558f.m1093h(Boolean.TRUE);
            this.f6647f = new C25641z0(-1.0f);
            this.f6649h = C0558f.m1093h(obj);
            this.f6650j = abstractC2146s;
            this.f6651k = new C25509B0(m3407d().mo3494d());
            Float f10 = (Float) C2163x1.f7006a.get(interfaceC2077S0);
            if (f10 != null) {
                float fFloatValue = f10.floatValue();
                V vInvoke = interfaceC2077S0.mo3465a().invoke(obj);
                int iMo3515b = vInvoke.mo3515b();
                for (int i10 = 0; i10 < iMo3515b; i10++) {
                    vInvoke.mo3518e(fFloatValue, i10);
                }
                tInvoke = this.f6642a.mo3466b().invoke(vInvoke);
            }
            this.f6653x = C2128m.m3508e(0.0f, 0.0f, tInvoke, 3);
        }

        /* JADX INFO: renamed from: d */
        public final C2159w0<T, V> m3407d() {
            return (C2159w0) this.f6645d.getValue();
        }

        /* JADX INFO: renamed from: e */
        public final void m3408e() {
            if (this.f6647f.mo31756a() == -1.0f) {
                this.f6652l = true;
                boolean zM26521c = C19981l.m26521c(m3407d().f6985c, m3407d().f6986d);
                C25512C0 c25512c0 = this.f6649h;
                if (zM26521c) {
                    c25512c0.setValue(m3407d().f6985c);
                } else {
                    c25512c0.setValue(m3407d().mo3496f(0L));
                    this.f6650j = (V) m3407d().mo3492b(0L);
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m3409g(T t9, boolean z10) {
            C25512C0 c25512c0 = this.f6643b;
            boolean zM26521c = C19981l.m26521c(null, c25512c0.getValue());
            C25509B0 c25509b0 = this.f6651k;
            C25512C0 c25512c1 = this.f6645d;
            InterfaceC2049E interfaceC2049E = this.f6653x;
            if (zM26521c) {
                c25512c1.setValue(new C2159w0(interfaceC2049E, this.f6642a, t9, t9, this.f6650j.mo3516c()));
                this.f6648g = true;
                c25509b0.mo31953r(m3407d().mo3494d());
                return;
            }
            C25512C0 c25512c2 = this.f6644c;
            if (!z10 || this.f6652l || (((InterfaceC2049E) c25512c2.getValue()) instanceof C2126l0)) {
                interfaceC2049E = (InterfaceC2049E) c25512c2.getValue();
            }
            C2046C0<S> c2046c0 = C2046C0.this;
            long jMax = 0;
            c25512c1.setValue(new C2159w0(c2046c0.m3397d() <= 0 ? interfaceC2049E : new C2129m0(interfaceC2049E, c2046c0.m3397d()), this.f6642a, t9, c25512c0.getValue(), this.f6650j));
            c25509b0.mo31953r(m3407d().mo3494d());
            this.f6648g = false;
            Boolean bool = Boolean.TRUE;
            C25512C0 c25512c3 = c2046c0.f6629h;
            c25512c3.setValue(bool);
            if (c2046c0.m3399f()) {
                C3584q<C2046C0<S>.d<?, ?>> c3584q = c2046c0.f6630i;
                int size = c3584q.size();
                for (int i10 = 0; i10 < size; i10++) {
                    C2046C0<S>.d<?, ?> dVar = c3584q.get(i10);
                    jMax = Math.max(jMax, dVar.f6651k.mo31952m());
                    dVar.m3408e();
                }
                c25512c3.setValue(Boolean.FALSE);
            }
        }

        @Override // p984z0.InterfaceC25516D1
        public final T getValue() {
            return this.f6649h.getValue();
        }

        /* JADX INFO: renamed from: h */
        public final void m3410h(T t9, T t10, InterfaceC2049E<T> interfaceC2049E) {
            this.f6643b.setValue(t10);
            this.f6644c.setValue(interfaceC2049E);
            if (C19981l.m26521c(m3407d().f6986d, t9) && C19981l.m26521c(m3407d().f6985c, t10)) {
                return;
            }
            m3409g(t9, false);
        }

        /* JADX INFO: renamed from: j */
        public final void m3411j(T t9, InterfaceC2049E<T> interfaceC2049E) {
            if (this.f6648g && C19981l.m26521c(t9, null)) {
                return;
            }
            C25512C0 c25512c0 = this.f6643b;
            boolean zM26521c = C19981l.m26521c(c25512c0.getValue(), t9);
            C25641z0 c25641z0 = this.f6647f;
            if (zM26521c && c25641z0.mo31756a() == -1.0f) {
                return;
            }
            c25512c0.setValue(t9);
            this.f6644c.setValue(interfaceC2049E);
            float fMo31756a = c25641z0.mo31756a();
            C25512C0 c25512c1 = this.f6649h;
            T value = fMo31756a == -3.0f ? t9 : c25512c1.getValue();
            C25512C0 c25512c2 = this.f6646e;
            m3409g(value, !((Boolean) c25512c2.getValue()).booleanValue());
            c25512c2.setValue(Boolean.valueOf(c25641z0.mo31756a() == -3.0f));
            if (c25641z0.mo31756a() >= 0.0f) {
                c25512c1.setValue(m3407d().mo3496f((long) (c25641z0.mo31756a() * m3407d().mo3494d())));
            } else if (c25641z0.mo31756a() == -3.0f) {
                c25512c1.setValue(t9);
            }
            this.f6648g = false;
            c25641z0.mo31896o(-1.0f);
        }

        public final String toString() {
            return "current value: " + this.f6649h.getValue() + ", target: " + this.f6643b.getValue() + ", spec: " + ((InterfaceC2049E) this.f6644c.getValue());
        }
    }

    /* JADX INFO: renamed from: I.C0$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.animation.core.Transition$animateTo$1$1$1", m24904f = "Transition.kt", m24905l = {1202}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public float f6655a;

        /* JADX INFO: renamed from: b */
        public int f6656b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f6657c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C2046C0<S> f6658d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C2046C0<S> c2046c0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f6658d = c2046c0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f6658d, continuation);
            eVar.f6657c = obj;
            return eVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            final float fM3538h;
            InterfaceC4052G interfaceC4052G;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f6656b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f6657c;
                fM3538h = C2156v0.m3538h(interfaceC4052G2.getCoroutineContext());
                interfaceC4052G = interfaceC4052G2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fM3538h = this.f6655a;
                interfaceC4052G = (InterfaceC4052G) this.f6657c;
                C8541r.m11034b(obj);
            }
            while (C4054H.m6148g(interfaceC4052G)) {
                final C2046C0<S> c2046c0 = this.f6658d;
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: I.D0
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        long jLongValue = ((Long) obj2).longValue();
                        C2046C0 c2046c1 = c2046c0;
                        if (!c2046c1.m3399f()) {
                            C25509B0 c25509b0 = c2046c1.f6628g;
                            if (c25509b0.mo31952m() == Long.MIN_VALUE) {
                                c25509b0.mo31953r(jLongValue);
                                ((C25512C0) c2046c1.f6622a.f6733a).setValue(Boolean.TRUE);
                            }
                            long jMo31952m = jLongValue - c25509b0.mo31952m();
                            float f10 = fM3538h;
                            if (f10 != 0.0f) {
                                jMo31952m = C22829a.m29135c(jMo31952m / ((double) f10));
                            }
                            if (c2046c1.f6623b == null) {
                                c2046c1.f6627f.mo31953r(jMo31952m);
                            }
                            c2046c1.m3400g(jMo31952m, f10 == 0.0f);
                        }
                        return Unit.f64582a;
                    }
                };
                this.f6657c = interfaceC4052G;
                this.f6655a = fM3538h;
                this.f6656b = 1;
                if (C25602m0.m31793a(getContext()).mo25628o(interfaceC21233l, this) == enumC18475a) {
                    return enumC18475a;
                }
            }
            return Unit.f64582a;
        }
    }

    public C2046C0() {
        throw null;
    }

    public C2046C0(C2096b0 c2096b0, C2046C0 c2046c0, String str) {
        this.f6622a = c2096b0;
        this.f6623b = c2046c0;
        this.f6624c = str;
        this.f6625d = C0558f.m1093h(c2096b0.f6777b.getValue());
        C25512C0 c25512c0 = c2096b0.f6777b;
        this.f6626e = C0558f.m1093h(new c(c25512c0.getValue(), c25512c0.getValue()));
        this.f6627f = new C25509B0(0L);
        this.f6628g = new C25509B0(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.f6629h = C0558f.m1093h(bool);
        this.f6630i = new C3584q<>();
        this.f6631j = new C3584q<>();
        this.f6632k = C0558f.m1093h(bool);
        C0558f.m1091f(new C2042A0(this, 0));
    }

    /* JADX INFO: renamed from: a */
    public final void m3394a(S s10, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        int i12 = 0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1493585151);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(s10) : c25613qMo31819i.mo31797C(s10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(this) ? 32 : 16;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            if (m3399f()) {
                c25613qMo31819i.mo31810P(416369985);
            } else {
                c25613qMo31819i.mo31810P(466062241);
                m3403j(s10);
                int i13 = i11 & 112;
                boolean z10 = i13 == 32;
                Object objMo31795A = c25613qMo31819i.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (z10 || objMo31795A == c26305a) {
                    objMo31795A = C0558f.m1091f(new C2162x0(this, i12));
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                if (((Boolean) ((InterfaceC25516D1) objMo31795A).getValue()).booleanValue()) {
                    c25613qMo31819i.mo31810P(466470356);
                    Object objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (objMo31795A2 == c26305a) {
                        C25549S c25549s = C25555V.f87862a;
                        objMo31795A2 = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
                    }
                    InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A2;
                    boolean zMo31797C = (i13 == 32) | c25613qMo31819i.mo31797C(interfaceC4052G);
                    Object objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (zMo31797C || objMo31795A3 == c26305a) {
                        objMo31795A3 = new C2165y0(interfaceC4052G, i12, this);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    C25555V.m31748a(interfaceC4052G, this, (InterfaceC21233l) objMo31795A3, c25613qMo31819i);
                } else {
                    c25613qMo31819i.mo31810P(416369985);
                }
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(false);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C2167z0(i10, i12, this, s10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m3395b() {
        C3584q<C2046C0<S>.d<?, ?>> c3584q = this.f6630i;
        int size = c3584q.size();
        long jMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            jMax = Math.max(jMax, c3584q.get(i10).f6651k.mo31952m());
        }
        C3584q<C2046C0<?>> c3584q2 = this.f6631j;
        int size2 = c3584q2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            jMax = Math.max(jMax, c3584q2.get(i11).m3395b());
        }
        return jMax;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3396c() {
        C3584q<C2046C0<S>.d<?, ?>> c3584q = this.f6630i;
        int size = c3584q.size();
        for (int i10 = 0; i10 < size; i10++) {
            c3584q.get(i10).getClass();
        }
        C3584q<C2046C0<?>> c3584q2 = this.f6631j;
        int size2 = c3584q2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (c3584q2.get(i11).m3396c()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final long m3397d() {
        C2046C0<?> c2046c0 = this.f6623b;
        return c2046c0 != null ? c2046c0.m3397d() : this.f6627f.mo31952m();
    }

    /* JADX INFO: renamed from: e */
    public final b<S> m3398e() {
        return (b) this.f6626e.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final boolean m3399f() {
        return ((Boolean) this.f6632k.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12, types: [I.s, V extends I.s] */
    /* JADX INFO: renamed from: g */
    public final void m3400g(long j10, boolean z10) {
        C25509B0 c25509b0 = this.f6628g;
        long jMo31952m = c25509b0.mo31952m();
        C2096b0 c2096b0 = this.f6622a;
        if (jMo31952m == Long.MIN_VALUE) {
            c25509b0.mo31953r(j10);
            ((C25512C0) c2096b0.f6733a).setValue(Boolean.TRUE);
        } else if (!((Boolean) ((C25512C0) c2096b0.f6733a).getValue()).booleanValue()) {
            ((C25512C0) c2096b0.f6733a).setValue(Boolean.TRUE);
        }
        this.f6629h.setValue(Boolean.FALSE);
        C3584q<C2046C0<S>.d<?, ?>> c3584q = this.f6630i;
        int size = c3584q.size();
        boolean z11 = true;
        for (int i10 = 0; i10 < size; i10++) {
            C2046C0<S>.d<?, ?> dVar = c3584q.get(i10);
            boolean zBooleanValue = ((Boolean) dVar.f6646e.getValue()).booleanValue();
            C25512C0 c25512c0 = dVar.f6646e;
            if (!zBooleanValue) {
                long jMo3494d = z10 ? dVar.m3407d().mo3494d() : j10;
                dVar.f6649h.setValue(dVar.m3407d().mo3496f(jMo3494d));
                dVar.f6650j = dVar.m3407d().mo3492b(jMo3494d);
                if (dVar.m3407d().m3493c(jMo3494d)) {
                    c25512c0.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) c25512c0.getValue()).booleanValue()) {
                z11 = false;
            }
        }
        C3584q<C2046C0<?>> c3584q2 = this.f6631j;
        int size2 = c3584q2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            C2046C0<?> c2046c0 = c3584q2.get(i11);
            T value = c2046c0.f6625d.getValue();
            C2096b0 c2096b1 = c2046c0.f6622a;
            if (!C19981l.m26521c(value, c2096b1.f6777b.getValue())) {
                c2046c0.m3400g(j10, z10);
            }
            if (!C19981l.m26521c(c2046c0.f6625d.getValue(), c2096b1.f6777b.getValue())) {
                z11 = false;
            }
        }
        if (z11) {
            m3401h();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: h */
    public final void m3401h() {
        this.f6628g.mo31953r(Long.MIN_VALUE);
        C2096b0 c2096b0 = this.f6622a;
        if (c2096b0 != null) {
            c2096b0.m3476F(this.f6625d.getValue());
        }
        if (this.f6623b == null) {
            this.f6627f.mo31953r(0L);
        }
        ((C25512C0) c2096b0.f6733a).setValue(Boolean.FALSE);
        C3584q<C2046C0<?>> c3584q = this.f6631j;
        int size = c3584q.size();
        for (int i10 = 0; i10 < size; i10++) {
            c3584q.get(i10).m3401h();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m3402i(Object obj, Object obj2) {
        this.f6628g.mo31953r(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        C2096b0 c2096b0 = this.f6622a;
        ((C25512C0) c2096b0.f6733a).setValue(bool);
        boolean zM3399f = m3399f();
        C25512C0 c25512c0 = this.f6625d;
        C25512C0 c25512c1 = c2096b0.f6777b;
        if (!zM3399f || !C19981l.m26521c(c25512c1.getValue(), obj) || !C19981l.m26521c(c25512c0.getValue(), obj2)) {
            if (!C19981l.m26521c(c25512c1.getValue(), obj)) {
                c2096b0.m3476F(obj);
            }
            c25512c0.setValue(obj2);
            this.f6632k.setValue(Boolean.TRUE);
            this.f6626e.setValue(new c(obj, obj2));
        }
        C3584q<C2046C0<?>> c3584q = this.f6631j;
        int size = c3584q.size();
        for (int i10 = 0; i10 < size; i10++) {
            C2046C0<?> c2046c0 = c3584q.get(i10);
            C19981l.m26523e(c2046c0, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (c2046c0.m3399f()) {
                c2046c0.m3402i(c2046c0.f6622a.f6777b.getValue(), c2046c0.f6625d.getValue());
            }
        }
        C3584q<C2046C0<S>.d<?, ?>> c3584q2 = this.f6630i;
        int size2 = c3584q2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            c3584q2.get(i11).m3408e();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: j */
    public final void m3403j(S s10) {
        C25512C0 c25512c0 = this.f6625d;
        if (C19981l.m26521c(c25512c0.getValue(), s10)) {
            return;
        }
        this.f6626e.setValue(new c(c25512c0.getValue(), s10));
        C2096b0 c2096b0 = this.f6622a;
        if (!C19981l.m26521c(c2096b0.f6777b.getValue(), c25512c0.getValue())) {
            c2096b0.m3476F(c25512c0.getValue());
        }
        c25512c0.setValue(s10);
        if (this.f6628g.mo31952m() == Long.MIN_VALUE) {
            this.f6629h.setValue(Boolean.TRUE);
        }
        C3584q<C2046C0<S>.d<?, ?>> c3584q = this.f6630i;
        int size = c3584q.size();
        for (int i10 = 0; i10 < size; i10++) {
            c3584q.get(i10).f6647f.mo31896o(-2.0f);
        }
    }

    public final String toString() {
        C3584q<C2046C0<S>.d<?, ?>> c3584q = this.f6630i;
        int size = c3584q.size();
        String str = "Transition animation values: ";
        for (int i10 = 0; i10 < size; i10++) {
            str = str + c3584q.get(i10) + ", ";
        }
        return str;
    }

    /* JADX INFO: renamed from: I.C0$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC25546Q {
        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
        }
    }
}
