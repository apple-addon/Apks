package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR(\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR(\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR.\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b0\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody;", "", "kind", "", "reason", "comments", "queryContext", "Lcom/apple/android/music/model/QueryContext;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/QueryContext;)V", "concern", "", "getConcern$annotations", "()V", "getConcern", "()Ljava/util/Map;", "form", "getForm$annotations", "getForm", "target", "", "getTarget$annotations", "getTarget", "()Ljava/util/List;", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h(with = com.apple.android.music.mediaapi.models.QueryContextRequestBodySerializer.class)
public final class QueryContextRequestBody {
    public static final com.apple.android.music.mediaapi.models.QueryContextRequestBody.Companion Companion = null;
    private final java.util.Map<java.lang.String, java.lang.String> concern;
    private final java.util.Map<java.lang.String, java.lang.Object> form;
    private final java.util.List<java.util.Map<java.lang.String, java.lang.String>> target;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.QueryContextRequestBody> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.QueryContextRequestBodySerializer r0 = com.apple.android.music.mediaapi.models.QueryContextRequestBodySerializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.QueryContextRequestBody$Companion r0 = new com.apple.android.music.mediaapi.models.QueryContextRequestBody$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.QueryContextRequestBody.Companion = r0
            return
    }

    public QueryContextRequestBody(java.lang.String r8, java.lang.String r9, java.lang.String r10, com.apple.android.music.model.QueryContext r11) {
            r7 = this;
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r1 = "reason"
            kotlin.jvm.internal.l.g(r9, r1)
            java.lang.String r2 = "comments"
            kotlin.jvm.internal.l.g(r10, r2)
            java.lang.String r3 = "queryContext"
            kotlin.jvm.internal.l.g(r11, r3)
            r7.<init>()
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r0, r8)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r1, r9)
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r2, r10)
            kotlin.Pair[] r8 = new kotlin.Pair[]{r4, r8, r9}
            java.util.Map r8 = p042bi.H.s(r8)
            r7.concern = r8
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            java.lang.String r9 = r11.getSearchTerm()
            java.lang.String r10 = ""
            if (r9 != 0) goto L3e
            r9 = r10
        L3e:
            java.lang.String r1 = "searchTerm"
            r8.put(r1, r9)
            java.lang.String r9 = r11.getAnswer()
            if (r9 != 0) goto L4a
            r9 = r10
        L4a:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "highlight"
            r1.<init>(r2, r9)
            java.lang.String r9 = r11.getText()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r4 = "text"
            r2.<init>(r4, r9)
            com.apple.android.music.model.QueryContext$Citation[] r9 = r11.getCitations()
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "citations"
            r4.<init>(r5, r9)
            java.lang.String r9 = r11.getDisclaimer()
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "disclaimer"
            r5.<init>(r6, r9)
            kotlin.Pair[] r9 = new kotlin.Pair[]{r1, r2, r4, r5}
            java.util.Map r9 = p042bi.H.s(r9)
            r8.put(r3, r9)
            r7.form = r8
            java.lang.String r8 = r11.getDataSetId()
            if (r8 != 0) goto L86
            goto L87
        L86:
            r10 = r8
        L87:
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r9 = "dataSetId"
            r8.<init>(r9, r10)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r10 = "search-results"
            r9.<init>(r0, r10)
            kotlin.Pair[] r8 = new kotlin.Pair[]{r8, r9}
            java.util.Map r8 = p042bi.H.s(r8)
            java.util.List r8 = Bd.c.l(r8)
            r7.target = r8
            return
    }

    public static /* synthetic */ void getConcern$annotations() {
            return
    }

    public static /* synthetic */ void getForm$annotations() {
            return
    }

    public static /* synthetic */ void getTarget$annotations() {
            return
    }

    public final java.util.Map<java.lang.String, java.lang.String> getConcern() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.concern
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getForm() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.form
            return r0
    }

    public final java.util.List<java.util.Map<java.lang.String, java.lang.String>> getTarget() {
            r0 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.String>> r0 = r0.target
            return r0
    }
}
