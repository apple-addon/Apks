package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiPage;
import com.apple.android.music.mediaapi.repository.MediaApiPage$$serializer;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18523L;
import fk.C18525N;
import fk.C18554i0;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.InterfaceC18827v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010#\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b.\b\u0007\u0018\u0000 L2\u00020\u0001:\u0002LMB\u0097\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016B\u0097\u0001\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0015\u0010\u001aJ'\u0010#\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0001¢\u0006\u0004\b!\u0010\"R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010$\u001a\u0004\b)\u0010&\"\u0004\b*\u0010(R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010$\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010$\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010$\u001a\u0004\b/\u0010&\"\u0004\b0\u0010(R0\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u00101\u0012\u0004\b6\u00107\u001a\u0004\b2\u00103\"\u0004\b4\u00105R6\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006N"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "Ljava/io/Serializable;", "", "href", "next", "title", "shortTitle", "subtitle", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entities", "", "", "", "idsToIndex", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", Event.PAGE, "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getHref", "()Ljava/lang/String;", "setHref", "(Ljava/lang/String;)V", "getNext", "setNext", "getTitle", "setTitle", "getShortTitle", "setShortTitle", "getSubtitle", "setSubtitle", "[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getEntities", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setEntities", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "getEntities$annotations", "()V", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "getPage", "()Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "setPage", "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)V", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "setMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "getAttributes", "()Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "setAttributes", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)V", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class Relationship implements Serializable {
    public static final String ALBUMS_RELATIONSHIP_KEY = "albums";
    public static final String ALBUM_RELATIONSHIP_KEY = "album";
    public static final String ARTISTS_RELATIONSHIP_KEY = "artists";
    public static final String ARTIST_BIOGRAPHY_CANVAS = "artist-biography-canvas";
    public static final String ARTIST_RELATIONSHIP_KEY = "artist";
    public static final String AUDIO_ANALYSIS_RELATIONSHIP_KEY = "audio-analysis";
    public static final String CANVAS_RELATIONSHIP_KEY = "canvas";
    public static final String CATALOG_RELATIONSHIP_KEY = "catalog";
    public static final String CHILDREN_RELATIONSHIP_KEY = "children";
    public static final String COLLABORATORS_RELATIONSHIP_KEY = "collaborators";
    public static final String CREDITS_RELATIONSHIP_KEY = "credits";
    public static final String CREDIT_ARTISTS_RELATIONSHIP_KEY = "credit-artists";
    public static final String CURATOR_RELATIONSHIP_KEY = "curator";
    public static final String DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY = "default-playable-content";
    public static final String FEATURED_ARTISTS_RELATIONSHIP_KEY = "featured-artists";
    public static final String GROUPING_RELATIONSHIP_KEY = "grouping";
    public static final String PLAYLISTS_RELATIONSHIP_KEY = "playlists";
    public static final String PLAYLIST_RELATIONSHIP_KEY = "playlist";
    public static final String PRIMARY_CONTENT = "primary-content";
    public static final String RECOMMENDATION_RELATIONSHIP_KEY = "contents";
    public static final String RECORD_LABEL_RELATIONSHIP_KEY = "record-labels";
    public static final String SEE_ALL_RELATIONSHIP_KEY = "see-all";
    public static final String SONG_RELATIONSHIP_KEY = "song";
    public static final String STATION_RELATIONSHIP_KEY = "station";
    public static final String TRACKS_RELATIONSHIP_KEY = "tracks";
    public static final String VENUES_RELATIONSHIP_KEY = "venues";
    public static final String WORKS_RELATIONSHIP_KEY = "works";
    private Attributes attributes;
    private MediaEntity[] entities;
    private String href;
    private Map<String, ? extends Set<Integer>> idsToIndex;
    private Meta meta;
    private String next;
    private MediaApiPage page;
    private String shortTitle;
    private String subtitle;
    private String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, null, null, null, new C18554i0(C19965G.f64588a.mo26494b(MediaEntity.class), MediaEntity.INSTANCE.serializer()), new C18523L(C18566o0.f59891a, new C18525N(C18521J.f59822a)), null, null, null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\nR\u0014\u0010\u0012\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\nR\u0014\u0010\u0013\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\nR\u0014\u0010\u0014\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\nR\u0014\u0010\u0015\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\nR\u0014\u0010\u0016\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\nR\u0014\u0010\u0017\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\nR\u0014\u0010\u0018\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\nR\u0014\u0010\u0019\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\nR\u0014\u0010\u001a\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\nR\u0014\u0010\u001b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\nR\u0014\u0010\u001c\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\nR\u0014\u0010\u001d\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\nR\u0014\u0010\u001e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\nR\u0014\u0010\u001f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\nR\u0014\u0010 \u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\nR\u0014\u0010!\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\nR\u0014\u0010\"\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\nR\u0014\u0010#\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\nR\u0014\u0010$\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\n¨\u0006%"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Relationship$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "serializer", "()Lbk/c;", "", "ARTISTS_RELATIONSHIP_KEY", "Ljava/lang/String;", "ARTIST_RELATIONSHIP_KEY", "CURATOR_RELATIONSHIP_KEY", "WORKS_RELATIONSHIP_KEY", "TRACKS_RELATIONSHIP_KEY", "RECOMMENDATION_RELATIONSHIP_KEY", "CATALOG_RELATIONSHIP_KEY", "RECORD_LABEL_RELATIONSHIP_KEY", "AUDIO_ANALYSIS_RELATIONSHIP_KEY", "ALBUMS_RELATIONSHIP_KEY", "ALBUM_RELATIONSHIP_KEY", "DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY", "PRIMARY_CONTENT", "COLLABORATORS_RELATIONSHIP_KEY", "PLAYLISTS_RELATIONSHIP_KEY", "PLAYLIST_RELATIONSHIP_KEY", "CREDITS_RELATIONSHIP_KEY", "CREDIT_ARTISTS_RELATIONSHIP_KEY", "GROUPING_RELATIONSHIP_KEY", "FEATURED_ARTISTS_RELATIONSHIP_KEY", "SONG_RELATIONSHIP_KEY", "STATION_RELATIONSHIP_KEY", "VENUES_RELATIONSHIP_KEY", "CANVAS_RELATIONSHIP_KEY", "CHILDREN_RELATIONSHIP_KEY", "ARTIST_BIOGRAPHY_CANVAS", "SEE_ALL_RELATIONSHIP_KEY", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<Relationship> serializer() {
            return Relationship$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public Relationship() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (MediaEntity[]) null, (Map) null, (MediaApiPage) null, (Meta) null, (Attributes) null, 1023, (C19976g) null);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Relationship self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.href != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.href);
        }
        if (output.mo24452u0(serialDesc) || self.next != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.next);
        }
        if (output.mo24452u0(serialDesc) || self.title != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.title);
        }
        if (output.mo24452u0(serialDesc) || self.shortTitle != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.shortTitle);
        }
        if (output.mo24452u0(serialDesc) || self.subtitle != null) {
            output.mo3434Z(serialDesc, 4, C18566o0.f59891a, self.subtitle);
        }
        if (output.mo24452u0(serialDesc) || self.entities != null) {
            output.mo3434Z(serialDesc, 5, interfaceC10091cArr[5], self.entities);
        }
        if (output.mo24452u0(serialDesc) || self.idsToIndex != null) {
            output.mo3434Z(serialDesc, 6, interfaceC10091cArr[6], self.idsToIndex);
        }
        if (output.mo24452u0(serialDesc) || self.page != null) {
            output.mo3434Z(serialDesc, 7, MediaApiPage$$serializer.INSTANCE, self.page);
        }
        if (output.mo24452u0(serialDesc) || self.meta != null) {
            output.mo3434Z(serialDesc, 8, Meta$$serializer.INSTANCE, self.meta);
        }
        if (!output.mo24452u0(serialDesc) && self.attributes == null) {
            return;
        }
        output.mo3434Z(serialDesc, 9, Attributes$$serializer.INSTANCE, self.attributes);
    }

    public final Attributes getAttributes() {
        return this.attributes;
    }

    public final MediaEntity[] getEntities() {
        return this.entities;
    }

    public final String getHref() {
        return this.href;
    }

    public final Map<String, Set<Integer>> getIdsToIndex() {
        return this.idsToIndex;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final String getNext() {
        return this.next;
    }

    public final MediaApiPage getPage() {
        return this.page;
    }

    public final String getShortTitle() {
        return this.shortTitle;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setAttributes(Attributes attributes) {
        this.attributes = attributes;
    }

    public final void setEntities(MediaEntity[] mediaEntityArr) {
        this.entities = mediaEntityArr;
    }

    public final void setHref(String str) {
        this.href = str;
    }

    public final void setIdsToIndex(Map<String, ? extends Set<Integer>> map) {
        this.idsToIndex = map;
    }

    public final void setMeta(Meta meta) {
        this.meta = meta;
    }

    public final void setNext(String str) {
        this.next = str;
    }

    public final void setPage(MediaApiPage mediaApiPage) {
        this.page = mediaApiPage;
    }

    public final void setShortTitle(String str) {
        this.shortTitle = str;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public /* synthetic */ Relationship(int i10, String str, String str2, String str3, String str4, String str5, MediaEntity[] mediaEntityArr, Map map, MediaApiPage mediaApiPage, Meta meta, Attributes attributes, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.href = null;
        } else {
            this.href = str;
        }
        if ((i10 & 2) == 0) {
            this.next = null;
        } else {
            this.next = str2;
        }
        if ((i10 & 4) == 0) {
            this.title = null;
        } else {
            this.title = str3;
        }
        if ((i10 & 8) == 0) {
            this.shortTitle = null;
        } else {
            this.shortTitle = str4;
        }
        if ((i10 & 16) == 0) {
            this.subtitle = null;
        } else {
            this.subtitle = str5;
        }
        if ((i10 & 32) == 0) {
            this.entities = null;
        } else {
            this.entities = mediaEntityArr;
        }
        if ((i10 & 64) == 0) {
            this.idsToIndex = null;
        } else {
            this.idsToIndex = map;
        }
        if ((i10 & 128) == 0) {
            this.page = null;
        } else {
            this.page = mediaApiPage;
        }
        if ((i10 & 256) == 0) {
            this.meta = null;
        } else {
            this.meta = meta;
        }
        if ((i10 & 512) == 0) {
            this.attributes = null;
        } else {
            this.attributes = attributes;
        }
    }

    public Relationship(String str, String str2, String str3, String str4, String str5, MediaEntity[] mediaEntityArr, Map<String, ? extends Set<Integer>> map, MediaApiPage mediaApiPage, Meta meta, Attributes attributes) {
        this.href = str;
        this.next = str2;
        this.title = str3;
        this.shortTitle = str4;
        this.subtitle = str5;
        this.entities = mediaEntityArr;
        this.idsToIndex = map;
        this.page = mediaApiPage;
        this.meta = meta;
        this.attributes = attributes;
    }

    public /* synthetic */ Relationship(String str, String str2, String str3, String str4, String str5, MediaEntity[] mediaEntityArr, Map map, MediaApiPage mediaApiPage, Meta meta, Attributes attributes, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : mediaEntityArr, (i10 & 64) != 0 ? null : map, (i10 & 128) != 0 ? null : mediaApiPage, (i10 & 256) != 0 ? null : meta, (i10 & 512) != 0 ? null : attributes);
    }

    @InterfaceC18827v(names = {"data", "entities"})
    public static /* synthetic */ void getEntities$annotations() {
    }
}
