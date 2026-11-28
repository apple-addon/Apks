package p298O4;

import android.os.Bundle;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p149Gj.C1732w;
import p728k5.C19676b;

/* JADX INFO: renamed from: O4.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4380m extends AbstractC4357N<Integer> {
    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: a */
    public final Object mo6680a(String key, Bundle bundle) {
        C19981l.m26525g(bundle, "bundle");
        C19981l.m26525g(key, "key");
        return Integer.valueOf(C19676b.m26253a(key, bundle));
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: b */
    public final String mo6681b() {
        return "integer";
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: d */
    public final Integer mo6688g(String value) {
        int i10;
        C19981l.m26525g(value, "value");
        if (C1732w.m2973E(value, "0x", false)) {
            String strSubstring = value.substring(2);
            C19981l.m26524f(strSubstring, "substring(...)");
            C1710a.m2894h(16);
            i10 = Integer.parseInt(strSubstring, 16);
        } else {
            i10 = Integer.parseInt(value);
        }
        return Integer.valueOf(i10);
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: e */
    public final void mo6684e(Bundle bundle, String key, Integer num) {
        int iIntValue = num.intValue();
        C19981l.m26525g(key, "key");
        bundle.putInt(key, iIntValue);
    }
}
