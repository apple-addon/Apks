package p298O4;

import android.os.Bundle;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p149Gj.C1710a;
import p149Gj.C1732w;

/* JADX INFO: renamed from: O4.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4383p extends AbstractC4357N<Long> {
    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: a */
    public final Object mo6680a(String key, Bundle bundle) {
        C19981l.m26525g(bundle, "bundle");
        C19981l.m26525g(key, "key");
        long j10 = bundle.getLong(key, Long.MIN_VALUE);
        if (j10 != Long.MIN_VALUE || bundle.getLong(key, Long.MAX_VALUE) != Long.MAX_VALUE) {
            return Long.valueOf(j10);
        }
        C0236h.m493n(key);
        throw null;
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: b */
    public final String mo6681b() {
        return "long";
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: d */
    public final Long mo6688g(String value) {
        String strSubstring;
        long j10;
        C19981l.m26525g(value, "value");
        if (C1732w.m2979x(value, "L", false)) {
            strSubstring = value.substring(0, value.length() - 1);
            C19981l.m26524f(strSubstring, "substring(...)");
        } else {
            strSubstring = value;
        }
        if (C1732w.m2973E(value, "0x", false)) {
            String strSubstring2 = strSubstring.substring(2);
            C19981l.m26524f(strSubstring2, "substring(...)");
            C1710a.m2894h(16);
            j10 = Long.parseLong(strSubstring2, 16);
        } else {
            j10 = Long.parseLong(strSubstring);
        }
        return Long.valueOf(j10);
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: e */
    public final void mo6684e(Bundle bundle, String key, Long l) {
        long jLongValue = l.longValue();
        C19981l.m26525g(key, "key");
        bundle.putLong(key, jLongValue);
    }
}
