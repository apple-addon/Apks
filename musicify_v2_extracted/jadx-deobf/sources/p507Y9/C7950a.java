package p507Y9;

import ai.C8538o;
import ba.C9906a;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ContentRating;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.Song;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.remoteclient.generated.ContentItemProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf;
import com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf;
import com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter;
import com.apple.android.music.utils.C15483B0;
import com.google.protobuf.AbstractC17989h;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p524Z6.InterfaceC8239f;

/* JADX INFO: renamed from: Y9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7950a implements InterfaceC8239f {

    /* JADX INFO: renamed from: a */
    public final C7955f.a f27174a;

    public C7950a(C7955f.a aVar) {
        this.f27174a = aVar;
        PlaybackQueueProtobuf playbackQueueProtobuf = aVar.f27198a;
        playbackQueueProtobuf.getContentItemCount();
        List<ContentItemProtobuf> contentItemList = playbackQueueProtobuf.getContentItemList();
        C19981l.m26524f(contentItemList, "getContentItemList(...)");
        for (ContentItemProtobuf contentItemProtobuf : contentItemList) {
            contentItemProtobuf.getIdentifier();
            contentItemProtobuf.getMetadata().getTitle();
            contentItemProtobuf.getMetadata().getSubtitle();
        }
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m32314clone() {
        m32322clone();
        throw null;
    }

    @Override // p524Z6.InterfaceC8239f
    public final List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, java.util.Map] */
    @Override // p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        String str;
        String str2;
        Artwork artwork;
        AbstractC17989h artworkURLTemplateData;
        C7955f.a aVar = this.f27174a;
        PlaybackQueueProtobuf playbackQueueProtobuf = aVar.f27198a;
        String url = null;
        if (i10 >= playbackQueueProtobuf.getContentItemCount()) {
            return null;
        }
        ContentItemProtobuf contentItem = playbackQueueProtobuf.getContentItem(i10);
        C19981l.m26522d(contentItem);
        ContentItemMetadataProtobuf metadata = contentItem.getMetadata();
        C19981l.m26524f(metadata, "getMetadata(...)");
        int iM14188a = C9906a.m14188a(metadata);
        ContentItemMetadataProtobuf metadata2 = contentItem.getMetadata();
        C19981l.m26524f(metadata2, "getMetadata(...)");
        try {
            LinkedHashMap linkedHashMapM19286q = C15483B0.m19286q(metadata2.getCollectionInfoData().m23438B(Charset.defaultCharset()));
            Object obj = linkedHashMapM19286q != null ? linkedHashMapM19286q.get("kMRMediaRemoteNowPlayingCollectionInfoKeyIdentifiers") : null;
            Map map = obj instanceof Map ? (Map) obj : null;
            Object obj2 = map != null ? map.get("kMRMediaRemoteNowPlayingInfoRadioStationStringIdentifier") : null;
            str = obj2 instanceof String ? (String) obj2 : null;
        } catch (Exception unused) {
        }
        if (iM14188a == 9) {
            iM14188a = 1;
        }
        contentItem.getMetadata().getMediaType();
        contentItem.getMetadata().getIsAlwaysLive();
        Song song = new Song(iM14188a);
        if (contentItem.hasMetadata()) {
            ContentItemMetadataProtobuf metadata3 = contentItem.getMetadata();
            C19981l.m26524f(metadata3, "getMetadata(...)");
            song.setId(String.valueOf(metadata3.getITunesStoreIdentifier()));
            song.setTitle(metadata3.getTitle());
            song.setSubTitle(metadata3.getSubtitle());
            song.setDescription(metadata3.getComposer());
            song.setArtistName(metadata3.getTrackArtistName());
            song.setArtworkToken(metadata3.getArtworkURL());
            song.setPlaybackDuration((long) metadata3.getDuration());
            song.setContainerId(metadata3.getContentIdentifier());
            song.setImageUrl(metadata3.getArtworkIdentifier());
            ContentRating contentRating = new ContentRating();
            contentRating.setExplicit(metadata3.getIsExplicitItem());
            song.setContentRating(contentRating);
            song.setStationProviderName(metadata3.getRadioStationName());
            song.setIsLiveRadio(metadata3.getIsAlwaysLive());
            metadata3.getIsAlwaysLive();
            song.getTitle();
            metadata3.getRadioStationName();
            song.getId();
            song.getSubscriptionStoreId();
            metadata3.getMediaType();
            song.getContentType();
            song.setHasLyrics(metadata3.getLyricsAvailable());
            song.isLiveRadio();
            List<RemoteArtworkProtobuf> remoteArtworksList = contentItem.getRemoteArtworksList();
            C19981l.m26524f(remoteArtworksList, "getRemoteArtworksList(...)");
            RemoteArtworkProtobuf remoteArtworkProtobuf = (RemoteArtworkProtobuf) C10083v.m14448d0(remoteArtworksList);
            LinkedHashMap linkedHashMapM19286q2 = (remoteArtworkProtobuf == null || (artworkURLTemplateData = remoteArtworkProtobuf.getArtworkURLTemplateData()) == null) ? null : C15483B0.m19286q(artworkURLTemplateData.m23438B(Charset.defaultCharset()));
            if (linkedHashMapM19286q2 != null) {
                com.apple.android.music.model.Artwork artwork2 = new com.apple.android.music.model.Artwork();
                Object orDefault = linkedHashMapM19286q2.getOrDefault("url", null);
                artwork2.url = orDefault instanceof String ? (String) orDefault : null;
                Object obj3 = linkedHashMapM19286q2.get("width");
                if (obj3 == null) {
                    obj3 = 0;
                }
                Double d10 = obj3 instanceof Double ? (Double) obj3 : null;
                artwork2.width = d10 != null ? (int) d10.doubleValue() : 0;
                Object obj4 = linkedHashMapM19286q2.get("height");
                if (obj4 == null) {
                    obj4 = 0;
                }
                Double d11 = obj4 instanceof Double ? (Double) obj4 : null;
                artwork2.height = d11 != null ? (int) d11.doubleValue() : 0;
                Object obj5 = linkedHashMapM19286q2.get(ArtworkUrlBgColorTypeAdapter.FIELD_NAME_BACKGROUND_COLOR);
                if (obj5 == null) {
                    obj5 = "";
                }
                String str3 = obj5 instanceof String ? (String) obj5 : null;
                artwork2.bgColor = str3 != null ? str3 : "";
                song.artwork = artwork2;
                song.toString();
            }
            SocialProfile socialProfile = new SocialProfile();
            socialProfile.setHandle(contentItem.getMetadata().getParticipantName());
            socialProfile.setTitle(contentItem.getMetadata().getParticipantName());
            socialProfile.socialProfileId = contentItem.getAssociatedParticipantIdentifier();
            song.addSocialProfile(socialProfile);
            if (str != null) {
                song.setRadioStationId(str);
            }
        }
        Collection<CollectionItemView> socialProfiles = song.getSocialProfiles();
        C19981l.m26524f(socialProfiles, "getSocialProfiles(...)");
        CollectionItemView collectionItemView = (CollectionItemView) C10083v.m14445a0(socialProfiles);
        if (collectionItemView != null) {
            Collection<CollectionItemView> socialProfiles2 = song.getSocialProfiles();
            C19981l.m26524f(socialProfiles2, "getSocialProfiles(...)");
            Object objM14445a0 = C10083v.m14445a0(socialProfiles2);
            SocialProfile socialProfile2 = objM14445a0 instanceof SocialProfile ? (SocialProfile) objM14445a0 : null;
            String str4 = (String) aVar.f27201d.get(socialProfile2 != null ? socialProfile2.socialProfileId : null);
            if (str4 != null && socialProfile2 != null) {
                socialProfile2.socialProfileId = str4;
            }
            if (socialProfile2 != null && (str2 = socialProfile2.socialProfileId) != null && (artwork = aVar.f27199b.get(str2)) != null) {
                url = artwork.getUrl();
            }
            collectionItemView.setImageUrl(url);
        }
        Artwork artwork3 = (Artwork) aVar.f27200c.get(song.getId());
        if (artwork3 != null) {
            song.getId();
            artwork3.getUrl();
            com.apple.android.music.model.Artwork artwork4 = song.artwork;
            if (artwork4 != null) {
                artwork4.bgColor = artwork3.getBgColor();
            }
            Integer height = artwork3.getHeight();
            if (height != null) {
                int iIntValue = height.intValue();
                com.apple.android.music.model.Artwork artwork5 = song.artwork;
                if (artwork5 != null) {
                    artwork5.height = iIntValue;
                }
            }
            com.apple.android.music.model.Artwork artwork6 = song.artwork;
            if (artwork6 != null) {
                artwork6.url = artwork3.getUrl();
            }
            com.apple.android.music.model.Artwork artwork7 = song.artwork;
            if (artwork7 != null) {
                artwork7.textColor1 = artwork3.getTextColor1();
            }
            com.apple.android.music.model.Artwork artwork8 = song.artwork;
            if (artwork8 != null) {
                artwork8.textColor2 = artwork3.getTextColor2();
            }
            com.apple.android.music.model.Artwork artwork9 = song.artwork;
            if (artwork9 != null) {
                artwork9.textColor3 = artwork3.getTextColor3();
            }
            com.apple.android.music.model.Artwork artwork10 = song.artwork;
            if (artwork10 != null) {
                artwork10.textColor4 = artwork3.getTextColor4();
            }
            Integer width = artwork3.getWidth();
            if (width != null) {
                int iIntValue2 = width.intValue();
                com.apple.android.music.model.Artwork artwork11 = song.artwork;
                if (artwork11 != null) {
                    artwork11.width = iIntValue2;
                }
            }
        }
        return song;
    }

    @Override // p524Z6.InterfaceC8239f
    public final int getItemCount() {
        return this.f27174a.f27198a.getContentItemCount();
    }

    @Override // p524Z6.InterfaceC8239f
    public final int getItemPosition(CollectionItemView item) {
        C19981l.m26525g(item, "item");
        PlaybackQueueProtobuf playbackQueueProtobuf = this.f27174a.f27198a;
        int contentItemCount = playbackQueueProtobuf.getContentItemCount();
        for (int i10 = 0; i10 < contentItemCount; i10++) {
            String identifier = playbackQueueProtobuf.getContentItem(i10).getIdentifier();
            C19981l.m26524f(identifier, "getIdentifier(...)");
            String id2 = item.getId();
            C19981l.m26524f(id2, "getId(...)");
            if (C1732w.m2975t(identifier, id2) == 0) {
                return i10;
            }
        }
        return -1;
    }

    @Override // p524Z6.InterfaceC8239f
    public final boolean isGroupedCollectionItemDataSource() {
        return false;
    }

    @Override // p524Z6.InterfaceC8239f
    /* JADX INFO: renamed from: clone */
    public final CollectionItemView m32322clone() {
        throw new C8538o("An operation is not implemented: Not implemented");
    }

    @Override // p524Z6.InterfaceC8239f
    public final void addObserver(InterfaceC8239f.a aVar) {
    }

    @Override // p524Z6.InterfaceC8239f
    public final void removeItemAt(int i10) {
    }

    @Override // p524Z6.InterfaceC8239f
    public final void removeObserver(InterfaceC8239f.a aVar) {
    }
}
