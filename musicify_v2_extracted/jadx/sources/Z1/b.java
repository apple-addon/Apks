package Z1;

import H.C1151a;
import I3.W;
import U1.G;
import X1.p;
import Y1.h;
import a2.i;
import a2.j;
import com.apple.android.music.utils.K;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC0309b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f27570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f27571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f27572c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f27573d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f27574e;

        @Override // Z1.b.InterfaceC0309b
        public final float value() {
            float f10 = this.f27573d;
            if (f10 >= this.f27574e) {
                this.f27570a = true;
            }
            if (!this.f27570a) {
                this.f27573d = f10 + 1.0f;
            }
            return this.f27573d;
        }
    }

    /* JADX INFO: renamed from: Z1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0309b {
        float value();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements InterfaceC0309b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f27575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f27576b;

        @Override // Z1.b.InterfaceC0309b
        public final float value() {
            float f10 = this.f27576b + this.f27575a;
            this.f27576b = f10;
            return f10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashMap<String, Integer> f27577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public HashMap<String, InterfaceC0309b> f27578b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public HashMap<String, ArrayList<String>> f27579c;

        public final float a(Y1.c cVar) {
            if (!(cVar instanceof h)) {
                if (cVar instanceof Y1.e) {
                    return ((Y1.e) cVar).g();
                }
                return 0.0f;
            }
            String strF = ((h) cVar).f();
            HashMap<String, InterfaceC0309b> map = this.f27578b;
            if (map.containsKey(strF)) {
                return map.get(strF).value();
            }
            HashMap<String, Integer> map2 = this.f27577a;
            if (map2.containsKey(strF)) {
                return map2.get(strF).floatValue();
            }
            return 0.0f;
        }
    }

    public static void a(G g10, Y1.f fVar, Z1.a aVar, d dVar, String str) throws Y1.g {
        long j10;
        str.getClass();
        switch (str) {
            case "centerVertically":
                String strK = fVar.K(str);
                Z1.a aVarB = strK.equals("parent") ? g10.b(0) : g10.b(strK);
                aVar.p(aVarB);
                aVar.e(aVarB);
                return;
            case "center":
                String strK2 = fVar.K(str);
                Z1.a aVarB2 = strK2.equals("parent") ? g10.b(0) : g10.b(strK2);
                aVar.o(aVarB2);
                aVar.i(aVarB2);
                aVar.p(aVarB2);
                aVar.e(aVarB2);
                return;
            case "custom":
                Y1.c cVarI = fVar.I(str);
                Y1.f fVar2 = cVarI instanceof Y1.f ? (Y1.f) cVarI : null;
                if (fVar2 == null) {
                    return;
                }
                for (String str2 : fVar2.O()) {
                    Y1.c cVarB = fVar2.B(str2);
                    if (cVarB instanceof Y1.e) {
                        float fG = cVarB.g();
                        if (aVar.f27554j0 == null) {
                            aVar.f27554j0 = new HashMap<>();
                        }
                        aVar.f27554j0.put(str2, Float.valueOf(fG));
                    } else if (cVarB instanceof h) {
                        String strF = cVarB.f();
                        if (strF.startsWith("#")) {
                            String strSubstring = strF.substring(1);
                            if (strSubstring.length() == 6) {
                                strSubstring = "FF".concat(strSubstring);
                            }
                            j10 = Long.parseLong(strSubstring, 16);
                        } else {
                            j10 = -1;
                        }
                        if (j10 != -1) {
                            aVar.f27552i0.put(str2, Integer.valueOf((int) j10));
                        }
                    }
                }
                return;
            case "rotationX":
                aVar.f27568z = dVar.a(fVar.B(str));
                return;
            case "rotationY":
                aVar.f27509A = dVar.a(fVar.B(str));
                return;
            case "rotationZ":
                aVar.f27510B = dVar.a(fVar.B(str));
                return;
            case "translationX":
                aVar.f27511C = g10.f27595a.a(dVar.a(fVar.B(str)));
                return;
            case "translationY":
                aVar.f27512D = g10.f27595a.a(dVar.a(fVar.B(str)));
                return;
            case "translationZ":
                aVar.f27513E = g10.f27595a.a(dVar.a(fVar.B(str)));
                return;
            case "height":
                aVar.f27546f0 = d(fVar, str, g10, g10.f27595a);
                return;
            case "motion":
                Y1.c cVarB2 = fVar.B(str);
                if (cVarB2 instanceof Y1.f) {
                    Y1.f fVar3 = (Y1.f) cVarB2;
                    p pVar = new p();
                    pVar.f25485a = new int[10];
                    pVar.f25486b = new int[10];
                    pVar.f25487c = 0;
                    pVar.f25488d = new int[10];
                    pVar.f25489e = new float[10];
                    pVar.f25490f = 0;
                    pVar.f25491g = new int[5];
                    pVar.f25492h = new String[5];
                    pVar.f25493i = 0;
                    for (String str3 : fVar3.O()) {
                        str3.getClass();
                        switch (str3) {
                            case "stagger":
                                pVar.a(fVar3.E(str3), K.SMALLEST_WIDTH_TABLET);
                                continue;
                                break;
                            case "easing":
                                pVar.c(603, fVar3.K(str3));
                                continue;
                                break;
                            case "quantize":
                                Y1.c cVarB3 = fVar3.B(str3);
                                if (cVarB3 instanceof Y1.a) {
                                    Y1.a aVar2 = (Y1.a) cVarB3;
                                    int size = aVar2.f26592e.size();
                                    if (size <= 0) {
                                        break;
                                    } else {
                                        pVar.b(610, aVar2.F(0));
                                        if (size <= 1) {
                                            break;
                                        } else {
                                            pVar.c(611, aVar2.J(1));
                                            if (size > 2) {
                                                pVar.a(aVar2.D(2), 602);
                                            }
                                        }
                                    }
                                } else {
                                    Y1.c cVarB4 = fVar3.B(str3);
                                    if (cVarB4 == null) {
                                        StringBuilder sbH = C1151a.h("no int found for key <", str3, ">, found [");
                                        sbH.append(cVarB4.q());
                                        sbH.append("] : ");
                                        sbH.append(cVarB4);
                                        throw new Y1.g(sbH.toString(), fVar3);
                                    }
                                    pVar.b(610, cVarB4.n());
                                }
                                break;
                            case "pathArc":
                                String strK3 = fVar3.K(str3);
                                String[] strArr = {"none", "startVertical", "startHorizontal", "flip", "below", "above"};
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= 6) {
                                        i10 = -1;
                                    } else if (!strArr[i10].equals(strK3)) {
                                        i10++;
                                    }
                                }
                                if (i10 == -1) {
                                    System.err.println("0 pathArc = '" + strK3 + "'");
                                    break;
                                } else {
                                    pVar.b(607, i10);
                                    break;
                                }
                                break;
                            case "relativeTo":
                                pVar.c(605, fVar3.K(str3));
                                break;
                        }
                    }
                    aVar.getClass();
                    return;
                }
                return;
            case "pivotX":
                aVar.f27566x = dVar.a(fVar.B(str));
                return;
            case "pivotY":
                aVar.f27567y = dVar.a(fVar.B(str));
                return;
            case "scaleX":
                aVar.f27515G = dVar.a(fVar.B(str));
                return;
            case "scaleY":
                aVar.f27516H = dVar.a(fVar.B(str));
                return;
            case "hRtlBias":
                float fA = dVar.a(fVar.B(str));
                if (!g10.f27596b) {
                    fA = 1.0f - fA;
                }
                aVar.f27549h = fA;
                return;
            case "vWeight":
                aVar.f27547g = dVar.a(fVar.B(str));
                return;
            case "alpha":
                aVar.f27514F = dVar.a(fVar.B(str));
                return;
            case "hBias":
                aVar.f27549h = dVar.a(fVar.B(str));
                return;
            case "vBias":
                aVar.f27551i = dVar.a(fVar.B(str));
                return;
            case "width":
                aVar.f27544e0 = d(fVar, str, g10, g10.f27595a);
                return;
            case "hWeight":
                aVar.f27545f = dVar.a(fVar.B(str));
                return;
            case "centerHorizontally":
                String strK4 = fVar.K(str);
                Z1.a aVarB3 = strK4.equals("parent") ? g10.b(0) : g10.b(strK4);
                aVar.o(aVarB3);
                aVar.i(aVarB3);
                return;
            case "visibility":
                String strK5 = fVar.K(str);
                strK5.getClass();
                switch (strK5) {
                    case "invisible":
                        aVar.f27517I = 4;
                        aVar.f27514F = 0.0f;
                        return;
                    case "gone":
                        aVar.f27517I = 8;
                        return;
                    case "visible":
                        aVar.f27517I = 0;
                        return;
                    default:
                        return;
                }
            default:
                c(g10, fVar, aVar, dVar, str);
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    public static void b(int i10, G g10, d dVar, Y1.a aVar) throws Y1.g {
        String strF;
        a2.d dVar2 = i10 == 0 ? (i) g10.e(f.d.HORIZONTAL_CHAIN) : (j) g10.e(f.d.VERTICAL_CHAIN);
        Y1.c cVarA = aVar.A(1);
        if (cVarA instanceof Y1.a) {
            Y1.a aVar2 = (Y1.a) cVarA;
            if (aVar2.f26592e.size() < 1) {
                return;
            }
            for (int i11 = 0; i11 < aVar2.f26592e.size(); i11++) {
                dVar2.q(aVar2.J(i11));
            }
            if (aVar.f26592e.size() > 2) {
                Y1.c cVarA2 = aVar.A(2);
                if (cVarA2 instanceof Y1.f) {
                    Y1.f fVar = (Y1.f) cVarA2;
                    for (String str : fVar.O()) {
                        str.getClass();
                        if (str.equals(TtmlNode.TAG_STYLE)) {
                            Y1.c cVarB = fVar.B(str);
                            if (cVarB instanceof Y1.a) {
                                Y1.a aVar3 = (Y1.a) cVarB;
                                if (aVar3.f26592e.size() > 1) {
                                    strF = aVar3.J(0);
                                    dVar2.f28686n0 = aVar3.D(1);
                                } else {
                                    strF = cVarB.f();
                                }
                            } else {
                                strF = cVarB.f();
                            }
                            strF.getClass();
                            if (strF.equals("packed")) {
                                dVar2.f28692t0 = f.a.PACKED;
                            } else if (strF.equals("spread_inside")) {
                                dVar2.f28692t0 = f.a.SPREAD_INSIDE;
                            } else {
                                dVar2.f28692t0 = f.a.SPREAD;
                            }
                        } else {
                            c(g10, fVar, dVar2, dVar, str);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:113:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:135:0x0226  */
    /* JADX WARN: Code duplicated, block: B:170:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:68:0x010f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0157  */
    /* JADX WARN: Failed to find 'out' block for switch in B:60:0x00f0. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [U1.G, Z1.f] */
    /* JADX WARN: Type inference failed for: r23v0, types: [Z1.a] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static void c(G g10, Y1.f fVar, Z1.a aVar, d dVar, String str) throws Y1.g {
        boolean z10;
        Z1.a aVarB;
        ?? r10;
        char c10;
        boolean z11;
        boolean z12;
        byte b10;
        boolean z13;
        boolean z14 = g10.f27596b;
        Y1.c cVarI = fVar.I(str);
        Y1.a aVar2 = cVarI instanceof Y1.a ? (Y1.a) cVarI : null;
        if (aVar2 == null || aVar2.f26592e.size() <= 1) {
            String strM = fVar.M(str);
            if (strM != null) {
                if (strM.equals("parent")) {
                    z10 = false;
                    aVarB = g10.b(0);
                } else {
                    z10 = false;
                    aVarB = g10.b(strM);
                }
                str.getClass();
                switch (str.hashCode()) {
                    case -1720785339:
                        if (!str.equals("baseline")) {
                            r10 = -1;
                        } else {
                            r10 = z10;
                        }
                        break;
                    case -1383228885:
                        if (!str.equals("bottom")) {
                            r10 = -1;
                        } else {
                            r10 = 1;
                        }
                        break;
                    case 100571:
                        if (!str.equals(TtmlNode.END)) {
                            r10 = -1;
                        } else {
                            r10 = 2;
                        }
                        break;
                    case 115029:
                        if (!str.equals("top")) {
                            r10 = -1;
                        } else {
                            r10 = 3;
                        }
                        break;
                    case 109757538:
                        if (!str.equals(TtmlNode.START)) {
                            r10 = -1;
                        } else {
                            r10 = 4;
                        }
                        break;
                    default:
                        r10 = -1;
                        break;
                }
                switch (r10) {
                    case 0:
                        g10.a(aVar.f27535a);
                        g10.a(aVarB.f27535a);
                        aVar.f27542d0 = f.b.BASELINE_TO_BASELINE;
                        aVar.f27532X = aVarB;
                        break;
                    case 1:
                        aVar.e(aVarB);
                        break;
                    case 2:
                        if (!z14) {
                            aVar.f27542d0 = f.b.LEFT_TO_LEFT;
                            aVar.f27518J = aVarB;
                        } else {
                            aVar.f27542d0 = f.b.RIGHT_TO_RIGHT;
                            aVar.f27521M = aVarB;
                        }
                        break;
                    case 3:
                        aVar.p(aVarB);
                        break;
                    case 4:
                        if (!z14) {
                            aVar.f27542d0 = f.b.RIGHT_TO_RIGHT;
                            aVar.f27521M = aVarB;
                        } else {
                            aVar.f27542d0 = f.b.LEFT_TO_LEFT;
                            aVar.f27518J = aVarB;
                        }
                        break;
                }
            }
            return;
        }
        String strJ = aVar2.J(0);
        Y1.c cVarH = aVar2.H(1);
        String strF = cVarH instanceof h ? cVarH.f() : null;
        float fA = aVar2.f26592e.size() > 2 ? g10.f27595a.a(dVar.a(aVar2.H(2))) : 0.0f;
        float fA2 = aVar2.f26592e.size() > 3 ? g10.f27595a.a(dVar.a(aVar2.H(3))) : 0.0f;
        Z1.a aVarB2 = strJ.equals("parent") ? g10.b(0) : g10.b(strJ);
        str.getClass();
        switch (str) {
            case "baseline":
                c10 = 2;
                strF.getClass();
                switch (strF) {
                    case "baseline":
                        g10.a(aVar.f27535a);
                        g10.a(aVarB2.f27535a);
                        aVar.f27542d0 = f.b.BASELINE_TO_BASELINE;
                        aVar.f27532X = aVarB2;
                        break;
                    case "bottom":
                        g10.a(aVar.f27535a);
                        aVar.f27542d0 = f.b.BASELINE_TO_BOTTOM;
                        aVar.f27534Z = aVarB2;
                        break;
                    case "top":
                        g10.a(aVar.f27535a);
                        aVar.f27542d0 = f.b.BASELINE_TO_TOP;
                        aVar.f27533Y = aVarB2;
                        break;
                }
                z12 = false;
                z11 = true;
                break;
            case "circular":
                float fA3 = dVar.a(aVar2.A(1));
                c10 = 2;
                float fA4 = aVar2.f26592e.size() > 2 ? g10.f27595a.a(dVar.a(aVar2.H(2))) : 0.0f;
                aVar.f27536a0 = aVar.j(aVarB2);
                aVar.f27538b0 = fA3;
                aVar.f27540c0 = fA4;
                aVar.f27542d0 = f.b.CIRCULAR_CONSTRAINT;
                z12 = false;
                z11 = true;
                break;
            case "bottom":
                strF.getClass();
                switch (strF) {
                    case "baseline":
                        g10.a(aVarB2.f27535a);
                        aVar.f27542d0 = f.b.BOTTOM_TO_BASELINE;
                        aVar.f27531W = aVarB2;
                        break;
                    case "bottom":
                        aVar.e(aVarB2);
                        break;
                    case "top":
                        aVar.f27542d0 = f.b.BOTTOM_TO_TOP;
                        aVar.f27529U = aVarB2;
                        break;
                }
                c10 = 2;
                z12 = false;
                z11 = true;
                break;
            case "end":
                z11 = !z14;
                z12 = true;
                c10 = 2;
                break;
            case "top":
                strF.getClass();
                switch (strF) {
                    case "baseline":
                        g10.a(aVarB2.f27535a);
                        aVar.f27542d0 = f.b.TOP_TO_BASELINE;
                        aVar.f27528T = aVarB2;
                        break;
                    case "bottom":
                        aVar.f27542d0 = f.b.TOP_TO_BOTTOM;
                        aVar.f27527S = aVarB2;
                        break;
                    case "top":
                        aVar.p(aVarB2);
                        break;
                }
                c10 = 2;
                z12 = false;
                z11 = true;
                break;
            case "left":
                z12 = true;
                z11 = true;
                c10 = 2;
                break;
            case "right":
                z12 = true;
                z11 = false;
                c10 = 2;
                break;
            case "start":
                z12 = true;
                z11 = z14;
                c10 = 2;
                break;
            default:
                c10 = 2;
                z12 = false;
                z11 = true;
                break;
        }
        if (z12) {
            strF.getClass();
            switch (strF.hashCode()) {
                case 100571:
                    if (!strF.equals(TtmlNode.END)) {
                        b10 = -1;
                    } else {
                        b10 = 0;
                    }
                    break;
                case 108511772:
                    if (!strF.equals(TtmlNode.RIGHT)) {
                        b10 = -1;
                    } else {
                        b10 = 1;
                    }
                    break;
                case 109757538:
                    if (!strF.equals(TtmlNode.START)) {
                        b10 = -1;
                    } else {
                        b10 = c10;
                    }
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    z13 = !z14;
                    break;
                case 1:
                    z13 = false;
                    break;
                case 2:
                    z13 = z14;
                    break;
                default:
                    z13 = true;
                    break;
            }
            if (z11) {
                if (z13) {
                    aVar.f27542d0 = f.b.LEFT_TO_LEFT;
                    aVar.f27518J = aVarB2;
                } else {
                    aVar.f27542d0 = f.b.LEFT_TO_RIGHT;
                    aVar.f27519K = aVarB2;
                }
            } else if (z13) {
                aVar.f27542d0 = f.b.RIGHT_TO_LEFT;
                aVar.f27520L = aVarB2;
            } else {
                aVar.f27542d0 = f.b.RIGHT_TO_RIGHT;
                aVar.f27521M = aVarB2;
            }
        }
        aVar.l(Float.valueOf(fA)).n(Float.valueOf(fA2));
    }

    public static Z1.c d(Y1.f fVar, String str, G g10, W w) throws Y1.g {
        Y1.c cVarB = fVar.B(str);
        Z1.c cVarB2 = Z1.c.b(0);
        if (cVarB instanceof h) {
            return e(cVarB.f());
        }
        if (cVarB instanceof Y1.e) {
            return Z1.c.b(g10.c(Float.valueOf(w.a(fVar.E(str)))));
        }
        if (cVarB instanceof Y1.f) {
            Y1.f fVar2 = (Y1.f) cVarB;
            String strM = fVar2.M("value");
            if (strM != null) {
                cVarB2 = e(strM);
            }
            Y1.c cVarI = fVar2.I("min");
            if (cVarI != null) {
                if (cVarI instanceof Y1.e) {
                    int iC = g10.c(Float.valueOf(w.a(((Y1.e) cVarI).g())));
                    if (iC >= 0) {
                        cVarB2.f27585a = iC;
                    }
                } else if (cVarI instanceof h) {
                    cVarB2.f27585a = -2;
                }
            }
            Y1.c cVarI2 = fVar2.I("max");
            if (cVarI2 != null) {
                if (cVarI2 instanceof Y1.e) {
                    int iC2 = g10.c(Float.valueOf(w.a(((Y1.e) cVarI2).g())));
                    if (cVarB2.f27586b >= 0) {
                        cVarB2.f27586b = iC2;
                        return cVarB2;
                    }
                } else if (cVarI2 instanceof h) {
                    String str2 = Z1.c.f27581i;
                    if (cVarB2.f27591g) {
                        cVarB2.f27590f = str2;
                        cVarB2.f27586b = Log.LOG_LEVEL_OFF;
                    }
                }
            }
        }
        return cVarB2;
    }

    public static Z1.c e(String str) {
        Z1.c cVarB = Z1.c.b(0);
        str.getClass();
        String str2 = Z1.c.f27582j;
        String str3 = Z1.c.f27581i;
        switch (str) {
            case "preferWrap":
                return Z1.c.c(str3);
            case "parent":
                return new Z1.c(Z1.c.f27583k);
            case "spread":
                return Z1.c.c(str2);
            case "wrap":
                return new Z1.c(str3);
            default:
                if (str.endsWith("%")) {
                    float f10 = Float.parseFloat(str.substring(0, str.indexOf(37))) / 100.0f;
                    Z1.c cVar = new Z1.c(Z1.c.l);
                    cVar.f27587c = f10;
                    cVar.f27591g = true;
                    cVar.f27586b = 0;
                    return cVar;
                }
                if (!str.contains(":")) {
                    return cVarB;
                }
                Z1.c cVar2 = new Z1.c(Z1.c.f27584m);
                cVar2.f27589e = str;
                cVar2.f27590f = str2;
                cVar2.f27591g = true;
                return cVar2;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:72:0x0115. Please report as an issue. */
    public static void f(int i10, G g10, String str, Y1.f fVar) throws Y1.g {
        ArrayList<String> arrayListO = fVar.O();
        Z1.a aVarB = g10.b(str);
        if (i10 == 0) {
            g10.d(0, str);
        } else {
            g10.d(1, str);
        }
        boolean z10 = g10.f27596b || i10 == 0;
        a2.h hVar = (a2.h) aVarB.f27539c;
        boolean z11 = false;
        boolean z12 = true;
        float fE = 0.0f;
        for (String str2 : arrayListO) {
            str2.getClass();
            switch (str2) {
                case "percent":
                    Y1.c cVarI = fVar.I(str2);
                    Y1.a aVar = cVarI instanceof Y1.a ? (Y1.a) cVarI : null;
                    if (aVar != null) {
                        if (aVar.f26592e.size() > 1) {
                            String strJ = aVar.J(0);
                            float fD = aVar.D(1);
                            strJ.getClass();
                            switch (strJ) {
                                case "end":
                                    z12 = !z10;
                                    fE = fD;
                                    break;
                                case "left":
                                    fE = fD;
                                    break;
                                case "right":
                                    fE = fD;
                                    z12 = false;
                                    break;
                                case "start":
                                    z12 = z10;
                                    fE = fD;
                                    break;
                                default:
                                    fE = fD;
                                    break;
                            }
                        }
                        z11 = true;
                        break;
                    } else {
                        fE = fVar.E(str2);
                    }
                    z11 = true;
                    z12 = true;
                    break;
                case "end":
                    fE = g10.f27595a.a(fVar.E(str2));
                    z12 = !z10;
                    break;
                case "left":
                    fE = g10.f27595a.a(fVar.E(str2));
                    z12 = true;
                    break;
                case "right":
                    fE = g10.f27595a.a(fVar.E(str2));
                    z12 = false;
                    break;
                case "start":
                    fE = g10.f27595a.a(fVar.E(str2));
                    z12 = z10;
                    break;
            }
        }
        if (z11) {
            if (z12) {
                hVar.f28736d = -1;
                hVar.f28737e = -1;
                hVar.f28738f = fE;
                return;
            } else {
                hVar.f28736d = -1;
                hVar.f28737e = -1;
                hVar.f28738f = 1.0f - fE;
                return;
            }
        }
        if (z12) {
            hVar.f28736d = hVar.f28733a.c(Float.valueOf(fE));
            hVar.f28737e = -1;
            hVar.f28738f = 0.0f;
        } else {
            Float fValueOf = Float.valueOf(fE);
            hVar.f28736d = -1;
            hVar.f28737e = hVar.f28733a.c(fValueOf);
            hVar.f28738f = 0.0f;
        }
    }

    public static void g(G g10, d dVar, String str, Y1.f fVar) throws Y1.g {
        Z1.a aVarB = g10.b(str);
        Z1.c cVar = aVarB.f27544e0;
        String str2 = Z1.c.f27581i;
        if (cVar == null) {
            aVarB.f27544e0 = new Z1.c(str2);
        }
        if (aVarB.f27546f0 == null) {
            aVarB.f27546f0 = new Z1.c(str2);
        }
        Iterator<String> it = fVar.O().iterator();
        while (it.hasNext()) {
            a(g10, fVar, aVarB, dVar, it.next());
        }
    }
}
