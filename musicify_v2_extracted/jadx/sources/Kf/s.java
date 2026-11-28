package Kf;

import J3.B;
import java.util.Date;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f11004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f11005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f11006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Date f11007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f11008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f11009f;

    public /* synthetic */ s(Integer num, Integer num2, Integer num3, Date date, Integer num4, String str) {
        this.f11004a = num;
        this.f11005b = num2;
        this.f11006c = num3;
        this.f11007d = date;
        this.f11008e = num4;
        this.f11009f = str;
    }

    @Override // Kf.g
    public final Integer a() {
        return this.f11005b;
    }

    @Override // Kf.g
    public final Integer b() {
        return this.f11004a;
    }

    @Override // Kf.g
    public final Integer c() {
        return this.f11006c;
    }

    @Override // Kf.g
    public final String d() {
        return this.f11009f;
    }

    @Override // Kf.g
    public final Date e() {
        return this.f11007d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        Integer num = this.f11004a;
        if (num == null) {
            if (gVar.b() != null) {
                return false;
            }
        } else if (!num.equals(gVar.b())) {
            return false;
        }
        Integer num2 = this.f11005b;
        if (num2 == null) {
            if (gVar.a() != null) {
                return false;
            }
        } else if (!num2.equals(gVar.a())) {
            return false;
        }
        Integer num3 = this.f11006c;
        if (num3 == null) {
            if (gVar.c() != null) {
                return false;
            }
        } else if (!num3.equals(gVar.c())) {
            return false;
        }
        Date date = this.f11007d;
        if (date == null) {
            if (gVar.e() != null) {
                return false;
            }
        } else if (!date.equals(gVar.e())) {
            return false;
        }
        Integer num4 = this.f11008e;
        if (num4 == null) {
            if (gVar.f() != null) {
                return false;
            }
        } else if (!num4.equals(gVar.f())) {
            return false;
        }
        String str = this.f11009f;
        if (str == null) {
            return gVar.d() == null;
        }
        return str.equals(gVar.d());
    }

    @Override // Kf.g
    public final Integer f() {
        return this.f11008e;
    }

    public final int hashCode() {
        Integer num = this.f11004a;
        int iHashCode = num == null ? 0 : num.hashCode();
        Integer num2 = this.f11005b;
        int iHashCode2 = num2 == null ? 0 : num2.hashCode();
        int i10 = iHashCode ^ 1000003;
        Integer num3 = this.f11006c;
        int iHashCode3 = ((((i10 * 1000003) ^ iHashCode2) * 1000003) ^ (num3 == null ? 0 : num3.hashCode())) * 1000003;
        Date date = this.f11007d;
        int iHashCode4 = (iHashCode3 ^ (date == null ? 0 : date.hashCode())) * 1000003;
        Integer num4 = this.f11008e;
        int iHashCode5 = (iHashCode4 ^ (num4 == null ? 0 : num4.hashCode())) * 1000003;
        String str = this.f11009f;
        return iHashCode5 ^ (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f11007d);
        StringBuilder sb2 = new StringBuilder("AgeSignalsResult{ageRangeSource=");
        sb2.append(this.f11004a);
        sb2.append(", ageLower=");
        sb2.append(this.f11005b);
        sb2.append(", ageUpper=");
        sb2.append(this.f11006c);
        sb2.append(", significantChangeApprovalDate=");
        sb2.append(strValueOf);
        sb2.append(", significantChangeStatus=");
        sb2.append(this.f11008e);
        sb2.append(", installId=");
        return B.a(sb2, this.f11009f, "}");
    }
}
