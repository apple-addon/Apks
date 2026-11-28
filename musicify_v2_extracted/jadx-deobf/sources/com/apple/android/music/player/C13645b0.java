package com.apple.android.music.player;

import android.net.Uri;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import java.util.Objects;
import p098Ea.C1043b;

/* JADX INFO: renamed from: com.apple.android.music.player.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13645b0 implements C1043b.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13654e0 f47608a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Uri f47609b;

    public C13645b0(C13654e0 c13654e0, Uri uri) {
        this.f47608a = c13654e0;
        this.f47609b = uri;
    }

    @Override // p098Ea.C1043b.a
    /* JADX INFO: renamed from: a */
    public final void mo1763a(PlaybackQueueItemProvider playbackQueueItemProvider) {
        if (playbackQueueItemProvider != null) {
            this.f47608a.f47645a.f48267h.prepare(playbackQueueItemProvider, 1, true);
        } else {
            Objects.toString(this.f47609b);
        }
    }
}
