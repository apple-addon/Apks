package bh;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: bh.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10043e {

    /* JADX INFO: renamed from: a */
    public final Boolean f36737a;

    /* JADX INFO: renamed from: b */
    public final Double f36738b;

    /* JADX INFO: renamed from: c */
    public final Integer f36739c;

    /* JADX INFO: renamed from: d */
    public final Integer f36740d;

    /* JADX INFO: renamed from: e */
    public final Long f36741e;

    public C10043e(Boolean bool, Double d10, Integer num, Integer num2, Long l) {
        this.f36737a = bool;
        this.f36738b = d10;
        this.f36739c = num;
        this.f36740d = num2;
        this.f36741e = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10043e)) {
            return false;
        }
        C10043e c10043e = (C10043e) obj;
        return C19981l.m26521c(this.f36737a, c10043e.f36737a) && C19981l.m26521c(this.f36738b, c10043e.f36738b) && C19981l.m26521c(this.f36739c, c10043e.f36739c) && C19981l.m26521c(this.f36740d, c10043e.f36740d) && C19981l.m26521c(this.f36741e, c10043e.f36741e);
    }

    public final int hashCode() {
        Boolean bool = this.f36737a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d10 = this.f36738b;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        Integer num = this.f36739c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f36740d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.f36741e;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "SessionConfigs(sessionEnabled=" + this.f36737a + ", sessionSamplingRate=" + this.f36738b + ", sessionRestartTimeout=" + this.f36739c + ", cacheDuration=" + this.f36740d + ", cacheUpdatedTime=" + this.f36741e + ')';
    }
}
