package A8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements p514z8.f, Ak.InterfaceC0952f<jk.F> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z8.f.e f355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H8.b f356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p514z8.e f361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f362h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public z8.f.c f363j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Xh.c f364k;
    public final java.util.concurrent.atomic.AtomicBoolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Ak.InterfaceC0950d<jk.F> f365x;

    public a(z8.f.e r2, H8.b r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, p514z8.e r8) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f355a = r2
            r1.f356b = r3
            r1.f357c = r4
            r1.f358d = r5
            r1.f359e = r6
            r1.f360f = r7
            r1.f361g = r8
            z8.f$c r2 = z8.f.c.IDLE
            r1.f363j = r2
            Xh.c r2 = Xh.c.p()
            r1.f364k = r2
            java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
            r3 = 0
            r2.<init>(r3)
            r1.l = r2
            return
    }

    @Override // p514z8.f
    public final void a(z8.f.c r2) {
            r1 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.f363j = r2
            return
    }

    @Override // p514z8.f
    public final H8.b b() {
            r0 = this;
            H8.b r0 = r0.f356b
            return r0
    }

    @Override // Ak.InterfaceC0952f
    public final void c(Ak.InterfaceC0950d<jk.F> r2, java.lang.Throwable r3) {
            r1 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r2, r0)
            r3.getMessage()
            z8.f$c r2 = r1.f363j
            z8.f$c r3 = z8.f.c.ERROR
            r1.n(r2, r3)
            return
    }

    @Override // p514z8.f
    public final void cancel() {
            r2 = this;
            Ak.d<jk.F> r0 = r2.f365x
            if (r0 == 0) goto L7
            r0.L()
        L7:
            java.util.Objects.toString(r0)
            Ak.d<jk.F> r0 = r2.f365x
            if (r0 == 0) goto L11
            r0.cancel()
        L11:
            z8.f$c r0 = r2.f363j
            z8.f$c r1 = z8.f.c.COMPLETED
            if (r0 == r1) goto L25
            java.io.File r0 = new java.io.File
            java.lang.String r1 = r2.k()
            r0.<init>(r1)
            java.lang.String r1 = "DWBase Cancel"
            r2.j(r0, r1)
        L25:
            z8.f$c r0 = r2.f363j
            z8.f$c r1 = z8.f.c.CANCELLED
            r2.n(r0, r1)
            return
    }

    @Override // p514z8.f
    public abstract long d();

    @Override // p514z8.f
    public final void f() {
            r4 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.l
            r1 = 1
            r2 = 0
            r0.weakCompareAndSet(r1, r2)
            long r0 = r4.d()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L25
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "bytes="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = "-"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            goto L26
        L25:
            r0 = 0
        L26:
            Ak.G r1 = A8.c.f366a
            java.lang.String r1 = r4.f358d
            Ak.d r0 = A8.c.a(r1, r0)
            r4.f365x = r0
            if (r0 == 0) goto L35
            r0.l0(r4)
        L35:
            return
    }

    @Override // Ak.InterfaceC0952f
    public final void g(Ak.InterfaceC0950d<jk.F> r3, Ak.E<jk.F> r4) {
            r2 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r3, r0)
            jk.D r3 = r4.f622a
            z8.f$c r0 = r2.f363j
            z8.f$c r1 = z8.f.c.DOWNLOADING
            r2.n(r0, r1)
            boolean r3 = r3.c()
            if (r3 == 0) goto L40
            boolean r3 = r2.l(r4)     // Catch: java.lang.Exception -> L22
            if (r3 == 0) goto L24
            z8.f$c r3 = r2.f363j     // Catch: java.lang.Exception -> L22
            z8.f$c r4 = z8.f.c.COMPLETED     // Catch: java.lang.Exception -> L22
            r2.n(r3, r4)     // Catch: java.lang.Exception -> L22
            return
        L22:
            r3 = move-exception
            goto L35
        L24:
            z8.f$c r3 = r2.f363j     // Catch: java.lang.Exception -> L22
            java.util.Objects.toString(r3)     // Catch: java.lang.Exception -> L22
            z8.f$c r3 = r2.f363j     // Catch: java.lang.Exception -> L22
            z8.f$c r4 = z8.f.c.PAUSED     // Catch: java.lang.Exception -> L22
            if (r3 == r4) goto L3f
            z8.f$c r4 = z8.f.c.ERROR     // Catch: java.lang.Exception -> L22
            r2.n(r3, r4)     // Catch: java.lang.Exception -> L22
            return
        L35:
            r3.getMessage()
            z8.f$c r3 = r2.f363j
            z8.f$c r4 = z8.f.c.ERROR
            r2.n(r3, r4)
        L3f:
            return
        L40:
            z8.f$c r3 = r2.f363j
            z8.f$c r4 = z8.f.c.ERROR
            r2.n(r3, r4)
            return
    }

    @Override // p514z8.f
    public final Xh.c i() {
            r0 = this;
            Xh.c r0 = r0.f364k
            return r0
    }

    @Override // p514z8.f
    public final java.lang.String id() {
            r0 = this;
            java.lang.String r0 = r0.f357c
            return r0
    }

    public abstract void j(java.io.File r1, java.lang.String r2);

    public final java.lang.String k() {
            r3 = this;
            java.lang.String r0 = java.io.File.separator
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.f360f
            r1.append(r2)
            r1.append(r0)
            java.lang.String r3 = r3.f359e
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }

    public final boolean l(Ak.E<jk.F> r24) {
            r23 = this;
            r1 = r23
            r0 = r24
            com.apple.android.music.download.g r2 = p202ja.J.c()
            com.apple.android.music.download.g r3 = com.apple.android.music.download.g.SDCARD
            r4 = 0
            if (r2 != r3) goto L14
            boolean r5 = p379s8.j.h()
            if (r5 != 0) goto L14
            return r4
        L14:
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.String r7 = r1.k()
            T r8 = r0.f623b
            jk.F r8 = (jk.F) r8
            jk.D r0 = r0.f622a
            int r0 = r0.f61296d
            r9 = 206(0xce, float:2.89E-43)
            r10 = 1
            if (r0 != r9) goto L2b
            r0 = r10
            goto L2c
        L2b:
            r0 = r4
        L2c:
            r11 = 0
            r13 = -1
            r9 = 0
            if (r2 != r3) goto L4b
            boolean r2 = p379s8.j.h()     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L43
            if (r2 != 0) goto L4b
            r21 = r5
            r19 = r11
            goto Lec
        L3f:
            r0 = move-exception
            r8 = r9
            goto L207
        L43:
            r0 = move-exception
            r21 = r5
            r8 = r9
            r19 = r11
            goto Ldf
        L4b:
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L3f java.io.IOException -> Ld9
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> Ld9
            r3 = 4096(0x1000, float:5.74E-42)
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L3f java.io.IOException -> Ld9
            if (r8 == 0) goto L5b
            long r15 = r8.b()     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L43
            goto L5c
        L5b:
            r15 = r11
        L5c:
            long r17 = r2.length()     // Catch: java.lang.Throwable -> L3f java.io.IOException -> Ld9
            int r7 = (r17 > r11 ? 1 : (r17 == r11 ? 0 : -1))
            if (r7 <= 0) goto L66
            long r15 = r15 + r17
        L66:
            r19 = r11
            r11 = r15
            if (r8 == 0) goto L76
            java.io.InputStream r7 = r8.a()     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L70
            goto L77
        L70:
            r0 = move-exception
            r21 = r5
        L73:
            r8 = r9
            goto Ldf
        L76:
            r7 = r9
        L77:
            java.io.FileOutputStream r8 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> Ld1 java.io.IOException -> Ld4
            r8.<init>(r2, r0)     // Catch: java.lang.Throwable -> Ld1 java.io.IOException -> Ld4
            r15 = r19
        L7e:
            java.util.concurrent.atomic.AtomicBoolean r2 = r1.l     // Catch: java.lang.Throwable -> L8e java.io.IOException -> L92
            boolean r2 = r2.get()     // Catch: java.lang.Throwable -> L8e java.io.IOException -> L92
            if (r2 != 0) goto Lc7
            r2 = -1
            if (r7 == 0) goto L97
            int r9 = r7.read(r3)     // Catch: java.lang.Throwable -> L8e java.io.IOException -> L92
            goto L98
        L8e:
            r0 = move-exception
        L8f:
            r9 = r7
            goto L207
        L92:
            r0 = move-exception
            r21 = r5
        L95:
            r9 = r7
            goto Ldf
        L97:
            r9 = r2
        L98:
            if (r9 != r2) goto Lb5
            r8.flush()     // Catch: java.lang.Throwable -> L8e java.io.IOException -> L92
            java.nio.channels.FileChannel r2 = r8.getChannel()     // Catch: java.lang.Throwable -> L8e java.io.IOException -> L92
            long r2 = r2.size()     // Catch: java.lang.Throwable -> L8e java.io.IOException -> L92
            if (r0 == 0) goto La9
            r13 = r2
            goto Laa
        La9:
            r13 = r15
        Laa:
            if (r7 == 0) goto Laf
            r7.close()
        Laf:
            r8.close()
            r21 = r5
            goto Lec
        Lb5:
            r8.write(r3, r4, r9)     // Catch: java.lang.Throwable -> L8e java.io.IOException -> L92
            r21 = r5
            long r4 = (long) r9
            long r15 = r15 + r4
            long r4 = r15 + r17
            r1.m(r4, r11)     // Catch: java.lang.Throwable -> L8e java.io.IOException -> Lc5
            r5 = r21
            r4 = 0
            goto L7e
        Lc5:
            r0 = move-exception
            goto L95
        Lc7:
            r21 = r5
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L8e java.io.IOException -> Lc5
            java.lang.String r3 = "PAUSE"
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L8e java.io.IOException -> Lc5
            throw r0     // Catch: java.lang.Throwable -> L8e java.io.IOException -> Lc5
        Ld1:
            r0 = move-exception
            r8 = r9
            goto L8f
        Ld4:
            r0 = move-exception
            r21 = r5
            r8 = r9
            goto L95
        Ld9:
            r0 = move-exception
            r21 = r5
            r19 = r11
            goto L73
        Ldf:
            r0.getMessage()     // Catch: java.lang.Throwable -> L206
            if (r9 == 0) goto Le7
            r9.close()
        Le7:
            if (r8 == 0) goto Lec
            r8.close()
        Lec:
            int r0 = (r13 > r19 ? 1 : (r13 == r19 ? 0 : -1))
            if (r0 <= 0) goto L200
            z8.f$c r3 = r1.f363j
            z8.f$c r4 = z8.f.c.PAUSED
            if (r3 == r4) goto L1f8
            r3 = r1
            z8.d r3 = (p514z8.d) r3
            H8.b r4 = r3.f356b
            java.lang.String r5 = "ERROR setWritable() "
            java.lang.String r6 = "ERROR setReadable() "
            java.lang.String r7 = "ERROR exists() "
            com.apple.android.music.download.g r8 = p202ja.J.c()
            com.apple.android.music.download.g r9 = com.apple.android.music.download.g.SDCARD
            if (r8 != r9) goto L111
            boolean r8 = p379s8.j.h()
            if (r8 != 0) goto L111
            goto L1b1
        L111:
            z8.a r8 = r3.f87267y
            java.lang.String r9 = r8.f87255i
            java.lang.String r9 = r8.f87257k
            java.lang.String r11 = "HLS"
            boolean r9 = kotlin.jvm.internal.l.c(r9, r11)
            if (r9 == 0) goto L133
            java.lang.String r9 = r8.f87261p
            if (r9 == 0) goto L133
            java.io.File r9 = new java.io.File
            java.lang.String r11 = r8.f87256j
            java.lang.String r12 = java.io.File.separator
            java.lang.String r15 = r8.f87261p
            java.lang.String r11 = J3.C1334e.a(r11, r12, r15)
            r9.<init>(r11)
            goto L142
        L133:
            java.io.File r9 = new java.io.File
            java.lang.String r11 = r8.f87256j
            java.lang.String r12 = java.io.File.separator
            java.lang.String r15 = r8.f87255i
            java.lang.String r11 = J3.C1334e.a(r11, r12, r15)
            r9.<init>(r11)
        L142:
            boolean r11 = r9.exists()     // Catch: java.lang.Exception -> L173
            java.lang.String r12 = "/"
            if (r11 == 0) goto L1c6
            boolean r7 = r9.canRead()     // Catch: java.lang.Exception -> L173
            if (r7 != 0) goto L175
            boolean r7 = r9.setReadable(r10)     // Catch: java.lang.Exception -> L173
            if (r7 == 0) goto L157
            goto L175
        L157:
            java.lang.SecurityException r0 = new java.lang.SecurityException     // Catch: java.lang.Exception -> L173
            java.lang.String r1 = r8.f87256j     // Catch: java.lang.Exception -> L173
            java.lang.String r2 = r8.f87255i     // Catch: java.lang.Exception -> L173
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L173
            r4.<init>(r6)     // Catch: java.lang.Exception -> L173
            r4.append(r1)     // Catch: java.lang.Exception -> L173
            r4.append(r12)     // Catch: java.lang.Exception -> L173
            r4.append(r2)     // Catch: java.lang.Exception -> L173
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Exception -> L173
            r0.<init>(r1)     // Catch: java.lang.Exception -> L173
            throw r0     // Catch: java.lang.Exception -> L173
        L173:
            r0 = move-exception
            goto L1e2
        L175:
            boolean r6 = r9.canWrite()     // Catch: java.lang.Exception -> L173
            if (r6 != 0) goto L19e
            boolean r6 = r9.setWritable(r10)     // Catch: java.lang.Exception -> L173
            if (r6 == 0) goto L182
            goto L19e
        L182:
            java.lang.SecurityException r0 = new java.lang.SecurityException     // Catch: java.lang.Exception -> L173
            java.lang.String r1 = r8.f87256j     // Catch: java.lang.Exception -> L173
            java.lang.String r2 = r8.f87255i     // Catch: java.lang.Exception -> L173
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L173
            r4.<init>(r5)     // Catch: java.lang.Exception -> L173
            r4.append(r1)     // Catch: java.lang.Exception -> L173
            r4.append(r12)     // Catch: java.lang.Exception -> L173
            r4.append(r2)     // Catch: java.lang.Exception -> L173
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Exception -> L173
            r0.<init>(r1)     // Catch: java.lang.Exception -> L173
            throw r0     // Catch: java.lang.Exception -> L173
        L19e:
            p514z8.d.o(r9, r8)     // Catch: java.lang.Exception -> L173
            r8.f87254h = r13     // Catch: java.lang.Exception -> L173
            r5 = 1024(0x400, float:1.435E-42)
            long r5 = (long) r5     // Catch: java.lang.Exception -> L173
            long r5 = r13 / r5
            r4.setFileSize(r5)     // Catch: java.lang.Exception -> L173
            java.lang.String r5 = r9.getAbsolutePath()     // Catch: java.lang.Exception -> L173
            r4.f6190y = r5     // Catch: java.lang.Exception -> L173
        L1b1:
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r21
            int r5 = (r3 > r19 ? 1 : (r3 == r19 ? 0 : -1))
            if (r5 > 0) goto L1bd
            r3 = 1
        L1bd:
            r5 = 8
            long r5 = (long) r5
            long r13 = r13 * r5
            long r13 = r13 / r3
            r1.k()
            goto L200
        L1c6:
            java.lang.SecurityException r0 = new java.lang.SecurityException     // Catch: java.lang.Exception -> L173
            java.lang.String r1 = r8.f87256j     // Catch: java.lang.Exception -> L173
            java.lang.String r2 = r8.f87255i     // Catch: java.lang.Exception -> L173
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L173
            r4.<init>(r7)     // Catch: java.lang.Exception -> L173
            r4.append(r1)     // Catch: java.lang.Exception -> L173
            r4.append(r12)     // Catch: java.lang.Exception -> L173
            r4.append(r2)     // Catch: java.lang.Exception -> L173
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Exception -> L173
            r0.<init>(r1)     // Catch: java.lang.Exception -> L173
            throw r0     // Catch: java.lang.Exception -> L173
        L1e2:
            java.lang.String r1 = r0.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Catch Ex:"
            r2.<init>(r4)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r3.j(r9, r1)
            throw r0
        L1f8:
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.String r1 = "SHOULD NOT BE IN PAUSED STATE"
            r0.<init>(r1)
            throw r0
        L200:
            if (r0 <= 0) goto L204
            r4 = r10
            goto L205
        L204:
            r4 = 0
        L205:
            return r4
        L206:
            r0 = move-exception
        L207:
            if (r9 == 0) goto L20c
            r9.close()
        L20c:
            if (r8 == 0) goto L211
            r8.close()
        L211:
            throw r0
    }

    public final void m(long r12, long r14) {
            r11 = this;
            z8.e r0 = r11.f361g
            boolean r1 = r0.f87269b
            if (r1 == 0) goto L31
            Xh.c r1 = r11.f364k
            boolean r2 = r1.q()
            if (r2 == 0) goto L31
            double r2 = (double) r12
            r4 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r2 = r2 * r4
            double r4 = (double) r14
            double r2 = r2 / r4
            int r4 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r4 == 0) goto L21
            double r4 = r11.f362h
            double r6 = r0.f87270c
            double r4 = r4 + r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L31
        L21:
            r11.f362h = r2
            z8.f$b r4 = new z8.f$b
            java.lang.String r5 = r11.f357c
            H8.b r6 = r11.f356b
            r7 = r12
            r9 = r14
            r4.<init>(r5, r6, r7, r9)
            r1.c(r4)
        L31:
            return
    }

    public final void n(z8.f.c r4, z8.f.c r5) {
            r3 = this;
            r3.f363j = r5
            z8.e r0 = r3.f361g
            boolean r0 = r0.f87268a
            if (r0 == 0) goto L1c
            Xh.c r0 = r3.f364k
            boolean r1 = r0.q()
            if (r1 == 0) goto L1c
            z8.f$d r1 = new z8.f$d
            java.lang.String r2 = r3.f357c
            H8.b r3 = r3.f356b
            r1.<init>(r2, r3, r4, r5)
            r0.c(r1)
        L1c:
            return
    }

    @Override // p514z8.f
    public final void pause() {
            r3 = this;
            Ak.d<jk.F> r0 = r3.f365x
            if (r0 == 0) goto L7
            r0.cancel()
        L7:
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.l
            r1 = 0
            r2 = 1
            r0.weakCompareAndSet(r1, r2)
            Ak.d<jk.F> r0 = r3.f365x
            if (r0 == 0) goto L15
            r0.L()
        L15:
            java.util.Objects.toString(r0)
            z8.f$c r0 = r3.f363j
            z8.f$c r1 = z8.f.c.PAUSED
            r3.n(r0, r1)
            return
    }

    @Override // p514z8.f
    public final void run() {
            r2 = this;
            Ak.G r0 = A8.c.f366a
            java.lang.String r0 = r2.f358d
            r1 = 0
            Ak.d r0 = A8.c.a(r0, r1)
            r2.f365x = r0
            if (r0 == 0) goto L10
            r0.l0(r2)
        L10:
            Ak.d<jk.F> r2 = r2.f365x
            java.util.Objects.toString(r2)
            return
    }

    @Override // p514z8.f
    public final z8.f.c state() {
            r0 = this;
            z8.f$c r0 = r0.f363j
            return r0
    }

    @Override // p514z8.f
    public final z8.f.e type() {
            r0 = this;
            z8.f$e r0 = r0.f355a
            return r0
    }
}
