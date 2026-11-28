package com.apple.android.music.player;

import android.net.Uri;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import java.util.Objects;

/* JADX INFO: renamed from: com.apple.android.music.player.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3885b0 implements Ea.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3891e0 f46337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uri f46338b;

    public C3885b0(C3891e0 c3891e0, Uri uri) {
        this.f46337a = c3891e0;
        this.f46338b = uri;
    }

    @Override // Ea.b.a
    public final void a(PlaybackQueueItemProvider playbackQueueItemProvider) {
        if (playbackQueueItemProvider != null) {
            this.f46337a.f46374a.f46992h.prepare(playbackQueueItemProvider, 1, true);
        } else {
            Objects.toString(this.f46338b);
        }
    }
}
