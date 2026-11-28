package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B0 implements I3.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.Q f6970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p509z3.E f6974e;

    public B0(C3.Q r1) {
            r0 = this;
            r0.<init>()
            r0.f6970a = r1
            z3.E r1 = p509z3.E.f86451d
            r0.f6974e = r1
            return
    }

    public final void a(long r1) {
            r0 = this;
            r0.f6972c = r1
            boolean r1 = r0.f6971b
            if (r1 == 0) goto L11
            C3.Q r1 = r0.f6970a
            r1.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.f6973d = r1
        L11:
            return
    }

    @Override // I3.c0
    public final void b(p509z3.E r3) {
            r2 = this;
            boolean r0 = r2.f6971b
            if (r0 == 0) goto Lb
            long r0 = r2.getPositionUs()
            r2.a(r0)
        Lb:
            r2.f6974e = r3
            return
    }

    @Override // I3.c0
    public final p509z3.E getPlaybackParameters() {
            r0 = this;
            z3.E r0 = r0.f6974e
            return r0
    }

    @Override // I3.c0
    public final long getPositionUs() {
            r6 = this;
            long r0 = r6.f6972c
            boolean r2 = r6.f6971b
            if (r2 == 0) goto L28
            C3.Q r2 = r6.f6970a
            r2.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r4 = r6.f6973d
            long r2 = r2 - r4
            z3.E r6 = r6.f6974e
            float r4 = r6.f86454a
            r5 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L22
            long r2 = C3.d0.N(r2)
            long r2 = r2 + r0
            return r2
        L22:
            int r6 = r6.f86456c
            long r4 = (long) r6
            long r2 = r2 * r4
            long r2 = r2 + r0
            return r2
        L28:
            return r0
    }
}
