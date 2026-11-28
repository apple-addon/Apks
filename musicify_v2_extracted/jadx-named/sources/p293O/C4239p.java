package p293O;

import ai.C8541r;
import ai.InterfaceC8527d;
import bi.C10085x;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import p048C4.C0558f;
import p064Ck.C0685d0;
import p095E7.C1005b;
import p170I.C2075R0;
import p170I.InterfaceC2164y;
import p212K.C2974Q0;
import p212K.C2975R0;
import p212K.EnumC2970O0;
import p292Nj.C4054H;
import p356R.C4907d;
import p389Sb.C6081k0;
import p389Sb.C6113o4;
import p389Sb.EnumC5841C4;
import p537Zj.C8348c;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21239r;
import p902ui.C23539j;
import p984z0.C25512C0;
import p984z0.C25525G1;
import p984z0.C25538M;
import p984z0.C25641z0;

/* JADX INFO: renamed from: O.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4239p<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<? super T, Boolean> f14339a;

    /* JADX INFO: renamed from: b */
    public C6081k0 f14340b;

    /* JADX INFO: renamed from: c */
    public C6113o4 f14341c;

    /* JADX INFO: renamed from: d */
    public C2075R0 f14342d;

    /* JADX INFO: renamed from: e */
    public InterfaceC2164y<Float> f14343e;

    /* JADX INFO: renamed from: f */
    public final C2974Q0 f14344f;

    /* JADX INFO: renamed from: g */
    public final C25512C0 f14345g;

    /* JADX INFO: renamed from: h */
    public final C25512C0 f14346h;

    /* JADX INFO: renamed from: i */
    public final C25538M f14347i;

    /* JADX INFO: renamed from: j */
    public final C25641z0 f14348j;

    /* JADX INFO: renamed from: k */
    public final C25641z0 f14349k;

    /* JADX INFO: renamed from: l */
    public final C25512C0 f14350l;

    /* JADX INFO: renamed from: m */
    public final C25512C0 f14351m;

    /* JADX INFO: renamed from: n */
    public final C4236o f14352n;

    public C4239p() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC8527d
    public C4239p(EnumC5841C4 enumC5841C4, C4269z c4269z, C1005b c1005b) {
        this.f14339a = new C1005b(1);
        C2974Q0 c2974q0 = new C2974Q0();
        this.f14344f = c2974q0;
        C25512C0 c25512c0M1093h = C0558f.m1093h(enumC5841C4);
        this.f14345g = c25512c0M1093h;
        C25512C0 c25512c0M1093h2 = C0558f.m1093h(enumC5841C4);
        this.f14346h = c25512c0M1093h2;
        this.f14347i = C0558f.m1091f(new C4227l(this, 0));
        this.f14348j = new C25641z0(Float.NaN);
        C0558f.m1092g(new C0685d0(this, 1), C25525G1.f87792a);
        this.f14349k = new C25641z0(0.0f);
        C25512C0 c25512c0M1093h3 = C0558f.m1093h(null);
        this.f14350l = c25512c0M1093h3;
        C25512C0 c25512c0M1093h4 = C0558f.m1093h(new C4269z(C10085x.f36819a, new float[0]));
        this.f14351m = c25512c0M1093h4;
        C4236o c4236o = new C4236o(this);
        this.f14352n = c4236o;
        this.f14339a = c1005b;
        c25512c0M1093h4.setValue(c4269z);
        C8348c c8348c = c2974q0.f9633b;
        if (c8348c.m10876f()) {
            try {
                float fMo6361c = m6414c().mo6361c(enumC5841C4);
                if (!Float.isNaN(fMo6361c)) {
                    c4236o.mo6370a(fMo6361c, 0.0f);
                    c25512c0M1093h3.setValue(null);
                }
                c25512c0M1093h.setValue(enumC5841C4);
                c25512c0M1093h2.setValue(enumC5841C4);
            } finally {
                c8348c.mo10874b(null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final Object m6412a(Object obj, EnumC2970O0 enumC2970O0, InterfaceC21239r interfaceC21239r, AbstractC18775c abstractC18775c) {
        C4230m c4230m;
        if (abstractC18775c instanceof C4230m) {
            c4230m = (C4230m) abstractC18775c;
            int i10 = c4230m.f14265c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4230m.f14265c = i10 - Integer.MIN_VALUE;
            } else {
                c4230m = new C4230m(this, abstractC18775c);
            }
        } else {
            c4230m = new C4230m(this, abstractC18775c);
        }
        Object obj2 = c4230m.f14263a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4230m.f14265c;
        C25512C0 c25512c0 = this.f14350l;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                if (m6414c().mo6362d(obj)) {
                    C2974Q0 c2974q0 = this.f14344f;
                    C4233n c4233n = new C4233n(this, obj, interfaceC21239r, null);
                    c4230m.f14265c = 1;
                    c2974q0.getClass();
                    if (C4054H.m6146e(new C2975R0(enumC2970O0, c2974q0, c4233n, null), c4230m) == enumC18475a) {
                        return enumC18475a;
                    }
                } else if (this.f14339a.invoke(obj).booleanValue()) {
                    this.f14346h.setValue(obj);
                    this.f14345g.setValue(obj);
                }
                return Unit.f64582a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj2);
            c25512c0.setValue(null);
            return Unit.f64582a;
        } catch (Throwable th2) {
            c25512c0.setValue(null);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6413b(float f10) {
        C25641z0 c25641z0 = this.f14348j;
        float fM29859g = C23539j.m29859g((Float.isNaN(c25641z0.mo31756a()) ? 0.0f : c25641z0.mo31756a()) + f10, m6414c().mo6363e(), m6414c().mo6364f());
        m6416e();
        this.f14352n.mo6370a(fM29859g, 0.0f);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC4190Y<T> m6414c() {
        return (InterfaceC4190Y) this.f14351m.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m6415d() {
        return (this.f14340b == null || this.f14341c == null || this.f14342d == null || this.f14343e == null) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public final float m6416e() {
        C25641z0 c25641z0 = this.f14348j;
        if (Float.isNaN(c25641z0.mo31756a())) {
            C4907d.m7141c("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return c25641z0.mo31756a();
    }
}
