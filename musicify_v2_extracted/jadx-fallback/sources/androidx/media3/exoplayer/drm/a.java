package androidx.media3.exoplayer.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements androidx.media3.exoplayer.drm.f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public androidx.media3.exoplayer.drm.p.b f31848A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<p509z3.C7053p.b> f31849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.AbstractCollection f31850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.p f31851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.a.InterfaceC0374a f31852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.a.b f31853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f31854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f31855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, java.lang.String> f31856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3.C0998p<androidx.media3.exoplayer.drm.j.a> f31857i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final V3.i f31858j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final J3.R0 f31859k;
    public final androidx.media3.exoplayer.drm.x l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final java.util.UUID f31860m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final android.os.Looper f31861n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.a.e f31862o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final java.lang.Object f31863p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f31864q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f31865r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public android.os.HandlerThread f31866s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public androidx.media3.exoplayer.drm.a.c f31867t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public H3.b f31868u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.media3.exoplayer.drm.f.a f31869v;
    public byte[] w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public byte[] f31870x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public androidx.media3.exoplayer.drm.p.a f31871y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public androidx.media3.exoplayer.drm.v.a f31872z;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0374a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"HandlerLeak"})
    public class c extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f31873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.media3.exoplayer.drm.a f31874b;

        public c(androidx.media3.exoplayer.drm.a r1, android.os.Looper r2) {
                r0 = this;
                r0.f31874b = r1
                r0.<init>(r2)
                return
        }

        public final void a(int r8, java.lang.Object r9, boolean r10) {
                r7 = this;
                androidx.media3.exoplayer.drm.a$d r0 = new androidx.media3.exoplayer.drm.a$d
                java.util.concurrent.atomic.AtomicLong r1 = R3.C1867q.f16792g
                long r1 = r1.getAndIncrement()
                long r4 = android.os.SystemClock.elapsedRealtime()
                r6 = r9
                r3 = r10
                r0.<init>(r1, r3, r4, r6)
                android.os.Message r7 = r7.obtainMessage(r8, r0)
                r7.sendToTarget()
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r24) {
                r23 = this;
                r1 = r23
                r2 = r24
                java.lang.String r0 = "RequestHandler::handleMessage() MSG_PROVISION executeProvisionRequest uuid: "
                java.lang.String r3 = "RequestHandler::handleMessage() MSG_KEYS executeKeyRequest uuid: "
                java.lang.String r4 = "RequestHandler::handleMessage() MSG_CERT executeKeyRequest uuid: "
                java.lang.Object r5 = r2.obj
                androidx.media3.exoplayer.drm.a$d r5 = (androidx.media3.exoplayer.drm.a.d) r5
                r6 = 3
                r7 = 1
                int r8 = r2.what     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                if (r8 == r7) goto Lb6
                r0 = 2
                if (r8 == r0) goto L5c
                if (r8 != r6) goto L56
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                r0.<init>(r4)     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.a r3 = r1.f31874b     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                java.util.UUID r3 = r3.f31860m     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                r0.append(r3)     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                C3.C1005x.b(r0)     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.a r0 = r1.f31874b     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.p r0 = r0.f31851c     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                byte[] r0 = r0.d()     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                int r3 = r0.length     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                if (r3 != 0) goto L49
                androidx.media3.exoplayer.drm.a r0 = r1.f31874b     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.x r3 = r0.l     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                java.util.UUID r0 = r0.f31860m     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.x$a r0 = r3.executeCertRequest(r0)     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                goto L169
            L43:
                r0 = move-exception
                goto Ld9
            L46:
                r0 = move-exception
                goto Le0
            L49:
                java.lang.String r3 = "RequestHandler::handleMessage() FOUND A LOCAL CERT"
                C3.C1005x.b(r3)     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.x$a r3 = new androidx.media3.exoplayer.drm.x$a     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                r3.<init>(r0)     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                r0 = r3
                goto L169
            L56:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                r0.<init>()     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                throw r0     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
            L5c:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                r0.<init>(r3)     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.a r3 = r1.f31874b     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                java.util.UUID r3 = r3.f31860m     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                r0.append(r3)     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                C3.C1005x.b(r0)     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.a r0 = r1.f31874b     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.x r3 = r0.l     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                java.util.UUID r0 = r0.f31860m     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                java.lang.Object r4 = r5.f31878d     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.p$a r4 = (androidx.media3.exoplayer.drm.p.a) r4     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.x$a r0 = r3.executeLicenseKeyRequest(r0, r4)     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.a r3 = r1.f31874b     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                java.lang.Object r3 = r3.f31863p     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                monitor-enter(r3)     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.a r4 = r1.f31874b     // Catch: java.lang.Throwable -> Laf
                androidx.media3.exoplayer.drm.v$a r4 = r4.f31872z     // Catch: java.lang.Throwable -> Laf
                if (r4 == 0) goto Lb1
                R3.q r8 = r0.f31969b     // Catch: java.lang.Throwable -> Laf
                if (r8 == 0) goto Lb1
                long r9 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Laf
                long r11 = r5.f31877c     // Catch: java.lang.Throwable -> Laf
                long r19 = r9 - r11
                R3.q r13 = new R3.q     // Catch: java.lang.Throwable -> Laf
                long r9 = r8.f16796d     // Catch: java.lang.Throwable -> Laf
                long r11 = r8.f16798f     // Catch: java.lang.Throwable -> Laf
                F3.n r14 = r8.f16793a     // Catch: java.lang.Throwable -> Laf
                android.net.Uri r15 = r8.f16794b     // Catch: java.lang.Throwable -> Laf
                java.util.Map<java.lang.String, java.util.List<java.lang.String>> r8 = r8.f16795c     // Catch: java.lang.Throwable -> Laf
                r16 = r8
                r17 = r9
                r21 = r11
                r13.<init>(r14, r15, r16, r17, r19, r21)     // Catch: java.lang.Throwable -> Laf
                Uf.E$a<R3.q> r4 = r4.f31967a     // Catch: java.lang.Throwable -> Laf
                r4.c(r13)     // Catch: java.lang.Throwable -> Laf
                goto Lb1
            Laf:
                r0 = move-exception
                goto Lb4
            Lb1:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Laf
                goto L169
            Lb4:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Laf
                throw r0     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
            Lb6:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                r3.<init>(r0)     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.a r0 = r1.f31874b     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                java.util.UUID r0 = r0.f31860m     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                r3.append(r0)     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                java.lang.String r0 = r3.toString()     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                C3.C1005x.b(r0)     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.a r0 = r1.f31874b     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.x r3 = r0.l     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                java.util.UUID r0 = r0.f31860m     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                java.lang.Object r4 = r5.f31878d     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.p$b r4 = (androidx.media3.exoplayer.drm.p.b) r4     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                androidx.media3.exoplayer.drm.x$a r0 = r3.executeProvisionRequest(r0, r4)     // Catch: java.lang.Exception -> L43 androidx.media3.exoplayer.drm.y -> L46
                goto L169
            Ld9:
                java.lang.String r3 = "Key/provisioning request produced an unexpected exception. Not retrying."
                C3.C1005x.h(r3, r0)
                goto L169
            Le0:
                java.lang.Object r3 = r2.obj
                androidx.media3.exoplayer.drm.a$d r3 = (androidx.media3.exoplayer.drm.a.d) r3
                boolean r4 = r3.f31876b
                if (r4 != 0) goto Lea
                goto L169
            Lea:
                int r4 = r3.f31879e
                int r4 = r4 + r7
                r3.f31879e = r4
                androidx.media3.exoplayer.drm.a r7 = r1.f31874b
                V3.i r7 = r7.f31858j
                int r6 = r7.getMinimumLoadableRetryCount(r6)
                if (r4 <= r6) goto Lfb
                goto L169
            Lfb:
                R3.q r7 = new R3.q
                F3.n r8 = r0.f31974a
                android.net.Uri r9 = r0.f31975b
                java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10 = r0.f31976c
                long r11 = android.os.SystemClock.elapsedRealtime()
                long r13 = android.os.SystemClock.elapsedRealtime()
                r4 = r7
                long r6 = r3.f31877c
                long r13 = r13 - r6
                long r6 = r0.f31977d
                r15 = r6
                r7 = r4
                r7.<init>(r8, r9, r10, r11, r13, r15)
                java.lang.Throwable r6 = r0.getCause()
                boolean r6 = r6 instanceof java.io.IOException
                if (r6 == 0) goto L125
                java.lang.Throwable r6 = r0.getCause()
                java.io.IOException r6 = (java.io.IOException) r6
                goto L12e
            L125:
                androidx.media3.exoplayer.drm.a$f r6 = new androidx.media3.exoplayer.drm.a$f
                java.lang.Throwable r7 = r0.getCause()
                r6.<init>(r7)
            L12e:
                androidx.media3.exoplayer.drm.a r7 = r1.f31874b
                V3.i r7 = r7.f31858j
                V3.i$c r8 = new V3.i$c
                int r3 = r3.f31879e
                r8.<init>(r3, r6)
                long r6 = r7.a(r8)
                r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r3 != 0) goto L147
                goto L169
            L147:
                androidx.media3.exoplayer.drm.a r3 = r1.f31874b
                java.lang.Object r3 = r3.f31863p
                monitor-enter(r3)
                androidx.media3.exoplayer.drm.a r8 = r1.f31874b     // Catch: java.lang.Throwable -> L193
                androidx.media3.exoplayer.drm.v$a r8 = r8.f31872z     // Catch: java.lang.Throwable -> L193
                if (r8 == 0) goto L157
                Uf.E$a<R3.q> r8 = r8.f31967a     // Catch: java.lang.Throwable -> L193
                r8.c(r4)     // Catch: java.lang.Throwable -> L193
            L157:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L193
                monitor-enter(r23)
                boolean r3 = r1.f31873a     // Catch: java.lang.Throwable -> L166
                if (r3 != 0) goto L168
                android.os.Message r0 = android.os.Message.obtain(r2)     // Catch: java.lang.Throwable -> L166
                r1.sendMessageDelayed(r0, r6)     // Catch: java.lang.Throwable -> L166
                monitor-exit(r23)     // Catch: java.lang.Throwable -> L166
                goto L18e
            L166:
                r0 = move-exception
                goto L191
            L168:
                monitor-exit(r23)     // Catch: java.lang.Throwable -> L166
            L169:
                androidx.media3.exoplayer.drm.a r3 = r1.f31874b
                V3.i r3 = r3.f31858j
                long r6 = r5.f31875a
                r3.getClass()
                monitor-enter(r23)
                boolean r3 = r1.f31873a     // Catch: java.lang.Throwable -> L18b
                if (r3 != 0) goto L18d
                androidx.media3.exoplayer.drm.a r3 = r1.f31874b     // Catch: java.lang.Throwable -> L18b
                androidx.media3.exoplayer.drm.a$e r3 = r3.f31862o     // Catch: java.lang.Throwable -> L18b
                int r2 = r2.what     // Catch: java.lang.Throwable -> L18b
                java.lang.Object r4 = r5.f31878d     // Catch: java.lang.Throwable -> L18b
                android.util.Pair r0 = android.util.Pair.create(r4, r0)     // Catch: java.lang.Throwable -> L18b
                android.os.Message r0 = r3.obtainMessage(r2, r0)     // Catch: java.lang.Throwable -> L18b
                r0.sendToTarget()     // Catch: java.lang.Throwable -> L18b
                goto L18d
            L18b:
                r0 = move-exception
                goto L18f
            L18d:
                monitor-exit(r23)     // Catch: java.lang.Throwable -> L18b
            L18e:
                return
            L18f:
                monitor-exit(r23)     // Catch: java.lang.Throwable -> L18b
                throw r0
            L191:
                monitor-exit(r23)     // Catch: java.lang.Throwable -> L166
                throw r0
            L193:
                r0 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L193
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f31875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f31876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f31877c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.Object f31878d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f31879e;

        public d(long r1, boolean r3, long r4, java.lang.Object r6) {
                r0 = this;
                r0.<init>()
                r0.f31875a = r1
                r0.f31876b = r3
                r0.f31877c = r4
                r0.f31878d = r6
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"HandlerLeak"})
    public class e extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.media3.exoplayer.drm.a f31880a;

        public e(androidx.media3.exoplayer.drm.a r1, android.os.Looper r2) {
                r0 = this;
                r0.f31880a = r1
                r0.<init>(r2)
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r10) {
                r9 = this;
                java.lang.Object r0 = r10.obj
                android.util.Pair r0 = (android.util.Pair) r0
                java.lang.Object r1 = r0.first
                java.lang.Object r0 = r0.second
                int r10 = r10.what
                r2 = 0
                r3 = 0
                r4 = 2
                r5 = 1
                if (r10 == r5) goto L1bb
                if (r10 == r4) goto L96
                r1 = 3
                if (r10 == r1) goto L17
                goto L21f
            L17:
                java.lang.String r10 = "ResponseHandler::handleMessage() MSG_CERT"
                C3.C1005x.b(r10)
                androidx.media3.exoplayer.drm.a r9 = r9.f31880a
                r9.getClass()
                java.lang.String r10 = "onCertificateResponse() certificateData: "
                java.lang.String r1 = "onCertificateResponse() IN"
                C3.C1005x.b(r1)
                boolean r1 = r9.g()
                if (r1 != 0) goto L35
                java.lang.String r9 = "onCertificateResponse() This event is stale"
                C3.C1005x.b(r9)
                goto L21f
            L35:
                boolean r1 = r0 instanceof java.lang.Exception
                java.lang.String r2 = "onCertificateResponse() ERROR "
                if (r1 == 0) goto L55
                java.lang.Exception r0 = (java.lang.Exception) r0
                java.lang.StringBuilder r10 = new java.lang.StringBuilder
                r10.<init>(r2)
                java.lang.String r1 = r0.getMessage()
                r10.append(r1)
                java.lang.String r10 = r10.toString()
                C3.C1005x.d(r10)
                r9.i(r0, r3)
                goto L21f
            L55:
                androidx.media3.exoplayer.drm.x$a r0 = (androidx.media3.exoplayer.drm.x.a) r0     // Catch: java.lang.Exception -> L78
                byte[] r0 = r0.f31968a     // Catch: java.lang.Exception -> L78
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L78
                r1.<init>(r10)     // Catch: java.lang.Exception -> L78
                int r10 = r0.length     // Catch: java.lang.Exception -> L78
                r1.append(r10)     // Catch: java.lang.Exception -> L78
                java.lang.String r10 = r1.toString()     // Catch: java.lang.Exception -> L78
                C3.C1005x.b(r10)     // Catch: java.lang.Exception -> L78
                androidx.media3.exoplayer.drm.p r10 = r9.f31851c     // Catch: java.lang.Exception -> L78
                r10.a(r0)     // Catch: java.lang.Exception -> L78
                boolean r10 = r9.j()     // Catch: java.lang.Exception -> L78
                if (r10 == 0) goto L8f
                r9.f(r5)     // Catch: java.lang.Exception -> L78
                goto L8f
            L78:
                r10 = move-exception
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>(r2)
                java.lang.String r1 = r10.getMessage()
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                C3.C1005x.d(r0)
                r9.i(r10, r3)
            L8f:
                java.lang.String r9 = "onCertificateResponse() OUT"
                C3.C1005x.b(r9)
                goto L21f
            L96:
                java.lang.String r10 = "ResponseHandler::handleMessage() MSG_KEYS"
                C3.C1005x.b(r10)
                androidx.media3.exoplayer.drm.a r9 = r9.f31880a
                java.lang.String r10 = "onKeyResponse() state: "
                java.lang.String r4 = "onKeyResponse() keySetIdLen: "
                java.lang.String r6 = "onKeyResponse() pushing keys sessionId: "
                androidx.media3.exoplayer.drm.p$a r7 = r9.f31871y
                if (r1 != r7) goto L1a7
                boolean r1 = r9.g()
                if (r1 != 0) goto Laf
                goto L1a7
            Laf:
                java.lang.Object r1 = r9.f31863p
                monitor-enter(r1)
                androidx.media3.exoplayer.drm.v$a r7 = r9.f31872z     // Catch: java.lang.Throwable -> L1a4
                r7.getClass()     // Catch: java.lang.Throwable -> L1a4
                androidx.media3.exoplayer.drm.v r8 = new androidx.media3.exoplayer.drm.v     // Catch: java.lang.Throwable -> L1a4
                r8.<init>()     // Catch: java.lang.Throwable -> L1a4
                Uf.E$a<R3.q> r7 = r7.f31967a     // Catch: java.lang.Throwable -> L1a4
                r7.g()     // Catch: java.lang.Throwable -> L1a4
                r9.f31872z = r2     // Catch: java.lang.Throwable -> L1a4
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L1a4
                boolean r1 = r0 instanceof java.lang.Exception
                if (r1 != 0) goto L198
                boolean r1 = r0 instanceof java.lang.NoSuchMethodError
                if (r1 == 0) goto Lce
                goto L198
            Lce:
                androidx.media3.exoplayer.drm.x$a r0 = (androidx.media3.exoplayer.drm.x.a) r0     // Catch: java.lang.Throwable -> L10b
                androidx.media3.exoplayer.drm.e r0 = r0.f31970c     // Catch: java.lang.Throwable -> L10b
                byte[] r1 = r0.f31917c     // Catch: java.lang.Throwable -> L10b
                java.lang.String r2 = "onKeyResponse() mode: 0, status: 0"
                C3.C1005x.b(r2)     // Catch: java.lang.Throwable -> L10b
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L10b
                r2.<init>(r6)     // Catch: java.lang.Throwable -> L10b
                byte[] r3 = r9.w     // Catch: java.lang.Throwable -> L10b
                java.lang.String r3 = C3.d0.a0(r3)     // Catch: java.lang.Throwable -> L10b
                r2.append(r3)     // Catch: java.lang.Throwable -> L10b
                java.lang.String r3 = " key: "
                r2.append(r3)     // Catch: java.lang.Throwable -> L10b
                java.lang.String r3 = C3.d0.a0(r1)     // Catch: java.lang.Throwable -> L10b
                r2.append(r3)     // Catch: java.lang.Throwable -> L10b
                java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L10b
                C3.C1005x.b(r2)     // Catch: java.lang.Throwable -> L10b
                androidx.media3.exoplayer.drm.p r2 = r9.f31851c     // Catch: java.lang.Throwable -> L10b
                byte[] r3 = r9.w     // Catch: java.lang.Throwable -> L10b
                byte[] r1 = r2.provideKeyResponse(r3, r1)     // Catch: java.lang.Throwable -> L10b
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L10b
                r2.<init>(r4)     // Catch: java.lang.Throwable -> L10b
                if (r1 == 0) goto L10d
                int r3 = r1.length     // Catch: java.lang.Throwable -> L10b
                goto L10e
            L10b:
                r10 = move-exception
                goto L17e
            L10d:
                r3 = -1
            L10e:
                r2.append(r3)     // Catch: java.lang.Throwable -> L10b
                java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L10b
                C3.C1005x.b(r2)     // Catch: java.lang.Throwable -> L10b
                byte[] r2 = r9.f31870x     // Catch: java.lang.Throwable -> L10b
                if (r2 == 0) goto L12e
                if (r1 == 0) goto L12e
                int r2 = r1.length     // Catch: java.lang.Throwable -> L10b
                if (r2 == 0) goto L12e
                r9.f31870x = r1     // Catch: java.lang.Throwable -> L10b
                androidx.media3.exoplayer.drm.e$a r2 = r0.a()     // Catch: java.lang.Throwable -> L10b
                r2.f31925c = r1     // Catch: java.lang.Throwable -> L10b
                androidx.media3.exoplayer.drm.e r1 = new androidx.media3.exoplayer.drm.e     // Catch: java.lang.Throwable -> L10b
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L10b
            L12e:
                long r1 = r0.f31915a     // Catch: java.lang.Throwable -> L10b
                r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 == 0) goto L13d
                java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L10b
                goto L146
            L13d:
                long r0 = r0.f31918d     // Catch: java.lang.Throwable -> L10b
                int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r0 == 0) goto L146
                java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L10b
            L146:
                r0 = 4
                r9.f31864q = r0     // Catch: java.lang.Throwable -> L10b
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L10b
                r0.<init>(r10)     // Catch: java.lang.Throwable -> L10b
                int r10 = r9.f31864q     // Catch: java.lang.Throwable -> L10b
                r0.append(r10)     // Catch: java.lang.Throwable -> L10b
                java.lang.String r10 = " drmKeysLoaded"
                r0.append(r10)     // Catch: java.lang.Throwable -> L10b
                java.lang.String r10 = r0.toString()     // Catch: java.lang.Throwable -> L10b
                C3.C1005x.b(r10)     // Catch: java.lang.Throwable -> L10b
                C3.p<androidx.media3.exoplayer.drm.j$a> r10 = r9.f31857i     // Catch: java.lang.Throwable -> L10b
                java.lang.Object r0 = r10.f1798a     // Catch: java.lang.Throwable -> L10b
                monitor-enter(r0)     // Catch: java.lang.Throwable -> L10b
                java.util.Set<E> r10 = r10.f1800c     // Catch: java.lang.Throwable -> L17b
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L17b
                java.util.Iterator r10 = r10.iterator()     // Catch: java.lang.Throwable -> L10b java.lang.Throwable -> L10b
            L16b:
                boolean r0 = r10.hasNext()     // Catch: java.lang.Throwable -> L10b java.lang.Throwable -> L10b
                if (r0 == 0) goto L21f
                java.lang.Object r0 = r10.next()     // Catch: java.lang.Throwable -> L10b java.lang.Throwable -> L10b
                androidx.media3.exoplayer.drm.j$a r0 = (androidx.media3.exoplayer.drm.j.a) r0     // Catch: java.lang.Throwable -> L10b java.lang.Throwable -> L10b
                r0.a(r8)     // Catch: java.lang.Throwable -> L10b java.lang.Throwable -> L10b
                goto L16b
            L17b:
                r10 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L17b
                throw r10     // Catch: java.lang.Throwable -> L10b java.lang.Throwable -> L10b
            L17e:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "onKeyResponse() ERROR "
                r0.<init>(r1)
                java.lang.String r1 = r10.getMessage()
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                C3.C1005x.d(r0)
                r9.i(r10, r5)
                goto L21f
            L198:
                java.lang.String r10 = "onKeyResponse() response is an Exception"
                C3.C1005x.b(r10)
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                r9.i(r0, r3)
                goto L21f
            L1a4:
                r9 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L1a4
                throw r9
            L1a7:
                java.lang.String r10 = "onKeyResponse() This event is stale"
                C3.C1005x.b(r10)
                boolean r10 = r0 instanceof java.lang.Exception
                if (r10 == 0) goto L21f
                java.lang.String r10 = "onKeyResponse() stale response is an Exception"
                C3.C1005x.b(r10)
                java.lang.Exception r0 = (java.lang.Exception) r0
                r9.i(r0, r3)
                goto L21f
            L1bb:
                java.lang.String r10 = "ResponseHandler::handleMessage() MSG_PROVISION"
                C3.C1005x.b(r10)
                androidx.media3.exoplayer.drm.a r9 = r9.f31880a
                androidx.media3.exoplayer.drm.p$b r10 = r9.f31848A
                if (r1 != r10) goto L21f
                int r10 = r9.f31864q
                if (r10 == r4) goto L1d1
                boolean r10 = r9.g()
                if (r10 != 0) goto L1d1
                goto L21f
            L1d1:
                r9.f31848A = r2
                boolean r10 = r0 instanceof java.lang.Exception
                androidx.media3.exoplayer.drm.a$a r1 = r9.f31852d
                if (r10 == 0) goto L1e1
                java.lang.Exception r0 = (java.lang.Exception) r0
                androidx.media3.exoplayer.drm.b$e r1 = (androidx.media3.exoplayer.drm.b.e) r1
                r1.a(r0, r3)
                goto L21f
            L1e1:
                androidx.media3.exoplayer.drm.p r9 = r9.f31851c     // Catch: java.lang.Exception -> L219
                androidx.media3.exoplayer.drm.x$a r0 = (androidx.media3.exoplayer.drm.x.a) r0     // Catch: java.lang.Exception -> L219
                byte[] r10 = r0.f31968a     // Catch: java.lang.Exception -> L219
                r9.provideProvisionResponse(r10)     // Catch: java.lang.Exception -> L219
                androidx.media3.exoplayer.drm.b$e r1 = (androidx.media3.exoplayer.drm.b.e) r1
                r1.f31909b = r2
                java.util.HashSet r9 = r1.f31908a
                Uf.E r10 = Uf.E.y(r9)
                r9.clear()
                Uf.E$b r9 = r10.B(r3)
            L1fb:
                boolean r10 = r9.hasNext()
                if (r10 == 0) goto L21f
                java.lang.Object r10 = r9.next()
                androidx.media3.exoplayer.drm.a r10 = (androidx.media3.exoplayer.drm.a) r10
                r10.getClass()
                java.lang.String r0 = "onProvisionCompleted()"
                C3.C1005x.b(r0)
                boolean r0 = r10.j()
                if (r0 == 0) goto L1fb
                r10.f(r5)
                goto L1fb
            L219:
                r9 = move-exception
                androidx.media3.exoplayer.drm.b$e r1 = (androidx.media3.exoplayer.drm.b.e) r1
                r1.a(r9, r5)
            L21f:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends java.io.IOException {
    }

    public a(java.util.UUID r1, androidx.media3.exoplayer.drm.p r2, androidx.media3.exoplayer.drm.a.InterfaceC0374a r3, androidx.media3.exoplayer.drm.a.b r4, java.util.List r5, boolean r6, boolean r7, byte[] r8, java.util.HashMap r9, androidx.media3.exoplayer.drm.x r10, android.os.Looper r11, V3.i r12, J3.R0 r13) {
            r0 = this;
            r0.<init>()
            r0.f31860m = r1
            r0.f31852d = r3
            r0.f31853e = r4
            r0.f31851c = r2
            r0.f31854f = r6
            r0.f31855g = r7
            r1 = 0
            r2 = 2
            if (r8 == 0) goto L40
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "DefaultDrmSession() offlineLicenseKeySetId: "
            r3.<init>(r4)
            int r4 = C3.d0.f1720a
            java.lang.String r4 = android.util.Base64.encodeToString(r8, r2)
            r3.append(r4)
            java.lang.String r4 = " hasSchemaData: "
            r3.append(r4)
            if (r5 == 0) goto L2c
            r4 = 1
            goto L2d
        L2c:
            r4 = 0
        L2d:
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            C3.C1005x.b(r3)
            r0.f31870x = r8
            java.util.AbstractCollection r5 = (java.util.AbstractCollection) r5
            r0.f31850b = r5
            r0.f31849a = r1
            goto L5d
        L40:
            r0.f31850b = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "DefaultDrmSession() numOfSchemeDatas: "
            r1.<init>(r3)
            int r3 = r5.size()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            C3.C1005x.b(r1)
            java.util.List r1 = java.util.Collections.unmodifiableList(r5)
            r0.f31849a = r1
        L5d:
            r0.f31856h = r9
            r0.l = r10
            C3.p r1 = new C3.p
            r1.<init>()
            r0.f31857i = r1
            r0.f31858j = r12
            r0.f31859k = r13
            r0.f31864q = r2
            r0.f31861n = r11
            androidx.media3.exoplayer.drm.a$e r1 = new androidx.media3.exoplayer.drm.a$e
            r1.<init>(r0, r11)
            r0.f31862o = r1
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f31863p = r1
            return
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final java.util.UUID a() {
            r0 = this;
            r0.l()
            java.util.UUID r0 = r0.f31860m
            return r0
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final H3.b b() {
            r0 = this;
            r0.l()
            H3.b r0 = r0.f31868u
            return r0
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final void c(androidx.media3.exoplayer.drm.j.a r8) {
            r7 = this;
            r7.l()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "acquire() IN currReferenceCount: "
            r0.<init>(r1)
            int r1 = r7.f31865r
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.b(r0)
            int r0 = r7.f31865r
            r1 = 0
            if (r0 >= 0) goto L30
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "acquire() Session reference count less than zero: "
            r0.<init>(r2)
            int r2 = r7.f31865r
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            C3.C1005x.d(r0)
            r7.f31865r = r1
        L30:
            r0 = 1
            if (r8 == 0) goto L7b
            C3.p<androidx.media3.exoplayer.drm.j$a> r2 = r7.f31857i
            java.lang.Object r3 = r2.f1798a
            monitor-enter(r3)
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L63
            java.util.List<E> r5 = r2.f1801d     // Catch: java.lang.Throwable -> L63
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L63
            r4.add(r8)     // Catch: java.lang.Throwable -> L63
            java.util.List r4 = java.util.Collections.unmodifiableList(r4)     // Catch: java.lang.Throwable -> L63
            r2.f1801d = r4     // Catch: java.lang.Throwable -> L63
            java.util.HashMap r4 = r2.f1799b     // Catch: java.lang.Throwable -> L63
            java.lang.Object r4 = r4.get(r8)     // Catch: java.lang.Throwable -> L63
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L63
            if (r4 != 0) goto L65
            java.util.HashSet r5 = new java.util.HashSet     // Catch: java.lang.Throwable -> L63
            java.util.Set<E> r6 = r2.f1800c     // Catch: java.lang.Throwable -> L63
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L63
            r5.add(r8)     // Catch: java.lang.Throwable -> L63
            java.util.Set r5 = java.util.Collections.unmodifiableSet(r5)     // Catch: java.lang.Throwable -> L63
            r2.f1800c = r5     // Catch: java.lang.Throwable -> L63
            goto L65
        L63:
            r7 = move-exception
            goto L79
        L65:
            java.util.HashMap r2 = r2.f1799b     // Catch: java.lang.Throwable -> L63
            if (r4 == 0) goto L6f
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> L63
            int r4 = r4 + r0
            goto L70
        L6f:
            r4 = r0
        L70:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L63
            r2.put(r8, r4)     // Catch: java.lang.Throwable -> L63
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L63
            goto L7b
        L79:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L63
            throw r7
        L7b:
            int r2 = r7.f31865r
            int r2 = r2 + r0
            r7.f31865r = r2
            if (r2 != r0) goto Lae
            int r8 = r7.f31864q
            r2 = 2
            if (r8 != r2) goto L88
            r1 = r0
        L88:
            F3.m.y(r1)
            android.os.HandlerThread r8 = new android.os.HandlerThread
            java.lang.String r1 = "ExoPlayer:DrmRequestHandler"
            r8.<init>(r1)
            r7.f31866s = r8
            r8.start()
            androidx.media3.exoplayer.drm.a$c r8 = new androidx.media3.exoplayer.drm.a$c
            android.os.HandlerThread r1 = r7.f31866s
            android.os.Looper r1 = r1.getLooper()
            r8.<init>(r7, r1)
            r7.f31867t = r8
            boolean r8 = r7.j()
            if (r8 == 0) goto Lc3
            r7.f(r0)
            goto Lc3
        Lae:
            if (r8 == 0) goto Lc3
            boolean r1 = r7.g()
            if (r1 == 0) goto Lc3
            C3.p<androidx.media3.exoplayer.drm.j$a> r1 = r7.f31857i
            int r1 = r1.d(r8)
            if (r1 != r0) goto Lc3
            int r0 = r7.f31864q
            r8.c(r0)
        Lc3:
            androidx.media3.exoplayer.drm.a$b r8 = r7.f31853e
            androidx.media3.exoplayer.drm.b$f r8 = (androidx.media3.exoplayer.drm.b.f) r8
            androidx.media3.exoplayer.drm.b r8 = r8.f31910a
            long r0 = r8.l
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Le1
            java.util.Set<androidx.media3.exoplayer.drm.a> r0 = r8.f31893o
            r0.remove(r7)
            android.os.Handler r8 = r8.f31899u
            r8.getClass()
            r8.removeCallbacksAndMessages(r7)
        Le1:
            return
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final void d(androidx.media3.exoplayer.drm.j.a r8) {
            r7 = this;
            r7.l()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "release() IN sessionId: "
            r0.<init>(r1)
            byte[] r1 = r7.w
            java.lang.String r1 = C3.d0.a0(r1)
            r0.append(r1)
            java.lang.String r1 = " referenceCount: "
            r0.append(r1)
            int r1 = r7.f31865r
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.b(r0)
            int r0 = r7.f31865r
            if (r0 > 0) goto L2e
            java.lang.String r7 = "release() called on a session that's already fully released."
            C3.C1005x.d(r7)
            return
        L2e:
            r1 = 1
            int r0 = r0 - r1
            r7.f31865r = r0
            r2 = 0
            if (r0 != 0) goto L6f
            r0 = 0
            r7.f31864q = r0
            androidx.media3.exoplayer.drm.a$e r0 = r7.f31862o
            r0.removeCallbacksAndMessages(r2)
            androidx.media3.exoplayer.drm.a$c r0 = r7.f31867t
            monitor-enter(r0)
            r0.removeCallbacksAndMessages(r2)     // Catch: java.lang.Throwable -> L6c
            r0.f31873a = r1     // Catch: java.lang.Throwable -> L6c
            monitor-exit(r0)
            r7.f31867t = r2
            android.os.HandlerThread r0 = r7.f31866s
            r0.quit()
            r7.f31866s = r2
            r7.f31868u = r2
            r7.f31869v = r2
            r7.f31871y = r2
            java.lang.Object r3 = r7.f31863p
            monitor-enter(r3)
            r7.f31872z = r2     // Catch: java.lang.Throwable -> L69
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L69
            r7.f31848A = r2
            byte[] r0 = r7.w
            if (r0 == 0) goto L6f
            androidx.media3.exoplayer.drm.p r3 = r7.f31851c
            r3.closeSession(r0)
            r7.w = r2
            goto L6f
        L69:
            r7 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L69
            throw r7
        L6c:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6c
            throw r7
        L6f:
            if (r8 == 0) goto Lcd
            C3.p<androidx.media3.exoplayer.drm.j$a> r0 = r7.f31857i
            java.lang.Object r3 = r0.f1798a
            monitor-enter(r3)
            java.util.HashMap r4 = r0.f1799b     // Catch: java.lang.Throwable -> L82
            java.lang.Object r4 = r4.get(r8)     // Catch: java.lang.Throwable -> L82
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L82
            if (r4 != 0) goto L84
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L82
            goto Lbf
        L82:
            r7 = move-exception
            goto Lcb
        L84:
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L82
            java.util.List<E> r6 = r0.f1801d     // Catch: java.lang.Throwable -> L82
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L82
            r5.remove(r8)     // Catch: java.lang.Throwable -> L82
            java.util.List r5 = java.util.Collections.unmodifiableList(r5)     // Catch: java.lang.Throwable -> L82
            r0.f1801d = r5     // Catch: java.lang.Throwable -> L82
            int r5 = r4.intValue()     // Catch: java.lang.Throwable -> L82
            if (r5 != r1) goto Lb0
            java.util.HashMap r4 = r0.f1799b     // Catch: java.lang.Throwable -> L82
            r4.remove(r8)     // Catch: java.lang.Throwable -> L82
            java.util.HashSet r4 = new java.util.HashSet     // Catch: java.lang.Throwable -> L82
            java.util.Set<E> r5 = r0.f1800c     // Catch: java.lang.Throwable -> L82
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L82
            r4.remove(r8)     // Catch: java.lang.Throwable -> L82
            java.util.Set r4 = java.util.Collections.unmodifiableSet(r4)     // Catch: java.lang.Throwable -> L82
            r0.f1800c = r4     // Catch: java.lang.Throwable -> L82
            goto Lbe
        Lb0:
            java.util.HashMap r0 = r0.f1799b     // Catch: java.lang.Throwable -> L82
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> L82
            int r4 = r4 - r1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L82
            r0.put(r8, r4)     // Catch: java.lang.Throwable -> L82
        Lbe:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L82
        Lbf:
            C3.p<androidx.media3.exoplayer.drm.j$a> r0 = r7.f31857i
            int r0 = r0.d(r8)
            if (r0 != 0) goto Lcd
            r8.e()
            goto Lcd
        Lcb:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L82
            throw r7
        Lcd:
            androidx.media3.exoplayer.drm.a$b r8 = r7.f31853e
            int r0 = r7.f31865r
            androidx.media3.exoplayer.drm.b$f r8 = (androidx.media3.exoplayer.drm.b.f) r8
            r8.getClass()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "onReferenceCountDecremented() session: "
            r3.<init>(r4)
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            C3.C1005x.b(r3)
            androidx.media3.exoplayer.drm.b r8 = r8.f31910a
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 != r1) goto L115
            int r5 = r8.f31894p
            if (r5 <= 0) goto L115
            long r5 = r8.l
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L115
            java.util.Set<androidx.media3.exoplayer.drm.a> r0 = r8.f31893o
            r0.add(r7)
            android.os.Handler r0 = r8.f31899u
            r0.getClass()
            X3.x r1 = new X3.x
            r2 = 1
            r1.<init>(r7, r2)
            long r2 = android.os.SystemClock.uptimeMillis()
            long r4 = r8.l
            long r2 = r2 + r4
            r0.postAtTime(r1, r7, r2)
            goto L172
        L115:
            if (r0 != 0) goto L172
            java.util.ArrayList r0 = r8.f31891m
            r0.remove(r7)
            androidx.media3.exoplayer.drm.a r0 = r8.f31896r
            if (r0 != r7) goto L122
            r8.f31896r = r2
        L122:
            androidx.media3.exoplayer.drm.a r0 = r8.f31897s
            if (r0 != r7) goto L128
            r8.f31897s = r2
        L128:
            androidx.media3.exoplayer.drm.b$e r0 = r8.f31888i
            java.util.HashSet r5 = r0.f31908a
            r5.remove(r7)
            androidx.media3.exoplayer.drm.a r6 = r0.f31909b
            if (r6 != r7) goto L15f
            r0.f31909b = r2
            boolean r2 = r5.isEmpty()
            if (r2 != 0) goto L15f
            java.util.Iterator r2 = r5.iterator()
            java.lang.Object r2 = r2.next()
            androidx.media3.exoplayer.drm.a r2 = (androidx.media3.exoplayer.drm.a) r2
            r0.f31909b = r2
            r2.getClass()
            java.lang.String r0 = "provision()"
            C3.C1005x.b(r0)
            androidx.media3.exoplayer.drm.p r0 = r2.f31851c
            androidx.media3.exoplayer.drm.p$b r0 = r0.getProvisionRequest()
            r2.f31848A = r0
            androidx.media3.exoplayer.drm.a$c r2 = r2.f31867t
            r0.getClass()
            r2.a(r1, r0, r1)
        L15f:
            long r0 = r8.l
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 == 0) goto L172
            android.os.Handler r0 = r8.f31899u
            r0.getClass()
            r0.removeCallbacksAndMessages(r7)
            java.util.Set<androidx.media3.exoplayer.drm.a> r0 = r8.f31893o
            r0.remove(r7)
        L172:
            r8.k()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "release() OUT referenceCount: "
            r8.<init>(r0)
            int r7 = r7.f31865r
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            C3.C1005x.b(r7)
            return
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final boolean e(java.lang.String r2) {
            r1 = this;
            r1.l()
            byte[] r0 = r1.w
            r0.getClass()
            androidx.media3.exoplayer.drm.p r1 = r1.f31851c
            boolean r1 = r1.j(r2, r0)
            return r1
    }

    public final void f(boolean r10) {
            r9 = this;
            r0 = 1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "doLicense() isPlaceholderSession: "
            r1.<init>(r2)
            boolean r2 = r9.f31855g
            r1.append(r2)
            java.lang.String r2 = " allowRetry: "
            r1.append(r2)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            C3.C1005x.b(r1)
            boolean r1 = r9.f31855g
            if (r1 == 0) goto L22
            goto L19f
        L22:
            boolean r1 = r9.g()
            r2 = 0
            if (r1 == 0) goto L43
            androidx.media3.exoplayer.drm.p r1 = r9.f31851c
            byte[] r1 = r1.d()
            if (r1 == 0) goto L34
            int r1 = r1.length
            if (r1 != 0) goto L43
        L34:
            androidx.media3.exoplayer.drm.a$c r10 = r9.f31867t     // Catch: java.lang.Throwable -> L3d
            int r1 = C3.d0.f1720a     // Catch: java.lang.Throwable -> L3d
            r1 = 3
            r10.a(r1, r2, r0)     // Catch: java.lang.Throwable -> L3d
            return
        L3d:
            r10 = move-exception
            r9.i(r10, r0)
            goto L19f
        L43:
            byte[] r1 = r9.w
            int r3 = C3.d0.f1720a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "doLicense() mode: 0 sessionId: "
            r3.<init>(r4)
            java.lang.String r4 = C3.d0.a0(r1)
            r3.append(r4)
            java.lang.String r4 = " state: "
            r3.append(r4)
            int r4 = r9.f31864q
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            C3.C1005x.b(r3)
            java.lang.String r3 = "doLicense() MODE_PLAYBACK | MODE_QUERY"
            C3.C1005x.b(r3)
            byte[] r3 = r9.f31870x
            if (r3 != 0) goto L78
            java.lang.String r2 = "doLicense() posting keyRequest type KEY_TYPE_STREAMING"
            C3.C1005x.b(r2)
            r9.k(r1, r0, r10)
            return
        L78:
            int r3 = r9.f31864q
            r4 = 4
            if (r3 == r4) goto Lc8
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "restoreKeys() sessionId: "
            r3.<init>(r5)
            byte[] r5 = r9.w
            java.lang.String r5 = C3.d0.a0(r5)
            r3.append(r5)
            java.lang.String r5 = " offlineLicenseKeySetId: "
            r3.append(r5)
            byte[] r5 = r9.f31870x
            java.lang.String r5 = C3.d0.a0(r5)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            C3.C1005x.b(r3)
            androidx.media3.exoplayer.drm.p r3 = r9.f31851c     // Catch: java.lang.Throwable -> Lac
            byte[] r5 = r9.w     // Catch: java.lang.Throwable -> Lac
            byte[] r6 = r9.f31870x     // Catch: java.lang.Throwable -> Lac
            r3.restoreKeys(r5, r6)     // Catch: java.lang.Throwable -> Lac
            goto Lc6
        Lac:
            r3 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "restoreKeys() error: "
            r5.<init>(r6)
            java.lang.String r6 = r3.getMessage()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            C3.C1005x.d(r5)
            r9.h(r0, r3)
            r0 = 0
        Lc6:
            if (r0 == 0) goto L19f
        Lc8:
            java.util.UUID r0 = p509z3.C7048k.f86768e
            java.util.UUID r3 = r9.f31860m
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto Ld8
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L131
        Ld8:
            r9.l()
            byte[] r0 = r9.w
            if (r0 != 0) goto Le1
            r0 = r2
            goto Le7
        Le1:
            androidx.media3.exoplayer.drm.p r3 = r9.f31851c
            java.util.Map r0 = r3.queryKeyStatus(r0)
        Le7:
            if (r0 != 0) goto Lea
            goto L11a
        Lea:
            android.util.Pair r2 = new android.util.Pair
            java.lang.String r3 = "LicenseDurationRemaining"
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            java.lang.Object r3 = r0.get(r3)     // Catch: java.lang.NumberFormatException -> L100
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.NumberFormatException -> L100
            if (r3 == 0) goto L100
            long r7 = java.lang.Long.parseLong(r3)     // Catch: java.lang.NumberFormatException -> L100
            goto L101
        L100:
            r7 = r5
        L101:
            java.lang.Long r3 = java.lang.Long.valueOf(r7)
            java.lang.String r7 = "PlaybackDurationRemaining"
            java.lang.Object r0 = r0.get(r7)     // Catch: java.lang.NumberFormatException -> L113
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.NumberFormatException -> L113
            if (r0 == 0) goto L113
            long r5 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L113
        L113:
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            r2.<init>(r3, r0)
        L11a:
            r2.getClass()
            java.lang.Object r0 = r2.first
            java.lang.Long r0 = (java.lang.Long) r0
            long r5 = r0.longValue()
            java.lang.Object r0 = r2.second
            java.lang.Long r0 = (java.lang.Long) r0
            long r2 = r0.longValue()
            long r2 = java.lang.Math.min(r5, r2)
        L131:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "doLicense() state: "
            r0.<init>(r5)
            int r5 = r9.f31864q
            r0.append(r5)
            java.lang.String r5 = " licenseDurationRemainingSec: "
            r0.append(r5)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            C3.C1005x.b(r0)
            r5 = 60
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            r5 = 2
            if (r0 > 0) goto L16d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "Offline license has expired or will expire soon. Remaining seconds: "
            r0.<init>(r4)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            C3.C1005x.b(r0)
            java.lang.String r0 = "doLicense() posting keyRequest type KEY_TYPE_OFFLINE"
            C3.C1005x.b(r0)
            r9.k(r1, r5, r10)
            return
        L16d:
            r0 = 0
            int r10 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r10 > 0) goto L181
            java.lang.String r10 = "doLicense() KeysExpiredException ERROR_SOURCE_LICENSE_ACQUISITION"
            C3.C1005x.b(r10)
            androidx.media3.exoplayer.drm.w r10 = new androidx.media3.exoplayer.drm.w
            r10.<init>()
            r9.h(r5, r10)
            return
        L181:
            r9.f31864q = r4
            C3.p<androidx.media3.exoplayer.drm.j$a> r9 = r9.f31857i
            java.lang.Object r10 = r9.f1798a
            monitor-enter(r10)
            java.util.Set<E> r9 = r9.f1800c     // Catch: java.lang.Throwable -> L1a0
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L1a0
            java.util.Iterator r9 = r9.iterator()
        L18f:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L19f
            java.lang.Object r10 = r9.next()
            androidx.media3.exoplayer.drm.j$a r10 = (androidx.media3.exoplayer.drm.j.a) r10
            r10.b()
            goto L18f
        L19f:
            return
        L1a0:
            r9 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L1a0
            throw r9
    }

    public final boolean g() {
            r1 = this;
            int r1 = r1.f31864q
            r0 = 3
            if (r1 == r0) goto Lb
            r0 = 4
            if (r1 != r0) goto L9
            goto Lb
        L9:
            r1 = 0
            return r1
        Lb:
            r1 = 1
            return r1
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final androidx.media3.exoplayer.drm.f.a getError() {
            r2 = this;
            r2.l()
            int r0 = r2.f31864q
            r1 = 1
            if (r0 != r1) goto Lb
            androidx.media3.exoplayer.drm.f$a r2 = r2.f31869v
            return r2
        Lb:
            r2 = 0
            return r2
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final int getState() {
            r0 = this;
            r0.l()
            int r0 = r0.f31864q
            return r0
    }

    public final void h(int r6, java.lang.Throwable r7) {
            r5 = this;
            androidx.media3.exoplayer.drm.f$a r0 = new androidx.media3.exoplayer.drm.f$a
            boolean r1 = r7 instanceof android.media.MediaDrm.MediaDrmStateException
            r2 = 1
            if (r1 == 0) goto L17
            r6 = r7
            android.media.MediaDrm$MediaDrmStateException r6 = (android.media.MediaDrm.MediaDrmStateException) r6
            java.lang.String r6 = r6.getDiagnosticInfo()
            int r6 = C3.d0.x(r6)
            int r6 = C3.d0.w(r6)
            goto L5c
        L17:
            boolean r1 = r7 instanceof android.media.MediaDrmResetException
            r3 = 6006(0x1776, float:8.416E-42)
            if (r1 == 0) goto L1f
        L1d:
            r6 = r3
            goto L5c
        L1f:
            boolean r1 = r7 instanceof android.media.NotProvisionedException
            r4 = 6002(0x1772, float:8.41E-42)
            if (r1 != 0) goto L54
            boolean r1 = androidx.media3.exoplayer.drm.m.a(r7)
            if (r1 == 0) goto L2c
            goto L54
        L2c:
            boolean r1 = r7 instanceof android.media.DeniedByServerException
            if (r1 == 0) goto L33
            r6 = 6007(0x1777, float:8.418E-42)
            goto L5c
        L33:
            boolean r1 = r7 instanceof androidx.media3.exoplayer.drm.z
            if (r1 == 0) goto L3a
            r6 = 6001(0x1771, float:8.409E-42)
            goto L5c
        L3a:
            boolean r1 = r7 instanceof androidx.media3.exoplayer.drm.b.c
            if (r1 == 0) goto L41
            r6 = 6003(0x1773, float:8.412E-42)
            goto L5c
        L41:
            boolean r1 = r7 instanceof androidx.media3.exoplayer.drm.w
            if (r1 == 0) goto L48
            r6 = 6008(0x1778, float:8.419E-42)
            goto L5c
        L48:
            if (r6 != r2) goto L4b
            goto L1d
        L4b:
            r1 = 2
            if (r6 != r1) goto L51
            r6 = 6004(0x1774, float:8.413E-42)
            goto L5c
        L51:
            r1 = 3
            if (r6 != r1) goto L56
        L54:
            r6 = r4
            goto L5c
        L56:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>()
            throw r5
        L5c:
            r0.<init>(r6, r7)
            r5.f31869v = r0
            java.lang.String r6 = "DRM session error"
            C3.C1005x.e(r6, r7)
            boolean r6 = r7 instanceof java.lang.Exception
            if (r6 == 0) goto L8c
            C3.p<androidx.media3.exoplayer.drm.j$a> r6 = r5.f31857i
            java.lang.Object r0 = r6.f1798a
            monitor-enter(r0)
            java.util.Set<E> r6 = r6.f1800c     // Catch: java.lang.Throwable -> L89
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L89
            java.util.Iterator r6 = r6.iterator()
        L76:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto La0
            java.lang.Object r0 = r6.next()
            androidx.media3.exoplayer.drm.j$a r0 = (androidx.media3.exoplayer.drm.j.a) r0
            r1 = r7
            java.lang.Exception r1 = (java.lang.Exception) r1
            r0.d(r1)
            goto L76
        L89:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L89
            throw r5
        L8c:
            boolean r6 = r7 instanceof java.lang.Error
            if (r6 == 0) goto La8
            boolean r6 = androidx.media3.exoplayer.drm.m.b(r7)
            if (r6 != 0) goto La0
            boolean r6 = androidx.media3.exoplayer.drm.m.a(r7)
            if (r6 == 0) goto L9d
            goto La0
        L9d:
            java.lang.Error r7 = (java.lang.Error) r7
            throw r7
        La0:
            int r6 = r5.f31864q
            r7 = 4
            if (r6 == r7) goto La7
            r5.f31864q = r2
        La7:
            return
        La8:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Unexpected Throwable subclass"
            r5.<init>(r6, r7)
            throw r5
    }

    public final void i(java.lang.Throwable r3, boolean r4) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onKeysError() msg: "
            r0.<init>(r1)
            java.lang.String r1 = r3.getMessage()
            r0.append(r1)
            java.lang.String r1 = " thrownByExoMediaDrm: "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            C3.C1005x.d(r0)
            boolean r0 = r3 instanceof android.media.NotProvisionedException
            if (r0 != 0) goto L31
            boolean r0 = androidx.media3.exoplayer.drm.m.a(r3)
            if (r0 == 0) goto L28
            goto L31
        L28:
            if (r4 == 0) goto L2c
            r4 = 1
            goto L2d
        L2c:
            r4 = 2
        L2d:
            r2.h(r4, r3)
            return
        L31:
            androidx.media3.exoplayer.drm.a$a r3 = r2.f31852d
            androidx.media3.exoplayer.drm.b$e r3 = (androidx.media3.exoplayer.drm.b.e) r3
            r3.b(r2)
            return
    }

    public final boolean j() {
            r5 = this;
            java.lang.String r0 = "openInternal() OUT sessionId: "
            java.lang.String r1 = "openInternal() IN"
            C3.C1005x.b(r1)
            boolean r1 = r5.g()
            r2 = 1
            if (r1 == 0) goto L14
            java.lang.String r5 = "openInternal() already opened"
            C3.C1005x.b(r5)
            return r2
        L14:
            androidx.media3.exoplayer.drm.p r1 = r5.f31851c     // Catch: java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            byte[] r1 = r1.openSession()     // Catch: java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            r5.w = r1     // Catch: java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            androidx.media3.exoplayer.drm.p r3 = r5.f31851c     // Catch: java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            J3.R0 r4 = r5.f31859k     // Catch: java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            r3.c(r1, r4)     // Catch: java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            androidx.media3.exoplayer.drm.p r1 = r5.f31851c     // Catch: java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            byte[] r3 = r5.w     // Catch: java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            H3.b r1 = r1.h(r3)     // Catch: java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            r5.f31868u = r1     // Catch: java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            r1 = 3
            r5.f31864q = r1     // Catch: java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            C3.p<androidx.media3.exoplayer.drm.j$a> r3 = r5.f31857i     // Catch: java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            java.lang.Object r4 = r3.f1798a     // Catch: java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            java.util.Set<E> r3 = r3.f1800c     // Catch: java.lang.Throwable -> L70
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L70
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
        L3c:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            if (r4 == 0) goto L4c
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            androidx.media3.exoplayer.drm.j$a r4 = (androidx.media3.exoplayer.drm.j.a) r4     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            r4.c(r1)     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            goto L3c
        L4c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            byte[] r0 = r5.w     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            java.lang.String r0 = C3.d0.a0(r0)     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            r1.append(r0)     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            java.lang.String r0 = "we good STATE_OPENED"
            r1.append(r0)     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            C3.C1005x.b(r0)     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            byte[] r0 = r5.w     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            r0.getClass()     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
            return r2
        L6c:
            r0 = move-exception
            goto L73
        L6e:
            r0 = move-exception
            goto L9a
        L70:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L70
            throw r0     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c android.media.NotProvisionedException -> L6e
        L73:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "openInternal() Exception msg: "
            r1.<init>(r3)
            java.lang.String r3 = r0.getMessage()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            C3.C1005x.d(r1)
            boolean r1 = androidx.media3.exoplayer.drm.m.a(r0)
            if (r1 == 0) goto L96
            androidx.media3.exoplayer.drm.a$a r0 = r5.f31852d
            androidx.media3.exoplayer.drm.b$e r0 = (androidx.media3.exoplayer.drm.b.e) r0
            r0.b(r5)
            goto Lb6
        L96:
            r5.h(r2, r0)
            goto Lb6
        L9a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "openInternal() NotProvisionedException msg: "
            r1.<init>(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            C3.C1005x.d(r0)
            androidx.media3.exoplayer.drm.a$a r0 = r5.f31852d
            androidx.media3.exoplayer.drm.b$e r0 = (androidx.media3.exoplayer.drm.b.e) r0
            r0.b(r5)
        Lb6:
            java.lang.String r5 = "openInternal() OUT not good"
            C3.C1005x.b(r5)
            r5 = 0
            return r5
    }

    public final void k(byte[] r11, int r12, boolean r13) {
            r10 = this;
            java.lang.String r0 = " mode: 0"
            java.lang.String r1 = "postKeyRequest() sessionId: "
            java.lang.String r2 = "postKeyRequest() sessionId: "
            java.lang.String r3 = "postKeyRequest() sessionId: "
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4c
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L4c
            byte[] r3 = r10.w     // Catch: java.lang.Throwable -> L4c
            java.lang.String r3 = C3.d0.a0(r3)     // Catch: java.lang.Throwable -> L4c
            r4.append(r3)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r3 = " type: "
            r4.append(r3)     // Catch: java.lang.Throwable -> L4c
            r4.append(r12)     // Catch: java.lang.Throwable -> L4c
            r4.append(r0)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L4c
            C3.C1005x.b(r0)     // Catch: java.lang.Throwable -> L4c
            androidx.media3.exoplayer.drm.a$c r0 = r10.f31867t     // Catch: java.lang.Throwable -> L4c
            r3 = 2
            boolean r4 = r0.hasMessages(r3)     // Catch: java.lang.Throwable -> L4c
            if (r4 == 0) goto L50
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4c
            r11.<init>(r2)     // Catch: java.lang.Throwable -> L4c
            byte[] r12 = r10.w     // Catch: java.lang.Throwable -> L4c
            java.lang.String r12 = C3.d0.a0(r12)     // Catch: java.lang.Throwable -> L4c
            r11.append(r12)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r12 = " already have MSG_KEYS request in progress"
            r11.append(r12)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L4c
            C3.C1005x.b(r11)     // Catch: java.lang.Throwable -> L4c
            return
        L4c:
            r0 = move-exception
            r11 = r0
            goto Lcb
        L50:
            androidx.media3.exoplayer.drm.a$e r2 = r10.f31862o     // Catch: java.lang.Throwable -> L4c
            boolean r2 = r2.hasMessages(r3)     // Catch: java.lang.Throwable -> L4c
            if (r2 == 0) goto L73
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4c
            r11.<init>(r1)     // Catch: java.lang.Throwable -> L4c
            byte[] r12 = r10.w     // Catch: java.lang.Throwable -> L4c
            java.lang.String r12 = C3.d0.a0(r12)     // Catch: java.lang.Throwable -> L4c
            r11.append(r12)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r12 = " already have MSG_KEYS response in progress"
            r11.append(r12)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L4c
            C3.C1005x.b(r11)     // Catch: java.lang.Throwable -> L4c
            return
        L73:
            java.lang.Object r1 = r10.f31863p     // Catch: java.lang.Throwable -> L4c
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L4c
            androidx.media3.exoplayer.drm.v$a r2 = new androidx.media3.exoplayer.drm.v$a     // Catch: java.lang.Throwable -> Lc7
            r2.<init>()     // Catch: java.lang.Throwable -> Lc7
            r10.f31872z = r2     // Catch: java.lang.Throwable -> Lc7
            java.util.AbstractCollection r2 = r10.f31850b     // Catch: java.lang.Throwable -> Lc7
            if (r2 == 0) goto L85
            Uf.E.y(r2)     // Catch: java.lang.Throwable -> Lc7
            goto L8c
        L85:
            java.util.List<z3.p$b> r2 = r10.f31849a     // Catch: java.lang.Throwable -> Lc7
            if (r2 == 0) goto L8c
            Uf.E.y(r2)     // Catch: java.lang.Throwable -> Lc7
        L8c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc7
            androidx.media3.exoplayer.drm.p r4 = r10.f31851c     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            byte[] r5 = r10.w     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            java.util.List<z3.p$b> r7 = r10.f31849a     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            java.util.HashMap<java.lang.String, java.lang.String> r9 = r10.f31856h     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            r6 = r11
            r8 = r12
            androidx.media3.exoplayer.drm.p$a r11 = r4.b(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            r10.f31871y = r11     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            java.util.AbstractCollection r11 = r10.f31850b     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            if (r11 == 0) goto Lbe
            java.lang.String r11 = "postKeyRequest() decorating with offlineSchemeData"
            C3.C1005x.b(r11)     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            java.util.UUID r11 = r10.f31860m     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            java.util.AbstractCollection r12 = r10.f31850b     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            androidx.media3.exoplayer.drm.t.k(r11, r12)     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            androidx.media3.exoplayer.drm.p$a r11 = new androidx.media3.exoplayer.drm.p$a     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            androidx.media3.exoplayer.drm.p$a r12 = r10.f31871y     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            byte[] r1 = r12.f31950a     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            java.lang.String r2 = r12.f31951b     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            int r12 = r12.f31952c     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            java.util.AbstractCollection r4 = r10.f31850b     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            r11.<init>(r12, r2, r4, r1)     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            r10.f31871y = r11     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
        Lbe:
            androidx.media3.exoplayer.drm.p$a r11 = r10.f31871y     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            r11.getClass()     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            r0.a(r3, r11, r13)     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            return
        Lc7:
            r0 = move-exception
            r11 = r0
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc7
            throw r11     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
        Lcb:
            r12 = 1
            r10.i(r11, r12)
            return
    }

    public final void l() {
            r2 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            android.os.Looper r2 = r2.f31861n
            java.lang.Thread r1 = r2.getThread()
            if (r0 == r1) goto L3a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: "
            r0.<init>(r1)
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = "\nExpected thread: "
            r0.append(r1)
            java.lang.Thread r2 = r2.getThread()
            java.lang.String r2 = r2.getName()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            C3.C1005x.h(r2, r0)
        L3a:
            return
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final boolean playClearSamplesWithoutKeys() {
            r0 = this;
            r0.l()
            boolean r0 = r0.f31854f
            return r0
    }
}
