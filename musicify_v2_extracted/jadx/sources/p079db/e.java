package p079db;

import F9.j;
import J3.C1340h;
import com.apple.android.music.model.SocialProfileStatus;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SocialProfileStatus f56710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f56711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f56712c;

    public e(SocialProfileStatus socialProfileStatus, boolean z10, boolean z11) {
        this.f56710a = socialProfileStatus;
        this.f56711b = z10;
        this.f56712c = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f56710a == eVar.f56710a && this.f56711b == eVar.f56711b && this.f56712c == eVar.f56712c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f56712c) + j.b(this.f56710a.hashCode() * 31, 31, this.f56711b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileMetricsData(followState=");
        sb2.append(this.f56710a);
        sb2.append(", isVerified=");
        sb2.append(this.f56711b);
        sb2.append(", isPrivate=");
        return C1340h.b(sb2, this.f56712c, ")");
    }
}
