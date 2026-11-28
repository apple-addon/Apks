package A3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tf.r<android.media.AudioManager> f175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.Handler f176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.media3.exoplayer.d f177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p509z3.C7043f f178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public A3.h f182h;

    public g(android.content.Context r2, android.os.Looper r3, androidx.media3.exoplayer.d r4) {
            r1 = this;
            r1.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.f181g = r0
            A3.e r0 = new A3.e
            r0.<init>(r2)
            Tf.r r2 = Tf.s.a(r0)
            r1.f175a = r2
            r1.f177c = r4
            android.os.Handler r2 = new android.os.Handler
            r2.<init>(r3)
            r1.f176b = r2
            r2 = 0
            r1.f179e = r2
            return
    }

    public final void a() {
            r2 = this;
            int r0 = r2.f179e
            r1 = 1
            if (r0 == r1) goto L1e
            if (r0 != 0) goto L8
            goto L1e
        L8:
            A3.h r0 = r2.f182h
            if (r0 == 0) goto L1e
            Tf.r<android.media.AudioManager> r0 = r2.f175a
            java.lang.Object r0 = r0.get()
            android.media.AudioManager r0 = (android.media.AudioManager) r0
            A3.h r2 = r2.f182h
            android.media.AudioFocusRequest r2 = r2.f188f
            r2.getClass()
            r0.abandonAudioFocusRequest(r2)
        L1e:
            return
    }

    public final void b(int r3) {
            r2 = this;
            androidx.media3.exoplayer.d r2 = r2.f177c
            if (r2 == 0) goto L10
            C3.t r2 = r2.f31798h
            r0 = 33
            r1 = 0
            C3.S$a r2 = r2.obtainMessage(r0, r3, r1)
            r2.b()
        L10:
            return
    }

    public final void c(int r2) {
            r1 = this;
            int r0 = r1.f179e
            if (r0 != r2) goto L5
            goto L24
        L5:
            r1.f179e = r2
            r0 = 4
            if (r2 != r0) goto Le
            r2 = 1045220557(0x3e4ccccd, float:0.2)
            goto L10
        Le:
            r2 = 1065353216(0x3f800000, float:1.0)
        L10:
            float r0 = r1.f181g
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L17
            goto L24
        L17:
            r1.f181g = r2
            androidx.media3.exoplayer.d r1 = r1.f177c
            if (r1 == 0) goto L24
            C3.t r1 = r1.f31798h
            r2 = 34
            r1.sendEmptyMessage(r2)
        L24:
            return
    }

    public final int d(int r12, boolean r13) {
            r11 = this;
            r0 = 1
            r1 = 0
            if (r12 == r0) goto L8c
            int r12 = r11.f180f
            if (r12 != r0) goto L8c
            r2 = -1
            if (r13 == 0) goto L82
            int r13 = r11.f179e
            r3 = 2
            if (r13 != r3) goto L12
            goto L89
        L12:
            A3.h r13 = r11.f182h
            if (r13 == 0) goto L17
            goto L62
        L17:
            if (r13 != 0) goto L25
            A3.h$a r13 = new A3.h$a
            r13.<init>()
            z3.f r4 = p509z3.C7043f.f86736i
            r13.f190b = r4
            r13.f189a = r12
            goto L37
        L25:
            A3.h$a r12 = new A3.h$a
            r12.<init>()
            int r4 = r13.f183a
            r12.f189a = r4
            z3.f r4 = r13.f186d
            r12.f190b = r4
            boolean r13 = r13.f187e
            r12.f191c = r13
            r13 = r12
        L37:
            z3.f r12 = r11.f178d
            if (r12 == 0) goto L40
            int r4 = r12.f86743a
            if (r4 != r0) goto L40
            r1 = r0
        L40:
            r12.getClass()
            r13.f190b = r12
            r13.f191c = r1
            r13.f192d = r0
            A3.d r6 = new A3.d
            r6.<init>(r11)
            android.os.Handler r7 = r11.f176b
            r7.getClass()
            A3.h r4 = new A3.h
            z3.f r8 = r13.f190b
            boolean r9 = r13.f191c
            boolean r10 = r13.f192d
            int r5 = r13.f189a
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r11.f182h = r4
        L62:
            Tf.r<android.media.AudioManager> r12 = r11.f175a
            java.lang.Object r12 = r12.get()
            android.media.AudioManager r12 = (android.media.AudioManager) r12
            A3.h r13 = r11.f182h
            android.media.AudioFocusRequest r13 = r13.f188f
            r13.getClass()
            int r12 = r12.requestAudioFocus(r13)
            if (r12 == r0) goto L7e
            if (r12 != r3) goto L7a
            goto L7e
        L7a:
            r11.c(r0)
            return r2
        L7e:
            r11.c(r3)
            return r0
        L82:
            int r11 = r11.f179e
            if (r11 == r0) goto L8b
            r12 = 3
            if (r11 == r12) goto L8a
        L89:
            return r0
        L8a:
            return r1
        L8b:
            return r2
        L8c:
            r11.a()
            r11.c(r1)
            return r0
    }
}
