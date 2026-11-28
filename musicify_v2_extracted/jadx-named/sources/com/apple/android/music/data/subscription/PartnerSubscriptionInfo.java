package com.apple.android.music.data.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p118F9.C1364j;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 92\u00020\u0001:\u0002:9BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fBO\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\r¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b'\u0010&J\u0010\u0010(\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b(\u0010&J\u0010\u0010)\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b)\u0010*JP\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010#J\u0010\u0010.\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b.\u0010!J\u001a\u00101\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b1\u00102R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u0010#R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00103\u001a\u0004\b5\u0010#R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00106\u001a\u0004\b\u0006\u0010&R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b\u0007\u0010&R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b\b\u0010&R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00107\u001a\u0004\b8\u0010*¨\u0006;"}, m26487d2 = {"Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "Landroid/os/Parcelable;", "", "currentSkuId", "renewingSkuId", "", "isAutoRenewing", "isActive", "isOnFreeTrial", "", "expireDateMillis", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZJ)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;ZZZJLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;Lek/b;Ldk/e;)V", "write$Self", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "component5", "component6", "()J", "copy", "(Ljava/lang/String;Ljava/lang/String;ZZZJ)Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCurrentSkuId", "getRenewingSkuId", "Z", "J", "getExpireDateMillis", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class PartnerSubscriptionInfo implements Parcelable {
    private final String currentSkuId;
    private final long expireDateMillis;
    private final boolean isActive;
    private final boolean isAutoRenewing;
    private final boolean isOnFreeTrial;
    private final String renewingSkuId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<PartnerSubscriptionInfo> CREATOR = new Creator();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<PartnerSubscriptionInfo> serializer() {
            return PartnerSubscriptionInfo$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Creator implements Parcelable.Creator<PartnerSubscriptionInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PartnerSubscriptionInfo createFromParcel(Parcel parcel) {
            C19981l.m26525g(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z10 = false;
            boolean z11 = true;
            if (parcel.readInt() != 0) {
                z10 = true;
            }
            if (parcel.readInt() == 0) {
                z11 = z10;
            }
            return new PartnerSubscriptionInfo(string, string2, z10, z11, parcel.readInt() != 0, parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PartnerSubscriptionInfo[] newArray(int i10) {
            return new PartnerSubscriptionInfo[i10];
        }
    }

    public PartnerSubscriptionInfo() {
        this((String) null, (String) null, false, false, false, 0L, 63, (C19976g) null);
    }

    public static /* synthetic */ PartnerSubscriptionInfo copy$default(PartnerSubscriptionInfo partnerSubscriptionInfo, String str, String str2, boolean z10, boolean z11, boolean z12, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = partnerSubscriptionInfo.currentSkuId;
        }
        if ((i10 & 2) != 0) {
            str2 = partnerSubscriptionInfo.renewingSkuId;
        }
        if ((i10 & 4) != 0) {
            z10 = partnerSubscriptionInfo.isAutoRenewing;
        }
        if ((i10 & 8) != 0) {
            z11 = partnerSubscriptionInfo.isActive;
        }
        if ((i10 & 16) != 0) {
            z12 = partnerSubscriptionInfo.isOnFreeTrial;
        }
        if ((i10 & 32) != 0) {
            j10 = partnerSubscriptionInfo.expireDateMillis;
        }
        long j11 = j10;
        boolean z13 = z12;
        boolean z14 = z10;
        return partnerSubscriptionInfo.copy(str, str2, z14, z11, z13, j11);
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(PartnerSubscriptionInfo self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.currentSkuId != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.currentSkuId);
        }
        if (output.mo24452u0(serialDesc) || self.renewingSkuId != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.renewingSkuId);
        }
        if (output.mo24452u0(serialDesc) || self.isAutoRenewing) {
            output.mo3462y(serialDesc, 2, self.isAutoRenewing);
        }
        if (output.mo24452u0(serialDesc) || self.isActive) {
            output.mo3462y(serialDesc, 3, self.isActive);
        }
        if (output.mo24452u0(serialDesc) || self.isOnFreeTrial) {
            output.mo3462y(serialDesc, 4, self.isOnFreeTrial);
        }
        if (!output.mo24452u0(serialDesc) && self.expireDateMillis == 0) {
            return;
        }
        output.mo3431S(serialDesc, 5, self.expireDateMillis);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrentSkuId() {
        return this.currentSkuId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRenewingSkuId() {
        return this.renewingSkuId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsAutoRenewing() {
        return this.isAutoRenewing;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsOnFreeTrial() {
        return this.isOnFreeTrial;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getExpireDateMillis() {
        return this.expireDateMillis;
    }

    public final PartnerSubscriptionInfo copy(String currentSkuId, String renewingSkuId, boolean isAutoRenewing, boolean isActive, boolean isOnFreeTrial, long expireDateMillis) {
        return new PartnerSubscriptionInfo(currentSkuId, renewingSkuId, isAutoRenewing, isActive, isOnFreeTrial, expireDateMillis);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerSubscriptionInfo)) {
            return false;
        }
        PartnerSubscriptionInfo partnerSubscriptionInfo = (PartnerSubscriptionInfo) other;
        return C19981l.m26521c(this.currentSkuId, partnerSubscriptionInfo.currentSkuId) && C19981l.m26521c(this.renewingSkuId, partnerSubscriptionInfo.renewingSkuId) && this.isAutoRenewing == partnerSubscriptionInfo.isAutoRenewing && this.isActive == partnerSubscriptionInfo.isActive && this.isOnFreeTrial == partnerSubscriptionInfo.isOnFreeTrial && this.expireDateMillis == partnerSubscriptionInfo.expireDateMillis;
    }

    public final String getCurrentSkuId() {
        return this.currentSkuId;
    }

    public final long getExpireDateMillis() {
        return this.expireDateMillis;
    }

    public final String getRenewingSkuId() {
        return this.renewingSkuId;
    }

    public int hashCode() {
        String str = this.currentSkuId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.renewingSkuId;
        return Long.hashCode(this.expireDateMillis) + C1364j.m2296b(C1364j.m2296b(C1364j.m2296b((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.isAutoRenewing), 31, this.isActive), 31, this.isOnFreeTrial);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final boolean isAutoRenewing() {
        return this.isAutoRenewing;
    }

    public final boolean isOnFreeTrial() {
        return this.isOnFreeTrial;
    }

    public String toString() {
        String str = this.currentSkuId;
        String str2 = this.renewingSkuId;
        boolean z10 = this.isAutoRenewing;
        boolean z11 = this.isActive;
        boolean z12 = this.isOnFreeTrial;
        long j10 = this.expireDateMillis;
        StringBuilder sbM226b = C0087m.m226b("PartnerSubscriptionInfo(currentSkuId=", str, ", renewingSkuId=", str2, ", isAutoRenewing=");
        sbM226b.append(z10);
        sbM226b.append(", isActive=");
        sbM226b.append(z11);
        sbM226b.append(", isOnFreeTrial=");
        sbM226b.append(z12);
        sbM226b.append(", expireDateMillis=");
        sbM226b.append(j10);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        C19981l.m26525g(dest, "dest");
        dest.writeString(this.currentSkuId);
        dest.writeString(this.renewingSkuId);
        dest.writeInt(this.isAutoRenewing ? 1 : 0);
        dest.writeInt(this.isActive ? 1 : 0);
        dest.writeInt(this.isOnFreeTrial ? 1 : 0);
        dest.writeLong(this.expireDateMillis);
    }

    public /* synthetic */ PartnerSubscriptionInfo(int i10, String str, String str2, boolean z10, boolean z11, boolean z12, long j10, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.currentSkuId = null;
        } else {
            this.currentSkuId = str;
        }
        if ((i10 & 2) == 0) {
            this.renewingSkuId = null;
        } else {
            this.renewingSkuId = str2;
        }
        if ((i10 & 4) == 0) {
            this.isAutoRenewing = false;
        } else {
            this.isAutoRenewing = z10;
        }
        if ((i10 & 8) == 0) {
            this.isActive = false;
        } else {
            this.isActive = z11;
        }
        if ((i10 & 16) == 0) {
            this.isOnFreeTrial = false;
        } else {
            this.isOnFreeTrial = z12;
        }
        if ((i10 & 32) == 0) {
            this.expireDateMillis = 0L;
        } else {
            this.expireDateMillis = j10;
        }
    }

    public PartnerSubscriptionInfo(String str, String str2, boolean z10, boolean z11, boolean z12, long j10) {
        this.currentSkuId = str;
        this.renewingSkuId = str2;
        this.isAutoRenewing = z10;
        this.isActive = z11;
        this.isOnFreeTrial = z12;
        this.expireDateMillis = j10;
    }

    public /* synthetic */ PartnerSubscriptionInfo(String str, String str2, boolean z10, boolean z11, boolean z12, long j10, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? false : z12, (i10 & 32) != 0 ? 0L : j10);
    }
}
