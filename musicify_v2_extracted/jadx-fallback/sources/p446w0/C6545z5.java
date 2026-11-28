package p446w0;

/* JADX INFO: renamed from: w0.z5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6545z5 implements p308oi.q<p446w0.K5, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f80042a;

    public C6545z5(p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.f80042a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p446w0.K5 r4, p506z0.InterfaceC6988n r5, java.lang.Integer r6) {
            r3 = this;
            w0.K5 r4 = (p446w0.K5) r4
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r4 = r6.intValue()
            r6 = r4 & 17
            r0 = 16
            r1 = 0
            r2 = 1
            if (r6 == r0) goto L14
            r6 = r2
            goto L15
        L14:
            r6 = r1
        L15:
            r4 = r4 & r2
            boolean r4 = r5.s(r4, r6)
            if (r4 == 0) goto L26
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r3 = r3.f80042a
            r3.invoke(r5, r4)
            goto L29
        L26:
            r5.I()
        L29:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
