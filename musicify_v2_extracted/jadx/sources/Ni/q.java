package Ni;

import Vi.C2615l;
import Vi.EnumC2614k;
import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2615l f13525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Collection<EnumC1676b> f13526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13527c;

    /* JADX WARN: Multi-variable type inference failed */
    public q(C2615l c2615l, Collection<? extends EnumC1676b> qualifierApplicabilityTypes, boolean z10) {
        kotlin.jvm.internal.l.g(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f13525a = c2615l;
        this.f13526b = qualifierApplicabilityTypes;
        this.f13527c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.l.c(this.f13525a, qVar.f13525a) && kotlin.jvm.internal.l.c(this.f13526b, qVar.f13526b) && this.f13527c == qVar.f13527c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f13527c) + ((this.f13526b.hashCode() + (this.f13525a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaDefaultQualifiers(nullabilityQualifier=");
        sb2.append(this.f13525a);
        sb2.append(", qualifierApplicabilityTypes=");
        sb2.append(this.f13526b);
        sb2.append(", definitelyNotNull=");
        return I8.a.a(sb2, this.f13527c, ')');
    }

    public q(C2615l c2615l, Collection collection) {
        this(c2615l, collection, c2615l.f24321a == EnumC2614k.NOT_NULL);
    }
}
