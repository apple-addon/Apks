package com.apple.android.music.storeapi.model.responses.radio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B7\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J9\u0010\r\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R$\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/RadioGroupingResponse;", "", "pageData", "", "", "storePlatformData", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getPageData", "()Ljava/util/Map;", "getStorePlatformData", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioGroupingResponse {
    public static final com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("pageData")
    private final java.util.Map<java.lang.String, java.lang.Object> pageData;

    @com.google.gson.annotations.SerializedName("storePlatformData")
    private final java.util.Map<java.lang.String, java.lang.Object> storePlatformData;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t*\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\u0007\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/RadioGroupingResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/radio/RadioGroupingResponse;", "toRadioGroupingResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/radio/RadioGroupingResponse;", "T", "Ljava/lang/Class;", "clazz", "(Ltb/f;Ljava/lang/Class;)Ljava/lang/Object;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse toRadioGroupingResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse> r0 = com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse r2 = (com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse) r2
                return r2
        }

        public final <T> T toRadioGroupingResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r1, java.lang.Class<T> r2) {
                r0 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "clazz"
                kotlin.jvm.internal.l.g(r2, r0)
                com.google.gson.Gson r0 = new com.google.gson.Gson
                r0.<init>()
                B extends com.apple.android.music.storeapi.modelprivate.Response r1 = r1.f76211b
                java.lang.String r1 = r1.bodyAsString()
                java.lang.Object r0 = r0.fromJson(r1, r2)
                return r0
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse.Companion = r0
            return
    }

    public RadioGroupingResponse() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public RadioGroupingResponse(java.util.Map<java.lang.String, ? extends java.lang.Object> r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
            r0 = this;
            r0.<init>()
            r0.pageData = r1
            r0.storePlatformData = r2
            return
    }

    public /* synthetic */ RadioGroupingResponse(java.util.Map r2, java.util.Map r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r2, r3)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse copy$default(com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse r0, java.util.Map r1, java.util.Map r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.util.Map<java.lang.String, java.lang.Object> r1 = r0.pageData
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.util.Map<java.lang.String, java.lang.Object> r2 = r0.storePlatformData
        Lc:
            com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component1() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.pageData
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component2() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.storePlatformData
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse copy(java.util.Map<java.lang.String, ? extends java.lang.Object> r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse r0 = new com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse r5 = (com.apple.android.music.storeapi.model.responses.radio.RadioGroupingResponse) r5
            java.util.Map<java.lang.String, java.lang.Object> r1 = r4.pageData
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.pageData
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.Map<java.lang.String, java.lang.Object> r4 = r4.storePlatformData
            java.util.Map<java.lang.String, java.lang.Object> r5 = r5.storePlatformData
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getPageData() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.pageData
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getStorePlatformData() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.storePlatformData
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r2.pageData
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.util.Map<java.lang.String, java.lang.Object> r2 = r2.storePlatformData
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r1 = r2.hashCode()
        L16:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r3.pageData
            java.util.Map<java.lang.String, java.lang.Object> r3 = r3.storePlatformData
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "RadioGroupingResponse(pageData="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", storePlatformData="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
