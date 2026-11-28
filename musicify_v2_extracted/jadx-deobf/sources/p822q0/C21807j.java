package p822q0;

import ai.C8541r;
import bi.C10086y;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import p048C4.C0558f;
import p064Ck.C0693h0;
import p116F7.C1339v;
import p170I.C2075R0;
import p212K.C3024k1;
import p212K.EnumC2970O0;
import p292Nj.C4054H;
import p298O4.C4346C;
import p389Sb.C5916N2;
import p803oi.InterfaceC21233l;
import p984z0.C25512C0;
import p984z0.C25525G1;
import p984z0.C25538M;
import p984z0.C25641z0;

/* JADX INFO: renamed from: q0.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21807j<T> {

    /* JADX INFO: renamed from: a */
    public final C5916N2 f70901a;

    /* JADX INFO: renamed from: b */
    public final C0693h0 f70902b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21233l<T, Boolean> f70903c;

    /* JADX INFO: renamed from: d */
    public final C21793e0 f70904d = new C21793e0();

    /* JADX INFO: renamed from: e */
    public final C25512C0 f70905e;

    /* JADX INFO: renamed from: f */
    public final C25538M f70906f;

    /* JADX INFO: renamed from: g */
    public final C25641z0 f70907g;

    /* JADX INFO: renamed from: h */
    public final C25641z0 f70908h;

    /* JADX INFO: renamed from: i */
    public final C25512C0 f70909i;

    /* JADX INFO: renamed from: j */
    public final C25512C0 f70910j;

    /* JADX INFO: renamed from: k */
    public final C21798g f70911k;

    public C21807j(EnumC21755N enumC21755N, C5916N2 c5916n2, C0693h0 c0693h0, C2075R0 c2075r0, InterfaceC21233l interfaceC21233l) {
        this.f70901a = c5916n2;
        this.f70902b = c0693h0;
        this.f70903c = interfaceC21233l;
        new C21804i(this);
        this.f70905e = C0558f.m1093h(enumC21755N);
        int i10 = 6;
        C0558f.m1091f(new C4346C(this, i10));
        this.f70906f = C0558f.m1091f(new C1339v(this, i10));
        this.f70907g = new C25641z0(Float.NaN);
        C0558f.m1092g(new C3024k1(this, 8), C25525G1.f87792a);
        this.f70908h = new C25641z0(0.0f);
        this.f70909i = C0558f.m1093h(null);
        this.f70910j = C0558f.m1093h(new C21799g0(C10086y.f36820a));
        this.f70911k = new C21798g(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m28490a(EnumC2970O0 enumC2970O0, C21801h c21801h, AbstractC18775c abstractC18775c) {
        C21792e c21792e;
        if (abstractC18775c instanceof C21792e) {
            c21792e = (C21792e) abstractC18775c;
            int i10 = c21792e.f70837c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21792e.f70837c = i10 - Integer.MIN_VALUE;
            } else {
                c21792e = new C21792e(this, abstractC18775c);
            }
        } else {
            c21792e = new C21792e(this, abstractC18775c);
        }
        Object obj = c21792e.f70835a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21792e.f70837c;
        InterfaceC21233l<T, Boolean> interfaceC21233l = this.f70903c;
        C25641z0 c25641z0 = this.f70907g;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                C21793e0 c21793e0 = this.f70904d;
                C21795f c21795f = new C21795f(null, c21801h, this);
                c21792e.f70837c = 1;
                c21793e0.getClass();
                if (C4054H.m6146e(new C21796f0(enumC2970O0, c21793e0, c21795f, null), c21792e) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            T tMo28465b = m28491b().mo28465b(c25641z0.mo31756a());
            if (tMo28465b != null && Math.abs(c25641z0.mo31756a() - m28491b().mo28466c(tMo28465b)) <= 0.5f && interfaceC21233l.invoke(tMo28465b).booleanValue()) {
                m28492c(tMo28465b);
            }
            return Unit.f64582a;
        } catch (Throwable th2) {
            T tMo28465b2 = m28491b().mo28465b(c25641z0.mo31756a());
            if (tMo28465b2 != null && Math.abs(c25641z0.mo31756a() - m28491b().mo28466c(tMo28465b2)) <= 0.5f && interfaceC21233l.invoke(tMo28465b2).booleanValue()) {
                m28492c(tMo28465b2);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC21747J<T> m28491b() {
        return (InterfaceC21747J) this.f70910j.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m28492c(T t9) {
        this.f70905e.setValue(t9);
    }
}
