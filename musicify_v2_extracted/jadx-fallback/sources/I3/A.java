package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6964c;

    public /* synthetic */ A(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f6962a = r2
            r0.f6963b = r1
            r0.f6964c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r13 = this;
            int r0 = r13.f6962a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r13.f6963b
            com.google.android.exoplayer2.audio.DefaultAudioSink r0 = (com.google.android.exoplayer2.audio.DefaultAudioSink) r0
            java.lang.Object r13 = r13.f6964c
            android.media.AudioTrack r13 = (android.media.AudioTrack) r13
            com.google.android.exoplayer2.audio.DefaultAudioSink.b(r0, r13)
            return
        L11:
            java.lang.Object r0 = r13.f6963b
            r1 = r0
            androidx.media3.exoplayer.c r1 = (androidx.media3.exoplayer.c) r1
            java.lang.Object r13 = r13.f6964c
            androidx.media3.exoplayer.d$e r13 = (androidx.media3.exoplayer.d.e) r13
            int r0 = r1.f31693J
            int r2 = r13.f31833c
            int r0 = r0 - r2
            r1.f31693J = r0
            boolean r2 = r13.f31834d
            r3 = 1
            if (r2 == 0) goto L2c
            int r2 = r13.f31835e
            r1.f31694K = r2
            r1.f31695L = r3
        L2c:
            if (r0 != 0) goto L105
            I3.s0 r0 = r13.f31832b
            z3.M r0 = r0.f7140a
            I3.s0 r2 = r1.f31737o0
            z3.M r2 = r2.f7140a
            boolean r2 = r2.p()
            r4 = -1
            if (r2 != 0) goto L49
            boolean r2 = r0.p()
            if (r2 == 0) goto L49
            r1.f31739p0 = r4
            r5 = 0
            r1.f31741q0 = r5
        L49:
            boolean r2 = r0.p()
            r5 = 0
            if (r2 != 0) goto L85
            r2 = r0
            I3.v0 r2 = (I3.v0) r2
            z3.M[] r2 = r2.l
            java.util.List r2 = java.util.Arrays.asList(r2)
            int r6 = r2.size()
            java.util.ArrayList r7 = r1.f31738p
            int r7 = r7.size()
            if (r6 != r7) goto L67
            r6 = r3
            goto L68
        L67:
            r6 = r5
        L68:
            F3.m.y(r6)
            r6 = r5
        L6c:
            int r7 = r2.size()
            if (r6 >= r7) goto L85
            java.util.ArrayList r7 = r1.f31738p
            java.lang.Object r7 = r7.get(r6)
            androidx.media3.exoplayer.c$d r7 = (androidx.media3.exoplayer.c.d) r7
            java.lang.Object r8 = r2.get(r6)
            z3.M r8 = (p509z3.M) r8
            r7.f31759c = r8
            int r6 = r6 + 1
            goto L6c
        L85:
            boolean r2 = r1.f31695L
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r2 == 0) goto Lf8
            I3.s0 r2 = r13.f31832b
            z3.M r2 = r2.f7140a
            boolean r2 = r2.p()
            if (r2 == 0) goto La4
            I3.s0 r2 = r1.f31737o0
            z3.M r2 = r2.f7140a
            boolean r2 = r2.p()
            if (r2 == 0) goto La4
            r2 = r3
            goto La5
        La4:
            r2 = r5
        La5:
            I3.s0 r8 = r13.f31832b
            R3.v$b r8 = r8.f7141b
            I3.s0 r9 = r1.f31737o0
            R3.v$b r9 = r9.f7141b
            boolean r8 = r8.equals(r9)
            I3.s0 r9 = r13.f31832b
            long r9 = r9.f7143d
            I3.s0 r11 = r1.f31737o0
            long r11 = r11.f7157s
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto Lbf
            r9 = r3
            goto Lc0
        Lbf:
            r9 = r5
        Lc0:
            if (r2 != 0) goto Lc7
            if (r8 == 0) goto Lc8
            if (r9 != 0) goto Lc7
            goto Lc8
        Lc7:
            r3 = r5
        Lc8:
            if (r3 == 0) goto Lf5
            int r4 = r1.Z()
            boolean r2 = r0.p()
            if (r2 != 0) goto Lf1
            I3.s0 r2 = r13.f31832b
            R3.v$b r2 = r2.f7141b
            boolean r2 = r2.b()
            if (r2 == 0) goto Ldf
            goto Lf1
        Ldf:
            I3.s0 r2 = r13.f31832b
            R3.v$b r6 = r2.f7141b
            long r7 = r2.f7143d
            java.lang.Object r2 = r6.f16825a
            z3.M$b r6 = r1.f31736o
            r0.g(r2, r6)
            long r9 = r6.f86508e
            long r7 = r7 + r9
            r6 = r7
            goto Lf5
        Lf1:
            I3.s0 r0 = r13.f31832b
            long r6 = r0.f7143d
        Lf5:
            r8 = r4
            r4 = r3
            goto Lfa
        Lf8:
            r8 = r4
            r4 = r5
        Lfa:
            r1.f31695L = r5
            I3.s0 r2 = r13.f31832b
            int r5 = r1.f31694K
            r9 = 0
            r3 = 1
            r1.K0(r2, r3, r4, r5, r6, r8, r9)
        L105:
            return
    }
}
