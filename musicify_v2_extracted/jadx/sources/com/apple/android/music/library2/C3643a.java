package com.apple.android.music.library2;

/* JADX INFO: renamed from: com.apple.android.music.library2.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3643a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Float f44235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44236c;

    public C3643a(String str, Float f10, String str2) {
        this.f44234a = str;
        this.f44235b = f10;
        this.f44236c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3643a)) {
            return false;
        }
        C3643a c3643a = (C3643a) obj;
        return kotlin.jvm.internal.l.c(this.f44234a, c3643a.f44234a) && kotlin.jvm.internal.l.c(this.f44235b, c3643a.f44235b) && kotlin.jvm.internal.l.c(this.f44236c, c3643a.f44236c);
    }

    public final int hashCode() {
        int iHashCode = this.f44234a.hashCode() * 31;
        Float f10 = this.f44235b;
        int iHashCode2 = (iHashCode + (f10 == null ? 0 : f10.hashCode())) * 31;
        String str = this.f44236c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BannerProgress(statusMessage=");
        sb2.append(this.f44234a);
        sb2.append(", progress=");
        sb2.append(this.f44235b);
        sb2.append(", errorButtonMessage=");
        return J3.B.a(sb2, this.f44236c, ")");
    }
}
