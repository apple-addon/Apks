package p228Kf;

import java.util.Date;
import p195J3.C2446B;

/* JADX INFO: renamed from: Kf.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3313s extends AbstractC3301g {

    /* JADX INFO: renamed from: a */
    public final Integer f11129a;

    /* JADX INFO: renamed from: b */
    public final Integer f11130b;

    /* JADX INFO: renamed from: c */
    public final Integer f11131c;

    /* JADX INFO: renamed from: d */
    public final Date f11132d;

    /* JADX INFO: renamed from: e */
    public final Integer f11133e;

    /* JADX INFO: renamed from: f */
    public final String f11134f;

    public /* synthetic */ C3313s(Integer num, Integer num2, Integer num3, Date date, Integer num4, String str) {
        this.f11129a = num;
        this.f11130b = num2;
        this.f11131c = num3;
        this.f11132d = date;
        this.f11133e = num4;
        this.f11134f = str;
    }

    @Override // p228Kf.AbstractC3301g
    /* JADX INFO: renamed from: a */
    public final Integer mo5189a() {
        return this.f11130b;
    }

    @Override // p228Kf.AbstractC3301g
    /* JADX INFO: renamed from: b */
    public final Integer mo5190b() {
        return this.f11129a;
    }

    @Override // p228Kf.AbstractC3301g
    /* JADX INFO: renamed from: c */
    public final Integer mo5191c() {
        return this.f11131c;
    }

    @Override // p228Kf.AbstractC3301g
    /* JADX INFO: renamed from: d */
    public final String mo5192d() {
        return this.f11134f;
    }

    @Override // p228Kf.AbstractC3301g
    /* JADX INFO: renamed from: e */
    public final Date mo5193e() {
        return this.f11132d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC3301g)) {
            return false;
        }
        AbstractC3301g abstractC3301g = (AbstractC3301g) obj;
        Integer num = this.f11129a;
        if (num == null) {
            if (abstractC3301g.mo5190b() != null) {
                return false;
            }
        } else if (!num.equals(abstractC3301g.mo5190b())) {
            return false;
        }
        Integer num2 = this.f11130b;
        if (num2 == null) {
            if (abstractC3301g.mo5189a() != null) {
                return false;
            }
        } else if (!num2.equals(abstractC3301g.mo5189a())) {
            return false;
        }
        Integer num3 = this.f11131c;
        if (num3 == null) {
            if (abstractC3301g.mo5191c() != null) {
                return false;
            }
        } else if (!num3.equals(abstractC3301g.mo5191c())) {
            return false;
        }
        Date date = this.f11132d;
        if (date == null) {
            if (abstractC3301g.mo5193e() != null) {
                return false;
            }
        } else if (!date.equals(abstractC3301g.mo5193e())) {
            return false;
        }
        Integer num4 = this.f11133e;
        if (num4 == null) {
            if (abstractC3301g.mo5194f() != null) {
                return false;
            }
        } else if (!num4.equals(abstractC3301g.mo5194f())) {
            return false;
        }
        String str = this.f11134f;
        if (str == null) {
            return abstractC3301g.mo5192d() == null;
        }
        return str.equals(abstractC3301g.mo5192d());
    }

    @Override // p228Kf.AbstractC3301g
    /* JADX INFO: renamed from: f */
    public final Integer mo5194f() {
        return this.f11133e;
    }

    public final int hashCode() {
        Integer num = this.f11129a;
        int iHashCode = num == null ? 0 : num.hashCode();
        Integer num2 = this.f11130b;
        int iHashCode2 = num2 == null ? 0 : num2.hashCode();
        int i10 = iHashCode ^ 1000003;
        Integer num3 = this.f11131c;
        int iHashCode3 = ((((i10 * 1000003) ^ iHashCode2) * 1000003) ^ (num3 == null ? 0 : num3.hashCode())) * 1000003;
        Date date = this.f11132d;
        int iHashCode4 = (iHashCode3 ^ (date == null ? 0 : date.hashCode())) * 1000003;
        Integer num4 = this.f11133e;
        int iHashCode5 = (iHashCode4 ^ (num4 == null ? 0 : num4.hashCode())) * 1000003;
        String str = this.f11134f;
        return iHashCode5 ^ (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f11132d);
        StringBuilder sb2 = new StringBuilder("AgeSignalsResult{ageRangeSource=");
        sb2.append(this.f11129a);
        sb2.append(", ageLower=");
        sb2.append(this.f11130b);
        sb2.append(", ageUpper=");
        sb2.append(this.f11131c);
        sb2.append(", significantChangeApprovalDate=");
        sb2.append(strValueOf);
        sb2.append(", significantChangeStatus=");
        sb2.append(this.f11133e);
        sb2.append(", installId=");
        return C2446B.m3847a(sb2, this.f11134f, "}");
    }
}
