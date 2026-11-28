package com.apple.android.music.data.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import dk.InterfaceC18177e;
import fk.C18558k0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002'&B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB=\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b\u0003\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b\u0004\u0010 R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\u0005\u0010 R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010!\u0012\u0004\b$\u0010%\u001a\u0004\b\"\u0010#¨\u0006("}, m26487d2 = {"Lcom/apple/android/music/data/subscription/UserInfo;", "Landroid/os/Parcelable;", "", "isEligibleForFreeTrial", "isStudent", "isValidStudent", "Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "partnerSubscriptionInfo", "<init>", "(ZZZLcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IZZZLcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/data/subscription/UserInfo;Lek/b;Ldk/e;)V", "write$Self", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Z", "()Z", "Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "getPartnerSubscriptionInfo", "()Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "getPartnerSubscriptionInfo$annotations", "()V", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class UserInfo implements Parcelable {
    private final boolean isEligibleForFreeTrial;
    private final boolean isStudent;
    private final boolean isValidStudent;
    private final PartnerSubscriptionInfo partnerSubscriptionInfo;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<UserInfo> CREATOR = new Creator();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/data/subscription/UserInfo$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/data/subscription/UserInfo;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<UserInfo> serializer() {
            return UserInfo$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Creator implements Parcelable.Creator<UserInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserInfo createFromParcel(Parcel parcel) {
            C19981l.m26525g(parcel, "parcel");
            return new UserInfo(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() == 0 ? null : PartnerSubscriptionInfo.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserInfo[] newArray(int i10) {
            return new UserInfo[i10];
        }
    }

    public UserInfo() {
        this(false, false, false, (PartnerSubscriptionInfo) null, 15, (C19976g) null);
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(UserInfo self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.isEligibleForFreeTrial) {
            output.mo3462y(serialDesc, 0, self.isEligibleForFreeTrial);
        }
        if (output.mo24452u0(serialDesc) || self.isStudent) {
            output.mo3462y(serialDesc, 1, self.isStudent);
        }
        if (output.mo24452u0(serialDesc) || self.isValidStudent) {
            output.mo3462y(serialDesc, 2, self.isValidStudent);
        }
        if (!output.mo24452u0(serialDesc) && self.partnerSubscriptionInfo == null) {
            return;
        }
        output.mo3434Z(serialDesc, 3, PartnerSubscriptionInfo$$serializer.INSTANCE, self.partnerSubscriptionInfo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final PartnerSubscriptionInfo getPartnerSubscriptionInfo() {
        return this.partnerSubscriptionInfo;
    }

    /* JADX INFO: renamed from: isEligibleForFreeTrial, reason: from getter */
    public final boolean getIsEligibleForFreeTrial() {
        return this.isEligibleForFreeTrial;
    }

    /* JADX INFO: renamed from: isStudent, reason: from getter */
    public final boolean getIsStudent() {
        return this.isStudent;
    }

    /* JADX INFO: renamed from: isValidStudent, reason: from getter */
    public final boolean getIsValidStudent() {
        return this.isValidStudent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        C19981l.m26525g(dest, "dest");
        dest.writeInt(this.isEligibleForFreeTrial ? 1 : 0);
        dest.writeInt(this.isStudent ? 1 : 0);
        dest.writeInt(this.isValidStudent ? 1 : 0);
        PartnerSubscriptionInfo partnerSubscriptionInfo = this.partnerSubscriptionInfo;
        if (partnerSubscriptionInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            partnerSubscriptionInfo.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ UserInfo(int i10, boolean z10, boolean z11, boolean z12, PartnerSubscriptionInfo partnerSubscriptionInfo, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.isEligibleForFreeTrial = false;
        } else {
            this.isEligibleForFreeTrial = z10;
        }
        if ((i10 & 2) == 0) {
            this.isStudent = false;
        } else {
            this.isStudent = z11;
        }
        if ((i10 & 4) == 0) {
            this.isValidStudent = false;
        } else {
            this.isValidStudent = z12;
        }
        if ((i10 & 8) == 0) {
            this.partnerSubscriptionInfo = null;
        } else {
            this.partnerSubscriptionInfo = partnerSubscriptionInfo;
        }
    }

    public UserInfo(boolean z10, boolean z11, boolean z12, PartnerSubscriptionInfo partnerSubscriptionInfo) {
        this.isEligibleForFreeTrial = z10;
        this.isStudent = z11;
        this.isValidStudent = z12;
        this.partnerSubscriptionInfo = partnerSubscriptionInfo;
    }

    public /* synthetic */ UserInfo(boolean z10, boolean z11, boolean z12, PartnerSubscriptionInfo partnerSubscriptionInfo, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? null : partnerSubscriptionInfo);
    }

    public static /* synthetic */ void getPartnerSubscriptionInfo$annotations() {
    }
}
