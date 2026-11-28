package com.apple.android.music.replayinapp.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.replayinapp.EnumC14507a;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p134G4.C1505A;
import p170I.C2084W;
import p195J3.C2448C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b!\u0010\u0016Jd\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0018J\u0010\u0010%\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b%\u0010\u0016J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b.\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b1\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b3\u0010\u0016R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b5\u0010 R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b6\u0010\u0016¨\u00067"}, m26487d2 = {"Lcom/apple/android/music/replayinapp/data/ReplayRoomData;", "Landroid/os/Parcelable;", "", "viewId", "path", "entityType", "tabId", "Lcom/apple/android/music/replayinapp/a;", "assetKind", "", "selectedYear", "selectedMonth", "shelfIndex", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILjava/lang/Integer;I)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lcom/apple/android/music/replayinapp/a;", "component6", "component7", "()Ljava/lang/Integer;", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILjava/lang/Integer;I)Lcom/apple/android/music/replayinapp/data/ReplayRoomData;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getViewId", "getPath", "getEntityType", "getTabId", "Lcom/apple/android/music/replayinapp/a;", "getAssetKind", "I", "getSelectedYear", "Ljava/lang/Integer;", "getSelectedMonth", "getShelfIndex", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ReplayRoomData implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<ReplayRoomData> CREATOR = new C14511a();
    private final EnumC14507a assetKind;
    private final String entityType;
    private final String path;
    private final Integer selectedMonth;
    private final int selectedYear;
    private final int shelfIndex;
    private final String tabId;
    private final String viewId;

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.data.ReplayRoomData$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14511a implements Parcelable.Creator<ReplayRoomData> {
        @Override // android.os.Parcelable.Creator
        public final ReplayRoomData createFromParcel(Parcel parcel) {
            C19981l.m26525g(parcel, "parcel");
            return new ReplayRoomData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : EnumC14507a.valueOf(parcel.readString()), parcel.readInt(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final ReplayRoomData[] newArray(int i10) {
            return new ReplayRoomData[i10];
        }
    }

    public ReplayRoomData(String viewId, String path, String entityType, String tabId, EnumC14507a enumC14507a, int i10, Integer num, int i11) {
        C19981l.m26525g(viewId, "viewId");
        C19981l.m26525g(path, "path");
        C19981l.m26525g(entityType, "entityType");
        C19981l.m26525g(tabId, "tabId");
        this.viewId = viewId;
        this.path = path;
        this.entityType = entityType;
        this.tabId = tabId;
        this.assetKind = enumC14507a;
        this.selectedYear = i10;
        this.selectedMonth = num;
        this.shelfIndex = i11;
    }

    public static /* synthetic */ ReplayRoomData copy$default(ReplayRoomData replayRoomData, String str, String str2, String str3, String str4, EnumC14507a enumC14507a, int i10, Integer num, int i11, int i12, Object obj) {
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
            enumC14507a = replayRoomData.assetKind;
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
        EnumC14507a enumC14507a2 = enumC14507a;
        int i14 = i10;
        return replayRoomData.copy(str, str2, str3, str4, enumC14507a2, i14, num2, i13);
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
    public final EnumC14507a getAssetKind() {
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

    public final ReplayRoomData copy(String viewId, String path, String entityType, String tabId, EnumC14507a assetKind, int selectedYear, Integer selectedMonth, int shelfIndex) {
        C19981l.m26525g(viewId, "viewId");
        C19981l.m26525g(path, "path");
        C19981l.m26525g(entityType, "entityType");
        C19981l.m26525g(tabId, "tabId");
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
        return C19981l.m26521c(this.viewId, replayRoomData.viewId) && C19981l.m26521c(this.path, replayRoomData.path) && C19981l.m26521c(this.entityType, replayRoomData.entityType) && C19981l.m26521c(this.tabId, replayRoomData.tabId) && this.assetKind == replayRoomData.assetKind && this.selectedYear == replayRoomData.selectedYear && C19981l.m26521c(this.selectedMonth, replayRoomData.selectedMonth) && this.shelfIndex == replayRoomData.shelfIndex;
    }

    public final EnumC14507a getAssetKind() {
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
        int iM3853a = C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(this.viewId.hashCode() * 31, 31, this.path), 31, this.entityType), 31, this.tabId);
        EnumC14507a enumC14507a = this.assetKind;
        int iM3470a = C2084W.m3470a(this.selectedYear, (iM3853a + (enumC14507a == null ? 0 : enumC14507a.hashCode())) * 31, 31);
        Integer num = this.selectedMonth;
        return Integer.hashCode(this.shelfIndex) + ((iM3470a + (num != null ? num.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.viewId;
        String str2 = this.path;
        String str3 = this.entityType;
        String str4 = this.tabId;
        EnumC14507a enumC14507a = this.assetKind;
        int i10 = this.selectedYear;
        Integer num = this.selectedMonth;
        int i11 = this.shelfIndex;
        StringBuilder sbM226b = C0087m.m226b("ReplayRoomData(viewId=", str, ", path=", str2, ", entityType=");
        C1505A.m2596c(sbM226b, str3, ", tabId=", str4, ", assetKind=");
        sbM226b.append(enumC14507a);
        sbM226b.append(", selectedYear=");
        sbM226b.append(i10);
        sbM226b.append(", selectedMonth=");
        sbM226b.append(num);
        sbM226b.append(", shelfIndex=");
        sbM226b.append(i11);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        C19981l.m26525g(dest, "dest");
        dest.writeString(this.viewId);
        dest.writeString(this.path);
        dest.writeString(this.entityType);
        dest.writeString(this.tabId);
        EnumC14507a enumC14507a = this.assetKind;
        if (enumC14507a == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enumC14507a.name());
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
