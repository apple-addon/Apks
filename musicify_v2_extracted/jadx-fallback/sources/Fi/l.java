package Fi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f4458b;

    public /* synthetic */ l(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4457a = r2
            r0.f4458b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f4457a
            switch(r0) {
                case 0: goto L3a;
                case 1: goto L20;
                case 2: goto L11;
                default: goto L5;
            }
        L5:
            Ei.D r2 = (Ei.D) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.f4458b
            uj.z r1 = (p426uj.AbstractC6333z) r1
            return r1
        L11:
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r1 = r1.f4458b
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.get(r2)
            r1 = 0
            return r1
        L20:
            Ei.b r2 = (Ei.InterfaceC1069b) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashMap r2 = Ni.K.f13501i
            java.lang.Object r1 = r1.f4458b
            Ei.a0 r1 = (Ei.a0) r1
            java.lang.String r1 = Wi.y.b(r1)
            boolean r1 = r2.containsKey(r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L3a:
            Fi.g r2 = (Fi.g) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.f4458b
            dj.c r1 = (p087dj.c) r1
            Fi.b r1 = r2.x(r1)
            return r1
    }
}
