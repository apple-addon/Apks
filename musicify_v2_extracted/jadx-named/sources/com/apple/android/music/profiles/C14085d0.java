package com.apple.android.music.profiles;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p195J3.C2501h;

/* JADX INFO: renamed from: com.apple.android.music.profiles.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14085d0 {

    /* JADX INFO: renamed from: a */
    public final String f49000a;

    /* JADX INFO: renamed from: b */
    public final String f49001b;

    /* JADX INFO: renamed from: c */
    public final String f49002c;

    /* JADX INFO: renamed from: d */
    public final String f49003d;

    /* JADX INFO: renamed from: e */
    public final String f49004e;

    /* JADX INFO: renamed from: f */
    public final boolean f49005f;

    /* JADX INFO: renamed from: g */
    public final String f49006g;

    /* JADX INFO: renamed from: h */
    public final boolean f49007h;

    public C14085d0(String str, String str2, String str3, String str4, String str5, boolean z10, String str6, boolean z11) {
        this.f49000a = str;
        this.f49001b = str2;
        this.f49002c = str3;
        this.f49003d = str4;
        this.f49004e = str5;
        this.f49005f = z10;
        this.f49006g = str6;
        this.f49007h = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14085d0)) {
            return false;
        }
        C14085d0 c14085d0 = (C14085d0) obj;
        return C19981l.m26521c(this.f49000a, c14085d0.f49000a) && C19981l.m26521c(this.f49001b, c14085d0.f49001b) && C19981l.m26521c(this.f49002c, c14085d0.f49002c) && C19981l.m26521c(this.f49003d, c14085d0.f49003d) && C19981l.m26521c(this.f49004e, c14085d0.f49004e) && this.f49005f == c14085d0.f49005f && C19981l.m26521c(this.f49006g, c14085d0.f49006g) && this.f49007h == c14085d0.f49007h;
    }

    public final int hashCode() {
        String str = this.f49000a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f49001b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 961;
        String str3 = this.f49002c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f49003d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f49004e;
        int iM2296b = C1364j.m2296b((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 961, this.f49005f);
        String str6 = this.f49006g;
        return Boolean.hashCode(this.f49007h) + ((iM2296b + (str6 != null ? str6.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileHeaderData(id=");
        sb2.append(this.f49000a);
        sb2.append(", title=");
        sb2.append(this.f49001b);
        sb2.append(", subtitle=null, description=");
        sb2.append(this.f49002c);
        sb2.append(", imageUrl=");
        sb2.append(this.f49003d);
        sb2.append(", artworkBGColor=");
        sb2.append(this.f49004e);
        sb2.append(", hasUberHeader=");
        sb2.append(this.f49005f);
        sb2.append(", motionVideoUrl=null, brandLogoUrl=");
        sb2.append(this.f49006g);
        sb2.append(", isHeroImageDark=");
        return C2501h.m3991b(sb2, this.f49007h, ")");
    }
}
