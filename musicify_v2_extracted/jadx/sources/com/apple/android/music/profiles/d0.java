package com.apple.android.music.profiles;

import J3.C1340h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f47715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f47716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f47717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f47718g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f47719h;

    public d0(String str, String str2, String str3, String str4, String str5, boolean z10, String str6, boolean z11) {
        this.f47712a = str;
        this.f47713b = str2;
        this.f47714c = str3;
        this.f47715d = str4;
        this.f47716e = str5;
        this.f47717f = z10;
        this.f47718g = str6;
        this.f47719h = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return kotlin.jvm.internal.l.c(this.f47712a, d0Var.f47712a) && kotlin.jvm.internal.l.c(this.f47713b, d0Var.f47713b) && kotlin.jvm.internal.l.c(this.f47714c, d0Var.f47714c) && kotlin.jvm.internal.l.c(this.f47715d, d0Var.f47715d) && kotlin.jvm.internal.l.c(this.f47716e, d0Var.f47716e) && this.f47717f == d0Var.f47717f && kotlin.jvm.internal.l.c(this.f47718g, d0Var.f47718g) && this.f47719h == d0Var.f47719h;
    }

    public final int hashCode() {
        String str = this.f47712a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f47713b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 961;
        String str3 = this.f47714c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f47715d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f47716e;
        int iB = F9.j.b((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 961, this.f47717f);
        String str6 = this.f47718g;
        return Boolean.hashCode(this.f47719h) + ((iB + (str6 != null ? str6.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileHeaderData(id=");
        sb2.append(this.f47712a);
        sb2.append(", title=");
        sb2.append(this.f47713b);
        sb2.append(", subtitle=null, description=");
        sb2.append(this.f47714c);
        sb2.append(", imageUrl=");
        sb2.append(this.f47715d);
        sb2.append(", artworkBGColor=");
        sb2.append(this.f47716e);
        sb2.append(", hasUberHeader=");
        sb2.append(this.f47717f);
        sb2.append(", motionVideoUrl=null, brandLogoUrl=");
        sb2.append(this.f47718g);
        sb2.append(", isHeroImageDark=");
        return C1340h.b(sb2, this.f47719h, ")");
    }
}
