package p013ab;

import J3.B;
import J3.C;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28942d;

    public b(String str, String str2, String str3, String str4) {
        this.f28939a = str;
        this.f28940b = str2;
        this.f28941c = str3;
        this.f28942d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.c(this.f28939a, bVar.f28939a) && l.c(this.f28940b, bVar.f28940b) && l.c(this.f28941c, bVar.f28941c) && l.c(this.f28942d, bVar.f28942d);
    }

    public final int hashCode() {
        int iA = C.a(this.f28939a.hashCode() * 31, 31, this.f28940b);
        String str = this.f28941c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f28942d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlaylistItem(id=");
        sb2.append(this.f28939a);
        sb2.append(", title=");
        sb2.append(this.f28940b);
        sb2.append(", subtitle=");
        sb2.append(this.f28941c);
        sb2.append(", imageUrl=");
        return B.a(sb2, this.f28942d, ")");
    }
}
