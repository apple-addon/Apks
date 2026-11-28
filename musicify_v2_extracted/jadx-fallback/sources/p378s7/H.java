package p378s7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H implements p308oi.q<java.lang.String, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f75343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f75344b;

    public H(long r1, O0.i r3) {
            r0 = this;
            r0.<init>()
            r0.f75343a = r3
            r0.f75344b = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(java.lang.String r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r8 = this;
            java.lang.String r9 = (java.lang.String) r9
            r5 = r10
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r11 = (java.lang.Number) r11
            int r10 = r11.intValue()
            java.lang.String r11 = "it"
            kotlin.jvm.internal.l.g(r9, r11)
            r9 = r10 & 17
            r10 = 16
            if (r9 != r10) goto L21
            boolean r9 = r5.j()
            if (r9 != 0) goto L1d
            goto L21
        L1d:
            r5.I()
            goto L34
        L21:
            r9 = 2131232667(0x7f08079b, float:1.808145E38)
            r10 = 0
            Z0.c r0 = p411u1.c.a(r9, r5, r10)
            O0.i r2 = r8.f75343a
            r6 = 8
            r7 = 0
            r1 = 0
            long r3 = r8.f75344b
            p446w0.R1.b(r0, r1, r2, r3, r5, r6, r7)
        L34:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
