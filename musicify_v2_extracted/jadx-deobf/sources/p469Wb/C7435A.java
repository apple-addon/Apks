package p469Wb;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p064Ck.C0658F;
import p064Ck.C0659G;
import p093E5.C0999a;
import p170I.C2098c;
import p170I.C2104e;
import p170I.C2134o;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p388Sa.C5810o;
import p388Sa.C5811p;
import p902ui.C23539j;
import p984z0.C25506A0;
import p984z0.C25512C0;
import p984z0.C25538M;
import p984z0.C25641z0;

/* JADX INFO: renamed from: Wb.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7435A {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ int f25177n = 0;

    /* JADX INFO: renamed from: a */
    public final C7439b f25178a;

    /* JADX INFO: renamed from: b */
    public final C25506A0 f25179b;

    /* JADX INFO: renamed from: c */
    public final C25506A0 f25180c;

    /* JADX INFO: renamed from: d */
    public final C25641z0 f25181d;

    /* JADX INFO: renamed from: e */
    public final C25641z0 f25182e;

    /* JADX INFO: renamed from: f */
    public final C25538M f25183f;

    /* JADX INFO: renamed from: g */
    public final C25538M f25184g;

    /* JADX INFO: renamed from: h */
    public final C25538M f25185h;

    /* JADX INFO: renamed from: i */
    public final C25538M f25186i;

    /* JADX INFO: renamed from: j */
    public final C25538M f25187j;

    /* JADX INFO: renamed from: k */
    public final C25512C0 f25188k;

    /* JADX INFO: renamed from: l */
    public final C2098c<Float, C2134o> f25189l;

    /* JADX INFO: renamed from: m */
    public C4059J0 f25190m;

    public C7435A(int i10, int i11, C7439b config) {
        C19981l.m26525g(config, "config");
        this.f25178a = config;
        this.f25179b = new C25506A0(i10);
        this.f25180c = new C25506A0(i11);
        this.f25181d = new C25641z0(0.0f);
        this.f25182e = new C25641z0(0.0f);
        int i12 = 2;
        this.f25183f = C0558f.m1091f(new C0658F(this, i12));
        this.f25184g = C0558f.m1091f(new C0659G(this, i12));
        this.f25185h = C0558f.m1091f(new C0999a(this, 3));
        this.f25186i = C0558f.m1091f(new C5810o(this, 2));
        this.f25187j = C0558f.m1091f(new C5811p(this, 1));
        this.f25188k = C0558f.m1093h(null);
        this.f25189l = C2104e.m3484a(0.0f);
    }

    /* JADX INFO: renamed from: a */
    public final int m9880a(EnumC7437C enumC7437C) {
        return enumC7437C == EnumC7437C.Start ? this.f25179b.mo31950p() : this.f25180c.mo31950p();
    }

    /* JADX INFO: renamed from: b */
    public final void m9881b(float f10) {
        float fM9884e;
        C4059J0 c4059j0 = this.f25190m;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        this.f25190m = null;
        this.f25188k.setValue(null);
        C25641z0 c25641z0 = this.f25181d;
        if (c25641z0.mo31756a() <= 0.0f) {
            return;
        }
        EnumC7437C side = EnumC7437C.End;
        C19981l.m26525g(side, "side");
        float f11 = m9880a(side) > 0 ? -c25641z0.mo31756a() : 0.0f;
        EnumC7437C side2 = EnumC7437C.Start;
        C19981l.m26525g(side2, "side");
        float fMo31756a = m9880a(side2) > 0 ? c25641z0.mo31756a() : 0.0f;
        EnumC7437C.a aVar = EnumC7437C.Companion;
        C25641z0 c25641z1 = this.f25182e;
        float fMo31756a2 = c25641z1.mo31756a();
        aVar.getClass();
        EnumC7437C enumC7437CM9888a = EnumC7437C.a.m9888a(fMo31756a2);
        if (enumC7437CM9888a != null) {
            fM9884e = m9884e() * m9880a(enumC7437CM9888a);
        } else {
            fM9884e = 0.0f;
        }
        boolean z10 = true;
        boolean z11 = m9883d() >= m9884e() && m9883d() < fM9884e;
        if ((f10 <= 0.0f || c25641z1.mo31756a() < 0.0f) && (f10 >= 0.0f || c25641z1.mo31756a() > 0.0f)) {
            z10 = false;
        }
        if (z11 && z10) {
            f10 *= this.f25178a.f25205i;
        }
        c25641z1.mo31896o(C23539j.m29859g(c25641z1.mo31756a() + f10, f11, fMo31756a));
    }

    /* JADX INFO: renamed from: c */
    public final float m9882c(EnumC7437C enumC7437C) {
        float fM9884e = m9884e() * m9880a(enumC7437C);
        float fM9884e2 = m9884e() * m9880a(enumC7437C);
        float fMo31756a = ((this.f25181d.mo31756a() - fM9884e2) * this.f25178a.f25199c) + fM9884e2;
        if (fMo31756a <= fM9884e) {
            return m9883d() > fM9884e ? 1.0f : 0.0f;
        }
        return C23539j.m29859g((m9883d() - fM9884e) / (fMo31756a - fM9884e), 0.0f, 1.0f);
    }

    /* JADX INFO: renamed from: d */
    public final float m9883d() {
        return ((Number) this.f25183f.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: e */
    public final float m9884e() {
        float fMo31756a = this.f25181d.mo31756a() * this.f25178a.f25198b;
        if (fMo31756a < 0.0f) {
            return 0.0f;
        }
        return fMo31756a;
    }

    /* JADX INFO: renamed from: f */
    public final int m9885f(EnumC7437C enumC7437C, int i10) {
        return enumC7437C == EnumC7437C.Start ? i10 : (m9880a(enumC7437C) - 1) - i10;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: g */
    public final Object m9886g(float f10, AbstractC18775c abstractC18775c) {
        C7463z c7463z;
        float f11;
        float fM9884e;
        int iSignum;
        float fM29860h;
        boolean z10;
        C7435A c7435a = this;
        if (abstractC18775c instanceof C7463z) {
            c7463z = (C7463z) abstractC18775c;
            int i10 = c7463z.f25322e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c7463z.f25322e = i10 - Integer.MIN_VALUE;
            } else {
                c7463z = new C7463z(c7435a, abstractC18775c);
            }
        } else {
            c7463z = new C7463z(c7435a, abstractC18775c);
        }
        Object obj = c7463z.f25320c;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c7463z.f25322e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C25641z0 c25641z0 = c7435a.f25182e;
            float fMo31756a = c25641z0.mo31756a();
            EnumC7437C.Companion.getClass();
            EnumC7437C enumC7437CM9888a = EnumC7437C.a.m9888a(fMo31756a);
            C7439b c7439b = c7435a.f25178a;
            C25641z0 c25641z1 = c7435a.f25181d;
            f11 = 0.0f;
            if (enumC7437CM9888a != null) {
                float fSignum = Math.signum(fMo31756a);
                float fAbs = Math.abs(fMo31756a);
                float fAbs2 = Math.abs(f10);
                if (c7439b.f25197a != EnumC7461x.RevealOnly) {
                    float fM9884e2 = c7435a.m9884e() * c7435a.m9880a(enumC7437CM9888a);
                    boolean z11 = fAbs >= ((c25641z1.mo31756a() - fM9884e2) * c7439b.f25199c) + fM9884e2;
                    float f12 = c7439b.f25200d;
                    if (f12 > 0.0f) {
                        if (fAbs <= c7435a.m9884e() * c7435a.m9880a(enumC7437CM9888a) * c7439b.f25201e || fAbs2 <= c25641z1.mo31756a() * f12 || Math.signum(f10) != fSignum) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                    } else {
                        z10 = false;
                    }
                    if (z11 || z10) {
                        fM29860h = c25641z1.mo31756a();
                    } else {
                        if (c7439b.f25197a != EnumC7461x.FullSwipeOnly) {
                            fM9884e = c7435a.m9884e();
                            if (fM9884e > 0.0f) {
                                int iM9880a = c7435a.m9880a(enumC7437CM9888a);
                                if (fAbs2 > c7439b.f25204h * fM9884e) {
                                    iSignum = (int) (Math.signum(f10) * fSignum);
                                } else {
                                    iSignum = 0;
                                }
                                fM29860h = C23539j.m29860h(((int) ((1.0f - c7439b.f25202f) + (fAbs / fM9884e))) + iSignum, 0, iM9880a) * fM9884e;
                            }
                        }
                    }
                    f11 = fM29860h * fSignum;
                } else {
                    if (c7439b.f25197a != EnumC7461x.FullSwipeOnly) {
                        fM9884e = c7435a.m9884e();
                        if (fM9884e > 0.0f) {
                            int iM9880a2 = c7435a.m9880a(enumC7437CM9888a);
                            if (fAbs2 > c7439b.f25204h * fM9884e) {
                                iSignum = (int) (Math.signum(f10) * fSignum);
                            } else {
                                iSignum = 0;
                            }
                            fM29860h = C23539j.m29860h(((int) ((1.0f - c7439b.f25202f) + (fAbs / fM9884e))) + iSignum, 0, iM9880a2) * fM9884e;
                            f11 = fM29860h * fSignum;
                        }
                    }
                }
            }
            c25641z0.mo31756a();
            c7435a.m9884e();
            c25641z1.mo31756a();
            c7463z.f25318a = c7435a;
            c7463z.f25319b = f11;
            c7463z.f25322e = 1;
            Object objM6146e = C4054H.m6146e(new C7462y(c7435a, f11, c7439b.f25206j, null), c7463z);
            if (objM6146e != obj2) {
                objM6146e = Unit.f64582a;
            }
            if (objM6146e == obj2) {
                return obj2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            float f13 = c7463z.f25319b;
            C7435A c7435a2 = c7463z.f25318a;
            C8541r.m11034b(obj);
            f11 = f13;
            c7435a = c7435a2;
        }
        if (c7435a.f25178a.f25197a != EnumC7461x.RevealOnly && Math.abs(f11) >= c7435a.f25181d.mo31756a()) {
            EnumC7437C.Companion.getClass();
            c7435a.f25188k.setValue(EnumC7437C.a.m9888a(f11));
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: h */
    public final Object m9887h(Continuation<? super Unit> continuation) {
        Object objM6146e = C4054H.m6146e(new C7462y(this, 0.0f, this.f25178a.f25207k, null), continuation);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (objM6146e != enumC18475a) {
            objM6146e = Unit.f64582a;
        }
        return objM6146e == enumC18475a ? objM6146e : Unit.f64582a;
    }
}
