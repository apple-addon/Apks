package p113f2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements android.view.animation.Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X1.c f57586a;

    public m(X1.c r1) {
            r0 = this;
            r0.<init>()
            r0.f57586a = r1
            return
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float r3) {
            r2 = this;
            X1.c r2 = r2.f57586a
            double r0 = (double) r3
            double r2 = r2.a(r0)
            float r2 = (float) r2
            return r2
    }
}
