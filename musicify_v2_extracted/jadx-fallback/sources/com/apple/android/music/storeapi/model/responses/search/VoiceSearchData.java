package com.apple.android.music.storeapi.model.responses.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bHÆ\u0003JA\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchData;", "", "id", "", "type", "attributes", "Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchAttributes;", "relationships", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchAttributes;Ljava/util/Map;)V", "getId", "()Ljava/lang/String;", "getType", "getAttributes", "()Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchAttributes;", "getRelationships", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceSearchData {

    @com.google.gson.annotations.SerializedName("attributes")
    private final com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes attributes;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("id")
    private final java.lang.String f50585id;

    @com.google.gson.annotations.SerializedName("relationships")
    private final java.util.Map<java.lang.String, java.lang.Object> relationships;

    @com.google.gson.annotations.SerializedName("type")
    private final java.lang.String type;

    public VoiceSearchData() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public VoiceSearchData(java.lang.String r2, java.lang.String r3, com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes r4, java.util.Map<java.lang.String, ? extends java.lang.Object> r5) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f50585id = r2
            r1.type = r3
            r1.attributes = r4
            r1.relationships = r5
            return
    }

    public /* synthetic */ VoiceSearchData(java.lang.String r2, java.lang.String r3, com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes r4, java.util.Map r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            java.lang.String r0 = ""
            if (r7 == 0) goto L7
            r2 = r0
        L7:
            r7 = r6 & 2
            if (r7 == 0) goto Lc
            r3 = r0
        Lc:
            r7 = r6 & 4
            r0 = 0
            if (r7 == 0) goto L12
            r4 = r0
        L12:
            r6 = r6 & 8
            if (r6 == 0) goto L17
            r5 = r0
        L17:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.search.VoiceSearchData copy$default(com.apple.android.music.storeapi.model.responses.search.VoiceSearchData r0, java.lang.String r1, java.lang.String r2, com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes r3, java.util.Map r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.lang.String r1 = r0.f50585id
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.String r2 = r0.type
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes r3 = r0.attributes
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            java.util.Map<java.lang.String, java.lang.Object> r4 = r0.relationships
        L18:
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchData r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.f50585id
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.type
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes component3() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes r0 = r0.attributes
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component4() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.relationships
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.search.VoiceSearchData copy(java.lang.String r1, java.lang.String r2, com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes r3, java.util.Map<java.lang.String, ? extends java.lang.Object> r4) {
            r0 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchData r0 = new com.apple.android.music.storeapi.model.responses.search.VoiceSearchData
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.search.VoiceSearchData
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchData r5 = (com.apple.android.music.storeapi.model.responses.search.VoiceSearchData) r5
            java.lang.String r1 = r4.f50585id
            java.lang.String r3 = r5.f50585id
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.type
            java.lang.String r3 = r5.type
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes r1 = r4.attributes
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes r3 = r5.attributes
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.util.Map<java.lang.String, java.lang.Object> r4 = r4.relationships
            java.util.Map<java.lang.String, java.lang.Object> r5 = r5.relationships
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes getAttributes() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes r0 = r0.attributes
            return r0
    }

    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f50585id
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getRelationships() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.relationships
            return r0
    }

    public final java.lang.String getType() {
            r0 = this;
            java.lang.String r0 = r0.type
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f50585id
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.type
            int r0 = J3.C.a(r0, r1, r2)
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes r2 = r4.attributes
            r3 = 0
            if (r2 != 0) goto L16
            r2 = r3
            goto L1a
        L16:
            int r2 = r2.hashCode()
        L1a:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.util.Map<java.lang.String, java.lang.Object> r4 = r4.relationships
            if (r4 != 0) goto L21
            goto L25
        L21:
            int r3 = r4.hashCode()
        L25:
            int r0 = r0 + r3
            return r0
    }

    public java.lang.String toString() {
            r6 = this;
            java.lang.String r0 = r6.f50585id
            java.lang.String r1 = r6.type
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes r2 = r6.attributes
            java.util.Map<java.lang.String, java.lang.Object> r6 = r6.relationships
            java.lang.String r3 = "VoiceSearchData(id="
            java.lang.String r4 = ", type="
            java.lang.String r5 = ", attributes="
            java.lang.StringBuilder r0 = A6.m.b(r3, r0, r4, r1, r5)
            r0.append(r2)
            java.lang.String r1 = ", relationships="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = ")"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }
}
