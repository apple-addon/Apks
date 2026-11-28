package Qf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.HashMap f15823a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.HashMap f15824b = null;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Qf.a.f15823a = r0
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            Qf.a.f15824b = r1
            r2 = -1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "The Play Store app is either not installed or not the official version."
            r0.put(r2, r3)
            r3 = -2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "Call first requestReviewFlow to get the ReviewInfo."
            r0.put(r3, r4)
            r4 = -100
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r5 = "Retry with an exponential backoff. Consider filing a bug if fails consistently."
            r0.put(r4, r5)
            java.lang.String r0 = "PLAY_STORE_NOT_FOUND"
            r1.put(r2, r0)
            java.lang.String r0 = "INVALID_REQUEST"
            r1.put(r3, r0)
            java.lang.String r0 = "INTERNAL_ERROR"
            r1.put(r4, r0)
            return
    }
}
