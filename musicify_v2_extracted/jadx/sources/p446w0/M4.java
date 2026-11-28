package p446w0;

import Aa.f;
import K.O0;
import K.Q0;
import Nj.H;
import O.C1743c0;
import O.D0;
import O.InterfaceC1747e0;
import O.T;
import O.X;
import O1.q;
import kotlin.Unit;
import p308oi.l;
import p425ui.b;
import p425ui.j;
import p506z0.A0;
import p506z0.C0;
import p506z0.C7012z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M4 implements InterfaceC1747e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f78384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p308oi.a<Unit> f78385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b<Float> f78386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C7012z0 f78387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l<? super Float, Unit> f78388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f78389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f78390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final A0 f78391h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final A0 f78392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f78393j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final A0 f78394k;
    public final A0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final D0 f78395m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0 f78396n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final f f78397o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C7012z0 f78398p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C7012z0 f78399q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a f78400r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Q0 f78401s;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements X {
        public a() {
        }

        @Override // O.X
        public final void a(float f10) {
            M4.this.b(f10);
        }
    }

    public M4() {
        this(0.0f, 0, null, new p425ui.a(0.0f, 1.0f));
    }

    @Override // O.InterfaceC1747e0
    public final Object a(O0 o10, C1743c0 c1743c0, T.b bVar) {
        Object objE = H.e(new L4(this, o10, c1743c0, null), bVar);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }

    public final void b(float f10) {
        float fMax;
        float fMin;
        if (this.f78395m == D0.Vertical) {
            float fP = this.f78392i.p();
            A0 a10 = this.l;
            fMax = Math.max(fP - (a10.p() / 2.0f), 0.0f);
            fMin = Math.min(a10.p() / 2.0f, fMax);
        } else {
            float fP2 = this.f78391h.p();
            A0 a11 = this.f78394k;
            fMax = Math.max(fP2 - (a11.p() / 2.0f), 0.0f);
            fMin = Math.min(a11.p() / 2.0f, fMax);
        }
        C7012z0 c7012z0 = this.f78398p;
        float fA = c7012z0.a() + f10;
        C7012z0 c7012z1 = this.f78399q;
        c7012z0.o(c7012z1.a() + fA);
        c7012z1.o(0.0f);
        float fE = D4.e(c7012z0.a(), this.f78390g, fMin, fMax);
        b<Float> bVar = this.f78386c;
        float f11 = fMax - fMin;
        float fM = q.m(bVar.e().floatValue(), bVar.f().floatValue(), j.g(f11 == 0.0f ? 0.0f : (fE - fMin) / f11, 0.0f, 1.0f));
        if (fM == this.f78387d.a()) {
            return;
        }
        l<? super Float, Unit> lVar = this.f78388e;
        if (lVar != null) {
            lVar.invoke(Float.valueOf(fM));
        } else {
            d(fM);
        }
    }

    public final float c() {
        b<Float> bVar = this.f78386c;
        float fFloatValue = bVar.e().floatValue();
        float fFloatValue2 = bVar.f().floatValue();
        float fG = j.g(this.f78387d.a(), bVar.e().floatValue(), bVar.f().floatValue());
        float f10 = D4.f78056a;
        float f11 = fFloatValue2 - fFloatValue;
        return j.g(f11 == 0.0f ? 0.0f : (fG - fFloatValue) / f11, 0.0f, 1.0f);
    }

    public final void d(float f10) {
        if (this.f78389f) {
            b<Float> bVar = this.f78386c;
            f10 = D4.e(j.g(f10, bVar.e().floatValue(), bVar.f().floatValue()), this.f78390g, bVar.e().floatValue(), bVar.f().floatValue());
        }
        this.f78387d.o(f10);
    }

    public M4(float f10, int i10, p308oi.a<Unit> aVar, b<Float> bVar) {
        float[] fArr;
        this.f78384a = i10;
        this.f78385b = aVar;
        this.f78386c = bVar;
        this.f78387d = new C7012z0(f10);
        this.f78389f = true;
        float f11 = D4.f78056a;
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
        this.f78390g = fArr;
        this.f78391h = new A0(0);
        this.f78392i = new A0(0);
        this.f78394k = new A0(0);
        this.l = new A0(0);
        this.f78395m = D0.Horizontal;
        this.f78396n = C4.f.h(Boolean.FALSE);
        this.f78397o = new f(this, 16);
        b<Float> bVar2 = this.f78386c;
        float fFloatValue = bVar2.e().floatValue();
        float fFloatValue2 = bVar2.f().floatValue() - fFloatValue;
        this.f78398p = new C7012z0(q.m(0.0f, 0.0f, j.g(fFloatValue2 == 0.0f ? 0.0f : (f10 - fFloatValue) / fFloatValue2, 0.0f, 1.0f)));
        this.f78399q = new C7012z0(0.0f);
        this.f78400r = new a();
        this.f78401s = new Q0();
    }
}
