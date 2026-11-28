package com.apple.android.music.playback.lease.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bHÆ\u0003JK\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bHÆ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;", "", "salableAdamId", "", "assetIdentifier", "", "interruptsOtherDevices", "", "fairPlayCertificate", "", "additionalParameters", "", "<init>", "(JLjava/lang/String;Z[BLjava/util/Map;)V", "getSalableAdamId", "()J", "getAssetIdentifier", "()Ljava/lang/String;", "getInterruptsOtherDevices", "()Z", "getFairPlayCertificate", "()[B", "getAdditionalParameters", "()Ljava/util/Map;", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "copy", "toString", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackLeaseMessage {
    public static final java.lang.String ASSET_IDENTIFIER_KEY = "asset-identifier";
    public static final com.apple.android.music.playback.lease.model.PlaybackLeaseMessage.Companion Companion = null;
    private final java.util.Map<java.lang.String, java.lang.Object> additionalParameters;
    private final java.lang.String assetIdentifier;
    private final byte[] fairPlayCertificate;
    private final boolean interruptsOtherDevices;
    private final long salableAdamId;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage$Companion;", "", "<init>", "()V", "ASSET_IDENTIFIER_KEY", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.android.music.playback.lease.model.PlaybackLeaseMessage$Companion r0 = new com.apple.android.music.playback.lease.model.PlaybackLeaseMessage$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.lease.model.PlaybackLeaseMessage.Companion = r0
            return
    }

    public PlaybackLeaseMessage(long r2, java.lang.String r4, boolean r5, byte[] r6, java.util.Map<java.lang.String, ? extends java.lang.Object> r7) {
            r1 = this;
            java.lang.String r0 = "additionalParameters"
            kotlin.jvm.internal.l.g(r7, r0)
            r1.<init>()
            r1.salableAdamId = r2
            r1.assetIdentifier = r4
            r1.interruptsOtherDevices = r5
            r1.fairPlayCertificate = r6
            r1.additionalParameters = r7
            return
    }

    public /* synthetic */ PlaybackLeaseMessage(long r2, java.lang.String r4, boolean r5, byte[] r6, java.util.Map r7, int r8, kotlin.jvm.internal.C5263g r9) {
            r1 = this;
            r9 = r8 & 2
            r0 = 0
            if (r9 == 0) goto L6
            r4 = r0
        L6:
            r9 = r8 & 4
            if (r9 == 0) goto Lb
            r5 = 0
        Lb:
            r9 = r8 & 8
            if (r9 == 0) goto L10
            r6 = r0
        L10:
            r8 = r8 & 16
            if (r8 == 0) goto L16
            bi.y r7 = p042bi.y.f36259a
        L16:
            r1.<init>(r2, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ com.apple.android.music.playback.lease.model.PlaybackLeaseMessage copy$default(com.apple.android.music.playback.lease.model.PlaybackLeaseMessage r7, long r8, java.lang.String r10, boolean r11, byte[] r12, java.util.Map r13, int r14, java.lang.Object r15) {
            r15 = r14 & 1
            if (r15 == 0) goto L6
            long r8 = r7.salableAdamId
        L6:
            r1 = r8
            r8 = r14 & 2
            if (r8 == 0) goto Ld
            java.lang.String r10 = r7.assetIdentifier
        Ld:
            r3 = r10
            r8 = r14 & 4
            if (r8 == 0) goto L14
            boolean r11 = r7.interruptsOtherDevices
        L14:
            r4 = r11
            r8 = r14 & 8
            if (r8 == 0) goto L1b
            byte[] r12 = r7.fairPlayCertificate
        L1b:
            r5 = r12
            r8 = r14 & 16
            if (r8 == 0) goto L22
            java.util.Map<java.lang.String, java.lang.Object> r13 = r7.additionalParameters
        L22:
            r0 = r7
            r6 = r13
            com.apple.android.music.playback.lease.model.PlaybackLeaseMessage r7 = r0.copy(r1, r3, r4, r5, r6)
            return r7
    }

    public final long component1() {
            r2 = this;
            long r0 = r2.salableAdamId
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.assetIdentifier
            return r0
    }

    public final boolean component3() {
            r0 = this;
            boolean r0 = r0.interruptsOtherDevices
            return r0
    }

    public final byte[] component4() {
            r0 = this;
            byte[] r0 = r0.fairPlayCertificate
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component5() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.additionalParameters
            return r0
    }

    public final com.apple.android.music.playback.lease.model.PlaybackLeaseMessage copy(long r8, java.lang.String r10, boolean r11, byte[] r12, java.util.Map<java.lang.String, ? extends java.lang.Object> r13) {
            r7 = this;
            java.lang.String r7 = "additionalParameters"
            kotlin.jvm.internal.l.g(r13, r7)
            com.apple.android.music.playback.lease.model.PlaybackLeaseMessage r0 = new com.apple.android.music.playback.lease.model.PlaybackLeaseMessage
            r1 = r8
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r0.<init>(r1, r3, r4, r5, r6)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            if (r8 == 0) goto Lb
            java.lang.Class r1 = r8.getClass()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            java.lang.Class<com.apple.android.music.playback.lease.model.PlaybackLeaseMessage> r2 = com.apple.android.music.playback.lease.model.PlaybackLeaseMessage.class
            boolean r1 = r2.equals(r1)
            r2 = 0
            if (r1 != 0) goto L16
            return r2
        L16:
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.playback.lease.model.PlaybackLeaseMessage"
            kotlin.jvm.internal.l.e(r8, r1)
            com.apple.android.music.playback.lease.model.PlaybackLeaseMessage r8 = (com.apple.android.music.playback.lease.model.PlaybackLeaseMessage) r8
            long r3 = r7.salableAdamId
            long r5 = r8.salableAdamId
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L26
            return r2
        L26:
            java.lang.String r1 = r7.assetIdentifier
            java.lang.String r3 = r8.assetIdentifier
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L31
            return r2
        L31:
            boolean r1 = r7.interruptsOtherDevices
            boolean r3 = r8.interruptsOtherDevices
            if (r1 == r3) goto L38
            return r2
        L38:
            byte[] r1 = r7.fairPlayCertificate
            if (r1 == 0) goto L48
            byte[] r3 = r8.fairPlayCertificate
            if (r3 != 0) goto L41
            return r2
        L41:
            boolean r1 = java.util.Arrays.equals(r1, r3)
            if (r1 != 0) goto L4d
            return r2
        L48:
            byte[] r1 = r8.fairPlayCertificate
            if (r1 == 0) goto L4d
            return r2
        L4d:
            java.util.Map<java.lang.String, java.lang.Object> r7 = r7.additionalParameters
            java.util.Map<java.lang.String, java.lang.Object> r8 = r8.additionalParameters
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L58
            return r2
        L58:
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getAdditionalParameters() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.additionalParameters
            return r0
    }

    public final java.lang.String getAssetIdentifier() {
            r0 = this;
            java.lang.String r0 = r0.assetIdentifier
            return r0
    }

    public final byte[] getFairPlayCertificate() {
            r0 = this;
            byte[] r0 = r0.fairPlayCertificate
            return r0
    }

    public final boolean getInterruptsOtherDevices() {
            r0 = this;
            boolean r0 = r0.interruptsOtherDevices
            return r0
    }

    public final long getSalableAdamId() {
            r2 = this;
            long r0 = r2.salableAdamId
            return r0
    }

    public int hashCode() {
            r4 = this;
            long r0 = r4.salableAdamId
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.assetIdentifier
            r3 = 0
            if (r2 == 0) goto L13
            int r2 = r2.hashCode()
            goto L14
        L13:
            r2 = r3
        L14:
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r4.interruptsOtherDevices
            int r0 = F9.j.b(r0, r1, r2)
            byte[] r2 = r4.fairPlayCertificate
            if (r2 == 0) goto L24
            int r3 = java.util.Arrays.hashCode(r2)
        L24:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.util.Map<java.lang.String, java.lang.Object> r4 = r4.additionalParameters
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public java.lang.String toString() {
            r7 = this;
            long r0 = r7.salableAdamId
            java.lang.String r2 = r7.assetIdentifier
            boolean r3 = r7.interruptsOtherDevices
            byte[] r4 = r7.fairPlayCertificate
            java.lang.String r4 = java.util.Arrays.toString(r4)
            java.util.Map<java.lang.String, java.lang.Object> r7 = r7.additionalParameters
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "PlaybackLeaseMessage(salableAdamId="
            r5.<init>(r6)
            r5.append(r0)
            java.lang.String r0 = ", assetIdentifier="
            r5.append(r0)
            r5.append(r2)
            java.lang.String r0 = ", interruptsOtherDevices="
            r5.append(r0)
            r5.append(r3)
            java.lang.String r0 = ", fairPlayCertificate="
            r5.append(r0)
            r5.append(r4)
            java.lang.String r0 = ", additionalParameters="
            r5.append(r0)
            r5.append(r7)
            java.lang.String r7 = ")"
            r5.append(r7)
            java.lang.String r7 = r5.toString()
            return r7
    }
}
