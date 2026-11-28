package p354Qi;

import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.library3.C12960X0;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p106Ei.AbstractC1164r;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p127Fi.InterfaceC1441g;
import p168Hi.C2011e0;
import p168Hi.C2023o;
import p210Ji.C2939k;
import p291Ni.C4003B;
import p291Ni.C4013L;
import p291Ni.C4032s;
import p291Ni.C4037x;
import p333Pi.C4669b;
import p375Ri.AbstractC5448L;
import p375Ri.C5479v;
import p395Si.C6208a;
import p395Si.C6211d;
import p435Ui.InterfaceC6845f;
import p435Ui.InterfaceC6846g;
import p435Ui.InterfaceC6850k;
import p435Ui.InterfaceC6856q;
import p435Ui.InterfaceC6861v;
import p435Ui.InterfaceC6862w;
import p435Ui.InterfaceC6863x;
import p476Wi.C7511y;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23607z;
import p903uj.EnumC23588l0;

/* JADX INFO: renamed from: Qi.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4812b implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16068a = 0;

    /* JADX INFO: renamed from: b */
    public final C4819i f16069b;

    /* JADX INFO: renamed from: c */
    public final Object f16070c;

    public C4812b(C4819i c4819i, InterfaceC1441g interfaceC1441g) {
        this.f16069b = c4819i;
        this.f16070c = interfaceC1441g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r2v1, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [Ri.L, Ri.v] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [Pi.b] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [Hi.D, Hi.o, Pi.b] */
    /* JADX WARN: Type inference failed for: r8v20, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        int i10;
        boolean z10;
        InterfaceC1441g.a.C25963a c25963a;
        ?? r10;
        String str;
        ?? arrayList;
        ?? r22;
        InterfaceC6856q interfaceC6856q;
        Pair pair;
        switch (this.f16068a) {
            case 0:
                C4819i c4819i = this.f16069b;
                C19981l.m26525g(c4819i, "<this>");
                InterfaceC1441g additionalAnnotations = (InterfaceC1441g) this.f16070c;
                C19981l.m26525g(additionalAnnotations, "additionalAnnotations");
                return c4819i.f16106a.f16087q.m6094b((C4037x) c4819i.f16108c.getValue(), additionalAnnotations);
            default:
                ?? r11 = (C5479v) this.f16070c;
                Collection<InterfaceC6850k> collectionMo5246f = r11.f18674o.mo5246f();
                ArrayList arrayList2 = new ArrayList(collectionMo5246f.size());
                Iterator<InterfaceC6850k> it = collectionMo5246f.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    boolean z11 = false;
                    C4819i c4819i2 = r11.f18574b;
                    InterfaceC1138e interfaceC1138e = r11.f18673n;
                    if (!zHasNext) {
                        InterfaceC6846g interfaceC6846g = r11.f18674o;
                        boolean zMo5250l = interfaceC6846g.mo5250l();
                        InterfaceC1441g.a.C25963a c25963a2 = InterfaceC1441g.a.f4468a;
                        String str2 = "PROTECTED_AND_PACKAGE";
                        int i11 = 6;
                        C4819i c4819i3 = this.f16069b;
                        if (zMo5250l) {
                            C4669b c4669bM6922a1 = C4669b.m6922a1(interfaceC1138e, c25963a2, true, c4819i2.f16106a.f16080j.m4774a(interfaceC6846g));
                            ArrayList<InterfaceC6861v> arrayListMo5247h = interfaceC6846g.mo5247h();
                            ArrayList arrayList3 = new ArrayList(arrayListMo5247h.size());
                            C6208a c6208aM16706h = C12960X0.m16706h(EnumC23588l0.COMMON, false, null, 6);
                            ArrayList arrayList4 = arrayList3;
                            int i12 = 0;
                            for (InterfaceC6861v interfaceC6861v : arrayListMo5247h) {
                                AbstractC23607z abstractC23607zM8486d = c4819i2.f16109d.m8486d(interfaceC6861v.getType(), c6208aM16706h);
                                C4813c c4813c = c4819i2.f16106a;
                                C18167f name = interfaceC6861v.getName();
                                C2939k.a aVarM4774a = c4813c.f16080j.m4774a(interfaceC6861v);
                                ArrayList arrayList5 = arrayList4;
                                InterfaceC1441g.a.C25963a c25963a3 = c25963a2;
                                C6208a c6208a = c6208aM16706h;
                                C4669b c4669b = c4669bM6922a1;
                                arrayList5.add(new C2011e0(c4669b, null, i12, c25963a3, name, abstractC23607zM8486d, false, false, false, null, aVarM4774a));
                                i12++;
                                z11 = false;
                                i11 = 6;
                                c4669bM6922a1 = c4669b;
                                arrayList4 = arrayList5;
                                c25963a2 = c25963a3;
                                c6208aM16706h = c6208a;
                            }
                            c25963a = c25963a2;
                            boolean z12 = z11;
                            ArrayList arrayList6 = arrayList4;
                            z10 = true;
                            C2023o c2023o = c4669bM6922a1;
                            i10 = i11;
                            c2023o.mo3282U0(z12);
                            AbstractC1164r PROTECTED_AND_PACKAGE = interfaceC1138e.getVisibility();
                            C19981l.m26524f(PROTECTED_AND_PACKAGE, "getVisibility(...)");
                            if (PROTECTED_AND_PACKAGE.equals(C4032s.f13708b)) {
                                PROTECTED_AND_PACKAGE = C4032s.f13709c;
                                C19981l.m26524f(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
                            }
                            c2023o.m3350Y0(arrayList6, PROTECTED_AND_PACKAGE);
                            c2023o.mo3281T0(false);
                            c2023o.m3283V0(interfaceC1138e.mo1865m());
                            String strM9961a = C7511y.m9961a(c2023o, 2);
                            if (arrayList2.isEmpty()) {
                                arrayList2.add(c2023o);
                                c4819i3.f16106a.f16077g.getClass();
                            } else {
                                Iterator it2 = arrayList2.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        arrayList2.add(c2023o);
                                        c4819i3.f16106a.f16077g.getClass();
                                    }
                                } while (!C19981l.m26521c(C7511y.m9961a((InterfaceC1136d) it2.next(), 2), strM9961a));
                            }
                        } else {
                            i10 = 6;
                            z10 = true;
                            c25963a = c25963a2;
                        }
                        c4819i3.f16106a.f16094x.mo26894g(interfaceC1138e, arrayList2, c4819i3);
                        C4813c c4813c2 = c4819i3.f16106a;
                        boolean zIsEmpty = arrayList2.isEmpty();
                        List listM14391u = arrayList2;
                        if (zIsEmpty) {
                            boolean zMo5248j = interfaceC6846g.mo5248j();
                            interfaceC6846g.mo5243D();
                            if (zMo5248j) {
                                C4669b c4669bM6922a2 = C4669b.m6922a1(interfaceC1138e, c25963a, z10, c4819i2.f16106a.f16080j.m4774a(interfaceC6846g));
                                if (zMo5248j) {
                                    Collection<InterfaceC6856q> collectionMo5255v = interfaceC6846g.mo5255v();
                                    arrayList = new ArrayList(collectionMo5255v.size());
                                    C6208a c6208aM16706h2 = C12960X0.m16706h(EnumC23588l0.COMMON, z10, null, i10);
                                    ArrayList arrayList7 = new ArrayList();
                                    ArrayList arrayList8 = new ArrayList();
                                    for (Object obj : collectionMo5255v) {
                                        if (C19981l.m26521c(((InterfaceC6856q) obj).getName(), C4003B.f13624b)) {
                                            arrayList7.add(obj);
                                        } else {
                                            arrayList8.add(obj);
                                        }
                                    }
                                    Pair pair2 = new Pair(arrayList7, arrayList8);
                                    List list = (List) pair2.component1();
                                    List<InterfaceC6856q> list2 = (List) pair2.component2();
                                    list.size();
                                    InterfaceC6856q interfaceC6856q2 = (InterfaceC6856q) C10083v.m14448d0(list);
                                    C6211d c6211d = c4819i2.f16109d;
                                    if (interfaceC6856q2 != null) {
                                        InterfaceC6862w interfaceC6862wMo5227y = interfaceC6856q2.mo5227y();
                                        if (interfaceC6862wMo5227y instanceof InterfaceC6845f) {
                                            InterfaceC6845f interfaceC6845f = (InterfaceC6845f) interfaceC6862wMo5227y;
                                            pair = new Pair(c6211d.m8485c(interfaceC6845f, c6208aM16706h2, true), c6211d.m8486d(interfaceC6845f.mo5242u(), c6208aM16706h2));
                                        } else {
                                            pair = new Pair(c6211d.m8486d(interfaceC6862wMo5227y, c6208aM16706h2), null);
                                        }
                                        interfaceC6856q = interfaceC6856q2;
                                        C4669b c4669b2 = c4669bM6922a2;
                                        str = "getVisibility(...)";
                                        r11.m8108v(arrayList, c4669b2, 0, interfaceC6856q, (AbstractC23607z) pair.component1(), (AbstractC23607z) pair.component2());
                                        r10 = c4669b2;
                                    } else {
                                        list2 = list2;
                                        str = "getVisibility(...)";
                                        interfaceC6856q = interfaceC6856q2;
                                        r10 = c4669bM6922a2;
                                    }
                                    int i13 = interfaceC6856q != null ? 1 : 0;
                                    int i14 = 0;
                                    for (InterfaceC6856q interfaceC6856q3 : list2) {
                                        r11.m8108v(arrayList, r10, i14 + i13, interfaceC6856q3, c6211d.m8486d(interfaceC6856q3.mo5227y(), c6208aM16706h2), null);
                                        i14++;
                                    }
                                } else {
                                    r10 = c4669bM6922a2;
                                    str2 = "PROTECTED_AND_PACKAGE";
                                    str = "getVisibility(...)";
                                    arrayList = Collections.EMPTY_LIST;
                                }
                                r10.mo3282U0(false);
                                AbstractC1164r visibility = interfaceC1138e.getVisibility();
                                C19981l.m26524f(visibility, str);
                                if (visibility.equals(C4032s.f13708b)) {
                                    visibility = C4032s.f13709c;
                                    C19981l.m26524f(visibility, str2);
                                }
                                r10.m3350Y0(arrayList, visibility);
                                r10.mo3281T0(true);
                                r10.m3283V0(interfaceC1138e.mo1865m());
                                c4819i2.f16106a.f16077g.getClass();
                                r22 = r10;
                            } else {
                                r22 = 0;
                            }
                            listM14391u = C10076o.m14391u(r22);
                        }
                        return C10083v.m14426M0(c4813c2.f16088r.m9705c(c4819i3, listM14391u));
                    }
                    InterfaceC6850k next = it.next();
                    C4816f c4816fM1397i = C0767v.m1397i(c4819i2, next);
                    C4813c c4813c3 = c4819i2.f16106a;
                    C4669b c4669bM6922a3 = C4669b.m6922a1(interfaceC1138e, c4816fM1397i, false, c4813c3.f16080j.m4774a(next));
                    C4819i c4819i4 = new C4819i(c4813c3, new C4820j(c4819i2, c4669bM6922a3, next, interfaceC1138e.mo1230n().size()), c4819i2.f16108c);
                    AbstractC5448L.b bVarM8075u = AbstractC5448L.m8075u(c4819i4, c4669bM6922a3, next.mo5263g());
                    List<InterfaceC1143g0> listMo1230n = interfaceC1138e.mo1230n();
                    C19981l.m26524f(listMo1230n, "getDeclaredTypeParameters(...)");
                    List<InterfaceC1143g0> list3 = listMo1230n;
                    ArrayList typeParameters = next.getTypeParameters();
                    ArrayList arrayList9 = new ArrayList(C10077p.m14397A(typeParameters, 10));
                    Iterator it3 = typeParameters.iterator();
                    while (it3.hasNext()) {
                        InterfaceC1143g0 interfaceC1143g0Mo7093a = c4819i4.f16107b.mo7093a((InterfaceC6863x) it3.next());
                        C19981l.m26522d(interfaceC1143g0Mo7093a);
                        arrayList9.add(interfaceC1143g0Mo7093a);
                    }
                    c4669bM6922a3.m3351Z0(bVarM8075u.f18589a, C4013L.m6092a(next.getVisibility()), C10083v.m14465u0(arrayList9, list3));
                    c4669bM6922a3.mo3281T0(false);
                    c4669bM6922a3.mo3282U0(bVarM8075u.f18590b);
                    c4669bM6922a3.m3283V0(interfaceC1138e.mo1865m());
                    c4819i4.f16106a.f16077g.getClass();
                    arrayList2.add(c4669bM6922a3);
                }
                break;
        }
    }

    public C4812b(C4819i c4819i, C5479v c5479v) {
        this.f16070c = c5479v;
        this.f16069b = c4819i;
    }
}
