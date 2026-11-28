package p013ab;

import I.W;
import J3.C;
import J3.C1340h;
import com.apple.android.music.model.SocialProfileStatus;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SocialProfileStatus f28947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f28949g;

    public c(String str, String str2, String str3, String str4, SocialProfileStatus socialProfileStatus, int i10, boolean z10) {
        this.f28943a = str;
        this.f28944b = str2;
        this.f28945c = str3;
        this.f28946d = str4;
        this.f28947e = socialProfileStatus;
        this.f28948f = i10;
        this.f28949g = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return l.c(this.f28943a, cVar.f28943a) && l.c(this.f28944b, cVar.f28944b) && l.c(this.f28945c, cVar.f28945c) && l.c(this.f28946d, cVar.f28946d) && this.f28947e == cVar.f28947e && this.f28948f == cVar.f28948f && this.f28949g == cVar.f28949g;
    }

    public final int hashCode() {
        int iA = C.a(this.f28943a.hashCode() * 31, 31, this.f28944b);
        String str = this.f28945c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f28946d;
        return Boolean.hashCode(this.f28949g) + W.a(this.f28948f, (this.f28947e.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileHeaderData(id=");
        sb2.append(this.f28943a);
        sb2.append(", name=");
        sb2.append(this.f28944b);
        sb2.append(", handle=");
        sb2.append(this.f28945c);
        sb2.append(", imageUrl=");
        sb2.append(this.f28946d);
        sb2.append(", followState=");
        sb2.append(this.f28947e);
        sb2.append(", pendingFollowersCount=");
        sb2.append(this.f28948f);
        sb2.append(", isPrivate=");
        return C1340h.b(sb2, this.f28949g, ")");
    }
}
