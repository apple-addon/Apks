package p602db;

import com.apple.android.music.model.SocialProfileStatus;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p195J3.C2448C;

/* JADX INFO: renamed from: db.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18081g {

    /* JADX INFO: renamed from: a */
    public final String f58221a;

    /* JADX INFO: renamed from: b */
    public final String f58222b;

    /* JADX INFO: renamed from: c */
    public final String f58223c;

    /* JADX INFO: renamed from: d */
    public final String f58224d;

    /* JADX INFO: renamed from: e */
    public final boolean f58225e;

    /* JADX INFO: renamed from: f */
    public final SocialProfileStatus f58226f;

    public C18081g(String str, String str2, String str3, String str4, boolean z10, SocialProfileStatus socialProfileStatus) {
        this.f58221a = str;
        this.f58222b = str2;
        this.f58223c = str3;
        this.f58224d = str4;
        this.f58225e = z10;
        this.f58226f = socialProfileStatus;
    }

    /* JADX INFO: renamed from: a */
    public static C18081g m24074a(C18081g c18081g, SocialProfileStatus socialProfileStatus) {
        String str = c18081g.f58221a;
        String str2 = c18081g.f58222b;
        String str3 = c18081g.f58223c;
        String str4 = c18081g.f58224d;
        boolean z10 = c18081g.f58225e;
        c18081g.getClass();
        return new C18081g(str, str2, str3, str4, z10, socialProfileStatus);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18081g)) {
            return false;
        }
        C18081g c18081g = (C18081g) obj;
        return C19981l.m26521c(this.f58221a, c18081g.f58221a) && C19981l.m26521c(this.f58222b, c18081g.f58222b) && C19981l.m26521c(this.f58223c, c18081g.f58223c) && C19981l.m26521c(this.f58224d, c18081g.f58224d) && this.f58225e == c18081g.f58225e && this.f58226f == c18081g.f58226f;
    }

    public final int hashCode() {
        int iM3853a = C2448C.m3853a(this.f58221a.hashCode() * 31, 31, this.f58222b);
        String str = this.f58223c;
        int iHashCode = (iM3853a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f58224d;
        int iM2296b = C1364j.m2296b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f58225e);
        SocialProfileStatus socialProfileStatus = this.f58226f;
        return iM2296b + (socialProfileStatus != null ? socialProfileStatus.hashCode() : 0);
    }

    public final String toString() {
        return "RoomPerson(id=" + this.f58221a + ", name=" + this.f58222b + ", handle=" + this.f58223c + ", imageUrl=" + this.f58224d + ", isPrivate=" + this.f58225e + ", followState=" + this.f58226f + ")";
    }
}
