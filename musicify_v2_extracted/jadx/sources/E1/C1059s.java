package E1;

import Ei.InterfaceC1072e;
import F.AbstractC1101i;
import F.C1102j;
import W.K0;
import android.view.inputmethod.ExtractedText;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p252m1.AbstractC5433a;
import p252m1.C5461o;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: E1.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1059s implements Re.Q {
    public static final int b(p291o1.L l, AbstractC5433a abstractC5433a) {
        p291o1.L lP0 = l.p0();
        if (lP0 == null) {
            p234l1.a.b("Child of " + l + " cannot be null when calculating alignment line");
        }
        if (l.w0().j().containsKey(abstractC5433a)) {
            Integer num = l.w0().j().get(abstractC5433a);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iH = lP0.h(abstractC5433a);
            if (iH != Integer.MIN_VALUE) {
                lP0.f66553k = true;
                l.l = true;
                l.O0();
                lP0.f66553k = false;
                l.l = false;
                return abstractC5433a instanceof C5461o ? iH + ((int) (lP0.B0() & 4294967295L)) : iH + ((int) (lP0.B0() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }

    public static final Y2.e c(p308oi.a aVar, InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.z(-242680581);
        interfaceC6988n.z(-1287793883);
        String strValueOf = String.valueOf(interfaceC6988n.K());
        interfaceC6988n.N();
        Y2.e eVar = new Y2.e(strValueOf, aVar);
        interfaceC6988n.N();
        return eVar;
    }

    public static final List d(K0.a aVar, int i10, int i11, ArrayList arrayList, AbstractC1101i abstractC1101i, int i12, int i13, int i14, int i15, p308oi.l lVar) {
        int i16;
        F.A a10;
        long j10;
        long j11;
        int i17;
        Object obj;
        int i18;
        boolean z10;
        boolean z11 = true;
        if (aVar == null || arrayList.isEmpty() || (i16 = abstractC1101i.f3637b) == 0) {
            return p042bi.x.f36258a;
        }
        int i19 = -1;
        if (i11 - i10 < 0 || i16 == 0) {
            a10 = C1102j.f3638a;
        } else {
            p425ui.f fVarN = p425ui.j.n(0, i16);
            int i20 = fVarN.f76976a;
            int i21 = fVarN.f76977b;
            int iB = -1;
            if (i20 <= i21) {
                while (abstractC1101i.b(i20) <= i10) {
                    iB = abstractC1101i.b(i20);
                    if (i20 == i21) {
                        break;
                    }
                    i20++;
                }
            }
            if (iB == -1) {
                a10 = C1102j.f3638a;
            } else {
                F.A a11 = C1102j.f3638a;
                a10 = new F.A(1);
                a10.e(iB);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i22 = 0;
        while (i22 < size) {
            Object obj2 = arrayList.get(i22);
            int index = ((W.Y) obj2).getIndex();
            int[] iArr = abstractC1101i.f3636a;
            int i23 = abstractC1101i.f3637b;
            int i24 = 0;
            while (true) {
                if (i24 >= i23) {
                    z10 = z11;
                    break;
                }
                z10 = z11;
                if (iArr[i24] == index) {
                    arrayList3.add(obj2);
                    break;
                }
                i24++;
                z11 = z10;
            }
            i22++;
            z11 = z10;
        }
        int[] iArr2 = a10.f3636a;
        int i25 = a10.f3637b;
        int i26 = 0;
        while (i26 < i25) {
            int i27 = iArr2[i26];
            Iterator it = arrayList.iterator();
            int i28 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i28 = i19;
                    break;
                }
                if (((W.Y) it.next()).getIndex() == i27) {
                    break;
                }
                i28++;
            }
            W.Y y10 = i28 == i19 ? (W.Y) lVar.invoke(Integer.valueOf(i27)) : (W.Y) arrayList.remove(i28);
            int iJ = y10.j();
            if (i28 == i19) {
                j10 = 4294967295L;
                i17 = Integer.MIN_VALUE;
            } else {
                long jM = y10.m(0);
                if (y10.g()) {
                    j10 = 4294967295L;
                    j11 = jM & 4294967295L;
                } else {
                    j10 = 4294967295L;
                    j11 = jM >> 32;
                }
                i17 = (int) j11;
            }
            int size2 = arrayList3.size();
            int i29 = 0;
            while (true) {
                if (i29 >= size2) {
                    obj = null;
                    break;
                }
                obj = arrayList3.get(i29);
                if (((W.Y) obj).getIndex() != i27) {
                    break;
                }
                i29++;
            }
            W.Y y11 = (W.Y) obj;
            if (y11 != null) {
                long jM2 = y11.m(0);
                i18 = (int) (y11.g() ? jM2 & j10 : jM2 >> 32);
            } else {
                i18 = Integer.MIN_VALUE;
            }
            int iMax = i17 == Integer.MIN_VALUE ? -i12 : Math.max(-i12, i17);
            if (i18 != Integer.MIN_VALUE) {
                iMax = Math.min(iMax, i18 - iJ);
            }
            y10.l();
            y10.i(iMax, 0, i14, i15);
            arrayList2.add(y10);
            i26++;
            i19 = -1;
        }
        return arrayList2;
    }

    public static final void e(Mi.b bVar, Mi.a from, InterfaceC1072e scopeOwner, p087dj.f name) {
        kotlin.jvm.internal.l.g(bVar, "<this>");
        kotlin.jvm.internal.l.g(from, "from");
        kotlin.jvm.internal.l.g(scopeOwner, "scopeOwner");
        kotlin.jvm.internal.l.g(name, "name");
    }

    public static final void f(Mi.b bVar, Mi.a from, Ei.I scopeOwner, p087dj.f name) {
        kotlin.jvm.internal.l.g(bVar, "<this>");
        kotlin.jvm.internal.l.g(from, "from");
        kotlin.jvm.internal.l.g(scopeOwner, "scopeOwner");
        kotlin.jvm.internal.l.g(name, "name");
        String packageFqName = scopeOwner.c().f56897a.f56900a;
        kotlin.jvm.internal.l.f(name.e(), "asString(...)");
        kotlin.jvm.internal.l.g(packageFqName, "packageFqName");
    }

    public static final ExtractedText g(L l) {
        ExtractedText extractedText = new ExtractedText();
        String str = l.f3071a.f86347b;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j10 = l.f3072b;
        extractedText.selectionStart = p507z1.W.g(j10);
        extractedText.selectionEnd = p507z1.W.f(j10);
        extractedText.flags = !Gj.A.G(l.f3071a.f86347b, '\n') ? 1 : 0;
        return extractedText;
    }

    @Override // Re.Q
    public Object a() {
        return Long.valueOf(((L4) I4.f53457b.get()).b0());
    }
}
