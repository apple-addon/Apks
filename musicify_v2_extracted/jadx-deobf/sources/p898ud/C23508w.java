package p898ud;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import p035Bd.C0356e;
import p035Bd.C0358g;
import p674hd.InterfaceC18932b;
import p674hd.InterfaceC18935e;
import p674hd.InterfaceC18937g;
import p674hd.InterfaceC18949s;
import p798od.AbstractC21183a;
import p798od.AbstractC21189g;
import p798od.C21200r;
import p798od.C21201s;
import p798od.C21203u;
import p798od.EnumC21196n;
import p832qd.AbstractC22802g;

/* JADX INFO: renamed from: ud.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23508w {

    /* JADX INFO: renamed from: a */
    public final C21203u f78586a;

    /* JADX INFO: renamed from: c */
    public final boolean f78588c;

    /* JADX INFO: renamed from: d */
    public final AbstractC21189g f78589d;

    /* JADX INFO: renamed from: e */
    public final C23486a f78590e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC23485F<?> f78591f;

    /* JADX INFO: renamed from: g */
    public final AbstractC21183a f78592g;

    /* JADX INFO: renamed from: h */
    public final boolean f78593h;

    /* JADX INFO: renamed from: j */
    public boolean f78595j;

    /* JADX INFO: renamed from: k */
    public LinkedHashMap<String, C23509x> f78596k;

    /* JADX INFO: renamed from: l */
    public LinkedList<C23509x> f78597l;

    /* JADX INFO: renamed from: m */
    public LinkedList<AbstractC23492g> f78598m;

    /* JADX INFO: renamed from: n */
    public LinkedList<C23493h> f78599n;

    /* JADX INFO: renamed from: o */
    public LinkedList<AbstractC23492g> f78600o;

    /* JADX INFO: renamed from: p */
    public LinkedList<AbstractC23492g> f78601p;

    /* JADX INFO: renamed from: q */
    public HashSet<String> f78602q;

    /* JADX INFO: renamed from: r */
    public LinkedHashMap<Object, AbstractC23492g> f78603r;

    /* JADX INFO: renamed from: b */
    public final boolean f78587b = true;

    /* JADX INFO: renamed from: i */
    public final String f78594i = "set";

    /* JADX WARN: Code duplicated, block: B:17:0x0067  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5  */
    public C23508w(AbstractC21189g abstractC21189g, C21203u c21203u, C23486a c23486a) {
        InterfaceC23485F.a aVar;
        this.f78586a = c21203u;
        this.f78588c = c21203u.m29125g(EnumC21196n.USE_STD_BEAN_NAMING);
        this.f78589d = abstractC21189g;
        this.f78590e = c23486a;
        if (c21203u.m29125g(EnumC21196n.USE_ANNOTATIONS)) {
            this.f78593h = true;
            this.f78592g = c21203u.m29121c();
        } else {
            this.f78593h = false;
            this.f78592g = AbstractC23506u.f78579a;
        }
        Class<?> cls = abstractC21189g.f69047b;
        c21203u.f76003h.getClass();
        InterfaceC23485F.a aVar2 = InterfaceC23485F.a.f78479f;
        int i10 = AbstractC22802g.f75998l;
        if ((c21203u.f75994a & i10) != i10) {
            if (c21203u.m29125g(EnumC21196n.AUTO_DETECT_FIELDS)) {
                aVar = aVar2;
            } else {
                InterfaceC18935e.b bVar = InterfaceC18935e.b.NONE;
                if (bVar == InterfaceC18935e.b.DEFAULT) {
                    aVar2.getClass();
                    bVar = aVar2.f78484e;
                }
                InterfaceC18935e.b bVar2 = bVar;
                if (aVar2.f78484e == bVar2) {
                    aVar = aVar2;
                } else {
                    aVar = new InterfaceC23485F.a(aVar2.f78480a, aVar2.f78481b, aVar2.f78482c, aVar2.f78483d, bVar2);
                }
            }
            if (!c21203u.m29125g(EnumC21196n.AUTO_DETECT_GETTERS)) {
                InterfaceC18935e.b bVar3 = InterfaceC18935e.b.NONE;
                if (bVar3 == InterfaceC18935e.b.DEFAULT) {
                    aVar.getClass();
                    bVar3 = aVar2.f78480a;
                }
                InterfaceC18935e.b bVar4 = bVar3;
                if (aVar.f78480a != bVar4) {
                    aVar = new InterfaceC23485F.a(bVar4, aVar.f78481b, aVar.f78482c, aVar.f78483d, aVar.f78484e);
                }
            }
            if (!c21203u.m29125g(EnumC21196n.AUTO_DETECT_IS_GETTERS)) {
                InterfaceC18935e.b bVar5 = InterfaceC18935e.b.NONE;
                if (bVar5 == InterfaceC18935e.b.DEFAULT) {
                    aVar.getClass();
                    bVar5 = aVar2.f78481b;
                }
                InterfaceC18935e.b bVar6 = bVar5;
                if (aVar.f78481b != bVar6) {
                    aVar = new InterfaceC23485F.a(aVar.f78480a, bVar6, aVar.f78482c, aVar.f78483d, aVar.f78484e);
                }
            }
            if (!c21203u.m29125g(EnumC21196n.AUTO_DETECT_SETTERS)) {
                InterfaceC18935e.b bVar7 = InterfaceC18935e.b.NONE;
                if (bVar7 == InterfaceC18935e.b.DEFAULT) {
                    aVar.getClass();
                    bVar7 = aVar2.f78482c;
                }
                InterfaceC18935e.b bVar8 = bVar7;
                if (aVar.f78482c != bVar8) {
                    aVar = new InterfaceC23485F.a(aVar.f78480a, aVar.f78481b, bVar8, aVar.f78483d, aVar.f78484e);
                }
            }
            if (c21203u.m29125g(EnumC21196n.AUTO_DETECT_CREATORS)) {
                aVar2 = aVar;
            } else {
                InterfaceC18935e.b bVar9 = InterfaceC18935e.b.NONE;
                if (bVar9 == InterfaceC18935e.b.DEFAULT) {
                    aVar.getClass();
                    bVar9 = aVar2.f78483d;
                }
                InterfaceC18935e.b bVar10 = bVar9;
                if (aVar.f78483d == bVar10) {
                    aVar2 = aVar;
                } else {
                    aVar2 = new InterfaceC23485F.a(aVar.f78480a, aVar.f78481b, aVar.f78482c, bVar10, aVar.f78484e);
                }
            }
        }
        this.f78591f = c21203u.m29121c().mo27905b(c23486a, aVar2);
    }

    /* JADX INFO: renamed from: e */
    public static void m29797e(C23509x c23509x, LinkedList linkedList) {
        if (linkedList != null) {
            String str = c23509x.f78609f.f69077a;
            int size = linkedList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((C23509x) linkedList.get(i10)).f78609f.f69077a.equals(str)) {
                    linkedList.set(i10, c23509x);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29798a(LinkedHashMap linkedHashMap, C23496k c23496k) {
        C23509x c23509xM29801d;
        InterfaceC18937g.a aVarMo27908d;
        AbstractC21183a abstractC21183a = this.f78592g;
        String strMo27913i = abstractC21183a.mo27913i(c23496k);
        if (strMo27913i == null) {
            strMo27913i = "";
        }
        C21200r c21200rMo27918n = abstractC21183a.mo27918n(c23496k);
        boolean z10 = (c21200rMo27918n == null || c21200rMo27918n.m27955c()) ? false : true;
        C21203u c21203u = this.f78586a;
        if (!z10) {
            if (strMo27913i.isEmpty() || (aVarMo27908d = abstractC21183a.mo27908d(c21203u, c23496k.f78535d)) == null || aVarMo27908d == InterfaceC18937g.a.DISABLED) {
                return;
            } else {
                c21200rMo27918n = C21200r.m27953a(strMo27913i);
            }
        }
        C21200r c21200r = c21200rMo27918n;
        if (z10 && strMo27913i.isEmpty()) {
            String str = c21200r.f69077a;
            c23509xM29801d = (C23509x) linkedHashMap.get(str);
            if (c23509xM29801d == null) {
                C23509x c23509x = new C23509x(c21203u, this.f78592g, this.f78587b, c21200r, c21200r);
                linkedHashMap.put(str, c23509x);
                c23509xM29801d = c23509x;
            }
        } else {
            c23509xM29801d = m29801d(linkedHashMap, strMo27913i);
        }
        C23509x c23509x2 = c23509xM29801d;
        c23509x2.f78611h = new C23509x.e<>(c23496k, c23509x2.f78611h, c21200r, z10, true, false);
        this.f78597l.add(c23509x2);
    }

    /* JADX INFO: renamed from: b */
    public final void m29799b(String str) {
        if (this.f78587b) {
            return;
        }
        if (this.f78602q == null) {
            this.f78602q = new HashSet<>();
        }
        this.f78602q.add(str);
    }

    /* JADX INFO: renamed from: c */
    public final void m29800c(InterfaceC18932b.a aVar, AbstractC23492g abstractC23492g) {
        if (aVar == null) {
            return;
        }
        if (this.f78603r == null) {
            this.f78603r = new LinkedHashMap<>();
        }
        LinkedHashMap<Object, AbstractC23492g> linkedHashMap = this.f78603r;
        Object obj = aVar.f60755a;
        AbstractC23492g abstractC23492gPut = linkedHashMap.put(obj, abstractC23492g);
        if (abstractC23492gPut == null || abstractC23492gPut.getClass() != abstractC23492g.getClass()) {
            return;
        }
        throw new IllegalArgumentException("Duplicate injectable value with id '" + String.valueOf(obj) + "' (of type " + obj.getClass().getName() + ")");
    }

    /* JADX INFO: renamed from: d */
    public final C23509x m29801d(LinkedHashMap linkedHashMap, String str) {
        C23509x c23509x = (C23509x) linkedHashMap.get(str);
        if (c23509x != null) {
            return c23509x;
        }
        C21200r c21200rM27953a = C21200r.m27953a(str);
        C23509x c23509x2 = new C23509x(this.f78586a, this.f78592g, this.f78587b, c21200rM27953a, c21200rM27953a);
        linkedHashMap.put(str, c23509x2);
        return c23509x2;
    }

    /* JADX WARN: Code duplicated, block: B:173:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:405:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:407:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:436:0x0775  */
    /* JADX WARN: Code duplicated, block: B:447:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:450:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:451:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:456:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:459:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:463:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:467:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:471:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:475:0x0806  */
    /* JADX WARN: Code duplicated, block: B:478:0x0814 A[LOOP:15: B:476:0x080e->B:478:0x0814, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:481:0x082a  */
    /* JADX WARN: Code duplicated, block: B:482:0x0831  */
    /* JADX WARN: Code duplicated, block: B:489:0x0843  */
    /* JADX WARN: Code duplicated, block: B:491:0x0849  */
    /* JADX WARN: Code duplicated, block: B:492:0x084f  */
    /* JADX WARN: Code duplicated, block: B:496:0x0864 A[LOOP:16: B:494:0x085e->B:496:0x0864, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:499:0x087a  */
    /* JADX WARN: Code duplicated, block: B:501:0x087e  */
    /* JADX WARN: Code duplicated, block: B:503:0x0888  */
    /* JADX WARN: Code duplicated, block: B:506:0x0896  */
    /* JADX WARN: Code duplicated, block: B:510:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:514:0x08b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:515:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:518:0x08cc A[LOOP:19: B:516:0x08c6->B:518:0x08cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:523:0x08e8  */
    /* JADX WARN: Code duplicated, block: B:629:0x07fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x08b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x08a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:? A[LOOP:18: B:504:0x0890->B:637:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x08f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x08e2 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:405:0x06dc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:499:0x087a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final void m29802f() {
        InterfaceC23485F<?> interfaceC23485F;
        AbstractC21183a abstractC21183a;
        C21201s c21201s;
        Boolean boolMo27883G;
        boolean zBooleanValue;
        String[] strArrMo27882F;
        int size;
        Map<? extends Object, ? extends Object> linkedHashMap;
        LinkedHashMap linkedHashMap2;
        Collection<C23509x> collectionValues;
        String strMo608t;
        TreeMap treeMap;
        int i10;
        C23509x c23509x;
        Iterator<Map.Entry<String, C23509x>> it;
        C23509x.e<C23490e> eVarM29818b;
        C23509x.e<C23493h> eVarM29818b2;
        C23509x.e<C23493h> eVarM29818b3;
        C23509x.e<C23496k> eVarM29818b4;
        C23509x[] c23509xArr;
        int i11;
        C21200r c21200r;
        String strMo27958c;
        C23509x c23509x2;
        C23509x.e<C23496k> eVar;
        C23509x.e<C23493h> eVar2;
        C23509x.e<C23490e> eVar3;
        C23509x.e<C23493h> eVar4;
        InterfaceC18949s.a aVarMo27924t;
        C23509x.e<C23493h> eVar5;
        C23509x.e<C23490e> eVar6;
        C23509x.e<C23496k> eVar7;
        C23509x.e<C23493h> eVar8;
        boolean z10;
        int i12;
        String strMo27913i;
        boolean zM25138a;
        String strMo27913i2;
        boolean z11;
        C21200r c21200r2;
        boolean z12;
        boolean zM25138a2;
        boolean z13;
        boolean z14;
        boolean z15;
        int i13 = 1;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        C21203u c21203u = this.f78586a;
        boolean z16 = this.f78587b;
        boolean z17 = (z16 || c21203u.m29125g(EnumC21196n.ALLOW_FINAL_FIELDS_AS_MUTATORS)) ? false : true;
        boolean zM29125g = c21203u.m29125g(EnumC21196n.PROPAGATE_TRANSIENT_MARKER);
        C23486a c23486a = this.f78590e;
        Iterator it2 = c23486a.m29756i1().iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            interfaceC23485F = this.f78591f;
            abstractC21183a = this.f78592g;
            if (!zHasNext) {
                break;
            }
            C23490e c23490e = (C23490e) it2.next();
            String strMo27913i3 = abstractC21183a.mo27913i(c23490e);
            Boolean bool = Boolean.TRUE;
            if (bool.equals(abstractC21183a.mo27895S(c23490e))) {
                if (this.f78601p == null) {
                    this.f78601p = new LinkedList<>();
                }
                this.f78601p.add(c23490e);
            } else if (bool.equals(abstractC21183a.mo27894R(c23490e))) {
                if (this.f78600o == null) {
                    this.f78600o = new LinkedList<>();
                }
                this.f78600o.add(c23490e);
            } else {
                if (strMo27913i3 == null) {
                    strMo27913i3 = c23490e.f78513d.getName();
                }
                C21200r c21200rMo27919o = z16 ? abstractC21183a.mo27919o(c23490e) : abstractC21183a.mo27918n(c23490e);
                boolean z18 = c21200rMo27919o != null;
                if (z18 && c21200rMo27919o.m27955c()) {
                    c21200rMo27919o = C21200r.m27954b(strMo27913i3, null);
                    z13 = false;
                } else {
                    z13 = z18;
                }
                C21200r c21200r3 = c21200rMo27919o;
                boolean zM25138a3 = c21200r3 != null;
                if (!zM25138a3) {
                    InterfaceC23485F.a aVar = (InterfaceC23485F.a) interfaceC23485F;
                    aVar.getClass();
                    zM25138a3 = aVar.f78484e.m25138a(c23490e.f78513d);
                }
                boolean zMo27898V = abstractC21183a.mo27898V(c23490e);
                if (!Modifier.isTransient(c23490e.f78513d.getModifiers()) || z18) {
                    z14 = zM25138a3;
                    z15 = zMo27898V;
                } else {
                    z15 = zM29125g ? true : zMo27898V;
                    z14 = false;
                }
                if (!z17 || c21200r3 != null || z15 || !Modifier.isFinal(c23490e.f78513d.getModifiers())) {
                    C23509x c23509xM29801d = m29801d(linkedHashMap3, strMo27913i3);
                    c23509xM29801d.f78610g = new C23509x.e<>(c23490e, c23509xM29801d.f78610g, c21200r3, z13, z14, z15);
                }
            }
        }
        for (C23493h c23493h : c23486a.m29757j1()) {
            int length = c23493h.m29772r1().length;
            Method method = c23493h.f78524e;
            boolean z19 = this.f78588c;
            if (length == 0) {
                Class<?> returnType = method.getReturnType();
                if (returnType != Void.TYPE && returnType != Void.class) {
                    Boolean bool2 = Boolean.TRUE;
                    if (bool2.equals(abstractC21183a.mo27892P(c23493h))) {
                        if (this.f78598m == null) {
                            this.f78598m = new LinkedList<>();
                        }
                        this.f78598m.add(c23493h);
                    } else if (bool2.equals(abstractC21183a.mo27895S(c23493h))) {
                        if (this.f78601p == null) {
                            this.f78601p = new LinkedList<>();
                        }
                        this.f78601p.add(c23493h);
                    } else {
                        C21200r c21200rMo27919o2 = abstractC21183a.mo27919o(c23493h);
                        int i14 = c21200rMo27919o2 != null ? i13 : 0;
                        if (i14 == 0) {
                            strMo27913i2 = abstractC21183a.mo27913i(c23493h);
                            if (strMo27913i2 == null) {
                                strMo27913i2 = C0356e.m575d(c23493h, method.getName(), z19);
                            }
                            if (strMo27913i2 == null) {
                                strMo27913i2 = C0356e.m574c(c23493h, method.getName(), z19);
                                if (strMo27913i2 != null) {
                                    InterfaceC23485F.a aVar2 = (InterfaceC23485F.a) interfaceC23485F;
                                    aVar2.getClass();
                                    zM25138a2 = aVar2.f78481b.m25138a(method);
                                }
                            } else {
                                InterfaceC23485F.a aVar3 = (InterfaceC23485F.a) interfaceC23485F;
                                aVar3.getClass();
                                zM25138a2 = aVar3.f78480a.m25138a(method);
                            }
                            c21200r2 = c21200rMo27919o2;
                            z12 = i14;
                            z11 = zM25138a2;
                        } else {
                            strMo27913i2 = abstractC21183a.mo27913i(c23493h);
                            if (strMo27913i2 == null) {
                                String name = method.getName();
                                String strM574c = C0356e.m574c(c23493h, name, z19);
                                strMo27913i2 = strM574c == null ? C0356e.m575d(c23493h, name, z19) : strM574c;
                            }
                            if (strMo27913i2 == null) {
                                strMo27913i2 = method.getName();
                            }
                            if (c21200rMo27919o2.m27955c()) {
                                c21200rMo27919o2 = C21200r.m27954b(strMo27913i2, null);
                                i14 = 0;
                            }
                            z11 = i13;
                            c21200r2 = c21200rMo27919o2;
                            z12 = i14;
                        }
                        boolean zMo27898V2 = abstractC21183a.mo27898V(c23493h);
                        C23509x c23509xM29801d2 = m29801d(linkedHashMap3, strMo27913i2);
                        c23509xM29801d2.f78612j = new C23509x.e<>(c23493h, c23509xM29801d2.f78612j, c21200r2, z12, z11, zMo27898V2);
                    }
                }
                i12 = i13;
            } else if (length == i13) {
                C21200r c21200rMo27918n = abstractC21183a == null ? null : abstractC21183a.mo27918n(c23493h);
                int i15 = c21200rMo27918n != null ? i13 : 0;
                String str = this.f78594i;
                if (i15 == 0) {
                    String strMo27913i4 = abstractC21183a == null ? null : abstractC21183a.mo27913i(c23493h);
                    i12 = i13;
                    if (strMo27913i4 == null) {
                        String name2 = method.getName();
                        strMo27913i4 = name2.startsWith(str) ? z19 ? C0356e.m576e(str.length(), name2) : C0356e.m573b(str.length(), name2) : null;
                    }
                    if (strMo27913i4 != null) {
                        InterfaceC23485F.a aVar4 = (InterfaceC23485F.a) interfaceC23485F;
                        aVar4.getClass();
                        zM25138a = aVar4.f78482c.m25138a(method);
                        strMo27913i = strMo27913i4;
                    }
                } else {
                    i12 = i13;
                    strMo27913i = abstractC21183a == null ? null : abstractC21183a.mo27913i(c23493h);
                    if (strMo27913i == null) {
                        String name3 = method.getName();
                        strMo27913i = name3.startsWith(str) ? z19 ? C0356e.m576e(str.length(), name3) : C0356e.m573b(str.length(), name3) : null;
                    }
                    if (strMo27913i == null) {
                        strMo27913i = method.getName();
                    }
                    if (c21200rMo27918n.m27955c()) {
                        c21200rMo27918n = C21200r.m27954b(strMo27913i, null);
                        i15 = 0;
                    }
                    zM25138a = i12;
                }
                C21200r c21200r4 = c21200rMo27918n;
                boolean z20 = i15;
                boolean zMo27898V3 = abstractC21183a == null ? false : abstractC21183a.mo27898V(c23493h);
                C23509x c23509xM29801d3 = m29801d(linkedHashMap3, strMo27913i);
                c23509xM29801d3.f78613k = new C23509x.e<>(c23493h, c23509xM29801d3.f78613k, c21200r4, z20, zM25138a, zMo27898V3);
            } else {
                i12 = i13;
                if (length == 2 && abstractC21183a != null && Boolean.TRUE.equals(abstractC21183a.mo27894R(c23493h))) {
                    if (this.f78599n == null) {
                        this.f78599n = new LinkedList<>();
                    }
                    this.f78599n.add(c23493h);
                }
            }
            i13 = i12;
        }
        int i16 = i13;
        Boolean boolValueOf = c23486a.f78486H;
        if (boolValueOf == null) {
            Annotation[] annotationArr = C0358g.f1227a;
            Class<?> cls = c23486a.f78488c;
            if (Modifier.isStatic(cls.getModifiers())) {
                z10 = 0;
            } else if ((C0358g.m590n(cls) ? null : cls.getEnclosingClass()) != null) {
                z10 = i16;
            } else {
                z10 = 0;
            }
            boolValueOf = Boolean.valueOf(z10);
            c23486a.f78486H = boolValueOf;
        }
        if (!boolValueOf.booleanValue() && this.f78593h) {
            for (C23488c c23488c : c23486a.m29755h1().f78500b) {
                if (this.f78597l == null) {
                    this.f78597l = new LinkedList<>();
                }
                int length2 = c23488c.f78507e.getParameterTypes().length;
                for (int i17 = 0; i17 < length2; i17++) {
                    m29798a(linkedHashMap3, c23488c.m29775o1(i17));
                }
            }
            for (C23493h c23493h2 : c23486a.m29755h1().f78501c) {
                if (this.f78597l == null) {
                    this.f78597l = new LinkedList<>();
                }
                int length3 = c23493h2.m29772r1().length;
                for (int i18 = 0; i18 < length3; i18++) {
                    m29798a(linkedHashMap3, c23493h2.m29775o1(i18));
                }
            }
        }
        for (AbstractC23492g abstractC23492g : c23486a.m29756i1()) {
            m29800c(abstractC21183a.mo27914j(abstractC23492g), abstractC23492g);
        }
        for (C23493h c23493h3 : c23486a.m29757j1()) {
            int i19 = i16;
            if (c23493h3.m29772r1().length != i19) {
                i16 = i19;
            } else {
                m29800c(abstractC21183a.mo27914j(c23493h3), c23493h3);
                i16 = 1;
            }
        }
        Iterator<C23509x> it3 = linkedHashMap3.values().iterator();
        while (it3.hasNext()) {
            C23509x next = it3.next();
            if (!C23509x.m29806C(next.f78610g) && !C23509x.m29806C(next.f78612j) && !C23509x.m29806C(next.f78613k) && !C23509x.m29806C(next.f78611h)) {
                it3.remove();
            } else if (C23509x.m29805B(next.f78610g) || C23509x.m29805B(next.f78612j) || C23509x.m29805B(next.f78613k) || C23509x.m29805B(next.f78611h)) {
                if (next.mo612x()) {
                    C23509x.e<C23490e> eVarM29820d = next.f78610g;
                    if (eVarM29820d != null) {
                        eVarM29820d = eVarM29820d.m29820d();
                    }
                    next.f78610g = eVarM29820d;
                    C23509x.e<C23493h> eVarM29820d2 = next.f78612j;
                    if (eVarM29820d2 != null) {
                        eVarM29820d2 = eVarM29820d2.m29820d();
                    }
                    next.f78612j = eVarM29820d2;
                    C23509x.e<C23493h> eVarM29820d3 = next.f78613k;
                    if (eVarM29820d3 != null) {
                        eVarM29820d3 = eVarM29820d3.m29820d();
                    }
                    next.f78613k = eVarM29820d3;
                    C23509x.e<C23496k> eVarM29820d4 = next.f78611h;
                    if (eVarM29820d4 != null) {
                        eVarM29820d4 = eVarM29820d4.m29820d();
                    }
                    next.f78611h = eVarM29820d4;
                    if (!next.mo29786a()) {
                        m29799b(next.mo608t());
                    }
                } else {
                    it3.remove();
                    m29799b(next.mo608t());
                }
            }
        }
        boolean zM29125g2 = c21203u.m29125g(EnumC21196n.INFER_PROPERTY_MUTATORS);
        for (C23509x c23509x3 : linkedHashMap3.values()) {
            InterfaceC18949s.a aVar5 = InterfaceC18949s.a.AUTO;
            boolean z21 = c23509x3.f78605b;
            AbstractC21183a abstractC21183a2 = c23509x3.f78607d;
            if (abstractC21183a2 == null || (!z21 ? ((eVar = c23509x3.f78611h) == null || (aVarMo27924t = abstractC21183a2.mo27924t(eVar.f78620a)) == null || aVarMo27924t == aVar5) && (((eVar2 = c23509x3.f78613k) == null || (aVarMo27924t = abstractC21183a2.mo27924t(eVar2.f78620a)) == null || aVarMo27924t == aVar5) && (((eVar3 = c23509x3.f78610g) == null || (aVarMo27924t = abstractC21183a2.mo27924t(eVar3.f78620a)) == null || aVarMo27924t == aVar5) && ((eVar4 = c23509x3.f78612j) == null || (aVarMo27924t = abstractC21183a2.mo27924t(eVar4.f78620a)) == null || aVarMo27924t == aVar5))) : ((eVar5 = c23509x3.f78612j) == null || (aVarMo27924t = abstractC21183a2.mo27924t(eVar5.f78620a)) == null || aVarMo27924t == aVar5) && (((eVar6 = c23509x3.f78610g) == null || (aVarMo27924t = abstractC21183a2.mo27924t(eVar6.f78620a)) == null || aVarMo27924t == aVar5) && (((eVar7 = c23509x3.f78611h) == null || (aVarMo27924t = abstractC21183a2.mo27924t(eVar7.f78620a)) == null || aVarMo27924t == aVar5) && ((eVar8 = c23509x3.f78613k) == null || (aVarMo27924t = abstractC21183a2.mo27924t(eVar8.f78620a)) == null || aVarMo27924t == aVar5))))) {
                aVarMo27924t = null;
            }
            if (aVarMo27924t != null) {
                aVar5 = aVarMo27924t;
            }
            int i20 = C23509x.a.f78616a[aVar5.ordinal()];
            if (i20 == 1) {
                c23509x3.f78613k = null;
                c23509x3.f78611h = null;
                if (!z21) {
                    c23509x3.f78610g = null;
                }
            } else if (i20 != 2) {
                if (i20 != 3) {
                    C23509x.e<C23493h> eVarM29821e = c23509x3.f78612j;
                    if (eVarM29821e != null) {
                        eVarM29821e = eVarM29821e.m29821e();
                    }
                    c23509x3.f78612j = eVarM29821e;
                    C23509x.e<C23496k> eVarM29821e2 = c23509x3.f78611h;
                    if (eVarM29821e2 != null) {
                        eVarM29821e2 = eVarM29821e2.m29821e();
                    }
                    c23509x3.f78611h = eVarM29821e2;
                    if (!zM29125g2 || c23509x3.f78612j == null) {
                        C23509x.e<C23490e> eVarM29821e3 = c23509x3.f78610g;
                        if (eVarM29821e3 != null) {
                            eVarM29821e3 = eVarM29821e3.m29821e();
                        }
                        c23509x3.f78610g = eVarM29821e3;
                        C23509x.e<C23493h> eVarM29821e4 = c23509x3.f78613k;
                        if (eVarM29821e4 != null) {
                            eVarM29821e4 = eVarM29821e4.m29821e();
                        }
                        c23509x3.f78613k = eVarM29821e4;
                    }
                } else {
                    c23509x3.f78612j = null;
                    if (z21) {
                        c23509x3.f78610g = null;
                    }
                }
            }
            if (aVar5 == InterfaceC18949s.a.READ_ONLY) {
                m29799b(c23509x3.mo608t());
            }
        }
        Iterator<Map.Entry<String, C23509x>> it4 = linkedHashMap3.entrySet().iterator();
        LinkedList<C23509x> linkedList = null;
        while (it4.hasNext()) {
            C23509x value = it4.next().getValue();
            Set setM29808F = C23509x.m29808F(value.f78611h, C23509x.m29808F(value.f78613k, C23509x.m29808F(value.f78612j, C23509x.m29808F(value.f78610g, null))));
            if (setM29808F == null) {
                setM29808F = Collections.EMPTY_SET;
            }
            if (!setM29808F.isEmpty()) {
                it4.remove();
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                if (setM29808F.size() == 1) {
                    linkedList.add(new C23509x(value, (C21200r) setM29808F.iterator().next()));
                } else {
                    HashMap map = new HashMap();
                    Set set = setM29808F;
                    value.m29813E(set, map, value.f78610g);
                    value.m29813E(set, map, value.f78612j);
                    value.m29813E(set, map, value.f78613k);
                    value.m29813E(set, map, value.f78611h);
                    linkedList.addAll(map.values());
                }
            }
        }
        if (linkedList != null) {
            for (C23509x c23509x4 : linkedList) {
                String strMo608t2 = c23509x4.mo608t();
                C23509x c23509x5 = linkedHashMap3.get(strMo608t2);
                if (c23509x5 == null) {
                    linkedHashMap3.put(strMo608t2, c23509x4);
                } else {
                    c23509x5.m29814J(c23509x4);
                }
                m29797e(c23509x4, this.f78597l);
                HashSet<String> hashSet = this.f78602q;
                if (hashSet != null) {
                    hashSet.remove(strMo608t2);
                }
            }
        }
        for (C23509x c23509x6 : linkedHashMap3.values()) {
            if (z16) {
                C23509x.e<C23493h> eVar9 = c23509x6.f78612j;
                if (eVar9 != null) {
                    c23509x6.f78612j = C23509x.m29807D(c23509x6.f78612j, C23509x.m29811I(0, eVar9, c23509x6.f78610g, c23509x6.f78611h, c23509x6.f78613k));
                } else {
                    C23509x.e<C23490e> eVar10 = c23509x6.f78610g;
                    if (eVar10 != null) {
                        c23509x6.f78610g = C23509x.m29807D(c23509x6.f78610g, C23509x.m29811I(0, eVar10, c23509x6.f78611h, c23509x6.f78613k));
                    }
                }
            } else {
                C23509x.e<C23496k> eVar11 = c23509x6.f78611h;
                if (eVar11 != null) {
                    c23509x6.f78611h = C23509x.m29807D(c23509x6.f78611h, C23509x.m29811I(0, eVar11, c23509x6.f78613k, c23509x6.f78610g, c23509x6.f78612j));
                } else {
                    C23509x.e<C23493h> eVar12 = c23509x6.f78613k;
                    if (eVar12 != null) {
                        c23509x6.f78613k = C23509x.m29807D(c23509x6.f78613k, C23509x.m29811I(0, eVar12, c23509x6.f78610g, c23509x6.f78612j));
                    } else {
                        C23509x.e<C23490e> eVar13 = c23509x6.f78610g;
                        if (eVar13 != null) {
                            c23509x6.f78610g = C23509x.m29807D(c23509x6.f78610g, C23509x.m29811I(0, eVar13, c23509x6.f78612j));
                        }
                    }
                }
            }
        }
        Object objMo27920p = abstractC21183a.mo27920p(c23486a);
        if (objMo27920p != null) {
            if (objMo27920p instanceof C21201s) {
                c21201s = (C21201s) objMo27920p;
            } else {
                Class cls2 = (Class) objMo27920p;
                if (cls2 != C21201s.class) {
                    if (!C21201s.class.isAssignableFrom(cls2)) {
                        throw new IllegalStateException("AnnotationIntrospector returned Class " + cls2.getName() + "; expected Class<PropertyNamingStrategy>");
                    }
                    c21203u.m29123e();
                    c21201s = (C21201s) C0358g.m581e(cls2, c21203u.m29125g(EnumC21196n.CAN_OVERRIDE_ACCESS_MODIFIERS));
                }
            }
            if (c21201s != null) {
                c23509xArr = (C23509x[]) linkedHashMap3.values().toArray(new C23509x[linkedHashMap3.size()]);
                linkedHashMap3.clear();
                for (C23509x c23509x7 : c23509xArr) {
                    c21200r = c23509x7.f78608e;
                    if ((!C23509x.m29812z(c23509x7.f78610g) || C23509x.m29812z(c23509x7.f78612j) || C23509x.m29812z(c23509x7.f78613k) || C23509x.m29812z(c23509x7.f78611h)) && !c21203u.m29125g(EnumC21196n.ALLOW_EXPLICIT_PROPERTY_RENAMING)) {
                        strMo27958c = null;
                    } else if (z16) {
                        if (c23509x7.f78612j != null) {
                            c23509x7.mo606r();
                            strMo27958c = c21201s.mo27958c(c21200r.f69077a);
                        } else if (c23509x7.f78610g != null) {
                            c23509x7.mo605q();
                            strMo27958c = c21201s.mo27957b(c21200r.f69077a);
                        } else {
                            strMo27958c = null;
                        }
                    } else if (c23509x7.f78613k != null) {
                        c23509x7.mo610v();
                        strMo27958c = c21201s.mo27959d(c21200r.f69077a);
                    } else if (c23509x7.f78611h != null) {
                        c23509x7.mo604p();
                        strMo27958c = c21201s.mo27956a(c21200r.f69077a);
                    } else if (c23509x7.f78610g != null) {
                        c23509x7.mo605q();
                        strMo27958c = c21201s.mo27957b(c21200r.f69077a);
                    } else if (c23509x7.f78612j != null) {
                        c23509x7.mo606r();
                        strMo27958c = c21201s.mo27958c(c21200r.f69077a);
                    } else {
                        strMo27958c = null;
                    }
                    if (strMo27958c != null || c21200r.f69077a.equals(strMo27958c)) {
                        strMo27958c = c21200r.f69077a;
                    } else {
                        C21200r c21200r5 = c23509x7.f78608e;
                        c21200r5.getClass();
                        C21200r c21200r6 = strMo27958c.equals(c21200r5.f69077a) ? c21200r5 : new C21200r(strMo27958c, c21200r5.f69078b);
                        if (c21200r6 != c21200r5) {
                            c23509x7 = new C23509x(c23509x7, c21200r6);
                        }
                    }
                    c23509x2 = linkedHashMap3.get(strMo27958c);
                    if (c23509x2 == null) {
                        linkedHashMap3.put(strMo27958c, c23509x7);
                    } else {
                        c23509x2.m29814J(c23509x7);
                    }
                    m29797e(c23509x7, this.f78597l);
                }
            }
            for (C23509x c23509x8 : linkedHashMap3.values()) {
                eVarM29818b = c23509x8.f78610g;
                if (eVarM29818b != null) {
                    eVarM29818b = eVarM29818b.m29818b();
                }
                c23509x8.f78610g = eVarM29818b;
                eVarM29818b2 = c23509x8.f78612j;
                if (eVarM29818b2 != null) {
                    eVarM29818b2 = eVarM29818b2.m29818b();
                }
                c23509x8.f78612j = eVarM29818b2;
                eVarM29818b3 = c23509x8.f78613k;
                if (eVarM29818b3 != null) {
                    eVarM29818b3 = eVarM29818b3.m29818b();
                }
                c23509x8.f78613k = eVarM29818b3;
                eVarM29818b4 = c23509x8.f78611h;
                if (eVarM29818b4 == null) {
                    eVarM29818b4 = eVarM29818b4.m29818b();
                }
                c23509x8.f78611h = eVarM29818b4;
            }
            if (c21203u.m29125g(EnumC21196n.USE_WRAPPER_NAME_AS_PROPERTY_NAME)) {
                it = linkedHashMap3.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().m29816L();
                }
            }
            boolMo27883G = abstractC21183a.mo27883G(c23486a);
            if (boolMo27883G == null) {
                zBooleanValue = c21203u.m29125g(EnumC21196n.SORT_PROPERTIES_ALPHABETICALLY);
            } else {
                zBooleanValue = boolMo27883G.booleanValue();
            }
            strArrMo27882F = abstractC21183a.mo27882F(c23486a);
            if (zBooleanValue || this.f78597l != null || strArrMo27882F != null) {
                size = linkedHashMap3.size();
                if (zBooleanValue) {
                    linkedHashMap = new TreeMap<>();
                } else {
                    linkedHashMap = new LinkedHashMap<>(size + size);
                }
                for (C23509x c23509x9 : linkedHashMap3.values()) {
                    linkedHashMap.put(c23509x9.mo608t(), c23509x9);
                }
                linkedHashMap2 = new LinkedHashMap(size + size);
                if (strArrMo27882F != null) {
                    for (String strMo608t3 : strArrMo27882F) {
                        c23509x = (C23509x) linkedHashMap.get(strMo608t3);
                        if (c23509x == null) {
                            for (C23509x c23509x10 : linkedHashMap3.values()) {
                                if (strMo608t3.equals(c23509x10.f78609f.f69077a)) {
                                    strMo608t3 = c23509x10.mo608t();
                                    c23509x = c23509x10;
                                    break;
                                }
                            }
                        }
                        if (c23509x != null) {
                            linkedHashMap2.put(strMo608t3, c23509x);
                        }
                    }
                }
                collectionValues = this.f78597l;
                if (collectionValues != null) {
                    if (zBooleanValue) {
                        treeMap = new TreeMap();
                        for (C23509x c23509x11 : this.f78597l) {
                            treeMap.put(c23509x11.mo608t(), c23509x11);
                        }
                        collectionValues = treeMap.values();
                    }
                    for (C23509x c23509x12 : collectionValues) {
                        strMo608t = c23509x12.mo608t();
                        if (linkedHashMap.containsKey(strMo608t)) {
                            linkedHashMap2.put(strMo608t, c23509x12);
                        }
                    }
                }
                linkedHashMap2.putAll(linkedHashMap);
                linkedHashMap3.clear();
                linkedHashMap3.putAll(linkedHashMap2);
            }
            this.f78596k = linkedHashMap3;
            this.f78595j = true;
        }
        c21203u.f75995b.getClass();
        c21201s = null;
        if (c21201s != null) {
            c23509xArr = (C23509x[]) linkedHashMap3.values().toArray(new C23509x[linkedHashMap3.size()]);
            linkedHashMap3.clear();
            while (i11 < r6) {
                c21200r = c23509x7.f78608e;
                if (C23509x.m29812z(c23509x7.f78610g)) {
                }
                strMo27958c = null;
                if (strMo27958c != null) {
                    strMo27958c = c21200r.f69077a;
                } else {
                    strMo27958c = c21200r.f69077a;
                }
                c23509x2 = linkedHashMap3.get(strMo27958c);
                if (c23509x2 == null) {
                    linkedHashMap3.put(strMo27958c, c23509x7);
                } else {
                    c23509x2.m29814J(c23509x7);
                }
                m29797e(c23509x7, this.f78597l);
            }
        }
        while (r1.hasNext()) {
            eVarM29818b = c23509x8.f78610g;
            if (eVarM29818b != null) {
                eVarM29818b = eVarM29818b.m29818b();
            }
            c23509x8.f78610g = eVarM29818b;
            eVarM29818b2 = c23509x8.f78612j;
            if (eVarM29818b2 != null) {
                eVarM29818b2 = eVarM29818b2.m29818b();
            }
            c23509x8.f78612j = eVarM29818b2;
            eVarM29818b3 = c23509x8.f78613k;
            if (eVarM29818b3 != null) {
                eVarM29818b3 = eVarM29818b3.m29818b();
            }
            c23509x8.f78613k = eVarM29818b3;
            eVarM29818b4 = c23509x8.f78611h;
            if (eVarM29818b4 == null) {
                eVarM29818b4 = eVarM29818b4.m29818b();
            }
            c23509x8.f78611h = eVarM29818b4;
        }
        if (c21203u.m29125g(EnumC21196n.USE_WRAPPER_NAME_AS_PROPERTY_NAME)) {
            it = linkedHashMap3.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().m29816L();
            }
        }
        boolMo27883G = abstractC21183a.mo27883G(c23486a);
        if (boolMo27883G == null) {
            zBooleanValue = c21203u.m29125g(EnumC21196n.SORT_PROPERTIES_ALPHABETICALLY);
        } else {
            zBooleanValue = boolMo27883G.booleanValue();
        }
        strArrMo27882F = abstractC21183a.mo27882F(c23486a);
        if (zBooleanValue) {
            size = linkedHashMap3.size();
            if (zBooleanValue) {
                linkedHashMap = new TreeMap<>();
            } else {
                linkedHashMap = new LinkedHashMap<>(size + size);
            }
            while (r6.hasNext()) {
                linkedHashMap.put(c23509x9.mo608t(), c23509x9);
            }
            linkedHashMap2 = new LinkedHashMap(size + size);
            if (strArrMo27882F != null) {
                while (i10 < r4) {
                    c23509x = (C23509x) linkedHashMap.get(strMo608t3);
                    if (c23509x == null) {
                        while (r10.hasNext()) {
                            if (strMo608t3.equals(c23509x10.f78609f.f69077a)) {
                                strMo608t3 = c23509x10.mo608t();
                                c23509x = c23509x10;
                                break;
                            }
                        }
                    }
                    if (c23509x != null) {
                        linkedHashMap2.put(strMo608t3, c23509x);
                    }
                }
            }
            collectionValues = this.f78597l;
            if (collectionValues != null) {
                if (zBooleanValue) {
                    treeMap = new TreeMap();
                    while (r3.hasNext()) {
                        treeMap.put(c23509x11.mo608t(), c23509x11);
                    }
                    collectionValues = treeMap.values();
                }
                while (r1.hasNext()) {
                    strMo608t = c23509x12.mo608t();
                    if (linkedHashMap.containsKey(strMo608t)) {
                        linkedHashMap2.put(strMo608t, c23509x12);
                    }
                }
            }
            linkedHashMap2.putAll(linkedHashMap);
            linkedHashMap3.clear();
            linkedHashMap3.putAll(linkedHashMap2);
        } else {
            size = linkedHashMap3.size();
            if (zBooleanValue) {
                linkedHashMap = new TreeMap<>();
            } else {
                linkedHashMap = new LinkedHashMap<>(size + size);
            }
            while (r6.hasNext()) {
                linkedHashMap.put(c23509x9.mo608t(), c23509x9);
            }
            linkedHashMap2 = new LinkedHashMap(size + size);
            if (strArrMo27882F != null) {
                while (i10 < r4) {
                    c23509x = (C23509x) linkedHashMap.get(strMo608t3);
                    if (c23509x == null) {
                        while (r10.hasNext()) {
                            if (strMo608t3.equals(c23509x10.f78609f.f69077a)) {
                                strMo608t3 = c23509x10.mo608t();
                                c23509x = c23509x10;
                                break;
                            }
                        }
                    }
                    if (c23509x != null) {
                        linkedHashMap2.put(strMo608t3, c23509x);
                    }
                }
            }
            collectionValues = this.f78597l;
            if (collectionValues != null) {
                if (zBooleanValue) {
                    treeMap = new TreeMap();
                    while (r3.hasNext()) {
                        treeMap.put(c23509x11.mo608t(), c23509x11);
                    }
                    collectionValues = treeMap.values();
                }
                while (r1.hasNext()) {
                    strMo608t = c23509x12.mo608t();
                    if (linkedHashMap.containsKey(strMo608t)) {
                        linkedHashMap2.put(strMo608t, c23509x12);
                    }
                }
            }
            linkedHashMap2.putAll(linkedHashMap);
            linkedHashMap3.clear();
            linkedHashMap3.putAll(linkedHashMap2);
        }
        this.f78596k = linkedHashMap3;
        this.f78595j = true;
    }

    /* JADX INFO: renamed from: g */
    public final void m29803g(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        throw new IllegalArgumentException("Problem with definition of " + this.f78590e + ": " + str);
    }
}
