package Ni;

import Ei.InterfaceC1068a;
import Ei.InterfaceC1088v;
import Ei.n0;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements p151gj.i {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static boolean a(InterfaceC1068a superDescriptor, InterfaceC1068a subDescriptor) {
            kotlin.jvm.internal.l.g(superDescriptor, "superDescriptor");
            kotlin.jvm.internal.l.g(subDescriptor, "subDescriptor");
            if (!(subDescriptor instanceof Pi.e) || !(superDescriptor instanceof InterfaceC1088v)) {
                return false;
            }
            Pi.e eVar = (Pi.e) subDescriptor;
            eVar.g().size();
            InterfaceC1088v interfaceC1088v = (InterfaceC1088v) superDescriptor;
            interfaceC1088v.g().size();
            List<n0> listG = eVar.a().g();
            kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
            List<n0> listG2 = interfaceC1088v.a().g();
            kotlin.jvm.internal.l.f(listG2, "getValueParameters(...)");
            for (Pair pair : p042bi.v.U0(listG, listG2)) {
                n0 n0Var = (n0) pair.component1();
                n0 n0Var2 = (n0) pair.component2();
                kotlin.jvm.internal.l.d(n0Var);
                boolean z10 = b((InterfaceC1088v) subDescriptor, n0Var) instanceof Wi.q.c;
                kotlin.jvm.internal.l.d(n0Var2);
                if (z10 != (b(interfaceC1088v, n0Var2) instanceof Wi.q.c)) {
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
        
            if (p232kj.d.g(r0).equals(p232kj.d.g(r2)) != false) goto L49;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static Wi.q b(Ei.InterfaceC1088v r8, Ei.n0 r9) {
            /*
                Method dump skipped, instruction units count: 304
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Ni.t.a.b(Ei.v, Ei.n0):Wi.q");
        }
    }

    @Override // p151gj.i
    public final gj.i.a a() {
        return gj.i.a.CONFLICTS_ONLY;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f A[ADDED_TO_REGION] */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a2, code lost:
    
        if (kotlin.jvm.internal.l.c(r4, Wi.y.a(r0, 2)) != false) goto L45;
     */
    @Override // p151gj.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final gj.i.b b(Ei.InterfaceC1068a r5, Ei.InterfaceC1068a r6, Ei.InterfaceC1072e r7) {
        /*
            r4 = this;
            java.lang.String r4 = "superDescriptor"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "subDescriptor"
            kotlin.jvm.internal.l.g(r6, r4)
            boolean r4 = r5 instanceof Ei.InterfaceC1069b
            if (r4 == 0) goto La8
            boolean r4 = r6 instanceof Ei.InterfaceC1088v
            if (r4 == 0) goto La8
            boolean r4 = Bi.m.A(r6)
            if (r4 == 0) goto L1a
            goto La8
        L1a:
            int r4 = Ni.C1681g.l
            r4 = r6
            Ei.v r4 = (Ei.InterfaceC1088v) r4
            dj.f r0 = r4.getName()
            java.lang.String r1 = "getName(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            boolean r0 = Ni.C1681g.b(r0)
            if (r0 != 0) goto L41
            java.util.ArrayList r0 = Ni.K.f13493a
            dj.f r0 = r4.getName()
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.HashSet r1 = Ni.K.f13502j
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L41
            goto La8
        L41:
            r0 = r5
            Ei.b r0 = (Ei.InterfaceC1069b) r0
            Ei.b r0 = Ni.J.c(r0)
            boolean r1 = r5 instanceof Ei.InterfaceC1088v
            if (r1 == 0) goto L50
            r2 = r5
            Ei.v r2 = (Ei.InterfaceC1088v) r2
            goto L51
        L50:
            r2 = 0
        L51:
            if (r2 == 0) goto L5e
            boolean r3 = r4.B0()
            boolean r2 = r2.B0()
            if (r3 != r2) goto L5e
            goto L67
        L5e:
            if (r0 == 0) goto La5
            boolean r2 = r4.B0()
            if (r2 != 0) goto L67
            goto La5
        L67:
            boolean r2 = r7 instanceof Pi.c
            if (r2 == 0) goto La8
            Ei.v r2 = r4.q0()
            if (r2 == 0) goto L72
            goto La8
        L72:
            if (r0 == 0) goto La8
            boolean r7 = Ni.J.d(r7, r0)
            if (r7 == 0) goto L7b
            goto La8
        L7b:
            boolean r7 = r0 instanceof Ei.InterfaceC1088v
            if (r7 == 0) goto La5
            if (r1 == 0) goto La5
            Ei.v r0 = (Ei.InterfaceC1088v) r0
            Ei.v r7 = Ni.C1681g.a(r0)
            if (r7 == 0) goto La5
            r7 = 2
            java.lang.String r4 = Wi.y.a(r4, r7)
            r0 = r5
            Ei.v r0 = (Ei.InterfaceC1088v) r0
            Ei.v r0 = r0.a()
            java.lang.String r1 = "getOriginal(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r7 = Wi.y.a(r0, r7)
            boolean r4 = kotlin.jvm.internal.l.c(r4, r7)
            if (r4 == 0) goto La5
            goto La8
        La5:
            gj.i$b r4 = gj.i.b.INCOMPATIBLE
            return r4
        La8:
            boolean r4 = Ni.t.a.a(r5, r6)
            if (r4 == 0) goto Lb1
            gj.i$b r4 = gj.i.b.INCOMPATIBLE
            return r4
        Lb1:
            gj.i$b r4 = gj.i.b.UNKNOWN
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Ni.t.b(Ei.a, Ei.a, Ei.e):gj.i$b");
    }
}
