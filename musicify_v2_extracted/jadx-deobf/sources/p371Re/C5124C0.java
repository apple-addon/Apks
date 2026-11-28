package p371Re;

import p899ue.C23513b;
import p899ue.C23514c;

/* JADX INFO: renamed from: Re.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5124C0 {

    /* JADX INFO: renamed from: a */
    public final C5198R0 f17425a;

    public C5124C0(C5259c4 c5259c4) {
        this.f17425a = c5259c4.f18009x;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7422a() {
        C5198R0 c5198r0 = this.f17425a;
        try {
            C23513b c23513bM29838a = C23514c.m29838a(c5198r0.f17811a);
            if (c23513bM29838a != null) {
                return c23513bM29838a.m29836b(128, "com.android.vending").versionCode >= 80837300;
            }
            C5315m0 c5315m0 = c5198r0.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18220H.m7868b("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e10) {
            C5315m0 c5315m1 = c5198r0.f17828j;
            C5198R0.m7584h(c5315m1);
            c5315m1.f18220H.m7867a(e10, "Failed to retrieve Play Store version for Install Referrer");
            return false;
        }
    }
}
