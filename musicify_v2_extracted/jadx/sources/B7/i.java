package B7;

import F9.j;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D7.d f962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f964f;

    public i() {
        this(0);
    }

    public static i a(i iVar, g gVar, h hVar, h hVar2, D7.d dVar, boolean z10, boolean z11, int i10) {
        if ((i10 & 1) != 0) {
            gVar = iVar.f959a;
        }
        g downloadState = gVar;
        if ((i10 & 2) != 0) {
            hVar = iVar.f960b;
        }
        h libraryState = hVar;
        if ((i10 & 4) != 0) {
            hVar2 = iVar.f961c;
        }
        h hVar3 = hVar2;
        if ((i10 & 8) != 0) {
            dVar = iVar.f962d;
        }
        D7.d dVar2 = dVar;
        if ((i10 & 16) != 0) {
            z10 = iVar.f963e;
        }
        boolean z12 = z10;
        if ((i10 & 32) != 0) {
            z11 = iVar.f964f;
        }
        iVar.getClass();
        l.g(downloadState, "downloadState");
        l.g(libraryState, "libraryState");
        return new i(downloadState, libraryState, hVar3, dVar2, z12, z11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return l.c(this.f959a, iVar.f959a) && l.c(this.f960b, iVar.f960b) && l.c(this.f961c, iVar.f961c) && l.c(this.f962d, iVar.f962d) && this.f963e == iVar.f963e && this.f964f == iVar.f964f;
    }

    public final int hashCode() {
        int iHashCode = (this.f960b.hashCode() + (this.f959a.hashCode() * 31)) * 31;
        h hVar = this.f961c;
        int iHashCode2 = (iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31;
        D7.d dVar = this.f962d;
        return Boolean.hashCode(this.f964f) + j.b((iHashCode2 + (dVar != null ? dVar.hashCode() : 0)) * 31, 31, this.f963e);
    }

    public final String toString() {
        return "ContainerState(downloadState=" + this.f959a + ", libraryState=" + this.f960b + ", optimisticLibraryState=" + this.f961c + ", pendingAction=" + this.f962d + ", isFavorite=" + this.f963e + ", pendingLibraryAddFloor=" + this.f964f + ")";
    }

    public i(g downloadState, h libraryState, h hVar, D7.d dVar, boolean z10, boolean z11) {
        l.g(downloadState, "downloadState");
        l.g(libraryState, "libraryState");
        this.f959a = downloadState;
        this.f960b = libraryState;
        this.f961c = hVar;
        this.f962d = dVar;
        this.f963e = z10;
        this.f964f = z11;
    }

    public /* synthetic */ i(int i10) {
        this(g.e.f953a, h.e.f958a, null, null, false, false);
    }
}
