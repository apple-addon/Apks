package ne;

import java.util.Arrays;

/* JADX INFO: renamed from: ne.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20837c0 {

    /* JADX INFO: renamed from: a */
    public final String f67621a;

    /* JADX INFO: renamed from: b */
    public final String f67622b;

    /* JADX INFO: renamed from: c */
    public final boolean f67623c;

    public C20837c0(String str, boolean z10) {
        C20856m.m27424e(str);
        this.f67621a = str;
        C20856m.m27424e("com.google.android.gms");
        this.f67622b = "com.google.android.gms";
        this.f67623c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20837c0)) {
            return false;
        }
        C20837c0 c20837c0 = (C20837c0) obj;
        return C20854l.m27418a(this.f67621a, c20837c0.f67621a) && C20854l.m27418a(this.f67622b, c20837c0.f67622b) && C20854l.m27418a(null, null) && this.f67623c == c20837c0.f67623c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f67621a, this.f67622b, null, 4225, Boolean.valueOf(this.f67623c)});
    }

    public final String toString() {
        String str = this.f67621a;
        if (str != null) {
            return str;
        }
        C20856m.m27427h(null);
        throw null;
    }
}
