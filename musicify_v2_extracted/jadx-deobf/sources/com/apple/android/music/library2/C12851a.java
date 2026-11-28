package com.apple.android.music.library2;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: com.apple.android.music.library2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12851a {

    /* JADX INFO: renamed from: a */
    public final String f45463a;

    /* JADX INFO: renamed from: b */
    public final Float f45464b;

    /* JADX INFO: renamed from: c */
    public final String f45465c;

    public C12851a(String str, Float f10, String str2) {
        this.f45463a = str;
        this.f45464b = f10;
        this.f45465c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12851a)) {
            return false;
        }
        C12851a c12851a = (C12851a) obj;
        return C19981l.m26521c(this.f45463a, c12851a.f45463a) && C19981l.m26521c(this.f45464b, c12851a.f45464b) && C19981l.m26521c(this.f45465c, c12851a.f45465c);
    }

    public final int hashCode() {
        int iHashCode = this.f45463a.hashCode() * 31;
        Float f10 = this.f45464b;
        int iHashCode2 = (iHashCode + (f10 == null ? 0 : f10.hashCode())) * 31;
        String str = this.f45465c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BannerProgress(statusMessage=");
        sb2.append(this.f45463a);
        sb2.append(", progress=");
        sb2.append(this.f45464b);
        sb2.append(", errorButtonMessage=");
        return C2446B.m3847a(sb2, this.f45465c, ")");
    }
}
