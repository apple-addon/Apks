package p534Zg;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Zg.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8326j {

    /* JADX INFO: renamed from: a */
    public final EnumC8325i f28926a;

    /* JADX INFO: renamed from: b */
    public final EnumC8325i f28927b;

    /* JADX INFO: renamed from: c */
    public final double f28928c;

    public C8326j(EnumC8325i performance, EnumC8325i crashlytics, double d10) {
        C19981l.m26525g(performance, "performance");
        C19981l.m26525g(crashlytics, "crashlytics");
        this.f28926a = performance;
        this.f28927b = crashlytics;
        this.f28928c = d10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8326j)) {
            return false;
        }
        C8326j c8326j = (C8326j) obj;
        return this.f28926a == c8326j.f28926a && this.f28927b == c8326j.f28927b && Double.compare(this.f28928c, c8326j.f28928c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f28928c) + ((this.f28927b.hashCode() + (this.f28926a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DataCollectionStatus(performance=" + this.f28926a + ", crashlytics=" + this.f28927b + ", sessionSamplingRate=" + this.f28928c + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C8326j() {
        EnumC8325i enumC8325i = EnumC8325i.COLLECTION_SDK_NOT_INSTALLED;
        this(enumC8325i, enumC8325i, 1.0d);
    }
}
