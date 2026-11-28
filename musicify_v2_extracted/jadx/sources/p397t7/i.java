package p397t7;

import F9.g;
import F9.j;
import G4.A;
import O1.f;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f76156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f76157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a<Unit> f76158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a<Unit> f76159e;

    public i() {
        throw null;
    }

    public i(String str, float f10, boolean z10, a onRevealed, a onGaveUp) {
        l.g(onRevealed, "onRevealed");
        l.g(onGaveUp, "onGaveUp");
        this.f76155a = str;
        this.f76156b = f10;
        this.f76157c = z10;
        this.f76158d = onRevealed;
        this.f76159e = onGaveUp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return l.c(this.f76155a, iVar.f76155a) && f.e(this.f76156b, iVar.f76156b) && this.f76157c == iVar.f76157c && l.c(this.f76158d, iVar.f76158d) && l.c(this.f76159e, iVar.f76159e);
    }

    public final int hashCode() {
        return this.f76159e.hashCode() + ((this.f76158d.hashCode() + j.b(g.b(this.f76156b, this.f76155a.hashCode() * 31, 31), 31, this.f76157c)) * 31);
    }

    public final String toString() {
        String strG = f.g(this.f76156b);
        StringBuilder sb2 = new StringBuilder("RowRevealRequest(rowKey=");
        A.c(sb2, this.f76155a, ", scrollOffset=", strG, ", isPageSettled=");
        sb2.append(this.f76157c);
        sb2.append(", onRevealed=");
        sb2.append(this.f76158d);
        sb2.append(", onGaveUp=");
        sb2.append(this.f76159e);
        sb2.append(")");
        return sb2.toString();
    }
}
