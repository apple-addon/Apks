package p041bh;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f36176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Double f36177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f36178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f36179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f36180e;

    public e(Boolean bool, Double d10, Integer num, Integer num2, Long l) {
        this.f36176a = bool;
        this.f36177b = d10;
        this.f36178c = num;
        this.f36179d = num2;
        this.f36180e = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return l.c(this.f36176a, eVar.f36176a) && l.c(this.f36177b, eVar.f36177b) && l.c(this.f36178c, eVar.f36178c) && l.c(this.f36179d, eVar.f36179d) && l.c(this.f36180e, eVar.f36180e);
    }

    public final int hashCode() {
        Boolean bool = this.f36176a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d10 = this.f36177b;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        Integer num = this.f36178c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f36179d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.f36180e;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "SessionConfigs(sessionEnabled=" + this.f36176a + ", sessionSamplingRate=" + this.f36177b + ", sessionRestartTimeout=" + this.f36178c + ", cacheDuration=" + this.f36179d + ", cacheUpdatedTime=" + this.f36180e + ')';
    }
}
