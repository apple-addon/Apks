package com.apple.android.music.data.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 92\u00020\u0001:\u0002:9BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fBO\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\r¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b'\u0010&J\u0010\u0010(\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b(\u0010&J\u0010\u0010)\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b)\u0010*JP\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010#J\u0010\u0010.\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b.\u0010!J\u001a\u00101\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b1\u00102R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u0010#R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00103\u001a\u0004\b5\u0010#R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00106\u001a\u0004\b\u0006\u0010&R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b\u0007\u0010&R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b\b\u0010&R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00107\u001a\u0004\b8\u0010*¨\u0006;"}, d2 = {"Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "Landroid/os/Parcelable;", "", "currentSkuId", "renewingSkuId", "", "isAutoRenewing", "isActive", "isOnFreeTrial", "", "expireDateMillis", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZJ)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;ZZZJLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;Lek/b;Ldk/e;)V", "write$Self", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "component5", "component6", "()J", "copy", "(Ljava/lang/String;Ljava/lang/String;ZZZJ)Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCurrentSkuId", "getRenewingSkuId", "Z", "J", "getExpireDateMillis", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class PartnerSubscriptionInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.apple.android.music.data.subscription.PartnerSubscriptionInfo> CREATOR = null;
    public static final com.apple.android.music.data.subscription.PartnerSubscriptionInfo.Companion Companion = null;
    private final java.lang.String currentSkuId;
    private final long expireDateMillis;
    private final boolean isActive;
    private final boolean isAutoRenewing;
    private final boolean isOnFreeTrial;
    private final java.lang.String renewingSkuId;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.data.subscription.PartnerSubscriptionInfo> serializer() {
                r0 = this;
                com.apple.android.music.data.subscription.PartnerSubscriptionInfo$$serializer r0 = com.apple.android.music.data.subscription.PartnerSubscriptionInfo$$serializer.INSTANCE
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements android.os.Parcelable.Creator<com.apple.android.music.data.subscription.PartnerSubscriptionInfo> {
        public Creator() {
                r0 = this;
                r0.<init>()
                return
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final com.apple.android.music.data.subscription.PartnerSubscriptionInfo createFromParcel(android.os.Parcel r9) {
                r8 = this;
                java.lang.String r8 = "parcel"
                kotlin.jvm.internal.l.g(r9, r8)
                com.apple.android.music.data.subscription.PartnerSubscriptionInfo r0 = new com.apple.android.music.data.subscription.PartnerSubscriptionInfo
                java.lang.String r1 = r9.readString()
                java.lang.String r2 = r9.readString()
                int r8 = r9.readInt()
                r3 = 0
                r4 = 1
                if (r8 == 0) goto L1a
                r8 = r3
                r3 = r4
                goto L1b
            L1a:
                r8 = r3
            L1b:
                int r5 = r9.readInt()
                if (r5 == 0) goto L23
                r5 = r4
                goto L25
            L23:
                r5 = r4
                r4 = r8
            L25:
                int r6 = r9.readInt()
                if (r6 == 0) goto L2c
                goto L2d
            L2c:
                r5 = r8
            L2d:
                long r6 = r9.readLong()
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ com.apple.android.music.data.subscription.PartnerSubscriptionInfo createFromParcel(android.os.Parcel r1) {
                r0 = this;
                com.apple.android.music.data.subscription.PartnerSubscriptionInfo r0 = r0.createFromParcel(r1)
                return r0
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final com.apple.android.music.data.subscription.PartnerSubscriptionInfo[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.data.subscription.PartnerSubscriptionInfo[] r0 = new com.apple.android.music.data.subscription.PartnerSubscriptionInfo[r1]
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ com.apple.android.music.data.subscription.PartnerSubscriptionInfo[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.data.subscription.PartnerSubscriptionInfo[] r0 = r0.newArray(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo$Companion r0 = new com.apple.android.music.data.subscription.PartnerSubscriptionInfo$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo.Companion = r0
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo$Creator r0 = new com.apple.android.music.data.subscription.PartnerSubscriptionInfo$Creator
            r0.<init>()
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo.CREATOR = r0
            return
    }

    public PartnerSubscriptionInfo() {
            r10 = this;
            r8 = 63
            r9 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9)
            return
    }

    public /* synthetic */ PartnerSubscriptionInfo(int r2, java.lang.String r3, java.lang.String r4, boolean r5, boolean r6, boolean r7, long r8, fk.k0 r10) {
            r1 = this;
            r1.<init>()
            r10 = r2 & 1
            r0 = 0
            if (r10 != 0) goto Lb
            r1.currentSkuId = r0
            goto Ld
        Lb:
            r1.currentSkuId = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.renewingSkuId = r0
            goto L16
        L14:
            r1.renewingSkuId = r4
        L16:
            r3 = r2 & 4
            r4 = 0
            if (r3 != 0) goto L1e
            r1.isAutoRenewing = r4
            goto L20
        L1e:
            r1.isAutoRenewing = r5
        L20:
            r3 = r2 & 8
            if (r3 != 0) goto L27
            r1.isActive = r4
            goto L29
        L27:
            r1.isActive = r6
        L29:
            r3 = r2 & 16
            if (r3 != 0) goto L30
            r1.isOnFreeTrial = r4
            goto L32
        L30:
            r1.isOnFreeTrial = r7
        L32:
            r2 = r2 & 32
            if (r2 != 0) goto L3b
            r2 = 0
            r1.expireDateMillis = r2
            return
        L3b:
            r1.expireDateMillis = r8
            return
    }

    public PartnerSubscriptionInfo(java.lang.String r1, java.lang.String r2, boolean r3, boolean r4, boolean r5, long r6) {
            r0 = this;
            r0.<init>()
            r0.currentSkuId = r1
            r0.renewingSkuId = r2
            r0.isAutoRenewing = r3
            r0.isActive = r4
            r0.isOnFreeTrial = r5
            r0.expireDateMillis = r6
            return
    }

    public /* synthetic */ PartnerSubscriptionInfo(java.lang.String r2, java.lang.String r3, boolean r4, boolean r5, boolean r6, long r7, int r9, kotlin.jvm.internal.C5263g r10) {
            r1 = this;
            r10 = r9 & 1
            r0 = 0
            if (r10 == 0) goto L6
            r2 = r0
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lb
            r3 = r0
        Lb:
            r10 = r9 & 4
            r0 = 0
            if (r10 == 0) goto L11
            r4 = r0
        L11:
            r10 = r9 & 8
            if (r10 == 0) goto L16
            r5 = r0
        L16:
            r10 = r9 & 16
            if (r10 == 0) goto L1b
            r6 = r0
        L1b:
            r9 = r9 & 32
            if (r9 == 0) goto L21
            r7 = 0
        L21:
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ com.apple.android.music.data.subscription.PartnerSubscriptionInfo copy$default(com.apple.android.music.data.subscription.PartnerSubscriptionInfo r0, java.lang.String r1, java.lang.String r2, boolean r3, boolean r4, boolean r5, long r6, int r8, java.lang.Object r9) {
            r9 = r8 & 1
            if (r9 == 0) goto L6
            java.lang.String r1 = r0.currentSkuId
        L6:
            r9 = r8 & 2
            if (r9 == 0) goto Lc
            java.lang.String r2 = r0.renewingSkuId
        Lc:
            r9 = r8 & 4
            if (r9 == 0) goto L12
            boolean r3 = r0.isAutoRenewing
        L12:
            r9 = r8 & 8
            if (r9 == 0) goto L18
            boolean r4 = r0.isActive
        L18:
            r9 = r8 & 16
            if (r9 == 0) goto L1e
            boolean r5 = r0.isOnFreeTrial
        L1e:
            r8 = r8 & 32
            if (r8 == 0) goto L24
            long r6 = r0.expireDateMillis
        L24:
            r8 = r6
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo r0 = r2.copy(r3, r4, r5, r6, r7, r8)
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.data.subscription.PartnerSubscriptionInfo r4, ek.b r5, p088dk.e r6) {
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r4.currentSkuId
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r4.currentSkuId
            r2 = 0
            r5.Z(r6, r2, r0, r1)
        L13:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r4.renewingSkuId
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r4.renewingSkuId
            r2 = 1
            r5.Z(r6, r2, r0, r1)
        L26:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            boolean r0 = r4.isAutoRenewing
            if (r0 == 0) goto L37
        L31:
            boolean r0 = r4.isAutoRenewing
            r1 = 2
            r5.y(r6, r1, r0)
        L37:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L3e
            goto L42
        L3e:
            boolean r0 = r4.isActive
            if (r0 == 0) goto L48
        L42:
            boolean r0 = r4.isActive
            r1 = 3
            r5.y(r6, r1, r0)
        L48:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L4f
            goto L53
        L4f:
            boolean r0 = r4.isOnFreeTrial
            if (r0 == 0) goto L59
        L53:
            boolean r0 = r4.isOnFreeTrial
            r1 = 4
            r5.y(r6, r1, r0)
        L59:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L60
            goto L68
        L60:
            long r0 = r4.expireDateMillis
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L6e
        L68:
            long r0 = r4.expireDateMillis
            r4 = 5
            r5.S(r6, r4, r0)
        L6e:
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.currentSkuId
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.renewingSkuId
            return r0
    }

    public final boolean component3() {
            r0 = this;
            boolean r0 = r0.isAutoRenewing
            return r0
    }

    public final boolean component4() {
            r0 = this;
            boolean r0 = r0.isActive
            return r0
    }

    public final boolean component5() {
            r0 = this;
            boolean r0 = r0.isOnFreeTrial
            return r0
    }

    public final long component6() {
            r2 = this;
            long r0 = r2.expireDateMillis
            return r0
    }

    public final com.apple.android.music.data.subscription.PartnerSubscriptionInfo copy(java.lang.String r1, java.lang.String r2, boolean r3, boolean r4, boolean r5, long r6) {
            r0 = this;
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo r0 = new com.apple.android.music.data.subscription.PartnerSubscriptionInfo
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.apple.android.music.data.subscription.PartnerSubscriptionInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo r6 = (com.apple.android.music.data.subscription.PartnerSubscriptionInfo) r6
            java.lang.String r1 = r5.currentSkuId
            java.lang.String r3 = r6.currentSkuId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r5.renewingSkuId
            java.lang.String r3 = r6.renewingSkuId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            boolean r1 = r5.isAutoRenewing
            boolean r3 = r6.isAutoRenewing
            if (r1 == r3) goto L29
            return r2
        L29:
            boolean r1 = r5.isActive
            boolean r3 = r6.isActive
            if (r1 == r3) goto L30
            return r2
        L30:
            boolean r1 = r5.isOnFreeTrial
            boolean r3 = r6.isOnFreeTrial
            if (r1 == r3) goto L37
            return r2
        L37:
            long r3 = r5.expireDateMillis
            long r5 = r6.expireDateMillis
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L40
            return r2
        L40:
            return r0
    }

    public final java.lang.String getCurrentSkuId() {
            r0 = this;
            java.lang.String r0 = r0.currentSkuId
            return r0
    }

    public final long getExpireDateMillis() {
            r2 = this;
            long r0 = r2.expireDateMillis
            return r0
    }

    public final java.lang.String getRenewingSkuId() {
            r0 = this;
            java.lang.String r0 = r0.renewingSkuId
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.currentSkuId
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            r2 = 31
            int r0 = r0 * r2
            java.lang.String r3 = r4.renewingSkuId
            if (r3 != 0) goto L13
            goto L17
        L13:
            int r1 = r3.hashCode()
        L17:
            int r0 = r0 + r1
            int r0 = r0 * r2
            boolean r1 = r4.isAutoRenewing
            int r0 = F9.j.b(r0, r2, r1)
            boolean r1 = r4.isActive
            int r0 = F9.j.b(r0, r2, r1)
            boolean r1 = r4.isOnFreeTrial
            int r0 = F9.j.b(r0, r2, r1)
            long r1 = r4.expireDateMillis
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }

    public final boolean isActive() {
            r0 = this;
            boolean r0 = r0.isActive
            return r0
    }

    public final boolean isAutoRenewing() {
            r0 = this;
            boolean r0 = r0.isAutoRenewing
            return r0
    }

    public final boolean isOnFreeTrial() {
            r0 = this;
            boolean r0 = r0.isOnFreeTrial
            return r0
    }

    public java.lang.String toString() {
            r9 = this;
            java.lang.String r0 = r9.currentSkuId
            java.lang.String r1 = r9.renewingSkuId
            boolean r2 = r9.isAutoRenewing
            boolean r3 = r9.isActive
            boolean r4 = r9.isOnFreeTrial
            long r5 = r9.expireDateMillis
            java.lang.String r9 = "PartnerSubscriptionInfo(currentSkuId="
            java.lang.String r7 = ", renewingSkuId="
            java.lang.String r8 = ", isAutoRenewing="
            java.lang.StringBuilder r9 = A6.m.b(r9, r0, r7, r1, r8)
            r9.append(r2)
            java.lang.String r0 = ", isActive="
            r9.append(r0)
            r9.append(r3)
            java.lang.String r0 = ", isOnFreeTrial="
            r9.append(r0)
            r9.append(r4)
            java.lang.String r0 = ", expireDateMillis="
            r9.append(r0)
            r9.append(r5)
            java.lang.String r0 = ")"
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            return r9
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            java.lang.String r4 = "dest"
            kotlin.jvm.internal.l.g(r3, r4)
            java.lang.String r4 = r2.currentSkuId
            r3.writeString(r4)
            java.lang.String r4 = r2.renewingSkuId
            r3.writeString(r4)
            boolean r4 = r2.isAutoRenewing
            r3.writeInt(r4)
            boolean r4 = r2.isActive
            r3.writeInt(r4)
            boolean r4 = r2.isOnFreeTrial
            r3.writeInt(r4)
            long r0 = r2.expireDateMillis
            r3.writeLong(r0)
            return
    }
}
