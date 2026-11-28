package Z0;

import O1.n;
import V0.C2543i;
import V0.C2544j;
import V0.C2559z;
import V0.InterfaceC2557x;
import X0.e;
import kotlin.Unit;
import p004a1.d;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2543i f27503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f27504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2559z f27505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f27506d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f27507e = n.Ltr;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements l<e, Unit> {
        public a() {
            super(1);
        }

        @Override // p308oi.l
        public final Unit invoke(e eVar) {
            c.this.i(eVar);
            return Unit.f62964a;
        }
    }

    public c() {
        new a();
    }

    public boolean a(float f10) {
        return false;
    }

    public boolean b(C2559z c2559z) {
        return false;
    }

    public void c(n nVar) {
        boolean z10 = this instanceof d;
    }

    public final void g(e eVar, long j10, float f10, C2559z c2559z) {
        if (this.f27506d != f10) {
            if (!a(f10)) {
                if (f10 == 1.0f) {
                    C2543i c2543i = this.f27503a;
                    if (c2543i != null) {
                        c2543i.r(f10);
                    }
                    this.f27504b = false;
                } else {
                    C2543i c2543iA = this.f27503a;
                    if (c2543iA == null) {
                        c2543iA = C2544j.a();
                        this.f27503a = c2543iA;
                    }
                    c2543iA.r(f10);
                    this.f27504b = true;
                }
            }
            this.f27506d = f10;
        }
        if (!kotlin.jvm.internal.l.c(this.f27505c, c2559z)) {
            if (!b(c2559z)) {
                if (c2559z == null) {
                    C2543i c2543i2 = this.f27503a;
                    if (c2543i2 != null) {
                        c2543i2.l(null);
                    }
                    this.f27504b = false;
                } else {
                    C2543i c2543iA2 = this.f27503a;
                    if (c2543iA2 == null) {
                        c2543iA2 = C2544j.a();
                        this.f27503a = c2543iA2;
                    }
                    c2543iA2.l(c2559z);
                    this.f27504b = true;
                }
            }
            this.f27505c = c2559z;
        }
        n layoutDirection = eVar.getLayoutDirection();
        if (this.f27507e != layoutDirection) {
            c(layoutDirection);
            this.f27507e = layoutDirection;
        }
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.c() >> 32)) - Float.intBitsToFloat(i10);
        int i11 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (eVar.c() & 4294967295L)) - Float.intBitsToFloat(i11);
        eVar.E1().f25374a.h(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2);
        if (f10 > 0.0f) {
            try {
                if (Float.intBitsToFloat(i10) > 0.0f && Float.intBitsToFloat(i11) > 0.0f) {
                    if (this.f27504b) {
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i10);
                        U0.d dVarE = L0.a.e(0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i11))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32));
                        InterfaceC2557x interfaceC2557xA = eVar.E1().a();
                        C2543i c2543iA3 = this.f27503a;
                        if (c2543iA3 == null) {
                            c2543iA3 = C2544j.a();
                            this.f27503a = c2543iA3;
                        }
                        try {
                            interfaceC2557xA.n(dVarE, c2543iA3);
                            i(eVar);
                            interfaceC2557xA.g();
                        } catch (Throwable th2) {
                            interfaceC2557xA.g();
                            throw th2;
                        }
                    } else {
                        i(eVar);
                    }
                }
            } catch (Throwable th3) {
                eVar.E1().f25374a.h(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
                throw th3;
            }
        }
        eVar.E1().f25374a.h(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
    }

    public abstract long h();

    public abstract void i(e eVar);
}
