package com.apple.android.music.playback.player.kotlinlease.lease;

import com.apple.mediaservices.amskit.AMSException;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;", "", "errorCode", "", "category", "Lcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;", AMSException.ErrorDescription, "", "<init>", "(ILcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;Ljava/lang/String;)V", "getErrorCode", "()I", "getCategory", "()Lcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;", "getDescription", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class StoreErrorCondition {
    private final ErrorCategory category;
    private final String description;
    private final int errorCode;

    public StoreErrorCondition(int i10, ErrorCategory category, String str) {
        C19981l.m26525g(category, "category");
        this.errorCode = i10;
        this.category = category;
        this.description = str;
    }

    public static /* synthetic */ StoreErrorCondition copy$default(StoreErrorCondition storeErrorCondition, int i10, ErrorCategory errorCategory, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = storeErrorCondition.errorCode;
        }
        if ((i11 & 2) != 0) {
            errorCategory = storeErrorCondition.category;
        }
        if ((i11 & 4) != 0) {
            str = storeErrorCondition.description;
        }
        return storeErrorCondition.copy(i10, errorCategory, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ErrorCategory getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final StoreErrorCondition copy(int errorCode, ErrorCategory category, String description) {
        C19981l.m26525g(category, "category");
        return new StoreErrorCondition(errorCode, category, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreErrorCondition)) {
            return false;
        }
        StoreErrorCondition storeErrorCondition = (StoreErrorCondition) other;
        return this.errorCode == storeErrorCondition.errorCode && this.category == storeErrorCondition.category && C19981l.m26521c(this.description, storeErrorCondition.description);
    }

    public final ErrorCategory getCategory() {
        return this.category;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public int hashCode() {
        int iHashCode = (this.category.hashCode() + (Integer.hashCode(this.errorCode) * 31)) * 31;
        String str = this.description;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        int i10 = this.errorCode;
        ErrorCategory errorCategory = this.category;
        String str = this.description;
        StringBuilder sb2 = new StringBuilder("StoreErrorCondition(errorCode=");
        sb2.append(i10);
        sb2.append(", category=");
        sb2.append(errorCategory);
        sb2.append(", description=");
        return C2446B.m3847a(sb2, str, ")");
    }

    public /* synthetic */ StoreErrorCondition(int i10, ErrorCategory errorCategory, String str, int i11, C19976g c19976g) {
        this(i10, (i11 & 2) != 0 ? ErrorCategory.UNKNOWN : errorCategory, (i11 & 4) != 0 ? "StoreError" : str);
    }
}
