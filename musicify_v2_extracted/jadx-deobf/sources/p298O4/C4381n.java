package p298O4;

import android.os.Bundle;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p728k5.C19676b;
import p728k5.C19680f;

/* JADX INFO: renamed from: O4.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4381n extends AbstractC4373f<long[]> {
    /* JADX INFO: renamed from: h */
    public static long[] m6713h(String value) {
        C19981l.m26525g(value, "value");
        return new long[]{((Number) AbstractC4357N.f14863f.mo6688g(value)).longValue()};
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: a */
    public final Object mo6680a(String key, Bundle bundle) {
        C19981l.m26525g(bundle, "bundle");
        C19981l.m26525g(key, "key");
        if (!bundle.containsKey(key) || C19676b.m26256d(key, bundle)) {
            return null;
        }
        long[] longArray = bundle.getLongArray(key);
        if (longArray != null) {
            return longArray;
        }
        C0236h.m493n(key);
        throw null;
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: b */
    public final String mo6681b() {
        return "long[]";
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: c */
    public final Object mo6682c(Object obj, String str) {
        long[] jArr = (long[]) obj;
        long[] jArrM6713h = m6713h(str);
        if (jArr == null) {
            return jArrM6713h;
        }
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length + 1);
        System.arraycopy(jArrM6713h, 0, jArrCopyOf, length, 1);
        C19981l.m26522d(jArrCopyOf);
        return jArrCopyOf;
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ Object mo6688g(String str) {
        return m6713h(str);
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: e */
    public final void mo6684e(Bundle bundle, String key, Object obj) {
        long[] jArr = (long[]) obj;
        C19981l.m26525g(key, "key");
        if (jArr != null) {
            bundle.putLongArray(key, jArr);
        } else {
            C19680f.m26264a(key, bundle);
        }
    }

    @Override // p298O4.AbstractC4373f
    /* JADX INFO: renamed from: g */
    public final long[] mo6708g() {
        return new long[0];
    }
}
