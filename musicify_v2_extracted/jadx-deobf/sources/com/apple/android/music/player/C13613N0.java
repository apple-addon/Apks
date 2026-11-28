package com.apple.android.music.player;

import android.content.Context;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.C11952u0;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import p262M9.C3671p;
import p922w2.InterfaceC24286a;

/* JADX INFO: renamed from: com.apple.android.music.player.N0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13613N0 implements InterfaceC24286a<Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerMediaItem f47347a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlaybackQueueItemProvider f47348b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f47349c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f47350d;

    public C13613N0(PlayerMediaItem playerMediaItem, PlaybackQueueItemProvider playbackQueueItemProvider, Context context, boolean z10) {
        this.f47347a = playerMediaItem;
        this.f47348b = playbackQueueItemProvider;
        this.f47349c = context;
        this.f47350d = z10;
    }

    @Override // p922w2.InterfaceC24286a
    public final void accept(Boolean bool) {
        bool.getClass();
        PlayerMediaItem playerMediaItem = this.f47347a;
        if (playerMediaItem == null) {
            return;
        }
        C13606L0 c13606l0 = C13606L0.f47246a;
        int type = playerMediaItem.getType();
        c13606l0.getClass();
        int i10 = 2;
        if (type != 2 || MediaPlaybackPreferences.getInstance().areMusicVideosAllowed()) {
            int type2 = playerMediaItem.getType();
            int i11 = C11952u0.f42979a;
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
            if (C11931r.m16056T(i10)) {
                C3671p.m5695l();
            }
            C13606L0.m17210E(0, 24, this.f47349c, this.f47348b, this.f47350d);
        }
    }
}
