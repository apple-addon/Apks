package p170I;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1466o;
import p294O0.InterfaceC4282k;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25602m0;

/* JADX INFO: renamed from: I.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2156v0 {
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: a */
    public static final Object m3531a(float f10, float f11, float f12, InterfaceC2125l interfaceC2125l, InterfaceC21237p interfaceC21237p, AbstractC18781i abstractC18781i) {
        C2079T0 c2079t0 = C2118i1.f6833a;
        Object f13 = new Float(f10);
        Float f14 = new Float(f11);
        Object f15 = new Float(f12);
        InterfaceC21233l<T, V> interfaceC21233l = c2079t0.f6744a;
        AbstractC2146s abstractC2146sMo3516c = (AbstractC2146s) interfaceC21233l.invoke((T) f15);
        if (abstractC2146sMo3516c == null) {
            abstractC2146sMo3516c = ((AbstractC2146s) interfaceC21233l.invoke((T) f13)).mo3516c();
        }
        AbstractC2146s abstractC2146s = abstractC2146sMo3516c;
        Object objM3532b = m3532b(new C2131n(c2079t0, f13, abstractC2146s, 56), new C2159w0(interfaceC2125l, c2079t0, f13, f14, abstractC2146s), Long.MIN_VALUE, new C2135o0(0, interfaceC21237p), abstractC18781i);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (objM3532b != enumC18475a) {
            objM3532b = Unit.f64582a;
        }
        return objM3532b == enumC18475a ? objM3532b : Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0166  */
    /* JADX WARN: Code duplicated, block: B:69:0x0173  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [I.k, T] */
    /* JADX INFO: renamed from: b */
    public static final Object m3532b(C2131n c2131n, InterfaceC2113h interfaceC2113h, long j10, final InterfaceC21233l interfaceC21233l, AbstractC18775c abstractC18775c) {
        C2153u0 c2153u0;
        final C19964F c19964f;
        final C2131n c2131n2;
        C2131n c2131n3;
        C19964F c19964f2;
        Object objMo25628o;
        InterfaceC21233l interfaceC21233l2;
        C2122k c2122k;
        C2122k c2122k2;
        Object objMo25628o2;
        final InterfaceC2113h interfaceC2113h2 = interfaceC2113h;
        if (abstractC18775c instanceof C2153u0) {
            c2153u0 = (C2153u0) abstractC18775c;
            int i10 = c2153u0.f6963f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2153u0.f6963f = i10 - Integer.MIN_VALUE;
            } else {
                c2153u0 = new C2153u0(abstractC18775c);
            }
        } else {
            c2153u0 = new C2153u0(abstractC18775c);
        }
        C2153u0 c2153u1 = c2153u0;
        Object obj = c2153u1.f6962e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c2153u1.f6963f;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            final Object objMo3496f = interfaceC2113h2.mo3496f(0L);
            final AbstractC2146s abstractC2146sMo3492b = interfaceC2113h2.mo3492b(0L);
            c19964f = new C19964F();
            if (j10 == Long.MIN_VALUE) {
                try {
                    final float fM3538h = m3538h(c2153u1.getContext());
                    c2131n2 = c2131n;
                    try {
                        InterfaceC21233l interfaceC21233l3 = new InterfaceC21233l() { // from class: I.p0
                            /* JADX WARN: Type inference failed for: r0v0, types: [I.k, T] */
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj2) {
                                long jLongValue = ((Long) obj2).longValue();
                                InterfaceC2113h interfaceC2113h3 = interfaceC2113h2;
                                InterfaceC2077S0 interfaceC2077S0Mo3495e = interfaceC2113h3.mo3495e();
                                Object objMo3497g = interfaceC2113h3.mo3497g();
                                C2131n c2131n4 = c2131n2;
                                ?? c2122k3 = new C2122k(objMo3496f, interfaceC2077S0Mo3495e, abstractC2146sMo3492b, jLongValue, objMo3497g, jLongValue, new C2147s0(c2131n4, 0));
                                C2156v0.m3537g(c2122k3, jLongValue, fM3538h, interfaceC2113h3, c2131n4, interfaceC21233l);
                                c19964f.f64587a = c2122k3;
                                return Unit.f64582a;
                            }
                        };
                        c19964f2 = c19964f;
                        try {
                            c2153u1.f6958a = c2131n2;
                            c2153u1.f6959b = interfaceC2113h2;
                            c2153u1.f6960c = interfaceC21233l;
                            c2153u1.f6961d = c19964f2;
                            c2153u1.f6963f = 1;
                            if (interfaceC2113h2.mo3491a()) {
                                objMo25628o = C2063L.m3416a(interfaceC21233l3, c2153u1);
                            } else {
                                objMo25628o = C25602m0.m31793a(c2153u1.getContext()).mo25628o(new C2150t0(interfaceC21233l3, 0), c2153u1);
                            }
                            if (objMo25628o != enumC18475a) {
                                c2131n3 = c2131n2;
                                interfaceC21233l2 = interfaceC21233l;
                                c19964f = c19964f2;
                            }
                            return enumC18475a;
                        } catch (CancellationException e10) {
                            e = e10;
                            c2131n3 = c2131n2;
                            c19964f = c19964f2;
                            c2122k = (C2122k) c19964f.f64587a;
                            if (c2122k != null) {
                                c2122k.f6853i.setValue(Boolean.FALSE);
                            }
                            c2122k2 = (C2122k) c19964f.f64587a;
                            if (c2122k2 != null) {
                                c2131n3.f6872f = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e11) {
                        e = e11;
                        c2131n3 = c2131n2;
                        c2122k = (C2122k) c19964f.f64587a;
                        if (c2122k != null) {
                            c2122k.f6853i.setValue(Boolean.FALSE);
                        }
                        c2122k2 = (C2122k) c19964f.f64587a;
                        if (c2122k2 != null && c2122k2.f6851g == c2131n3.f6870d) {
                            c2131n3.f6872f = false;
                        }
                        throw e;
                    }
                } catch (CancellationException e12) {
                    e = e12;
                    c2131n2 = c2131n;
                }
            } else {
                c19964f2 = c19964f;
                try {
                    ?? c2122k3 = new C2122k(objMo3496f, interfaceC2113h2.mo3495e(), abstractC2146sMo3492b, j10, interfaceC2113h2.mo3497g(), j10, new C2141q0(c2131n, 0));
                    m3537g(c2122k3, j10, m3538h(c2153u1.getContext()), interfaceC2113h2, c2131n, interfaceC21233l);
                    c19964f2.f64587a = c2122k3;
                    c2131n3 = c2131n;
                    interfaceC2113h2 = interfaceC2113h;
                    interfaceC21233l2 = interfaceC21233l;
                    c19964f = c19964f2;
                } catch (CancellationException e13) {
                    e = e13;
                    c2131n3 = c2131n;
                    c19964f = c19964f2;
                    c2122k = (C2122k) c19964f.f64587a;
                    if (c2122k != null) {
                        c2122k.f6853i.setValue(Boolean.FALSE);
                    }
                    c2122k2 = (C2122k) c19964f.f64587a;
                    if (c2122k2 != null) {
                        c2131n3.f6872f = false;
                    }
                    throw e;
                }
            }
        } else {
            if (i11 != 1 && i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f = c2153u1.f6961d;
            interfaceC21233l2 = c2153u1.f6960c;
            interfaceC2113h2 = c2153u1.f6959b;
            c2131n3 = c2153u1.f6958a;
            try {
                C8541r.m11034b(obj);
            } catch (CancellationException e14) {
                e = e14;
                c2122k = (C2122k) c19964f.f64587a;
                if (c2122k != null) {
                    c2122k.f6853i.setValue(Boolean.FALSE);
                }
                c2122k2 = (C2122k) c19964f.f64587a;
                if (c2122k2 != null) {
                    c2131n3.f6872f = false;
                }
                throw e;
            }
        }
        do {
            T t9 = c19964f.f64587a;
            C19981l.m26522d(t9);
            if (!((Boolean) ((C2122k) t9).f6853i.getValue()).booleanValue()) {
                return Unit.f64582a;
            }
            final float fM3538h2 = m3538h(c2153u1.getContext());
            final C19964F c19964f3 = c19964f;
            final InterfaceC21233l interfaceC21233l4 = interfaceC21233l2;
            final InterfaceC2113h interfaceC2113h3 = interfaceC2113h2;
            final C2131n c2131n4 = c2131n3;
            try {
                InterfaceC21233l interfaceC21233l5 = new InterfaceC21233l() { // from class: I.r0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        long jLongValue = ((Long) obj2).longValue();
                        T t10 = c19964f3.f64587a;
                        C19981l.m26522d(t10);
                        C2156v0.m3537g((C2122k) t10, jLongValue, fM3538h2, interfaceC2113h3, c2131n4, interfaceC21233l4);
                        return Unit.f64582a;
                    }
                };
                c19964f = c19964f3;
                interfaceC2113h2 = interfaceC2113h3;
                c2131n3 = c2131n4;
                interfaceC21233l2 = interfaceC21233l4;
                c2153u1.f6958a = c2131n3;
                c2153u1.f6959b = interfaceC2113h2;
                c2153u1.f6960c = interfaceC21233l2;
                c2153u1.f6961d = c19964f;
                c2153u1.f6963f = 2;
                if (interfaceC2113h2.mo3491a()) {
                    objMo25628o2 = C2063L.m3416a(interfaceC21233l5, c2153u1);
                } else {
                    objMo25628o2 = C25602m0.m31793a(c2153u1.getContext()).mo25628o(new C2150t0(interfaceC21233l5, 0), c2153u1);
                }
            } catch (CancellationException e15) {
                e = e15;
                c19964f = c19964f3;
                c2131n3 = c2131n4;
                c2122k = (C2122k) c19964f.f64587a;
                if (c2122k != null) {
                    c2122k.f6853i.setValue(Boolean.FALSE);
                }
                c2122k2 = (C2122k) c19964f.f64587a;
                if (c2122k2 != null) {
                    c2131n3.f6872f = false;
                }
                throw e;
            }
        } while (objMo25628o2 != enumC18475a);
        return enumC18475a;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m3533c(float f10, float f11, InterfaceC2125l interfaceC2125l, InterfaceC21237p interfaceC21237p, AbstractC18781i abstractC18781i, int i10) {
        if ((i10 & 8) != 0) {
            interfaceC2125l = C2128m.m3508e(0.0f, 0.0f, null, 7);
        }
        return m3531a(f10, f11, 0.0f, interfaceC2125l, interfaceC21237p, abstractC18781i);
    }

    /* JADX INFO: renamed from: d */
    public static final Object m3534d(C2131n c2131n, InterfaceC2164y interfaceC2164y, boolean z10, InterfaceC21233l interfaceC21233l, AbstractC18775c abstractC18775c) {
        Object objM3532b = m3532b(c2131n, new C2161x(interfaceC2164y, c2131n.f6867a, c2131n.f6868b.getValue(), c2131n.f6869c), z10 ? c2131n.f6870d : Long.MIN_VALUE, interfaceC21233l, abstractC18775c);
        return objM3532b == EnumC18475a.COROUTINE_SUSPENDED ? objM3532b : Unit.f64582a;
    }

    /* JADX INFO: renamed from: e */
    public static final Object m3535e(C2131n c2131n, Float f10, InterfaceC2125l interfaceC2125l, boolean z10, InterfaceC21233l interfaceC21233l, AbstractC18775c abstractC18775c) {
        Object objM3532b = m3532b(c2131n, new C2159w0(interfaceC2125l, c2131n.f6867a, c2131n.f6868b.getValue(), f10, c2131n.f6869c), z10 ? c2131n.f6870d : Long.MIN_VALUE, interfaceC21233l, abstractC18775c);
        return objM3532b == EnumC18475a.COROUTINE_SUSPENDED ? objM3532b : Unit.f64582a;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Object m3536f(C2131n c2131n, Float f10, InterfaceC2125l interfaceC2125l, boolean z10, InterfaceC21233l interfaceC21233l, AbstractC18775c abstractC18775c, int i10) {
        if ((i10 & 2) != 0) {
            interfaceC2125l = C2128m.m3508e(0.0f, 0.0f, null, 7);
        }
        InterfaceC2125l interfaceC2125l2 = interfaceC2125l;
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i10 & 8) != 0) {
            interfaceC21233l = new C1466o(1);
        }
        return m3535e(c2131n, f10, interfaceC2125l2, z11, interfaceC21233l, abstractC18775c);
    }

    /* JADX INFO: renamed from: g */
    public static final <T, V extends AbstractC2146s> void m3537g(C2122k<T, V> c2122k, long j10, float f10, InterfaceC2113h<T, V> interfaceC2113h, C2131n<T, V> c2131n, InterfaceC21233l<? super C2122k<T, V>, Unit> interfaceC21233l) {
        long jMo3494d = f10 == 0.0f ? interfaceC2113h.mo3494d() : (long) ((j10 - c2122k.f6847c) / f10);
        c2122k.f6851g = j10;
        c2122k.f6849e.setValue(interfaceC2113h.mo3496f(jMo3494d));
        c2122k.f6850f = (V) interfaceC2113h.mo3492b(jMo3494d);
        if (interfaceC2113h.m3493c(jMo3494d)) {
            c2122k.f6852h = c2122k.f6851g;
            c2122k.f6853i.setValue(Boolean.FALSE);
        }
        m3539i(c2122k, c2131n);
        interfaceC21233l.invoke(c2122k);
    }

    /* JADX INFO: renamed from: h */
    public static final float m3538h(InterfaceC18310e interfaceC18310e) {
        InterfaceC4282k interfaceC4282k = (InterfaceC4282k) interfaceC18310e.get(InterfaceC4282k.a.f14562a);
        float fMo6328m = interfaceC4282k != null ? interfaceC4282k.mo6328m() : 1.0f;
        if (fMo6328m >= 0.0f) {
            return fMo6328m;
        }
        C2111g0.m3490b("negative scale factor");
        return fMo6328m;
    }

    /* JADX INFO: renamed from: i */
    public static final <T, V extends AbstractC2146s> void m3539i(C2122k<T, V> c2122k, C2131n<T, V> c2131n) {
        c2131n.f6868b.setValue(c2122k.f6849e.getValue());
        V v9 = c2131n.f6869c;
        V v10 = c2122k.f6850f;
        int iMo3515b = v9.mo3515b();
        for (int i10 = 0; i10 < iMo3515b; i10++) {
            v9.mo3518e(v10.mo3514a(i10), i10);
        }
        c2131n.f6871e = c2122k.f6852h;
        c2131n.f6870d = c2122k.f6851g;
        c2131n.f6872f = ((Boolean) c2122k.f6853i.getValue()).booleanValue();
    }
}
