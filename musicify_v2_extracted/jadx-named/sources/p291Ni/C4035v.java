package p291Ni;

import ai.C8533j;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Ni.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4035v {

    /* JADX INFO: renamed from: d */
    public static final C4035v f13715d = new C4035v(EnumC4007F.STRICT, 6);

    /* JADX INFO: renamed from: a */
    public final EnumC4007F f13716a;

    /* JADX INFO: renamed from: b */
    public final C8533j f13717b;

    /* JADX INFO: renamed from: c */
    public final EnumC4007F f13718c;

    public C4035v(EnumC4007F reportLevelBefore, C8533j c8533j, EnumC4007F reportLevelAfter) {
        C19981l.m26525g(reportLevelBefore, "reportLevelBefore");
        C19981l.m26525g(reportLevelAfter, "reportLevelAfter");
        this.f13716a = reportLevelBefore;
        this.f13717b = c8533j;
        this.f13718c = reportLevelAfter;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4035v)) {
            return false;
        }
        C4035v c4035v = (C4035v) obj;
        return this.f13716a == c4035v.f13716a && C19981l.m26521c(this.f13717b, c4035v.f13717b) && this.f13718c == c4035v.f13718c;
    }

    public final int hashCode() {
        int iHashCode = this.f13716a.hashCode() * 31;
        C8533j c8533j = this.f13717b;
        return this.f13718c.hashCode() + ((iHashCode + (c8533j == null ? 0 : c8533j.f29523d)) * 31);
    }

    public final String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f13716a + ", sinceVersion=" + this.f13717b + ", reportLevelAfter=" + this.f13718c + ')';
    }

    public C4035v(EnumC4007F enumC4007F, int i10) {
        this(enumC4007F, (i10 & 2) != 0 ? new C8533j(1, 0, 0) : null, enumC4007F);
    }
}
