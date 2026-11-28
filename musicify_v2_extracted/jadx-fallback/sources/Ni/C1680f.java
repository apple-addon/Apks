package Ni;

/* JADX INFO: renamed from: Ni.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1680f implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ni.C1680f f13513a = null;

    static {
            Ni.f r0 = new Ni.f
            r0.<init>()
            Ni.C1680f.f13513a = r0
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            Ei.b r1 = (Ei.InterfaceC1069b) r1
            int r0 = Ni.C1681g.l
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof Ei.InterfaceC1088v
            if (r0 == 0) goto L1d
            java.util.Set<java.lang.String> r0 = Ni.K.f13498f
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.String r1 = Wi.y.b(r1)
            boolean r0 = p042bi.v.T(r0, r1)
            if (r0 == 0) goto L1d
            r0 = 1
            goto L1e
        L1d:
            r0 = 0
        L1e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
