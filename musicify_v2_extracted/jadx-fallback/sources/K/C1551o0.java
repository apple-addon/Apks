package K;

/* JADX INFO: renamed from: K.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1551o0 extends android.widget.EdgeEffect {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9752b;

    public C1551o0(android.content.Context r2) {
            r1 = this;
            r1.<init>(r2)
            O1.e r2 = Nj.C1727u0.b(r2)
            r0 = 1
            float r0 = (float) r0
            float r2 = r2.f14394a
            float r2 = r2 * r0
            r1.f9751a = r2
            return
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int r2) {
            r1 = this;
            r0 = 0
            r1.f9752b = r0
            super.onAbsorb(r2)
            return
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float r2) {
            r1 = this;
            r0 = 0
            r1.f9752b = r0
            super.onPull(r2)
            return
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float r2, float r3) {
            r1 = this;
            r0 = 0
            r1.f9752b = r0
            super.onPull(r2, r3)
            return
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
            r1 = this;
            r0 = 0
            r1.f9752b = r0
            super.onRelease()
            return
    }
}
