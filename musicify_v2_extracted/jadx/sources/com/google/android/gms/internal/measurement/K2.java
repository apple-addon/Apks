package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f53469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f53470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f53472d;

    public K2(Uri uri, String str, String str2, boolean z10, boolean z11) {
        this.f53469a = uri;
        this.f53470b = str;
        this.f53471c = str2;
        this.f53472d = z10;
    }

    public final G2 a(long j10, String str) {
        Long lValueOf = Long.valueOf(j10);
        Object obj = C2.f53411g;
        return new G2(this, str, lValueOf);
    }

    public final J2 b(String str, boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        Object obj = C2.f53411g;
        return new J2(this, str, boolValueOf);
    }

    public final L2 c(String str, String str2) {
        Object obj = C2.f53411g;
        return new L2(this, str, str2);
    }
}
