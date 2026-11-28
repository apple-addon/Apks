package com.apple.android.music.playback.configuration;

import com.apple.android.music.playback.configurations.PlaybackAudioConfiguration;
import com.apple.android.music.playback.player.PlayerAudioFadeControl;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/configuration/PlaybackAudioConfigurationImpl;", "Lcom/apple/android/music/playback/configurations/PlaybackAudioConfiguration;", "<init>", "()V", "isCrossfadeSupported", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackAudioConfigurationImpl implements PlaybackAudioConfiguration {
    @Override // com.apple.android.music.playback.configurations.PlaybackAudioConfiguration
    public boolean isCrossfadeSupported() {
        return PlayerAudioFadeControl.INSTANCE.getSupportsCrossFade();
    }
}
