package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ni.I f13492a = null;

    static {
            Ni.I r0 = new Ni.I
            r0.<init>()
            Ni.I.f13492a = r0
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            Ei.b r2 = (Ei.InterfaceC1069b) r2
            java.lang.String r1 = "it"
            kotlin.jvm.internal.l.g(r2, r1)
            boolean r1 = Bi.m.A(r2)
            if (r1 == 0) goto L4c
            int r1 = Ni.C1681g.l
            dj.f r1 = r2.getName()
            java.util.Set<dj.f> r0 = Ni.K.f13497e
            boolean r1 = r0.contains(r1)
            r0 = 0
            if (r1 != 0) goto L1d
            goto L48
        L1d:
            Ni.f r1 = Ni.C1680f.f13513a
            Ei.b r1 = p232kj.d.b(r2, r1)
            if (r1 == 0) goto L48
            java.lang.String r1 = Wi.y.b(r1)
            if (r1 != 0) goto L2c
            goto L48
        L2c:
            java.util.ArrayList r2 = Ni.K.f13494b
            boolean r2 = r2.contains(r1)
            if (r2 == 0) goto L37
            Ni.K$b r0 = Ni.K.b.ONE_COLLECTION_PARAMETER
            goto L48
        L37:
            java.util.LinkedHashMap r2 = Ni.K.f13496d
            java.lang.Object r1 = p042bi.H.q(r1, r2)
            Ni.K$c r1 = (Ni.K.c) r1
            Ni.K$c r2 = Ni.K.c.NULL
            if (r1 != r2) goto L46
            Ni.K$b r0 = Ni.K.b.OBJECT_PARAMETER_GENERIC
            goto L48
        L46:
            Ni.K$b r0 = Ni.K.b.OBJECT_PARAMETER_NON_GENERIC
        L48:
            if (r0 == 0) goto L4c
            r1 = 1
            goto L4d
        L4c:
            r1 = 0
        L4d:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
