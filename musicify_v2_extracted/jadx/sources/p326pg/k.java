package p326pg;

import F9.c;
import J3.B;
import p423ue.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u<?> f68588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f68589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f68590c;

    public k(int i10, int i11, Class cls) {
        this((u<?>) u.a(cls), i10, i11);
    }

    public static k a(Class<?> cls) {
        return new k(1, 0, cls);
    }

    public static k b(u<?> uVar) {
        return new k(uVar, 1, 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f68588a.equals(kVar.f68588a) && this.f68589b == kVar.f68589b && this.f68590c == kVar.f68590c;
    }

    public final int hashCode() {
        return this.f68590c ^ ((((this.f68588a.hashCode() ^ 1000003) * 1000003) ^ this.f68589b) * 1000003);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f68588a);
        sb2.append(", type=");
        int i10 = this.f68589b;
        if (i10 == 1) {
            str = "required";
        } else {
            str = i10 == 0 ? "optional" : "set";
        }
        sb2.append(str);
        sb2.append(", injection=");
        int i11 = this.f68590c;
        if (i11 == 0) {
            str2 = "direct";
        } else if (i11 == 1) {
            str2 = "provider";
        } else {
            if (i11 != 2) {
                throw new AssertionError(c.a(i11, "Unsupported injection: "));
            }
            str2 = "deferred";
        }
        return B.a(sb2, str2, "}");
    }

    public k(u<?> uVar, int i10, int i11) {
        a.d(uVar, "Null dependency anInterface.");
        this.f68588a = uVar;
        this.f68589b = i10;
        this.f68590c = i11;
    }
}
