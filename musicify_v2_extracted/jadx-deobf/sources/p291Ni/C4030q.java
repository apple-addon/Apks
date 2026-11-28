package p291Ni;

import java.util.Collection;
import kotlin.jvm.internal.C19981l;
import p179I8.C2316a;
import p456Vi.C7261l;
import p456Vi.EnumC7260k;

/* JADX INFO: renamed from: Ni.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4030q {

    /* JADX INFO: renamed from: a */
    public final C7261l f13699a;

    /* JADX INFO: renamed from: b */
    public final Collection<EnumC4015b> f13700b;

    /* JADX INFO: renamed from: c */
    public final boolean f13701c;

    /* JADX WARN: Multi-variable type inference failed */
    public C4030q(C7261l c7261l, Collection<? extends EnumC4015b> qualifierApplicabilityTypes, boolean z10) {
        C19981l.m26525g(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f13699a = c7261l;
        this.f13700b = qualifierApplicabilityTypes;
        this.f13701c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4030q)) {
            return false;
        }
        C4030q c4030q = (C4030q) obj;
        return C19981l.m26521c(this.f13699a, c4030q.f13699a) && C19981l.m26521c(this.f13700b, c4030q.f13700b) && this.f13701c == c4030q.f13701c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f13701c) + ((this.f13700b.hashCode() + (this.f13699a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaDefaultQualifiers(nullabilityQualifier=");
        sb2.append(this.f13699a);
        sb2.append(", qualifierApplicabilityTypes=");
        sb2.append(this.f13700b);
        sb2.append(", definitelyNotNull=");
        return C2316a.m3648a(sb2, this.f13701c, ')');
    }

    public C4030q(C7261l c7261l, Collection collection) {
        this(c7261l, collection, c7261l.f24640a == EnumC7260k.NOT_NULL);
    }
}
