package com.apple.android.music.model.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class VoiceSearchData implements java.io.Serializable {
    private com.apple.android.music.model.search.VoiceSearchData.Attributes attributes;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.String f45543id;
    private com.apple.android.music.model.search.VoiceSearchData.Relationships relationships;
    private java.lang.String type;

    /* JADX INFO: compiled from: MusicApp */
    public class Attributes {
        private boolean isLive;
        private java.lang.String name;
        final /* synthetic */ com.apple.android.music.model.search.VoiceSearchData this$0;
        private java.lang.String url;

        public Attributes(com.apple.android.music.model.search.VoiceSearchData r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public java.lang.String getName() {
                r0 = this;
                java.lang.String r0 = r0.name
                return r0
        }

        public java.lang.String getUrl() {
                r0 = this;
                java.lang.String r0 = r0.url
                return r0
        }

        public boolean isLive() {
                r0 = this;
                boolean r0 = r0.isLive
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class Relationships {

        @com.google.gson.annotations.SerializedName("default-playable-content")
        private com.apple.android.music.model.search.VoiceSearchResponse defaultPlayableContent;
        final /* synthetic */ com.apple.android.music.model.search.VoiceSearchData this$0;

        public Relationships(com.apple.android.music.model.search.VoiceSearchData r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public com.apple.android.music.model.search.VoiceSearchResponse getDefaultPlayableContent() {
                r0 = this;
                com.apple.android.music.model.search.VoiceSearchResponse r0 = r0.defaultPlayableContent
                return r0
        }
    }

    public VoiceSearchData() {
            r0 = this;
            r0.<init>()
            return
    }

    public com.apple.android.music.model.search.VoiceSearchData.Attributes getAttributes() {
            r0 = this;
            com.apple.android.music.model.search.VoiceSearchData$Attributes r0 = r0.attributes
            return r0
    }

    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45543id
            return r0
    }

    public com.apple.android.music.model.search.VoiceSearchData.Relationships getRelationships() {
            r0 = this;
            com.apple.android.music.model.search.VoiceSearchData$Relationships r0 = r0.relationships
            return r0
    }

    public java.lang.String getType() {
            r0 = this;
            java.lang.String r0 = r0.type
            return r0
    }
}
