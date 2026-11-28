package O4;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: renamed from: O4.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1793c extends AbstractC1796f<boolean[]> {
    public static boolean[] h(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        return new boolean[]{((Boolean) N.l.g(value)).booleanValue()};
    }

    @Override // O4.N
    public final Object a(String key, Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "bundle");
        kotlin.jvm.internal.l.g(key, "key");
        if (!bundle.containsKey(key) || p218k5.b.d(key, bundle)) {
            return null;
        }
        boolean[] booleanArray = bundle.getBooleanArray(key);
        if (booleanArray != null) {
            return booleanArray;
        }
        B3.h.n(key);
        throw null;
    }

    @Override // O4.N
    public final String b() {
        return "boolean[]";
    }

    @Override // O4.N
    public final Object c(Object obj, String str) {
        boolean[] zArr = (boolean[]) obj;
        boolean[] zArrH = h(str);
        if (zArr == null) {
            return zArrH;
        }
        int length = zArr.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + 1);
        System.arraycopy(zArrH, 0, zArrCopyOf, length, 1);
        kotlin.jvm.internal.l.d(zArrCopyOf);
        return zArrCopyOf;
    }

    @Override // O4.N
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ Object g(String str) {
        return h(str);
    }

    @Override // O4.N
    public final void e(Bundle bundle, String key, Object obj) {
        boolean[] zArr = (boolean[]) obj;
        kotlin.jvm.internal.l.g(key, "key");
        if (zArr != null) {
            bundle.putBooleanArray(key, zArr);
        } else {
            p218k5.f.a(key, bundle);
        }
    }

    @Override // O4.AbstractC1796f
    public final boolean[] g() {
        return new boolean[0];
    }
}
