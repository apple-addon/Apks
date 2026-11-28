package com.google.firebase.crashlytics.ndk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements java.io.FilenameFilter {
    @Override // java.io.FilenameFilter
    public final boolean accept(java.io.File r1, java.lang.String r2) {
            r0 = this;
            boolean r0 = com.google.firebase.crashlytics.ndk.JniNativeApi.f55555b
            java.lang.String r0 = r2.toLowerCase()
            java.lang.String r1 = ".apk"
            boolean r0 = r0.endsWith(r1)
            return r0
    }
}
