package com.apple.android.music.storeapi.model.responses.radio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\"\b\u0002\u0010\u0002\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0003HÆ\u0003J-\u0010\n\u001a\u00020\u00002\"\b\u0002\u0010\u0002\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R+\u0010\u0002\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/RadioMetadataContent;", "", "results", "", "", "<init>", "(Ljava/util/Map;)V", "getResults", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioMetadataContent {
    private final java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> results;

    public RadioMetadataContent() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public RadioMetadataContent(java.util.Map<java.lang.String, ? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r1) {
            r0 = this;
            r0.<init>()
            r0.results = r1
            return
    }

    public /* synthetic */ RadioMetadataContent(java.util.Map r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent copy$default(com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent r0, java.util.Map r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r1 = r0.results
        L6:
            com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent r0 = r0.copy(r1)
            return r0
    }

    public final java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> component1() {
            r0 = this;
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.results
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent copy(java.util.Map<java.lang.String, ? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r1) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent r0 = new com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent r4 = (com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent) r4
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r3 = r3.results
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r4 = r4.results
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> getResults() {
            r0 = this;
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.results
            return r0
    }

    public int hashCode() {
            r0 = this;
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.results
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r2 = r2.results
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RadioMetadataContent(results="
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
