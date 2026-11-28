package p550ab;

import com.apple.android.music.model.SocialProfileStatus;
import kotlin.jvm.internal.C19981l;
import p170I.C2084W;
import p195J3.C2448C;
import p195J3.C2501h;

/* JADX INFO: renamed from: ab.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C8469c {

    /* JADX INFO: renamed from: a */
    public final String f29354a;

    /* JADX INFO: renamed from: b */
    public final String f29355b;

    /* JADX INFO: renamed from: c */
    public final String f29356c;

    /* JADX INFO: renamed from: d */
    public final String f29357d;

    /* JADX INFO: renamed from: e */
    public final SocialProfileStatus f29358e;

    /* JADX INFO: renamed from: f */
    public final int f29359f;

    /* JADX INFO: renamed from: g */
    public final boolean f29360g;

    public C8469c(String str, String str2, String str3, String str4, SocialProfileStatus socialProfileStatus, int i10, boolean z10) {
        this.f29354a = str;
        this.f29355b = str2;
        this.f29356c = str3;
        this.f29357d = str4;
        this.f29358e = socialProfileStatus;
        this.f29359f = i10;
        this.f29360g = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8469c)) {
            return false;
        }
        C8469c c8469c = (C8469c) obj;
        return C19981l.m26521c(this.f29354a, c8469c.f29354a) && C19981l.m26521c(this.f29355b, c8469c.f29355b) && C19981l.m26521c(this.f29356c, c8469c.f29356c) && C19981l.m26521c(this.f29357d, c8469c.f29357d) && this.f29358e == c8469c.f29358e && this.f29359f == c8469c.f29359f && this.f29360g == c8469c.f29360g;
    }

    public final int hashCode() {
        int iM3853a = C2448C.m3853a(this.f29354a.hashCode() * 31, 31, this.f29355b);
        String str = this.f29356c;
        int iHashCode = (iM3853a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f29357d;
        return Boolean.hashCode(this.f29360g) + C2084W.m3470a(this.f29359f, (this.f29358e.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileHeaderData(id=");
        sb2.append(this.f29354a);
        sb2.append(", name=");
        sb2.append(this.f29355b);
        sb2.append(", handle=");
        sb2.append(this.f29356c);
        sb2.append(", imageUrl=");
        sb2.append(this.f29357d);
        sb2.append(", followState=");
        sb2.append(this.f29358e);
        sb2.append(", pendingFollowersCount=");
        sb2.append(this.f29359f);
        sb2.append(", isPrivate=");
        return C2501h.m3991b(sb2, this.f29360g, ")");
    }
}
