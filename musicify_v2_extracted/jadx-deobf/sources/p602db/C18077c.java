package p602db;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p195J3.C2448C;
import p195J3.C2501h;

/* JADX INFO: renamed from: db.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18077c {

    /* JADX INFO: renamed from: a */
    public final String f58202a;

    /* JADX INFO: renamed from: b */
    public final String f58203b;

    /* JADX INFO: renamed from: c */
    public final boolean f58204c;

    /* JADX INFO: renamed from: d */
    public final Object f58205d;

    /* JADX INFO: renamed from: e */
    public final boolean f58206e;

    /* JADX INFO: renamed from: f */
    public final String f58207f;

    /* JADX INFO: renamed from: g */
    public final String f58208g;

    /* JADX INFO: renamed from: h */
    public final boolean f58209h;

    /* JADX INFO: renamed from: i */
    public final boolean f58210i;

    /* JADX INFO: renamed from: j */
    public final boolean f58211j;

    public C18077c(String name, String handle, boolean z10, List<String> list, boolean z11, String str, String str2, boolean z12, boolean z13, boolean z14) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(handle, "handle");
        this.f58202a = name;
        this.f58203b = handle;
        this.f58204c = z10;
        this.f58205d = list;
        this.f58206e = z11;
        this.f58207f = str;
        this.f58208g = str2;
        this.f58209h = z12;
        this.f58210i = z13;
        this.f58211j = z14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18077c)) {
            return false;
        }
        C18077c c18077c = (C18077c) obj;
        return C19981l.m26521c(this.f58202a, c18077c.f58202a) && C19981l.m26521c(this.f58203b, c18077c.f58203b) && this.f58204c == c18077c.f58204c && this.f58205d.equals(c18077c.f58205d) && this.f58206e == c18077c.f58206e && this.f58207f.equals(c18077c.f58207f) && this.f58208g.equals(c18077c.f58208g) && this.f58209h == c18077c.f58209h && this.f58210i == c18077c.f58210i && this.f58211j == c18077c.f58211j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f58211j) + C1364j.m2296b(C1364j.m2296b(C2448C.m3853a(C2448C.m3853a(C1364j.m2296b((this.f58205d.hashCode() + C1364j.m2296b(C2448C.m3853a(this.f58202a.hashCode() * 31, 31, this.f58203b), 31, this.f58204c)) * 31, 31, this.f58206e), 31, this.f58207f), 31, this.f58208g), 31, this.f58209h), 31, this.f58210i);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EditProfileSaveRequest(name=");
        sb2.append(this.f58202a);
        sb2.append(", handle=");
        sb2.append(this.f58203b);
        sb2.append(", isPrivate=");
        sb2.append(this.f58204c);
        sb2.append(", orderedSharedPlaylistIds=");
        sb2.append(this.f58205d);
        sb2.append(", showOnProfile=");
        sb2.append(this.f58206e);
        sb2.append(", originalName=");
        sb2.append(this.f58207f);
        sb2.append(", originalHandle=");
        sb2.append(this.f58208g);
        sb2.append(", privacyChanged=");
        sb2.append(this.f58209h);
        sb2.append(", playlistsChanged=");
        sb2.append(this.f58210i);
        sb2.append(", showOnProfileChanged=");
        return C2501h.m3991b(sb2, this.f58211j, ")");
    }
}
