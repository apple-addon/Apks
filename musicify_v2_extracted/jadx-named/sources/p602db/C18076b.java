package p602db;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1363i;
import p118F9.C1364j;
import p195J3.C2448C;
import p195J3.C2501h;

/* JADX INFO: renamed from: db.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18076b {

    /* JADX INFO: renamed from: a */
    public final String f58196a;

    /* JADX INFO: renamed from: b */
    public final String f58197b;

    /* JADX INFO: renamed from: c */
    public final String f58198c;

    /* JADX INFO: renamed from: d */
    public final boolean f58199d;

    /* JADX INFO: renamed from: e */
    public final List<C18075a> f58200e;

    /* JADX INFO: renamed from: f */
    public final boolean f58201f;

    public C18076b(String str, String str2, String str3, boolean z10, List<C18075a> playlists, boolean z11) {
        C19981l.m26525g(playlists, "playlists");
        this.f58196a = str;
        this.f58197b = str2;
        this.f58198c = str3;
        this.f58199d = z10;
        this.f58200e = playlists;
        this.f58201f = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18076b)) {
            return false;
        }
        C18076b c18076b = (C18076b) obj;
        return C19981l.m26521c(this.f58196a, c18076b.f58196a) && C19981l.m26521c(this.f58197b, c18076b.f58197b) && C19981l.m26521c(this.f58198c, c18076b.f58198c) && this.f58199d == c18076b.f58199d && C19981l.m26521c(this.f58200e, c18076b.f58200e) && this.f58201f == c18076b.f58201f;
    }

    public final int hashCode() {
        int iM3853a = C2448C.m3853a(this.f58196a.hashCode() * 31, 31, this.f58197b);
        String str = this.f58198c;
        return Boolean.hashCode(this.f58201f) + C1363i.m2293d(C1364j.m2296b((iM3853a + (str == null ? 0 : str.hashCode())) * 31, 31, this.f58199d), 31, this.f58200e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EditProfileData(name=");
        sb2.append(this.f58196a);
        sb2.append(", handle=");
        sb2.append(this.f58197b);
        sb2.append(", imageUrl=");
        sb2.append(this.f58198c);
        sb2.append(", isPrivate=");
        sb2.append(this.f58199d);
        sb2.append(", playlists=");
        sb2.append(this.f58200e);
        sb2.append(", showOnProfile=");
        return C2501h.m3991b(sb2, this.f58201f, ")");
    }
}
