package Lg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements Ig.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ig.c f11758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lg.f f11759d;

    public i(Lg.f r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f11756a = r0
            r1.f11757b = r0
            r1.f11759d = r2
            return
    }

    @Override // Ig.g
    public final Ig.g f(java.lang.String r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r3.f11756a
            if (r0 != 0) goto L11
            r0 = 1
            r3.f11756a = r0
            Ig.c r0 = r3.f11758c
            boolean r1 = r3.f11757b
            Lg.f r2 = r3.f11759d
            r2.i(r0, r4, r1)
            return r3
        L11:
            Ig.b r3 = new Ig.b
            java.lang.String r4 = "Cannot encode a second value in the ValueEncoderContext"
            r3.<init>(r4)
            throw r3
    }

    @Override // Ig.g
    public final Ig.g g(boolean r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r3.f11756a
            if (r0 != 0) goto L11
            r0 = 1
            r3.f11756a = r0
            Ig.c r0 = r3.f11758c
            boolean r1 = r3.f11757b
            Lg.f r2 = r3.f11759d
            r2.g(r0, r4, r1)
            return r3
        L11:
            Ig.b r3 = new Ig.b
            java.lang.String r4 = "Cannot encode a second value in the ValueEncoderContext"
            r3.<init>(r4)
            throw r3
    }
}
