package p298O4;

import android.os.Bundle;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p728k5.C19676b;
import p728k5.C19680f;

/* JADX INFO: renamed from: O4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4370c extends AbstractC4373f<boolean[]> {
    /* JADX INFO: renamed from: h */
    public static boolean[] m6710h(String value) {
        C19981l.m26525g(value, "value");
        return new boolean[]{((Boolean) AbstractC4357N.f14869l.mo6688g(value)).booleanValue()};
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: a */
    public final Object mo6680a(String key, Bundle bundle) {
        C19981l.m26525g(bundle, "bundle");
        C19981l.m26525g(key, "key");
        if (!bundle.containsKey(key) || C19676b.m26256d(key, bundle)) {
            return null;
        }
        boolean[] booleanArray = bundle.getBooleanArray(key);
        if (booleanArray != null) {
            return booleanArray;
        }
        C0236h.m493n(key);
        throw null;
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: b */
    public final String mo6681b() {
        return "boolean[]";
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: c */
    public final Object mo6682c(Object obj, String str) {
        boolean[] zArr = (boolean[]) obj;
        boolean[] zArrM6710h = m6710h(str);
        if (zArr == null) {
            return zArrM6710h;
        }
        int length = zArr.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + 1);
        System.arraycopy(zArrM6710h, 0, zArrCopyOf, length, 1);
        C19981l.m26522d(zArrCopyOf);
        return zArrCopyOf;
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ Object mo6688g(String str) {
        return m6710h(str);
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: e */
    public final void mo6684e(Bundle bundle, String key, Object obj) {
        boolean[] zArr = (boolean[]) obj;
        C19981l.m26525g(key, "key");
        if (zArr != null) {
            bundle.putBooleanArray(key, zArr);
        } else {
            C19680f.m26264a(key, bundle);
        }
    }

    @Override // p298O4.AbstractC4373f
    /* JADX INFO: renamed from: g */
    public final boolean[] mo6708g() {
        return new boolean[0];
    }
}
