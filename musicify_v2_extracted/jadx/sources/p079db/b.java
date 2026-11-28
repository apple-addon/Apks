package p079db;

import F9.i;
import F9.j;
import J3.C;
import J3.C1340h;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f56691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f56692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f56693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<a> f56694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f56695f;

    public b(String str, String str2, String str3, boolean z10, List<a> playlists, boolean z11) {
        l.g(playlists, "playlists");
        this.f56690a = str;
        this.f56691b = str2;
        this.f56692c = str3;
        this.f56693d = z10;
        this.f56694e = playlists;
        this.f56695f = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.c(this.f56690a, bVar.f56690a) && l.c(this.f56691b, bVar.f56691b) && l.c(this.f56692c, bVar.f56692c) && this.f56693d == bVar.f56693d && l.c(this.f56694e, bVar.f56694e) && this.f56695f == bVar.f56695f;
    }

    public final int hashCode() {
        int iA = C.a(this.f56690a.hashCode() * 31, 31, this.f56691b);
        String str = this.f56692c;
        return Boolean.hashCode(this.f56695f) + i.d(j.b((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.f56693d), 31, this.f56694e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EditProfileData(name=");
        sb2.append(this.f56690a);
        sb2.append(", handle=");
        sb2.append(this.f56691b);
        sb2.append(", imageUrl=");
        sb2.append(this.f56692c);
        sb2.append(", isPrivate=");
        sb2.append(this.f56693d);
        sb2.append(", playlists=");
        sb2.append(this.f56694e);
        sb2.append(", showOnProfile=");
        return C1340h.b(sb2, this.f56695f, ")");
    }
}
