package Zg;

/* JADX INFO: renamed from: Zg.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2818j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC2817i f28519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EnumC2817i f28520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f28521c;

    public C2818j(EnumC2817i performance, EnumC2817i crashlytics, double d10) {
        kotlin.jvm.internal.l.g(performance, "performance");
        kotlin.jvm.internal.l.g(crashlytics, "crashlytics");
        this.f28519a = performance;
        this.f28520b = crashlytics;
        this.f28521c = d10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2818j)) {
            return false;
        }
        C2818j c2818j = (C2818j) obj;
        return this.f28519a == c2818j.f28519a && this.f28520b == c2818j.f28520b && Double.compare(this.f28521c, c2818j.f28521c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f28521c) + ((this.f28520b.hashCode() + (this.f28519a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DataCollectionStatus(performance=" + this.f28519a + ", crashlytics=" + this.f28520b + ", sessionSamplingRate=" + this.f28521c + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2818j() {
        EnumC2817i enumC2817i = EnumC2817i.COLLECTION_SDK_NOT_INSTALLED;
        this(enumC2817i, enumC2817i, 1.0d);
    }
}
