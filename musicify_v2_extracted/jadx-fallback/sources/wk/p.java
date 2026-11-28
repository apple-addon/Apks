package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements wk.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f82438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wk.C f82439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.zip.Inflater f82440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wk.q f82441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.zip.CRC32 f82442e;

    public p(wk.I r3) {
            r2 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            wk.C r0 = new wk.C
            r0.<init>(r3)
            r2.f82439b = r0
            java.util.zip.Inflater r3 = new java.util.zip.Inflater
            r1 = 1
            r3.<init>(r1)
            r2.f82440c = r3
            wk.q r1 = new wk.q
            r1.<init>(r0, r3)
            r2.f82441d = r1
            java.util.zip.CRC32 r3 = new java.util.zip.CRC32
            r3.<init>()
            r2.f82442e = r3
            return
    }

    public static void a(int r1, int r2, java.lang.String r3) {
            if (r2 != r1) goto L3
            return
        L3:
            java.io.IOException r0 = new java.io.IOException
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r2, r1}
            r2 = 3
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r2 = "%s: actual 0x%08x != expected 0x%08x"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.<init>(r1)
            throw r0
    }

    public final void b(wk.C6716f r5, long r6, long r8) {
            r4 = this;
            wk.D r5 = r5.f82413a
            kotlin.jvm.internal.l.d(r5)
        L5:
            int r0 = r5.f82382c
            int r1 = r5.f82381b
            int r2 = r0 - r1
            long r2 = (long) r2
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 < 0) goto L19
            int r0 = r0 - r1
            long r0 = (long) r0
            long r6 = r6 - r0
            wk.D r5 = r5.f82385f
            kotlin.jvm.internal.l.d(r5)
            goto L5
        L19:
            r0 = 0
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 <= 0) goto L3d
            int r2 = r5.f82381b
            long r2 = (long) r2
            long r2 = r2 + r6
            int r6 = (int) r2
            int r7 = r5.f82382c
            int r7 = r7 - r6
            long r2 = (long) r7
            long r2 = java.lang.Math.min(r2, r8)
            int r7 = (int) r2
            java.util.zip.CRC32 r2 = r4.f82442e
            byte[] r3 = r5.f82380a
            r2.update(r3, r6, r7)
            long r6 = (long) r7
            long r8 = r8 - r6
            wk.D r5 = r5.f82385f
            kotlin.jvm.internal.l.d(r5)
            r6 = r0
            goto L19
        L3d:
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
            r0 = this;
            wk.q r0 = r0.f82441d
            r0.close()
            return
    }

    @Override // wk.I
    public final long m0(wk.C6716f r24, long r25) throws java.io.IOException {
            r23 = this;
            r0 = r23
            r6 = r24
            r7 = r25
            java.lang.String r1 = "sink"
            kotlin.jvm.internal.l.g(r6, r1)
            r1 = 0
            int r3 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r3 < 0) goto L14b
            if (r3 != 0) goto L14
            return r1
        L14:
            byte r1 = r0.f82438a
            java.util.zip.CRC32 r9 = r0.f82442e
            r10 = 1
            r11 = -1
            wk.C r13 = r0.f82439b
            if (r1 != 0) goto Lfe
            r1 = 10
            r13.p(r1)
            wk.f r14 = r13.f82377b
            r1 = 3
            byte r19 = r14.i(r1)
            int r1 = r19 >> 1
            r1 = r1 & r10
            if (r1 != r10) goto L34
            r20 = r10
            goto L37
        L34:
            r1 = 0
            r20 = r1
        L37:
            if (r20 == 0) goto L42
            r4 = 10
            wk.f r1 = r13.f82377b
            r2 = 0
            r0.b(r1, r2, r4)
        L42:
            short r0 = r13.l()
            java.lang.String r1 = "ID1ID2"
            r2 = 8075(0x1f8b, float:1.1315E-41)
            a(r2, r0, r1)
            r0 = 8
            r13.r(r0)
            int r0 = r19 >> 2
            r0 = r0 & r10
            if (r0 != r10) goto L83
            r0 = 2
            r13.p(r0)
            if (r20 == 0) goto L69
            r4 = 2
            wk.f r1 = r13.f82377b
            r2 = 0
            r0 = r23
            r0.b(r1, r2, r4)
        L69:
            short r0 = r14.w()
            r1 = 65535(0xffff, float:9.1834E-41)
            r0 = r0 & r1
            long r4 = (long) r0
            r13.p(r4)
            if (r20 == 0) goto L80
            wk.f r1 = r13.f82377b
            r2 = 0
            r0 = r23
            r0.b(r1, r2, r4)
        L80:
            r13.r(r4)
        L83:
            int r0 = r19 >> 3
            r0 = r0 & r10
            r21 = 1
            if (r0 != r10) goto Lb4
            r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r18 = 0
            r14 = 0
            long r14 = r13.b(r14, r16, r18)
            int r0 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r0 == 0) goto Lae
            if (r20 == 0) goto La8
            long r4 = r14 + r21
            wk.f r1 = r13.f82377b
            r2 = 0
            r0 = r23
            r0.b(r1, r2, r4)
        La8:
            long r14 = r14 + r21
            r13.r(r14)
            goto Lb4
        Lae:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        Lb4:
            int r0 = r19 >> 4
            r0 = r0 & r10
            if (r0 != r10) goto Le6
            r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r18 = 0
            r14 = 0
            long r14 = r13.b(r14, r16, r18)
            int r0 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r0 == 0) goto Le0
            if (r20 == 0) goto Ld8
            long r4 = r14 + r21
            wk.f r1 = r13.f82377b
            r2 = 0
            r0 = r23
            r0.b(r1, r2, r4)
            goto Lda
        Ld8:
            r0 = r23
        Lda:
            long r14 = r14 + r21
            r13.r(r14)
            goto Le8
        Le0:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        Le6:
            r0 = r23
        Le8:
            if (r20 == 0) goto Lfc
            short r1 = r13.m()
            long r2 = r9.getValue()
            int r2 = (int) r2
            short r2 = (short) r2
            java.lang.String r3 = "FHCRC"
            a(r1, r2, r3)
            r9.reset()
        Lfc:
            r0.f82438a = r10
        Lfe:
            byte r1 = r0.f82438a
            r14 = 2
            if (r1 != r10) goto L116
            long r2 = r6.f82414b
            wk.q r1 = r0.f82441d
            long r4 = r1.m0(r6, r7)
            int r1 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r1 == 0) goto L114
            r1 = r6
            r0.b(r1, r2, r4)
            return r4
        L114:
            r0.f82438a = r14
        L116:
            byte r1 = r0.f82438a
            if (r1 != r14) goto L14a
            int r1 = r13.j()
            long r2 = r9.getValue()
            int r2 = (int) r2
            java.lang.String r3 = "CRC"
            a(r1, r2, r3)
            int r1 = r13.j()
            java.util.zip.Inflater r2 = r0.f82440c
            long r2 = r2.getBytesWritten()
            int r2 = (int) r2
            java.lang.String r3 = "ISIZE"
            a(r1, r2, r3)
            r1 = 3
            r0.f82438a = r1
            boolean r0 = r13.a()
            if (r0 == 0) goto L142
            goto L14a
        L142:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "gzip finished without exhausting source"
            r0.<init>(r1)
            throw r0
        L14a:
            return r11
        L14b:
            java.lang.String r0 = "byteCount < 0: "
            java.lang.String r0 = C3.J.b(r7, r0)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    @Override // wk.I
    public final wk.J q() {
            r0 = this;
            wk.C r0 = r0.f82439b
            wk.I r0 = r0.f82376a
            wk.J r0 = r0.q()
            return r0
    }
}
