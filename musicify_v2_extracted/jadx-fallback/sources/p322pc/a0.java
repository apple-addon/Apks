package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements p308oi.r<p027b3.h, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List f68464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.q f68465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O1.f f68466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.List f68467d;

    public a0(java.util.List r1, p308oi.q r2, O1.f r3, java.util.List r4) {
            r0 = this;
            r0.<init>()
            r0.f68464a = r1
            r0.f68465b = r2
            r0.f68466c = r3
            r0.f68467d = r4
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(p027b3.h r15, java.lang.Integer r16, p506z0.InterfaceC6988n r17, java.lang.Integer r18) {
            r14 = this;
            r0 = r15
            b3.h r0 = (p027b3.h) r0
            r1 = r16
            java.lang.Number r1 = (java.lang.Number) r1
            int r6 = r1.intValue()
            r11 = r17
            z0.n r11 = (p506z0.InterfaceC6988n) r11
            r1 = r18
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = r1 & 6
            if (r2 != 0) goto L2f
            r2 = r1 & 8
            if (r2 != 0) goto L24
            boolean r0 = r11.O(r0)
            goto L28
        L24:
            boolean r0 = r11.C(r0)
        L28:
            if (r0 == 0) goto L2c
            r0 = 4
            goto L2d
        L2c:
            r0 = 2
        L2d:
            r0 = r0 | r1
            goto L30
        L2f:
            r0 = r1
        L30:
            r1 = r1 & 48
            if (r1 != 0) goto L40
            boolean r1 = r11.e(r6)
            if (r1 == 0) goto L3d
            r1 = 32
            goto L3f
        L3d:
            r1 = 16
        L3f:
            r0 = r0 | r1
        L40:
            r0 = r0 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L51
            boolean r0 = r11.j()
            if (r0 != 0) goto L4d
            goto L51
        L4d:
            r11.I()
            goto L7c
        L51:
            java.util.List r0 = r14.f68464a
            java.lang.Object r4 = r0.get(r6)
            r0 = 1834193955(0x6d539423, float:4.0925265E27)
            r11.P(r0)
            pc.Z r2 = new pc.Z
            oi.q r3 = r14.f68465b
            O1.f r5 = r14.f68466c
            java.util.List r7 = r14.f68467d
            r2.<init>(r3, r4, r5, r6, r7)
            r14 = 942726003(0x3830db73, float:4.2166048E-5)
            r0 = 1
            H0.h r10 = H0.i.c(r14, r0, r2, r11)
            r12 = 3072(0xc00, float:4.305E-42)
            r13 = 7
            r7 = 0
            r8 = 0
            r9 = 0
            p135g3.j.a(r7, r8, r9, r10, r11, r12, r13)
            r11.J()
        L7c:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
