package O4;

import Gj.C1149a;
import android.os.Bundle;

/* JADX INFO: renamed from: O4.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1806p extends N<Long> {
    @Override // O4.N
    public final Object a(String key, Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "bundle");
        kotlin.jvm.internal.l.g(key, "key");
        long j10 = bundle.getLong(key, Long.MIN_VALUE);
        if (j10 != Long.MIN_VALUE || bundle.getLong(key, Long.MAX_VALUE) != Long.MAX_VALUE) {
            return Long.valueOf(j10);
        }
        B3.h.n(key);
        throw null;
    }

    @Override // O4.N
    public final String b() {
        return "long";
    }

    @Override // O4.N
    /* JADX INFO: renamed from: d */
    public final Long g(String value) {
        String strSubstring;
        long j10;
        kotlin.jvm.internal.l.g(value, "value");
        if (Gj.w.x(value, "L", false)) {
            strSubstring = value.substring(0, value.length() - 1);
            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        } else {
            strSubstring = value;
        }
        if (Gj.w.E(value, "0x", false)) {
            String strSubstring2 = strSubstring.substring(2);
            kotlin.jvm.internal.l.f(strSubstring2, "substring(...)");
            C1149a.h(16);
            j10 = Long.parseLong(strSubstring2, 16);
        } else {
            j10 = Long.parseLong(strSubstring);
        }
        return Long.valueOf(j10);
    }

    @Override // O4.N
    public final void e(Bundle bundle, String key, Long l) {
        long jLongValue = l.longValue();
        kotlin.jvm.internal.l.g(key, "key");
        bundle.putLong(key, jLongValue);
    }
}
