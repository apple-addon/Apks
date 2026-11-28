package Gd;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f5388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f5389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f5391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x f5392g;

    public k() {
        throw null;
    }

    public k(long j10, long j11, e eVar, Integer num, String str, ArrayList arrayList, x xVar) {
        this.f5386a = j10;
        this.f5387b = j11;
        this.f5388c = eVar;
        this.f5389d = num;
        this.f5390e = str;
        this.f5391f = arrayList;
        this.f5392g = xVar;
    }

    @Override // Gd.u
    public final o a() {
        return this.f5388c;
    }

    @Override // Gd.u
    public final List<t> b() {
        return this.f5391f;
    }

    @Override // Gd.u
    public final Integer c() {
        return this.f5389d;
    }

    @Override // Gd.u
    public final String d() {
        return this.f5390e;
    }

    @Override // Gd.u
    public final x e() {
        return this.f5392g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (this.f5386a != uVar.f() || this.f5387b != uVar.g()) {
            return false;
        }
        e eVar = this.f5388c;
        if (eVar == null) {
            if (uVar.a() != null) {
                return false;
            }
        } else if (!eVar.equals(uVar.a())) {
            return false;
        }
        Integer num = this.f5389d;
        if (num == null) {
            if (uVar.c() != null) {
                return false;
            }
        } else if (!num.equals(uVar.c())) {
            return false;
        }
        String str = this.f5390e;
        if (str == null) {
            if (uVar.d() != null) {
                return false;
            }
        } else if (!str.equals(uVar.d())) {
            return false;
        }
        ArrayList arrayList = this.f5391f;
        if (arrayList == null) {
            if (uVar.b() != null) {
                return false;
            }
        } else if (!arrayList.equals(uVar.b())) {
            return false;
        }
        x xVar = this.f5392g;
        if (xVar == null) {
            return uVar.e() == null;
        }
        return xVar.equals(uVar.e());
    }

    @Override // Gd.u
    public final long f() {
        return this.f5386a;
    }

    @Override // Gd.u
    public final long g() {
        return this.f5387b;
    }

    public final int hashCode() {
        long j10 = this.f5386a;
        long j11 = this.f5387b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        e eVar = this.f5388c;
        int iHashCode = (i10 ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        Integer num = this.f5389d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f5390e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        ArrayList arrayList = this.f5391f;
        int iHashCode4 = (iHashCode3 ^ (arrayList == null ? 0 : arrayList.hashCode())) * 1000003;
        x xVar = this.f5392g;
        return iHashCode4 ^ (xVar != null ? xVar.hashCode() : 0);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f5386a + ", requestUptimeMs=" + this.f5387b + ", clientInfo=" + this.f5388c + ", logSource=" + this.f5389d + ", logSourceName=" + this.f5390e + ", logEvents=" + this.f5391f + ", qosTier=" + this.f5392g + "}";
    }
}
