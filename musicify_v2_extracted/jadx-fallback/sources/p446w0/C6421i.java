package p446w0;

/* JADX INFO: renamed from: w0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6421i implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f79218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f79219b;

    public C6421i(p308oi.p r1, H0.h r2) {
            r0 = this;
            r0.<init>()
            r0.f79218a = r1
            r0.f79219b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r6, java.lang.Integer r7) {
            r5 = this;
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r0 = r7 & 3
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r3 = 2
            r4 = 1
            if (r0 == r3) goto L14
            r1 = r4
        L14:
            r7 = r7 & r4
            boolean r7 = r6.s(r7, r1)
            if (r7 == 0) goto L39
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r7 = r5.f79218a
            if (r7 != 0) goto L29
            r7 = -1102039173(0xffffffffbe50377b, float:-0.20333664)
            r6.P(r7)
        L25:
            r6.J()
            goto L33
        L29:
            r0 = 795734342(0x2f6df146, float:2.1640742E-10)
            r6.P(r0)
            r7.invoke(r6, r2)
            goto L25
        L33:
            H0.h r5 = r5.f79219b
            r5.invoke(r6, r2)
            goto L3c
        L39:
            r6.I()
        L3c:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
