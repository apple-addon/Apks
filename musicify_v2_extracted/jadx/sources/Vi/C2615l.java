package Vi;

/* JADX INFO: renamed from: Vi.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2615l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC2614k f24321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24322b;

    public C2615l(EnumC2614k qualifier, boolean z10) {
        kotlin.jvm.internal.l.g(qualifier, "qualifier");
        this.f24321a = qualifier;
        this.f24322b = z10;
    }

    public static C2615l a(C2615l c2615l, EnumC2614k qualifier, boolean z10, int i10) {
        if ((i10 & 1) != 0) {
            qualifier = c2615l.f24321a;
        }
        if ((i10 & 2) != 0) {
            z10 = c2615l.f24322b;
        }
        c2615l.getClass();
        kotlin.jvm.internal.l.g(qualifier, "qualifier");
        return new C2615l(qualifier, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2615l)) {
            return false;
        }
        C2615l c2615l = (C2615l) obj;
        return this.f24321a == c2615l.f24321a && this.f24322b == c2615l.f24322b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f24322b) + (this.f24321a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NullabilityQualifierWithMigrationStatus(qualifier=");
        sb2.append(this.f24321a);
        sb2.append(", isForWarningOnly=");
        return I8.a.a(sb2, this.f24322b, ')');
    }
}
