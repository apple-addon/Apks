package p519Z1;

import com.apple.android.music.utils.EnumC15503K;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p150H.C1787a;
import p174I3.C2202W;
import p420U1.C6553G;
import p479X1.C7589p;
import p499Y1.C7888a;
import p499Y1.C7890c;
import p499Y1.C7892e;
import p499Y1.C7893f;
import p499Y1.C7894g;
import p499Y1.C7895h;
import p541a2.C8381d;
import p541a2.C8385h;
import p541a2.C8386i;
import p541a2.C8387j;

/* JADX INFO: renamed from: Z1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8043b {

    /* JADX INFO: renamed from: Z1.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements b {

        /* JADX INFO: renamed from: a */
        public boolean f27960a;

        /* JADX INFO: renamed from: b */
        public String f27961b;

        /* JADX INFO: renamed from: c */
        public String f27962c;

        /* JADX INFO: renamed from: d */
        public float f27963d;

        /* JADX INFO: renamed from: e */
        public float f27964e;

        @Override // p519Z1.C8043b.b
        public final float value() {
            float f10 = this.f27963d;
            if (f10 >= this.f27964e) {
                this.f27960a = true;
            }
            if (!this.f27960a) {
                this.f27963d = f10 + 1.0f;
            }
            return this.f27963d;
        }
    }

    /* JADX INFO: renamed from: Z1.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        float value();
    }

    /* JADX INFO: renamed from: Z1.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements b {

        /* JADX INFO: renamed from: a */
        public float f27965a;

        /* JADX INFO: renamed from: b */
        public float f27966b;

        @Override // p519Z1.C8043b.b
        public final float value() {
            float f10 = this.f27966b + this.f27965a;
            this.f27966b = f10;
            return f10;
        }
    }

    /* JADX INFO: renamed from: Z1.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a */
        public HashMap<String, Integer> f27967a;

        /* JADX INFO: renamed from: b */
        public HashMap<String, b> f27968b;

        /* JADX INFO: renamed from: c */
        public HashMap<String, ArrayList<String>> f27969c;

        /* JADX INFO: renamed from: a */
        public final float m10588a(C7890c c7890c) {
            if (!(c7890c instanceof C7895h)) {
                if (c7890c instanceof C7892e) {
                    return ((C7892e) c7890c).mo10361g();
                }
                return 0.0f;
            }
            String strM10360f = ((C7895h) c7890c).m10360f();
            HashMap<String, b> map = this.f27968b;
            if (map.containsKey(strM10360f)) {
                return map.get(strM10360f).value();
            }
            HashMap<String, Integer> map2 = this.f27967a;
            if (map2.containsKey(strM10360f)) {
                return map2.get(strM10360f).floatValue();
            }
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m10581a(C6553G c6553g, C7893f c7893f, C8042a c8042a, d dVar, String str) throws C7894g {
        long j10;
        str.getClass();
        switch (str) {
            case "centerVertically":
                String strM10350K = c7893f.m10350K(str);
                C8042a c8042aM10596b = strM10350K.equals("parent") ? c6553g.m10596b(0) : c6553g.m10596b(strM10350K);
                c8042a.m10580p(c8042aM10596b);
                c8042a.m10569e(c8042aM10596b);
                return;
            case "center":
                String strM10350K2 = c7893f.m10350K(str);
                C8042a c8042aM10596b2 = strM10350K2.equals("parent") ? c6553g.m10596b(0) : c6553g.m10596b(strM10350K2);
                c8042a.m10579o(c8042aM10596b2);
                c8042a.m10573i(c8042aM10596b2);
                c8042a.m10580p(c8042aM10596b2);
                c8042a.m10569e(c8042aM10596b2);
                return;
            case "custom":
                C7890c c7890cM10348I = c7893f.m10348I(str);
                C7893f c7893f2 = c7890cM10348I instanceof C7893f ? (C7893f) c7890cM10348I : null;
                if (c7893f2 == null) {
                    return;
                }
                for (String str2 : c7893f2.m10353O()) {
                    C7890c c7890cM10343B = c7893f2.m10343B(str2);
                    if (c7890cM10343B instanceof C7892e) {
                        float fMo10361g = c7890cM10343B.mo10361g();
                        if (c8042a.f27942j0 == null) {
                            c8042a.f27942j0 = new HashMap<>();
                        }
                        c8042a.f27942j0.put(str2, Float.valueOf(fMo10361g));
                    } else if (c7890cM10343B instanceof C7895h) {
                        String strM10360f = c7890cM10343B.m10360f();
                        if (strM10360f.startsWith("#")) {
                            String strSubstring = strM10360f.substring(1);
                            if (strSubstring.length() == 6) {
                                strSubstring = "FF".concat(strSubstring);
                            }
                            j10 = Long.parseLong(strSubstring, 16);
                        } else {
                            j10 = -1;
                        }
                        if (j10 != -1) {
                            c8042a.f27940i0.put(str2, Integer.valueOf((int) j10));
                        }
                    }
                }
                return;
            case "rotationX":
                c8042a.f27958z = dVar.m10588a(c7893f.m10343B(str));
                return;
            case "rotationY":
                c8042a.f27897A = dVar.m10588a(c7893f.m10343B(str));
                return;
            case "rotationZ":
                c8042a.f27898B = dVar.m10588a(c7893f.m10343B(str));
                return;
            case "translationX":
                c8042a.f27899C = c6553g.f27986a.m3560a(dVar.m10588a(c7893f.m10343B(str)));
                return;
            case "translationY":
                c8042a.f27900D = c6553g.f27986a.m3560a(dVar.m10588a(c7893f.m10343B(str)));
                return;
            case "translationZ":
                c8042a.f27901E = c6553g.f27986a.m3560a(dVar.m10588a(c7893f.m10343B(str)));
                return;
            case "height":
                c8042a.f27934f0 = m10584d(c7893f, str, c6553g, c6553g.f27986a);
                return;
            case "motion":
                C7890c c7890cM10343B2 = c7893f.m10343B(str);
                if (c7890cM10343B2 instanceof C7893f) {
                    C7893f c7893f3 = (C7893f) c7890cM10343B2;
                    C7589p c7589p = new C7589p();
                    c7589p.f25830a = new int[10];
                    c7589p.f25831b = new int[10];
                    c7589p.f25832c = 0;
                    c7589p.f25833d = new int[10];
                    c7589p.f25834e = new float[10];
                    c7589p.f25835f = 0;
                    c7589p.f25836g = new int[5];
                    c7589p.f25837h = new String[5];
                    c7589p.f25838i = 0;
                    for (String str3 : c7893f3.m10353O()) {
                        str3.getClass();
                        switch (str3) {
                            case "stagger":
                                c7589p.m10090a(c7893f3.m10345E(str3), EnumC15503K.SMALLEST_WIDTH_TABLET);
                                continue;
                                break;
                            case "easing":
                                c7589p.m10092c(603, c7893f3.m10350K(str3));
                                continue;
                                break;
                            case "quantize":
                                C7890c c7890cM10343B3 = c7893f3.m10343B(str3);
                                if (c7890cM10343B3 instanceof C7888a) {
                                    C7888a c7888a = (C7888a) c7890cM10343B3;
                                    int size = c7888a.f26950e.size();
                                    if (size <= 0) {
                                        break;
                                    } else {
                                        c7589p.m10091b(610, c7888a.m10346F(0));
                                        if (size <= 1) {
                                            break;
                                        } else {
                                            c7589p.m10092c(611, c7888a.m10349J(1));
                                            if (size > 2) {
                                                c7589p.m10090a(c7888a.m10344D(2), 602);
                                            }
                                        }
                                    }
                                } else {
                                    C7890c c7890cM10343B4 = c7893f3.m10343B(str3);
                                    if (c7890cM10343B4 == null) {
                                        StringBuilder sbM3022h = C1787a.m3022h("no int found for key <", str3, ">, found [");
                                        sbM3022h.append(c7890cM10343B4.m10363q());
                                        sbM3022h.append("] : ");
                                        sbM3022h.append(c7890cM10343B4);
                                        throw new C7894g(sbM3022h.toString(), c7893f3);
                                    }
                                    c7589p.m10091b(610, c7890cM10343B4.mo10362n());
                                }
                                break;
                            case "pathArc":
                                String strM10350K3 = c7893f3.m10350K(str3);
                                String[] strArr = {"none", "startVertical", "startHorizontal", "flip", "below", "above"};
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= 6) {
                                        i10 = -1;
                                    } else if (!strArr[i10].equals(strM10350K3)) {
                                        i10++;
                                    }
                                }
                                if (i10 == -1) {
                                    System.err.println("0 pathArc = '" + strM10350K3 + "'");
                                    break;
                                } else {
                                    c7589p.m10091b(607, i10);
                                    break;
                                }
                                break;
                            case "relativeTo":
                                c7589p.m10092c(605, c7893f3.m10350K(str3));
                                break;
                        }
                    }
                    c8042a.getClass();
                    return;
                }
                return;
            case "pivotX":
                c8042a.f27956x = dVar.m10588a(c7893f.m10343B(str));
                return;
            case "pivotY":
                c8042a.f27957y = dVar.m10588a(c7893f.m10343B(str));
                return;
            case "scaleX":
                c8042a.f27903G = dVar.m10588a(c7893f.m10343B(str));
                return;
            case "scaleY":
                c8042a.f27904H = dVar.m10588a(c7893f.m10343B(str));
                return;
            case "hRtlBias":
                float fM10588a = dVar.m10588a(c7893f.m10343B(str));
                if (!c6553g.f27987b) {
                    fM10588a = 1.0f - fM10588a;
                }
                c8042a.f27937h = fM10588a;
                return;
            case "vWeight":
                c8042a.f27935g = dVar.m10588a(c7893f.m10343B(str));
                return;
            case "alpha":
                c8042a.f27902F = dVar.m10588a(c7893f.m10343B(str));
                return;
            case "hBias":
                c8042a.f27937h = dVar.m10588a(c7893f.m10343B(str));
                return;
            case "vBias":
                c8042a.f27939i = dVar.m10588a(c7893f.m10343B(str));
                return;
            case "width":
                c8042a.f27932e0 = m10584d(c7893f, str, c6553g, c6553g.f27986a);
                return;
            case "hWeight":
                c8042a.f27933f = dVar.m10588a(c7893f.m10343B(str));
                return;
            case "centerHorizontally":
                String strM10350K4 = c7893f.m10350K(str);
                C8042a c8042aM10596b3 = strM10350K4.equals("parent") ? c6553g.m10596b(0) : c6553g.m10596b(strM10350K4);
                c8042a.m10579o(c8042aM10596b3);
                c8042a.m10573i(c8042aM10596b3);
                return;
            case "visibility":
                String strM10350K5 = c7893f.m10350K(str);
                strM10350K5.getClass();
                switch (strM10350K5) {
                    case "invisible":
                        c8042a.f27905I = 4;
                        c8042a.f27902F = 0.0f;
                        return;
                    case "gone":
                        c8042a.f27905I = 8;
                        return;
                    case "visible":
                        c8042a.f27905I = 0;
                        return;
                    default:
                        return;
                }
            default:
                m10583c(c6553g, c7893f, c8042a, dVar, str);
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX INFO: renamed from: b */
    public static void m10582b(int i10, C6553G c6553g, d dVar, C7888a c7888a) throws C7894g {
        String strM10360f;
        C8381d c8381d = i10 == 0 ? (C8386i) c6553g.m10598e(C8047f.d.HORIZONTAL_CHAIN) : (C8387j) c6553g.m10598e(C8047f.d.VERTICAL_CHAIN);
        C7890c c7890cM10342A = c7888a.m10342A(1);
        if (c7890cM10342A instanceof C7888a) {
            C7888a c7888a2 = (C7888a) c7890cM10342A;
            if (c7888a2.f26950e.size() < 1) {
                return;
            }
            for (int i11 = 0; i11 < c7888a2.f26950e.size(); i11++) {
                c8381d.m10592q(c7888a2.m10349J(i11));
            }
            if (c7888a.f26950e.size() > 2) {
                C7890c c7890cM10342A2 = c7888a.m10342A(2);
                if (c7890cM10342A2 instanceof C7893f) {
                    C7893f c7893f = (C7893f) c7890cM10342A2;
                    for (String str : c7893f.m10353O()) {
                        str.getClass();
                        if (str.equals(TtmlNode.TAG_STYLE)) {
                            C7890c c7890cM10343B = c7893f.m10343B(str);
                            if (c7890cM10343B instanceof C7888a) {
                                C7888a c7888a3 = (C7888a) c7890cM10343B;
                                if (c7888a3.f26950e.size() > 1) {
                                    strM10360f = c7888a3.m10349J(0);
                                    c8381d.f29094n0 = c7888a3.m10344D(1);
                                } else {
                                    strM10360f = c7890cM10343B.m10360f();
                                }
                            } else {
                                strM10360f = c7890cM10343B.m10360f();
                            }
                            strM10360f.getClass();
                            if (strM10360f.equals("packed")) {
                                c8381d.f29100t0 = C8047f.a.PACKED;
                            } else if (strM10360f.equals("spread_inside")) {
                                c8381d.f29100t0 = C8047f.a.SPREAD_INSIDE;
                            } else {
                                c8381d.f29100t0 = C8047f.a.SPREAD;
                            }
                        } else {
                            m10583c(c6553g, c7893f, c8381d, dVar, str);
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
    /* JADX INFO: renamed from: c */
    public static void m10583c(C6553G c6553g, C7893f c7893f, C8042a c8042a, d dVar, String str) throws C7894g {
        boolean z10;
        C8042a c8042aM10596b;
        ?? r10;
        char c10;
        boolean z11;
        boolean z12;
        byte b10;
        boolean z13;
        boolean z14 = c6553g.f27987b;
        C7890c c7890cM10348I = c7893f.m10348I(str);
        C7888a c7888a = c7890cM10348I instanceof C7888a ? (C7888a) c7890cM10348I : null;
        if (c7888a == null || c7888a.f26950e.size() <= 1) {
            String strM10351M = c7893f.m10351M(str);
            if (strM10351M != null) {
                if (strM10351M.equals("parent")) {
                    z10 = false;
                    c8042aM10596b = c6553g.m10596b(0);
                } else {
                    z10 = false;
                    c8042aM10596b = c6553g.m10596b(strM10351M);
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
                        c6553g.m10595a(c8042a.f27923a);
                        c6553g.m10595a(c8042aM10596b.f27923a);
                        c8042a.f27930d0 = C8047f.b.BASELINE_TO_BASELINE;
                        c8042a.f27920X = c8042aM10596b;
                        break;
                    case 1:
                        c8042a.m10569e(c8042aM10596b);
                        break;
                    case 2:
                        if (!z14) {
                            c8042a.f27930d0 = C8047f.b.LEFT_TO_LEFT;
                            c8042a.f27906J = c8042aM10596b;
                        } else {
                            c8042a.f27930d0 = C8047f.b.RIGHT_TO_RIGHT;
                            c8042a.f27909M = c8042aM10596b;
                        }
                        break;
                    case 3:
                        c8042a.m10580p(c8042aM10596b);
                        break;
                    case 4:
                        if (!z14) {
                            c8042a.f27930d0 = C8047f.b.RIGHT_TO_RIGHT;
                            c8042a.f27909M = c8042aM10596b;
                        } else {
                            c8042a.f27930d0 = C8047f.b.LEFT_TO_LEFT;
                            c8042a.f27906J = c8042aM10596b;
                        }
                        break;
                }
            }
            return;
        }
        String strM10349J = c7888a.m10349J(0);
        C7890c c7890cM10347H = c7888a.m10347H(1);
        String strM10360f = c7890cM10347H instanceof C7895h ? c7890cM10347H.m10360f() : null;
        float fM3560a = c7888a.f26950e.size() > 2 ? c6553g.f27986a.m3560a(dVar.m10588a(c7888a.m10347H(2))) : 0.0f;
        float fM3560a2 = c7888a.f26950e.size() > 3 ? c6553g.f27986a.m3560a(dVar.m10588a(c7888a.m10347H(3))) : 0.0f;
        C8042a c8042aM10596b2 = strM10349J.equals("parent") ? c6553g.m10596b(0) : c6553g.m10596b(strM10349J);
        str.getClass();
        switch (str) {
            case "baseline":
                c10 = 2;
                strM10360f.getClass();
                switch (strM10360f) {
                    case "baseline":
                        c6553g.m10595a(c8042a.f27923a);
                        c6553g.m10595a(c8042aM10596b2.f27923a);
                        c8042a.f27930d0 = C8047f.b.BASELINE_TO_BASELINE;
                        c8042a.f27920X = c8042aM10596b2;
                        break;
                    case "bottom":
                        c6553g.m10595a(c8042a.f27923a);
                        c8042a.f27930d0 = C8047f.b.BASELINE_TO_BOTTOM;
                        c8042a.f27922Z = c8042aM10596b2;
                        break;
                    case "top":
                        c6553g.m10595a(c8042a.f27923a);
                        c8042a.f27930d0 = C8047f.b.BASELINE_TO_TOP;
                        c8042a.f27921Y = c8042aM10596b2;
                        break;
                }
                z12 = false;
                z11 = true;
                break;
            case "circular":
                float fM10588a = dVar.m10588a(c7888a.m10342A(1));
                c10 = 2;
                float fM3560a3 = c7888a.f26950e.size() > 2 ? c6553g.f27986a.m3560a(dVar.m10588a(c7888a.m10347H(2))) : 0.0f;
                c8042a.f27924a0 = c8042a.m10574j(c8042aM10596b2);
                c8042a.f27926b0 = fM10588a;
                c8042a.f27928c0 = fM3560a3;
                c8042a.f27930d0 = C8047f.b.CIRCULAR_CONSTRAINT;
                z12 = false;
                z11 = true;
                break;
            case "bottom":
                strM10360f.getClass();
                switch (strM10360f) {
                    case "baseline":
                        c6553g.m10595a(c8042aM10596b2.f27923a);
                        c8042a.f27930d0 = C8047f.b.BOTTOM_TO_BASELINE;
                        c8042a.f27919W = c8042aM10596b2;
                        break;
                    case "bottom":
                        c8042a.m10569e(c8042aM10596b2);
                        break;
                    case "top":
                        c8042a.f27930d0 = C8047f.b.BOTTOM_TO_TOP;
                        c8042a.f27917U = c8042aM10596b2;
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
                strM10360f.getClass();
                switch (strM10360f) {
                    case "baseline":
                        c6553g.m10595a(c8042aM10596b2.f27923a);
                        c8042a.f27930d0 = C8047f.b.TOP_TO_BASELINE;
                        c8042a.f27916T = c8042aM10596b2;
                        break;
                    case "bottom":
                        c8042a.f27930d0 = C8047f.b.TOP_TO_BOTTOM;
                        c8042a.f27915S = c8042aM10596b2;
                        break;
                    case "top":
                        c8042a.m10580p(c8042aM10596b2);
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
            strM10360f.getClass();
            switch (strM10360f.hashCode()) {
                case 100571:
                    if (!strM10360f.equals(TtmlNode.END)) {
                        b10 = -1;
                    } else {
                        b10 = 0;
                    }
                    break;
                case 108511772:
                    if (!strM10360f.equals(TtmlNode.RIGHT)) {
                        b10 = -1;
                    } else {
                        b10 = 1;
                    }
                    break;
                case 109757538:
                    if (!strM10360f.equals(TtmlNode.START)) {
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
                    c8042a.f27930d0 = C8047f.b.LEFT_TO_LEFT;
                    c8042a.f27906J = c8042aM10596b2;
                } else {
                    c8042a.f27930d0 = C8047f.b.LEFT_TO_RIGHT;
                    c8042a.f27907K = c8042aM10596b2;
                }
            } else if (z13) {
                c8042a.f27930d0 = C8047f.b.RIGHT_TO_LEFT;
                c8042a.f27908L = c8042aM10596b2;
            } else {
                c8042a.f27930d0 = C8047f.b.RIGHT_TO_RIGHT;
                c8042a.f27909M = c8042aM10596b2;
            }
        }
        c8042a.mo10576l(Float.valueOf(fM3560a)).m10578n(Float.valueOf(fM3560a2));
    }

    /* JADX INFO: renamed from: d */
    public static C8044c m10584d(C7893f c7893f, String str, C6553G c6553g, C2202W c2202w) throws C7894g {
        C7890c c7890cM10343B = c7893f.m10343B(str);
        C8044c c8044cM10589b = C8044c.m10589b(0);
        if (c7890cM10343B instanceof C7895h) {
            return m10585e(c7890cM10343B.m10360f());
        }
        if (c7890cM10343B instanceof C7892e) {
            return C8044c.m10589b(c6553g.mo8847c(Float.valueOf(c2202w.m3560a(c7893f.m10345E(str)))));
        }
        if (c7890cM10343B instanceof C7893f) {
            C7893f c7893f2 = (C7893f) c7890cM10343B;
            String strM10351M = c7893f2.m10351M("value");
            if (strM10351M != null) {
                c8044cM10589b = m10585e(strM10351M);
            }
            C7890c c7890cM10348I = c7893f2.m10348I("min");
            if (c7890cM10348I != null) {
                if (c7890cM10348I instanceof C7892e) {
                    int iMo8847c = c6553g.mo8847c(Float.valueOf(c2202w.m3560a(((C7892e) c7890cM10348I).mo10361g())));
                    if (iMo8847c >= 0) {
                        c8044cM10589b.f27976a = iMo8847c;
                    }
                } else if (c7890cM10348I instanceof C7895h) {
                    c8044cM10589b.f27976a = -2;
                }
            }
            C7890c c7890cM10348I2 = c7893f2.m10348I("max");
            if (c7890cM10348I2 != null) {
                if (c7890cM10348I2 instanceof C7892e) {
                    int iMo8847c2 = c6553g.mo8847c(Float.valueOf(c2202w.m3560a(((C7892e) c7890cM10348I2).mo10361g())));
                    if (c8044cM10589b.f27977b >= 0) {
                        c8044cM10589b.f27977b = iMo8847c2;
                        return c8044cM10589b;
                    }
                } else if (c7890cM10348I2 instanceof C7895h) {
                    String str2 = C8044c.f27971i;
                    if (c8044cM10589b.f27982g) {
                        c8044cM10589b.f27981f = str2;
                        c8044cM10589b.f27977b = Log.LOG_LEVEL_OFF;
                    }
                }
            }
        }
        return c8044cM10589b;
    }

    /* JADX INFO: renamed from: e */
    public static C8044c m10585e(String str) {
        C8044c c8044cM10589b = C8044c.m10589b(0);
        str.getClass();
        String str2 = C8044c.f27972j;
        String str3 = C8044c.f27971i;
        switch (str) {
            case "preferWrap":
                return C8044c.m10590c(str3);
            case "parent":
                return new C8044c(C8044c.f27973k);
            case "spread":
                return C8044c.m10590c(str2);
            case "wrap":
                return new C8044c(str3);
            default:
                if (str.endsWith("%")) {
                    float f10 = Float.parseFloat(str.substring(0, str.indexOf(37))) / 100.0f;
                    C8044c c8044c = new C8044c(C8044c.f27974l);
                    c8044c.f27978c = f10;
                    c8044c.f27982g = true;
                    c8044c.f27977b = 0;
                    return c8044c;
                }
                if (!str.contains(":")) {
                    return c8044cM10589b;
                }
                C8044c c8044c2 = new C8044c(C8044c.f27975m);
                c8044c2.f27980e = str;
                c8044c2.f27981f = str2;
                c8044c2.f27982g = true;
                return c8044c2;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:72:0x0115. Please report as an issue. */
    /* JADX INFO: renamed from: f */
    public static void m10586f(int i10, C6553G c6553g, String str, C7893f c7893f) throws C7894g {
        ArrayList<String> arrayListM10353O = c7893f.m10353O();
        C8042a c8042aM10596b = c6553g.m10596b(str);
        if (i10 == 0) {
            c6553g.m10597d(0, str);
        } else {
            c6553g.m10597d(1, str);
        }
        boolean z10 = c6553g.f27987b || i10 == 0;
        C8385h c8385h = (C8385h) c8042aM10596b.f27927c;
        boolean z11 = false;
        boolean z12 = true;
        float fM10345E = 0.0f;
        for (String str2 : arrayListM10353O) {
            str2.getClass();
            switch (str2) {
                case "percent":
                    C7890c c7890cM10348I = c7893f.m10348I(str2);
                    C7888a c7888a = c7890cM10348I instanceof C7888a ? (C7888a) c7890cM10348I : null;
                    if (c7888a != null) {
                        if (c7888a.f26950e.size() > 1) {
                            String strM10349J = c7888a.m10349J(0);
                            float fM10344D = c7888a.m10344D(1);
                            strM10349J.getClass();
                            switch (strM10349J) {
                                case "end":
                                    z12 = !z10;
                                    fM10345E = fM10344D;
                                    break;
                                case "left":
                                    fM10345E = fM10344D;
                                    break;
                                case "right":
                                    fM10345E = fM10344D;
                                    z12 = false;
                                    break;
                                case "start":
                                    z12 = z10;
                                    fM10345E = fM10344D;
                                    break;
                                default:
                                    fM10345E = fM10344D;
                                    break;
                            }
                        }
                        z11 = true;
                        break;
                    } else {
                        fM10345E = c7893f.m10345E(str2);
                    }
                    z11 = true;
                    z12 = true;
                    break;
                case "end":
                    fM10345E = c6553g.f27986a.m3560a(c7893f.m10345E(str2));
                    z12 = !z10;
                    break;
                case "left":
                    fM10345E = c6553g.f27986a.m3560a(c7893f.m10345E(str2));
                    z12 = true;
                    break;
                case "right":
                    fM10345E = c6553g.f27986a.m3560a(c7893f.m10345E(str2));
                    z12 = false;
                    break;
                case "start":
                    fM10345E = c6553g.f27986a.m3560a(c7893f.m10345E(str2));
                    z12 = z10;
                    break;
            }
        }
        if (z11) {
            if (z12) {
                c8385h.f29144d = -1;
                c8385h.f29145e = -1;
                c8385h.f29146f = fM10345E;
                return;
            } else {
                c8385h.f29144d = -1;
                c8385h.f29145e = -1;
                c8385h.f29146f = 1.0f - fM10345E;
                return;
            }
        }
        if (z12) {
            c8385h.f29144d = c8385h.f29141a.mo8847c(Float.valueOf(fM10345E));
            c8385h.f29145e = -1;
            c8385h.f29146f = 0.0f;
        } else {
            Float fValueOf = Float.valueOf(fM10345E);
            c8385h.f29144d = -1;
            c8385h.f29145e = c8385h.f29141a.mo8847c(fValueOf);
            c8385h.f29146f = 0.0f;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m10587g(C6553G c6553g, d dVar, String str, C7893f c7893f) throws C7894g {
        C8042a c8042aM10596b = c6553g.m10596b(str);
        C8044c c8044c = c8042aM10596b.f27932e0;
        String str2 = C8044c.f27971i;
        if (c8044c == null) {
            c8042aM10596b.f27932e0 = new C8044c(str2);
        }
        if (c8042aM10596b.f27934f0 == null) {
            c8042aM10596b.f27934f0 = new C8044c(str2);
        }
        Iterator<String> it = c7893f.m10353O().iterator();
        while (it.hasNext()) {
            m10581a(c6553g, c7893f, c8042aM10596b, dVar, it.next());
        }
    }
}
