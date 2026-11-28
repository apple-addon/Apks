package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends android.media.MediaCodec.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f14458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.HandlerThread f14459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.os.Handler f14460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3.C0991i f14461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C3.C0991i f14462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayDeque<android.media.MediaCodec.BufferInfo> f14463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayDeque<android.media.MediaFormat> f14464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.media.MediaFormat f14465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public android.media.MediaFormat f14466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.media.MediaCodec.CodecException f14467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.media.MediaCodec.CryptoException f14468k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f14469m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public java.lang.IllegalStateException f14470n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public O3.u.b f14471o;

    public g(android.os.HandlerThread r2) {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f14458a = r0
            r1.f14459b = r2
            C3.i r2 = new C3.i
            r2.<init>()
            r1.f14461d = r2
            C3.i r2 = new C3.i
            r2.<init>()
            r1.f14462e = r2
            java.util.ArrayDeque r2 = new java.util.ArrayDeque
            r2.<init>()
            r1.f14463f = r2
            java.util.ArrayDeque r2 = new java.util.ArrayDeque
            r2.<init>()
            r1.f14464g = r2
            return
    }

    public final void a() {
            r3 = this;
            java.util.ArrayDeque<android.media.MediaFormat> r0 = r3.f14464g
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L10
            java.lang.Object r1 = r0.getLast()
            android.media.MediaFormat r1 = (android.media.MediaFormat) r1
            r3.f14466i = r1
        L10:
            C3.i r1 = r3.f14461d
            int r2 = r1.f1758b
            r1.f1759c = r2
            C3.i r1 = r3.f14462e
            int r2 = r1.f1758b
            r1.f1759c = r2
            java.util.ArrayDeque<android.media.MediaCodec$BufferInfo> r3 = r3.f14463f
            r3.clear()
            r0.clear()
            return
    }

    public final void b() {
            r2 = this;
            java.lang.IllegalStateException r0 = r2.f14470n
            r1 = 0
            if (r0 != 0) goto L14
            android.media.MediaCodec$CodecException r0 = r2.f14467j
            if (r0 != 0) goto L11
            android.media.MediaCodec$CryptoException r0 = r2.f14468k
            if (r0 != 0) goto Le
            return
        Le:
            r2.f14468k = r1
            throw r0
        L11:
            r2.f14467j = r1
            throw r0
        L14:
            r2.f14470n = r1
            throw r0
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(android.media.MediaCodec r1, android.media.MediaCodec.CryptoException r2) {
            r0 = this;
            java.lang.Object r1 = r0.f14458a
            monitor-enter(r1)
            r0.f14468k = r2     // Catch: java.lang.Throwable -> L7
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
            return
        L7:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
            throw r0
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(android.media.MediaCodec r1, android.media.MediaCodec.CodecException r2) {
            r0 = this;
            java.lang.Object r1 = r0.f14458a
            monitor-enter(r1)
            r0.f14467j = r2     // Catch: java.lang.Throwable -> L7
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
            return
        L7:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
            throw r0
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(android.media.MediaCodec r2, int r3) {
            r1 = this;
            java.lang.Object r2 = r1.f14458a
            monitor-enter(r2)
            C3.i r0 = r1.f14461d     // Catch: java.lang.Throwable -> L17
            r0.a(r3)     // Catch: java.lang.Throwable -> L17
            O3.u$b r1 = r1.f14471o     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L15
            O3.u r1 = r1.f14573a     // Catch: java.lang.Throwable -> L17
            androidx.media3.exoplayer.j$a r1 = r1.f14553k0     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L15
            r1.b()     // Catch: java.lang.Throwable -> L17
        L15:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            return
        L17:
            r1 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r1
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(android.media.MediaCodec r4, int r5, android.media.MediaCodec.BufferInfo r6) {
            r3 = this;
            java.lang.Object r4 = r3.f14458a
            monitor-enter(r4)
            android.media.MediaFormat r0 = r3.f14466i     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L18
            C3.i r1 = r3.f14462e     // Catch: java.lang.Throwable -> L16
            r2 = -2
            r1.a(r2)     // Catch: java.lang.Throwable -> L16
            java.util.ArrayDeque<android.media.MediaFormat> r1 = r3.f14464g     // Catch: java.lang.Throwable -> L16
            r1.add(r0)     // Catch: java.lang.Throwable -> L16
            r0 = 0
            r3.f14466i = r0     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r3 = move-exception
            goto L31
        L18:
            C3.i r0 = r3.f14462e     // Catch: java.lang.Throwable -> L16
            r0.a(r5)     // Catch: java.lang.Throwable -> L16
            java.util.ArrayDeque<android.media.MediaCodec$BufferInfo> r5 = r3.f14463f     // Catch: java.lang.Throwable -> L16
            r5.add(r6)     // Catch: java.lang.Throwable -> L16
            O3.u$b r3 = r3.f14471o     // Catch: java.lang.Throwable -> L16
            if (r3 == 0) goto L2f
            O3.u r3 = r3.f14573a     // Catch: java.lang.Throwable -> L16
            androidx.media3.exoplayer.j$a r3 = r3.f14553k0     // Catch: java.lang.Throwable -> L16
            if (r3 == 0) goto L2f
            r3.b()     // Catch: java.lang.Throwable -> L16
        L2f:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L16
            return
        L31:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L16
            throw r3
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(android.media.MediaCodec r3, android.media.MediaFormat r4) {
            r2 = this;
            java.lang.Object r3 = r2.f14458a
            monitor-enter(r3)
            C3.i r0 = r2.f14462e     // Catch: java.lang.Throwable -> L13
            r1 = -2
            r0.a(r1)     // Catch: java.lang.Throwable -> L13
            java.util.ArrayDeque<android.media.MediaFormat> r0 = r2.f14464g     // Catch: java.lang.Throwable -> L13
            r0.add(r4)     // Catch: java.lang.Throwable -> L13
            r4 = 0
            r2.f14466i = r4     // Catch: java.lang.Throwable -> L13
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L13
            return
        L13:
            r2 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L13
            throw r2
    }
}
