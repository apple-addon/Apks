package com.apple.android.music.replayinapp.data;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b!\u0010\u0016Jd\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0018J\u0010\u0010%\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b%\u0010\u0016J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b.\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b1\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b3\u0010\u0016R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b5\u0010 R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b6\u0010\u0016¨\u00067"}, d2 = {"Lcom/apple/android/music/replayinapp/data/ReplayRoomData;", "Landroid/os/Parcelable;", "", "viewId", "path", "entityType", "tabId", "Lcom/apple/android/music/replayinapp/a;", "assetKind", "", "selectedYear", "selectedMonth", "shelfIndex", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILjava/lang/Integer;I)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lcom/apple/android/music/replayinapp/a;", "component6", "component7", "()Ljava/lang/Integer;", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILjava/lang/Integer;I)Lcom/apple/android/music/replayinapp/data/ReplayRoomData;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getViewId", "getPath", "getEntityType", "getTabId", "Lcom/apple/android/music/replayinapp/a;", "getAssetKind", "I", "getSelectedYear", "Ljava/lang/Integer;", "getSelectedMonth", "getShelfIndex", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplayRoomData implements android.os.Parcelable {
    public static final int $stable = 0;
    public static final android.os.Parcelable.Creator<com.apple.android.music.replayinapp.data.ReplayRoomData> CREATOR = null;
    private final com.apple.android.music.replayinapp.a assetKind;
    private final java.lang.String entityType;
    private final java.lang.String path;
    private final java.lang.Integer selectedMonth;
    private final int selectedYear;
    private final int shelfIndex;
    private final java.lang.String tabId;
    private final java.lang.String viewId;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.os.Parcelable.Creator<com.apple.android.music.replayinapp.data.ReplayRoomData> {
        @Override // android.os.Parcelable.Creator
        public final com.apple.android.music.replayinapp.data.ReplayRoomData createFromParcel(android.os.Parcel r10) {
                r9 = this;
                java.lang.String r9 = "parcel"
                kotlin.jvm.internal.l.g(r10, r9)
                com.apple.android.music.replayinapp.data.ReplayRoomData r0 = new com.apple.android.music.replayinapp.data.ReplayRoomData
                java.lang.String r1 = r10.readString()
                java.lang.String r2 = r10.readString()
                java.lang.String r3 = r10.readString()
                java.lang.String r4 = r10.readString()
                int r9 = r10.readInt()
                r5 = 0
                if (r9 != 0) goto L20
                r9 = r5
                goto L28
            L20:
                java.lang.String r9 = r10.readString()
                com.apple.android.music.replayinapp.a r9 = com.apple.android.music.replayinapp.a.valueOf(r9)
            L28:
                int r6 = r10.readInt()
                int r7 = r10.readInt()
                if (r7 != 0) goto L34
            L32:
                r7 = r5
                goto L3d
            L34:
                int r5 = r10.readInt()
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                goto L32
            L3d:
                int r8 = r10.readInt()
                r5 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final com.apple.android.music.replayinapp.data.ReplayRoomData[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.replayinapp.data.ReplayRoomData[] r0 = new com.apple.android.music.replayinapp.data.ReplayRoomData[r1]
                return r0
        }
    }

    static {
            com.apple.android.music.replayinapp.data.ReplayRoomData$a r0 = new com.apple.android.music.replayinapp.data.ReplayRoomData$a
            r0.<init>()
            com.apple.android.music.replayinapp.data.ReplayRoomData.CREATOR = r0
            return
    }

    public ReplayRoomData(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.replayinapp.a r6, int r7, java.lang.Integer r8, int r9) {
            r1 = this;
            java.lang.String r0 = "viewId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "path"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "entityType"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.viewId = r2
            r1.path = r3
            r1.entityType = r4
            r1.tabId = r5
            r1.assetKind = r6
            r1.selectedYear = r7
            r1.selectedMonth = r8
            r1.shelfIndex = r9
            return
    }

    public static /* synthetic */ com.apple.android.music.replayinapp.data.ReplayRoomData copy$default(com.apple.android.music.replayinapp.data.ReplayRoomData r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, com.apple.android.music.replayinapp.a r5, int r6, java.lang.Integer r7, int r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto L6
            java.lang.String r1 = r0.viewId
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            java.lang.String r2 = r0.path
        Lc:
            r10 = r9 & 4
            if (r10 == 0) goto L12
            java.lang.String r3 = r0.entityType
        L12:
            r10 = r9 & 8
            if (r10 == 0) goto L18
            java.lang.String r4 = r0.tabId
        L18:
            r10 = r9 & 16
            if (r10 == 0) goto L1e
            com.apple.android.music.replayinapp.a r5 = r0.assetKind
        L1e:
            r10 = r9 & 32
            if (r10 == 0) goto L24
            int r6 = r0.selectedYear
        L24:
            r10 = r9 & 64
            if (r10 == 0) goto L2a
            java.lang.Integer r7 = r0.selectedMonth
        L2a:
            r9 = r9 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L30
            int r8 = r0.shelfIndex
        L30:
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            r2 = r0
            com.apple.android.music.replayinapp.data.ReplayRoomData r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.viewId
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.path
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.entityType
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.tabId
            return r0
    }

    public final com.apple.android.music.replayinapp.a component5() {
            r0 = this;
            com.apple.android.music.replayinapp.a r0 = r0.assetKind
            return r0
    }

    public final int component6() {
            r0 = this;
            int r0 = r0.selectedYear
            return r0
    }

    public final java.lang.Integer component7() {
            r0 = this;
            java.lang.Integer r0 = r0.selectedMonth
            return r0
    }

    public final int component8() {
            r0 = this;
            int r0 = r0.shelfIndex
            return r0
    }

    public final com.apple.android.music.replayinapp.data.ReplayRoomData copy(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, com.apple.android.music.replayinapp.a r14, int r15, java.lang.Integer r16, int r17) {
            r9 = this;
            java.lang.String r9 = "viewId"
            kotlin.jvm.internal.l.g(r10, r9)
            java.lang.String r9 = "path"
            kotlin.jvm.internal.l.g(r11, r9)
            java.lang.String r9 = "entityType"
            kotlin.jvm.internal.l.g(r12, r9)
            java.lang.String r9 = "tabId"
            kotlin.jvm.internal.l.g(r13, r9)
            com.apple.android.music.replayinapp.data.ReplayRoomData r0 = new com.apple.android.music.replayinapp.data.ReplayRoomData
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.replayinapp.data.ReplayRoomData
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.replayinapp.data.ReplayRoomData r5 = (com.apple.android.music.replayinapp.data.ReplayRoomData) r5
            java.lang.String r1 = r4.viewId
            java.lang.String r3 = r5.viewId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.path
            java.lang.String r3 = r5.path
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.entityType
            java.lang.String r3 = r5.entityType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.tabId
            java.lang.String r3 = r5.tabId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            com.apple.android.music.replayinapp.a r1 = r4.assetKind
            com.apple.android.music.replayinapp.a r3 = r5.assetKind
            if (r1 == r3) goto L3f
            return r2
        L3f:
            int r1 = r4.selectedYear
            int r3 = r5.selectedYear
            if (r1 == r3) goto L46
            return r2
        L46:
            java.lang.Integer r1 = r4.selectedMonth
            java.lang.Integer r3 = r5.selectedMonth
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L51
            return r2
        L51:
            int r4 = r4.shelfIndex
            int r5 = r5.shelfIndex
            if (r4 == r5) goto L58
            return r2
        L58:
            return r0
    }

    public final com.apple.android.music.replayinapp.a getAssetKind() {
            r0 = this;
            com.apple.android.music.replayinapp.a r0 = r0.assetKind
            return r0
    }

    public final java.lang.String getEntityType() {
            r0 = this;
            java.lang.String r0 = r0.entityType
            return r0
    }

    public final java.lang.String getPath() {
            r0 = this;
            java.lang.String r0 = r0.path
            return r0
    }

    public final java.lang.Integer getSelectedMonth() {
            r0 = this;
            java.lang.Integer r0 = r0.selectedMonth
            return r0
    }

    public final int getSelectedYear() {
            r0 = this;
            int r0 = r0.selectedYear
            return r0
    }

    public final int getShelfIndex() {
            r0 = this;
            int r0 = r0.shelfIndex
            return r0
    }

    public final java.lang.String getTabId() {
            r0 = this;
            java.lang.String r0 = r0.tabId
            return r0
    }

    public final java.lang.String getViewId() {
            r0 = this;
            java.lang.String r0 = r0.viewId
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.viewId
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.path
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r4.entityType
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r4.tabId
            int r0 = J3.C.a(r0, r1, r2)
            com.apple.android.music.replayinapp.a r2 = r4.assetKind
            r3 = 0
            if (r2 != 0) goto L22
            r2 = r3
            goto L26
        L22:
            int r2 = r2.hashCode()
        L26:
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r2 = r4.selectedYear
            int r0 = I.W.a(r2, r0, r1)
            java.lang.Integer r2 = r4.selectedMonth
            if (r2 != 0) goto L33
            goto L37
        L33:
            int r3 = r2.hashCode()
        L37:
            int r0 = r0 + r3
            int r0 = r0 * r1
            int r4 = r4.shelfIndex
            int r4 = java.lang.Integer.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public java.lang.String toString() {
            r10 = this;
            java.lang.String r0 = r10.viewId
            java.lang.String r1 = r10.path
            java.lang.String r2 = r10.entityType
            java.lang.String r3 = r10.tabId
            com.apple.android.music.replayinapp.a r4 = r10.assetKind
            int r5 = r10.selectedYear
            java.lang.Integer r6 = r10.selectedMonth
            int r10 = r10.shelfIndex
            java.lang.String r7 = "ReplayRoomData(viewId="
            java.lang.String r8 = ", path="
            java.lang.String r9 = ", entityType="
            java.lang.StringBuilder r0 = A6.m.b(r7, r0, r8, r1, r9)
            java.lang.String r1 = ", tabId="
            java.lang.String r7 = ", assetKind="
            G4.A.c(r0, r2, r1, r3, r7)
            r0.append(r4)
            java.lang.String r1 = ", selectedYear="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = ", selectedMonth="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r1 = ", shelfIndex="
            r0.append(r1)
            r0.append(r10)
            java.lang.String r10 = ")"
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            return r10
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            java.lang.String r4 = "dest"
            kotlin.jvm.internal.l.g(r3, r4)
            java.lang.String r4 = r2.viewId
            r3.writeString(r4)
            java.lang.String r4 = r2.path
            r3.writeString(r4)
            java.lang.String r4 = r2.entityType
            r3.writeString(r4)
            java.lang.String r4 = r2.tabId
            r3.writeString(r4)
            com.apple.android.music.replayinapp.a r4 = r2.assetKind
            r0 = 1
            r1 = 0
            if (r4 != 0) goto L23
            r3.writeInt(r1)
            goto L2d
        L23:
            r3.writeInt(r0)
            java.lang.String r4 = r4.name()
            r3.writeString(r4)
        L2d:
            int r4 = r2.selectedYear
            r3.writeInt(r4)
            java.lang.Integer r4 = r2.selectedMonth
            if (r4 != 0) goto L3a
            r3.writeInt(r1)
            goto L44
        L3a:
            r3.writeInt(r0)
            int r4 = r4.intValue()
            r3.writeInt(r4)
        L44:
            int r2 = r2.shelfIndex
            r3.writeInt(r2)
            return
    }
}
