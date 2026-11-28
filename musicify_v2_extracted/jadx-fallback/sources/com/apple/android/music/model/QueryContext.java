package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0002)*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010&\u001a\u00020'H\u0016J\n\u0010(\u001a\u0004\u0018\u00010\u0006H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\nR\u001c\u0010 \u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR\u001c\u0010#\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\b\"\u0004\b%\u0010\n¨\u0006+"}, d2 = {"Lcom/apple/android/music/model/QueryContext;", "Lcom/apple/android/music/model/BaseCollectionItemView;", "Lcom/apple/android/music/model/CollectionItemView;", "<init>", "()V", "answer", "", "getAnswer", "()Ljava/lang/String;", "setAnswer", "(Ljava/lang/String;)V", "text", "getText", "setText", "citations", "", "Lcom/apple/android/music/model/QueryContext$Citation;", "getCitations", "()[Lcom/apple/android/music/model/QueryContext$Citation;", "setCitations", "([Lcom/apple/android/music/model/QueryContext$Citation;)V", "[Lcom/apple/android/music/model/QueryContext$Citation;", "links", "Lcom/apple/android/music/model/QueryContext$QueryContextLink;", "getLinks", "()[Lcom/apple/android/music/model/QueryContext$QueryContextLink;", "setLinks", "([Lcom/apple/android/music/model/QueryContext$QueryContextLink;)V", "[Lcom/apple/android/music/model/QueryContext$QueryContextLink;", "disclaimer", "getDisclaimer", "setDisclaimer", "dataSetId", "getDataSetId", "setDataSetId", "searchTerm", "getSearchTerm", "setSearchTerm", "getContentType", "", "getLabel", "Citation", "QueryContextLink", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QueryContext extends com.apple.android.music.model.BaseCollectionItemView implements com.apple.android.music.model.CollectionItemView {
    private java.lang.String answer;
    private com.apple.android.music.model.QueryContext.Citation[] citations;
    private java.lang.String dataSetId;
    private java.lang.String disclaimer;
    private com.apple.android.music.model.QueryContext.QueryContextLink[] links;
    private java.lang.String searchTerm;
    private java.lang.String text;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/model/QueryContext$Citation;", "Ljava/io/Serializable;", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "source", "getSource", "setSource", "url", "getUrl", "setUrl", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Citation implements java.io.Serializable {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private java.lang.String f45536id;
        private java.lang.String source;
        private java.lang.String url;

        public Citation() {
                r0 = this;
                r0.<init>()
                return
        }

        public final java.lang.String getId() {
                r0 = this;
                java.lang.String r0 = r0.f45536id
                return r0
        }

        public final java.lang.String getSource() {
                r0 = this;
                java.lang.String r0 = r0.source
                return r0
        }

        public final java.lang.String getUrl() {
                r0 = this;
                java.lang.String r0 = r0.url
                return r0
        }

        public final void setId(java.lang.String r1) {
                r0 = this;
                r0.f45536id = r1
                return
        }

        public final void setSource(java.lang.String r1) {
                r0 = this;
                r0.source = r1
                return
        }

        public final void setUrl(java.lang.String r1) {
                r0 = this;
                r0.url = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/model/QueryContext$QueryContextLink;", "Ljava/io/Serializable;", "<init>", "()V", "label", "", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "text", "getText", "setText", "url", "getUrl", "setUrl", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class QueryContextLink implements java.io.Serializable {
        private java.lang.String label;
        private java.lang.String text;
        private java.lang.String url;

        public QueryContextLink() {
                r0 = this;
                r0.<init>()
                return
        }

        public final java.lang.String getLabel() {
                r0 = this;
                java.lang.String r0 = r0.label
                return r0
        }

        public final java.lang.String getText() {
                r0 = this;
                java.lang.String r0 = r0.text
                return r0
        }

        public final java.lang.String getUrl() {
                r0 = this;
                java.lang.String r0 = r0.url
                return r0
        }

        public final void setLabel(java.lang.String r1) {
                r0 = this;
                r0.label = r1
                return
        }

        public final void setText(java.lang.String r1) {
                r0 = this;
                r0.text = r1
                return
        }

        public final void setUrl(java.lang.String r1) {
                r0 = this;
                r0.url = r1
                return
        }
    }

    public QueryContext() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.String getAnswer() {
            r0 = this;
            java.lang.String r0 = r0.answer
            return r0
    }

    public final com.apple.android.music.model.QueryContext.Citation[] getCitations() {
            r0 = this;
            com.apple.android.music.model.QueryContext$Citation[] r0 = r0.citations
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 55
            return r0
    }

    public final java.lang.String getDataSetId() {
            r0 = this;
            java.lang.String r0 = r0.dataSetId
            return r0
    }

    public final java.lang.String getDisclaimer() {
            r0 = this;
            java.lang.String r0 = r0.disclaimer
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getLabel() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final com.apple.android.music.model.QueryContext.QueryContextLink[] getLinks() {
            r0 = this;
            com.apple.android.music.model.QueryContext$QueryContextLink[] r0 = r0.links
            return r0
    }

    public final java.lang.String getSearchTerm() {
            r0 = this;
            java.lang.String r0 = r0.searchTerm
            return r0
    }

    public final java.lang.String getText() {
            r0 = this;
            java.lang.String r0 = r0.text
            return r0
    }

    public final void setAnswer(java.lang.String r1) {
            r0 = this;
            r0.answer = r1
            return
    }

    public final void setCitations(com.apple.android.music.model.QueryContext.Citation[] r1) {
            r0 = this;
            r0.citations = r1
            return
    }

    public final void setDataSetId(java.lang.String r1) {
            r0 = this;
            r0.dataSetId = r1
            return
    }

    public final void setDisclaimer(java.lang.String r1) {
            r0 = this;
            r0.disclaimer = r1
            return
    }

    public final void setLinks(com.apple.android.music.model.QueryContext.QueryContextLink[] r1) {
            r0 = this;
            r0.links = r1
            return
    }

    public final void setSearchTerm(java.lang.String r1) {
            r0 = this;
            r0.searchTerm = r1
            return
    }

    public final void setText(java.lang.String r1) {
            r0 = this;
            r0.text = r1
            return
    }
}
