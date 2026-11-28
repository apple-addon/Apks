package p468x2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.Map<android.view.VelocityTracker, p468x2.z> f82892a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static float a(android.view.VelocityTracker r0, int r1) {
                float r0 = r0.getAxisVelocity(r1)
                return r0
        }
    }

    static {
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            java.util.Map r0 = java.util.Collections.synchronizedMap(r0)
            p468x2.y.f82892a = r0
            return
    }
}
