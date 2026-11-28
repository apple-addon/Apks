package p233l0;

import F.F;
import Fi.i;
import I.C1263s0;
import K.C1525b0;
import Nj.C1727u0;
import Re.M;
import U0.d;
import W.K;
import android.view.KeyEvent;
import kotlin.Unit;
import p020ai.n;
import p024b0.D0;
import p024b0.N0;
import p024b0.P0;
import p042bi.s;
import p133g1.c;
import p213k0.b;
import p213k0.e;
import p213k0.h;
import p251m0.C5422b;
import p251m0.C5424d;
import p251m0.C5430j;
import p251m0.q;
import p252m1.A;
import p312p1.InterfaceC5645a1;
import p506z0.C0;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5430j f63238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D0 f63239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final P0.a f63240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public F f63241d;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f63242a;

        static {
            int[] iArr = new int[N0.values().length];
            try {
                iArr[N0.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N0.PASTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N0.CUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[N0.LEFT_CHAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[N0.RIGHT_CHAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[N0.LEFT_WORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[N0.RIGHT_WORD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[N0.PREV_PARAGRAPH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[N0.NEXT_PARAGRAPH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[N0.UP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[N0.DOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[N0.PAGE_UP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[N0.PAGE_DOWN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[N0.LINE_START.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[N0.LINE_END.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[N0.LINE_LEFT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[N0.LINE_RIGHT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[N0.HOME.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[N0.END.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[N0.DELETE_PREV_CHAR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[N0.DELETE_NEXT_CHAR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[N0.DELETE_PREV_WORD.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[N0.DELETE_NEXT_WORD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[N0.DELETE_FROM_LINE_START.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[N0.DELETE_TO_LINE_END.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[N0.NEW_LINE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[N0.TAB.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[N0.SELECT_ALL.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[N0.SELECT_LEFT_CHAR.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[N0.SELECT_RIGHT_CHAR.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[N0.SELECT_LEFT_WORD.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[N0.SELECT_RIGHT_WORD.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[N0.SELECT_PREV_PARAGRAPH.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[N0.SELECT_NEXT_PARAGRAPH.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[N0.SELECT_LINE_START.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[N0.SELECT_LINE_END.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[N0.SELECT_LINE_LEFT.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[N0.SELECT_LINE_RIGHT.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[N0.SELECT_UP.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[N0.SELECT_DOWN.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[N0.SELECT_PAGE_UP.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[N0.SELECT_PAGE_DOWN.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[N0.SELECT_HOME.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[N0.SELECT_END.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[N0.DESELECT.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[N0.UNDO.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[N0.REDO.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[N0.CHARACTER_PALETTE.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[N0.CENTER.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            f63242a = iArr;
        }
    }

    public h1() {
        C5430j c5430j = new C5430j();
        c5430j.f64717a = Float.NaN;
        this.f63238a = c5430j;
        this.f63239b = new D0();
        this.f63240c = P0.f34338a;
    }

    /* JADX WARN: Code duplicated, block: B:215:0x0478  */
    /* JADX WARN: Code duplicated, block: B:223:0x0487  */
    /* JADX WARN: Code duplicated, block: B:226:0x049e  */
    /* JADX WARN: Code duplicated, block: B:229:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:231:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:232:0x04be  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public boolean a(KeyEvent keyEvent, m1 m1Var, l1 l1Var, q qVar, C1525b0 c1525b0, InterfaceC5645a1 interfaceC5645a1, boolean z10, boolean z11, C1263s0 c1263s0) {
        float fIntBitsToFloat;
        boolean zBooleanValue;
        boolean z12;
        boolean z13;
        N0 n10;
        b bVar;
        p1 p1Var;
        boolean zD;
        C0 c10;
        d dVarN;
        Integer numA;
        boolean z14 = true;
        long jI = c.i(keyEvent);
        if (c.j(keyEvent) == 1) {
            F f10 = this.f63241d;
            if (f10 != null && f10.a(jI)) {
                F f11 = this.f63241d;
                if (f11 != null) {
                    f11.e(jI);
                }
                return true;
            }
        } else if (c.j(keyEvent) != 0 || K.f(keyEvent)) {
            boolean zF = K.f(keyEvent);
            C5430j c5430j = this.f63238a;
            if (!zF || (numA = this.f63239b.a(keyEvent)) == null) {
                N0 n0A = this.f63240c.a(keyEvent);
                if (n0A == null || (n0A.a() && !z10)) {
                    z14 = false;
                } else {
                    Q qC = l1Var.c();
                    A aE = l1Var.e();
                    if (aE == null) {
                        fIntBitsToFloat = Float.NaN;
                    } else {
                        if (!aE.b()) {
                            aE = null;
                        }
                        if (aE == null) {
                            fIntBitsToFloat = Float.NaN;
                        } else {
                            A aB = l1Var.b();
                            if (aB == null) {
                                dVarN = null;
                            } else {
                                if (!aB.b()) {
                                    aB = null;
                                }
                                if (aB != null) {
                                    dVarN = aB.N(aE, true);
                                } else {
                                    dVarN = null;
                                }
                            }
                            if (dVarN != null) {
                                fIntBitsToFloat = Float.intBitsToFloat((int) (dVarN.e() & 4294967295L));
                            } else {
                                fIntBitsToFloat = Float.NaN;
                            }
                        }
                    }
                    C5424d c5424d = new C5424d(m1Var, qC, Bj.a.i(keyEvent), fIntBitsToFloat, c5430j);
                    int i10 = a.f63242a[n0A.ordinal()];
                    String str = c5424d.f64693j;
                    e eVar = m1Var.f63325a;
                    switch (i10) {
                        case 1:
                        case 2:
                        case 3:
                            c1525b0.invoke(n0A);
                            Unit unit = Unit.f62964a;
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10 || n0A == N0.DOWN || n0A == N0.LEFT_CHAR || n0A == N0.RIGHT_CHAR) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = z12;
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 4:
                            c5430j.f64717a = Float.NaN;
                            if (str.length() > 0) {
                                if (W.d(c5424d.f64691h)) {
                                    if (c5424d.b()) {
                                        c5424d.j();
                                    } else {
                                        c5424d.g();
                                    }
                                    Unit unit2 = Unit.f62964a;
                                } else if (c5424d.b()) {
                                    int iG = W.g(c5424d.f64691h);
                                    c5424d.f64691h = C1727u0.d(iG, iG);
                                } else {
                                    int iF = W.f(c5424d.f64691h);
                                    c5424d.f64691h = C1727u0.d(iF, iF);
                                }
                            }
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 5:
                            c5430j.f64717a = Float.NaN;
                            if (str.length() > 0) {
                                if (W.d(c5424d.f64691h)) {
                                    if (c5424d.b()) {
                                        c5424d.g();
                                    } else {
                                        c5424d.j();
                                    }
                                    Unit unit3 = Unit.f62964a;
                                } else if (c5424d.b()) {
                                    int iF2 = W.f(c5424d.f64691h);
                                    c5424d.f64691h = C1727u0.d(iF2, iF2);
                                } else {
                                    int iG2 = W.g(c5424d.f64691h);
                                    c5424d.f64691h = C1727u0.d(iG2, iG2);
                                }
                            }
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 6:
                            if (c5424d.b()) {
                                c5424d.l();
                            } else {
                                c5424d.i();
                            }
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 7:
                            if (c5424d.b()) {
                                c5424d.i();
                            } else {
                                c5424d.l();
                            }
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 8:
                            c5424d.k();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 9:
                            c5424d.h();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 10:
                            c5424d.q();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 11:
                            c5424d.e();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 12:
                            c5424d.r();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 13:
                            c5424d.f();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 14:
                            c5424d.p();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 15:
                            c5424d.o();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 16:
                            if (c5424d.b()) {
                                c5424d.p();
                            } else {
                                c5424d.o();
                            }
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 17:
                            if (c5424d.b()) {
                                c5424d.o();
                            } else {
                                c5424d.p();
                            }
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 18:
                            c5424d.n();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 19:
                            c5424d.m();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 20:
                            c5430j.f64717a = Float.NaN;
                            if (str.length() > 0) {
                                long j10 = c5424d.f64691h;
                                int i11 = W.f86328c;
                                int i12 = (int) (j10 & 4294967295L);
                                int iOffsetByCodePoints = -1;
                                if (i12 > 0) {
                                    androidx.emoji2.text.c cVarI = i.i();
                                    if (cVarI != null) {
                                        int iB = cVarI.b(i12 - 1, str);
                                        if (iB >= 0) {
                                            iOffsetByCodePoints = iB;
                                        } else if (i12 > 0) {
                                            iOffsetByCodePoints = Character.offsetByCodePoints(str, i12, -1);
                                        }
                                    } else if (i12 > 0) {
                                        iOffsetByCodePoints = Character.offsetByCodePoints(str, i12, -1);
                                    }
                                }
                                long jA = p251m0.K.a(iOffsetByCodePoints, i12, m1Var);
                                int i13 = (int) (jA >> 32);
                                p1 p1VarA = C5422b.a(jA);
                                if (i13 != i12 || !W.d(c5424d.f64691h)) {
                                    c5424d.f64691h = C1727u0.d(i13, i13);
                                }
                                if (p1VarA != null) {
                                    c5424d.f64692i = p1VarA;
                                }
                            }
                            c5424d.a();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 21:
                            c5424d.g();
                            c5424d.a();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 22:
                            c5424d.l();
                            c5424d.a();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 23:
                            c5424d.i();
                            c5424d.a();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 24:
                            c5424d.p();
                            c5424d.a();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 25:
                            c5424d.o();
                            c5424d.a();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 26:
                            if (z11) {
                                zBooleanValue = ((Boolean) c1263s0.invoke()).booleanValue();
                            } else {
                                m1.h(m1Var, "\n", null, !Bj.a.i(keyEvent), 4);
                                zBooleanValue = true;
                            }
                            Unit unit4 = Unit.f62964a;
                            z12 = zBooleanValue;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 27:
                            if (z11) {
                                z13 = false;
                            } else {
                                m1.h(m1Var, "\t", null, !Bj.a.i(keyEvent), 4);
                                z13 = true;
                            }
                            Unit unit5 = Unit.f62964a;
                            z12 = z13;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 28:
                            c5430j.f64717a = Float.NaN;
                            if (str.length() > 0) {
                                c5424d.f64691h = C1727u0.d(0, str.length());
                            }
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 29:
                            if (c5424d.b()) {
                                c5424d.j();
                            } else {
                                c5424d.g();
                            }
                            c5424d.s();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 30:
                            if (c5424d.b()) {
                                c5424d.g();
                            } else {
                                c5424d.j();
                            }
                            c5424d.s();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 31:
                            if (c5424d.b()) {
                                c5424d.l();
                            } else {
                                c5424d.i();
                            }
                            c5424d.s();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 32:
                            if (c5424d.b()) {
                                c5424d.i();
                            } else {
                                c5424d.l();
                            }
                            c5424d.s();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 33:
                            c5424d.k();
                            c5424d.s();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 34:
                            c5424d.h();
                            c5424d.s();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 35:
                            c5424d.p();
                            c5424d.s();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 36:
                            c5424d.o();
                            c5424d.s();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 37:
                            if (c5424d.b()) {
                                c5424d.p();
                            } else {
                                c5424d.o();
                            }
                            c5424d.s();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 38:
                            if (c5424d.b()) {
                                c5424d.o();
                            } else {
                                c5424d.p();
                            }
                            c5424d.s();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 39:
                            c5424d.q();
                            c5424d.s();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 40:
                            c5424d.e();
                            c5424d.s();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 41:
                            c5424d.r();
                            c5424d.s();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 42:
                            c5424d.f();
                            c5424d.s();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 43:
                            c5424d.n();
                            c5424d.s();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 44:
                            c5424d.m();
                            c5424d.s();
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 45:
                            c5430j.f64717a = Float.NaN;
                            if (str.length() > 0) {
                                long j11 = c5424d.f64691h;
                                int i14 = W.f86328c;
                                int i15 = (int) (j11 & 4294967295L);
                                c5424d.f64691h = C1727u0.d(i15, i15);
                            }
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 46:
                            e eVar2 = (e) eVar.f61752e.f15408a;
                            h hVar = eVar2.f61748a;
                            p270n0.e<p270n0.d> eVar3 = hVar.f61756a;
                            if (!eVar3.f65656b.isEmpty() || ((p270n0.d) hVar.f61757b.getValue()) != null) {
                                hVar.a();
                                if (eVar3.f65656b.isEmpty()) {
                                    R.d.c("It's an error to call undo while there is nothing to undo. Please first check `canUndo` value before calling the `undo` function.");
                                }
                                Object objM = s.M(eVar3.f65656b);
                                eVar3.f65657c.add((T) objM);
                                p270n0.d dVar = (p270n0.d) objM;
                                eVar2.f61749b.a().b();
                                p213k0.a aVar = eVar2.f61749b;
                                int i16 = dVar.f65647a;
                                aVar.c(i16, dVar.f65649c.length() + i16, dVar.f65648b);
                                long j12 = dVar.f65650d;
                                M.g(aVar, (int) (j12 >> 32), (int) (j12 & 4294967295L));
                                eVar2.d(eVar2.b(), p213k0.a.g(eVar2.f61749b, 0L, null, 15), true);
                            }
                            Unit unit6 = Unit.f62964a;
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 47:
                            e eVar4 = (e) eVar.f61752e.f15408a;
                            h hVar2 = eVar4.f61748a;
                            p270n0.e<p270n0.d> eVar5 = hVar2.f61756a;
                            if (!eVar5.f65657c.isEmpty() && ((p270n0.d) hVar2.f61757b.getValue()) == null) {
                                if (eVar5.f65657c.isEmpty()) {
                                    R.d.c("It's an error to call redo while there is nothing to redo. Please first check `canRedo` value before calling the `redo` function.");
                                }
                                Object objM2 = s.M(eVar5.f65657c);
                                eVar5.f65656b.add((T) objM2);
                                p270n0.d dVar2 = (p270n0.d) objM2;
                                eVar4.f61749b.a().b();
                                p213k0.a aVar2 = eVar4.f61749b;
                                int i17 = dVar2.f65647a;
                                aVar2.c(i17, dVar2.f65648b.length() + i17, dVar2.f65649c);
                                long j13 = dVar2.f65651e;
                                M.g(aVar2, (int) (j13 >> 32), (int) (j13 & 4294967295L));
                                eVar4.d(eVar4.b(), p213k0.a.g(eVar4.f61749b, 0L, null, 15), true);
                            }
                            Unit unit7 = Unit.f62964a;
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 48:
                            Unit unit8 = Unit.f62964a;
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        case 49:
                            interfaceC5645a1.a();
                            Unit unit9 = Unit.f62964a;
                            z12 = true;
                            n10 = N0.UP;
                            bVar = c5424d.f64689f;
                            if (n0A != n10) {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            } else {
                                z14 = !W.c(bVar.f61739d, c5424d.f64691h);
                            }
                            if (!W.c(c5424d.f64691h, bVar.f61739d)) {
                                m1Var.j(c5424d.f64691h);
                            }
                            p1Var = c5424d.f64692i;
                            if (p1Var != null) {
                                zD = W.d(eVar.b().f61739d);
                                c10 = m1Var.f63329e;
                                if (!zD) {
                                    c10.setValue(new G0(c5424d.f64690g.f63046a, p1Var));
                                } else {
                                    c10.setValue(new G0(p1Var, p1Var));
                                }
                            }
                            break;
                        default:
                            throw new n();
                    }
                }
            } else {
                String string = new StringBuilder(2).appendCodePoint(numA.intValue()).toString();
                if (z10) {
                    m1.h(m1Var, string, null, !Bj.a.i(keyEvent), 4);
                    c5430j.f64717a = Float.NaN;
                } else {
                    z14 = false;
                }
            }
            if (z14) {
                F f12 = this.f63241d;
                if (f12 == null) {
                    f12 = new F(3);
                    this.f63241d = f12;
                }
                f12.d(jI);
            }
            return z14;
        }
        return false;
    }
}
