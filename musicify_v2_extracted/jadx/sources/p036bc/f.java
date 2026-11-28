package p036bc;

import kotlin.jvm.internal.l;
import p003a0.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f35676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f35677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f35678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f35679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f35680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f35681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f35682g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f35683h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f35684i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f35685j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f35686k;

    public f(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, g gVar6, g gVar7, g gVar8, g gVar9, g gVar10, g gVar11) {
        this.f35676a = gVar;
        this.f35677b = gVar2;
        this.f35678c = gVar3;
        this.f35679d = gVar4;
        this.f35680e = gVar5;
        this.f35681f = gVar6;
        this.f35682g = gVar7;
        this.f35683h = gVar8;
        this.f35684i = gVar9;
        this.f35685j = gVar10;
        this.f35686k = gVar11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return l.c(this.f35676a, fVar.f35676a) && l.c(this.f35677b, fVar.f35677b) && l.c(this.f35678c, fVar.f35678c) && l.c(this.f35679d, fVar.f35679d) && l.c(this.f35680e, fVar.f35680e) && l.c(this.f35681f, fVar.f35681f) && l.c(this.f35682g, fVar.f35682g) && l.c(this.f35683h, fVar.f35683h) && l.c(this.f35684i, fVar.f35684i) && l.c(this.f35685j, fVar.f35685j) && l.c(this.f35686k, fVar.f35686k);
    }

    public final int hashCode() {
        return this.f35686k.hashCode() + ((this.f35685j.hashCode() + ((this.f35684i.hashCode() + ((this.f35683h.hashCode() + ((this.f35682g.hashCode() + ((this.f35681f.hashCode() + ((this.f35680e.hashCode() + ((this.f35679d.hashCode() + ((this.f35678c.hashCode() + ((this.f35677b.hashCode() + (this.f35676a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AppleShapes(systemDialog=" + this.f35676a + ", formSheetDialog=" + this.f35677b + ", systemBottomSheet=" + this.f35678c + ", searchBar=" + this.f35679d + ", cornerShapeRadiusXS=" + this.f35680e + ", cornerShapeRadiusS=" + this.f35681f + ", cornerShapeRadiusM=" + this.f35682g + ", cornerShapeRadiusL=" + this.f35683h + ", cornerShapeRadiusXL=" + this.f35684i + ", cornerShapeRadiusXXL=" + this.f35685j + ", cornerShapePill=" + this.f35686k + ")";
    }
}
