package com.apple.android.music.storeapi.model.responses.commerce;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;", "", "totalCredit", "", "<init>", "(Ljava/lang/String;)V", "getTotalCredit", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class TotalCredit {

    @SerializedName("totalCredit")
    private final String totalCredit;

    /* JADX WARN: Multi-variable type inference failed */
    public TotalCredit() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TotalCredit copy$default(TotalCredit totalCredit, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = totalCredit.totalCredit;
        }
        return totalCredit.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTotalCredit() {
        return this.totalCredit;
    }

    public final TotalCredit copy(String totalCredit) {
        return new TotalCredit(totalCredit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TotalCredit) && C19981l.m26521c(this.totalCredit, ((TotalCredit) other).totalCredit);
    }

    public final String getTotalCredit() {
        return this.totalCredit;
    }

    public int hashCode() {
        String str = this.totalCredit;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return C1364j.m2297c("TotalCredit(totalCredit=", this.totalCredit, ")");
    }

    public TotalCredit(String str) {
        this.totalCredit = str;
    }

    public /* synthetic */ TotalCredit(String str, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str);
    }
}
