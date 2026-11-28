package androidx.work.impl.utils;

import android.net.NetworkRequest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static h a(int[] iArr, int[] iArr2) {
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i10 : iArr) {
            try {
                builder.addCapability(i10);
            } catch (IllegalArgumentException unused) {
                M5.r rVarA = M5.r.a();
                int i11 = h.f34099b;
                int i12 = h.f34099b;
                rVarA.getClass();
            }
        }
        int[] iArr3 = i.f34101a;
        for (int i13 = 0; i13 < 3; i13++) {
            int i14 = iArr3[i13];
            if (!p042bi.n.M(i14, iArr)) {
                try {
                    builder.removeCapability(i14);
                } catch (IllegalArgumentException unused2) {
                    M5.r rVarA2 = M5.r.a();
                    int i15 = h.f34099b;
                    int i16 = h.f34099b;
                    rVarA2.getClass();
                }
            }
        }
        for (int i17 : iArr2) {
            builder.addTransportType(i17);
        }
        NetworkRequest networkRequestBuild = builder.build();
        kotlin.jvm.internal.l.f(networkRequestBuild, "build(...)");
        return new h(networkRequestBuild);
    }
}
