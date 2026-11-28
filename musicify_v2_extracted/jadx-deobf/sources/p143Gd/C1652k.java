package p143Gd;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Gd.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1652k extends AbstractC1662u {

    /* JADX INFO: renamed from: a */
    public final long f5427a;

    /* JADX INFO: renamed from: b */
    public final long f5428b;

    /* JADX INFO: renamed from: c */
    public final C1646e f5429c;

    /* JADX INFO: renamed from: d */
    public final Integer f5430d;

    /* JADX INFO: renamed from: e */
    public final String f5431e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f5432f;

    /* JADX INFO: renamed from: g */
    public final EnumC1665x f5433g;

    public C1652k() {
        throw null;
    }

    public C1652k(long j10, long j11, C1646e c1646e, Integer num, String str, ArrayList arrayList, EnumC1665x enumC1665x) {
        this.f5427a = j10;
        this.f5428b = j11;
        this.f5429c = c1646e;
        this.f5430d = num;
        this.f5431e = str;
        this.f5432f = arrayList;
        this.f5433g = enumC1665x;
    }

    @Override // p143Gd.AbstractC1662u
    /* JADX INFO: renamed from: a */
    public final AbstractC1656o mo2783a() {
        return this.f5429c;
    }

    @Override // p143Gd.AbstractC1662u
    /* JADX INFO: renamed from: b */
    public final List<AbstractC1661t> mo2784b() {
        return this.f5432f;
    }

    @Override // p143Gd.AbstractC1662u
    /* JADX INFO: renamed from: c */
    public final Integer mo2785c() {
        return this.f5430d;
    }

    @Override // p143Gd.AbstractC1662u
    /* JADX INFO: renamed from: d */
    public final String mo2786d() {
        return this.f5431e;
    }

    @Override // p143Gd.AbstractC1662u
    /* JADX INFO: renamed from: e */
    public final EnumC1665x mo2787e() {
        return this.f5433g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1662u)) {
            return false;
        }
        AbstractC1662u abstractC1662u = (AbstractC1662u) obj;
        if (this.f5427a != abstractC1662u.mo2788f() || this.f5428b != abstractC1662u.mo2789g()) {
            return false;
        }
        C1646e c1646e = this.f5429c;
        if (c1646e == null) {
            if (abstractC1662u.mo2783a() != null) {
                return false;
            }
        } else if (!c1646e.equals(abstractC1662u.mo2783a())) {
            return false;
        }
        Integer num = this.f5430d;
        if (num == null) {
            if (abstractC1662u.mo2785c() != null) {
                return false;
            }
        } else if (!num.equals(abstractC1662u.mo2785c())) {
            return false;
        }
        String str = this.f5431e;
        if (str == null) {
            if (abstractC1662u.mo2786d() != null) {
                return false;
            }
        } else if (!str.equals(abstractC1662u.mo2786d())) {
            return false;
        }
        ArrayList arrayList = this.f5432f;
        if (arrayList == null) {
            if (abstractC1662u.mo2784b() != null) {
                return false;
            }
        } else if (!arrayList.equals(abstractC1662u.mo2784b())) {
            return false;
        }
        EnumC1665x enumC1665x = this.f5433g;
        if (enumC1665x == null) {
            return abstractC1662u.mo2787e() == null;
        }
        return enumC1665x.equals(abstractC1662u.mo2787e());
    }

    @Override // p143Gd.AbstractC1662u
    /* JADX INFO: renamed from: f */
    public final long mo2788f() {
        return this.f5427a;
    }

    @Override // p143Gd.AbstractC1662u
    /* JADX INFO: renamed from: g */
    public final long mo2789g() {
        return this.f5428b;
    }

    public final int hashCode() {
        long j10 = this.f5427a;
        long j11 = this.f5428b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        C1646e c1646e = this.f5429c;
        int iHashCode = (i10 ^ (c1646e == null ? 0 : c1646e.hashCode())) * 1000003;
        Integer num = this.f5430d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f5431e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        ArrayList arrayList = this.f5432f;
        int iHashCode4 = (iHashCode3 ^ (arrayList == null ? 0 : arrayList.hashCode())) * 1000003;
        EnumC1665x enumC1665x = this.f5433g;
        return iHashCode4 ^ (enumC1665x != null ? enumC1665x.hashCode() : 0);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f5427a + ", requestUptimeMs=" + this.f5428b + ", clientInfo=" + this.f5429c + ", logSource=" + this.f5430d + ", logSourceName=" + this.f5431e + ", logEvents=" + this.f5432f + ", qosTier=" + this.f5433g + "}";
    }
}
