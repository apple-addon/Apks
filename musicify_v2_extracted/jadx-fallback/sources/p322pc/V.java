package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class V implements p308oi.r<p027b3.h, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f68442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f68443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f68444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f68445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H0.h f68446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f68447f;

    public V(java.util.ArrayList r1, float r2, java.util.ArrayList r3, int r4, H0.h r5, float r6) {
            r0 = this;
            r0.<init>()
            r0.f68442a = r1
            r0.f68443b = r2
            r0.f68444c = r3
            r0.f68445d = r4
            r0.f68446e = r5
            r0.f68447f = r6
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(p027b3.h r11, java.lang.Integer r12, p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r10 = this;
            b3.h r11 = (p027b3.h) r11
            java.lang.Number r12 = (java.lang.Number) r12
            int r2 = r12.intValue()
            z0.n r13 = (p506z0.InterfaceC6988n) r13
            java.lang.Number r14 = (java.lang.Number) r14
            int r12 = r14.intValue()
            r14 = r12 & 6
            if (r14 != 0) goto L28
            r14 = r12 & 8
            if (r14 != 0) goto L1d
            boolean r11 = r13.O(r11)
            goto L21
        L1d:
            boolean r11 = r13.C(r11)
        L21:
            if (r11 == 0) goto L25
            r11 = 4
            goto L26
        L25:
            r11 = 2
        L26:
            r11 = r11 | r12
            goto L29
        L28:
            r11 = r12
        L29:
            r12 = r12 & 48
            if (r12 != 0) goto L39
            boolean r12 = r13.e(r2)
            if (r12 == 0) goto L36
            r12 = 32
            goto L38
        L36:
            r12 = 16
        L38:
            r11 = r11 | r12
        L39:
            r11 = r11 & 147(0x93, float:2.06E-43)
            r12 = 146(0x92, float:2.05E-43)
            if (r11 != r12) goto L4a
            boolean r11 = r13.j()
            if (r11 != 0) goto L46
            goto L4a
        L46:
            r13.I()
            goto L7d
        L4a:
            java.util.ArrayList r11 = r10.f68442a
            java.lang.Object r11 = r11.get(r2)
            r4 = r11
            java.util.List r4 = (java.util.List) r4
            r11 = -1420940702(0xffffffffab4e2a62, float:-7.324472E-13)
            r13.P(r11)
            pc.U r0 = new pc.U
            java.util.ArrayList r3 = r10.f68444c
            H0.h r6 = r10.f68446e
            float r7 = r10.f68447f
            float r1 = r10.f68443b
            int r5 = r10.f68445d
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r10 = -660442576(0xffffffffd8a27230, float:-1.4288905E15)
            r11 = 1
            H0.h r6 = H0.i.c(r10, r11, r0, r13)
            r8 = 3072(0xc00, float:4.305E-42)
            r9 = 7
            r3 = 0
            r4 = 0
            r5 = 0
            r7 = r13
            p135g3.j.a(r3, r4, r5, r6, r7, r8, r9)
            r7.J()
        L7d:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
