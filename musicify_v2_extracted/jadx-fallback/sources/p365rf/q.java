package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements android.animation.TimeInterpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.animation.Interpolator f75095a;

    public q(android.view.animation.Interpolator r1) {
            r0 = this;
            r0.<init>()
            r0.f75095a = r1
            return
    }

    public static android.animation.TimeInterpolator a(boolean r0, android.view.animation.Interpolator r1) {
            if (r0 == 0) goto L3
            return r1
        L3:
            rf.q r0 = new rf.q
            r0.<init>(r1)
            return r0
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float r1) {
            r0 = this;
            android.view.animation.Interpolator r0 = r0.f75095a
            float r0 = r0.getInterpolation(r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 - r0
            return r1
    }
}
