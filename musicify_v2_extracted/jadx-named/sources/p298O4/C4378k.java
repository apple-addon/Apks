package p298O4;

import android.os.Bundle;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p025B3.C0236h;
import p728k5.C19676b;
import p728k5.C19680f;

/* JADX INFO: renamed from: O4.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4378k extends AbstractC4373f<int[]> {
    /* JADX INFO: renamed from: h */
    public static int[] m6712h(String value) {
        C19981l.m26525g(value, "value");
        return new int[]{((Number) AbstractC4357N.f14859b.mo6688g(value)).intValue()};
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: a */
    public final Object mo6680a(String key, Bundle bundle) {
        C19981l.m26525g(bundle, "bundle");
        C19981l.m26525g(key, "key");
        if (!bundle.containsKey(key) || C19676b.m26256d(key, bundle)) {
            return null;
        }
        int[] intArray = bundle.getIntArray(key);
        if (intArray != null) {
            return intArray;
        }
        C0236h.m493n(key);
        throw null;
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: b */
    public final String mo6681b() {
        return "integer[]";
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: c */
    public final Object mo6682c(Object obj, String str) {
        int[] iArr = (int[]) obj;
        int[] iArrM6712h = m6712h(str);
        return iArr != null ? C20236f0.m26714E(iArr, iArrM6712h) : iArrM6712h;
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ Object mo6688g(String str) {
        return m6712h(str);
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: e */
    public final void mo6684e(Bundle bundle, String key, Object obj) {
        int[] iArr = (int[]) obj;
        C19981l.m26525g(key, "key");
        if (iArr != null) {
            bundle.putIntArray(key, iArr);
        } else {
            C19680f.m26264a(key, bundle);
        }
    }

    @Override // p298O4.AbstractC4373f
    /* JADX INFO: renamed from: g */
    public final int[] mo6708g() {
        return new int[0];
    }
}
