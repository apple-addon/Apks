package com.apple.android.music.model.search;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class VoiceSearchData implements Serializable {
    private Attributes attributes;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f45543id;
    private Relationships relationships;
    private String type;

    /* JADX INFO: compiled from: MusicApp */
    public class Attributes {
        private boolean isLive;
        private String name;
        private String url;

        public Attributes() {
        }

        public String getName() {
            return this.name;
        }

        public String getUrl() {
            return this.url;
        }

        public boolean isLive() {
            return this.isLive;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class Relationships {

        @SerializedName(Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY)
        private VoiceSearchResponse defaultPlayableContent;

        public Relationships() {
        }

        public VoiceSearchResponse getDefaultPlayableContent() {
            return this.defaultPlayableContent;
        }
    }

    public Attributes getAttributes() {
        return this.attributes;
    }

    public String getId() {
        return this.f45543id;
    }

    public Relationships getRelationships() {
        return this.relationships;
    }

    public String getType() {
        return this.type;
    }
}
