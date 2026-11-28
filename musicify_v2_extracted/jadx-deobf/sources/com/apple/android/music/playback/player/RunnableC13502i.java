package com.apple.android.music.playback.player;

import com.google.android.exoplayer2.offline.DownloadHelper;

/* JADX INFO: renamed from: com.apple.android.music.playback.player.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC13502i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46991a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f46992b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f46993c;

    public /* synthetic */ RunnableC13502i(Object obj, int i10, Object obj2) {
        this.f46991a = i10;
        this.f46992b = obj;
        this.f46993c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46991a) {
            case 0:
                ((PlaybackEventControl) this.f46992b).lambda$onDownloadCancelled$16((String) this.f46993c);
                break;
            default:
                ((DownloadHelper) this.f46992b).lambda$prepare$1((DownloadHelper.Callback) this.f46993c);
                break;
        }
    }
}
