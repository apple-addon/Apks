package S5;

import M5.r;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f19139a = 0;

    static {
        kotlin.jvm.internal.l.f(r.b("NetworkStateTracker"), "tagWithPrefix(...)");
    }

    public static final Q5.f a(NetworkCapabilities networkCapabilities, boolean z10) {
        return new Q5.f(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18), z10);
    }
}
