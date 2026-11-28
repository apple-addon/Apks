package p079db;

import F9.j;
import J3.C;
import com.apple.android.music.model.SocialProfileStatus;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f56716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f56717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f56718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f56719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SocialProfileStatus f56720f;

    public g(String str, String str2, String str3, String str4, boolean z10, SocialProfileStatus socialProfileStatus) {
        this.f56715a = str;
        this.f56716b = str2;
        this.f56717c = str3;
        this.f56718d = str4;
        this.f56719e = z10;
        this.f56720f = socialProfileStatus;
    }

    public static g a(g gVar, SocialProfileStatus socialProfileStatus) {
        String str = gVar.f56715a;
        String str2 = gVar.f56716b;
        String str3 = gVar.f56717c;
        String str4 = gVar.f56718d;
        boolean z10 = gVar.f56719e;
        gVar.getClass();
        return new g(str, str2, str3, str4, z10, socialProfileStatus);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return l.c(this.f56715a, gVar.f56715a) && l.c(this.f56716b, gVar.f56716b) && l.c(this.f56717c, gVar.f56717c) && l.c(this.f56718d, gVar.f56718d) && this.f56719e == gVar.f56719e && this.f56720f == gVar.f56720f;
    }

    public final int hashCode() {
        int iA = C.a(this.f56715a.hashCode() * 31, 31, this.f56716b);
        String str = this.f56717c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f56718d;
        int iB = j.b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f56719e);
        SocialProfileStatus socialProfileStatus = this.f56720f;
        return iB + (socialProfileStatus != null ? socialProfileStatus.hashCode() : 0);
    }

    public final String toString() {
        return "RoomPerson(id=" + this.f56715a + ", name=" + this.f56716b + ", handle=" + this.f56717c + ", imageUrl=" + this.f56718d + ", isPrivate=" + this.f56719e + ", followState=" + this.f56720f + ")";
    }
}
