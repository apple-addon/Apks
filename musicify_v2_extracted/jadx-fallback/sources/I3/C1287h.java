package I3;

/* JADX INFO: renamed from: I3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1287h implements I3.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I3.B0 f7077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.media3.exoplayer.d f7078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.media3.exoplayer.j f7079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public I3.c0 f7080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7082f;

    public C1287h(androidx.media3.exoplayer.d r1, C3.Q r2) {
            r0 = this;
            r0.<init>()
            r0.f7078b = r1
            I3.B0 r1 = new I3.B0
            r1.<init>(r2)
            r0.f7077a = r1
            r1 = 1
            r0.f7081e = r1
            return
    }

    public final void a(androidx.media3.exoplayer.j r3) throws I3.C1290k {
            r2 = this;
            I3.c0 r0 = r3.getMediaClock()
            if (r0 == 0) goto L2a
            I3.c0 r1 = r2.f7080d
            if (r0 == r1) goto L2a
            if (r1 != 0) goto L1a
            r2.f7080d = r0
            r2.f7079c = r3
            I3.B0 r2 = r2.f7077a
            z3.E r2 = r2.f6974e
            K3.Q r0 = (K3.Q) r0
            r0.b(r2)
            return
        L1a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Multiple renderer media clocks enabled."
            r2.<init>(r3)
            I3.k r3 = new I3.k
            r0 = 2
            r1 = 1000(0x3e8, float:1.401E-42)
            r3.<init>(r0, r2, r1)
            throw r3
        L2a:
            return
    }

    @Override // I3.c0
    public final void b(p509z3.E r2) {
            r1 = this;
            I3.c0 r0 = r1.f7080d
            if (r0 == 0) goto Ld
            r0.b(r2)
            I3.c0 r2 = r1.f7080d
            z3.E r2 = r2.getPlaybackParameters()
        Ld:
            I3.B0 r1 = r1.f7077a
            r1.b(r2)
            return
    }

    @Override // I3.c0
    public final boolean g() {
            r1 = this;
            boolean r0 = r1.f7081e
            if (r0 == 0) goto Lb
            I3.B0 r1 = r1.f7077a
            r1.getClass()
            r1 = 0
            return r1
        Lb:
            I3.c0 r1 = r1.f7080d
            r1.getClass()
            boolean r1 = r1.g()
            return r1
    }

    @Override // I3.c0
    public final p509z3.E getPlaybackParameters() {
            r1 = this;
            I3.c0 r0 = r1.f7080d
            if (r0 == 0) goto L9
            z3.E r1 = r0.getPlaybackParameters()
            return r1
        L9:
            I3.B0 r1 = r1.f7077a
            z3.E r1 = r1.f6974e
            return r1
    }

    @Override // I3.c0
    public final long getPositionUs() {
            r2 = this;
            boolean r0 = r2.f7081e
            if (r0 == 0) goto Lb
            I3.B0 r2 = r2.f7077a
            long r0 = r2.getPositionUs()
            return r0
        Lb:
            I3.c0 r2 = r2.f7080d
            r2.getClass()
            long r0 = r2.getPositionUs()
            return r0
    }
}
