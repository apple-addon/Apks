package p383S5;

import android.net.NetworkCapabilities;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;
import p341Q5.C4733f;

/* JADX INFO: renamed from: S5.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5746m {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f19384a = 0;

    static {
        C19981l.m26524f(AbstractC3639r.m5644b("NetworkStateTracker"), "tagWithPrefix(...)");
    }

    /* JADX INFO: renamed from: a */
    public static final C4733f m8300a(NetworkCapabilities networkCapabilities, boolean z10) {
        return new C4733f(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18), z10);
    }
}
