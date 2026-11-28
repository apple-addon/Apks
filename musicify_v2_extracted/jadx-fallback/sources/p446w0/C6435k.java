package p446w0;

/* JADX INFO: renamed from: w0.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6435k implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f79294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f79295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ V0.f0 f79296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f79297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f79298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f79299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f79300g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f79301h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f79302j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ H0.h f79303k;

    public C6435k(p308oi.p r1, H0.h r2, V0.f0 r3, long r4, float r6, long r7, long r9, long r11, p308oi.p r13, H0.h r14) {
            r0 = this;
            r0.<init>()
            r0.f79294a = r1
            r0.f79295b = r2
            r0.f79296c = r3
            r0.f79297d = r4
            r0.f79298e = r6
            r0.f79299f = r7
            r0.f79300g = r9
            r0.f79301h = r11
            r0.f79302j = r13
            r0.f79303k = r14
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
            r20 = this;
            r0 = r20
            r1 = r21
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r22
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = r2 & 3
            r4 = 2
            r5 = 1
            if (r3 == r4) goto L16
            r3 = r5
            goto L17
        L16:
            r3 = 0
        L17:
            r2 = r2 & r5
            boolean r2 = r1.s(r2, r3)
            if (r2 == 0) goto L59
            w0.j r2 = new w0.j
            H0.h r3 = r0.f79303k
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r4 = r0.f79302j
            r2.<init>(r4, r3)
            r3 = 1367541877(0x51830875, float:7.0347825E10)
            H0.h r2 = H0.i.c(r3, r5, r2, r1)
            y0.m r3 = p486y0.C6895o.f84667a
            long r8 = p446w0.C6478q0.e(r3, r1)
            long r10 = r0.f79299f
            long r12 = r0.f79300g
            r16 = r1
            r3 = r2
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r2 = r0.f79294a
            r4 = r3
            H0.h r3 = r0.f79295b
            r5 = r4
            V0.f0 r4 = r0.f79296c
            r7 = r5
            long r5 = r0.f79297d
            r14 = r7
            float r7 = r0.f79298e
            r15 = r2
            long r1 = r0.f79301h
            r17 = 6
            r0 = r14
            r18 = r1
            r2 = r15
            r14 = r18
            r1 = 0
            p446w0.C6442l.a(r0, r1, r2, r3, r4, r5, r7, r8, r10, r12, r14, r16, r17)
            goto L5e
        L59:
            r16 = r1
            r16.I()
        L5e:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
