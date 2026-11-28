package p740l0;

import ai.C8537n;
import android.view.KeyEvent;
import androidx.emoji2.text.C8975c;
import bi.C10080s;
import kotlin.Unit;
import p041Bj.C0433a;
import p108F.C1179F;
import p127Fi.C1443i;
import p170I.C2147s0;
import p212K.C2996b0;
import p292Nj.C4130u0;
import p356R.C4907d;
import p371Re.C5173M;
import p419U0.C6544d;
import p457W.C7296K;
import p558b0.C9591D0;
import p558b0.C9627P0;
import p558b0.EnumC9621N0;
import p649g1.C18623c;
import p723k0.C19631a;
import p723k0.C19632b;
import p723k0.C19635e;
import p723k0.C19638h;
import p756m0.C20430K;
import p756m0.C20433b;
import p756m0.C20435d;
import p756m0.C20441j;
import p756m0.C20448q;
import p757m1.InterfaceC20458A;
import p769n0.C20717d;
import p769n0.C20718e;
import p808p1.InterfaceC21430a1;
import p984z0.C25512C0;
import p985z1.C25659Q;
import p985z1.C25664W;

/* JADX INFO: renamed from: l0.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20070h1 {

    /* JADX INFO: renamed from: a */
    public final C20441j f64859a;

    /* JADX INFO: renamed from: b */
    public final C9591D0 f64860b;

    /* JADX INFO: renamed from: c */
    public final C9627P0.a f64861c;

    /* JADX INFO: renamed from: d */
    public C1179F f64862d;

    /* JADX INFO: renamed from: l0.h1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f64863a;

        static {
            int[] iArr = new int[EnumC9621N0.values().length];
            try {
                iArr[EnumC9621N0.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC9621N0.PASTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC9621N0.CUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC9621N0.LEFT_CHAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC9621N0.RIGHT_CHAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC9621N0.LEFT_WORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC9621N0.RIGHT_WORD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC9621N0.PREV_PARAGRAPH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC9621N0.NEXT_PARAGRAPH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC9621N0.UP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC9621N0.DOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC9621N0.PAGE_UP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC9621N0.PAGE_DOWN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC9621N0.LINE_START.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC9621N0.LINE_END.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumC9621N0.LINE_LEFT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumC9621N0.LINE_RIGHT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumC9621N0.HOME.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumC9621N0.END.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumC9621N0.DELETE_PREV_CHAR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumC9621N0.DELETE_NEXT_CHAR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[EnumC9621N0.DELETE_PREV_WORD.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[EnumC9621N0.DELETE_NEXT_WORD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[EnumC9621N0.DELETE_FROM_LINE_START.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[EnumC9621N0.DELETE_TO_LINE_END.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[EnumC9621N0.NEW_LINE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[EnumC9621N0.TAB.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[EnumC9621N0.SELECT_ALL.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[EnumC9621N0.SELECT_LEFT_CHAR.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[EnumC9621N0.SELECT_RIGHT_CHAR.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[EnumC9621N0.SELECT_LEFT_WORD.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[EnumC9621N0.SELECT_RIGHT_WORD.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[EnumC9621N0.SELECT_PREV_PARAGRAPH.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[EnumC9621N0.SELECT_NEXT_PARAGRAPH.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[EnumC9621N0.SELECT_LINE_START.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[EnumC9621N0.SELECT_LINE_END.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[EnumC9621N0.SELECT_LINE_LEFT.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[EnumC9621N0.SELECT_LINE_RIGHT.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[EnumC9621N0.SELECT_UP.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[EnumC9621N0.SELECT_DOWN.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[EnumC9621N0.SELECT_PAGE_UP.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[EnumC9621N0.SELECT_PAGE_DOWN.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[EnumC9621N0.SELECT_HOME.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[EnumC9621N0.SELECT_END.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[EnumC9621N0.DESELECT.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[EnumC9621N0.UNDO.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[EnumC9621N0.REDO.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[EnumC9621N0.CHARACTER_PALETTE.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[EnumC9621N0.CENTER.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            f64863a = iArr;
        }
    }

    public AbstractC20070h1() {
        C20441j c20441j = new C20441j();
        c20441j.f66365a = Float.NaN;
        this.f64859a = c20441j;
        this.f64860b = new C9591D0();
        this.f64861c = C9627P0.f34865a;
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
    /* JADX INFO: renamed from: a */
    public boolean mo26584a(KeyEvent keyEvent, C20085m1 c20085m1, C20082l1 c20082l1, C20448q c20448q, C2996b0 c2996b0, InterfaceC21430a1 interfaceC21430a1, boolean z10, boolean z11, C2147s0 c2147s0) {
        float fIntBitsToFloat;
        boolean zBooleanValue;
        boolean z12;
        boolean z13;
        EnumC9621N0 enumC9621N0;
        C19632b c19632b;
        EnumC20094p1 enumC20094p1;
        boolean zM31988d;
        C25512C0 c25512c0;
        C6544d c6544dMo26996N;
        Integer numM13968a;
        boolean z14 = true;
        long jM24754i = C18623c.m24754i(keyEvent);
        if (C18623c.m24755j(keyEvent) == 1) {
            C1179F c1179f = this.f64862d;
            if (c1179f != null && c1179f.m2123a(jM24754i)) {
                C1179F c1179f2 = this.f64862d;
                if (c1179f2 != null) {
                    c1179f2.m2017e(jM24754i);
                }
                return true;
            }
        } else if (C18623c.m24755j(keyEvent) != 0 || C7296K.m9763f(keyEvent)) {
            boolean zM9763f = C7296K.m9763f(keyEvent);
            C20441j c20441j = this.f64859a;
            if (!zM9763f || (numM13968a = this.f64860b.m13968a(keyEvent)) == null) {
                EnumC9621N0 enumC9621N0M13987a = this.f64861c.m13987a(keyEvent);
                if (enumC9621N0M13987a == null || (enumC9621N0M13987a.m13980a() && !z10)) {
                    z14 = false;
                } else {
                    C25659Q c25659qM26617c = c20082l1.m26617c();
                    InterfaceC20458A interfaceC20458AM26619e = c20082l1.m26619e();
                    if (interfaceC20458AM26619e == null) {
                        fIntBitsToFloat = Float.NaN;
                    } else {
                        if (!interfaceC20458AM26619e.mo26998b()) {
                            interfaceC20458AM26619e = null;
                        }
                        if (interfaceC20458AM26619e == null) {
                            fIntBitsToFloat = Float.NaN;
                        } else {
                            InterfaceC20458A interfaceC20458AM26616b = c20082l1.m26616b();
                            if (interfaceC20458AM26616b == null) {
                                c6544dMo26996N = null;
                            } else {
                                if (!interfaceC20458AM26616b.mo26998b()) {
                                    interfaceC20458AM26616b = null;
                                }
                                if (interfaceC20458AM26616b != null) {
                                    c6544dMo26996N = interfaceC20458AM26616b.mo26996N(interfaceC20458AM26619e, true);
                                } else {
                                    c6544dMo26996N = null;
                                }
                            }
                            if (c6544dMo26996N != null) {
                                fIntBitsToFloat = Float.intBitsToFloat((int) (c6544dMo26996N.m8823e() & 4294967295L));
                            } else {
                                fIntBitsToFloat = Float.NaN;
                            }
                        }
                    }
                    C20435d c20435d = new C20435d(c20085m1, c25659qM26617c, C0433a.m813i(keyEvent), fIntBitsToFloat, c20441j);
                    int i10 = a.f64863a[enumC9621N0M13987a.ordinal()];
                    String str = c20435d.f66341j;
                    C19635e c19635e = c20085m1.f64948a;
                    switch (i10) {
                        case 1:
                        case 2:
                        case 3:
                            c2996b0.invoke(enumC9621N0M13987a);
                            Unit unit = Unit.f64582a;
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0 || enumC9621N0M13987a == EnumC9621N0.DOWN || enumC9621N0M13987a == EnumC9621N0.LEFT_CHAR || enumC9621N0M13987a == EnumC9621N0.RIGHT_CHAR) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = z12;
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 4:
                            c20441j.f66365a = Float.NaN;
                            if (str.length() > 0) {
                                if (C25664W.m31988d(c20435d.f66339h)) {
                                    if (c20435d.m26936b()) {
                                        c20435d.m26944j();
                                    } else {
                                        c20435d.m26941g();
                                    }
                                    Unit unit2 = Unit.f64582a;
                                } else if (c20435d.m26936b()) {
                                    int iM31991g = C25664W.m31991g(c20435d.f66339h);
                                    c20435d.f66339h = C4130u0.m6260d(iM31991g, iM31991g);
                                } else {
                                    int iM31990f = C25664W.m31990f(c20435d.f66339h);
                                    c20435d.f66339h = C4130u0.m6260d(iM31990f, iM31990f);
                                }
                            }
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 5:
                            c20441j.f66365a = Float.NaN;
                            if (str.length() > 0) {
                                if (C25664W.m31988d(c20435d.f66339h)) {
                                    if (c20435d.m26936b()) {
                                        c20435d.m26941g();
                                    } else {
                                        c20435d.m26944j();
                                    }
                                    Unit unit3 = Unit.f64582a;
                                } else if (c20435d.m26936b()) {
                                    int iM31990f2 = C25664W.m31990f(c20435d.f66339h);
                                    c20435d.f66339h = C4130u0.m6260d(iM31990f2, iM31990f2);
                                } else {
                                    int iM31991g2 = C25664W.m31991g(c20435d.f66339h);
                                    c20435d.f66339h = C4130u0.m6260d(iM31991g2, iM31991g2);
                                }
                            }
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 6:
                            if (c20435d.m26936b()) {
                                c20435d.m26946l();
                            } else {
                                c20435d.m26943i();
                            }
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 7:
                            if (c20435d.m26936b()) {
                                c20435d.m26943i();
                            } else {
                                c20435d.m26946l();
                            }
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 8:
                            c20435d.m26945k();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 9:
                            c20435d.m26942h();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 10:
                            c20435d.m26951q();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 11:
                            c20435d.m26939e();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 12:
                            c20435d.m26952r();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 13:
                            c20435d.m26940f();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 14:
                            c20435d.m26950p();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 15:
                            c20435d.m26949o();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 16:
                            if (c20435d.m26936b()) {
                                c20435d.m26950p();
                            } else {
                                c20435d.m26949o();
                            }
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 17:
                            if (c20435d.m26936b()) {
                                c20435d.m26949o();
                            } else {
                                c20435d.m26950p();
                            }
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 18:
                            c20435d.m26948n();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 19:
                            c20435d.m26947m();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 20:
                            c20441j.f66365a = Float.NaN;
                            if (str.length() > 0) {
                                long j10 = c20435d.f66339h;
                                int i11 = C25664W.f88246c;
                                int i12 = (int) (j10 & 4294967295L);
                                int iOffsetByCodePoints = -1;
                                if (i12 > 0) {
                                    C8975c c8975cM2489i = C1443i.m2489i();
                                    if (c8975cM2489i != null) {
                                        int iM12123b = c8975cM2489i.m12123b(i12 - 1, str);
                                        if (iM12123b >= 0) {
                                            iOffsetByCodePoints = iM12123b;
                                        } else if (i12 > 0) {
                                            iOffsetByCodePoints = Character.offsetByCodePoints(str, i12, -1);
                                        }
                                    } else if (i12 > 0) {
                                        iOffsetByCodePoints = Character.offsetByCodePoints(str, i12, -1);
                                    }
                                }
                                long jM26932a = C20430K.m26932a(iOffsetByCodePoints, i12, c20085m1);
                                int i13 = (int) (jM26932a >> 32);
                                EnumC20094p1 enumC20094p1M26933a = C20433b.m26933a(jM26932a);
                                if (i13 != i12 || !C25664W.m31988d(c20435d.f66339h)) {
                                    c20435d.f66339h = C4130u0.m6260d(i13, i13);
                                }
                                if (enumC20094p1M26933a != null) {
                                    c20435d.f66340i = enumC20094p1M26933a;
                                }
                            }
                            c20435d.m26935a();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 21:
                            c20435d.m26941g();
                            c20435d.m26935a();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 22:
                            c20435d.m26946l();
                            c20435d.m26935a();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 23:
                            c20435d.m26943i();
                            c20435d.m26935a();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 24:
                            c20435d.m26950p();
                            c20435d.m26935a();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 25:
                            c20435d.m26949o();
                            c20435d.m26935a();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 26:
                            if (z11) {
                                zBooleanValue = ((Boolean) c2147s0.invoke()).booleanValue();
                            } else {
                                C20085m1.m26622h(c20085m1, "\n", null, !C0433a.m813i(keyEvent), 4);
                                zBooleanValue = true;
                            }
                            Unit unit4 = Unit.f64582a;
                            z12 = zBooleanValue;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 27:
                            if (z11) {
                                z13 = false;
                            } else {
                                C20085m1.m26622h(c20085m1, "\t", null, !C0433a.m813i(keyEvent), 4);
                                z13 = true;
                            }
                            Unit unit5 = Unit.f64582a;
                            z12 = z13;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 28:
                            c20441j.f66365a = Float.NaN;
                            if (str.length() > 0) {
                                c20435d.f66339h = C4130u0.m6260d(0, str.length());
                            }
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 29:
                            if (c20435d.m26936b()) {
                                c20435d.m26944j();
                            } else {
                                c20435d.m26941g();
                            }
                            c20435d.m26953s();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 30:
                            if (c20435d.m26936b()) {
                                c20435d.m26941g();
                            } else {
                                c20435d.m26944j();
                            }
                            c20435d.m26953s();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 31:
                            if (c20435d.m26936b()) {
                                c20435d.m26946l();
                            } else {
                                c20435d.m26943i();
                            }
                            c20435d.m26953s();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 32:
                            if (c20435d.m26936b()) {
                                c20435d.m26943i();
                            } else {
                                c20435d.m26946l();
                            }
                            c20435d.m26953s();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 33:
                            c20435d.m26945k();
                            c20435d.m26953s();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 34:
                            c20435d.m26942h();
                            c20435d.m26953s();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 35:
                            c20435d.m26950p();
                            c20435d.m26953s();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 36:
                            c20435d.m26949o();
                            c20435d.m26953s();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 37:
                            if (c20435d.m26936b()) {
                                c20435d.m26950p();
                            } else {
                                c20435d.m26949o();
                            }
                            c20435d.m26953s();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 38:
                            if (c20435d.m26936b()) {
                                c20435d.m26949o();
                            } else {
                                c20435d.m26950p();
                            }
                            c20435d.m26953s();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 39:
                            c20435d.m26951q();
                            c20435d.m26953s();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 40:
                            c20435d.m26939e();
                            c20435d.m26953s();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 41:
                            c20435d.m26952r();
                            c20435d.m26953s();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 42:
                            c20435d.m26940f();
                            c20435d.m26953s();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 43:
                            c20435d.m26948n();
                            c20435d.m26953s();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 44:
                            c20435d.m26947m();
                            c20435d.m26953s();
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 45:
                            c20441j.f66365a = Float.NaN;
                            if (str.length() > 0) {
                                long j11 = c20435d.f66339h;
                                int i14 = C25664W.f88246c;
                                int i15 = (int) (j11 & 4294967295L);
                                c20435d.f66339h = C4130u0.m6260d(i15, i15);
                            }
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 46:
                            C19635e c19635e2 = (C19635e) c19635e.f63354e.f15599a;
                            C19638h c19638h = c19635e2.f63350a;
                            C20718e<C20717d> c20718e = c19638h.f63358a;
                            if (!c20718e.f67312b.isEmpty() || ((C20717d) c19638h.f63359b.getValue()) != null) {
                                c19638h.m26207a();
                                if (c20718e.f67312b.isEmpty()) {
                                    C4907d.m7141c("It's an error to call undo while there is nothing to undo. Please first check `canUndo` value before calling the `undo` function.");
                                }
                                Object objM14409M = C10080s.m14409M(c20718e.f67312b);
                                c20718e.f67313c.add((T) objM14409M);
                                C20717d c20717d = (C20717d) objM14409M;
                                c19635e2.f63351b.m26195a().m26636b();
                                C19631a c19631a = c19635e2.f63351b;
                                int i16 = c20717d.f67303a;
                                c19631a.m26197c(i16, c20717d.f67305c.length() + i16, c20717d.f67304b);
                                long j12 = c20717d.f67306d;
                                C5173M.m7514g(c19631a, (int) (j12 >> 32), (int) (j12 & 4294967295L));
                                c19635e2.m26204d(c19635e2.m26202b(), C19631a.m26194g(c19635e2.f63351b, 0L, null, 15), true);
                            }
                            Unit unit6 = Unit.f64582a;
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 47:
                            C19635e c19635e3 = (C19635e) c19635e.f63354e.f15599a;
                            C19638h c19638h2 = c19635e3.f63350a;
                            C20718e<C20717d> c20718e2 = c19638h2.f63358a;
                            if (!c20718e2.f67313c.isEmpty() && ((C20717d) c19638h2.f63359b.getValue()) == null) {
                                if (c20718e2.f67313c.isEmpty()) {
                                    C4907d.m7141c("It's an error to call redo while there is nothing to redo. Please first check `canRedo` value before calling the `redo` function.");
                                }
                                Object objM14409M2 = C10080s.m14409M(c20718e2.f67313c);
                                c20718e2.f67312b.add((T) objM14409M2);
                                C20717d c20717d2 = (C20717d) objM14409M2;
                                c19635e3.f63351b.m26195a().m26636b();
                                C19631a c19631a2 = c19635e3.f63351b;
                                int i17 = c20717d2.f67303a;
                                c19631a2.m26197c(i17, c20717d2.f67304b.length() + i17, c20717d2.f67305c);
                                long j13 = c20717d2.f67307e;
                                C5173M.m7514g(c19631a2, (int) (j13 >> 32), (int) (j13 & 4294967295L));
                                c19635e3.m26204d(c19635e3.m26202b(), C19631a.m26194g(c19635e3.f63351b, 0L, null, 15), true);
                            }
                            Unit unit7 = Unit.f64582a;
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 48:
                            Unit unit8 = Unit.f64582a;
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        case 49:
                            interfaceC21430a1.mo28177a();
                            Unit unit9 = Unit.f64582a;
                            z12 = true;
                            enumC9621N0 = EnumC9621N0.UP;
                            c19632b = c20435d.f66337f;
                            if (enumC9621N0M13987a != enumC9621N0) {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            } else {
                                z14 = !C25664W.m31987c(c19632b.f63341d, c20435d.f66339h);
                            }
                            if (!C25664W.m31987c(c20435d.f66339h, c19632b.f63341d)) {
                                c20085m1.m26631j(c20435d.f66339h);
                            }
                            enumC20094p1 = c20435d.f66340i;
                            if (enumC20094p1 != null) {
                                zM31988d = C25664W.m31988d(c19635e.m26202b().f63341d);
                                c25512c0 = c20085m1.f64952e;
                                if (!zM31988d) {
                                    c25512c0.setValue(new C20009G0(c20435d.f66338g.f64666a, enumC20094p1));
                                } else {
                                    c25512c0.setValue(new C20009G0(enumC20094p1, enumC20094p1));
                                }
                            }
                            break;
                        default:
                            throw new C8537n();
                    }
                }
            } else {
                String string = new StringBuilder(2).appendCodePoint(numM13968a.intValue()).toString();
                if (z10) {
                    C20085m1.m26622h(c20085m1, string, null, !C0433a.m813i(keyEvent), 4);
                    c20441j.f66365a = Float.NaN;
                } else {
                    z14 = false;
                }
            }
            if (z14) {
                C1179F c1179f3 = this.f64862d;
                if (c1179f3 == null) {
                    c1179f3 = new C1179F(3);
                    this.f64862d = c1179f3;
                }
                c1179f3.m2016d(jM24754i);
            }
            return z14;
        }
        return false;
    }
}
