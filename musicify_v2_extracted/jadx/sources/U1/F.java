package U1;

import Ei.k0;
import F.C1100h;
import Gj.C1149a;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p252m1.C5435b;
import p252m1.Z;
import p252m1.y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F implements p070d2.b.InterfaceC0658b, u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C f21760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p048c2.f f21761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Z, y0> f21762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f21763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f21764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G f21765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f21766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f21767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f21768i;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21769a;

        static {
            int[] iArr = new int[c2.e.b.values().length];
            try {
                iArr[c2.e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c2.e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c2.e.b.MATCH_CONSTRAINT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c2.e.b.MATCH_PARENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f21769a = iArr;
        }
    }

    public F(O1.c cVar) {
        p048c2.f fVar = new p048c2.f(0, 0);
        fVar.f36557v0 = new ArrayList<>();
        fVar.f36490w0 = new p070d2.b(fVar);
        fVar.f36491x0 = new p070d2.e(fVar);
        fVar.f36493z0 = null;
        fVar.f36473A0 = false;
        fVar.f36474B0 = new V1.d();
        fVar.f36477E0 = 0;
        fVar.f36478F0 = 0;
        fVar.f36479G0 = new p048c2.c[4];
        fVar.f36480H0 = new p048c2.c[4];
        fVar.f36481I0 = BR.isSwipingActionSupported;
        fVar.f36482J0 = false;
        fVar.f36483K0 = false;
        fVar.f36484L0 = null;
        fVar.f36485M0 = null;
        fVar.f36486N0 = null;
        fVar.f36487O0 = null;
        fVar.f36488P0 = new HashSet<>();
        fVar.f36489Q0 = new d2.b.a();
        fVar.f36493z0 = this;
        fVar.f36491x0.f56531f = this;
        this.f21761b = fVar;
        this.f21762c = new LinkedHashMap();
        this.f21763d = new LinkedHashMap();
        this.f21764e = new LinkedHashMap();
        this.f21765f = new G(cVar);
        this.f21766g = new int[2];
        this.f21767h = new int[2];
        this.f21768i = Float.NaN;
    }

    public static void d(c2.e.b bVar, int i10, int i11, int i12, boolean z10, boolean z11, int i13, int[] iArr) {
        int i14 = a.f21769a[bVar.ordinal()];
        if (i14 == 1) {
            iArr[0] = i10;
            iArr[1] = i10;
            return;
        }
        if (i14 == 2) {
            iArr[0] = 0;
            iArr[1] = i13;
            return;
        }
        if (i14 == 3) {
            boolean z12 = z11 || ((i12 == 1 || i12 == 2) && (i12 == 2 || i11 != 1 || z10));
            iArr[0] = z12 ? i10 : 0;
            if (!z12) {
                i10 = i13;
            }
            iArr[1] = i10;
            return;
        }
        if (i14 == 4) {
            iArr[0] = i13;
            iArr[1] = i13;
        } else {
            throw new IllegalStateException((bVar + " is not supported").toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:43:0x0102  */
    /* JADX WARN: Code duplicated, block: B:44:0x0105  */
    /* JADX WARN: Code duplicated, block: B:47:0x0113  */
    /* JADX WARN: Code duplicated, block: B:48:0x0121  */
    /* JADX WARN: Code duplicated, block: B:50:0x0124  */
    /* JADX WARN: Code duplicated, block: B:51:0x0132  */
    /* JADX WARN: Code duplicated, block: B:53:0x0135  */
    /* JADX WARN: Code duplicated, block: B:76:0x019a  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p070d2.b.InterfaceC0658b
    public final void b(p048c2.e eVar, d2.b.a aVar) {
        int i10;
        int i11;
        Integer numValueOf;
        int i12;
        Integer numValueOf2;
        Integer num;
        int iIntValue;
        int i13;
        int i14;
        Integer numValueOf3;
        int i15;
        Integer numValueOf4;
        Integer num2;
        int iIntValue2;
        boolean z10;
        boolean z11;
        int iH;
        char c10;
        Object obj;
        String str = eVar.f36447k;
        LinkedHashMap linkedHashMap = this.f21763d;
        Integer[] numArr = (Integer[]) linkedHashMap.get(str);
        c2.e.b bVar = aVar.f56515a;
        int i16 = aVar.f56517c;
        int i17 = eVar.f36462s;
        int i18 = aVar.f56524j;
        boolean z12 = true;
        if ((numArr != null ? numArr[1].intValue() : 0) != eVar.p()) {
            z12 = false;
        }
        boolean zF = eVar.F();
        G g10 = this.f21765f;
        d(bVar, i16, i17, i18, z12, zF, O1.a.h(g10.l), this.f21766g);
        d(aVar.f56516b, aVar.f56518d, eVar.f36464t, aVar.f56524j, (numArr != null ? numArr[0].intValue() : 0) == eVar.v(), eVar.G(), O1.a.g(g10.l), this.f21767h);
        int[] iArr = this.f21766g;
        int i19 = iArr[0];
        int i20 = iArr[1];
        int[] iArr2 = this.f21767h;
        long jA = O1.b.a(i19, i20, iArr2[0], iArr2[1]);
        int i21 = aVar.f56524j;
        if (i21 == 1 || i21 == 2) {
            long jC = c(eVar, jA);
            eVar.f36439g = false;
            i10 = (int) (jC >> 32);
            Integer numValueOf5 = Integer.valueOf(i10);
            i11 = eVar.f36468v;
            numValueOf = Integer.valueOf(i11);
            if (i11 <= 0) {
                numValueOf = null;
            }
            i12 = eVar.w;
            numValueOf2 = Integer.valueOf(i12);
            if (i12 > 0) {
                num = numValueOf2;
            } else {
                num = null;
            }
            iIntValue = ((Number) p425ui.j.l(numValueOf5, numValueOf, num)).intValue();
            i13 = (int) (jC & 4294967295L);
            Integer numValueOf6 = Integer.valueOf(i13);
            i14 = eVar.f36470y;
            numValueOf3 = Integer.valueOf(i14);
            if (i14 <= 0) {
                numValueOf3 = null;
            }
            i15 = eVar.f36471z;
            numValueOf4 = Integer.valueOf(i15);
            if (i15 > 0) {
                num2 = numValueOf4;
            } else {
                num2 = null;
            }
            iIntValue2 = ((Number) p425ui.j.l(numValueOf6, numValueOf3, num2)).intValue();
            if (iIntValue != i10) {
                jA = O1.b.a(iIntValue, iIntValue, O1.a.i(jA), O1.a.g(jA));
                z10 = true;
            } else {
                z10 = false;
            }
            if (iIntValue2 != i13) {
                jA = O1.b.a(O1.a.j(jA), O1.a.h(jA), iIntValue2, iIntValue2);
                z11 = true;
            } else {
                z11 = z10;
            }
            if (z11) {
                c(eVar, jA);
                eVar.f36439g = false;
            }
        } else {
            c2.e.b bVar2 = aVar.f56515a;
            c2.e.b bVar3 = c2.e.b.MATCH_CONSTRAINT;
            if (bVar2 != bVar3 || eVar.f36462s != 0 || aVar.f56516b != bVar3 || eVar.f36464t != 0) {
                long jC2 = c(eVar, jA);
                eVar.f36439g = false;
                i10 = (int) (jC2 >> 32);
                Integer numValueOf7 = Integer.valueOf(i10);
                i11 = eVar.f36468v;
                numValueOf = Integer.valueOf(i11);
                if (i11 <= 0) {
                    numValueOf = null;
                }
                i12 = eVar.w;
                numValueOf2 = Integer.valueOf(i12);
                if (i12 > 0) {
                    num = numValueOf2;
                } else {
                    num = null;
                }
                iIntValue = ((Number) p425ui.j.l(numValueOf7, numValueOf, num)).intValue();
                i13 = (int) (jC2 & 4294967295L);
                Integer numValueOf8 = Integer.valueOf(i13);
                i14 = eVar.f36470y;
                numValueOf3 = Integer.valueOf(i14);
                if (i14 <= 0) {
                    numValueOf3 = null;
                }
                i15 = eVar.f36471z;
                numValueOf4 = Integer.valueOf(i15);
                if (i15 > 0) {
                    num2 = numValueOf4;
                } else {
                    num2 = null;
                }
                iIntValue2 = ((Number) p425ui.j.l(numValueOf8, numValueOf3, num2)).intValue();
                if (iIntValue != i10) {
                    jA = O1.b.a(iIntValue, iIntValue, O1.a.i(jA), O1.a.g(jA));
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (iIntValue2 != i13) {
                    jA = O1.b.a(O1.a.j(jA), O1.a.h(jA), iIntValue2, iIntValue2);
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (z11) {
                    c(eVar, jA);
                    eVar.f36439g = false;
                }
            }
        }
        y0 y0Var = this.f21762c.get(eVar.f36444i0);
        aVar.f56519e = y0Var != null ? y0Var.f65019a : eVar.v();
        aVar.f56520f = y0Var != null ? y0Var.f65020b : eVar.p();
        if (y0Var != null) {
            boolean z13 = g10.f27604j;
            ArrayList<p048c2.e> arrayList = g10.f27603i;
            if (z13) {
                arrayList.clear();
                Iterator<Object> it = g10.f27602h.iterator();
                while (it.hasNext()) {
                    p048c2.e eVarB = g10.f27597c.get(it.next()).b();
                    if (eVarB != null) {
                        arrayList.add(eVarB);
                    }
                }
                g10.f27604j = false;
            }
            if (arrayList.contains(eVar)) {
                iH = y0Var.h(C5435b.f64951a);
            } else {
                iH = Integer.MIN_VALUE;
            }
        } else {
            iH = Integer.MIN_VALUE;
        }
        aVar.f56522h = iH != Integer.MIN_VALUE;
        aVar.f56521g = iH;
        Object obj2 = linkedHashMap.get(str);
        if (obj2 == null) {
            c10 = 0;
            Integer[] numArr2 = {0, 0, Integer.MIN_VALUE};
            linkedHashMap.put(str, numArr2);
            obj = numArr2;
        } else {
            c10 = 0;
            obj = obj2;
        }
        Integer[] numArr3 = (Integer[]) obj;
        numArr3[c10] = Integer.valueOf(aVar.f56519e);
        numArr3[1] = Integer.valueOf(aVar.f56520f);
        numArr3[2] = Integer.valueOf(aVar.f56521g);
        aVar.f56523i = (aVar.f56519e == aVar.f56517c && aVar.f56520f == aVar.f56518d) ? c10 : 1;
    }

    public final long c(p048c2.e eVar, long j10) {
        int i10;
        Object obj = eVar.f36444i0;
        int i11 = 0;
        if (!(eVar instanceof p048c2.m)) {
            if (!(obj instanceof Z)) {
                return C1100h.a(0, 0);
            }
            y0 y0VarZ = ((Z) obj).z(j10);
            this.f21762c.put((Z) obj, y0VarZ);
            return C1100h.a(y0VarZ.f65019a, y0VarZ.f65020b);
        }
        if (O1.a.f(j10)) {
            i10 = 1073741824;
        } else {
            i10 = O1.a.d(j10) ? Integer.MIN_VALUE : 0;
        }
        if (O1.a.e(j10)) {
            i11 = 1073741824;
        } else if (O1.a.c(j10)) {
            i11 = Integer.MIN_VALUE;
        }
        p048c2.m mVar = (p048c2.m) eVar;
        mVar.a0(i10, O1.a.h(j10), i11, O1.a.g(j10));
        return C1100h.a(mVar.f36550E0, mVar.f36551F0);
    }

    public final void e(y0.a aVar, List<? extends Z> list, Map<Z, y0> map) {
        p048c2.e eVar;
        y0 y0Var;
        y0.a aVar2;
        this.f21762c = map;
        LinkedHashMap linkedHashMap = this.f21764e;
        boolean zIsEmpty = linkedHashMap.isEmpty();
        p048c2.f fVar = this.f21761b;
        if (zIsEmpty) {
            ArrayList<p048c2.e> arrayList = fVar.f36557v0;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                p048c2.e eVar2 = arrayList.get(i10);
                Object obj = eVar2.f36444i0;
                if (obj instanceof Z) {
                    Z1.g gVar = eVar2.f36445j;
                    p048c2.e eVar3 = gVar.f27605a;
                    if (eVar3 != null) {
                        gVar.f27606b = eVar3.w();
                        gVar.f27607c = eVar3.x();
                        gVar.f27608d = eVar3.w() + eVar3.f36424X;
                        gVar.f27609e = eVar3.x() + eVar3.f36425Y;
                        gVar.c(eVar3.f36445j);
                    }
                    linkedHashMap.put(C1149a.n((Z) obj), new Z1.g(gVar));
                }
            }
        }
        int size2 = list.size();
        int i11 = 0;
        while (i11 < size2) {
            Z z10 = list.get(i11);
            Z1.g gVar2 = (Z1.g) linkedHashMap.get(C1149a.n(z10));
            if (gVar2 == null || (y0Var = this.f21762c.get(z10)) == null || gVar2.f27620q == 8) {
                aVar2 = aVar;
            } else if (Float.isNaN(gVar2.f27612h) && Float.isNaN(gVar2.f27613i) && Float.isNaN(gVar2.f27614j) && Float.isNaN(gVar2.f27615k) && Float.isNaN(gVar2.l) && Float.isNaN(gVar2.f27616m) && Float.isNaN(gVar2.f27617n) && Float.isNaN(gVar2.f27618o) && Float.isNaN(gVar2.f27619p)) {
                int i12 = (int) 0;
                y0.a.j(aVar, y0Var, (((long) (gVar2.f27607c - i12)) & 4294967295L) | (((long) (gVar2.f27606b - i12)) << 32));
                aVar2 = aVar;
            } else {
                k kVar = new k(gVar2);
                int i13 = (int) 0;
                int i14 = gVar2.f27606b - i13;
                int i15 = gVar2.f27607c - i13;
                aVar2 = aVar;
                aVar2.o(y0Var, i14, i15, Float.isNaN(gVar2.f27616m) ? 0.0f : gVar2.f27616m, kVar);
            }
            i11++;
            aVar = aVar2;
        }
        if (B.BOUNDS == null) {
            StringBuilder sbC = G3.f.c("{   root: {interpolated: { left:  0,  top:  0,");
            sbC.append("  right:   " + fVar.v() + " ,");
            sbC.append("  bottom:  " + fVar.p() + " ,");
            sbC.append(" } }");
            for (p048c2.e eVar4 : fVar.f36557v0) {
                Object obj2 = eVar4.f36444i0;
                if (obj2 instanceof Z) {
                    if (eVar4.f36447k == null) {
                        Z z11 = (Z) obj2;
                        Object objA = p252m1.D.a(z11);
                        if (objA == null) {
                            objA = k0.h(z11);
                        }
                        eVar4.f36447k = objA != null ? objA.toString() : null;
                    }
                    Z1.g gVar3 = (Z1.g) linkedHashMap.get(C1149a.n((Z) obj2));
                    Z1.g gVar4 = (gVar3 == null || (eVar = gVar3.f27605a) == null) ? null : eVar.f36445j;
                    if (gVar4 != null) {
                        sbC.append(" " + eVar4.f36447k + ": {");
                        sbC.append(" interpolated : ");
                        sbC.append("{\n");
                        Z1.g.b(gVar4.f27606b, TtmlNode.LEFT, sbC);
                        Z1.g.b(gVar4.f27607c, "top", sbC);
                        Z1.g.b(gVar4.f27608d, TtmlNode.RIGHT, sbC);
                        Z1.g.b(gVar4.f27609e, "bottom", sbC);
                        Z1.g.a(gVar4.f27610f, "pivotX", sbC);
                        Z1.g.a(gVar4.f27611g, "pivotY", sbC);
                        Z1.g.a(gVar4.f27612h, "rotationX", sbC);
                        Z1.g.a(gVar4.f27613i, "rotationY", sbC);
                        Z1.g.a(gVar4.f27614j, "rotationZ", sbC);
                        Z1.g.a(gVar4.f27615k, "translationX", sbC);
                        Z1.g.a(gVar4.l, "translationY", sbC);
                        Z1.g.a(gVar4.f27616m, "translationZ", sbC);
                        Z1.g.a(gVar4.f27617n, "scaleX", sbC);
                        Z1.g.a(gVar4.f27618o, "scaleY", sbC);
                        Z1.g.a(gVar4.f27619p, "alpha", sbC);
                        Z1.g.b(gVar4.f27620q, "visibility", sbC);
                        Z1.g.a(Float.NaN, "interpolatedPos", sbC);
                        p048c2.e eVar5 = gVar4.f27605a;
                        if (eVar5 != null) {
                            for (c2.d.a aVar3 : c2.d.a.values()) {
                                p048c2.d dVarN = eVar5.n(aVar3);
                                if (dVarN != null && dVarN.f36397f != null) {
                                    sbC.append("Anchor");
                                    sbC.append(aVar3.name());
                                    sbC.append(": ['");
                                    String str = dVarN.f36397f.f36395d.f36447k;
                                    if (str == null) {
                                        str = "#PARENT";
                                    }
                                    sbC.append(str);
                                    sbC.append("', '");
                                    sbC.append(dVarN.f36397f.f36396e.name());
                                    sbC.append("', '");
                                    sbC.append(dVarN.f36398g);
                                    sbC.append("'],\n");
                                }
                            }
                        }
                        Z1.g.a(Float.NaN, "phone_orientation", sbC);
                        Z1.g.a(Float.NaN, "phone_orientation", sbC);
                        HashMap<String, W1.a> map2 = gVar4.f27621r;
                        if (map2.size() != 0) {
                            sbC.append("custom : {\n");
                            for (String str2 : map2.keySet()) {
                                W1.a aVar4 = map2.get(str2);
                                sbC.append(str2);
                                sbC.append(": ");
                                switch (aVar4.f24730b) {
                                    case 900:
                                        sbC.append(aVar4.f24731c);
                                        sbC.append(",\n");
                                        break;
                                    case 901:
                                        sbC.append(aVar4.f24732d);
                                        sbC.append(",\n");
                                        break;
                                    case 902:
                                        sbC.append("'");
                                        sbC.append(W1.a.a(aVar4.f24731c));
                                        sbC.append("',\n");
                                        break;
                                    case 903:
                                        T1.a.a(sbC, "'", null, "',\n");
                                        break;
                                }
                            }
                            sbC.append("}\n");
                        }
                        sbC.append("}\n");
                        sbC.append("}, ");
                    }
                } else if (eVar4 instanceof p048c2.h) {
                    sbC.append(" " + eVar4.f36447k + ": {");
                    p048c2.h hVar = (p048c2.h) eVar4;
                    if (hVar.f36541z0 == 0) {
                        sbC.append(" type: 'hGuideline', ");
                    } else {
                        sbC.append(" type: 'vGuideline', ");
                    }
                    sbC.append(" interpolated: ");
                    sbC.append(" { left: " + hVar.w() + ", top: " + hVar.x() + ", right: " + (hVar.v() + hVar.w()) + ", bottom: " + (hVar.p() + hVar.x()) + " }");
                    sbC.append("}, ");
                }
            }
            sbC.append(" }");
            C c10 = this.f21760a;
            if (c10 != null) {
                c10.a();
            }
        }
    }

    public final long f(long j10, O1.n nVar, p pVar, List list, LinkedHashMap linkedHashMap) {
        Z1.c cVar;
        Z1.c cVar2;
        long j11;
        HashMap<Object, Z1.e> map;
        long j12;
        Z1.d dVar;
        p048c2.j jVarS;
        p048c2.j jVarS2;
        this.f21762c = linkedHashMap;
        long j13 = 4294967295L;
        if (list.isEmpty()) {
            return (((long) O1.a.i(j10)) & 4294967295L) | (((long) O1.a.j(j10)) << 32);
        }
        boolean zF = O1.a.f(j10);
        String str = Z1.c.f27581i;
        if (zF) {
            cVar = Z1.c.b(O1.a.h(j10));
        } else {
            cVar = new Z1.c(str);
            int iJ = O1.a.j(j10);
            if (iJ >= 0) {
                cVar.f27585a = iJ;
            }
        }
        G g10 = this.f21765f;
        g10.f27600f.f27544e0 = cVar;
        if (O1.a.e(j10)) {
            cVar2 = Z1.c.b(O1.a.g(j10));
        } else {
            cVar2 = new Z1.c(str);
            int i10 = O1.a.i(j10);
            if (i10 >= 0) {
                cVar2.f27585a = i10;
            }
        }
        Z1.a aVar = g10.f27600f;
        aVar.f27546f0 = cVar2;
        Z1.c cVar3 = aVar.f27544e0;
        p048c2.f fVar = this.f21761b;
        cVar3.a(fVar, 0);
        aVar.f27546f0.a(fVar, 1);
        g10.l = j10;
        g10.f27596b = !(nVar == O1.n.Rtl);
        this.f21762c.clear();
        this.f21763d.clear();
        this.f21764e.clear();
        if (pVar.a(list)) {
            HashMap<Object, Z1.e> map2 = g10.f27597c;
            Iterator<Object> it = map2.keySet().iterator();
            while (it.hasNext()) {
                map2.get(it.next()).b().H();
            }
            map2.clear();
            map2.put(0, aVar);
            g10.f27598d.clear();
            g10.f27599e.clear();
            g10.f27602h.clear();
            g10.f27604j = true;
            pVar.b(g10, list);
            l.a(g10, list);
            fVar.f36557v0.clear();
            aVar.f27544e0.a(fVar, 0);
            aVar.f27546f0.a(fVar, 1);
            HashMap<Object, Z1.d> map3 = g10.f27598d;
            Iterator<Object> it2 = map3.keySet().iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                map = g10.f27597c;
                if (!zHasNext) {
                    break;
                }
                Object next = it2.next();
                p048c2.j jVarS3 = map3.get(next).s();
                if (jVarS3 != null) {
                    Z1.e eVarB = map.get(next);
                    if (eVarB == null) {
                        eVarB = g10.b(next);
                    }
                    eVarB.a(jVarS3);
                }
            }
            for (Object obj : map.keySet()) {
                Z1.e eVar = map.get(obj);
                if (eVar != aVar && (eVar.c() instanceof Z1.d) && (jVarS2 = ((Z1.d) eVar.c()).s()) != null) {
                    Z1.e eVarB2 = map.get(obj);
                    if (eVarB2 == null) {
                        eVarB2 = g10.b(obj);
                    }
                    eVarB2.a(jVarS2);
                }
            }
            Iterator<Object> it3 = map.keySet().iterator();
            while (it3.hasNext()) {
                Z1.e eVar2 = map.get(it3.next());
                if (eVar2 != aVar) {
                    p048c2.e eVarB3 = eVar2.b();
                    eVarB3.f36449l0 = eVar2.getKey().toString();
                    eVarB3.f36423W = null;
                    if (eVar2.c() instanceof a2.h) {
                        eVar2.apply();
                    }
                    fVar.a(eVarB3);
                } else {
                    eVar2.a(fVar);
                }
            }
            Iterator<Object> it4 = map3.keySet().iterator();
            while (it4.hasNext()) {
                Z1.d dVar2 = map3.get(it4.next());
                if (dVar2.s() != null) {
                    Iterator<Object> it5 = dVar2.f27594m0.iterator();
                    while (it5.hasNext()) {
                        dVar2.s().a(map.get(it5.next()).b());
                    }
                    dVar2.apply();
                } else {
                    dVar2.apply();
                }
            }
            Iterator<Object> it6 = map.keySet().iterator();
            while (it6.hasNext()) {
                Z1.e eVar3 = map.get(it6.next());
                if (eVar3 == aVar || !(eVar3.c() instanceof Z1.d) || (jVarS = (dVar = (Z1.d) eVar3.c()).s()) == null) {
                    j12 = j13;
                } else {
                    for (Object obj2 : dVar.f27594m0) {
                        Z1.e eVar4 = map.get(obj2);
                        if (eVar4 != null) {
                            jVarS.a(eVar4.b());
                        } else {
                            if (obj2 instanceof Z1.e) {
                                jVarS.a(((Z1.e) obj2).b());
                            } else {
                                System.out.println("couldn't find reference for " + obj2);
                            }
                            j13 = j13;
                        }
                        j13 = j13;
                    }
                    j12 = j13;
                    eVar3.apply();
                }
                j13 = j12;
            }
            j11 = j13;
            for (Object obj3 : map.keySet()) {
                Z1.e eVar5 = map.get(obj3);
                eVar5.apply();
                p048c2.e eVarB4 = eVar5.b();
                if (eVarB4 != null && obj3 != null) {
                    eVarB4.f36447k = obj3.toString();
                }
            }
        } else {
            j11 = 4294967295L;
            l.a(g10, list);
        }
        fVar.W(O1.a.h(j10));
        fVar.R(O1.a.g(j10));
        this.f21768i = Float.NaN;
        C c10 = this.f21760a;
        if (c10 != null) {
            kotlin.jvm.internal.l.d(c10);
            if (fVar.v() < 0) {
                this.f21768i = fVar.v() / 0;
            } else {
                this.f21768i = 1.0f;
            }
            fVar.W(0);
        }
        C c11 = this.f21760a;
        if (c11 != null) {
            kotlin.jvm.internal.l.d(c11);
            if (Float.isNaN(this.f21768i)) {
                this.f21768i = 1.0f;
            }
            float fP = fVar.p() < 0 ? fVar.p() / 0 : 1.0f;
            if (fP < this.f21768i) {
                this.f21768i = fP;
            }
            fVar.R(0);
        }
        fVar.f36490w0.c(fVar);
        fVar.f36481I0 = BR.isSwipingActionSupported;
        V1.d.f23333q = fVar.f0(512);
        fVar.d0(fVar.f36481I0, 0, 0, 0, 0, 0, 0);
        return (((long) fVar.p()) & j11) | (((long) fVar.v()) << 32);
    }

    @Override // p070d2.b.InterfaceC0658b
    public final void a() {
    }
}
