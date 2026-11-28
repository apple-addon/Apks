package p221k8;

/* JADX INFO: renamed from: k8.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5171a0 implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6472p1 f62298a;

    public C5171a0(p446w0.C6472p1 r1) {
            r0 = this;
            r0.<init>()
            r0.f62298a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r1 = this;
            U.d r2 = (U.InterfaceC2404d) r2
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r0 = "$this$item"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = r4 & 6
            if (r0 != 0) goto L1d
            boolean r0 = r3.O(r2)
            if (r0 == 0) goto L1b
            r0 = 4
            goto L1c
        L1b:
            r0 = 2
        L1c:
            r4 = r4 | r0
        L1d:
            r4 = r4 & 19
            r0 = 18
            if (r4 != r0) goto L2e
            boolean r4 = r3.j()
            if (r4 != 0) goto L2a
            goto L2e
        L2a:
            r3.I()
            goto L38
        L2e:
            O0.i r2 = r2.a()
            w0.p1 r1 = r1.f62298a
            r4 = 0
            p221k8.C5180d0.c(r2, r1, r3, r4)
        L38:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
