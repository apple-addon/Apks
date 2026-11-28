package com.apple.android.music.download.events;

import Dh.b;
import java.lang.ref.WeakReference;
import p398t8.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DownloadServiceProgressAvailableEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<b<c, Boolean>> f43047a;

    public DownloadServiceProgressAvailableEvent() {
        throw null;
    }

    public final b<c, Boolean> a() {
        return this.f43047a.get();
    }
}
