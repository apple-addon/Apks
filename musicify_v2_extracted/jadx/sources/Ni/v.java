package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v f13541d = new v(F.STRICT, 6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f13542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.j f13543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F f13544c;

    public v(F reportLevelBefore, p020ai.j jVar, F reportLevelAfter) {
        kotlin.jvm.internal.l.g(reportLevelBefore, "reportLevelBefore");
        kotlin.jvm.internal.l.g(reportLevelAfter, "reportLevelAfter");
        this.f13542a = reportLevelBefore;
        this.f13543b = jVar;
        this.f13544c = reportLevelAfter;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f13542a == vVar.f13542a && kotlin.jvm.internal.l.c(this.f13543b, vVar.f13543b) && this.f13544c == vVar.f13544c;
    }

    public final int hashCode() {
        int iHashCode = this.f13542a.hashCode() * 31;
        p020ai.j jVar = this.f13543b;
        return this.f13544c.hashCode() + ((iHashCode + (jVar == null ? 0 : jVar.f29109d)) * 31);
    }

    public final String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f13542a + ", sinceVersion=" + this.f13543b + ", reportLevelAfter=" + this.f13544c + ')';
    }

    public v(F f10, int i10) {
        this(f10, (i10 & 2) != 0 ? new p020ai.j(1, 0, 0) : null, f10);
    }
}
