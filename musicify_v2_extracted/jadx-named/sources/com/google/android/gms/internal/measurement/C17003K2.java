package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.K2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17003K2 {

    /* JADX INFO: renamed from: a */
    public final Uri f54910a;

    /* JADX INFO: renamed from: b */
    public final String f54911b;

    /* JADX INFO: renamed from: c */
    public final String f54912c;

    /* JADX INFO: renamed from: d */
    public final boolean f54913d;

    public C17003K2(Uri uri, String str, String str2, boolean z10, boolean z11) {
        this.f54910a = uri;
        this.f54911b = str;
        this.f54912c = str2;
        this.f54913d = z10;
    }

    /* JADX INFO: renamed from: a */
    public final C16975G2 m20884a(long j10, String str) {
        Long lValueOf = Long.valueOf(j10);
        Object obj = AbstractC16947C2.f54852g;
        return new C16975G2(this, str, lValueOf);
    }

    /* JADX INFO: renamed from: b */
    public final C16996J2 m20885b(String str, boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        Object obj = AbstractC16947C2.f54852g;
        return new C16996J2(this, str, boolValueOf);
    }

    /* JADX INFO: renamed from: c */
    public final C17010L2 m20886c(String str, String str2) {
        Object obj = AbstractC16947C2.f54852g;
        return new C17010L2(this, str, str2);
    }
}
