package p920w0;

import fi.EnumC18475a;
import kotlin.Unit;
import p010Aa.C0100f;
import p048C4.C0558f;
import p212K.C2974Q0;
import p212K.EnumC2970O0;
import p292Nj.C4054H;
import p293O.AbstractC4180T;
import p293O.C4201c0;
import p293O.EnumC4150D0;
import p293O.InterfaceC4188X;
import p293O.InterfaceC4207e0;
import p295O1.C4303q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p902ui.C23530a;
import p902ui.C23539j;
import p902ui.InterfaceC23531b;
import p984z0.C25506A0;
import p984z0.C25512C0;
import p984z0.C25641z0;

/* JADX INFO: renamed from: w0.M4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23953M4 implements InterfaceC4207e0 {

    /* JADX INFO: renamed from: a */
    public final int f80161a;

    /* JADX INFO: renamed from: b */
    public InterfaceC21222a<Unit> f80162b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23531b<Float> f80163c;

    /* JADX INFO: renamed from: d */
    public final C25641z0 f80164d;

    /* JADX INFO: renamed from: e */
    public InterfaceC21233l<? super Float, Unit> f80165e;

    /* JADX INFO: renamed from: f */
    public final boolean f80166f;

    /* JADX INFO: renamed from: g */
    public final float[] f80167g;

    /* JADX INFO: renamed from: h */
    public final C25506A0 f80168h;

    /* JADX INFO: renamed from: i */
    public final C25506A0 f80169i;

    /* JADX INFO: renamed from: j */
    public boolean f80170j;

    /* JADX INFO: renamed from: k */
    public final C25506A0 f80171k;

    /* JADX INFO: renamed from: l */
    public final C25506A0 f80172l;

    /* JADX INFO: renamed from: m */
    public final EnumC4150D0 f80173m;

    /* JADX INFO: renamed from: n */
    public final C25512C0 f80174n;

    /* JADX INFO: renamed from: o */
    public final C0100f f80175o;

    /* JADX INFO: renamed from: p */
    public final C25641z0 f80176p;

    /* JADX INFO: renamed from: q */
    public final C25641z0 f80177q;

    /* JADX INFO: renamed from: r */
    public final a f80178r;

    /* JADX INFO: renamed from: s */
    public final C2974Q0 f80179s;

    /* JADX INFO: renamed from: w0.M4$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4188X {
        public a() {
        }

        @Override // p293O.InterfaceC4188X
        /* JADX INFO: renamed from: a */
        public final void mo6358a(float f10) {
            C23953M4.this.m30296b(f10);
        }
    }

    public C23953M4() {
        this(0.0f, 0, null, new C23530a(0.0f, 1.0f));
    }

    @Override // p293O.InterfaceC4207e0
    /* JADX INFO: renamed from: a */
    public final Object mo6371a(EnumC2970O0 enumC2970O0, C4201c0 c4201c0, AbstractC4180T.b bVar) {
        Object objM6146e = C4054H.m6146e(new C23946L4(this, enumC2970O0, c4201c0, null), bVar);
        return objM6146e == EnumC18475a.COROUTINE_SUSPENDED ? objM6146e : Unit.f64582a;
    }

    /* JADX INFO: renamed from: b */
    public final void m30296b(float f10) {
        float fMax;
        float fMin;
        if (this.f80173m == EnumC4150D0.Vertical) {
            float fMo31950p = this.f80169i.mo31950p();
            C25506A0 c25506a0 = this.f80172l;
            fMax = Math.max(fMo31950p - (c25506a0.mo31950p() / 2.0f), 0.0f);
            fMin = Math.min(c25506a0.mo31950p() / 2.0f, fMax);
        } else {
            float fMo31950p2 = this.f80168h.mo31950p();
            C25506A0 c25506a1 = this.f80171k;
            fMax = Math.max(fMo31950p2 - (c25506a1.mo31950p() / 2.0f), 0.0f);
            fMin = Math.min(c25506a1.mo31950p() / 2.0f, fMax);
        }
        C25641z0 c25641z0 = this.f80176p;
        float fMo31756a = c25641z0.mo31756a() + f10;
        C25641z0 c25641z1 = this.f80177q;
        c25641z0.mo31896o(c25641z1.mo31756a() + fMo31756a);
        c25641z1.mo31896o(0.0f);
        float fM30281e = C23890D4.m30281e(c25641z0.mo31756a(), this.f80167g, fMin, fMax);
        InterfaceC23531b<Float> interfaceC23531b = this.f80163c;
        float f11 = fMax - fMin;
        float fM6514m = C4303q.m6514m(interfaceC23531b.mo29855e().floatValue(), interfaceC23531b.mo29856f().floatValue(), C23539j.m29859g(f11 == 0.0f ? 0.0f : (fM30281e - fMin) / f11, 0.0f, 1.0f));
        if (fM6514m == this.f80164d.mo31756a()) {
            return;
        }
        InterfaceC21233l<? super Float, Unit> interfaceC21233l = this.f80165e;
        if (interfaceC21233l != null) {
            interfaceC21233l.invoke(Float.valueOf(fM6514m));
        } else {
            m30298d(fM6514m);
        }
    }

    /* JADX INFO: renamed from: c */
    public final float m30297c() {
        InterfaceC23531b<Float> interfaceC23531b = this.f80163c;
        float fFloatValue = interfaceC23531b.mo29855e().floatValue();
        float fFloatValue2 = interfaceC23531b.mo29856f().floatValue();
        float fM29859g = C23539j.m29859g(this.f80164d.mo31756a(), interfaceC23531b.mo29855e().floatValue(), interfaceC23531b.mo29856f().floatValue());
        float f10 = C23890D4.f79824a;
        float f11 = fFloatValue2 - fFloatValue;
        return C23539j.m29859g(f11 == 0.0f ? 0.0f : (fM29859g - fFloatValue) / f11, 0.0f, 1.0f);
    }

    /* JADX INFO: renamed from: d */
    public final void m30298d(float f10) {
        if (this.f80166f) {
            InterfaceC23531b<Float> interfaceC23531b = this.f80163c;
            f10 = C23890D4.m30281e(C23539j.m29859g(f10, interfaceC23531b.mo29855e().floatValue(), interfaceC23531b.mo29856f().floatValue()), this.f80167g, interfaceC23531b.mo29855e().floatValue(), interfaceC23531b.mo29856f().floatValue());
        }
        this.f80164d.mo31896o(f10);
    }

    public C23953M4(float f10, int i10, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC23531b<Float> interfaceC23531b) {
        float[] fArr;
        this.f80161a = i10;
        this.f80162b = interfaceC21222a;
        this.f80163c = interfaceC23531b;
        this.f80164d = new C25641z0(f10);
        this.f80166f = true;
        float f11 = C23890D4.f79824a;
        if (i10 == 0) {
            fArr = new float[0];
        } else {
            int i11 = i10 + 2;
            float[] fArr2 = new float[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                fArr2[i12] = i12 / (i10 + 1);
            }
            fArr = fArr2;
        }
        this.f80167g = fArr;
        this.f80168h = new C25506A0(0);
        this.f80169i = new C25506A0(0);
        this.f80171k = new C25506A0(0);
        this.f80172l = new C25506A0(0);
        this.f80173m = EnumC4150D0.Horizontal;
        this.f80174n = C0558f.m1093h(Boolean.FALSE);
        this.f80175o = new C0100f(this, 16);
        InterfaceC23531b<Float> interfaceC23531b2 = this.f80163c;
        float fFloatValue = interfaceC23531b2.mo29855e().floatValue();
        float fFloatValue2 = interfaceC23531b2.mo29856f().floatValue() - fFloatValue;
        this.f80176p = new C25641z0(C4303q.m6514m(0.0f, 0.0f, C23539j.m29859g(fFloatValue2 == 0.0f ? 0.0f : (f10 - fFloatValue) / fFloatValue2, 0.0f, 1.0f)));
        this.f80177q = new C25641z0(0.0f);
        this.f80178r = new a();
        this.f80179s = new C2974Q0();
    }
}
