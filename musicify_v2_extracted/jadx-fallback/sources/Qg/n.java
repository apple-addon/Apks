package Qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f15854b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.regex.Pattern f15855c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Qg.n f15856d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oc.c f15857a;

    static {
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.HOURS
            r1 = 1
            long r0 = r0.toSeconds(r1)
            Qg.n.f15854b = r0
            java.lang.String r0 = "\\AA[\\w-]{38}\\z"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            Qg.n.f15855c = r0
            return
    }

    public n(Oc.c r1) {
            r0 = this;
            r0.<init>()
            r0.f15857a = r1
            return
    }

    public final boolean a(Sg.a r5) {
            r4 = this;
            java.lang.String r0 = r5.f20628d
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L9
            goto L24
        L9:
            long r0 = r5.f20630f
            long r2 = r5.f20631g
            long r0 = r0 + r2
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS
            Oc.c r4 = r4.f15857a
            r4.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            long r4 = r5.toSeconds(r2)
            long r2 = Qg.n.f15854b
            long r4 = r4 + r2
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 >= 0) goto L26
        L24:
            r4 = 1
            return r4
        L26:
            r4 = 0
            return r4
    }
}
