package O4;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: renamed from: O4.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1804n extends AbstractC1796f<long[]> {
    public static long[] h(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        return new long[]{((Number) N.f14676f.g(value)).longValue()};
    }

    @Override // O4.N
    public final Object a(String key, Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "bundle");
        kotlin.jvm.internal.l.g(key, "key");
        if (!bundle.containsKey(key) || p218k5.b.d(key, bundle)) {
            return null;
        }
        long[] longArray = bundle.getLongArray(key);
        if (longArray != null) {
            return longArray;
        }
        B3.h.n(key);
        throw null;
    }

    @Override // O4.N
    public final String b() {
        return "long[]";
    }

    @Override // O4.N
    public final Object c(Object obj, String str) {
        long[] jArr = (long[]) obj;
        long[] jArrH = h(str);
        if (jArr == null) {
            return jArrH;
        }
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length + 1);
        System.arraycopy(jArrH, 0, jArrCopyOf, length, 1);
        kotlin.jvm.internal.l.d(jArrCopyOf);
        return jArrCopyOf;
    }

    @Override // O4.N
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ Object g(String str) {
        return h(str);
    }

    @Override // O4.N
    public final void e(Bundle bundle, String key, Object obj) {
        long[] jArr = (long[]) obj;
        kotlin.jvm.internal.l.g(key, "key");
        if (jArr != null) {
            bundle.putLongArray(key, jArr);
        } else {
            p218k5.f.a(key, bundle);
        }
    }

    @Override // O4.AbstractC1796f
    public final long[] g() {
        return new long[0];
    }
}
