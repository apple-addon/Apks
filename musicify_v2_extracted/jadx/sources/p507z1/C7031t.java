package p507z1;

import D1.f;
import F1.a;
import H1.d;
import I.J0;
import O1.c;
import O4.A;
import O4.z;
import java.util.ArrayList;
import java.util.List;
import p020ai.l;
import p020ai.m;
import p042bi.C3148l;
import p042bi.v;
import p042bi.x;

/* JADX INFO: renamed from: z1.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7031t implements InterfaceC7034w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7015c f86405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<C7015c.d<A>> f86406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f86407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f86408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f86409e;

    /* JADX WARN: Multi-variable type inference failed */
    public C7031t(C7015c c7015c, X x10, List<C7015c.d<A>> list, c cVar, f.a aVar) {
        String str;
        int i10;
        String strSubstring;
        int i11;
        int i12;
        C7015c c7015c2 = c7015c;
        X x11 = x10;
        this.f86405a = c7015c2;
        this.f86406b = list;
        m mVar = m.NONE;
        int i13 = 9;
        this.f86407c = l.a(mVar, new z(this, i13));
        this.f86408d = l.a(mVar, new A(this, i13));
        C7015c c7015c3 = C7017e.f86361a;
        ArrayList arrayList = c7015c2.f86349d;
        x xVar = x.f36258a;
        List listE0 = arrayList != null ? v.E0(arrayList, new C7016d()) : xVar;
        ArrayList arrayList2 = new ArrayList();
        C3148l c3148l = new C3148l();
        int size = listE0.size();
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            C7036y c7036y = x11.f86332b;
            if (i15 >= size) {
                while (true) {
                    str = c7015c2.f86347b;
                    if (i16 > str.length() || c3148l.isEmpty()) {
                        break;
                    }
                    C7015c.d dVar = (C7015c.d) c3148l.last();
                    T t9 = dVar.f86357a;
                    int i17 = dVar.f86359c;
                    arrayList2.add(new C7015c.d(i16, i17, t9));
                    while (!c3148l.isEmpty() && i17 == ((C7015c.d) c3148l.last()).f86359c) {
                        c3148l.removeLast();
                    }
                    i16 = i17;
                }
                if (i16 < str.length()) {
                    arrayList2.add(new C7015c.d(i16, str.length(), c7036y));
                }
                if (arrayList2.isEmpty()) {
                    i10 = 0;
                    arrayList2.add(new C7015c.d(0, 0, c7036y));
                } else {
                    i10 = 0;
                }
                ArrayList arrayList3 = new ArrayList(arrayList2.size());
                int size2 = arrayList2.size();
                int i18 = i10;
                while (i18 < size2) {
                    C7015c.d dVar2 = (C7015c.d) arrayList2.get(i18);
                    int i19 = dVar2.f86358b;
                    int i20 = dVar2.f86359c;
                    if (i19 != i20) {
                        strSubstring = str.substring(i19, i20);
                        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                    } else {
                        strSubstring = "";
                    }
                    String str2 = str;
                    List listA = C7017e.a(c7015c2, i19, i20, new J0(11));
                    C7015c c7015c4 = new C7015c(strSubstring, (List<? extends C7015c.d<? extends C7015c.a>>) (listA == null ? xVar : listA));
                    C7036y c7036y2 = (C7036y) dVar2.f86357a;
                    if (c7036y2.f86421b == 0) {
                        c7036y2 = new C7036y(c7036y2.f86420a, c7036y.f86421b, c7036y2.f86422c, c7036y2.f86423d, c7036y2.f86424e, c7036y2.f86425f, c7036y2.f86426g, c7036y2.f86427h, c7036y2.f86428i);
                    }
                    X x12 = new X(x11.f86331a, c7036y.a(c7036y2));
                    List<C7015c.d<? extends C7015c.a>> list2 = c7015c4.f86346a;
                    List<C7015c.d<? extends C7015c.a>> list3 = list2 == null ? xVar : list2;
                    List<C7015c.d<A>> list4 = this.f86406b;
                    ArrayList arrayList4 = new ArrayList(list4.size());
                    int size3 = list4.size();
                    int i21 = 0;
                    while (true) {
                        i11 = dVar2.f86358b;
                        if (i21 < size3) {
                            C7015c.d<A> dVar3 = list4.get(i21);
                            List<C7015c.d<A>> list5 = list4;
                            int i22 = dVar3.f86358b;
                            X x13 = x12;
                            int i23 = dVar3.f86359c;
                            if (C7017e.b(i11, i20, i22, i23)) {
                                int i24 = dVar3.f86358b;
                                if (i11 > i24 || i23 > i20) {
                                    a.a("placeholder can not overlap with paragraph.");
                                }
                                arrayList4.add(new C7015c.d(i24 - i11, i23 - i11, dVar3.f86357a));
                            }
                            i21++;
                            list4 = list5;
                            x12 = x13;
                        }
                    }
                    arrayList3.add(new C7033v(new d(strSubstring, x12, list3, arrayList4, aVar, cVar), i11, i20));
                    i18++;
                    c7015c2 = c7015c;
                    x11 = x10;
                    str = str2;
                    xVar = xVar;
                    arrayList2 = arrayList2;
                }
                this.f86409e = arrayList3;
                return;
            }
            C7015c.d dVar4 = (C7015c.d) listE0.get(i15);
            C7015c.d dVarA = C7015c.d.a(dVar4, c7036y.a((C7036y) dVar4.f86357a), i14, i14, 14);
            while (true) {
                i12 = dVarA.f86358b;
                if (i16 >= i12 || c3148l.isEmpty()) {
                    break;
                }
                C7015c.d dVar5 = (C7015c.d) c3148l.last();
                int i25 = dVar5.f86359c;
                T t10 = dVar5.f86357a;
                if (i12 < i25) {
                    arrayList2.add(new C7015c.d(i16, i12, t10));
                    i16 = i12;
                } else {
                    arrayList2.add(new C7015c.d(i16, i25, t10));
                    while (true) {
                        boolean zIsEmpty = c3148l.isEmpty();
                        i16 = dVar5.f86359c;
                        if (zIsEmpty || i16 != ((C7015c.d) c3148l.last()).f86359c) {
                            break;
                        } else {
                            c3148l.removeLast();
                        }
                    }
                }
            }
            if (i16 < i12) {
                arrayList2.add(new C7015c.d(i16, i12, c7036y));
                i16 = i12;
            }
            C7015c.d dVar6 = (C7015c.d) c3148l.u();
            T t11 = dVarA.f86357a;
            int i26 = dVarA.f86359c;
            if (dVar6 != null) {
                int i27 = dVar6.f86359c;
                T t12 = dVar6.f86357a;
                int i28 = dVar6.f86358b;
                if (i28 == i12 && i27 == i26) {
                    c3148l.removeLast();
                    c3148l.addLast(new C7015c.d(i12, i26, ((C7036y) t12).a((C7036y) t11)));
                } else if (i28 == i27) {
                    arrayList2.add(new C7015c.d(i28, i27, t12));
                    c3148l.removeLast();
                    c3148l.addLast(new C7015c.d(i12, i26, t11));
                } else {
                    if (i27 < i26) {
                        throw new IllegalArgumentException();
                    }
                    c3148l.addLast(new C7015c.d(i12, i26, ((C7036y) t12).a((C7036y) t11)));
                }
            } else {
                c3148l.addLast(new C7015c.d(i12, i26, t11));
            }
            i15++;
            listE0 = listE0;
            i14 = 0;
        }
    }

    @Override // p507z1.InterfaceC7034w
    public final boolean a() {
        ArrayList arrayList = this.f86409e;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((C7033v) arrayList.get(i10)).f86417a.a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p507z1.InterfaceC7034w
    public final float b() {
        return ((Number) this.f86408d.getValue()).floatValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p507z1.InterfaceC7034w
    public final float c() {
        return ((Number) this.f86407c.getValue()).floatValue();
    }
}
