package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudToken;", "", "familyAuthAndroidToken", "", "<init>", "(Ljava/lang/String;)V", "getFamilyAuthAndroidToken", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ICloudToken {

    @com.google.gson.annotations.SerializedName("mmeFamilyAuthAndroidToken")
    private final java.lang.String familyAuthAndroidToken;

    public ICloudToken() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public ICloudToken(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.familyAuthAndroidToken = r1
            return
    }

    public /* synthetic */ ICloudToken(java.lang.String r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudToken copy$default(com.apple.android.music.storeapi.model.responses.icloud.ICloudToken r0, java.lang.String r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            java.lang.String r1 = r0.familyAuthAndroidToken
        L6:
            com.apple.android.music.storeapi.model.responses.icloud.ICloudToken r0 = r0.copy(r1)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.familyAuthAndroidToken
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.ICloudToken copy(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ICloudToken r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudToken
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.storeapi.model.responses.icloud.ICloudToken
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.icloud.ICloudToken r4 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudToken) r4
            java.lang.String r3 = r3.familyAuthAndroidToken
            java.lang.String r4 = r4.familyAuthAndroidToken
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final java.lang.String getFamilyAuthAndroidToken() {
            r0 = this;
            java.lang.String r0 = r0.familyAuthAndroidToken
            return r0
    }

    public int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.familyAuthAndroidToken
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.String r2 = r2.familyAuthAndroidToken
            java.lang.String r0 = "ICloudToken(familyAuthAndroidToken="
            java.lang.String r1 = ")"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }
}
