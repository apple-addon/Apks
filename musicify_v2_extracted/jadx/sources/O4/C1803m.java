package O4;

import Gj.C1149a;
import android.os.Bundle;

/* JADX INFO: renamed from: O4.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1803m extends N<Integer> {
    @Override // O4.N
    public final Object a(String key, Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "bundle");
        kotlin.jvm.internal.l.g(key, "key");
        return Integer.valueOf(p218k5.b.a(key, bundle));
    }

    @Override // O4.N
    public final String b() {
        return "integer";
    }

    @Override // O4.N
    /* JADX INFO: renamed from: d */
    public final Integer g(String value) {
        int i10;
        kotlin.jvm.internal.l.g(value, "value");
        if (Gj.w.E(value, "0x", false)) {
            String strSubstring = value.substring(2);
            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
            C1149a.h(16);
            i10 = Integer.parseInt(strSubstring, 16);
        } else {
            i10 = Integer.parseInt(value);
        }
        return Integer.valueOf(i10);
    }

    @Override // O4.N
    public final void e(Bundle bundle, String key, Integer num) {
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(key, "key");
        bundle.putInt(key, iIntValue);
    }
}
