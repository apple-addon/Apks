package com.apple.android.medialibrary.results;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.medialibrary.results.SVMediaError f37816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f37817b;

    public c() {
            r0 = this;
            r0.<init>()
            return
    }

    public c(com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult.ChangeRequestResult r3) {
            r2 = this;
            r2.<init>()
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r1 = r3.getMediaError()
            r0.<init>(r1)
            r2.f37816a = r0
            long r0 = r3.getCloudCommandID()
            r2.f37817b = r0
            return
    }

    public c(com.apple.android.medialibrary.results.SVMediaError r3) {
            r2 = this;
            r2.<init>()
            r0 = -1
            r2.f37817b = r0
            r2.f37816a = r3
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Pid "
            r0.<init>(r1)
            long r1 = r3.f37817b
            r0.append(r1)
            java.lang.String r1 = " Error "
            r0.append(r1)
            com.apple.android.medialibrary.results.SVMediaError r3 = r3.f37816a
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
