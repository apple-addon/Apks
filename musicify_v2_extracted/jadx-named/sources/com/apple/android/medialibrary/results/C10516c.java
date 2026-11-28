package com.apple.android.medialibrary.results;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult;

/* JADX INFO: renamed from: com.apple.android.medialibrary.results.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10516c {

    /* JADX INFO: renamed from: a */
    public final SVMediaError f38411a;

    /* JADX INFO: renamed from: b */
    public final long f38412b;

    public C10516c(MediaChangeRequestResult.ChangeRequestResult changeRequestResult) {
        this.f38411a = new SVMediaError(changeRequestResult.getMediaError());
        this.f38412b = changeRequestResult.getCloudCommandID();
    }

    public final String toString() {
        return "Pid " + this.f38412b + " Error " + this.f38411a;
    }

    public C10516c(SVMediaError sVMediaError) {
        this.f38412b = -1L;
        this.f38411a = sVMediaError;
    }

    public C10516c() {
    }
}
