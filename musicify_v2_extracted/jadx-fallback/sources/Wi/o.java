package Wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements p348qj.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Wi.o f25132a = null;

    static {
            Wi.o r0 = new Wi.o
            r0.<init>()
            Wi.o.f25132a = r0
            return
    }

    @Override // p348qj.s
    public final p426uj.AbstractC6333z a(Yi.p r1, java.lang.String r2, p426uj.H r3, p426uj.H r4) {
            r0 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "flexibleId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "lowerBound"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "upperBound"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "kotlin.jvm.PlatformType"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L2f
            wj.k r0 = wj.k.ERROR_FLEXIBLE_TYPE
            java.lang.String r1 = r3.toString()
            java.lang.String r3 = r4.toString()
            java.lang.String[] r1 = new java.lang.String[]{r2, r1, r3}
            wj.i r0 = wj.l.c(r0, r1)
            return r0
        L2f:
            ej.h$f<Yi.p, java.lang.Boolean> r0 = p043bj.a.f36267g
            boolean r0 = r1.g(r0)
            if (r0 == 0) goto L3d
            Si.i r0 = new Si.i
            r0.<init>(r3, r4)
            return r0
        L3d:
            uj.o0 r0 = p426uj.C.a(r3, r4)
            return r0
    }
}
