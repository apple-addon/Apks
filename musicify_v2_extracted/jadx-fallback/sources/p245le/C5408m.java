package p245le;

import ke.a.b;

/* JADX INFO: renamed from: le.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5408m<A extends ke.a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p245le.K f64436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p245le.L f64437b;

    /* JADX INFO: renamed from: le.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<A extends ke.a.b, L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p245le.InterfaceC5409n f64438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p245le.InterfaceC5409n f64439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p245le.C5403h f64440c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p206je.C5157d[] f64441d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f64442e;

        public final p245le.C5408m<A, L> a() {
                r6 = this;
                le.n r0 = r6.f64438a
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L8
                r0 = r2
                goto L9
            L8:
                r0 = r1
            L9:
                java.lang.String r3 = "Must set register function"
                p283ne.C5538m.a(r3, r0)
                le.n r0 = r6.f64439b
                if (r0 == 0) goto L14
                r0 = r2
                goto L15
            L14:
                r0 = r1
            L15:
                java.lang.String r3 = "Must set unregister function"
                p283ne.C5538m.a(r3, r0)
                le.h r0 = r6.f64440c
                if (r0 == 0) goto L1f
                r1 = r2
            L1f:
                java.lang.String r0 = "Must set holder"
                p283ne.C5538m.a(r0, r1)
                le.h r0 = r6.f64440c
                le.h$a r0 = r0.f64425c
                java.lang.String r1 = "Key must not be null"
                p283ne.C5538m.i(r0, r1)
                le.m r1 = new le.m
                le.K r2 = new le.K
                le.h r3 = r6.f64440c
                je.d[] r4 = r6.f64441d
                int r5 = r6.f64442e
                r2.<init>(r6, r3, r4, r5)
                le.L r3 = new le.L
                r3.<init>(r6, r0)
                r1.<init>(r2, r3)
                return r1
        }
    }

    public /* synthetic */ C5408m(p245le.K r1, p245le.L r2) {
            r0 = this;
            r0.<init>()
            r0.f64436a = r1
            r0.f64437b = r2
            return
    }
}
