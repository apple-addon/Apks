package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus;", "", "keybag", "", "settingInfo", "", "transportKey", "isRetryableError", "", "<init>", "([BLjava/lang/String;Ljava/lang/String;Z)V", "getKeybag", "()[B", "getSettingInfo", "()Ljava/lang/String;", "getTransportKey", "()Z", "setRetryableError", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MachineDataProvisioningStatus {
    public static final com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus.Companion Companion = null;
    private boolean isRetryableError;
    private final byte[] keybag;
    private final java.lang.String settingInfo;
    private final java.lang.String transportKey;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus;", "toMachineDataProvisioningStatus", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus toMachineDataProvisioningStatus(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r4) {
                r3 = this;
                java.lang.String r3 = "<this>"
                kotlin.jvm.internal.l.g(r4, r3)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r4.f76211b
                java.util.Map r4 = Pb.e.d(r3)
                com.google.gson.Gson r0 = new com.google.gson.Gson
                r0.<init>()
                com.google.gson.JsonElement r4 = r0.toJsonTree(r4)
                com.google.gson.Gson r0 = new com.google.gson.Gson
                r0.<init>()
                java.lang.Class<com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus> r1 = com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus.class
                java.lang.Object r4 = r0.fromJson(r4, r1)
                r0 = r4
                com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus r0 = (com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus) r0
                int r1 = r3.getStatusCode()
                r2 = 408(0x198, float:5.72E-43)
                if (r1 == r2) goto L34
                byte[] r3 = r3.getBody()
                int r3 = r3.length
                if (r3 != 0) goto L32
                goto L34
            L32:
                r3 = 0
                goto L35
            L34:
                r3 = 1
            L35:
                r0.setRetryableError(r3)
                java.lang.String r3 = "also(...)"
                kotlin.jvm.internal.l.f(r4, r3)
                com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus r4 = (com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus) r4
                return r4
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus$Companion r0 = new com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus.Companion = r0
            return
    }

    public MachineDataProvisioningStatus(byte[] r1, java.lang.String r2, java.lang.String r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.keybag = r1
            r0.settingInfo = r2
            r0.transportKey = r3
            r0.isRetryableError = r4
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus copy$default(com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus r0, byte[] r1, java.lang.String r2, java.lang.String r3, boolean r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            byte[] r1 = r0.keybag
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.String r2 = r0.settingInfo
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            java.lang.String r3 = r0.transportKey
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            boolean r4 = r0.isRetryableError
        L18:
            com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final byte[] component1() {
            r0 = this;
            byte[] r0 = r0.keybag
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.settingInfo
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.transportKey
            return r0
    }

    public final boolean component4() {
            r0 = this;
            boolean r0 = r0.isRetryableError
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus copy(byte[] r1, java.lang.String r2, java.lang.String r3, boolean r4) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus r0 = new com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus r5 = (com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus) r5
            byte[] r1 = r4.keybag
            byte[] r3 = r5.keybag
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.settingInfo
            java.lang.String r3 = r5.settingInfo
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.transportKey
            java.lang.String r3 = r5.transportKey
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            boolean r4 = r4.isRetryableError
            boolean r5 = r5.isRetryableError
            if (r4 == r5) goto L34
            return r2
        L34:
            return r0
    }

    public final byte[] getKeybag() {
            r0 = this;
            byte[] r0 = r0.keybag
            return r0
    }

    public final java.lang.String getSettingInfo() {
            r0 = this;
            java.lang.String r0 = r0.settingInfo
            return r0
    }

    public final java.lang.String getTransportKey() {
            r0 = this;
            java.lang.String r0 = r0.transportKey
            return r0
    }

    public int hashCode() {
            r3 = this;
            byte[] r0 = r3.keybag
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = java.util.Arrays.hashCode(r0)
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.settingInfo
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.transportKey
            if (r2 != 0) goto L1f
            goto L23
        L1f:
            int r1 = r2.hashCode()
        L23:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r3 = r3.isRetryableError
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final boolean isRetryableError() {
            r0 = this;
            boolean r0 = r0.isRetryableError
            return r0
    }

    public final void setRetryableError(boolean r1) {
            r0 = this;
            r0.isRetryableError = r1
            return
    }

    public java.lang.String toString() {
            r6 = this;
            byte[] r0 = r6.keybag
            java.lang.String r0 = java.util.Arrays.toString(r0)
            java.lang.String r1 = r6.settingInfo
            java.lang.String r2 = r6.transportKey
            boolean r6 = r6.isRetryableError
            java.lang.String r3 = "MachineDataProvisioningStatus(keybag="
            java.lang.String r4 = ", settingInfo="
            java.lang.String r5 = ", transportKey="
            java.lang.StringBuilder r0 = A6.m.b(r3, r0, r4, r1, r5)
            r0.append(r2)
            java.lang.String r1 = ", isRetryableError="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = ")"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }
}
