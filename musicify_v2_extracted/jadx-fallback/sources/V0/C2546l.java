package V0;

/* JADX INFO: renamed from: V0.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2546l implements V0.Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.PathMeasure f23287a;

    public C2546l(android.graphics.PathMeasure r1) {
            r0 = this;
            r0.<init>()
            r0.f23287a = r1
            return
    }

    @Override // V0.Y
    public final boolean a(float r2, float r3, V0.C2545k r4) {
            r1 = this;
            if (r4 == 0) goto Lc
            android.graphics.Path r4 = r4.f23283a
            android.graphics.PathMeasure r1 = r1.f23287a
            r0 = 1
            boolean r1 = r1.getSegment(r2, r3, r4, r0)
            return r1
        Lc:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Unable to obtain android.graphics.Path"
            r1.<init>(r2)
            throw r1
    }

    @Override // V0.Y
    public final void b(V0.C2545k r2) {
            r1 = this;
            if (r2 == 0) goto L5
            android.graphics.Path r2 = r2.f23283a
            goto L6
        L5:
            r2 = 0
        L6:
            android.graphics.PathMeasure r1 = r1.f23287a
            r0 = 0
            r1.setPath(r2, r0)
            return
    }

    @Override // V0.Y
    public final float getLength() {
            r0 = this;
            android.graphics.PathMeasure r0 = r0.f23287a
            float r0 = r0.getLength()
            return r0
    }
}
