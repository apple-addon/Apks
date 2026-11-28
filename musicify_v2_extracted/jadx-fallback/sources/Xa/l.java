package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f26148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f26149c;

    public /* synthetic */ l(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f26147a = r2
            r0.f26148b = r1
            r0.f26149c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            int r0 = r4.f26147a
            switch(r0) {
                case 0: goto L3f;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f26148b
            vj.m r0 = (vj.m) r0
            java.lang.Object r0 = r0.f77921e
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L15
            bi.x r0 = p042bi.x.f36258a
        L15:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L26:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r0.next()
            uj.o0 r2 = (p426uj.o0) r2
            java.lang.Object r3 = r4.f26149c
            vj.g r3 = (vj.g) r3
            uj.o0 r2 = r2.M0(r3)
            r1.add(r2)
            goto L26
        L3e:
            return r1
        L3f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Object r1 = r4.f26148b
            java.lang.String r1 = (java.lang.String) r1
            r0.append(r1)
            java.lang.String r1 = " failed for profileId="
            r0.append(r1)
            java.lang.Object r4 = r4.f26149c
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r1 = ": no response"
            java.lang.String r4 = J3.B.a(r0, r4, r1)
            return r4
    }
}
