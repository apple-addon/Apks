package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends p060ce.AbstractBinderC3215o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p146ge.C4993b f52896h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f52897i = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.Set f52898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f52899g;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "AppVisibilityProxy"
            r0.<init>(r2, r1)
            com.google.android.gms.internal.cast.F.f52896h = r0
            r0 = 1
            com.google.android.gms.internal.cast.F.f52897i = r0
            return
    }

    public F() {
            r1 = this;
            java.lang.String r0 = "com.google.android.gms.cast.framework.IAppVisibilityListener"
            r1.<init>(r0)
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.Set r0 = java.util.Collections.synchronizedSet(r0)
            r1.f52898f = r0
            int r0 = com.google.android.gms.internal.cast.F.f52897i
            r1.f52899g = r0
            return
    }
}
