package androidx.work.impl.utils;

import android.net.NetworkRequest;
import bi.C10075n;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;

/* JADX INFO: renamed from: androidx.work.impl.utils.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9563g {
    /* JADX INFO: renamed from: a */
    public static C9564h m13953a(int[] iArr, int[] iArr2) {
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i10 : iArr) {
            try {
                builder.addCapability(i10);
            } catch (IllegalArgumentException unused) {
                AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
                int i11 = C9564h.f34620b;
                int i12 = C9564h.f34620b;
                abstractC3639rM5643a.getClass();
            }
        }
        int[] iArr3 = C9565i.f34622a;
        for (int i13 = 0; i13 < 3; i13++) {
            int i14 = iArr3[i13];
            if (!C10075n.m14353M(i14, iArr)) {
                try {
                    builder.removeCapability(i14);
                } catch (IllegalArgumentException unused2) {
                    AbstractC3639r abstractC3639rM5643a2 = AbstractC3639r.m5643a();
                    int i15 = C9564h.f34620b;
                    int i16 = C9564h.f34620b;
                    abstractC3639rM5643a2.getClass();
                }
            }
        }
        for (int i17 : iArr2) {
            builder.addTransportType(i17);
        }
        NetworkRequest networkRequestBuild = builder.build();
        C19981l.m26524f(networkRequestBuild, "build(...)");
        return new C9564h(networkRequestBuild);
    }
}
