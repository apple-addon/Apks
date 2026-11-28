package Q0;

import F9.h;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f15609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p372s1.b f15610d;

    public d(int i10, long j10, e eVar, p372s1.b bVar) {
        this.f15607a = i10;
        this.f15608b = j10;
        this.f15609c = eVar;
        this.f15610d = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f15607a == dVar.f15607a && this.f15608b == dVar.f15608b && this.f15609c == dVar.f15609c && l.c(this.f15610d, dVar.f15610d);
    }

    public final int hashCode() {
        int iHashCode = (this.f15609c.hashCode() + h.b(Integer.hashCode(this.f15607a) * 31, 31, this.f15608b)) * 31;
        p372s1.b bVar = this.f15610d;
        return iHashCode + (bVar == null ? 0 : bVar.hashCode());
    }

    public final String toString() {
        return "ContentCaptureEvent(id=" + this.f15607a + ", timestamp=" + this.f15608b + ", type=" + this.f15609c + ", structureCompat=" + this.f15610d + ')';
    }
}
