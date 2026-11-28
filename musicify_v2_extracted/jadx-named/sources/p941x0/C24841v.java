package p941x0;

import ai.C8541r;
import bb.C9907a;
import bi.C10086y;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p064Ck.C0655C;
import p064Ck.C0656D;
import p170I.C2042A0;
import p212K.C2995b;
import p212K.EnumC2970O0;
import p292Nj.C4054H;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21239r;
import p902ui.C23539j;
import p920w0.EnumC24162o4;
import p984z0.C25512C0;
import p984z0.C25525G1;
import p984z0.C25538M;
import p984z0.C25641z0;

/* JADX INFO: renamed from: x0.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24841v<T> {

    /* JADX INFO: renamed from: a */
    public final C9907a f84556a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21222a<Float> f84557b;

    /* JADX INFO: renamed from: c */
    public final C2042A0 f84558c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21233l<T, Boolean> f84559d;

    /* JADX INFO: renamed from: g */
    public final C25512C0 f84562g;

    /* JADX INFO: renamed from: h */
    public final C25538M f84563h;

    /* JADX INFO: renamed from: i */
    public final C25538M f84564i;

    /* JADX INFO: renamed from: k */
    public final C25641z0 f84566k;

    /* JADX INFO: renamed from: l */
    public final C25512C0 f84567l;

    /* JADX INFO: renamed from: m */
    public final C25512C0 f84568m;

    /* JADX INFO: renamed from: n */
    public final C24835s f84569n;

    /* JADX INFO: renamed from: e */
    public final C24806d0 f84560e = new C24806d0();

    /* JADX INFO: renamed from: f */
    public final C24839u f84561f = new C24839u(this);

    /* JADX INFO: renamed from: j */
    public final C25641z0 f84565j = new C25641z0(Float.NaN);

    public C24841v(EnumC24162o4 enumC24162o4, C9907a c9907a, InterfaceC21222a interfaceC21222a, C2042A0 c2042a0, InterfaceC21233l interfaceC21233l) {
        this.f84556a = c9907a;
        this.f84557b = interfaceC21222a;
        this.f84558c = c2042a0;
        this.f84559d = interfaceC21233l;
        this.f84562g = C0558f.m1093h(enumC24162o4);
        int i10 = 8;
        this.f84563h = C0558f.m1091f(new C0655C(this, i10));
        this.f84564i = C0558f.m1091f(new C0656D(this, i10));
        C0558f.m1092g(new C2995b(this, 6), C25525G1.f87792a);
        this.f84566k = new C25641z0(0.0f);
        this.f84567l = C0558f.m1093h(null);
        this.f84568m = C0558f.m1093h(new C24810f0(C10086y.f36820a));
        this.f84569n = new C24835s(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m30887a(EnumC2970O0 enumC2970O0, C24837t c24837t, AbstractC18775c abstractC18775c) {
        C24827o c24827o;
        if (abstractC18775c instanceof C24827o) {
            c24827o = (C24827o) abstractC18775c;
            int i10 = c24827o.f84501c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24827o.f84501c = i10 - Integer.MIN_VALUE;
            } else {
                c24827o = new C24827o(this, abstractC18775c);
            }
        } else {
            c24827o = new C24827o(this, abstractC18775c);
        }
        Object obj = c24827o.f84499a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24827o.f84501c;
        InterfaceC21233l<T, Boolean> interfaceC21233l = this.f84559d;
        C25641z0 c25641z0 = this.f84565j;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                C24806d0 c24806d0 = this.f84560e;
                C24829p c24829p = new C24829p(null, c24837t, this);
                c24827o.f84501c = 1;
                c24806d0.getClass();
                if (C4054H.m6146e(new C24808e0(enumC2970O0, c24806d0, c24829p, null), c24827o) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            T tMo30877b = m30891e().mo30877b(c25641z0.mo31756a());
            if (tMo30877b != null && Math.abs(c25641z0.mo31756a() - m30891e().mo30878c(tMo30877b)) <= 0.5f && interfaceC21233l.invoke(tMo30877b).booleanValue()) {
                m30894h(tMo30877b);
            }
            return Unit.f64582a;
        } catch (Throwable th2) {
            T tMo30877b2 = m30891e().mo30877b(c25641z0.mo31756a());
            if (tMo30877b2 != null && Math.abs(c25641z0.mo31756a() - m30891e().mo30878c(tMo30877b2)) <= 0.5f && interfaceC21233l.invoke(tMo30877b2).booleanValue()) {
                m30894h(tMo30877b2);
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final Object m30888b(Object obj, EnumC2970O0 enumC2970O0, InterfaceC21239r interfaceC21239r, AbstractC18775c abstractC18775c) {
        C24831q c24831q;
        if (abstractC18775c instanceof C24831q) {
            c24831q = (C24831q) abstractC18775c;
            int i10 = c24831q.f84515c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24831q.f84515c = i10 - Integer.MIN_VALUE;
            } else {
                c24831q = new C24831q(this, abstractC18775c);
            }
        } else {
            c24831q = new C24831q(this, abstractC18775c);
        }
        Object obj2 = c24831q.f84513a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24831q.f84515c;
        InterfaceC21233l<T, Boolean> interfaceC21233l = this.f84559d;
        C25641z0 c25641z0 = this.f84565j;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                if (m30891e().mo30881f(obj)) {
                    C24806d0 c24806d0 = this.f84560e;
                    C24833r c24833r = new C24833r(this, obj, interfaceC21239r, null);
                    c24831q.f84515c = 1;
                    c24806d0.getClass();
                    if (C4054H.m6146e(new C24808e0(enumC2970O0, c24806d0, c24833r, null), c24831q) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    m30894h(obj);
                }
                return Unit.f64582a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj2);
            m30895i(null);
            T tMo30877b = m30891e().mo30877b(c25641z0.mo31756a());
            if (tMo30877b != null && Math.abs(c25641z0.mo31756a() - m30891e().mo30878c(tMo30877b)) <= 0.5f && interfaceC21233l.invoke(tMo30877b).booleanValue()) {
                m30894h(tMo30877b);
            }
            return Unit.f64582a;
        } catch (Throwable th2) {
            m30895i(null);
            T tMo30877b2 = m30891e().mo30877b(c25641z0.mo31756a());
            if (tMo30877b2 != null && Math.abs(c25641z0.mo31756a() - m30891e().mo30878c(tMo30877b2)) <= 0.5f && interfaceC21233l.invoke(tMo30877b2).booleanValue()) {
                m30894h(tMo30877b2);
            }
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final Object m30889c(float f10, float f11, Object obj) {
        InterfaceC24794V<T> interfaceC24794VM30891e = m30891e();
        float fMo30878c = interfaceC24794VM30891e.mo30878c(obj);
        float fFloatValue = this.f84557b.invoke().floatValue();
        if (fMo30878c != f10 && !Float.isNaN(fMo30878c)) {
            C9907a c9907a = this.f84556a;
            if (fMo30878c < f10) {
                if (f11 >= fFloatValue) {
                    T tMo30876a = interfaceC24794VM30891e.mo30876a(f10, true);
                    C19981l.m26522d(tMo30876a);
                    return tMo30876a;
                }
                T tMo30876a2 = interfaceC24794VM30891e.mo30876a(f10, true);
                C19981l.m26522d(tMo30876a2);
                if (f10 >= Math.abs(Math.abs(((Number) c9907a.invoke(Float.valueOf(Math.abs(interfaceC24794VM30891e.mo30878c(tMo30876a2) - fMo30878c)))).floatValue()) + fMo30878c)) {
                    return tMo30876a2;
                }
            } else {
                if (f11 <= (-fFloatValue)) {
                    T tMo30876a3 = interfaceC24794VM30891e.mo30876a(f10, false);
                    C19981l.m26522d(tMo30876a3);
                    return tMo30876a3;
                }
                T tMo30876a4 = interfaceC24794VM30891e.mo30876a(f10, false);
                C19981l.m26522d(tMo30876a4);
                float fAbs = Math.abs(fMo30878c - Math.abs(((Number) c9907a.invoke(Float.valueOf(Math.abs(fMo30878c - interfaceC24794VM30891e.mo30878c(tMo30876a4))))).floatValue()));
                if (f10 >= 0.0f ? f10 <= fAbs : Math.abs(f10) >= fAbs) {
                    return tMo30876a4;
                }
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: d */
    public final float m30890d(float f10) {
        float fM30892f = m30892f(f10);
        C25641z0 c25641z0 = this.f84565j;
        float fMo31756a = Float.isNaN(c25641z0.mo31756a()) ? 0.0f : c25641z0.mo31756a();
        c25641z0.mo31896o(fM30892f);
        return fM30892f - fMo31756a;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC24794V<T> m30891e() {
        return (InterfaceC24794V) this.f84568m.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final float m30892f(float f10) {
        C25641z0 c25641z0 = this.f84565j;
        return C23539j.m29859g((Float.isNaN(c25641z0.mo31756a()) ? 0.0f : c25641z0.mo31756a()) + f10, m30891e().mo30879d(), m30891e().mo30880e());
    }

    /* JADX INFO: renamed from: g */
    public final float m30893g() {
        C25641z0 c25641z0 = this.f84565j;
        if (Float.isNaN(c25641z0.mo31756a())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return c25641z0.mo31756a();
    }

    /* JADX INFO: renamed from: h */
    public final void m30894h(T t9) {
        this.f84562g.setValue(t9);
    }

    /* JADX INFO: renamed from: i */
    public final void m30895i(T t9) {
        this.f84567l.setValue(t9);
    }
}
