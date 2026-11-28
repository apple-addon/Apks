package Vi;

/* JADX INFO: renamed from: Vi.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2611h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C2611h f24315e = new C2611h(null, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC2614k f24316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EnumC2612i f24317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f24319d;

    public C2611h(EnumC2614k enumC2614k, EnumC2612i enumC2612i, boolean z10, boolean z11) {
        this.f24316a = enumC2614k;
        this.f24317b = enumC2612i;
        this.f24318c = z10;
        this.f24319d = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2611h)) {
            return false;
        }
        C2611h c2611h = (C2611h) obj;
        return this.f24316a == c2611h.f24316a && this.f24317b == c2611h.f24317b && this.f24318c == c2611h.f24318c && this.f24319d == c2611h.f24319d;
    }

    public final int hashCode() {
        EnumC2614k enumC2614k = this.f24316a;
        int iHashCode = (enumC2614k == null ? 0 : enumC2614k.hashCode()) * 31;
        EnumC2612i enumC2612i = this.f24317b;
        return Boolean.hashCode(this.f24319d) + F9.j.b((iHashCode + (enumC2612i != null ? enumC2612i.hashCode() : 0)) * 31, 31, this.f24318c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaTypeQualifiers(nullability=");
        sb2.append(this.f24316a);
        sb2.append(", mutability=");
        sb2.append(this.f24317b);
        sb2.append(", definitelyNotNull=");
        sb2.append(this.f24318c);
        sb2.append(", isNullabilityQualifierForWarning=");
        return I8.a.a(sb2, this.f24319d, ')');
    }

    public /* synthetic */ C2611h(EnumC2614k enumC2614k, boolean z10) {
        this(enumC2614k, null, z10, false);
    }
}
