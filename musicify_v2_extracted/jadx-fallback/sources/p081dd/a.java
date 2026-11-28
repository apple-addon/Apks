package p081dd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Ic.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f56740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.f f56741c;

    public a(int r1, Ic.f r2) {
            r0 = this;
            r0.<init>()
            r0.f56740b = r1
            r0.f56741c = r2
            return
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r2) {
            r1 = this;
            Ic.f r0 = r1.f56741c
            r0.b(r2)
            r0 = 4
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            int r1 = r1.f56740b
            java.nio.ByteBuffer r1 = r0.putInt(r1)
            byte[] r1 = r1.array()
            r2.update(r1)
            return
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p081dd.a
            r1 = 0
            if (r0 == 0) goto L19
            dd.a r4 = (p081dd.a) r4
            int r0 = r4.f56740b
            int r2 = r3.f56740b
            if (r2 != r0) goto L19
            Ic.f r3 = r3.f56741c
            Ic.f r4 = r4.f56741c
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L19
            r3 = 1
            return r3
        L19:
            return r1
    }

    @Override // Ic.f
    public final int hashCode() {
            r1 = this;
            Ic.f r0 = r1.f56741c
            int r1 = r1.f56740b
            int r1 = p103ed.l.h(r1, r0)
            return r1
    }
}
