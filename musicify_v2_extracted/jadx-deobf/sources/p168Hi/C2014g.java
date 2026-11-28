package p168Hi;

import bi.C10076o;
import bi.C10077p;
import bi.C10085x;
import dj.C18167f;
import dj.C18168g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1157n0;
import p127Fi.InterfaceC1441g;
import p149Gj.C1723n;
import p234L0.C3408a;
import p659gj.C18788g;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21222a;
import p804oj.C21245a;
import p804oj.InterfaceC21249e;
import p804oj.InterfaceC21250f;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p903uj.C23551L;
import p903uj.C23586k0;
import p903uj.EnumC23596p0;
import p980yi.AbstractC25437E;
import p980yi.C25499y;
import sj.C23232w;
import tj.C23360c;

/* JADX INFO: renamed from: Hi.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2014g implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6559a;

    /* JADX INFO: renamed from: b */
    public final Object f6560b;

    public /* synthetic */ C2014g(Object obj, int i10) {
        this.f6559a = i10;
        this.f6560b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0075  */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC1136d interfaceC1136dMo1847b;
        List list;
        C23232w c23232w;
        C2005b0 c2005b0;
        Object obj = this.f6560b;
        switch (this.f6559a) {
            case 0:
                AbstractC2018j abstractC2018j = (AbstractC2018j) obj;
                abstractC2018j.getClass();
                C23232w c23232w2 = (C23232w) abstractC2018j;
                InterfaceC1138e interfaceC1138eMo1875r = c23232w2.mo1875r();
                C10085x c10085x = C10085x.f36819a;
                if (interfaceC1138eMo1875r == null) {
                    return c10085x;
                }
                Collection<InterfaceC1136d> collectionMo1224f = interfaceC1138eMo1875r.mo1224f();
                C19981l.m26524f(collectionMo1224f, "getConstructors(...)");
                ArrayList arrayList = new ArrayList();
                for (InterfaceC1136d interfaceC1136d : collectionMo1224f) {
                    C2005b0.a aVar = C2005b0.f6535k0;
                    C19981l.m26522d(interfaceC1136d);
                    aVar.getClass();
                    C23360c storageManager = abstractC2018j.f6568e;
                    C19981l.m26525g(storageManager, "storageManager");
                    C23586k0 c23586k0M29935d = c23232w2.mo1875r() == null ? null : C23586k0.m29935d(c23232w2.mo1874H());
                    if (c23586k0M29935d == null || (interfaceC1136dMo1847b = interfaceC1136d.mo1847b(c23586k0M29935d)) == null) {
                        c23232w = c23232w2;
                        c2005b0 = null;
                    } else {
                        InterfaceC1441g annotations = interfaceC1136d.getAnnotations();
                        InterfaceC1132b.a kind = interfaceC1136d.getKind();
                        C19981l.m26524f(kind, "getKind(...)");
                        InterfaceC1133b0 interfaceC1133b0Mo1225h = abstractC2018j.mo1225h();
                        C19981l.m26524f(interfaceC1133b0Mo1225h, "getSource(...)");
                        C2005b0 c2005b1 = new C2005b0(storageManager, abstractC2018j, interfaceC1136dMo1847b, null, annotations, kind, interfaceC1133b0Mo1225h);
                        List<InterfaceC1157n0> listMo1855g = interfaceC1136d.mo1855g();
                        if (listMo1855g == null) {
                            AbstractC1980D.m3274I0(28);
                            throw null;
                        }
                        C23586k0 c23586k0 = c23586k0M29935d;
                        ArrayList arrayListM3275P0 = AbstractC1980D.m3275P0(c2005b1, listMo1855g, c23586k0, false, false, null);
                        if (arrayListM3275P0 == null) {
                            c23232w = c23232w2;
                            c2005b0 = null;
                        } else {
                            AbstractC23547H abstractC23547HM29880c = C23551L.m29880c(C3408a.m5313r(interfaceC1136dMo1847b.getReturnType().mo29958K0()), c23232w2.mo1865m());
                            InterfaceC1127X interfaceC1127XMo1852L = interfaceC1136d.mo1852L();
                            InterfaceC1441g.a.C25963a c25963a = InterfaceC1441g.a.f4468a;
                            C1998W c1998wM24921h = interfaceC1127XMo1852L != null ? C18788g.m24921h(c2005b1, c23586k0.m29940h(interfaceC1127XMo1852L.getType(), EnumC23596p0.INVARIANT), c25963a) : null;
                            InterfaceC1138e interfaceC1138eMo1875r2 = c23232w2.mo1875r();
                            if (interfaceC1138eMo1875r2 != null) {
                                List<InterfaceC1127X> listMo1858w0 = interfaceC1136d.mo1858w0();
                                C19981l.m26524f(listMo1858w0, "getContextReceiverParameters(...)");
                                List<InterfaceC1127X> list2 = listMo1858w0;
                                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list2, 10));
                                int i10 = 0;
                                for (Object obj2 : list2) {
                                    int i11 = i10 + 1;
                                    if (i10 < 0) {
                                        C10076o.m14396z();
                                        throw null;
                                    }
                                    InterfaceC1127X interfaceC1127X = (InterfaceC1127X) obj2;
                                    AbstractC23607z abstractC23607zM29940h = c23586k0.m29940h(interfaceC1127X.getType(), EnumC23596p0.INVARIANT);
                                    InterfaceC21250f value = interfaceC1127X.getValue();
                                    C19981l.m26523e(value, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                                    C23232w c23232w3 = c23232w2;
                                    C21245a c21245a = new C21245a(interfaceC1138eMo1875r2, abstractC23607zM29940h, ((InterfaceC21249e) value).mo28022a());
                                    C1723n c1723n = C18168g.f58416a;
                                    arrayList2.add(new C1998W(interfaceC1138eMo1875r2, c21245a, c25963a, C18167f.m24182o(C18168g.f58417b + '_' + i10)));
                                    i10 = i11;
                                    c23232w2 = c23232w3;
                                }
                                list = arrayList2;
                            } else {
                                list = c10085x;
                            }
                            c23232w = c23232w2;
                            c2005b1.mo3278Q0(c1998wM24921h, null, list, abstractC2018j.mo1230n(), arrayListM3275P0, abstractC23547HM29880c, EnumC1106B.FINAL, abstractC2018j.f6569f);
                            c2005b0 = c2005b1;
                        }
                    }
                    if (c2005b0 != null) {
                        arrayList.add(c2005b0);
                    }
                    c23232w2 = c23232w;
                }
                return arrayList;
            default:
                C25499y c25499y = (C25499y) obj;
                InterfaceC20897l interfaceC20897lMo1228j0 = c25499y.getDescriptor().mo1228j0();
                C19981l.m26524f(interfaceC20897lMo1228j0, "getStaticScope(...)");
                return c25499y.m31580r(interfaceC20897lMo1228j0, AbstractC25437E.c.INHERITED);
        }
    }
}
