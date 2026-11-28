package D3;

import F3.m;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2553b;

    public e(float f10, float f11) {
        m.m("Invalid latitude or longitude", f10 >= -90.0f && f10 <= 90.0f && f11 >= -180.0f && f11 <= 180.0f);
        this.f2552a = f10;
        this.f2553b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (this.f2552a == eVar.f2552a && this.f2553b == eVar.f2553b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.valueOf(this.f2553b).hashCode() + ((Float.valueOf(this.f2552a).hashCode() + 527) * 31);
    }

    public final String toString() {
        return "xyz: latitude=" + this.f2552a + ", longitude=" + this.f2553b;
    }
}
