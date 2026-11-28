package com.apple.android.music.storeapi.model.responses;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/Error;", "", "errorNumber", "", "<init>", "(Ljava/lang/Integer;)V", "getErrorNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/apple/android/music/storeapi/model/responses/Error;", "equals", "", "other", "hashCode", "toString", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class Error {

    @SerializedName("error-number")
    private final Integer errorNumber;

    /* JADX WARN: Multi-variable type inference failed */
    public Error() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Error copy$default(Error error, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = error.errorNumber;
        }
        return error.copy(num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getErrorNumber() {
        return this.errorNumber;
    }

    public final Error copy(Integer errorNumber) {
        return new Error(errorNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Error) && C19981l.m26521c(this.errorNumber, ((Error) other).errorNumber);
    }

    public final Integer getErrorNumber() {
        return this.errorNumber;
    }

    public int hashCode() {
        Integer num = this.errorNumber;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public String toString() {
        return "Error(errorNumber=" + this.errorNumber + ")";
    }

    public Error(Integer num) {
        this.errorNumber = num;
    }

    public /* synthetic */ Error(Integer num, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : num);
    }
}
