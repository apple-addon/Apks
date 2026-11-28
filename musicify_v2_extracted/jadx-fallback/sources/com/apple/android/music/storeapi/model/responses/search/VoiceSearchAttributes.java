package com.apple.android.music.storeapi.model.responses.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchAttributes;", "", "name", "", "isLive", "", "url", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getName", "()Ljava/lang/String;", "()Z", "getUrl", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceSearchAttributes {

    @com.google.gson.annotations.SerializedName("isLive")
    private final boolean isLive;

    @com.google.gson.annotations.SerializedName("name")
    private final java.lang.String name;

    @com.google.gson.annotations.SerializedName("url")
    private final java.lang.String url;

    public VoiceSearchAttributes() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public VoiceSearchAttributes(java.lang.String r1, boolean r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.name = r1
            r0.isLive = r2
            r0.url = r3
            return
    }

    public /* synthetic */ VoiceSearchAttributes(java.lang.String r2, boolean r3, java.lang.String r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r1 = this;
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lb
            r3 = 0
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L10
            r4 = r0
        L10:
            r1.<init>(r2, r3, r4)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes copy$default(com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes r0, java.lang.String r1, boolean r2, java.lang.String r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            java.lang.String r1 = r0.name
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            boolean r2 = r0.isLive
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            java.lang.String r3 = r0.url
        L12:
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final boolean component2() {
            r0 = this;
            boolean r0 = r0.isLive
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes copy(java.lang.String r1, boolean r2, java.lang.String r3) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes r0 = new com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes r5 = (com.apple.android.music.storeapi.model.responses.search.VoiceSearchAttributes) r5
            java.lang.String r1 = r4.name
            java.lang.String r3 = r5.name
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.isLive
            boolean r3 = r5.isLive
            if (r1 == r3) goto L1e
            return r2
        L1e:
            java.lang.String r4 = r4.url
            java.lang.String r5 = r5.url
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L29
            return r2
        L29:
            return r0
    }

    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.name
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            r2 = 31
            int r0 = r0 * r2
            boolean r3 = r4.isLive
            int r0 = F9.j.b(r0, r2, r3)
            java.lang.String r4 = r4.url
            if (r4 != 0) goto L19
            goto L1d
        L19:
            int r1 = r4.hashCode()
        L1d:
            int r0 = r0 + r1
            return r0
    }

    public final boolean isLive() {
            r0 = this;
            boolean r0 = r0.isLive
            return r0
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = r4.name
            boolean r1 = r4.isLive
            java.lang.String r4 = r4.url
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "VoiceSearchAttributes(name="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ", isLive="
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = ", url="
            r2.append(r0)
            java.lang.String r0 = ")"
            java.lang.String r4 = J3.B.a(r2, r4, r0)
            return r4
    }
}
