package p514z8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements p522zh.k<z8.f.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H8.b f87278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f87279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p379s8.a f87280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F8.h f87281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode f87282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ListIterator f87283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ah.a f87284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p436v8.b f87285h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f87286j;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f87287a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f87288b = null;

        static {
                z8.f$a$a[] r0 = z8.f.a.EnumC0920a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                z8.f$a$a r2 = z8.f.a.EnumC0920a.PROGRESS_EVENT     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                z8.f$a$a r3 = z8.f.a.EnumC0920a.STATE_CHANGE_EVENT     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                z8.h.a.f87287a = r0
                z8.f$c[] r0 = z8.f.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                z8.f$c r3 = z8.f.c.DOWNLOADING     // Catch: java.lang.NoSuchFieldError -> L2a
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2a
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L2a
            L2a:
                z8.f$c r1 = z8.f.c.COMPLETED     // Catch: java.lang.NoSuchFieldError -> L32
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L32
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L32
            L32:
                z8.f$c r1 = z8.f.c.ERROR     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                z8.f$c r1 = z8.f.c.IDLE     // Catch: java.lang.NoSuchFieldError -> L44
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                z8.f$c r1 = z8.f.c.CANCELLED     // Catch: java.lang.NoSuchFieldError -> L4d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4d
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4d
            L4d:
                z8.h.a.f87288b = r0
                return
        }
    }

    public h(H8.b r2, java.util.ArrayList r3, p379s8.a r4, F8.h r5, com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode r6) {
            r1 = this;
            java.lang.String r0 = "queueItem"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "errorRetryPolicy"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f87278a = r2
            r1.f87279b = r3
            r1.f87280c = r4
            r1.f87281d = r5
            r1.f87282e = r6
            java.util.ListIterator r2 = r3.listIterator()
            r1.f87283f = r2
            Ah.a r2 = new Ah.a
            r2.<init>()
            r1.f87284g = r2
            return
    }

    @Override // p522zh.k
    public final void a(Ah.b r2) {
            r1 = this;
            java.lang.String r0 = "disposable"
            kotlin.jvm.internal.l.g(r2, r0)
            Ah.a r1 = r1.f87284g
            r1.c(r2)
            return
    }

    @Override // p522zh.k
    public final void b() {
            r0 = this;
            return
    }

    @Override // p522zh.k
    public final void c(z8.f.a r12) {
            r11 = this;
            z8.f$a r12 = (z8.f.a) r12
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r12, r0)
            int[] r0 = z8.h.a.f87287a
            z8.f$a$a r1 = r12.f87271a
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L130
            r2 = 2
            if (r0 != r2) goto L12a
            z8.f$d r12 = (z8.f.d) r12
            Y9.i r0 = new Y9.i
            r3 = 13
            r0.<init>(r11, r3)
            Sb.N2 r3 = new Sb.N2
            r4 = 8
            r3.<init>(r11, r4)
            int[] r4 = z8.h.a.f87288b
            z8.f$c r5 = r12.f87277d
            int r5 = r5.ordinal()
            r4 = r4[r5]
            H8.b r5 = r11.f87278a
            if (r4 == r1) goto L114
            java.util.ArrayList r1 = r11.f87279b
            java.lang.String r6 = r12.f87273c
            r7 = 0
            Ah.a r8 = r11.f87284g
            if (r4 == r2) goto Lc0
            r2 = 3
            if (r4 == r2) goto L90
            r11 = 5
            if (r4 == r11) goto L46
            goto L146
        L46:
            java.util.Iterator r11 = r1.iterator()
        L4a:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L60
            java.lang.Object r12 = r11.next()
            r0 = r12
            z8.f r0 = (p514z8.f) r0
            z8.f$c r0 = r0.state()
            z8.f$c r2 = z8.f.c.CANCELLED
            if (r0 == r2) goto L4a
            goto L61
        L60:
            r12 = r7
        L61:
            if (r12 != 0) goto L66
            long r11 = r5.f6179a
            return
        L66:
            java.util.Iterator r11 = r1.iterator()
        L6a:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L88
            java.lang.Object r12 = r11.next()
            r0 = r12
            z8.f r0 = (p514z8.f) r0
            z8.f$c r1 = r0.state()
            z8.f$c r2 = z8.f.c.CANCELLED
            if (r1 == r2) goto L6a
            z8.f$c r0 = r0.state()
            z8.f$c r1 = z8.f.c.ERROR
            if (r0 == r1) goto L6a
            r7 = r12
        L88:
            if (r7 != 0) goto L8d
            long r11 = r5.f6179a
            return
        L8d:
            long r11 = r5.f6179a
            return
        L90:
            long r1 = r5.f6179a
            r3.invoke(r12)
            v8.b r12 = r11.f87285h
            if (r12 == 0) goto La1
            java.util.LinkedHashMap r1 = r12.f77573c
            r1.remove(r6)
            r12.e()
        La1:
            boolean r12 = r11.d()
            if (r12 == 0) goto Lb7
            C8.b r12 = new C8.b
            r12.<init>(r5)
            r8.dispose()
            r0.invoke(r12)
            r11.f87285h = r7
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return
        Lb7:
            C8.b r11 = new C8.b
            r11.<init>(r5)
            r0.invoke(r11)
            return
        Lc0:
            long r9 = r5.f6179a
            r3.invoke(r12)
            v8.b r12 = r11.f87285h
            if (r12 == 0) goto Ld1
            java.util.LinkedHashMap r2 = r12.f77573c
            r2.remove(r6)
            r12.e()
        Ld1:
            java.util.Iterator r12 = r1.iterator()
        Ld5:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto Leb
            java.lang.Object r2 = r12.next()
            r3 = r2
            z8.f r3 = (p514z8.f) r3
            z8.f$c r3 = r3.state()
            z8.f$c r4 = z8.f.c.COMPLETED
            if (r3 == r4) goto Ld5
            goto Lec
        Leb:
            r2 = r7
        Lec:
            if (r2 != 0) goto Lfe
            C8.a r12 = new C8.a
            r12.<init>(r5, r1)
            r8.dispose()
            r0.invoke(r12)
            r11.f87285h = r7
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return
        Lfe:
            boolean r12 = r11.d()
            if (r12 == 0) goto L146
            C8.a r12 = new C8.a
            r12.<init>(r5, r1)
            r8.dispose()
            r0.invoke(r12)
            r11.f87285h = r7
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return
        L114:
            long r6 = r5.f6179a
            r3.invoke(r12)
            boolean r12 = r11.f87286j
            if (r12 != 0) goto L146
            C8.i r12 = new C8.i
            C8.c$a r2 = C8.c.a.DOWNLOADING_STARTED
            r12.<init>(r2, r5)
            r0.invoke(r12)
            r11.f87286j = r1
            return
        L12a:
            ai.n r11 = new ai.n
            r11.<init>()
            throw r11
        L130:
            z8.f$b r12 = (z8.f.b) r12
            v8.b r11 = r11.f87285h
            if (r11 == 0) goto L146
            C8.g r0 = new C8.g
            H8.b r1 = r12.f87272b
            long r2 = r12.f87274d
            long r4 = r12.f87275e
            double r6 = r12.f87276f
            r0.<init>(r1, r2, r4, r6)
            r11.g(r0)
        L146:
            return
    }

    public final boolean d() {
            r8 = this;
            java.util.ArrayList r8 = r8.f87279b
            java.util.Iterator r0 = r8.iterator()
        L6:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L25
            java.lang.Object r1 = r0.next()
            r3 = r1
            z8.f r3 = (p514z8.f) r3
            z8.f$e r4 = r3.type()
            z8.f$e r5 = z8.f.e.ASSET
            if (r4 != r5) goto L6
            z8.f$c r3 = r3.state()
            z8.f$c r4 = z8.f.c.COMPLETED
            if (r3 != r4) goto L6
            goto L26
        L25:
            r1 = r2
        L26:
            r0 = 0
            r3 = 1
            if (r1 == 0) goto L2c
            r1 = r3
            goto L2d
        L2c:
            r1 = r0
        L2d:
            java.util.Iterator r8 = r8.iterator()
        L31:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto L4f
            java.lang.Object r4 = r8.next()
            r5 = r4
            z8.f r5 = (p514z8.f) r5
            z8.f$c r6 = r5.state()
            z8.f$c r7 = z8.f.c.IDLE
            if (r6 == r7) goto L4e
            z8.f$c r5 = r5.state()
            z8.f$c r6 = z8.f.c.DOWNLOADING
            if (r5 != r6) goto L31
        L4e:
            r2 = r4
        L4f:
            if (r2 == 0) goto L53
            r8 = r3
            goto L54
        L53:
            r8 = r0
        L54:
            if (r1 == 0) goto L59
            if (r8 != 0) goto L59
            return r3
        L59:
            return r0
    }

    public final void e() {
            r1 = this;
            java.util.ArrayList r1 = r1.f87279b
            java.util.Iterator r1 = r1.iterator()
        L6:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r1.next()
            z8.f r0 = (p514z8.f) r0
            r0.cancel()
            goto L6
        L16:
            return
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r3) {
            r2 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r3, r0)
            s8.a r2 = r2.f87280c
            if (r2 == 0) goto L2b
            z8.g r2 = new z8.g
            java.lang.String r3 = r3.getMessage()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "QueueItemDownloadables  "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "errorMessage"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            r2.getMessage()
            p080dc.c.c(r2)
        L2b:
            return
    }
}
