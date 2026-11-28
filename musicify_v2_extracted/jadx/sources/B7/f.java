package B7;

import F9.j;
import J3.C;
import J3.C1340h;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f948e;

    public f(String str, String str2, boolean z10, boolean z11, boolean z12) {
        this.f944a = str;
        this.f945b = str2;
        this.f946c = z10;
        this.f947d = z11;
        this.f948e = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return l.c(this.f944a, fVar.f944a) && l.c(this.f945b, fVar.f945b) && this.f946c == fVar.f946c && this.f947d == fVar.f947d && this.f948e == fVar.f948e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f948e) + j.b(j.b(C.a(this.f944a.hashCode() * 31, 31, this.f945b), 31, this.f946c), 31, this.f947d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionMetadataUiState(title=");
        sb2.append(this.f944a);
        sb2.append(", subtitle=");
        sb2.append(this.f945b);
        sb2.append(", isFavorite=");
        sb2.append(this.f946c);
        sb2.append(", isExplicit=");
        sb2.append(this.f947d);
        sb2.append(", titleInImage=");
        return C1340h.b(sb2, this.f948e, ")");
    }
}
