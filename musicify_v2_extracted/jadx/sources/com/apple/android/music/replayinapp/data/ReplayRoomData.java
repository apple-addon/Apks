package com.apple.android.music.replayinapp.data;

import A6.m;
import G4.A;
import I.W;
import J3.C;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b!\u0010\u0016Jd\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0018J\u0010\u0010%\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b%\u0010\u0016J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b.\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b1\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b3\u0010\u0016R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b5\u0010 R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b6\u0010\u0016¨\u00067"}, d2 = {"Lcom/apple/android/music/replayinapp/data/ReplayRoomData;", "Landroid/os/Parcelable;", "", "viewId", "path", "entityType", "tabId", "Lcom/apple/android/music/replayinapp/a;", "assetKind", "", "selectedYear", "selectedMonth", "shelfIndex", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILjava/lang/Integer;I)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lcom/apple/android/music/replayinapp/a;", "component6", "component7", "()Ljava/lang/Integer;", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILjava/lang/Integer;I)Lcom/apple/android/music/replayinapp/data/ReplayRoomData;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getViewId", "getPath", "getEntityType", "getTabId", "Lcom/apple/android/music/replayinapp/a;", "getAssetKind", "I", "getSelectedYear", "Ljava/lang/Integer;", "getSelectedMonth", "getShelfIndex", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReplayRoomData implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<ReplayRoomData> CREATOR = new a();
    private final com.apple.android.music.replayinapp.a assetKind;
    private final String entityType;
    private final String path;
    private final Integer selectedMonth;
    private final int selectedYear;
    private final int shelfIndex;
    private final String tabId;
    private final String viewId;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<ReplayRoomData> {
        @Override // android.os.Parcelable.Creator
        public final ReplayRoomData createFromParcel(Parcel parcel) {
            l.g(parcel, "parcel");
            return new ReplayRoomData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : com.apple.android.music.replayinapp.a.valueOf(parcel.readString()), parcel.readInt(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final ReplayRoomData[] newArray(int i10) {
            return new ReplayRoomData[i10];
        }
    }

    public ReplayRoomData(String viewId, String path, String entityType, String tabId, com.apple.android.music.replayinapp.a aVar, int i10, Integer num, int i11) {
        l.g(viewId, "viewId");
        l.g(path, "path");
        l.g(entityType, "entityType");
        l.g(tabId, "tabId");
        this.viewId = viewId;
        this.path = path;
        this.entityType = entityType;
        this.tabId = tabId;
        this.assetKind = aVar;
        this.selectedYear = i10;
        this.selectedMonth = num;
        this.shelfIndex = i11;
    }

    public static /* synthetic */ ReplayRoomData copy$default(ReplayRoomData replayRoomData, String str, String str2, String str3, String str4, com.apple.android.music.replayinapp.a aVar, int i10, Integer num, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = replayRoomData.viewId;
        }
        if ((i12 & 2) != 0) {
            str2 = replayRoomData.path;
        }
        if ((i12 & 4) != 0) {
            str3 = replayRoomData.entityType;
        }
        if ((i12 & 8) != 0) {
            str4 = replayRoomData.tabId;
        }
        if ((i12 & 16) != 0) {
            aVar = replayRoomData.assetKind;
        }
        if ((i12 & 32) != 0) {
            i10 = replayRoomData.selectedYear;
        }
        if ((i12 & 64) != 0) {
            num = replayRoomData.selectedMonth;
        }
        if ((i12 & 128) != 0) {
            i11 = replayRoomData.shelfIndex;
        }
        Integer num2 = num;
        int i13 = i11;
        com.apple.android.music.replayinapp.a aVar2 = aVar;
        int i14 = i10;
        return replayRoomData.copy(str, str2, str3, str4, aVar2, i14, num2, i13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getViewId() {
        return this.viewId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTabId() {
        return this.tabId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final com.apple.android.music.replayinapp.a getAssetKind() {
        return this.assetKind;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSelectedYear() {
        return this.selectedYear;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getSelectedMonth() {
        return this.selectedMonth;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getShelfIndex() {
        return this.shelfIndex;
    }

    public final ReplayRoomData copy(String viewId, String path, String entityType, String tabId, com.apple.android.music.replayinapp.a assetKind, int selectedYear, Integer selectedMonth, int shelfIndex) {
        l.g(viewId, "viewId");
        l.g(path, "path");
        l.g(entityType, "entityType");
        l.g(tabId, "tabId");
        return new ReplayRoomData(viewId, path, entityType, tabId, assetKind, selectedYear, selectedMonth, shelfIndex);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplayRoomData)) {
            return false;
        }
        ReplayRoomData replayRoomData = (ReplayRoomData) other;
        return l.c(this.viewId, replayRoomData.viewId) && l.c(this.path, replayRoomData.path) && l.c(this.entityType, replayRoomData.entityType) && l.c(this.tabId, replayRoomData.tabId) && this.assetKind == replayRoomData.assetKind && this.selectedYear == replayRoomData.selectedYear && l.c(this.selectedMonth, replayRoomData.selectedMonth) && this.shelfIndex == replayRoomData.shelfIndex;
    }

    public final com.apple.android.music.replayinapp.a getAssetKind() {
        return this.assetKind;
    }

    public final String getEntityType() {
        return this.entityType;
    }

    public final String getPath() {
        return this.path;
    }

    public final Integer getSelectedMonth() {
        return this.selectedMonth;
    }

    public final int getSelectedYear() {
        return this.selectedYear;
    }

    public final int getShelfIndex() {
        return this.shelfIndex;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getViewId() {
        return this.viewId;
    }

    public int hashCode() {
        int iA = C.a(C.a(C.a(this.viewId.hashCode() * 31, 31, this.path), 31, this.entityType), 31, this.tabId);
        com.apple.android.music.replayinapp.a aVar = this.assetKind;
        int iA2 = W.a(this.selectedYear, (iA + (aVar == null ? 0 : aVar.hashCode())) * 31, 31);
        Integer num = this.selectedMonth;
        return Integer.hashCode(this.shelfIndex) + ((iA2 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.viewId;
        String str2 = this.path;
        String str3 = this.entityType;
        String str4 = this.tabId;
        com.apple.android.music.replayinapp.a aVar = this.assetKind;
        int i10 = this.selectedYear;
        Integer num = this.selectedMonth;
        int i11 = this.shelfIndex;
        StringBuilder sbB = m.b("ReplayRoomData(viewId=", str, ", path=", str2, ", entityType=");
        A.c(sbB, str3, ", tabId=", str4, ", assetKind=");
        sbB.append(aVar);
        sbB.append(", selectedYear=");
        sbB.append(i10);
        sbB.append(", selectedMonth=");
        sbB.append(num);
        sbB.append(", shelfIndex=");
        sbB.append(i11);
        sbB.append(")");
        return sbB.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        l.g(dest, "dest");
        dest.writeString(this.viewId);
        dest.writeString(this.path);
        dest.writeString(this.entityType);
        dest.writeString(this.tabId);
        com.apple.android.music.replayinapp.a aVar = this.assetKind;
        if (aVar == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(aVar.name());
        }
        dest.writeInt(this.selectedYear);
        Integer num = this.selectedMonth;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeInt(this.shelfIndex);
    }
}
