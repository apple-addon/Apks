package p602db;

import com.apple.android.music.model.SocialProfileStatus;
import p118F9.C1364j;
import p195J3.C2501h;

/* JADX INFO: renamed from: db.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18079e {

    /* JADX INFO: renamed from: a */
    public final SocialProfileStatus f58216a;

    /* JADX INFO: renamed from: b */
    public final boolean f58217b;

    /* JADX INFO: renamed from: c */
    public final boolean f58218c;

    public C18079e(SocialProfileStatus socialProfileStatus, boolean z10, boolean z11) {
        this.f58216a = socialProfileStatus;
        this.f58217b = z10;
        this.f58218c = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18079e)) {
            return false;
        }
        C18079e c18079e = (C18079e) obj;
        return this.f58216a == c18079e.f58216a && this.f58217b == c18079e.f58217b && this.f58218c == c18079e.f58218c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f58218c) + C1364j.m2296b(this.f58216a.hashCode() * 31, 31, this.f58217b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileMetricsData(followState=");
        sb2.append(this.f58216a);
        sb2.append(", isVerified=");
        sb2.append(this.f58217b);
        sb2.append(", isPrivate=");
        return C2501h.m3991b(sb2, this.f58218c, ")");
    }
}
