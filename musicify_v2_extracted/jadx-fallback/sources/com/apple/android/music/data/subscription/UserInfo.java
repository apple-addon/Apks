package com.apple.android.music.data.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002'&B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB=\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b\u0003\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b\u0004\u0010 R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\u0005\u0010 R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010!\u0012\u0004\b$\u0010%\u001a\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lcom/apple/android/music/data/subscription/UserInfo;", "Landroid/os/Parcelable;", "", "isEligibleForFreeTrial", "isStudent", "isValidStudent", "Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "partnerSubscriptionInfo", "<init>", "(ZZZLcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IZZZLcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/data/subscription/UserInfo;Lek/b;Ldk/e;)V", "write$Self", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Z", "()Z", "Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "getPartnerSubscriptionInfo", "()Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "getPartnerSubscriptionInfo$annotations", "()V", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class UserInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.apple.android.music.data.subscription.UserInfo> CREATOR = null;
    public static final com.apple.android.music.data.subscription.UserInfo.Companion Companion = null;
    private final boolean isEligibleForFreeTrial;
    private final boolean isStudent;
    private final boolean isValidStudent;
    private final com.apple.android.music.data.subscription.PartnerSubscriptionInfo partnerSubscriptionInfo;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/subscription/UserInfo$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/data/subscription/UserInfo;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.data.subscription.UserInfo> serializer() {
                r0 = this;
                com.apple.android.music.data.subscription.UserInfo$$serializer r0 = com.apple.android.music.data.subscription.UserInfo$$serializer.INSTANCE
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements android.os.Parcelable.Creator<com.apple.android.music.data.subscription.UserInfo> {
        public Creator() {
                r0 = this;
                r0.<init>()
                return
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final com.apple.android.music.data.subscription.UserInfo createFromParcel(android.os.Parcel r6) {
                r5 = this;
                java.lang.String r5 = "parcel"
                kotlin.jvm.internal.l.g(r6, r5)
                com.apple.android.music.data.subscription.UserInfo r5 = new com.apple.android.music.data.subscription.UserInfo
                int r0 = r6.readInt()
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L11
                r0 = r2
                goto L12
            L11:
                r0 = r1
            L12:
                int r3 = r6.readInt()
                if (r3 == 0) goto L1a
                r3 = r2
                goto L1b
            L1a:
                r3 = r1
            L1b:
                int r4 = r6.readInt()
                if (r4 == 0) goto L22
                r1 = r2
            L22:
                int r2 = r6.readInt()
                if (r2 != 0) goto L2a
                r6 = 0
                goto L30
            L2a:
                android.os.Parcelable$Creator<com.apple.android.music.data.subscription.PartnerSubscriptionInfo> r2 = com.apple.android.music.data.subscription.PartnerSubscriptionInfo.CREATOR
                java.lang.Object r6 = r2.createFromParcel(r6)
            L30:
                com.apple.android.music.data.subscription.PartnerSubscriptionInfo r6 = (com.apple.android.music.data.subscription.PartnerSubscriptionInfo) r6
                r5.<init>(r0, r3, r1, r6)
                return r5
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ com.apple.android.music.data.subscription.UserInfo createFromParcel(android.os.Parcel r1) {
                r0 = this;
                com.apple.android.music.data.subscription.UserInfo r0 = r0.createFromParcel(r1)
                return r0
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final com.apple.android.music.data.subscription.UserInfo[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.data.subscription.UserInfo[] r0 = new com.apple.android.music.data.subscription.UserInfo[r1]
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ com.apple.android.music.data.subscription.UserInfo[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.data.subscription.UserInfo[] r0 = r0.newArray(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.data.subscription.UserInfo$Companion r0 = new com.apple.android.music.data.subscription.UserInfo$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.data.subscription.UserInfo.Companion = r0
            com.apple.android.music.data.subscription.UserInfo$Creator r0 = new com.apple.android.music.data.subscription.UserInfo$Creator
            r0.<init>()
            com.apple.android.music.data.subscription.UserInfo.CREATOR = r0
            return
    }

    public UserInfo() {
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

    public /* synthetic */ UserInfo(int r2, boolean r3, boolean r4, boolean r5, com.apple.android.music.data.subscription.PartnerSubscriptionInfo r6, fk.k0 r7) {
            r1 = this;
            r1.<init>()
            r7 = r2 & 1
            r0 = 0
            if (r7 != 0) goto Lb
            r1.isEligibleForFreeTrial = r0
            goto Ld
        Lb:
            r1.isEligibleForFreeTrial = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.isStudent = r0
            goto L16
        L14:
            r1.isStudent = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.isValidStudent = r0
            goto L1f
        L1d:
            r1.isValidStudent = r5
        L1f:
            r2 = r2 & 8
            if (r2 != 0) goto L27
            r2 = 0
            r1.partnerSubscriptionInfo = r2
            return
        L27:
            r1.partnerSubscriptionInfo = r6
            return
    }

    public UserInfo(boolean r1, boolean r2, boolean r3, com.apple.android.music.data.subscription.PartnerSubscriptionInfo r4) {
            r0 = this;
            r0.<init>()
            r0.isEligibleForFreeTrial = r1
            r0.isStudent = r2
            r0.isValidStudent = r3
            r0.partnerSubscriptionInfo = r4
            return
    }

    public /* synthetic */ UserInfo(boolean r2, boolean r3, boolean r4, com.apple.android.music.data.subscription.PartnerSubscriptionInfo r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = 0
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void getPartnerSubscriptionInfo$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.data.subscription.UserInfo r2, ek.b r3, p088dk.e r4) {
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            boolean r0 = r2.isEligibleForFreeTrial
            if (r0 == 0) goto L11
        Lb:
            boolean r0 = r2.isEligibleForFreeTrial
            r1 = 0
            r3.y(r4, r1, r0)
        L11:
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L18
            goto L1c
        L18:
            boolean r0 = r2.isStudent
            if (r0 == 0) goto L22
        L1c:
            boolean r0 = r2.isStudent
            r1 = 1
            r3.y(r4, r1, r0)
        L22:
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L29
            goto L2d
        L29:
            boolean r0 = r2.isValidStudent
            if (r0 == 0) goto L33
        L2d:
            boolean r0 = r2.isValidStudent
            r1 = 2
            r3.y(r4, r1, r0)
        L33:
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L3a
            goto L3e
        L3a:
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo r0 = r2.partnerSubscriptionInfo
            if (r0 == 0) goto L46
        L3e:
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo$$serializer r0 = com.apple.android.music.data.subscription.PartnerSubscriptionInfo$$serializer.INSTANCE
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo r2 = r2.partnerSubscriptionInfo
            r1 = 3
            r3.Z(r4, r1, r0, r2)
        L46:
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final com.apple.android.music.data.subscription.PartnerSubscriptionInfo getPartnerSubscriptionInfo() {
            r0 = this;
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo r0 = r0.partnerSubscriptionInfo
            return r0
    }

    public final boolean isEligibleForFreeTrial() {
            r0 = this;
            boolean r0 = r0.isEligibleForFreeTrial
            return r0
    }

    public final boolean isStudent() {
            r0 = this;
            boolean r0 = r0.isStudent
            return r0
    }

    public final boolean isValidStudent() {
            r0 = this;
            boolean r0 = r0.isValidStudent
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            java.lang.String r0 = "dest"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.isEligibleForFreeTrial
            r2.writeInt(r0)
            boolean r0 = r1.isStudent
            r2.writeInt(r0)
            boolean r0 = r1.isValidStudent
            r2.writeInt(r0)
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo r1 = r1.partnerSubscriptionInfo
            if (r1 != 0) goto L1d
            r1 = 0
            r2.writeInt(r1)
            return
        L1d:
            r0 = 1
            r2.writeInt(r0)
            r1.writeToParcel(r2, r3)
            return
    }
}
