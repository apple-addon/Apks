package Bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hi.O f1547a = null;

    static {
            Hi.O r0 = new Hi.O
            Hi.u r1 = new Hi.u
            wj.l r2 = wj.l.f82361a
            wj.e r2 = wj.l.f82362b
            dj.c r3 = Bi.s.f1482f
            r1.<init>(r2, r3)
            Ei.f r2 = Ei.EnumC1073f.INTERFACE
            dj.c r3 = Bi.s.f1483g
            dj.d r3 = r3.f56897a
            dj.f r3 = r3.f()
            tj.c$a r4 = p408tj.c.f76299e
            r0.<init>(r1, r2, r3, r4)
            Ei.B r1 = Ei.B.ABSTRACT
            r2 = 0
            if (r1 == 0) goto L95
            r0.f6413h = r1
            Ei.q$h r1 = Ei.C1084q.f3456e
            if (r1 == 0) goto L8f
            r0.f6414j = r1
            uj.p0 r1 = p426uj.p0.IN_VARIANCE
            java.lang.String r3 = "T"
            dj.f r3 = p087dj.f.o(r3)
            r5 = 0
            Hi.c0 r1 = Hi.c0.Q0(r0, r1, r3, r5, r4)
            java.util.List r1 = Bd.c.l(r1)
            java.util.ArrayList r3 = r0.l
            if (r3 != 0) goto L77
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r1)
            r0.l = r3
            uj.j r1 = new uj.j
            java.util.ArrayList r4 = r0.f6416x
            tj.c$a r5 = r0.f6417y
            r1.<init>(r0, r3, r4, r5)
            r0.f6415k = r1
            java.util.Set r1 = java.util.Collections.EMPTY_SET
            if (r1 == 0) goto L71
            java.util.Iterator r1 = r1.iterator()
        L58:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L6e
            java.lang.Object r2 = r1.next()
            Ei.v r2 = (Ei.InterfaceC1088v) r2
            Hi.o r2 = (Hi.C1216o) r2
            uj.H r3 = r0.m()
            r2.V0(r3)
            goto L58
        L6e:
            Bi.t.f1547a = r0
            return
        L71:
            r0 = 13
            Hi.O.u(r0)
            throw r2
        L77:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Type parameters are already set for "
            r2.<init>(r3)
            dj.f r0 = r0.getName()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L8f:
            r0 = 9
            Hi.O.u(r0)
            throw r2
        L95:
            r0 = 6
            Hi.O.u(r0)
            throw r2
    }
}
