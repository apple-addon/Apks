package com.apple.android.music.storeapi.model.responses;

import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p326Pb.C4603e;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus;", "", "keybag", "", "settingInfo", "", "transportKey", "isRetryableError", "", "<init>", "([BLjava/lang/String;Ljava/lang/String;Z)V", "getKeybag", "()[B", "getSettingInfo", "()Ljava/lang/String;", "getTransportKey", "()Z", "setRetryableError", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class MachineDataProvisioningStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean isRetryableError;
    private final byte[] keybag;
    private final String settingInfo;
    private final String transportKey;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus;", "toMachineDataProvisioningStatus", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final MachineDataProvisioningStatus toMachineDataProvisioningStatus(C23313f<? extends Response> c23313f) {
            C19981l.m26525g(c23313f, "<this>");
            B b10 = c23313f.f77956b;
            Object objFromJson = new Gson().fromJson(new Gson().toJsonTree(C4603e.m6903d(b10)), (Class<Object>) MachineDataProvisioningStatus.class);
            ((MachineDataProvisioningStatus) objFromJson).setRetryableError(b10.getStatusCode() == 408 || b10.getBody().length == 0);
            C19981l.m26524f(objFromJson, "also(...)");
            return (MachineDataProvisioningStatus) objFromJson;
        }

        private Companion() {
        }
    }

    public MachineDataProvisioningStatus(byte[] bArr, String str, String str2, boolean z10) {
        this.keybag = bArr;
        this.settingInfo = str;
        this.transportKey = str2;
        this.isRetryableError = z10;
    }

    public static /* synthetic */ MachineDataProvisioningStatus copy$default(MachineDataProvisioningStatus machineDataProvisioningStatus, byte[] bArr, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bArr = machineDataProvisioningStatus.keybag;
        }
        if ((i10 & 2) != 0) {
            str = machineDataProvisioningStatus.settingInfo;
        }
        if ((i10 & 4) != 0) {
            str2 = machineDataProvisioningStatus.transportKey;
        }
        if ((i10 & 8) != 0) {
            z10 = machineDataProvisioningStatus.isRetryableError;
        }
        return machineDataProvisioningStatus.copy(bArr, str, str2, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final byte[] getKeybag() {
        return this.keybag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSettingInfo() {
        return this.settingInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransportKey() {
        return this.transportKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsRetryableError() {
        return this.isRetryableError;
    }

    public final MachineDataProvisioningStatus copy(byte[] keybag, String settingInfo, String transportKey, boolean isRetryableError) {
        return new MachineDataProvisioningStatus(keybag, settingInfo, transportKey, isRetryableError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MachineDataProvisioningStatus)) {
            return false;
        }
        MachineDataProvisioningStatus machineDataProvisioningStatus = (MachineDataProvisioningStatus) other;
        return C19981l.m26521c(this.keybag, machineDataProvisioningStatus.keybag) && C19981l.m26521c(this.settingInfo, machineDataProvisioningStatus.settingInfo) && C19981l.m26521c(this.transportKey, machineDataProvisioningStatus.transportKey) && this.isRetryableError == machineDataProvisioningStatus.isRetryableError;
    }

    public final byte[] getKeybag() {
        return this.keybag;
    }

    public final String getSettingInfo() {
        return this.settingInfo;
    }

    public final String getTransportKey() {
        return this.transportKey;
    }

    public int hashCode() {
        byte[] bArr = this.keybag;
        int iHashCode = (bArr == null ? 0 : Arrays.hashCode(bArr)) * 31;
        String str = this.settingInfo;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.transportKey;
        return Boolean.hashCode(this.isRetryableError) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final boolean isRetryableError() {
        return this.isRetryableError;
    }

    public final void setRetryableError(boolean z10) {
        this.isRetryableError = z10;
    }

    public String toString() {
        String string = Arrays.toString(this.keybag);
        String str = this.settingInfo;
        String str2 = this.transportKey;
        boolean z10 = this.isRetryableError;
        StringBuilder sbM226b = C0087m.m226b("MachineDataProvisioningStatus(keybag=", string, ", settingInfo=", str, ", transportKey=");
        sbM226b.append(str2);
        sbM226b.append(", isRetryableError=");
        sbM226b.append(z10);
        sbM226b.append(")");
        return sbM226b.toString();
    }
}
