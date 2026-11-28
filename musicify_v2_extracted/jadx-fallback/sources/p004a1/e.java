package p004a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends p004a1.l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p004a1.j f28649i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final V0.C2543i f28650j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public V0.C2541g f28651k;

    public e(p004a1.j r1, V0.U r2) {
            r0 = this;
            r0.<init>(r2)
            r0.f28649i = r1
            V0.i r1 = V0.C2544j.a()
            r0.f28650j = r1
            return
    }

    @Override // p004a1.l
    public final void a(X0.e r17, long r18, long r20, V0.C2545k r22) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r22
            a1.j r3 = r0.f28649i
            float r4 = r3.f28666a
            float r6 = r1.A1(r4)
            float r3 = r3.f28667b
            float r1 = r1.A1(r3)
            r3 = 11
            r4 = 1
            r5 = 0
            V0.i r7 = r0.f28650j
            r8 = 0
            r9 = 0
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r12 = 32
            r13 = 2
            if (r2 == 0) goto L87
            float r13 = (float) r13
            float r14 = r6 * r13
            float r13 = r13 * r1
            float r13 = r13 + r14
            long r14 = r18 >> r12
            int r12 = (int) r14
            float r12 = java.lang.Float.intBitsToFloat(r12)
            float r12 = r12 + r13
            long r10 = r18 & r10
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
            float r10 = r10 + r13
            double r11 = (double) r12
            double r11 = java.lang.Math.ceil(r11)
            float r11 = (float) r11
            int r11 = (int) r11
            double r12 = (double) r10
            double r12 = java.lang.Math.ceil(r12)
            float r10 = (float) r12
            int r10 = (int) r10
            V0.g r4 = com.apple.android.music.library3.librarypin.o.b(r11, r10, r4)
            V0.b r10 = p242la.C5335f0.b(r4)
            int r11 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r11 <= 0) goto L75
            float r3 = r6 + r1
            r10.a(r3, r3)
            r10.o(r2, r7)
            int r3 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r3 <= 0) goto L65
            android.graphics.BlurMaskFilter r8 = p004a1.c.a(r6)
        L65:
            r3 = 3
            p004a1.b.a(r7, r5, r8, r3)
            r3 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 * r3
            r7.p(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r10.o(r2, r7)
            goto Ld9
        L75:
            int r1 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r1 <= 0) goto L7d
            android.graphics.BlurMaskFilter r8 = p004a1.c.a(r6)
        L7d:
            p004a1.b.a(r7, r5, r8, r3)
            r10.a(r6, r6)
            r10.o(r2, r7)
            goto Ld9
        L87:
            float r2 = (float) r13
            float r13 = r6 * r2
            float r1 = r1 * r2
            float r1 = r1 + r13
            long r13 = r18 >> r12
            int r2 = (int) r13
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r2 = r2 + r1
            long r13 = r18 & r10
            int r13 = (int) r13
            float r13 = java.lang.Float.intBitsToFloat(r13)
            float r13 = r13 + r1
            double r14 = (double) r2
            double r14 = java.lang.Math.ceil(r14)
            float r1 = (float) r14
            int r1 = (int) r1
            double r14 = (double) r13
            double r14 = java.lang.Math.ceil(r14)
            float r14 = (float) r14
            int r14 = (int) r14
            V0.g r4 = com.apple.android.music.library3.librarypin.o.b(r1, r14, r4)
            V0.b r1 = p242la.C5335f0.b(r4)
            float r2 = r2 - r6
            float r13 = r13 - r6
            long r14 = r20 >> r12
            int r12 = (int) r14
            float r12 = java.lang.Float.intBitsToFloat(r12)
            long r10 = r20 & r10
            int r10 = (int) r10
            float r11 = java.lang.Float.intBitsToFloat(r10)
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 <= 0) goto Lca
            android.graphics.BlurMaskFilter r8 = p004a1.c.a(r6)
        Lca:
            p004a1.b.a(r7, r5, r8, r3)
            android.graphics.Canvas r5 = r1.f23214a
            android.graphics.Paint r1 = r7.f23273a
            r7 = r6
            r8 = r2
            r10 = r12
            r9 = r13
            r12 = r1
            r5.drawRoundRect(r6, r7, r8, r9, r10, r11, r12)
        Ld9:
            r0.f28651k = r4
            return
    }

    @Override // p004a1.l
    public final void c(X0.e r5, long r6, V0.C2545k r8, float r9, V0.C2559z r10, int r11) {
            r4 = this;
            r6 = r4
            r4 = r5
            V0.g r5 = r6.f28651k
            if (r5 == 0) goto L33
            a1.j r6 = r6.f28649i
            float r7 = r6.f28666a
            float r7 = r4.A1(r7)
            float r6 = r6.f28667b
            float r6 = r4.A1(r6)
            float r6 = r6 + r7
            float r6 = -r6
            int r7 = java.lang.Float.floatToRawIntBits(r6)
            long r7 = (long) r7
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r0 = (long) r6
            r6 = 32
            long r6 = r7 << r6
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r6 = r6 | r0
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = 8
            X0.e.U0(r4, r5, r6, r8, r9, r10, r11)
        L33:
            return
    }
}
