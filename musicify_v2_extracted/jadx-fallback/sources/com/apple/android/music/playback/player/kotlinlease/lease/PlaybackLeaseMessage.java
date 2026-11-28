package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J<\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;", "", "itemId", "", "interruptsOtherDevices", "", "dsid", "", "guid", "<init>", "(Ljava/lang/Long;ZLjava/lang/String;Ljava/lang/String;)V", "getItemId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getInterruptsOtherDevices", "()Z", "getDsid", "()Ljava/lang/String;", "getGuid", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;ZLjava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;", "equals", "other", "hashCode", "", "toString", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackLeaseMessage {
    private final java.lang.String dsid;
    private final java.lang.String guid;
    private final boolean interruptsOtherDevices;
    private final java.lang.Long itemId;

    public PlaybackLeaseMessage() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public PlaybackLeaseMessage(java.lang.Long r1, boolean r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.itemId = r1
            r0.interruptsOtherDevices = r2
            r0.dsid = r3
            r0.guid = r4
            return
    }

    public /* synthetic */ PlaybackLeaseMessage(java.lang.Long r2, boolean r3, java.lang.String r4, java.lang.String r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = 0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = r0
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseMessage copy$default(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseMessage r0, java.lang.Long r1, boolean r2, java.lang.String r3, java.lang.String r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.lang.Long r1 = r0.itemId
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            boolean r2 = r0.interruptsOtherDevices
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            java.lang.String r3 = r0.dsid
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            java.lang.String r4 = r0.guid
        L18:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseMessage r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final java.lang.Long component1() {
            r0 = this;
            java.lang.Long r0 = r0.itemId
            return r0
    }

    public final boolean component2() {
            r0 = this;
            boolean r0 = r0.interruptsOtherDevices
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.dsid
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.guid
            return r0
    }

    public final com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseMessage copy(java.lang.Long r1, boolean r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseMessage r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseMessage
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseMessage
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseMessage r5 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseMessage) r5
            java.lang.Long r1 = r4.itemId
            java.lang.Long r3 = r5.itemId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.interruptsOtherDevices
            boolean r3 = r5.interruptsOtherDevices
            if (r1 == r3) goto L1e
            return r2
        L1e:
            java.lang.String r1 = r4.dsid
            java.lang.String r3 = r5.dsid
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            java.lang.String r4 = r4.guid
            java.lang.String r5 = r5.guid
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L34
            return r2
        L34:
            return r0
    }

    public final java.lang.String getDsid() {
            r0 = this;
            java.lang.String r0 = r0.dsid
            return r0
    }

    public final java.lang.String getGuid() {
            r0 = this;
            java.lang.String r0 = r0.guid
            return r0
    }

    public final boolean getInterruptsOtherDevices() {
            r0 = this;
            boolean r0 = r0.interruptsOtherDevices
            return r0
    }

    public final java.lang.Long getItemId() {
            r0 = this;
            java.lang.Long r0 = r0.itemId
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.lang.Long r0 = r4.itemId
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            r2 = 31
            int r0 = r0 * r2
            boolean r3 = r4.interruptsOtherDevices
            int r0 = F9.j.b(r0, r2, r3)
            java.lang.String r3 = r4.dsid
            if (r3 != 0) goto L1a
            r3 = r1
            goto L1e
        L1a:
            int r3 = r3.hashCode()
        L1e:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r4 = r4.guid
            if (r4 != 0) goto L25
            goto L29
        L25:
            int r1 = r4.hashCode()
        L29:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r5 = this;
            java.lang.Long r0 = r5.itemId
            boolean r1 = r5.interruptsOtherDevices
            java.lang.String r2 = r5.dsid
            java.lang.String r5 = r5.guid
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "PlaybackLeaseMessage(itemId="
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ", interruptsOtherDevices="
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = ", dsid="
            r3.append(r0)
            java.lang.String r0 = ", guid="
            java.lang.String r1 = ")"
            java.lang.String r5 = I3.C1283d.e(r3, r2, r0, r5, r1)
            return r5
    }
}
