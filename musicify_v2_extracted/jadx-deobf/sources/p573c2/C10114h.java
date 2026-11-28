package p573c2;

import java.util.ArrayList;
import java.util.HashMap;
import p439V1.C7020b;
import p439V1.C7022d;
import p439V1.C7025g;

/* JADX INFO: renamed from: c2.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10114h extends C10111e {

    /* JADX INFO: renamed from: A0 */
    public boolean f37104A0;

    /* JADX INFO: renamed from: v0 */
    public float f37105v0 = -1.0f;

    /* JADX INFO: renamed from: w0 */
    public int f37106w0 = -1;

    /* JADX INFO: renamed from: x0 */
    public int f37107x0 = -1;

    /* JADX INFO: renamed from: y0 */
    public C10110d f37108y0 = this.f36977L;

    /* JADX INFO: renamed from: z0 */
    public int f37109z0 = 0;

    /* JADX INFO: renamed from: c2.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37110a;

        static {
            int[] iArr = new int[C10110d.a.values().length];
            f37110a = iArr;
            try {
                iArr[C10110d.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37110a[C10110d.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37110a[C10110d.a.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37110a[C10110d.a.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37110a[C10110d.a.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37110a[C10110d.a.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f37110a[C10110d.a.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f37110a[C10110d.a.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f37110a[C10110d.a.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public C10114h() {
        this.f36985T.clear();
        this.f36985T.add(this.f37108y0);
        int length = this.f36984S.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f36984S[i10] = this.f37108y0;
        }
    }

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: F */
    public final boolean mo14494F() {
        return this.f37104A0;
    }

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: G */
    public final boolean mo14495G() {
        return this.f37104A0;
    }

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: Y */
    public final void mo14537Y(C7022d c7022d, boolean z10) {
        if (this.f36988W == null) {
            return;
        }
        C10110d c10110d = this.f37108y0;
        c7022d.getClass();
        int iM9499n = C7022d.m9499n(c10110d);
        if (this.f37109z0 == 1) {
            this.f36995b0 = iM9499n;
            this.f36997c0 = 0;
            m14530R(this.f36988W.m14547p());
            m14535W(0);
            return;
        }
        this.f36995b0 = 0;
        this.f36997c0 = iM9499n;
        m14535W(this.f36988W.m14551v());
        m14530R(0);
    }

    /* JADX INFO: renamed from: Z */
    public final void m14571Z(int i10) {
        this.f37108y0.m14512l(i10);
        this.f37104A0 = true;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m14572a0(int i10) {
        if (this.f37109z0 == i10) {
            return;
        }
        this.f37109z0 = i10;
        ArrayList<C10110d> arrayList = this.f36985T;
        arrayList.clear();
        if (this.f37109z0 == 1) {
            this.f37108y0 = this.f36976K;
        } else {
            this.f37108y0 = this.f36977L;
        }
        arrayList.add(this.f37108y0);
        C10110d[] c10110dArr = this.f36984S;
        int length = c10110dArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            c10110dArr[i11] = this.f37108y0;
        }
    }

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: f */
    public final void mo14072f(C7022d c7022d, boolean z10) {
        C10112f c10112f = (C10112f) this.f36988W;
        if (c10112f == null) {
            return;
        }
        Object objMo14545n = c10112f.mo14545n(C10110d.a.LEFT);
        Object objMo14545n2 = c10112f.mo14545n(C10110d.a.RIGHT);
        C10111e c10111e = this.f36988W;
        boolean z11 = c10111e != null && c10111e.f36987V[0] == C10111e.b.WRAP_CONTENT;
        if (this.f37109z0 == 0) {
            objMo14545n = c10112f.mo14545n(C10110d.a.TOP);
            objMo14545n2 = c10112f.mo14545n(C10110d.a.BOTTOM);
            C10111e c10111e2 = this.f36988W;
            z11 = c10111e2 != null && c10111e2.f36987V[1] == C10111e.b.WRAP_CONTENT;
        }
        if (this.f37104A0) {
            C10110d c10110d = this.f37108y0;
            if (c10110d.f36959c) {
                C7025g c7025gM9510k = c7022d.m9510k(c10110d);
                c7022d.m9503d(c7025gM9510k, this.f37108y0.m14504d());
                if (this.f37106w0 != -1) {
                    if (z11) {
                        c7022d.m9505f(c7022d.m9510k(objMo14545n2), c7025gM9510k, 0, 5);
                    }
                } else if (this.f37107x0 != -1 && z11) {
                    C7025g c7025gM9510k2 = c7022d.m9510k(objMo14545n2);
                    c7022d.m9505f(c7025gM9510k, c7022d.m9510k(objMo14545n), 0, 5);
                    c7022d.m9505f(c7025gM9510k2, c7025gM9510k, 0, 5);
                }
                this.f37104A0 = false;
                return;
            }
        }
        if (this.f37106w0 != -1) {
            C7025g c7025gM9510k3 = c7022d.m9510k(this.f37108y0);
            c7022d.m9504e(c7025gM9510k3, c7022d.m9510k(objMo14545n), this.f37106w0, 8);
            if (z11) {
                c7022d.m9505f(c7022d.m9510k(objMo14545n2), c7025gM9510k3, 0, 5);
                return;
            }
            return;
        }
        if (this.f37107x0 != -1) {
            C7025g c7025gM9510k4 = c7022d.m9510k(this.f37108y0);
            C7025g c7025gM9510k5 = c7022d.m9510k(objMo14545n2);
            c7022d.m9504e(c7025gM9510k4, c7025gM9510k5, -this.f37107x0, 8);
            if (z11) {
                c7022d.m9505f(c7025gM9510k4, c7022d.m9510k(objMo14545n), 0, 5);
                c7022d.m9505f(c7025gM9510k5, c7025gM9510k4, 0, 5);
                return;
            }
            return;
        }
        if (this.f37105v0 != -1.0f) {
            C7025g c7025gM9510k6 = c7022d.m9510k(this.f37108y0);
            C7025g c7025gM9510k7 = c7022d.m9510k(objMo14545n2);
            float f10 = this.f37105v0;
            C7020b c7020bM9511l = c7022d.m9511l();
            c7020bM9511l.f23629d.mo9488j(c7025gM9510k6, -1.0f);
            c7020bM9511l.f23629d.mo9488j(c7025gM9510k7, f10);
            c7022d.m9502c(c7020bM9511l);
        }
    }

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: g */
    public final boolean mo14498g() {
        return true;
    }

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: k */
    public final void mo14499k(C10111e c10111e, HashMap<C10111e, C10111e> map) {
        super.mo14499k(c10111e, map);
        C10114h c10114h = (C10114h) c10111e;
        this.f37105v0 = c10114h.f37105v0;
        this.f37106w0 = c10114h.f37106w0;
        this.f37107x0 = c10114h.f37107x0;
        m14572a0(c10114h.f37109z0);
    }

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: n */
    public final C10110d mo14545n(C10110d.a aVar) {
        int i10 = a.f37110a[aVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            if (this.f37109z0 == 1) {
                return this.f37108y0;
            }
            return null;
        }
        if ((i10 == 3 || i10 == 4) && this.f37109z0 == 0) {
            return this.f37108y0;
        }
        return null;
    }
}
