package p079db;

import F9.j;
import J3.C;
import J3.C1340h;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f56697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f56698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f56699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f56700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f56701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f56702g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f56703h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f56704i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f56705j;

    public c(String name, String handle, boolean z10, List<String> list, boolean z11, String str, String str2, boolean z12, boolean z13, boolean z14) {
        l.g(name, "name");
        l.g(handle, "handle");
        this.f56696a = name;
        this.f56697b = handle;
        this.f56698c = z10;
        this.f56699d = list;
        this.f56700e = z11;
        this.f56701f = str;
        this.f56702g = str2;
        this.f56703h = z12;
        this.f56704i = z13;
        this.f56705j = z14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return l.c(this.f56696a, cVar.f56696a) && l.c(this.f56697b, cVar.f56697b) && this.f56698c == cVar.f56698c && this.f56699d.equals(cVar.f56699d) && this.f56700e == cVar.f56700e && this.f56701f.equals(cVar.f56701f) && this.f56702g.equals(cVar.f56702g) && this.f56703h == cVar.f56703h && this.f56704i == cVar.f56704i && this.f56705j == cVar.f56705j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f56705j) + j.b(j.b(C.a(C.a(j.b((this.f56699d.hashCode() + j.b(C.a(this.f56696a.hashCode() * 31, 31, this.f56697b), 31, this.f56698c)) * 31, 31, this.f56700e), 31, this.f56701f), 31, this.f56702g), 31, this.f56703h), 31, this.f56704i);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EditProfileSaveRequest(name=");
        sb2.append(this.f56696a);
        sb2.append(", handle=");
        sb2.append(this.f56697b);
        sb2.append(", isPrivate=");
        sb2.append(this.f56698c);
        sb2.append(", orderedSharedPlaylistIds=");
        sb2.append(this.f56699d);
        sb2.append(", showOnProfile=");
        sb2.append(this.f56700e);
        sb2.append(", originalName=");
        sb2.append(this.f56701f);
        sb2.append(", originalHandle=");
        sb2.append(this.f56702g);
        sb2.append(", privacyChanged=");
        sb2.append(this.f56703h);
        sb2.append(", playlistsChanged=");
        sb2.append(this.f56704i);
        sb2.append(", showOnProfileChanged=");
        return C1340h.b(sb2, this.f56705j, ")");
    }
}
