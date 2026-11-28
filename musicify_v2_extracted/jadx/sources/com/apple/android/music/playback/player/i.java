package com.apple.android.music.playback.player;

import com.google.android.exoplayer2.offline.DownloadHelper;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f45735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f45736c;

    public /* synthetic */ i(Object obj, int i10, Object obj2) {
        this.f45734a = i10;
        this.f45735b = obj;
        this.f45736c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f45734a) {
            case 0:
                ((PlaybackEventControl) this.f45735b).lambda$onDownloadCancelled$16((String) this.f45736c);
                break;
            default:
                ((DownloadHelper) this.f45735b).lambda$prepare$1((DownloadHelper.Callback) this.f45736c);
                break;
        }
    }
}
