package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R0 f17206a;

    public C0(c4 c4Var) {
        this.f17206a = c4Var.f17778x;
    }

    public final boolean a() {
        R0 r10 = this.f17206a;
        try {
            p423ue.b bVarA = p423ue.c.a(r10.f17583a);
            if (bVarA != null) {
                return bVarA.b(128, "com.android.vending").versionCode >= 80837300;
            }
            C1947m0 c1947m0 = r10.f17600j;
            R0.h(c1947m0);
            c1947m0.f17987H.b("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e10) {
            C1947m0 c1947m1 = r10.f17600j;
            R0.h(c1947m1);
            c1947m1.f17987H.a(e10, "Failed to retrieve Play Store version for Install Referrer");
            return false;
        }
    }
}
