package com.apple.android.music.mediaapi.models;

import bi.C10076o;
import com.apple.android.music.mediaapi.models.internals.Comparison;
import com.apple.android.music.mediaapi.models.internals.Containers;
import com.apple.android.music.mediaapi.models.internals.Contributors;
import com.apple.android.music.mediaapi.models.internals.HighlightReel;
import com.apple.android.music.mediaapi.models.internals.InflectionPoints;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.Reason;
import com.apple.android.music.mediaapi.models.internals.Results;
import com.apple.android.music.mediaapi.models.internals.Subtitle;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.playback.util.PlayerConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003J0\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0002R*\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;", "", PlayerConstants.KEY_ITEMID, "", "itemType", "containerId", "containerType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "data", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getData$annotations", "()V", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "addData", "", "generateEntry", "Companion", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h(with = AutoPlayRequestBodySerializer.class)
public final class AutoPlayRequestBody {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private List<MediaEntity> data;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<AutoPlayRequestBody> serializer() {
            return AutoPlayRequestBodySerializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public AutoPlayRequestBody(String itemId, String itemType, String str, String str2) {
        C19981l.m26525g(itemId, "itemId");
        C19981l.m26525g(itemType, "itemType");
        this.data = new ArrayList();
        this.data = C10076o.m14392v(generateEntry(itemId, itemType, str, str2));
    }

    public static /* synthetic */ void addData$default(AutoPlayRequestBody autoPlayRequestBody, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        autoPlayRequestBody.addData(str, str2, str3, str4);
    }

    private final MediaEntity generateEntry(String itemId, String itemType, String containerId, String containerType) {
        MediaEntity musicVideo;
        Meta meta;
        if (C19981l.m26521c(itemType, Type.LIBRARY_SONGS.getType())) {
            musicVideo = new LibrarySong(itemId);
        } else {
            musicVideo = C19981l.m26521c(itemType, Type.MUSIC_VIDEOS.getType()) ? new MusicVideo(itemId) : new Song(itemId);
        }
        if (containerId != null && containerId.length() != 0 && containerType != null && containerType.length() != 0) {
            if (C19981l.m26521c(containerType, Type.PLAYLISTS.getType())) {
                meta = new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, new Playlist(containerId), (String) null, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33550335, (C19976g) null);
            } else if (C19981l.m26521c(containerType, Type.LIBRARY_PLAYLISTS.getType())) {
                meta = new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, new LibraryPlaylist(containerId), (String) null, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33550335, (C19976g) null);
            } else if (C19981l.m26521c(containerType, Type.ALBUMS.getType())) {
                meta = new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, new Album(containerId), (String) null, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33550335, (C19976g) null);
            } else {
                meta = C19981l.m26521c(containerType, Type.LIBRARY_ALBUM.getType()) ? new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, new LibraryAlbum(containerId), (String) null, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33550335, (C19976g) null) : null;
            }
            musicVideo.setMeta(meta);
        }
        return musicVideo;
    }

    public static /* synthetic */ MediaEntity generateEntry$default(AutoPlayRequestBody autoPlayRequestBody, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        return autoPlayRequestBody.generateEntry(str, str2, str3, str4);
    }

    public final void addData(String itemId, String itemType, String containerId, String containerType) {
        C19981l.m26525g(itemId, "itemId");
        C19981l.m26525g(itemType, "itemType");
        if (this.data.size() < 10) {
            this.data.add(generateEntry(itemId, itemType, containerId, containerType));
        }
    }

    public final List<MediaEntity> getData() {
        return this.data;
    }

    public final void setData(List<MediaEntity> list) {
        C19981l.m26525g(list, "<set-?>");
        this.data = list;
    }

    public /* synthetic */ AutoPlayRequestBody(String str, String str2, String str3, String str4, int i10, C19976g c19976g) {
        this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ void getData$annotations() {
    }
}
