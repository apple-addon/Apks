package p089E1;

import android.view.inputmethod.ExtractedText;
import bi.C10085x;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1138e;
import p108F.AbstractC1214i;
import p108F.C1174A;
import p108F.C1215j;
import p149Gj.C1708A;
import p271Mi.C3766b;
import p271Mi.InterfaceC3765a;
import p371Re.InterfaceC5193Q;
import p457W.C7297K0;
import p457W.InterfaceC7312Y;
import p500Y2.C7900e;
import p741l1.C20115a;
import p757m1.AbstractC20507a;
import p757m1.C20535o;
import p786o1.AbstractC20970L;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p902ui.C23535f;
import p902ui.C23539j;
import p984z0.InterfaceC25604n;
import p985z1.C25664W;

/* JADX INFO: renamed from: E1.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0984s implements InterfaceC5193Q {
    /* JADX INFO: renamed from: b */
    public static final int m1700b(AbstractC20970L abstractC20970L, AbstractC20507a abstractC20507a) {
        AbstractC20970L abstractC20970LMo27644p0 = abstractC20970L.mo27644p0();
        if (abstractC20970LMo27644p0 == null) {
            C20115a.m26657b("Child of " + abstractC20970L + " cannot be null when calculating alignment line");
        }
        if (abstractC20970L.mo27646w0().mo8765j().containsKey(abstractC20507a)) {
            Integer num = abstractC20970L.mo27646w0().mo8765j().get(abstractC20507a);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iMo27065h = abstractC20970LMo27644p0.mo27065h(abstractC20507a);
            if (iMo27065h != Integer.MIN_VALUE) {
                abstractC20970LMo27644p0.f68224k = true;
                abstractC20970L.f68225l = true;
                abstractC20970L.mo27637O0();
                abstractC20970LMo27644p0.f68224k = false;
                abstractC20970L.f68225l = false;
                return abstractC20507a instanceof C20535o ? iMo27065h + ((int) (abstractC20970LMo27644p0.mo27634B0() & 4294967295L)) : iMo27065h + ((int) (abstractC20970LMo27644p0.mo27634B0() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: c */
    public static final C7900e m1701c(InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31836z(-242680581);
        interfaceC25604n.mo31836z(-1287793883);
        String strValueOf = String.valueOf(interfaceC25604n.m31805K());
        interfaceC25604n.mo31808N();
        C7900e c7900e = new C7900e(strValueOf, interfaceC21222a);
        interfaceC25604n.mo31808N();
        return c7900e;
    }

    /* JADX INFO: renamed from: d */
    public static final List m1702d(C7297K0.a aVar, int i10, int i11, ArrayList arrayList, AbstractC1214i abstractC1214i, int i12, int i13, int i14, int i15, InterfaceC21233l interfaceC21233l) {
        int i16;
        C1174A c1174a;
        long j10;
        long j11;
        int i17;
        Object obj;
        int i18;
        boolean z10;
        boolean z11 = true;
        if (aVar == null || arrayList.isEmpty() || (i16 = abstractC1214i.f3647b) == 0) {
            return C10085x.f36819a;
        }
        int i19 = -1;
        if (i11 - i10 < 0 || i16 == 0) {
            c1174a = C1215j.f3648a;
        } else {
            C23535f c23535fM29866n = C23539j.m29866n(0, i16);
            int i20 = c23535fM29866n.f78732a;
            int i21 = c23535fM29866n.f78733b;
            int iM2115b = -1;
            if (i20 <= i21) {
                while (abstractC1214i.m2115b(i20) <= i10) {
                    iM2115b = abstractC1214i.m2115b(i20);
                    if (i20 == i21) {
                        break;
                    }
                    i20++;
                }
            }
            if (iM2115b == -1) {
                c1174a = C1215j.f3648a;
            } else {
                C1174A c1174a2 = C1215j.f3648a;
                c1174a = new C1174A(1);
                c1174a.m1991e(iM2115b);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i22 = 0;
        while (i22 < size) {
            Object obj2 = arrayList.get(i22);
            int index = ((InterfaceC7312Y) obj2).getIndex();
            int[] iArr = abstractC1214i.f3646a;
            int i23 = abstractC1214i.f3647b;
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
        int[] iArr2 = c1174a.f3646a;
        int i25 = c1174a.f3647b;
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
                if (((InterfaceC7312Y) it.next()).getIndex() == i27) {
                    break;
                }
                i28++;
            }
            InterfaceC7312Y interfaceC7312Y = i28 == i19 ? (InterfaceC7312Y) interfaceC21233l.invoke(Integer.valueOf(i27)) : (InterfaceC7312Y) arrayList.remove(i28);
            int iMo8736j = interfaceC7312Y.mo8736j();
            if (i28 == i19) {
                j10 = 4294967295L;
                i17 = Integer.MIN_VALUE;
            } else {
                long jMo8739m = interfaceC7312Y.mo8739m(0);
                if (interfaceC7312Y.mo8733g()) {
                    j10 = 4294967295L;
                    j11 = jMo8739m & 4294967295L;
                } else {
                    j10 = 4294967295L;
                    j11 = jMo8739m >> 32;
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
                if (((InterfaceC7312Y) obj).getIndex() != i27) {
                    break;
                }
                i29++;
            }
            InterfaceC7312Y interfaceC7312Y2 = (InterfaceC7312Y) obj;
            if (interfaceC7312Y2 != null) {
                long jMo8739m2 = interfaceC7312Y2.mo8739m(0);
                i18 = (int) (interfaceC7312Y2.mo8733g() ? jMo8739m2 & j10 : jMo8739m2 >> 32);
            } else {
                i18 = Integer.MIN_VALUE;
            }
            int iMax = i17 == Integer.MIN_VALUE ? -i12 : Math.max(-i12, i17);
            if (i18 != Integer.MIN_VALUE) {
                iMax = Math.min(iMax, i18 - iMo8736j);
            }
            interfaceC7312Y.mo8738l();
            interfaceC7312Y.mo8735i(iMax, 0, i14, i15);
            arrayList2.add(interfaceC7312Y);
            i26++;
            i19 = -1;
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: e */
    public static final void m1703e(C3766b c3766b, InterfaceC3765a from, InterfaceC1138e scopeOwner, C18167f name) {
        C19981l.m26525g(c3766b, "<this>");
        C19981l.m26525g(from, "from");
        C19981l.m26525g(scopeOwner, "scopeOwner");
        C19981l.m26525g(name, "name");
    }

    /* JADX INFO: renamed from: f */
    public static final void m1704f(C3766b c3766b, InterfaceC3765a from, InterfaceC1113I scopeOwner, C18167f name) {
        C19981l.m26525g(c3766b, "<this>");
        C19981l.m26525g(from, "from");
        C19981l.m26525g(scopeOwner, "scopeOwner");
        C19981l.m26525g(name, "name");
        String packageFqName = scopeOwner.mo1823c().f58406a.f58409a;
        C19981l.m26524f(name.m24185e(), "asString(...)");
        C19981l.m26525g(packageFqName, "packageFqName");
    }

    /* JADX INFO: renamed from: g */
    public static final ExtractedText m1705g(C0952L c0952l) {
        ExtractedText extractedText = new ExtractedText();
        String str = c0952l.f3074a.f88265b;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j10 = c0952l.f3075b;
        extractedText.selectionStart = C25664W.m31991g(j10);
        extractedText.selectionEnd = C25664W.m31990f(j10);
        extractedText.flags = !C1708A.m2850G(c0952l.f3074a.f88265b, '\n') ? 1 : 0;
        return extractedText;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20916b0());
    }
}
