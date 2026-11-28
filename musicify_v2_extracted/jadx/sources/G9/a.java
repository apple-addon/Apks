package G9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f5145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f5146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f5147c;

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this((b) null, (f) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.l.c(this.f5145a, aVar.f5145a) && kotlin.jvm.internal.l.c(this.f5146b, aVar.f5146b) && kotlin.jvm.internal.l.c(this.f5147c, aVar.f5147c);
    }

    public final int hashCode() {
        b bVar = this.f5145a;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        f fVar = this.f5146b;
        int iHashCode2 = (iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31;
        e eVar = this.f5147c;
        return iHashCode2 + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        return "AnthemData(anthemError=" + this.f5145a + ", anthemSafetyMessage=" + this.f5146b + ", anthemRevisionData=" + this.f5147c + ")";
    }

    public /* synthetic */ a(b bVar, f fVar, int i10) {
        this((i10 & 1) != 0 ? null : bVar, (i10 & 2) != 0 ? null : fVar, (e) null);
    }

    public a(b bVar, f fVar, e eVar) {
        this.f5145a = bVar;
        this.f5146b = fVar;
        this.f5147c = eVar;
    }
}
