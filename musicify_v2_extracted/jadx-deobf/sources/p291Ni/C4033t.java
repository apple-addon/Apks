package p291Ni;

import bi.C10083v;
import dj.C18167f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p040Bi.AbstractC0422m;
import p040Bi.C0428s;
import p067D1.C0748c;
import p085Dj.C0906c;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p333Pi.C4672e;
import p333Pi.InterfaceC4670c;
import p476Wi.AbstractC7503q;
import p476Wi.C7486D;
import p476Wi.C7511y;
import p659gj.InterfaceC18790i;
import p738kj.C19955d;
import p754lj.EnumC20409c;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Ni.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4033t implements InterfaceC18790i {

    /* JADX INFO: renamed from: Ni.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m6116a(InterfaceC1130a superDescriptor, InterfaceC1130a subDescriptor) {
            C19981l.m26525g(superDescriptor, "superDescriptor");
            C19981l.m26525g(subDescriptor, "subDescriptor");
            if (!(subDescriptor instanceof C4672e) || !(superDescriptor instanceof InterfaceC1168v)) {
                return false;
            }
            C4672e c4672e = (C4672e) subDescriptor;
            c4672e.mo1855g().size();
            InterfaceC1168v interfaceC1168v = (InterfaceC1168v) superDescriptor;
            interfaceC1168v.mo1855g().size();
            List<InterfaceC1157n0> listMo1855g = c4672e.mo1846a().mo1855g();
            C19981l.m26524f(listMo1855g, "getValueParameters(...)");
            List<InterfaceC1157n0> listMo1855g2 = interfaceC1168v.mo1846a().mo1855g();
            C19981l.m26524f(listMo1855g2, "getValueParameters(...)");
            for (Pair pair : C10083v.m14439U0(listMo1855g, listMo1855g2)) {
                InterfaceC1157n0 interfaceC1157n0 = (InterfaceC1157n0) pair.component1();
                InterfaceC1157n0 interfaceC1157n1 = (InterfaceC1157n0) pair.component2();
                C19981l.m26522d(interfaceC1157n0);
                boolean z10 = m6117b((InterfaceC1168v) subDescriptor, interfaceC1157n0) instanceof AbstractC7503q.c;
                C19981l.m26522d(interfaceC1157n1);
                if (z10 != (m6117b(interfaceC1168v, interfaceC1157n1) instanceof AbstractC7503q.c)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:34:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:36:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:37:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:40:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:42:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:45:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:47:0x00fe  */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x010a, code lost:
        
            if (p738kj.C19955d.m26453g(r0).equals(p738kj.C19955d.m26453g(r2)) != false) goto L49;
         */
        /* JADX INFO: renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static AbstractC7503q m6117b(InterfaceC1168v f10, InterfaceC1157n0 interfaceC1157n0) {
            InterfaceC1150k interfaceC1150kMo1223d;
            InterfaceC1138e interfaceC1138e;
            InterfaceC1138e interfaceC1138e2;
            InterfaceC1168v interfaceC1168vM6105a;
            C19981l.m26525g(f10, "f");
            boolean zM26521c = C19981l.m26521c(f10.getName().m24185e(), "remove");
            C0906c c0906c = C0906c.f2980a;
            if (!zM26521c || f10.mo1855g().size() != 1 || (C19955d.m26457k(f10).mo1223d() instanceof InterfaceC4670c) || AbstractC0422m.m754A(f10)) {
                if (f10.mo1855g().size() == 1) {
                    interfaceC1150kMo1223d = f10.mo1223d();
                    if (interfaceC1150kMo1223d instanceof InterfaceC1138e) {
                        interfaceC1138e = (InterfaceC1138e) interfaceC1150kMo1223d;
                    } else {
                        interfaceC1138e = null;
                    }
                    if (interfaceC1138e != null) {
                        List<InterfaceC1157n0> listMo1855g = f10.mo1855g();
                        C19981l.m26524f(listMo1855g, "getValueParameters(...)");
                        InterfaceC1144h interfaceC1144hMo1235d = ((InterfaceC1157n0) C10083v.m14470z0(listMo1855g)).getType().mo25157n0().mo1235d();
                        interfaceC1138e2 = interfaceC1144hMo1235d instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo1235d : null;
                        if (interfaceC1138e2 != null) {
                            if (AbstractC0422m.m768u(interfaceC1138e) != null) {
                            }
                        }
                    }
                }
                AbstractC23607z type = interfaceC1157n0.getType();
                C19981l.m26524f(type, "getType(...)");
                return (AbstractC7503q) C0354c.m569m(type, C7486D.f25407k, c0906c);
            }
            List<InterfaceC1157n0> listMo1855g2 = f10.mo1846a().mo1855g();
            C19981l.m26524f(listMo1855g2, "getValueParameters(...)");
            AbstractC23607z type2 = ((InterfaceC1157n0) C10083v.m14470z0(listMo1855g2)).getType();
            C19981l.m26524f(type2, "getType(...)");
            C7486D c7486d = C7486D.f25407k;
            AbstractC7503q abstractC7503q = (AbstractC7503q) C0354c.m569m(type2, c7486d, c0906c);
            AbstractC7503q.c cVar = abstractC7503q instanceof AbstractC7503q.c ? (AbstractC7503q.c) abstractC7503q : null;
            if ((cVar != null ? cVar.f25483i : null) != EnumC20409c.INT || (interfaceC1168vM6105a = C4020g.m6105a(f10)) == null) {
                if (f10.mo1855g().size() == 1) {
                    interfaceC1150kMo1223d = f10.mo1223d();
                    if (interfaceC1150kMo1223d instanceof InterfaceC1138e) {
                        interfaceC1138e = (InterfaceC1138e) interfaceC1150kMo1223d;
                    } else {
                        interfaceC1138e = null;
                    }
                    if (interfaceC1138e != null) {
                        List<InterfaceC1157n0> listMo1855g3 = f10.mo1855g();
                        C19981l.m26524f(listMo1855g3, "getValueParameters(...)");
                        InterfaceC1144h interfaceC1144hMo1235d2 = ((InterfaceC1157n0) C10083v.m14470z0(listMo1855g3)).getType().mo25157n0().mo1235d();
                        if (interfaceC1144hMo1235d2 instanceof InterfaceC1138e) {
                        }
                        if (interfaceC1138e2 != null) {
                            if (AbstractC0422m.m768u(interfaceC1138e) != null) {
                            }
                        }
                    }
                }
                AbstractC23607z type3 = interfaceC1157n0.getType();
                C19981l.m26524f(type3, "getType(...)");
                return (AbstractC7503q) C0354c.m569m(type3, C7486D.f25407k, c0906c);
            }
            List<InterfaceC1157n0> listMo1855g4 = interfaceC1168vM6105a.mo1846a().mo1855g();
            C19981l.m26524f(listMo1855g4, "getValueParameters(...)");
            AbstractC23607z type4 = ((InterfaceC1157n0) C10083v.m14470z0(listMo1855g4)).getType();
            C19981l.m26524f(type4, "getType(...)");
            AbstractC7503q abstractC7503q2 = (AbstractC7503q) C0354c.m569m(type4, c7486d, c0906c);
            InterfaceC1150k interfaceC1150kMo1223d2 = interfaceC1168vM6105a.mo1223d();
            C19981l.m26524f(interfaceC1150kMo1223d2, "getContainingDeclaration(...)");
            if (!C19955d.m26454h(interfaceC1150kMo1223d2).equals(C0428s.a.f1492K.f58406a) || !(abstractC7503q2 instanceof AbstractC7503q.b) || !C19981l.m26521c(((AbstractC7503q.b) abstractC7503q2).f25482i, "java/lang/Object")) {
                if (f10.mo1855g().size() == 1) {
                    interfaceC1150kMo1223d = f10.mo1223d();
                    if (interfaceC1150kMo1223d instanceof InterfaceC1138e) {
                        interfaceC1138e = (InterfaceC1138e) interfaceC1150kMo1223d;
                    } else {
                        interfaceC1138e = null;
                    }
                    if (interfaceC1138e != null) {
                        List<InterfaceC1157n0> listMo1855g5 = f10.mo1855g();
                        C19981l.m26524f(listMo1855g5, "getValueParameters(...)");
                        InterfaceC1144h interfaceC1144hMo1235d3 = ((InterfaceC1157n0) C10083v.m14470z0(listMo1855g5)).getType().mo25157n0().mo1235d();
                        if (interfaceC1144hMo1235d3 instanceof InterfaceC1138e) {
                        }
                        if (interfaceC1138e2 != null) {
                            if (AbstractC0422m.m768u(interfaceC1138e) != null) {
                            }
                        }
                    }
                }
                AbstractC23607z type5 = interfaceC1157n0.getType();
                C19981l.m26524f(type5, "getType(...)");
                return (AbstractC7503q) C0354c.m569m(type5, C7486D.f25407k, c0906c);
            }
            AbstractC23607z type6 = interfaceC1157n0.getType();
            C19981l.m26524f(type6, "getType(...)");
            return (AbstractC7503q) C0354c.m569m(C0748c.m1379t(type6), C7486D.f25407k, c0906c);
        }
    }

    @Override // p659gj.InterfaceC18790i
    /* JADX INFO: renamed from: a */
    public final InterfaceC18790i.a mo6109a() {
        return InterfaceC18790i.a.CONFLICTS_ONLY;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f A[ADDED_TO_REGION] */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a2, code lost:
    
        if (kotlin.jvm.internal.C19981l.m26521c(r4, p476Wi.C7511y.m9961a(r0, 2)) != false) goto L45;
     */
    @Override // p659gj.InterfaceC18790i
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC18790i.b mo6110b(InterfaceC1130a superDescriptor, InterfaceC1130a subDescriptor, InterfaceC1138e interfaceC1138e) {
        InterfaceC1132b interfaceC1132bM6089c;
        boolean z10;
        InterfaceC1168v interfaceC1168v;
        C19981l.m26525g(superDescriptor, "superDescriptor");
        C19981l.m26525g(subDescriptor, "subDescriptor");
        if ((superDescriptor instanceof InterfaceC1132b) && (subDescriptor instanceof InterfaceC1168v) && !AbstractC0422m.m754A(subDescriptor)) {
            int i10 = C4020g.f13687l;
            InterfaceC1168v interfaceC1168v2 = (InterfaceC1168v) subDescriptor;
            C18167f name = interfaceC1168v2.getName();
            C19981l.m26524f(name, "getName(...)");
            if (C4020g.m6106b(name)) {
                interfaceC1132bM6089c = C4011J.m6089c((InterfaceC1132b) superDescriptor);
                z10 = superDescriptor instanceof InterfaceC1168v;
                if (z10) {
                    interfaceC1168v = (InterfaceC1168v) superDescriptor;
                } else {
                    interfaceC1168v = null;
                }
                if (interfaceC1168v == null) {
                    if (interfaceC1138e instanceof InterfaceC4670c) {
                        if (interfaceC1132bM6089c instanceof InterfaceC1168v) {
                            String strM9961a = C7511y.m9961a(interfaceC1168v2, 2);
                            InterfaceC1168v interfaceC1168vMo1846a = ((InterfaceC1168v) superDescriptor).mo1846a();
                            C19981l.m26524f(interfaceC1168vMo1846a, "getOriginal(...)");
                        }
                    }
                } else if (interfaceC1138e instanceof InterfaceC4670c) {
                    if (interfaceC1132bM6089c instanceof InterfaceC1168v) {
                        String strM9961a2 = C7511y.m9961a(interfaceC1168v2, 2);
                        InterfaceC1168v interfaceC1168vMo1846a2 = ((InterfaceC1168v) superDescriptor).mo1846a();
                        C19981l.m26524f(interfaceC1168vMo1846a2, "getOriginal(...)");
                    }
                }
                return InterfaceC18790i.b.INCOMPATIBLE;
            }
            ArrayList arrayList = C4012K.f13665a;
            C18167f name2 = interfaceC1168v2.getName();
            C19981l.m26524f(name2, "getName(...)");
            if (C4012K.f13674j.contains(name2)) {
                interfaceC1132bM6089c = C4011J.m6089c((InterfaceC1132b) superDescriptor);
                z10 = superDescriptor instanceof InterfaceC1168v;
                if (z10) {
                    interfaceC1168v = (InterfaceC1168v) superDescriptor;
                } else {
                    interfaceC1168v = null;
                }
                if ((interfaceC1168v == null && interfaceC1168v2.mo1967B0() == interfaceC1168v.mo1967B0()) || (interfaceC1132bM6089c != null && interfaceC1168v2.mo1967B0())) {
                    if ((interfaceC1138e instanceof InterfaceC4670c) && interfaceC1168v2.mo1970q0() == null && interfaceC1132bM6089c != null && !C4011J.m6090d(interfaceC1138e, interfaceC1132bM6089c)) {
                        if ((interfaceC1132bM6089c instanceof InterfaceC1168v) && z10 && C4020g.m6105a((InterfaceC1168v) interfaceC1132bM6089c) != null) {
                            String strM9961a3 = C7511y.m9961a(interfaceC1168v2, 2);
                            InterfaceC1168v interfaceC1168vMo1846a3 = ((InterfaceC1168v) superDescriptor).mo1846a();
                            C19981l.m26524f(interfaceC1168vMo1846a3, "getOriginal(...)");
                        }
                    }
                }
                return InterfaceC18790i.b.INCOMPATIBLE;
            }
        }
        return a.m6116a(superDescriptor, subDescriptor) ? InterfaceC18790i.b.INCOMPATIBLE : InterfaceC18790i.b.UNKNOWN;
    }
}
