package com.apple.android.music.playback.model;

import bi.C10075n;
import com.apple.android.music.playback.C13449BR;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/android/music/playback/model/PlaybackInitiationMode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "INITIALIZED", "PLAYER", "PLAYER_RESTORATION", "USER_TAP_ITEM", "USER_TAP_PLAY", "USER_TAP_SKIP", "isUserInitiated", "", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public enum PlaybackInitiationMode {
    INITIALIZED(100),
    PLAYER(200),
    PLAYER_RESTORATION(C13449BR.inviter_email_id),
    USER_TAP_ITEM(C13449BR.negativeOptionDrawable),
    USER_TAP_PLAY(C13449BR.networkBadgeUrl),
    USER_TAP_SKIP(C13449BR.networkBadgeVisible);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
    private final int value;

    PlaybackInitiationMode(int i10) {
        this.value = i10;
    }

    public static InterfaceC18961a<PlaybackInitiationMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public final boolean isUserInitiated() {
        return C10075n.m14383q0(new PlaybackInitiationMode[]{USER_TAP_ITEM, USER_TAP_PLAY, USER_TAP_SKIP}).contains(this);
    }
}
