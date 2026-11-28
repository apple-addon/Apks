package O4;

import android.os.Bundle;
import p242la.C5335f0;

/* JADX INFO: renamed from: O4.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1801k extends AbstractC1796f<int[]> {
    public static int[] h(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        return new int[]{((Number) N.f14672b.g(value)).intValue()};
    }

    @Override // O4.N
    public final Object a(String key, Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "bundle");
        kotlin.jvm.internal.l.g(key, "key");
        if (!bundle.containsKey(key) || p218k5.b.d(key, bundle)) {
            return null;
        }
        int[] intArray = bundle.getIntArray(key);
        if (intArray != null) {
            return intArray;
        }
        B3.h.n(key);
        throw null;
    }

    @Override // O4.N
    public final String b() {
        return "integer[]";
    }

    @Override // O4.N
    public final Object c(Object obj, String str) {
        int[] iArr = (int[]) obj;
        int[] iArrH = h(str);
        return iArr != null ? C5335f0.E(iArr, iArrH) : iArrH;
    }

    @Override // O4.N
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ Object g(String str) {
        return h(str);
    }

    @Override // O4.N
    public final void e(Bundle bundle, String key, Object obj) {
        int[] iArr = (int[]) obj;
        kotlin.jvm.internal.l.g(key, "key");
        if (iArr != null) {
            bundle.putIntArray(key, iArr);
        } else {
            p218k5.f.a(key, bundle);
        }
    }

    @Override // O4.AbstractC1796f
    public final int[] g() {
        return new int[0];
    }
}
