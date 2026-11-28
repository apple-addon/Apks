package com.apple.android.medialibrary.results;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SVMediaError f37816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f37817b;

    public c(MediaChangeRequestResult.ChangeRequestResult changeRequestResult) {
        this.f37816a = new SVMediaError(changeRequestResult.getMediaError());
        this.f37817b = changeRequestResult.getCloudCommandID();
    }

    public final String toString() {
        return "Pid " + this.f37817b + " Error " + this.f37816a;
    }

    public c(SVMediaError sVMediaError) {
        this.f37817b = -1L;
        this.f37816a = sVMediaError;
    }

    public c() {
    }
}
