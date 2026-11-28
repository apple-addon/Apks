package p446w0;

/* JADX INFO: renamed from: w0.f5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6406f5 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.N4 f79148a;

    public C6406f5(p446w0.N4 r1) {
            r0 = this;
            r0.<init>()
            r0.f79148a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
            r25 = this;
            r0 = r26
            z0.n r0 = (p506z0.InterfaceC6988n) r0
            r1 = r27
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = r1 & 3
            r3 = 2
            r4 = 1
            if (r2 == r3) goto L14
            r2 = r4
            goto L15
        L14:
            r2 = 0
        L15:
            r1 = r1 & r4
            boolean r1 = r0.s(r1, r2)
            if (r1 == 0) goto L4f
            r1 = r25
            w0.N4 r1 = r1.f79148a
            w0.k5 r1 = r1.a()
            java.lang.String r1 = r1.getMessage()
            r23 = 0
            r24 = 262142(0x3fffe, float:3.67339E-40)
            r21 = r0
            r0 = r1
            r1 = 0
            r2 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            goto L54
        L4f:
            r21 = r0
            r21.I()
        L54:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
