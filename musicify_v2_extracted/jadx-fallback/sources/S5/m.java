package S5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f19139a = 0;

    static {
            java.lang.String r0 = "NetworkStateTracker"
            java.lang.String r0 = M5.r.b(r0)
            java.lang.String r1 = "tagWithPrefix(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return
    }

    public static final Q5.f a(android.net.NetworkCapabilities r7, boolean r8) {
            r0 = 12
            boolean r2 = r7.hasCapability(r0)
            r0 = 16
            boolean r3 = r7.hasCapability(r0)
            r0 = 11
            boolean r0 = r7.hasCapability(r0)
            r4 = r0 ^ 1
            r0 = 18
            boolean r5 = r7.hasCapability(r0)
            Q5.f r1 = new Q5.f
            r6 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
    }
}
