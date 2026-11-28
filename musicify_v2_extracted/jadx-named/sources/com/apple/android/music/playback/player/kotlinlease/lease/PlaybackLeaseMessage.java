package com.apple.android.music.playback.player.kotlinlease.lease;

import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p174I3.C2212d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J<\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;", "", PlayerConstants.KEY_ITEMID, "", "interruptsOtherDevices", "", AccountProperties.DSID, "", "guid", "<init>", "(Ljava/lang/Long;ZLjava/lang/String;Ljava/lang/String;)V", "getItemId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getInterruptsOtherDevices", "()Z", "getDsid", "()Ljava/lang/String;", "getGuid", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;ZLjava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;", "equals", "other", "hashCode", "", "toString", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class PlaybackLeaseMessage {
    private final String dsid;
    private final String guid;
    private final boolean interruptsOtherDevices;
    private final Long itemId;

    public PlaybackLeaseMessage() {
        this(null, false, null, null, 15, null);
    }

    public static /* synthetic */ PlaybackLeaseMessage copy$default(PlaybackLeaseMessage playbackLeaseMessage, Long l, boolean z10, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l = playbackLeaseMessage.itemId;
        }
        if ((i10 & 2) != 0) {
            z10 = playbackLeaseMessage.interruptsOtherDevices;
        }
        if ((i10 & 4) != 0) {
            str = playbackLeaseMessage.dsid;
        }
        if ((i10 & 8) != 0) {
            str2 = playbackLeaseMessage.guid;
        }
        return playbackLeaseMessage.copy(l, z10, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getInterruptsOtherDevices() {
        return this.interruptsOtherDevices;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDsid() {
        return this.dsid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGuid() {
        return this.guid;
    }

    public final PlaybackLeaseMessage copy(Long itemId, boolean interruptsOtherDevices, String dsid, String guid) {
        return new PlaybackLeaseMessage(itemId, interruptsOtherDevices, dsid, guid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaybackLeaseMessage)) {
            return false;
        }
        PlaybackLeaseMessage playbackLeaseMessage = (PlaybackLeaseMessage) other;
        return C19981l.m26521c(this.itemId, playbackLeaseMessage.itemId) && this.interruptsOtherDevices == playbackLeaseMessage.interruptsOtherDevices && C19981l.m26521c(this.dsid, playbackLeaseMessage.dsid) && C19981l.m26521c(this.guid, playbackLeaseMessage.guid);
    }

    public final String getDsid() {
        return this.dsid;
    }

    public final String getGuid() {
        return this.guid;
    }

    public final boolean getInterruptsOtherDevices() {
        return this.interruptsOtherDevices;
    }

    public final Long getItemId() {
        return this.itemId;
    }

    public int hashCode() {
        Long l = this.itemId;
        int iM2296b = C1364j.m2296b((l == null ? 0 : l.hashCode()) * 31, 31, this.interruptsOtherDevices);
        String str = this.dsid;
        int iHashCode = (iM2296b + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.guid;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        Long l = this.itemId;
        boolean z10 = this.interruptsOtherDevices;
        String str = this.dsid;
        String str2 = this.guid;
        StringBuilder sb2 = new StringBuilder("PlaybackLeaseMessage(itemId=");
        sb2.append(l);
        sb2.append(", interruptsOtherDevices=");
        sb2.append(z10);
        sb2.append(", dsid=");
        return C2212d.m3578e(sb2, str, ", guid=", str2, ")");
    }

    public PlaybackLeaseMessage(Long l, boolean z10, String str, String str2) {
        this.itemId = l;
        this.interruptsOtherDevices = z10;
        this.dsid = str;
        this.guid = str2;
    }

    public /* synthetic */ PlaybackLeaseMessage(Long l, boolean z10, String str, String str2, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : l, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2);
    }
}
