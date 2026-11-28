package Aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f498b;

    public /* synthetic */ B(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f497a = r2
            r0.f498b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f497a
            switch(r0) {
                case 0: goto L2d;
                case 1: goto L19;
                default: goto L5;
            }
        L5:
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r1 = r1.f498b
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.get(r2)
            r1 = -9223372036854775808
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            return r1
        L19:
            Ei.D r2 = (Ei.D) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            Bi.m r2 = r2.j()
            java.lang.Object r1 = r1.f498b
            Bi.p r1 = (Bi.p) r1
            uj.H r1 = r2.r(r1)
            return r1
        L2d:
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.f498b
            Aj.C r1 = (Aj.C) r1
            java.lang.Object r1 = r1.f500b
            java.util.concurrent.atomic.AtomicInteger r1 = (java.util.concurrent.atomic.AtomicInteger) r1
            int r1 = r1.getAndIncrement()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
    }
}
