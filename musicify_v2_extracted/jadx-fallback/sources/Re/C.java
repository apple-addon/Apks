package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f17195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f17196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f17201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.Long f17202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.Long f17203i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.Long f17204j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.lang.Boolean f17205k;

    public C(java.lang.String r18, java.lang.String r19, long r20) {
            r17 = this;
            r13 = 0
            r14 = 0
            r3 = 0
            r5 = 0
            r7 = 0
            r11 = 0
            r15 = 0
            r16 = 0
            r0 = r17
            r1 = r18
            r2 = r19
            r9 = r20
            r0.<init>(r1, r2, r3, r5, r7, r9, r11, r13, r14, r15, r16)
            return
    }

    public C(java.lang.String r14, java.lang.String r15, long r16, long r18, long r20, long r22, long r24, java.lang.Long r26, java.lang.Long r27, java.lang.Long r28, java.lang.Boolean r29) {
            r13 = this;
            r0 = r16
            r2 = r18
            r4 = r20
            r6 = r24
            r13.<init>()
            p283ne.C5538m.e(r14)
            p283ne.C5538m.e(r15)
            r8 = 0
            int r10 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            r11 = 0
            r12 = 1
            if (r10 < 0) goto L1b
            r10 = r12
            goto L1c
        L1b:
            r10 = r11
        L1c:
            p283ne.C5538m.b(r10)
            int r10 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r10 < 0) goto L25
            r10 = r12
            goto L26
        L25:
            r10 = r11
        L26:
            p283ne.C5538m.b(r10)
            int r10 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r10 < 0) goto L2f
            r10 = r12
            goto L30
        L2f:
            r10 = r11
        L30:
            p283ne.C5538m.b(r10)
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 < 0) goto L38
            r11 = r12
        L38:
            p283ne.C5538m.b(r11)
            r13.f17195a = r14
            r13.f17196b = r15
            r13.f17197c = r0
            r13.f17198d = r2
            r13.f17199e = r4
            r14 = r22
            r13.f17200f = r14
            r13.f17201g = r6
            r14 = r26
            r13.f17202h = r14
            r14 = r27
            r13.f17203i = r14
            r14 = r28
            r13.f17204j = r14
            r14 = r29
            r13.f17205k = r14
            return
    }

    public final Re.C a(long r18) {
            r17 = this;
            r0 = r17
            Re.C r1 = new Re.C
            java.lang.Long r15 = r0.f17204j
            java.lang.Boolean r2 = r0.f17205k
            r3 = r1
            java.lang.String r1 = r0.f17195a
            r16 = r2
            java.lang.String r2 = r0.f17196b
            r5 = r3
            long r3 = r0.f17197c
            r7 = r5
            long r5 = r0.f17198d
            r9 = r7
            long r7 = r0.f17199e
            long r11 = r0.f17201g
            java.lang.Long r13 = r0.f17202h
            java.lang.Long r14 = r0.f17203i
            r0 = r9
            r9 = r18
            r0.<init>(r1, r2, r3, r5, r7, r9, r11, r13, r14, r15, r16)
            return r0
    }

    public final Re.C b(java.lang.Long r20, java.lang.Long r21, java.lang.Boolean r22) {
            r19 = this;
            r0 = r19
            if (r22 == 0) goto Le
            boolean r1 = r22.booleanValue()
            if (r1 != 0) goto Le
            r1 = 0
            r18 = r1
            goto L10
        Le:
            r18 = r22
        L10:
            Re.C r2 = new Re.C
            long r9 = r0.f17199e
            long r11 = r0.f17200f
            java.lang.String r3 = r0.f17195a
            java.lang.String r4 = r0.f17196b
            long r5 = r0.f17197c
            long r7 = r0.f17198d
            long r13 = r0.f17201g
            java.lang.Long r15 = r0.f17202h
            r16 = r20
            r17 = r21
            r2.<init>(r3, r4, r5, r7, r9, r11, r13, r15, r16, r17, r18)
            return r2
    }
}
