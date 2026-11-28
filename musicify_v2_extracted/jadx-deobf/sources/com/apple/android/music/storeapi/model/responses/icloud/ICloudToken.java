package com.apple.android.music.storeapi.model.responses.icloud;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudToken;", "", "familyAuthAndroidToken", "", "<init>", "(Ljava/lang/String;)V", "getFamilyAuthAndroidToken", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ICloudToken {

    @SerializedName("mmeFamilyAuthAndroidToken")
    private final String familyAuthAndroidToken;

    /* JADX WARN: Multi-variable type inference failed */
    public ICloudToken() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ICloudToken copy$default(ICloudToken iCloudToken, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = iCloudToken.familyAuthAndroidToken;
        }
        return iCloudToken.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFamilyAuthAndroidToken() {
        return this.familyAuthAndroidToken;
    }

    public final ICloudToken copy(String familyAuthAndroidToken) {
        return new ICloudToken(familyAuthAndroidToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ICloudToken) && C19981l.m26521c(this.familyAuthAndroidToken, ((ICloudToken) other).familyAuthAndroidToken);
    }

    public final String getFamilyAuthAndroidToken() {
        return this.familyAuthAndroidToken;
    }

    public int hashCode() {
        String str = this.familyAuthAndroidToken;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return C1364j.m2297c("ICloudToken(familyAuthAndroidToken=", this.familyAuthAndroidToken, ")");
    }

    public ICloudToken(String str) {
        this.familyAuthAndroidToken = str;
    }

    public /* synthetic */ ICloudToken(String str, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str);
    }
}
