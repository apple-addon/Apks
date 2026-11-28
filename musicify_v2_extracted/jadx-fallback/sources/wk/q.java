package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements wk.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wk.C f82443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.zip.Inflater f82444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f82445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f82446d;

    public q(wk.C r1, java.util.zip.Inflater r2) {
            r0 = this;
            r0.<init>()
            r0.f82443a = r1
            r0.f82444b = r2
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
            r1 = this;
            boolean r0 = r1.f82446d
            if (r0 == 0) goto L5
            return
        L5:
            java.util.zip.Inflater r0 = r1.f82444b
            r0.end()
            r0 = 1
            r1.f82446d = r0
            wk.C r1 = r1.f82443a
            r1.close()
            return
    }

    @Override // wk.I
    public final long m0(wk.C6716f r11, long r12) throws java.io.IOException {
            r10 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.l.g(r11, r0)
        L5:
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 < 0) goto Lb4
            boolean r3 = r10.f82446d
            if (r3 != 0) goto Lac
            wk.C r3 = r10.f82443a
            java.util.zip.Inflater r4 = r10.f82444b
            if (r2 != 0) goto L17
        L15:
            r8 = r0
            goto L80
        L17:
            r2 = 1
            wk.D r2 = r11.S(r2)     // Catch: java.util.zip.DataFormatException -> La5
            int r5 = r2.f82382c     // Catch: java.util.zip.DataFormatException -> La5
            int r5 = 8192 - r5
            long r5 = (long) r5     // Catch: java.util.zip.DataFormatException -> La5
            long r5 = java.lang.Math.min(r12, r5)     // Catch: java.util.zip.DataFormatException -> La5
            int r5 = (int) r5     // Catch: java.util.zip.DataFormatException -> La5
            boolean r6 = r4.needsInput()     // Catch: java.util.zip.DataFormatException -> La5
            if (r6 != 0) goto L2d
            goto L47
        L2d:
            boolean r6 = r3.a()     // Catch: java.util.zip.DataFormatException -> La5
            if (r6 == 0) goto L34
            goto L47
        L34:
            wk.f r6 = r3.f82377b     // Catch: java.util.zip.DataFormatException -> La5
            wk.D r6 = r6.f82413a     // Catch: java.util.zip.DataFormatException -> La5
            kotlin.jvm.internal.l.d(r6)     // Catch: java.util.zip.DataFormatException -> La5
            int r7 = r6.f82382c     // Catch: java.util.zip.DataFormatException -> La5
            int r8 = r6.f82381b     // Catch: java.util.zip.DataFormatException -> La5
            int r7 = r7 - r8
            r10.f82445c = r7     // Catch: java.util.zip.DataFormatException -> La5
            byte[] r6 = r6.f82380a     // Catch: java.util.zip.DataFormatException -> La5
            r4.setInput(r6, r8, r7)     // Catch: java.util.zip.DataFormatException -> La5
        L47:
            byte[] r6 = r2.f82380a     // Catch: java.util.zip.DataFormatException -> La5
            int r7 = r2.f82382c     // Catch: java.util.zip.DataFormatException -> La5
            int r5 = r4.inflate(r6, r7, r5)     // Catch: java.util.zip.DataFormatException -> La5
            int r6 = r10.f82445c     // Catch: java.util.zip.DataFormatException -> La5
            if (r6 != 0) goto L54
            goto L62
        L54:
            int r7 = r4.getRemaining()     // Catch: java.util.zip.DataFormatException -> La5
            int r6 = r6 - r7
            int r7 = r10.f82445c     // Catch: java.util.zip.DataFormatException -> La5
            int r7 = r7 - r6
            r10.f82445c = r7     // Catch: java.util.zip.DataFormatException -> La5
            long r6 = (long) r6     // Catch: java.util.zip.DataFormatException -> La5
            r3.r(r6)     // Catch: java.util.zip.DataFormatException -> La5
        L62:
            if (r5 <= 0) goto L70
            int r6 = r2.f82382c     // Catch: java.util.zip.DataFormatException -> La5
            int r6 = r6 + r5
            r2.f82382c = r6     // Catch: java.util.zip.DataFormatException -> La5
            long r6 = r11.f82414b     // Catch: java.util.zip.DataFormatException -> La5
            long r8 = (long) r5     // Catch: java.util.zip.DataFormatException -> La5
            long r6 = r6 + r8
            r11.f82414b = r6     // Catch: java.util.zip.DataFormatException -> La5
            goto L80
        L70:
            int r5 = r2.f82381b     // Catch: java.util.zip.DataFormatException -> La5
            int r6 = r2.f82382c     // Catch: java.util.zip.DataFormatException -> La5
            if (r5 != r6) goto L15
            wk.D r5 = r2.a()     // Catch: java.util.zip.DataFormatException -> La5
            r11.f82413a = r5     // Catch: java.util.zip.DataFormatException -> La5
            wk.E.a(r2)     // Catch: java.util.zip.DataFormatException -> La5
            goto L15
        L80:
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 <= 0) goto L85
            return r8
        L85:
            boolean r0 = r4.finished()
            if (r0 != 0) goto La2
            boolean r0 = r4.needsDictionary()
            if (r0 == 0) goto L92
            goto La2
        L92:
            boolean r0 = r3.a()
            if (r0 != 0) goto L9a
            goto L5
        L9a:
            java.io.EOFException r10 = new java.io.EOFException
            java.lang.String r11 = "source exhausted prematurely"
            r10.<init>(r11)
            throw r10
        La2:
            r10 = -1
            return r10
        La5:
            r10 = move-exception
            java.io.IOException r11 = new java.io.IOException
            r11.<init>(r10)
            throw r11
        Lac:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "closed"
            r10.<init>(r11)
            throw r10
        Lb4:
            java.lang.String r10 = "byteCount < 0: "
            java.lang.String r10 = C3.J.b(r12, r10)
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
    }

    @Override // wk.I
    public final wk.J q() {
            r0 = this;
            wk.C r0 = r0.f82443a
            wk.I r0 = r0.f82376a
            wk.J r0 = r0.q()
            return r0
    }
}
