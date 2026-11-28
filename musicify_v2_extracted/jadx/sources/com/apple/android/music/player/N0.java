package com.apple.android.music.player;

import android.content.Context;
import com.apple.android.music.common.C3494u0;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N0 implements p448w2.a<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerMediaItem f46079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlaybackQueueItemProvider f46080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f46081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f46082d;

    public N0(PlayerMediaItem playerMediaItem, PlaybackQueueItemProvider playbackQueueItemProvider, Context context, boolean z10) {
        this.f46079a = playerMediaItem;
        this.f46080b = playbackQueueItemProvider;
        this.f46081c = context;
        this.f46082d = z10;
    }

    @Override // p448w2.a
    public final void accept(Boolean bool) {
        bool.getClass();
        PlayerMediaItem playerMediaItem = this.f46079a;
        if (playerMediaItem == null) {
            return;
        }
        L0 l10 = L0.f45981a;
        int type = playerMediaItem.getType();
        l10.getClass();
        int i10 = 2;
        if (type != 2 || MediaPlaybackPreferences.getInstance().areMusicVideosAllowed()) {
            int type2 = playerMediaItem.getType();
            int i11 = C3494u0.f41785a;
            switch (type2) {
                case 1:
                    i10 = 1;
                    break;
                case 2:
                    break;
                case 3:
                    i10 = 30;
                    break;
                case 4:
                    i10 = 27;
                    break;
                case 5:
                    i10 = 42;
                    break;
                case 6:
                    i10 = 14;
                    break;
                default:
                    i10 = 0;
                    break;
            }
            if (com.apple.android.music.common.r.T(i10)) {
                M9.p.l();
            }
            L0.E(0, 24, this.f46081c, this.f46080b, this.f46082d);
        }
    }
}
