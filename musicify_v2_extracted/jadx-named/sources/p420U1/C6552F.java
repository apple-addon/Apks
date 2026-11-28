package p420U1;

import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1151k0;
import p108F.C1213h;
import p133G3.C1491f;
import p149Gj.C1710a;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p399T1.C6263a;
import p439V1.C7022d;
import p459W1.C7384a;
import p519Z1.C8042a;
import p519Z1.C8044c;
import p519Z1.C8045d;
import p519Z1.C8048g;
import p519Z1.InterfaceC8046e;
import p541a2.C8385h;
import p573c2.C10109c;
import p573c2.C10110d;
import p573c2.C10111e;
import p573c2.C10112f;
import p573c2.C10114h;
import p573c2.C10116j;
import p573c2.C10119m;
import p593d2.C18033b;
import p593d2.C18036e;
import p757m1.AbstractC20556y0;
import p757m1.C20464D;
import p757m1.C20509b;
import p757m1.InterfaceC20506Z;
import p902ui.C23539j;

/* JADX INFO: renamed from: U1.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6552F implements C18033b.b, InterfaceC6576u {

    /* JADX INFO: renamed from: a */
    public InterfaceC6549C f22036a;

    /* JADX INFO: renamed from: b */
    public final C10112f f22037b;

    /* JADX INFO: renamed from: c */
    public Map<InterfaceC20506Z, AbstractC20556y0> f22038c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f22039d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f22040e;

    /* JADX INFO: renamed from: f */
    public final C6553G f22041f;

    /* JADX INFO: renamed from: g */
    public final int[] f22042g;

    /* JADX INFO: renamed from: h */
    public final int[] f22043h;

    /* JADX INFO: renamed from: i */
    public float f22044i;

    /* JADX INFO: renamed from: U1.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f22045a;

        static {
            int[] iArr = new int[C10111e.b.values().length];
            try {
                iArr[C10111e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C10111e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C10111e.b.MATCH_CONSTRAINT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C10111e.b.MATCH_PARENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f22045a = iArr;
        }
    }

    public C6552F(InterfaceC4289c interfaceC4289c) {
        C10112f c10112f = new C10112f(0, 0);
        c10112f.f37125v0 = new ArrayList<>();
        c10112f.f37057w0 = new C18033b(c10112f);
        c10112f.f37058x0 = new C18036e(c10112f);
        c10112f.f37060z0 = null;
        c10112f.f37040A0 = false;
        c10112f.f37041B0 = new C7022d();
        c10112f.f37044E0 = 0;
        c10112f.f37045F0 = 0;
        c10112f.f37046G0 = new C10109c[4];
        c10112f.f37047H0 = new C10109c[4];
        c10112f.f37048I0 = C13449BR.isSwipingActionSupported;
        c10112f.f37049J0 = false;
        c10112f.f37050K0 = false;
        c10112f.f37051L0 = null;
        c10112f.f37052M0 = null;
        c10112f.f37053N0 = null;
        c10112f.f37054O0 = null;
        c10112f.f37055P0 = new HashSet<>();
        c10112f.f37056Q0 = new C18033b.a();
        c10112f.f37060z0 = this;
        c10112f.f37058x0.f58029f = this;
        this.f22037b = c10112f;
        this.f22038c = new LinkedHashMap();
        this.f22039d = new LinkedHashMap();
        this.f22040e = new LinkedHashMap();
        this.f22041f = new C6553G(interfaceC4289c);
        this.f22042g = new int[2];
        this.f22043h = new int[2];
        this.f22044i = Float.NaN;
    }

    /* JADX INFO: renamed from: d */
    public static void m8841d(C10111e.b bVar, int i10, int i11, int i12, boolean z10, boolean z11, int i13, int[] iArr) {
        int i14 = a.f22045a[bVar.ordinal()];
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
    @Override // p593d2.C18033b.b
    /* JADX INFO: renamed from: b */
    public final void mo8843b(C10111e c10111e, C18033b.a aVar) {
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
        int iMo27065h;
        char c10;
        Object obj;
        String str = c10111e.f37012k;
        LinkedHashMap linkedHashMap = this.f22039d;
        Integer[] numArr = (Integer[]) linkedHashMap.get(str);
        C10111e.b bVar = aVar.f58012a;
        int i16 = aVar.f58014c;
        int i17 = c10111e.f37028s;
        int i18 = aVar.f58021j;
        boolean z12 = true;
        if ((numArr != null ? numArr[1].intValue() : 0) != c10111e.m14547p()) {
            z12 = false;
        }
        boolean zMo14494F = c10111e.mo14494F();
        C6553G c6553g = this.f22041f;
        m8841d(bVar, i16, i17, i18, z12, zMo14494F, C4287a.m6453h(c6553g.f22047l), this.f22042g);
        m8841d(aVar.f58013b, aVar.f58015d, c10111e.f37030t, aVar.f58021j, (numArr != null ? numArr[0].intValue() : 0) == c10111e.m14551v(), c10111e.mo14495G(), C4287a.m6452g(c6553g.f22047l), this.f22043h);
        int[] iArr = this.f22042g;
        int i19 = iArr[0];
        int i20 = iArr[1];
        int[] iArr2 = this.f22043h;
        long jM6459a = C4288b.m6459a(i19, i20, iArr2[0], iArr2[1]);
        int i21 = aVar.f58021j;
        if (i21 == 1 || i21 == 2) {
            long jM8844c = m8844c(c10111e, jM6459a);
            c10111e.f37004g = false;
            i10 = (int) (jM8844c >> 32);
            Integer numValueOf5 = Integer.valueOf(i10);
            i11 = c10111e.f37034v;
            numValueOf = Integer.valueOf(i11);
            if (i11 <= 0) {
                numValueOf = null;
            }
            i12 = c10111e.f37035w;
            numValueOf2 = Integer.valueOf(i12);
            if (i12 > 0) {
                num = numValueOf2;
            } else {
                num = null;
            }
            iIntValue = ((Number) C23539j.m29864l(numValueOf5, numValueOf, num)).intValue();
            i13 = (int) (jM8844c & 4294967295L);
            Integer numValueOf6 = Integer.valueOf(i13);
            i14 = c10111e.f37037y;
            numValueOf3 = Integer.valueOf(i14);
            if (i14 <= 0) {
                numValueOf3 = null;
            }
            i15 = c10111e.f37038z;
            numValueOf4 = Integer.valueOf(i15);
            if (i15 > 0) {
                num2 = numValueOf4;
            } else {
                num2 = null;
            }
            iIntValue2 = ((Number) C23539j.m29864l(numValueOf6, numValueOf3, num2)).intValue();
            if (iIntValue != i10) {
                jM6459a = C4288b.m6459a(iIntValue, iIntValue, C4287a.m6454i(jM6459a), C4287a.m6452g(jM6459a));
                z10 = true;
            } else {
                z10 = false;
            }
            if (iIntValue2 != i13) {
                jM6459a = C4288b.m6459a(C4287a.m6455j(jM6459a), C4287a.m6453h(jM6459a), iIntValue2, iIntValue2);
                z11 = true;
            } else {
                z11 = z10;
            }
            if (z11) {
                m8844c(c10111e, jM6459a);
                c10111e.f37004g = false;
            }
        } else {
            C10111e.b bVar2 = aVar.f58012a;
            C10111e.b bVar3 = C10111e.b.MATCH_CONSTRAINT;
            if (bVar2 != bVar3 || c10111e.f37028s != 0 || aVar.f58013b != bVar3 || c10111e.f37030t != 0) {
                long jM8844c2 = m8844c(c10111e, jM6459a);
                c10111e.f37004g = false;
                i10 = (int) (jM8844c2 >> 32);
                Integer numValueOf7 = Integer.valueOf(i10);
                i11 = c10111e.f37034v;
                numValueOf = Integer.valueOf(i11);
                if (i11 <= 0) {
                    numValueOf = null;
                }
                i12 = c10111e.f37035w;
                numValueOf2 = Integer.valueOf(i12);
                if (i12 > 0) {
                    num = numValueOf2;
                } else {
                    num = null;
                }
                iIntValue = ((Number) C23539j.m29864l(numValueOf7, numValueOf, num)).intValue();
                i13 = (int) (jM8844c2 & 4294967295L);
                Integer numValueOf8 = Integer.valueOf(i13);
                i14 = c10111e.f37037y;
                numValueOf3 = Integer.valueOf(i14);
                if (i14 <= 0) {
                    numValueOf3 = null;
                }
                i15 = c10111e.f37038z;
                numValueOf4 = Integer.valueOf(i15);
                if (i15 > 0) {
                    num2 = numValueOf4;
                } else {
                    num2 = null;
                }
                iIntValue2 = ((Number) C23539j.m29864l(numValueOf8, numValueOf3, num2)).intValue();
                if (iIntValue != i10) {
                    jM6459a = C4288b.m6459a(iIntValue, iIntValue, C4287a.m6454i(jM6459a), C4287a.m6452g(jM6459a));
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (iIntValue2 != i13) {
                    jM6459a = C4288b.m6459a(C4287a.m6455j(jM6459a), C4287a.m6453h(jM6459a), iIntValue2, iIntValue2);
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (z11) {
                    m8844c(c10111e, jM6459a);
                    c10111e.f37004g = false;
                }
            }
        }
        AbstractC20556y0 abstractC20556y0 = this.f22038c.get(c10111e.f37009i0);
        aVar.f58016e = abstractC20556y0 != null ? abstractC20556y0.f66670a : c10111e.m14551v();
        aVar.f58017f = abstractC20556y0 != null ? abstractC20556y0.f66671b : c10111e.m14547p();
        if (abstractC20556y0 != null) {
            boolean z13 = c6553g.f27995j;
            ArrayList<C10111e> arrayList = c6553g.f27994i;
            if (z13) {
                arrayList.clear();
                Iterator<Object> it = c6553g.f27993h.iterator();
                while (it.hasNext()) {
                    C10111e c10111eMo10566b = c6553g.f27988c.get(it.next()).mo10566b();
                    if (c10111eMo10566b != null) {
                        arrayList.add(c10111eMo10566b);
                    }
                }
                c6553g.f27995j = false;
            }
            if (arrayList.contains(c10111e)) {
                iMo27065h = abstractC20556y0.mo27065h(C20509b.f66602a);
            } else {
                iMo27065h = Integer.MIN_VALUE;
            }
        } else {
            iMo27065h = Integer.MIN_VALUE;
        }
        aVar.f58019h = iMo27065h != Integer.MIN_VALUE;
        aVar.f58018g = iMo27065h;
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
        numArr3[c10] = Integer.valueOf(aVar.f58016e);
        numArr3[1] = Integer.valueOf(aVar.f58017f);
        numArr3[2] = Integer.valueOf(aVar.f58018g);
        aVar.f58020i = (aVar.f58016e == aVar.f58014c && aVar.f58017f == aVar.f58015d) ? c10 : 1;
    }

    /* JADX INFO: renamed from: c */
    public final long m8844c(C10111e c10111e, long j10) {
        int i10;
        Object obj = c10111e.f37009i0;
        int i11 = 0;
        if (!(c10111e instanceof C10119m)) {
            if (!(obj instanceof InterfaceC20506Z)) {
                return C1213h.m2113a(0, 0);
            }
            AbstractC20556y0 abstractC20556y0Mo27057z = ((InterfaceC20506Z) obj).mo27057z(j10);
            this.f22038c.put((InterfaceC20506Z) obj, abstractC20556y0Mo27057z);
            return C1213h.m2113a(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b);
        }
        if (C4287a.m6451f(j10)) {
            i10 = 1073741824;
        } else {
            i10 = C4287a.m6449d(j10) ? Integer.MIN_VALUE : 0;
        }
        if (C4287a.m6450e(j10)) {
            i11 = 1073741824;
        } else if (C4287a.m6448c(j10)) {
            i11 = Integer.MIN_VALUE;
        }
        C10119m c10119m = (C10119m) c10111e;
        c10119m.mo14069a0(i10, C4287a.m6453h(j10), i11, C4287a.m6452g(j10));
        return C1213h.m2113a(c10119m.f37118E0, c10119m.f37119F0);
    }

    /* JADX INFO: renamed from: e */
    public final void m8845e(AbstractC20556y0.a aVar, List<? extends InterfaceC20506Z> list, Map<InterfaceC20506Z, AbstractC20556y0> map) {
        C10111e c10111e;
        AbstractC20556y0 abstractC20556y0;
        AbstractC20556y0.a aVar2;
        this.f22038c = map;
        LinkedHashMap linkedHashMap = this.f22040e;
        boolean zIsEmpty = linkedHashMap.isEmpty();
        C10112f c10112f = this.f22037b;
        if (zIsEmpty) {
            ArrayList<C10111e> arrayList = c10112f.f37125v0;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                C10111e c10111e2 = arrayList.get(i10);
                Object obj = c10111e2.f37009i0;
                if (obj instanceof InterfaceC20506Z) {
                    C8048g c8048g = c10111e2.f37010j;
                    C10111e c10111e3 = c8048g.f27996a;
                    if (c10111e3 != null) {
                        c8048g.f27997b = c10111e3.m14552w();
                        c8048g.f27998c = c10111e3.m14553x();
                        c8048g.f27999d = c10111e3.m14552w() + c10111e3.f36989X;
                        c8048g.f28000e = c10111e3.m14553x() + c10111e3.f36990Y;
                        c8048g.m10602c(c10111e3.f37010j);
                    }
                    linkedHashMap.put(C1710a.m2900n((InterfaceC20506Z) obj), new C8048g(c8048g));
                }
            }
        }
        int size2 = list.size();
        int i11 = 0;
        while (i11 < size2) {
            InterfaceC20506Z interfaceC20506Z = list.get(i11);
            C8048g c8048g2 = (C8048g) linkedHashMap.get(C1710a.m2900n(interfaceC20506Z));
            if (c8048g2 == null || (abstractC20556y0 = this.f22038c.get(interfaceC20506Z)) == null || c8048g2.f28012q == 8) {
                aVar2 = aVar;
            } else if (Float.isNaN(c8048g2.f28003h) && Float.isNaN(c8048g2.f28004i) && Float.isNaN(c8048g2.f28005j) && Float.isNaN(c8048g2.f28006k) && Float.isNaN(c8048g2.f28007l) && Float.isNaN(c8048g2.f28008m) && Float.isNaN(c8048g2.f28009n) && Float.isNaN(c8048g2.f28010o) && Float.isNaN(c8048g2.f28011p)) {
                int i12 = (int) 0;
                AbstractC20556y0.a.m27087j(aVar, abstractC20556y0, (((long) (c8048g2.f27998c - i12)) & 4294967295L) | (((long) (c8048g2.f27997b - i12)) << 32));
                aVar2 = aVar;
            } else {
                C6566k c6566k = new C6566k(c8048g2);
                int i13 = (int) 0;
                int i14 = c8048g2.f27997b - i13;
                int i15 = c8048g2.f27998c - i13;
                aVar2 = aVar;
                aVar2.m27095o(abstractC20556y0, i14, i15, Float.isNaN(c8048g2.f28008m) ? 0.0f : c8048g2.f28008m, c6566k);
            }
            i11++;
            aVar = aVar2;
        }
        if (EnumC6548B.BOUNDS == null) {
            StringBuilder sbM2562c = C1491f.m2562c("{   root: {interpolated: { left:  0,  top:  0,");
            sbM2562c.append("  right:   " + c10112f.m14551v() + " ,");
            sbM2562c.append("  bottom:  " + c10112f.m14547p() + " ,");
            sbM2562c.append(" } }");
            for (C10111e c10111e4 : c10112f.f37125v0) {
                Object obj2 = c10111e4.f37009i0;
                if (obj2 instanceof InterfaceC20506Z) {
                    if (c10111e4.f37012k == null) {
                        InterfaceC20506Z interfaceC20506Z2 = (InterfaceC20506Z) obj2;
                        Object objM27010a = C20464D.m27010a(interfaceC20506Z2);
                        if (objM27010a == null) {
                            objM27010a = C1151k0.m1885h(interfaceC20506Z2);
                        }
                        c10111e4.f37012k = objM27010a != null ? objM27010a.toString() : null;
                    }
                    C8048g c8048g3 = (C8048g) linkedHashMap.get(C1710a.m2900n((InterfaceC20506Z) obj2));
                    C8048g c8048g4 = (c8048g3 == null || (c10111e = c8048g3.f27996a) == null) ? null : c10111e.f37010j;
                    if (c8048g4 != null) {
                        sbM2562c.append(" " + c10111e4.f37012k + ": {");
                        sbM2562c.append(" interpolated : ");
                        sbM2562c.append("{\n");
                        C8048g.m10601b(c8048g4.f27997b, TtmlNode.LEFT, sbM2562c);
                        C8048g.m10601b(c8048g4.f27998c, "top", sbM2562c);
                        C8048g.m10601b(c8048g4.f27999d, TtmlNode.RIGHT, sbM2562c);
                        C8048g.m10601b(c8048g4.f28000e, "bottom", sbM2562c);
                        C8048g.m10600a(c8048g4.f28001f, "pivotX", sbM2562c);
                        C8048g.m10600a(c8048g4.f28002g, "pivotY", sbM2562c);
                        C8048g.m10600a(c8048g4.f28003h, "rotationX", sbM2562c);
                        C8048g.m10600a(c8048g4.f28004i, "rotationY", sbM2562c);
                        C8048g.m10600a(c8048g4.f28005j, "rotationZ", sbM2562c);
                        C8048g.m10600a(c8048g4.f28006k, "translationX", sbM2562c);
                        C8048g.m10600a(c8048g4.f28007l, "translationY", sbM2562c);
                        C8048g.m10600a(c8048g4.f28008m, "translationZ", sbM2562c);
                        C8048g.m10600a(c8048g4.f28009n, "scaleX", sbM2562c);
                        C8048g.m10600a(c8048g4.f28010o, "scaleY", sbM2562c);
                        C8048g.m10600a(c8048g4.f28011p, "alpha", sbM2562c);
                        C8048g.m10601b(c8048g4.f28012q, "visibility", sbM2562c);
                        C8048g.m10600a(Float.NaN, "interpolatedPos", sbM2562c);
                        C10111e c10111e5 = c8048g4.f27996a;
                        if (c10111e5 != null) {
                            for (C10110d.a aVar3 : C10110d.a.values()) {
                                C10110d c10110dMo14545n = c10111e5.mo14545n(aVar3);
                                if (c10110dMo14545n != null && c10110dMo14545n.f36962f != null) {
                                    sbM2562c.append("Anchor");
                                    sbM2562c.append(aVar3.name());
                                    sbM2562c.append(": ['");
                                    String str = c10110dMo14545n.f36962f.f36960d.f37012k;
                                    if (str == null) {
                                        str = "#PARENT";
                                    }
                                    sbM2562c.append(str);
                                    sbM2562c.append("', '");
                                    sbM2562c.append(c10110dMo14545n.f36962f.f36961e.name());
                                    sbM2562c.append("', '");
                                    sbM2562c.append(c10110dMo14545n.f36963g);
                                    sbM2562c.append("'],\n");
                                }
                            }
                        }
                        C8048g.m10600a(Float.NaN, "phone_orientation", sbM2562c);
                        C8048g.m10600a(Float.NaN, "phone_orientation", sbM2562c);
                        HashMap<String, C7384a> map2 = c8048g4.f28013r;
                        if (map2.size() != 0) {
                            sbM2562c.append("custom : {\n");
                            for (String str2 : map2.keySet()) {
                                C7384a c7384a = map2.get(str2);
                                sbM2562c.append(str2);
                                sbM2562c.append(": ");
                                switch (c7384a.f25055b) {
                                    case 900:
                                        sbM2562c.append(c7384a.f25056c);
                                        sbM2562c.append(",\n");
                                        break;
                                    case 901:
                                        sbM2562c.append(c7384a.f25057d);
                                        sbM2562c.append(",\n");
                                        break;
                                    case 902:
                                        sbM2562c.append("'");
                                        sbM2562c.append(C7384a.m9832a(c7384a.f25056c));
                                        sbM2562c.append("',\n");
                                        break;
                                    case 903:
                                        C6263a.m8587a(sbM2562c, "'", null, "',\n");
                                        break;
                                }
                            }
                            sbM2562c.append("}\n");
                        }
                        sbM2562c.append("}\n");
                        sbM2562c.append("}, ");
                    }
                } else if (c10111e4 instanceof C10114h) {
                    sbM2562c.append(" " + c10111e4.f37012k + ": {");
                    C10114h c10114h = (C10114h) c10111e4;
                    if (c10114h.f37109z0 == 0) {
                        sbM2562c.append(" type: 'hGuideline', ");
                    } else {
                        sbM2562c.append(" type: 'vGuideline', ");
                    }
                    sbM2562c.append(" interpolated: ");
                    sbM2562c.append(" { left: " + c10114h.m14552w() + ", top: " + c10114h.m14553x() + ", right: " + (c10114h.m14551v() + c10114h.m14552w()) + ", bottom: " + (c10114h.m14547p() + c10114h.m14553x()) + " }");
                    sbM2562c.append("}, ");
                }
            }
            sbM2562c.append(" }");
            InterfaceC6549C interfaceC6549C = this.f22036a;
            if (interfaceC6549C != null) {
                interfaceC6549C.mo8839a();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final long m8846f(long j10, EnumC4300n enumC4300n, InterfaceC6571p interfaceC6571p, List list, LinkedHashMap linkedHashMap) {
        C8044c c8044c;
        C8044c c8044c2;
        long j11;
        HashMap<Object, InterfaceC8046e> map;
        long j12;
        C8045d c8045d;
        C10116j c10116jMo10594s;
        C10116j c10116jMo10594s2;
        this.f22038c = linkedHashMap;
        long j13 = 4294967295L;
        if (list.isEmpty()) {
            return (((long) C4287a.m6454i(j10)) & 4294967295L) | (((long) C4287a.m6455j(j10)) << 32);
        }
        boolean zM6451f = C4287a.m6451f(j10);
        String str = C8044c.f27971i;
        if (zM6451f) {
            c8044c = C8044c.m10589b(C4287a.m6453h(j10));
        } else {
            c8044c = new C8044c(str);
            int iM6455j = C4287a.m6455j(j10);
            if (iM6455j >= 0) {
                c8044c.f27976a = iM6455j;
            }
        }
        C6553G c6553g = this.f22041f;
        c6553g.f27991f.f27932e0 = c8044c;
        if (C4287a.m6450e(j10)) {
            c8044c2 = C8044c.m10589b(C4287a.m6452g(j10));
        } else {
            c8044c2 = new C8044c(str);
            int iM6454i = C4287a.m6454i(j10);
            if (iM6454i >= 0) {
                c8044c2.f27976a = iM6454i;
            }
        }
        C8042a c8042a = c6553g.f27991f;
        c8042a.f27934f0 = c8044c2;
        C8044c c8044c3 = c8042a.f27932e0;
        C10112f c10112f = this.f22037b;
        c8044c3.m10591a(c10112f, 0);
        c8042a.f27934f0.m10591a(c10112f, 1);
        c6553g.f22047l = j10;
        c6553g.f27987b = !(enumC4300n == EnumC4300n.Rtl);
        this.f22038c.clear();
        this.f22039d.clear();
        this.f22040e.clear();
        if (interfaceC6571p.mo8875a(list)) {
            HashMap<Object, InterfaceC8046e> map2 = c6553g.f27988c;
            Iterator<Object> it = map2.keySet().iterator();
            while (it.hasNext()) {
                map2.get(it.next()).mo10566b().mo14522H();
            }
            map2.clear();
            map2.put(0, c8042a);
            c6553g.f27989d.clear();
            c6553g.f27990e.clear();
            c6553g.f27993h.clear();
            c6553g.f27995j = true;
            interfaceC6571p.mo8876b(c6553g, list);
            C6567l.m8867a(c6553g, list);
            c10112f.f37125v0.clear();
            c8042a.f27932e0.m10591a(c10112f, 0);
            c8042a.f27934f0.m10591a(c10112f, 1);
            HashMap<Object, C8045d> map3 = c6553g.f27989d;
            Iterator<Object> it2 = map3.keySet().iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                map = c6553g.f27988c;
                if (!zHasNext) {
                    break;
                }
                Object next = it2.next();
                C10116j c10116jMo10594s3 = map3.get(next).mo10594s();
                if (c10116jMo10594s3 != null) {
                    InterfaceC8046e interfaceC8046eM10596b = map.get(next);
                    if (interfaceC8046eM10596b == null) {
                        interfaceC8046eM10596b = c6553g.m10596b(next);
                    }
                    interfaceC8046eM10596b.mo10565a(c10116jMo10594s3);
                }
            }
            for (Object obj : map.keySet()) {
                InterfaceC8046e interfaceC8046e = map.get(obj);
                if (interfaceC8046e != c8042a && (interfaceC8046e.mo10567c() instanceof C8045d) && (c10116jMo10594s2 = ((C8045d) interfaceC8046e.mo10567c()).mo10594s()) != null) {
                    InterfaceC8046e interfaceC8046eM10596b2 = map.get(obj);
                    if (interfaceC8046eM10596b2 == null) {
                        interfaceC8046eM10596b2 = c6553g.m10596b(obj);
                    }
                    interfaceC8046eM10596b2.mo10565a(c10116jMo10594s2);
                }
            }
            Iterator<Object> it3 = map.keySet().iterator();
            while (it3.hasNext()) {
                InterfaceC8046e interfaceC8046e2 = map.get(it3.next());
                if (interfaceC8046e2 != c8042a) {
                    C10111e c10111eMo10566b = interfaceC8046e2.mo10566b();
                    c10111eMo10566b.f37015l0 = interfaceC8046e2.getKey().toString();
                    c10111eMo10566b.f36988W = null;
                    if (interfaceC8046e2.mo10567c() instanceof C8385h) {
                        interfaceC8046e2.apply();
                    }
                    c10112f.m14580a(c10111eMo10566b);
                } else {
                    interfaceC8046e2.mo10565a(c10112f);
                }
            }
            Iterator<Object> it4 = map3.keySet().iterator();
            while (it4.hasNext()) {
                C8045d c8045d2 = map3.get(it4.next());
                if (c8045d2.mo10594s() != null) {
                    Iterator<Object> it5 = c8045d2.f27985m0.iterator();
                    while (it5.hasNext()) {
                        c8045d2.mo10594s().mo14573a(map.get(it5.next()).mo10566b());
                    }
                    c8045d2.apply();
                } else {
                    c8045d2.apply();
                }
            }
            Iterator<Object> it6 = map.keySet().iterator();
            while (it6.hasNext()) {
                InterfaceC8046e interfaceC8046e3 = map.get(it6.next());
                if (interfaceC8046e3 == c8042a || !(interfaceC8046e3.mo10567c() instanceof C8045d) || (c10116jMo10594s = (c8045d = (C8045d) interfaceC8046e3.mo10567c()).mo10594s()) == null) {
                    j12 = j13;
                } else {
                    for (Object obj2 : c8045d.f27985m0) {
                        InterfaceC8046e interfaceC8046e4 = map.get(obj2);
                        if (interfaceC8046e4 != null) {
                            c10116jMo10594s.mo14573a(interfaceC8046e4.mo10566b());
                        } else {
                            if (obj2 instanceof InterfaceC8046e) {
                                c10116jMo10594s.mo14573a(((InterfaceC8046e) obj2).mo10566b());
                            } else {
                                System.out.println("couldn't find reference for " + obj2);
                            }
                            j13 = j13;
                        }
                        j13 = j13;
                    }
                    j12 = j13;
                    interfaceC8046e3.apply();
                }
                j13 = j12;
            }
            j11 = j13;
            for (Object obj3 : map.keySet()) {
                InterfaceC8046e interfaceC8046e5 = map.get(obj3);
                interfaceC8046e5.apply();
                C10111e c10111eMo10566b2 = interfaceC8046e5.mo10566b();
                if (c10111eMo10566b2 != null && obj3 != null) {
                    c10111eMo10566b2.f37012k = obj3.toString();
                }
            }
        } else {
            j11 = 4294967295L;
            C6567l.m8867a(c6553g, list);
        }
        c10112f.m14535W(C4287a.m6453h(j10));
        c10112f.m14530R(C4287a.m6452g(j10));
        this.f22044i = Float.NaN;
        InterfaceC6549C interfaceC6549C = this.f22036a;
        if (interfaceC6549C != null) {
            C19981l.m26522d(interfaceC6549C);
            if (c10112f.m14551v() < 0) {
                this.f22044i = c10112f.m14551v() / 0;
            } else {
                this.f22044i = 1.0f;
            }
            c10112f.m14535W(0);
        }
        InterfaceC6549C interfaceC6549C2 = this.f22036a;
        if (interfaceC6549C2 != null) {
            C19981l.m26522d(interfaceC6549C2);
            if (Float.isNaN(this.f22044i)) {
                this.f22044i = 1.0f;
            }
            float fM14547p = c10112f.m14547p() < 0 ? c10112f.m14547p() / 0 : 1.0f;
            if (fM14547p < this.f22044i) {
                this.f22044i = fM14547p;
            }
            c10112f.m14530R(0);
        }
        c10112f.f37057w0.m24021c(c10112f);
        c10112f.f37048I0 = C13449BR.isSwipingActionSupported;
        C7022d.f23634q = c10112f.m14562f0(512);
        c10112f.m14561d0(c10112f.f37048I0, 0, 0, 0, 0, 0, 0);
        return (((long) c10112f.m14547p()) & j11) | (((long) c10112f.m14551v()) << 32);
    }

    @Override // p593d2.C18033b.b
    /* JADX INFO: renamed from: a */
    public final void mo8842a() {
    }
}
