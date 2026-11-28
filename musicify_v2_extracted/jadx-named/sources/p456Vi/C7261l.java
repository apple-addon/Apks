package p456Vi;

import kotlin.jvm.internal.C19981l;
import p179I8.C2316a;

/* JADX INFO: renamed from: Vi.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7261l {

    /* JADX INFO: renamed from: a */
    public final EnumC7260k f24640a;

    /* JADX INFO: renamed from: b */
    public final boolean f24641b;

    public C7261l(EnumC7260k qualifier, boolean z10) {
        C19981l.m26525g(qualifier, "qualifier");
        this.f24640a = qualifier;
        this.f24641b = z10;
    }

    /* JADX INFO: renamed from: a */
    public static C7261l m9726a(C7261l c7261l, EnumC7260k qualifier, boolean z10, int i10) {
        if ((i10 & 1) != 0) {
            qualifier = c7261l.f24640a;
        }
        if ((i10 & 2) != 0) {
            z10 = c7261l.f24641b;
        }
        c7261l.getClass();
        C19981l.m26525g(qualifier, "qualifier");
        return new C7261l(qualifier, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7261l)) {
            return false;
        }
        C7261l c7261l = (C7261l) obj;
        return this.f24640a == c7261l.f24640a && this.f24641b == c7261l.f24641b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f24641b) + (this.f24640a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NullabilityQualifierWithMigrationStatus(qualifier=");
        sb2.append(this.f24640a);
        sb2.append(", isForWarningOnly=");
        return C2316a.m3648a(sb2, this.f24641b, ')');
    }
}
