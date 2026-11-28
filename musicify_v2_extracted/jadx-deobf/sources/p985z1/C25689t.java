package p985z1;

import ai.C8535l;
import ai.EnumC8536m;
import bi.C10073l;
import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p110F1.C1235a;
import p152H1.C1868d;
import p170I.C2060J0;
import p295O1.InterfaceC4289c;
import p298O4.C4344A;
import p298O4.C4393z;

/* JADX INFO: renamed from: z1.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25689t implements InterfaceC25692w {

    /* JADX INFO: renamed from: a */
    public final C25672c f88323a;

    /* JADX INFO: renamed from: b */
    public final List<C25672c.d<C25643A>> f88324b;

    /* JADX INFO: renamed from: c */
    public final Object f88325c;

    /* JADX INFO: renamed from: d */
    public final Object f88326d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f88327e;

    /* JADX WARN: Multi-variable type inference failed */
    public C25689t(C25672c c25672c, C25665X c25665x, List<C25672c.d<C25643A>> list, InterfaceC4289c interfaceC4289c, AbstractC0751f.a aVar) {
        String str;
        int i10;
        String strSubstring;
        int i11;
        int i12;
        C25672c c25672c2 = c25672c;
        C25665X c25665x2 = c25665x;
        this.f88323a = c25672c2;
        this.f88324b = list;
        EnumC8536m enumC8536m = EnumC8536m.NONE;
        int i13 = 9;
        this.f88325c = C8535l.m11030a(enumC8536m, new C4393z(this, i13));
        this.f88326d = C8535l.m11030a(enumC8536m, new C4344A(this, i13));
        C25672c c25672c3 = C25674e.f88279a;
        ArrayList arrayList = c25672c2.f88267d;
        C10085x c10085x = C10085x.f36819a;
        List listM14418E0 = arrayList != null ? C10083v.m14418E0(arrayList, new C25673d()) : c10085x;
        ArrayList arrayList2 = new ArrayList();
        C10073l c10073l = new C10073l();
        int size = listM14418E0.size();
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            C25694y c25694y = c25665x2.f88250b;
            if (i15 >= size) {
                while (true) {
                    str = c25672c2.f88265b;
                    if (i16 > str.length() || c10073l.isEmpty()) {
                        break;
                    }
                    C25672c.d dVar = (C25672c.d) c10073l.last();
                    T t9 = dVar.f88275a;
                    int i17 = dVar.f88277c;
                    arrayList2.add(new C25672c.d(i16, i17, t9));
                    while (!c10073l.isEmpty() && i17 == ((C25672c.d) c10073l.last()).f88277c) {
                        c10073l.removeLast();
                    }
                    i16 = i17;
                }
                if (i16 < str.length()) {
                    arrayList2.add(new C25672c.d(i16, str.length(), c25694y));
                }
                if (arrayList2.isEmpty()) {
                    i10 = 0;
                    arrayList2.add(new C25672c.d(0, 0, c25694y));
                } else {
                    i10 = 0;
                }
                ArrayList arrayList3 = new ArrayList(arrayList2.size());
                int size2 = arrayList2.size();
                int i18 = i10;
                while (i18 < size2) {
                    C25672c.d dVar2 = (C25672c.d) arrayList2.get(i18);
                    int i19 = dVar2.f88276b;
                    int i20 = dVar2.f88277c;
                    if (i19 != i20) {
                        strSubstring = str.substring(i19, i20);
                        C19981l.m26524f(strSubstring, "substring(...)");
                    } else {
                        strSubstring = "";
                    }
                    String str2 = str;
                    List listM32027a = C25674e.m32027a(c25672c2, i19, i20, new C2060J0(11));
                    C25672c c25672c4 = new C25672c(strSubstring, (List<? extends C25672c.d<? extends C25672c.a>>) (listM32027a == null ? c10085x : listM32027a));
                    C25694y c25694y2 = (C25694y) dVar2.f88275a;
                    if (c25694y2.f88339b == 0) {
                        c25694y2 = new C25694y(c25694y2.f88338a, c25694y.f88339b, c25694y2.f88340c, c25694y2.f88341d, c25694y2.f88342e, c25694y2.f88343f, c25694y2.f88344g, c25694y2.f88345h, c25694y2.f88346i);
                    }
                    C25665X c25665x3 = new C25665X(c25665x2.f88249a, c25694y.m32052a(c25694y2));
                    List<C25672c.d<? extends C25672c.a>> list2 = c25672c4.f88264a;
                    List<C25672c.d<? extends C25672c.a>> list3 = list2 == null ? c10085x : list2;
                    List<C25672c.d<C25643A>> list4 = this.f88324b;
                    ArrayList arrayList4 = new ArrayList(list4.size());
                    int size3 = list4.size();
                    int i21 = 0;
                    while (true) {
                        i11 = dVar2.f88276b;
                        if (i21 < size3) {
                            C25672c.d<C25643A> dVar3 = list4.get(i21);
                            List<C25672c.d<C25643A>> list5 = list4;
                            int i22 = dVar3.f88276b;
                            C25665X c25665x4 = c25665x3;
                            int i23 = dVar3.f88277c;
                            if (C25674e.m32028b(i11, i20, i22, i23)) {
                                int i24 = dVar3.f88276b;
                                if (i11 > i24 || i23 > i20) {
                                    C1235a.m2146a("placeholder can not overlap with paragraph.");
                                }
                                arrayList4.add(new C25672c.d(i24 - i11, i23 - i11, dVar3.f88275a));
                            }
                            i21++;
                            list4 = list5;
                            c25665x3 = c25665x4;
                        }
                    }
                    arrayList3.add(new C25691v(new C1868d(strSubstring, c25665x3, list3, arrayList4, aVar, interfaceC4289c), i11, i20));
                    i18++;
                    c25672c2 = c25672c;
                    c25665x2 = c25665x;
                    str = str2;
                    c10085x = c10085x;
                    arrayList2 = arrayList2;
                }
                this.f88327e = arrayList3;
                return;
            }
            C25672c.d dVar4 = (C25672c.d) listM14418E0.get(i15);
            C25672c.d dVarM32026a = C25672c.d.m32026a(dVar4, c25694y.m32052a((C25694y) dVar4.f88275a), i14, i14, 14);
            while (true) {
                i12 = dVarM32026a.f88276b;
                if (i16 >= i12 || c10073l.isEmpty()) {
                    break;
                }
                C25672c.d dVar5 = (C25672c.d) c10073l.last();
                int i25 = dVar5.f88277c;
                T t10 = dVar5.f88275a;
                if (i12 < i25) {
                    arrayList2.add(new C25672c.d(i16, i12, t10));
                    i16 = i12;
                } else {
                    arrayList2.add(new C25672c.d(i16, i25, t10));
                    while (true) {
                        boolean zIsEmpty = c10073l.isEmpty();
                        i16 = dVar5.f88277c;
                        if (zIsEmpty || i16 != ((C25672c.d) c10073l.last()).f88277c) {
                            break;
                        } else {
                            c10073l.removeLast();
                        }
                    }
                }
            }
            if (i16 < i12) {
                arrayList2.add(new C25672c.d(i16, i12, c25694y));
                i16 = i12;
            }
            C25672c.d dVar6 = (C25672c.d) c10073l.m14349u();
            T t11 = dVarM32026a.f88275a;
            int i26 = dVarM32026a.f88277c;
            if (dVar6 != null) {
                int i27 = dVar6.f88277c;
                T t12 = dVar6.f88275a;
                int i28 = dVar6.f88276b;
                if (i28 == i12 && i27 == i26) {
                    c10073l.removeLast();
                    c10073l.addLast(new C25672c.d(i12, i26, ((C25694y) t12).m32052a((C25694y) t11)));
                } else if (i28 == i27) {
                    arrayList2.add(new C25672c.d(i28, i27, t12));
                    c10073l.removeLast();
                    c10073l.addLast(new C25672c.d(i12, i26, t11));
                } else {
                    if (i27 < i26) {
                        throw new IllegalArgumentException();
                    }
                    c10073l.addLast(new C25672c.d(i12, i26, ((C25694y) t12).m32052a((C25694y) t11)));
                }
            } else {
                c10073l.addLast(new C25672c.d(i12, i26, t11));
            }
            i15++;
            listM14418E0 = listM14418E0;
            i14 = 0;
        }
    }

    @Override // p985z1.InterfaceC25692w
    /* JADX INFO: renamed from: a */
    public final boolean mo3106a() {
        ArrayList arrayList = this.f88327e;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((C25691v) arrayList.get(i10)).f88335a.mo3106a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p985z1.InterfaceC25692w
    /* JADX INFO: renamed from: b */
    public final float mo3107b() {
        return ((Number) this.f88326d.getValue()).floatValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p985z1.InterfaceC25692w
    /* JADX INFO: renamed from: c */
    public final float mo3108c() {
        return ((Number) this.f88325c.getValue()).floatValue();
    }
}
