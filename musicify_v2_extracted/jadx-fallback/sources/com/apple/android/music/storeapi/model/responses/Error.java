package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/Error;", "", "errorNumber", "", "<init>", "(Ljava/lang/Integer;)V", "getErrorNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/apple/android/music/storeapi/model/responses/Error;", "equals", "", "other", "hashCode", "toString", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Error {

    @com.google.gson.annotations.SerializedName("error-number")
    private final java.lang.Integer errorNumber;

    public Error() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public Error(java.lang.Integer r1) {
            r0 = this;
            r0.<init>()
            r0.errorNumber = r1
            return
    }

    public /* synthetic */ Error(java.lang.Integer r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.Error copy$default(com.apple.android.music.storeapi.model.responses.Error r0, java.lang.Integer r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            java.lang.Integer r1 = r0.errorNumber
        L6:
            com.apple.android.music.storeapi.model.responses.Error r0 = r0.copy(r1)
            return r0
    }

    public final java.lang.Integer component1() {
            r0 = this;
            java.lang.Integer r0 = r0.errorNumber
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.Error copy(java.lang.Integer r1) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.Error r0 = new com.apple.android.music.storeapi.model.responses.Error
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.storeapi.model.responses.Error
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.Error r4 = (com.apple.android.music.storeapi.model.responses.Error) r4
            java.lang.Integer r3 = r3.errorNumber
            java.lang.Integer r4 = r4.errorNumber
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final java.lang.Integer getErrorNumber() {
            r0 = this;
            java.lang.Integer r0 = r0.errorNumber
            return r0
    }

    public int hashCode() {
            r0 = this;
            java.lang.Integer r0 = r0.errorNumber
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.Integer r2 = r2.errorNumber
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Error(errorNumber="
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
