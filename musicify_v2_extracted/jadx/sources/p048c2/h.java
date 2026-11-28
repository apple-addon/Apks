package p048c2;

import V1.b;
import V1.d;
import V1.g;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends e {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public boolean f36536A0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public float f36537v0 = -1.0f;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f36538w0 = -1;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f36539x0 = -1;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public d f36540y0 = this.f36412L;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f36541z0 = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36542a;

        static {
            int[] iArr = new int[d.a.values().length];
            f36542a = iArr;
            try {
                iArr[d.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36542a[d.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36542a[d.a.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36542a[d.a.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36542a[d.a.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36542a[d.a.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36542a[d.a.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f36542a[d.a.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f36542a[d.a.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public h() {
        this.f36420T.clear();
        this.f36420T.add(this.f36540y0);
        int length = this.f36419S.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f36419S[i10] = this.f36540y0;
        }
    }

    @Override // p048c2.e
    public final boolean F() {
        return this.f36536A0;
    }

    @Override // p048c2.e
    public final boolean G() {
        return this.f36536A0;
    }

    @Override // p048c2.e
    public final void Y(d dVar, boolean z10) {
        if (this.f36423W == null) {
            return;
        }
        d dVar2 = this.f36540y0;
        dVar.getClass();
        int iN = d.n(dVar2);
        if (this.f36541z0 == 1) {
            this.f36430b0 = iN;
            this.f36432c0 = 0;
            R(this.f36423W.p());
            W(0);
            return;
        }
        this.f36430b0 = 0;
        this.f36432c0 = iN;
        W(this.f36423W.v());
        R(0);
    }

    public final void Z(int i10) {
        this.f36540y0.l(i10);
        this.f36536A0 = true;
    }

    public final void a0(int i10) {
        if (this.f36541z0 == i10) {
            return;
        }
        this.f36541z0 = i10;
        ArrayList<d> arrayList = this.f36420T;
        arrayList.clear();
        if (this.f36541z0 == 1) {
            this.f36540y0 = this.f36411K;
        } else {
            this.f36540y0 = this.f36412L;
        }
        arrayList.add(this.f36540y0);
        d[] dVarArr = this.f36419S;
        int length = dVarArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            dVarArr[i11] = this.f36540y0;
        }
    }

    @Override // p048c2.e
    public final void f(d dVar, boolean z10) {
        f fVar = (f) this.f36423W;
        if (fVar == null) {
            return;
        }
        Object objN = fVar.n(d.a.LEFT);
        Object objN2 = fVar.n(d.a.RIGHT);
        e eVar = this.f36423W;
        boolean z11 = eVar != null && eVar.f36422V[0] == e.b.WRAP_CONTENT;
        if (this.f36541z0 == 0) {
            objN = fVar.n(d.a.TOP);
            objN2 = fVar.n(d.a.BOTTOM);
            e eVar2 = this.f36423W;
            z11 = eVar2 != null && eVar2.f36422V[1] == e.b.WRAP_CONTENT;
        }
        if (this.f36536A0) {
            d dVar2 = this.f36540y0;
            if (dVar2.f36394c) {
                g gVarK = dVar.k(dVar2);
                dVar.d(gVarK, this.f36540y0.d());
                if (this.f36538w0 != -1) {
                    if (z11) {
                        dVar.f(dVar.k(objN2), gVarK, 0, 5);
                    }
                } else if (this.f36539x0 != -1 && z11) {
                    g gVarK2 = dVar.k(objN2);
                    dVar.f(gVarK, dVar.k(objN), 0, 5);
                    dVar.f(gVarK2, gVarK, 0, 5);
                }
                this.f36536A0 = false;
                return;
            }
        }
        if (this.f36538w0 != -1) {
            g gVarK3 = dVar.k(this.f36540y0);
            dVar.e(gVarK3, dVar.k(objN), this.f36538w0, 8);
            if (z11) {
                dVar.f(dVar.k(objN2), gVarK3, 0, 5);
                return;
            }
            return;
        }
        if (this.f36539x0 != -1) {
            g gVarK4 = dVar.k(this.f36540y0);
            g gVarK5 = dVar.k(objN2);
            dVar.e(gVarK4, gVarK5, -this.f36539x0, 8);
            if (z11) {
                dVar.f(gVarK4, dVar.k(objN), 0, 5);
                dVar.f(gVarK5, gVarK4, 0, 5);
                return;
            }
            return;
        }
        if (this.f36537v0 != -1.0f) {
            g gVarK6 = dVar.k(this.f36540y0);
            g gVarK7 = dVar.k(objN2);
            float f10 = this.f36537v0;
            b bVarL = dVar.l();
            bVarL.f23328d.j(gVarK6, -1.0f);
            bVarL.f23328d.j(gVarK7, f10);
            dVar.c(bVarL);
        }
    }

    @Override // p048c2.e
    public final boolean g() {
        return true;
    }

    @Override // p048c2.e
    public final void k(e eVar, HashMap<e, e> map) {
        super.k(eVar, map);
        h hVar = (h) eVar;
        this.f36537v0 = hVar.f36537v0;
        this.f36538w0 = hVar.f36538w0;
        this.f36539x0 = hVar.f36539x0;
        a0(hVar.f36541z0);
    }

    @Override // p048c2.e
    public final d n(d.a aVar) {
        int i10 = a.f36542a[aVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            if (this.f36541z0 == 1) {
                return this.f36540y0;
            }
            return null;
        }
        if ((i10 == 3 || i10 == 4) && this.f36541z0 == 0) {
            return this.f36540y0;
        }
        return null;
    }
}
