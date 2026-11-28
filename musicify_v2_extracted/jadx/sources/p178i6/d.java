package p178i6;

import kotlin.jvm.internal.l;
import p198j6.f;
import p198j6.h;
import p257m6.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f59575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f59576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.a f59577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p198j6.c f59578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f59579e;

    public d(h hVar, f fVar, c.a aVar, p198j6.c cVar, Boolean bool) {
        this.f59575a = hVar;
        this.f59576b = fVar;
        this.f59577c = aVar;
        this.f59578d = cVar;
        this.f59579e = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        dVar.getClass();
        return l.c(this.f59575a, dVar.f59575a) && this.f59576b == dVar.f59576b && l.c(this.f59577c, dVar.f59577c) && this.f59578d == dVar.f59578d && l.c(this.f59579e, dVar.f59579e);
    }

    public final int hashCode() {
        h hVar = this.f59575a;
        int iHashCode = (hVar != null ? hVar.hashCode() : 0) * 31;
        f fVar = this.f59576b;
        int iHashCode2 = (iHashCode + (fVar != null ? fVar.hashCode() : 0)) * 28629151;
        c.a aVar = this.f59577c;
        int iHashCode3 = (iHashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        p198j6.c cVar = this.f59578d;
        int iHashCode4 = (iHashCode3 + (cVar != null ? cVar.hashCode() : 0)) * 961;
        Boolean bool = this.f59579e;
        return (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 923521;
    }
}
