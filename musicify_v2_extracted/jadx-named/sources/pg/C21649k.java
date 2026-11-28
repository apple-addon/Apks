package pg;

import p118F9.C1357c;
import p195J3.C2446B;
import p899ue.C23512a;

/* JADX INFO: renamed from: pg.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21649k {

    /* JADX INFO: renamed from: a */
    public final C21659u<?> f70279a;

    /* JADX INFO: renamed from: b */
    public final int f70280b;

    /* JADX INFO: renamed from: c */
    public final int f70281c;

    public C21649k(int i10, int i11, Class cls) {
        this((C21659u<?>) C21659u.m28317a(cls), i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public static C21649k m28314a(Class<?> cls) {
        return new C21649k(1, 0, cls);
    }

    /* JADX INFO: renamed from: b */
    public static C21649k m28315b(C21659u<?> c21659u) {
        return new C21649k(c21659u, 1, 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C21649k)) {
            return false;
        }
        C21649k c21649k = (C21649k) obj;
        return this.f70279a.equals(c21649k.f70279a) && this.f70280b == c21649k.f70280b && this.f70281c == c21649k.f70281c;
    }

    public final int hashCode() {
        return this.f70281c ^ ((((this.f70279a.hashCode() ^ 1000003) * 1000003) ^ this.f70280b) * 1000003);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f70279a);
        sb2.append(", type=");
        int i10 = this.f70280b;
        if (i10 == 1) {
            str = "required";
        } else {
            str = i10 == 0 ? "optional" : "set";
        }
        sb2.append(str);
        sb2.append(", injection=");
        int i11 = this.f70281c;
        if (i11 == 0) {
            str2 = "direct";
        } else if (i11 == 1) {
            str2 = "provider";
        } else {
            if (i11 != 2) {
                throw new AssertionError(C1357c.m2282a(i11, "Unsupported injection: "));
            }
            str2 = "deferred";
        }
        return C2446B.m3847a(sb2, str2, "}");
    }

    public C21649k(C21659u<?> c21659u, int i10, int i11) {
        C23512a.m29824d(c21659u, "Null dependency anInterface.");
        this.f70279a = c21659u;
        this.f70280b = i10;
        this.f70281c = i11;
    }
}
