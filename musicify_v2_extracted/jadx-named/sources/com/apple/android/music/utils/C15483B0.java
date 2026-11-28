package com.apple.android.music.utils;

import ai.C8537n;
import bi.C10055G;
import bi.C10056H;
import bi.C10077p;
import bi.C10085x;
import ck.C10375a;
import com.apple.android.music.commerce.jsinterface.ITunes;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.ArtworkSerializer;
import com.apple.android.music.mediaapi.models.internals.ContentRating;
import com.apple.android.music.mediaapi.models.internals.Gradient;
import com.apple.android.music.model.AccountDataResponse;
import com.apple.android.music.model.AcknowledgementRequest;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Contact;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.SocialProfileAdditionalSettings;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.model.notifications.CommandPayload;
import com.apple.android.music.model.notifications.InappNotifcationCommandType;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.model.notifications.InappPayload;
import com.apple.android.music.model.notifications.InappPayloadAps;
import com.apple.android.music.model.notifications.Payload;
import com.apple.android.music.model.notifications.TemplateParameters;
import com.apple.android.music.playback.model.MediaPlayerException;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.pushnotifications.PendingDialog;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember;
import com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.messaging.Constants;
import dk.AbstractC18181i;
import dk.C18178f;
import dk.C18180h;
import dk.InterfaceC18177e;
import fk.C18523L;
import fk.C18566o0;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0662J;
import p089E1.C0953M;
import p095E7.C1005b;
import p104Eg.C1097b;
import p118F9.C1364j;
import p134G4.C1505A;
import p149Gj.C1731v;
import p389Sb.C5825A2;
import p449Vb.C7109N;
import p569bk.C10094f;
import p569bk.C10097i;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18809d;
import p660gk.C18810e;
import p660gk.C18818m;
import p660gk.C18823r;
import p660gk.C18824s;
import p660gk.C18828w;
import p660gk.C18830y;
import p660gk.C18831z;
import p660gk.InterfaceC18816k;
import va.C23716c;

/* JADX INFO: renamed from: com.apple.android.music.utils.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15483B0 {

    /* JADX INFO: renamed from: a */
    public static final C18823r f52437a = C18824s.m25077a(new C0662J(7));

    /* JADX INFO: renamed from: b */
    public static final C18823r f52438b = C18824s.m25077a(new C5825A2(6));

    /* JADX INFO: renamed from: c */
    public static final C18823r f52439c = C18824s.m25077a(new C1005b(4));

    /* JADX INFO: renamed from: com.apple.android.music.utils.B0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC10091c<Object> {

        /* JADX INFO: renamed from: a */
        public static final a f52440a = new a();

        /* JADX INFO: renamed from: b */
        public static final C18178f f52441b = C18180h.m24206c("Any", AbstractC18181i.a.f58486a, new InterfaceC18177e[0], new C7109N(4));

        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
            if (interfaceC18816k != null) {
                return interfaceC18816k.mo25057A();
            }
            throw new C10097i("Expected JsonDecoder");
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return f52441b;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object value) {
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            if (value instanceof Map) {
                C18831z c18831z = new C18831z();
                for (Map.Entry entry : ((Map) value).entrySet()) {
                    Object key = entry.getKey();
                    Object value2 = entry.getValue();
                    String strValueOf = String.valueOf(key);
                    if (value2 != null) {
                        c18831z.m25080b(C15483B0.m19274e(value2), strValueOf);
                    } else {
                        c18831z.m25080b(C18828w.INSTANCE, strValueOf);
                    }
                }
                encoder.mo24454P(C18830y.Companion.serializer(), c18831z.m25079a());
                return;
            }
            if (value instanceof List) {
                C18810e c18810e = new C18810e();
                for (Object obj : (Iterable) value) {
                    if (obj != null) {
                        c18810e.m25055a(C15483B0.m19274e(obj));
                    } else {
                        c18810e.m25055a(C18828w.INSTANCE);
                    }
                }
                encoder.mo24454P(C18809d.Companion.serializer(), c18810e.m25056b());
                return;
            }
            if (value instanceof String) {
                encoder.mo3426D0((String) value);
                return;
            }
            if (value instanceof Number) {
                encoder.mo3426D0(value.toString());
                return;
            }
            if (value instanceof Boolean) {
                encoder.mo3441h0(((Boolean) value).booleanValue());
                return;
            }
            if (value instanceof Artwork) {
                encoder.mo24454P(ArtworkSerializer.INSTANCE, value);
                return;
            }
            if (value instanceof Gradient) {
                encoder.mo24454P(Gradient.INSTANCE.serializer(), value);
                return;
            }
            try {
                InterfaceC10091c interfaceC10091cMo24111Q0 = encoder.mo24450a().mo24111Q0(C19965G.f64588a.mo26494b(value.getClass()), C10085x.f36819a);
                if (interfaceC10091cMo24111Q0 == null) {
                    interfaceC10091cMo24111Q0 = null;
                }
                if (interfaceC10091cMo24111Q0 != null) {
                    encoder.mo24454P(interfaceC10091cMo24111Q0, value);
                    return;
                }
                C18823r c18823r = C15483B0.f52437a;
                value.toString();
                encoder.mo3426D0(value.toString());
            } catch (C10097i e10) {
                throw new C10097i(C1505A.m2595b(value, "AnySerializer: fell through to encodeString for "), e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m19270a(CollectionItemView item) {
        C19981l.m26525g(item, "item");
        C18831z c18831z = new C18831z();
        String caption = item.getCaption();
        if (caption != null) {
            C0953M.m1676q(c18831z, "caption", caption);
        }
        c18831z.m25080b(C18818m.m25060b(Integer.valueOf(item.getContentType())), "contentType");
        String id2 = item.getId();
        if (id2 != null) {
            C0953M.m1676q(c18831z, "id", id2);
        }
        c18831z.m25080b(C18818m.m25060b(Float.valueOf(item.getImageAspectRatio())), "imageAspectRatio");
        String imageUrl = item.getImageUrl();
        if (imageUrl != null) {
            C0953M.m1676q(c18831z, "imageUrl", imageUrl);
        }
        String imageUrlCacheKey = item.getImageUrlCacheKey();
        if (imageUrlCacheKey != null) {
            C0953M.m1676q(c18831z, "imageUrlCacheKey", imageUrlCacheKey);
        }
        String secondaryImageUrl = item.getSecondaryImageUrl();
        if (secondaryImageUrl != null) {
            C0953M.m1676q(c18831z, "secondaryImageUrl", secondaryImageUrl);
        }
        String[] imageUrls = item.getImageUrls();
        if (imageUrls != null) {
            ArrayList arrayList = new ArrayList(imageUrls.length);
            for (String str : imageUrls) {
                arrayList.add(C18818m.m25061c(str));
            }
            c18831z.m25080b(new C18809d(arrayList), "imageUrls");
        }
        c18831z.m25080b(C18818m.m25060b(Integer.valueOf(item.getPosition())), "position");
        c18831z.m25080b(C18818m.m25060b(Integer.valueOf(item.getPositionInPlaylist())), "positionInPlaylist");
        c18831z.m25080b(C18818m.m25060b(Long.valueOf(item.getPlaylistItemPersistentId())), "playlistItemPersistentId");
        String shortUrl = item.getShortUrl();
        if (shortUrl != null) {
            C0953M.m1676q(c18831z, "shortUrl", shortUrl);
        }
        String title = item.getTitle();
        if (title != null) {
            C0953M.m1676q(c18831z, "title", title);
        }
        String subTitle = item.getSubTitle();
        if (subTitle != null) {
            C0953M.m1676q(c18831z, "subTitle", subTitle);
        }
        String secondarySubTitle = item.getSecondarySubTitle();
        if (secondarySubTitle != null) {
            C0953M.m1676q(c18831z, "secondarySubTitle", secondarySubTitle);
        }
        String stationProviderName = item.getStationProviderName();
        if (stationProviderName != null) {
            C0953M.m1676q(c18831z, "stationProviderName", stationProviderName);
        }
        String description = item.getDescription();
        if (description != null) {
            C0953M.m1676q(c18831z, AMSException.ErrorDescription, description);
        }
        String url = item.getUrl();
        if (url != null) {
            C0953M.m1676q(c18831z, "url", url);
        }
        C0953M.m1675p(c18831z, PlaybackSource.DOWNLOADED, Boolean.valueOf(item.isDownloaded()));
        String label = item.getLabel();
        if (label != null) {
            C0953M.m1676q(c18831z, Constants.ScionAnalytics.PARAM_LABEL, label);
        }
        C0953M.m1675p(c18831z, ContentRating.EXPLICIT_VALUE, Boolean.valueOf(item.isExplicit()));
        C0953M.m1675p(c18831z, "playableContent", Boolean.valueOf(item.isPlayableContent()));
        C0953M.m1675p(c18831z, "inLibrary", Boolean.valueOf(item.isInLibrary()));
        c18831z.m25080b(C18818m.m25060b(Integer.valueOf(item.getLibraryContainerState())), "libraryContainerState");
        c18831z.m25080b(C18818m.m25060b(Long.valueOf(item.getPersistentId())), "persistentId");
        c18831z.m25080b(C18818m.m25060b(Long.valueOf(item.getCollectionPersistentId())), "collectionPersistentId");
        c18831z.m25080b(C18818m.m25060b(Integer.valueOf(item.getLikeState())), "likeState");
        c18831z.m25080b(C18818m.m25060b(Float.valueOf(item.getProgress())), "progress");
        String roomUrl = item.getRoomUrl();
        if (roomUrl != null) {
            C0953M.m1676q(c18831z, "roomUrl", roomUrl);
        }
        String shortDescription = item.getShortDescription();
        if (shortDescription != null) {
            C0953M.m1676q(c18831z, "shortDescription", shortDescription);
        }
        C0953M.m1675p(c18831z, "following", Boolean.valueOf(item.isFollowing()));
        C0953M.m1675p(c18831z, "loading", Boolean.valueOf(item.isLoading()));
        C0953M.m1675p(c18831z, "available", Boolean.valueOf(item.isAvailable()));
        C0953M.m1675p(c18831z, "folder", Boolean.valueOf(item.isFolder()));
        c18831z.m25080b(C18818m.m25060b(Long.valueOf(item.getParentPersistentId())), "parentPersistentId");
        C0953M.m1675p(c18831z, "linkExternal", Boolean.valueOf(item.isLinkExternal()));
        C0953M.m1675p(c18831z, "smart", Boolean.valueOf(item.isSmart()));
        String recommendationId = item.getRecommendationId();
        if (recommendationId != null) {
            C0953M.m1676q(c18831z, "recommendationId", recommendationId);
        }
        C0953M.m1675p(c18831z, EditorialElement.DisplayStyle.COMPACT, Boolean.valueOf(item.isCompact()));
        C0953M.m1675p(c18831z, "smartGenius", Boolean.valueOf(item.isSmartGenius()));
        C0953M.m1675p(c18831z, "dividerVisible", Boolean.valueOf(item.isDividerVisible()));
        C0953M.m1675p(c18831z, "popular", Boolean.valueOf(item.isPopular()));
        c18831z.m25080b(C18818m.m25060b(Float.valueOf(item.getPopularity())), "popularity");
        String workName = item.getWorkName();
        if (workName != null) {
            C0953M.m1676q(c18831z, "workName", workName);
        }
        String movementName = item.getMovementName();
        if (movementName != null) {
            C0953M.m1676q(c18831z, "movementName", movementName);
        }
        String pieceId = item.getPieceId();
        if (pieceId != null) {
            C0953M.m1676q(c18831z, "pieceId", pieceId);
        }
        c18831z.m25080b(C18818m.m25060b(Integer.valueOf(item.getShowWorkAsDisplayName())), "showWorkAsDisplayName");
        C0953M.m1675p(c18831z, "impressionEnabled", Boolean.valueOf(item.isImpressionEnabled()));
        c18831z.m25080b(C18818m.m25060b(Integer.valueOf(item.getKind())), "kind");
        String workArtistName = item.getWorkArtistName();
        if (workArtistName != null) {
            C0953M.m1676q(c18831z, "workArtistName", workArtistName);
        }
        c18831z.m25080b(C18818m.m25060b(Integer.valueOf(item.getMovementNumber())), "movementNumber");
        C0953M.m1675p(c18831z, "groupedCollection", Boolean.valueOf(item.isGroupedCollection()));
        Collection<CollectionItemView> socialProfiles = item.getSocialProfiles();
        if (socialProfiles != null) {
            ArrayList arrayList2 = new ArrayList();
            for (CollectionItemView collectionItemView : socialProfiles) {
                AbstractC18803B abstractC18803BM25061c = collectionItemView != null ? C18818m.m25061c(m19270a(collectionItemView)) : null;
                if (abstractC18803BM25061c != null) {
                    arrayList2.add(abstractC18803BM25061c);
                }
            }
            c18831z.m25080b(new C18809d(arrayList2), "socialProfiles");
        }
        c18831z.m25080b(C18818m.m25060b(Integer.valueOf(item.getBackgroundColor())), TtmlNode.ATTR_TTS_BACKGROUND_COLOR);
        String artworkBGColor = item.getArtworkBGColor();
        if (artworkBGColor != null) {
            C0953M.m1676q(c18831z, "artworkBGColor", artworkBGColor);
        }
        String[] artworkJoeColors = item.getArtworkJoeColors();
        if (artworkJoeColors != null) {
            ArrayList arrayList3 = new ArrayList(artworkJoeColors.length);
            for (String str2 : artworkJoeColors) {
                arrayList3.add(C18818m.m25061c(str2));
            }
            c18831z.m25080b(new C18809d(arrayList3), "artworkJoeColors");
        }
        CoverArtworkRecipe coverArtworkRecipe = item.getCoverArtworkRecipe();
        if (coverArtworkRecipe != null) {
            C18823r c18823r = f52437a;
            c18823r.getClass();
            c18831z.m25080b(C18818m.m25061c(c18823r.m25053d(CoverArtworkRecipe.INSTANCE.serializer(), coverArtworkRecipe)), "coverArtworkRecipe");
        }
        SocialProfileStatus socialProfileFollowStatus = item.getSocialProfileFollowStatus();
        if (socialProfileFollowStatus != null) {
            c18831z.m25080b(C18818m.m25061c("\"" + socialProfileFollowStatus.name() + "\""), "socialProfileFollowStatus");
        }
        C0953M.m1675p(c18831z, "sharedPlaylist", Boolean.valueOf(item.isSharedPlaylist()));
        C0953M.m1675p(c18831z, "editable", Boolean.valueOf(item.isEditable()));
        C0953M.m1675p(c18831z, "hiddenOnSocialProfile", Boolean.valueOf(item.isHiddenOnSocialProfile()));
        String reason = item.getReason();
        if (reason != null) {
            C0953M.m1676q(c18831z, "reason", reason);
        }
        c18831z.m25080b(C18818m.m25060b(Long.valueOf(item.getFileSize())), "fileSize");
        String cropCode = item.getCropCode();
        if (cropCode != null) {
            C0953M.m1676q(c18831z, "cropCode", cropCode);
        }
        String contentTitle1 = item.getContentTitle1();
        if (contentTitle1 != null) {
            C0953M.m1676q(c18831z, "contentTitle1", contentTitle1);
        }
        String contentBody1 = item.getContentBody1();
        if (contentBody1 != null) {
            C0953M.m1676q(c18831z, "contentBody1", contentBody1);
        }
        String contentTitle2 = item.getContentTitle2();
        if (contentTitle2 != null) {
            C0953M.m1676q(c18831z, "contentTitle2", contentTitle2);
        }
        String contentBody2 = item.getContentBody2();
        if (contentBody2 != null) {
            C0953M.m1676q(c18831z, "contentBody2", contentBody2);
        }
        String contentTitle3 = item.getContentTitle3();
        if (contentTitle3 != null) {
            C0953M.m1676q(c18831z, "contentTitle3", contentTitle3);
        }
        String contentBody3 = item.getContentBody3();
        if (contentBody3 != null) {
            C0953M.m1676q(c18831z, "contentBody3", contentBody3);
        }
        String sectionName = item.getSectionName();
        if (sectionName != null) {
            C0953M.m1676q(c18831z, "sectionName", sectionName);
        }
        String sectionTitle = item.getSectionTitle();
        if (sectionTitle != null) {
            C0953M.m1676q(c18831z, "sectionTitle", sectionTitle);
        }
        String[] formerIds = item.getFormerIds();
        if (formerIds != null) {
            ArrayList arrayList4 = new ArrayList(formerIds.length);
            for (String str3 : formerIds) {
                arrayList4.add(C18818m.m25061c(str3));
            }
            c18831z.m25080b(new C18809d(arrayList4), "formerIds");
        }
        C0953M.m1675p(c18831z, "preOrder", Boolean.valueOf(item.isPreOrder()));
        String collectionId = item.getCollectionId();
        if (collectionId != null) {
            C0953M.m1676q(c18831z, "collectionId", collectionId);
        }
        String artworkToken = item.getArtworkToken();
        if (artworkToken != null) {
            C0953M.m1676q(c18831z, PersonalSocialProfile.Attribute.ARTWORK_TOKEN, artworkToken);
        }
        C0953M.m1675p(c18831z, "playing", Boolean.valueOf(item.isPlaying()));
        C0953M.m1675p(c18831z, "hasExtraBackgroundColor", Boolean.valueOf(item.getHasExtraBackgroundColor()));
        String nameRaw = item.getNameRaw();
        if (nameRaw != null) {
            C0953M.m1676q(c18831z, "nameRaw", nameRaw);
        }
        c18831z.m25080b(C18818m.m25060b(Integer.valueOf(item.getSearchWeight())), "searchWeight");
        c18831z.m25080b(C18818m.m25060b(Integer.valueOf(item.getAudioTraits())), "audioTraits");
        C0953M.m1675p(c18831z, "mediaKindVideo", Boolean.valueOf(item.getIsMediaKindVideo()));
        C0953M.m1675p(c18831z, "masteredForItunes", Boolean.valueOf(item.getIsMasteredForItunes()));
        c18831z.m25080b(C18818m.m25060b(Long.valueOf(item.getReportingAdamId())), "reportingAdamId");
        c18831z.m25080b(C18818m.m25060b(Integer.valueOf(item.getCachedAudioTraits())), "cachedAudioTraits");
        c18831z.m25080b(C18818m.m25060b(Integer.valueOf(item.getDownloadedAudioTrait())), "downloadedAudioTrait");
        C0953M.m1675p(c18831z, "artistUploadedContent", Boolean.valueOf(item.isArtistUploadedContent()));
        C0953M.m1675p(c18831z, "fromCollaborativeContainer", Boolean.valueOf(item.isFromCollaborativeContainer()));
        c18831z.m25080b(C18818m.m25060b(Integer.valueOf(item.containerCollaboratorStatus())), "containerCollaboratorStatus");
        c18831z.m25080b(C18818m.m25060b(Long.valueOf(item.reactionCount())), "reactionCount");
        c18831z.m25080b(C18818m.m25060b(Long.valueOf(item.getAssetAdamId())), "assetAdamId");
        return c18831z.m25079a().toString();
    }

    /* JADX INFO: renamed from: b */
    public static final Contact m19271b(String str) {
        AbstractC18817l abstractC18817l;
        Boolean boolM25064f;
        Boolean boolM25064f2;
        Float fM2966p;
        Boolean boolM25064f3;
        try {
            AbstractC18817l abstractC18817lM25054e = AbstractC18808c.f60459d.m25054e(str);
            if (abstractC18817lM25054e instanceof C18830y) {
                Contact contact = new Contact();
                AbstractC18817l abstractC18817l2 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("contactId");
                if (abstractC18817l2 != null) {
                    AbstractC18803B abstractC18803BM25070l = C18818m.m25070l(abstractC18817l2);
                    String strMo25048d = abstractC18803BM25070l instanceof C18828w ? null : abstractC18803BM25070l.mo25048d();
                    if (strMo25048d != null) {
                        m19272c(contact, "contactId", strMo25048d);
                    }
                }
                AbstractC18817l abstractC18817l3 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("payload");
                if (abstractC18817l3 != null) {
                    AbstractC18803B abstractC18803BM25070l2 = C18818m.m25070l(abstractC18817l3);
                    String strMo25048d2 = abstractC18803BM25070l2 instanceof C18828w ? null : abstractC18803BM25070l2.mo25048d();
                    if (strMo25048d2 != null) {
                        m19272c(contact, "payload", strMo25048d2);
                    }
                }
                AbstractC18817l abstractC18817l4 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("socialProfileId");
                if (abstractC18817l4 != null) {
                    AbstractC18803B abstractC18803BM25070l3 = C18818m.m25070l(abstractC18817l4);
                    String strMo25048d3 = abstractC18803BM25070l3 instanceof C18828w ? null : abstractC18803BM25070l3.mo25048d();
                    if (strMo25048d3 != null) {
                        m19272c(contact, "socialProfileId", strMo25048d3);
                    }
                }
                AbstractC18817l abstractC18817l5 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("isOnBoarded");
                if (abstractC18817l5 != null && (boolM25064f3 = C18818m.m25064f(C18818m.m25070l(abstractC18817l5))) != null) {
                    m19272c(contact, "isOnBoarded", boolM25064f3);
                }
                AbstractC18817l abstractC18817l6 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("weight");
                if (abstractC18817l6 != null && (fM2966p = C1731v.m2966p(C18818m.m25070l(abstractC18817l6).mo25048d())) != null) {
                    m19272c(contact, "weight", Float.valueOf(fM2966p.floatValue()));
                }
                AbstractC18817l abstractC18817l7 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get(PersonalSocialProfile.Attribute.IS_PRIVATE);
                if (abstractC18817l7 != null && (boolM25064f2 = C18818m.m25064f(C18818m.m25070l(abstractC18817l7))) != null) {
                    m19272c(contact, PersonalSocialProfile.Attribute.IS_PRIVATE, boolM25064f2);
                }
                AbstractC18817l abstractC18817l8 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("isVerified");
                if (abstractC18817l8 != null && (boolM25064f = C18818m.m25064f(C18818m.m25070l(abstractC18817l8))) != null) {
                    m19272c(contact, "isVerified", boolM25064f);
                }
                AbstractC18817l abstractC18817l9 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("name");
                if (abstractC18817l9 != null) {
                    AbstractC18803B abstractC18803BM25070l4 = C18818m.m25070l(abstractC18817l9);
                    String strMo25048d4 = abstractC18803BM25070l4 instanceof C18828w ? null : abstractC18803BM25070l4.mo25048d();
                    if (strMo25048d4 != null) {
                        m19272c(contact, "name", strMo25048d4);
                    }
                }
                AbstractC18817l abstractC18817l10 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("reason");
                if (abstractC18817l10 != null && (abstractC18817l10 instanceof C18830y)) {
                    Iterator<Map.Entry<String, AbstractC18817l>> it = ((C18830y) abstractC18817l10).f60503a.entrySet().iterator();
                    while (it.hasNext()) {
                        AbstractC18817l value = it.next().getValue();
                        if ((value instanceof AbstractC18803B) && ((AbstractC18803B) value).mo25049f()) {
                            m19272c(contact, "stringForDisplay", ((AbstractC18803B) value).mo25048d());
                            break;
                        }
                    }
                }
                AbstractC18817l abstractC18817l11 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("profileImage");
                if (abstractC18817l11 != null && (abstractC18817l11 instanceof C18830y) && (abstractC18817l = (AbstractC18817l) ((C18830y) abstractC18817l11).get("url")) != null) {
                    AbstractC18803B abstractC18803BM25070l5 = C18818m.m25070l(abstractC18817l);
                    String strMo25048d5 = abstractC18803BM25070l5 instanceof C18828w ? null : abstractC18803BM25070l5.mo25048d();
                    if (strMo25048d5 != null) {
                        m19272c(contact, "profileImage", strMo25048d5);
                    }
                }
                return contact;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final void m19272c(Contact contact, String str, Object obj) {
        try {
            Field declaredField = Contact.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(contact, obj);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static Serializable m19273d(AbstractC18817l abstractC18817l) {
        Double dValueOf = null;
        if (abstractC18817l instanceof C18828w) {
            return null;
        }
        if (abstractC18817l instanceof AbstractC18803B) {
            AbstractC18803B abstractC18803B = (AbstractC18803B) abstractC18817l;
            if (abstractC18803B.mo25049f()) {
                return abstractC18803B.mo25048d();
            }
            if (C18818m.m25064f(abstractC18803B) != null) {
                return Boolean.valueOf(C18818m.m25063e(abstractC18803B));
            }
            if (C18818m.m25067i(abstractC18803B) != null) {
                return Integer.valueOf(C18818m.m25066h(abstractC18803B));
            }
            if (C18818m.m25072n(abstractC18803B) != null) {
                return Long.valueOf(C18818m.m25071m(abstractC18803B));
            }
            String strMo25048d = abstractC18803B.mo25048d();
            C19981l.m26525g(strMo25048d, "<this>");
            try {
                if (C1731v.m2964n(strMo25048d)) {
                    dValueOf = Double.valueOf(Double.parseDouble(strMo25048d));
                }
            } catch (NumberFormatException unused) {
            }
            return dValueOf != null ? Double.valueOf(Double.parseDouble(abstractC18803B.mo25048d())) : abstractC18803B.toString();
        }
        if (abstractC18817l instanceof C18809d) {
            Iterable iterable = (Iterable) abstractC18817l;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(m19273d((AbstractC18817l) it.next()));
            }
            return arrayList;
        }
        if (!(abstractC18817l instanceof C18830y)) {
            throw new C8537n();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, AbstractC18817l> entry : ((C18830y) abstractC18817l).f60503a.entrySet()) {
            linkedHashMap.put(entry.getKey(), m19273d(entry.getValue()));
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC18817l m19274e(Object obj) {
        if (obj instanceof String) {
            return C18818m.m25061c((String) obj);
        }
        if (obj instanceof Number) {
            return C18818m.m25060b((Number) obj);
        }
        if (obj instanceof Boolean) {
            return C18818m.m25059a((Boolean) obj);
        }
        boolean z10 = obj instanceof Artwork;
        C18823r c18823r = f52437a;
        if (z10) {
            return c18823r.m25052c(ArtworkSerializer.INSTANCE, obj);
        }
        if (obj instanceof Gradient) {
            return c18823r.m25052c(Gradient.INSTANCE.serializer(), obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                return C18818m.m25061c(obj.toString());
            }
            C18810e c18810e = new C18810e();
            for (Object obj2 : (Iterable) obj) {
                if (obj2 != null) {
                    c18810e.m25055a(m19274e(obj2));
                } else {
                    c18810e.m25055a(C18828w.INSTANCE);
                }
            }
            return c18810e.m25056b();
        }
        C18831z c18831z = new C18831z();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            String strValueOf = String.valueOf(key);
            if (value != null) {
                c18831z.m25080b(m19274e(value), strValueOf);
            } else {
                c18831z.m25080b(C18828w.INSTANCE, strValueOf);
            }
        }
        return c18831z.m25079a();
    }

    /* JADX INFO: renamed from: f */
    public static Object m19275f(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                return ((obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof String)) ? obj : obj.toString();
            }
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(m19275f(it.next()));
            }
            return arrayList;
        }
        Set<Map.Entry> setEntrySet = ((Map) obj).entrySet();
        int iM14317n = C10055G.m14317n(C10077p.m14397A(setEntrySet, 10));
        if (iM14317n < 16) {
            iM14317n = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
        for (Map.Entry entry : setEntrySet) {
            Pair pair = new Pair(String.valueOf(entry.getKey()), m19275f(entry.getValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: g */
    public static final MediaPlayerException m19276g(String jsonString) {
        Boolean boolM25064f;
        Integer numM25067i;
        C19981l.m26525g(jsonString, "jsonString");
        try {
            C18830y c18830yM25069k = C18818m.m25069k(AbstractC18808c.f60459d.m25054e(jsonString));
            AbstractC18817l abstractC18817l = (AbstractC18817l) c18830yM25069k.get("type");
            MediaPlayerException mediaPlayerException = new MediaPlayerException((abstractC18817l == null || (numM25067i = C18818m.m25067i(C18818m.m25070l(abstractC18817l))) == null) ? 0 : numM25067i.intValue(), null);
            AbstractC18817l abstractC18817l2 = (AbstractC18817l) c18830yM25069k.get("canSuppressSequential");
            if (abstractC18817l2 != null && (boolM25064f = C18818m.m25064f(C18818m.m25070l(abstractC18817l2))) != null) {
                mediaPlayerException.setCanSuppressSequential(boolM25064f.booleanValue());
            }
            AbstractC18817l abstractC18817l3 = (AbstractC18817l) c18830yM25069k.get("extraParams");
            if (abstractC18817l3 instanceof C18830y) {
                for (Map.Entry<String, AbstractC18817l> entry : ((C18830y) abstractC18817l3).f60503a.entrySet()) {
                    String key = entry.getKey();
                    AbstractC18817l value = entry.getValue();
                    if ((value instanceof AbstractC18803B) && ((AbstractC18803B) value).mo25049f()) {
                        mediaPlayerException.setParams(key, ((AbstractC18803B) value).mo25048d());
                    }
                }
            }
            return mediaPlayerException;
        } catch (Exception unused) {
            return new MediaPlayerException();
        }
    }

    /* JADX INFO: renamed from: h */
    public static final PendingDialog m19277h(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            C18823r c18823r = f52439c;
            c18823r.getClass();
            return (PendingDialog) c18823r.m25051b(PendingDialog.INSTANCE.serializer(), str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final Exception m19278i(String jsonString, String className) {
        String strMo25048d;
        C19981l.m26525g(jsonString, "jsonString");
        C19981l.m26525g(className, "className");
        try {
            AbstractC18817l abstractC18817l = (AbstractC18817l) C18818m.m25069k(AbstractC18808c.f60459d.m25054e(jsonString)).get("message");
            if (abstractC18817l != null) {
                AbstractC18803B abstractC18803BM25070l = C18818m.m25070l(abstractC18817l);
                strMo25048d = abstractC18803BM25070l instanceof C18828w ? null : abstractC18803BM25070l.mo25048d();
            }
            if (className.equals("java.io.IOException")) {
                return new IOException(strMo25048d);
            }
            return className.equals("java.lang.IllegalStateException") ? new IllegalStateException(strMo25048d) : new Exception(strMo25048d);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static final Integer m19279j(AbstractC18817l abstractC18817l) {
        AbstractC18803B abstractC18803B = abstractC18817l instanceof AbstractC18803B ? (AbstractC18803B) abstractC18817l : null;
        if (abstractC18803B != null) {
            return C18818m.m25067i(abstractC18803B);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static final SocialProfile m19280k(String str) {
        Boolean boolM25064f;
        Boolean boolM25064f2;
        try {
            AbstractC18817l abstractC18817lM25054e = AbstractC18808c.f60459d.m25054e(str);
            if (abstractC18817lM25054e instanceof C18830y) {
                SocialProfile socialProfile = new SocialProfile();
                AbstractC18817l abstractC18817l = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get(PersonalSocialProfile.Attribute.HANDLE);
                if (abstractC18817l != null) {
                    AbstractC18803B abstractC18803BM25070l = C18818m.m25070l(abstractC18817l);
                    String strMo25048d = abstractC18803BM25070l instanceof C18828w ? null : abstractC18803BM25070l.mo25048d();
                    if (strMo25048d != null) {
                        socialProfile.setHandle(strMo25048d);
                    }
                }
                AbstractC18817l abstractC18817l2 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("name");
                if (abstractC18817l2 != null) {
                    AbstractC18803B abstractC18803BM25070l2 = C18818m.m25070l(abstractC18817l2);
                    String strMo25048d2 = abstractC18803BM25070l2 instanceof C18828w ? null : abstractC18803BM25070l2.mo25048d();
                    if (strMo25048d2 != null) {
                        socialProfile.setName(strMo25048d2);
                    }
                }
                AbstractC18817l abstractC18817l3 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("socialProfileId");
                if (abstractC18817l3 != null) {
                    AbstractC18803B abstractC18803BM25070l3 = C18818m.m25070l(abstractC18817l3);
                    String strMo25048d3 = abstractC18803BM25070l3 instanceof C18828w ? null : abstractC18803BM25070l3.mo25048d();
                    if (strMo25048d3 != null) {
                        socialProfile.socialProfileId = strMo25048d3;
                    }
                }
                AbstractC18817l abstractC18817l4 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get(PersonalSocialProfile.Attribute.IS_PRIVATE);
                if (abstractC18817l4 != null && (boolM25064f2 = C18818m.m25064f(C18818m.m25070l(abstractC18817l4))) != null) {
                    socialProfile.isPrivate = boolM25064f2.booleanValue();
                }
                AbstractC18817l abstractC18817l5 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("shortUrl");
                if (abstractC18817l5 != null) {
                    AbstractC18803B abstractC18803BM25070l4 = C18818m.m25070l(abstractC18817l5);
                    String strMo25048d4 = abstractC18803BM25070l4 instanceof C18828w ? null : abstractC18803BM25070l4.mo25048d();
                    if (strMo25048d4 != null) {
                        socialProfile.setShortUrl(strMo25048d4);
                    }
                }
                AbstractC18817l abstractC18817l6 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("networkBadgeUrl");
                if (abstractC18817l6 != null) {
                    AbstractC18803B abstractC18803BM25070l5 = C18818m.m25070l(abstractC18817l6);
                    String strMo25048d5 = abstractC18803BM25070l5 instanceof C18828w ? null : abstractC18803BM25070l5.mo25048d();
                    if (strMo25048d5 != null) {
                        socialProfile.setNetworkBadgeUrl(strMo25048d5);
                    }
                }
                AbstractC18817l abstractC18817l7 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("isVerified");
                if (abstractC18817l7 != null && (boolM25064f = C18818m.m25064f(C18818m.m25070l(abstractC18817l7))) != null) {
                    socialProfile.isVerified = boolM25064f.booleanValue();
                }
                AbstractC18817l abstractC18817l8 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get(SocialProfileRoomViewModel.ATTRIBUTE_FOLLOW_STATE);
                if (abstractC18817l8 != null) {
                    AbstractC18803B abstractC18803BM25070l6 = C18818m.m25070l(abstractC18817l8);
                    String strMo25048d6 = abstractC18803BM25070l6 instanceof C18828w ? null : abstractC18803BM25070l6.mo25048d();
                    if (strMo25048d6 != null) {
                        try {
                            socialProfile.setSocialProfileFollowStatus(SocialProfileStatus.valueOf(strMo25048d6));
                            Unit unit = Unit.f64582a;
                        } catch (Exception unused) {
                        }
                    }
                }
                AbstractC18817l abstractC18817l9 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("topGenres");
                if (abstractC18817l9 != null) {
                    C18809d c18809dM25068j = C18818m.m25068j(abstractC18817l9);
                    ArrayList arrayList = new ArrayList();
                    Iterator<AbstractC18817l> it = c18809dM25068j.f60463a.iterator();
                    while (it.hasNext()) {
                        AbstractC18803B abstractC18803BM25070l7 = C18818m.m25070l(it.next());
                        String strMo25048d7 = abstractC18803BM25070l7 instanceof C18828w ? null : abstractC18803BM25070l7.mo25048d();
                        if (strMo25048d7 != null) {
                            arrayList.add(strMo25048d7);
                        }
                    }
                    socialProfile.genreExplanation = arrayList;
                }
                return socialProfile;
            }
        } catch (Exception unused2) {
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final String m19281l(Map<?, ?> map) {
        if (map.isEmpty()) {
            return "{}";
        }
        Set<Map.Entry<?, ?>> setEntrySet = map.entrySet();
        int iM14317n = C10055G.m14317n(C10077p.m14397A(setEntrySet, 10));
        if (iM14317n < 16) {
            iM14317n = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pair = new Pair(String.valueOf(entry.getKey()), m19275f(entry.getValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        C18823r c18823r = f52438b;
        return c18823r.m25053d(new C18523L(C18566o0.f59891a, C10375a.m14870b(C1097b.m1804d(c18823r.f60461b, C19965G.f64588a.mo26494b(Object.class)))), linkedHashMap);
    }

    /* JADX INFO: renamed from: m */
    public static final CommandPayload m19282m(String str) {
        TemplateParameters templateParametersM19287r;
        Integer numM25067i;
        Integer numM25067i2;
        Long lM25072n;
        Long lM25072n2;
        Integer numM25067i3;
        if (str != null && str.length() != 0) {
            try {
                AbstractC18817l abstractC18817lM25054e = f52437a.m25054e(str);
                if (abstractC18817lM25054e instanceof C18830y) {
                    CommandPayload commandPayload = new CommandPayload();
                    AbstractC18817l abstractC18817l = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("messageType");
                    if (abstractC18817l != null) {
                        AbstractC18803B abstractC18803BM25070l = C18818m.m25070l(abstractC18817l);
                        String strMo25048d = abstractC18803BM25070l instanceof C18828w ? null : abstractC18803BM25070l.mo25048d();
                        if (strMo25048d != null) {
                            commandPayload.setMessageType(CommandPayload.InAppMessageType.getEnum(strMo25048d));
                        }
                    }
                    AbstractC18817l abstractC18817l2 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("priority");
                    if (abstractC18817l2 != null && (numM25067i3 = C18818m.m25067i(C18818m.m25070l(abstractC18817l2))) != null) {
                        commandPayload.setPriority(numM25067i3.intValue());
                    }
                    AbstractC18817l abstractC18817l3 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_STARTS_AT);
                    if (abstractC18817l3 != null && (lM25072n2 = C18818m.m25072n(C18818m.m25070l(abstractC18817l3))) != null) {
                        commandPayload.setNotBefore(lM25072n2.longValue());
                    }
                    AbstractC18817l abstractC18817l4 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_EXPIRES_AT);
                    if (abstractC18817l4 != null && (lM25072n = C18818m.m25072n(C18818m.m25070l(abstractC18817l4))) != null) {
                        commandPayload.setNotAfter(lM25072n.longValue());
                    }
                    AbstractC18817l abstractC18817l5 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("maxUsage");
                    if (abstractC18817l5 != null && (numM25067i2 = C18818m.m25067i(C18818m.m25070l(abstractC18817l5))) != null) {
                        commandPayload.setMaxUsage(numM25067i2.intValue());
                    }
                    AbstractC18817l abstractC18817l6 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("currentUsage");
                    if (abstractC18817l6 != null && (numM25067i = C18818m.m25067i(C18818m.m25070l(abstractC18817l6))) != null) {
                        commandPayload.setCurrentUsage(numM25067i.intValue());
                    }
                    AbstractC18817l abstractC18817l7 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TEMPLATE_PARAMETERS);
                    if (abstractC18817l7 != null && (templateParametersM19287r = m19287r(abstractC18817l7.toString())) != null) {
                        commandPayload.setParameters(templateParametersM19287r);
                    }
                    AbstractC18817l abstractC18817l8 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("parameterString");
                    if (abstractC18817l8 != null) {
                        AbstractC18803B abstractC18803BM25070l2 = C18818m.m25070l(abstractC18817l8);
                        String strMo25048d2 = abstractC18803BM25070l2 instanceof C18828w ? null : abstractC18803BM25070l2.mo25048d();
                        if (strMo25048d2 != null) {
                            commandPayload.setParameterString(strMo25048d2);
                        }
                    }
                    return commandPayload;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static final InappPayload m19283n(String str) {
        CommandPayload commandPayloadM19282m;
        Long lM25072n;
        if (str != null && str.length() != 0) {
            try {
                AbstractC18817l abstractC18817lM25054e = f52437a.m25054e(str);
                if (abstractC18817lM25054e instanceof C18830y) {
                    InappPayload inappPayload = new InappPayload();
                    AbstractC18817l abstractC18817l = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_SERIALNUMBER);
                    if (abstractC18817l != null && (lM25072n = C18818m.m25072n(C18818m.m25070l(abstractC18817l))) != null) {
                        inappPayload.setSerialNumber(lM25072n.longValue());
                    }
                    AbstractC18817l abstractC18817l2 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("commandType");
                    if (abstractC18817l2 != null) {
                        AbstractC18803B abstractC18803BM25070l = C18818m.m25070l(abstractC18817l2);
                        String strMo25048d = abstractC18803BM25070l instanceof C18828w ? null : abstractC18803BM25070l.mo25048d();
                        if (strMo25048d != null) {
                            inappPayload.setCommandType(InappNotifcationCommandType.valueOf(strMo25048d));
                        }
                    }
                    AbstractC18817l abstractC18817l3 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_BUNDLEID);
                    if (abstractC18817l3 != null) {
                        AbstractC18803B abstractC18803BM25070l2 = C18818m.m25070l(abstractC18817l3);
                        String strMo25048d2 = abstractC18803BM25070l2 instanceof C18828w ? null : abstractC18803BM25070l2.mo25048d();
                        if (strMo25048d2 != null) {
                            inappPayload.setBundleId(strMo25048d2);
                        }
                    }
                    AbstractC18817l abstractC18817l4 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_BANNERID);
                    if (abstractC18817l4 != null) {
                        AbstractC18803B abstractC18803BM25070l3 = C18818m.m25070l(abstractC18817l4);
                        String strMo25048d3 = abstractC18803BM25070l3 instanceof C18828w ? null : abstractC18803BM25070l3.mo25048d();
                        if (strMo25048d3 != null) {
                            inappPayload.setBannerId(strMo25048d3);
                        }
                    }
                    AbstractC18817l abstractC18817l5 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("bannerSetId");
                    if (abstractC18817l5 != null) {
                        AbstractC18803B abstractC18803BM25070l4 = C18818m.m25070l(abstractC18817l5);
                        String strMo25048d4 = abstractC18803BM25070l4 instanceof C18828w ? null : abstractC18803BM25070l4.mo25048d();
                        if (strMo25048d4 != null) {
                            inappPayload.setBannerSetId(strMo25048d4);
                        }
                    }
                    AbstractC18817l abstractC18817l6 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("bannerTarget");
                    if (abstractC18817l6 != null) {
                        AbstractC18803B abstractC18803BM25070l5 = C18818m.m25070l(abstractC18817l6);
                        String strMo25048d5 = abstractC18803BM25070l5 instanceof C18828w ? null : abstractC18803BM25070l5.mo25048d();
                        if (strMo25048d5 != null) {
                            inappPayload.setBannerTarget(BannerTargetLocation.getEnum(strMo25048d5));
                        }
                    }
                    AbstractC18817l abstractC18817l7 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("payload");
                    if (abstractC18817l7 == null) {
                        abstractC18817l7 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("commandPayload");
                    }
                    if (abstractC18817l7 != null && (commandPayloadM19282m = m19282m(abstractC18817l7.toString())) != null) {
                        inappPayload.setCommandPayload(commandPayloadM19282m);
                    }
                    return inappPayload;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static final InappPayloadAps m19284o(String str) {
        InappPayload inappPayloadM19283n;
        Integer numM25067i;
        if (str != null && str.length() != 0) {
            try {
                AbstractC18817l abstractC18817lM25054e = f52437a.m25054e(str);
                if (abstractC18817lM25054e instanceof C18830y) {
                    Constructor declaredConstructor = InappPayloadAps.class.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    InappPayloadAps inappPayloadAps = (InappPayloadAps) declaredConstructor.newInstance(new Object[0]);
                    AbstractC18817l abstractC18817l = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("payloadType");
                    if (abstractC18817l != null) {
                        AbstractC18803B abstractC18803BM25070l = C18818m.m25070l(abstractC18817l);
                        String strMo25048d = abstractC18803BM25070l instanceof C18828w ? null : abstractC18803BM25070l.mo25048d();
                        if (strMo25048d != null) {
                            C19981l.m26522d(inappPayloadAps);
                            m19290u(inappPayloadAps, "payloadType", strMo25048d);
                        }
                    }
                    AbstractC18817l abstractC18817l2 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("payloadVersion");
                    if (abstractC18817l2 != null && (numM25067i = C18818m.m25067i(C18818m.m25070l(abstractC18817l2))) != null) {
                        int iIntValue = numM25067i.intValue();
                        C19981l.m26522d(inappPayloadAps);
                        m19290u(inappPayloadAps, "payloadVersion", Integer.valueOf(iIntValue));
                    }
                    AbstractC18817l abstractC18817l3 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("payload");
                    if (abstractC18817l3 != null && (inappPayloadM19283n = m19283n(abstractC18817l3.toString())) != null) {
                        C19981l.m26522d(inappPayloadAps);
                        m19290u(inappPayloadAps, "payload", inappPayloadM19283n);
                    }
                    return inappPayloadAps;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static final StoreLoc m19285p(String str) {
        if (str == null) {
            return null;
        }
        C18823r c18823r = f52437a;
        c18823r.getClass();
        return (StoreLoc) c18823r.m25051b(C10375a.m14870b(StoreLoc.INSTANCE.serializer()), str);
    }

    /* JADX INFO: renamed from: q */
    public static final LinkedHashMap m19286q(String str) {
        if (str == null) {
            return null;
        }
        try {
            AbstractC18817l abstractC18817lM25054e = AbstractC18808c.f60459d.m25054e(str);
            if (!(abstractC18817lM25054e instanceof C18830y)) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, AbstractC18817l> entry : ((C18830y) abstractC18817lM25054e).f60503a.entrySet()) {
                linkedHashMap.put(entry.getKey(), m19273d(entry.getValue()));
            }
            return linkedHashMap;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    public static final TemplateParameters m19287r(String str) {
        if (str != null && str.length() != 0) {
            try {
                AbstractC18817l abstractC18817lM25054e = f52437a.m25054e(str);
                if (abstractC18817lM25054e instanceof C18830y) {
                    TemplateParameters templateParameters = new TemplateParameters();
                    AbstractC18817l abstractC18817l = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("artworkUrl");
                    if (abstractC18817l != null) {
                        AbstractC18803B abstractC18803BM25070l = C18818m.m25070l(abstractC18817l);
                        String strMo25048d = abstractC18803BM25070l instanceof C18828w ? null : abstractC18803BM25070l.mo25048d();
                        if (strMo25048d != null) {
                            m19290u(templateParameters, "artworkUrl", strMo25048d);
                        }
                    }
                    AbstractC18817l abstractC18817l2 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("titleCopy");
                    if (abstractC18817l2 != null) {
                        AbstractC18803B abstractC18803BM25070l2 = C18818m.m25070l(abstractC18817l2);
                        String strMo25048d2 = abstractC18803BM25070l2 instanceof C18828w ? null : abstractC18803BM25070l2.mo25048d();
                        if (strMo25048d2 != null) {
                            m19290u(templateParameters, "titleCopy", strMo25048d2);
                        }
                    }
                    AbstractC18817l abstractC18817l3 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("bodyCopy");
                    if (abstractC18817l3 != null) {
                        AbstractC18803B abstractC18803BM25070l3 = C18818m.m25070l(abstractC18817l3);
                        String strMo25048d3 = abstractC18803BM25070l3 instanceof C18828w ? null : abstractC18803BM25070l3.mo25048d();
                        if (strMo25048d3 != null) {
                            m19290u(templateParameters, "bodyCopy", strMo25048d3);
                        }
                    }
                    AbstractC18817l abstractC18817l4 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("legalNoticeCopy");
                    if (abstractC18817l4 != null) {
                        AbstractC18803B abstractC18803BM25070l4 = C18818m.m25070l(abstractC18817l4);
                        String strMo25048d4 = abstractC18803BM25070l4 instanceof C18828w ? null : abstractC18803BM25070l4.mo25048d();
                        if (strMo25048d4 != null) {
                            m19290u(templateParameters, "legalNoticeCopy", strMo25048d4);
                        }
                    }
                    AbstractC18817l abstractC18817l5 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("buttonCopy");
                    if (abstractC18817l5 != null) {
                        AbstractC18803B abstractC18803BM25070l5 = C18818m.m25070l(abstractC18817l5);
                        String strMo25048d5 = abstractC18803BM25070l5 instanceof C18828w ? null : abstractC18803BM25070l5.mo25048d();
                        if (strMo25048d5 != null) {
                            m19290u(templateParameters, "buttonCopy", strMo25048d5);
                        }
                    }
                    AbstractC18817l abstractC18817l6 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("actionType");
                    if (abstractC18817l6 != null) {
                        AbstractC18803B abstractC18803BM25070l6 = C18818m.m25070l(abstractC18817l6);
                        String strMo25048d6 = abstractC18803BM25070l6 instanceof C18828w ? null : abstractC18803BM25070l6.mo25048d();
                        if (strMo25048d6 != null) {
                            templateParameters.setActionType(strMo25048d6);
                        }
                    }
                    AbstractC18817l abstractC18817l7 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get(SearchEvent.SEARCH_URL);
                    if (abstractC18817l7 != null) {
                        AbstractC18803B abstractC18803BM25070l7 = C18818m.m25070l(abstractC18817l7);
                        String strMo25048d7 = abstractC18803BM25070l7 instanceof C18828w ? null : abstractC18803BM25070l7.mo25048d();
                        if (strMo25048d7 != null) {
                            templateParameters.setActionUrl(strMo25048d7);
                        }
                    }
                    AbstractC18817l abstractC18817l8 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get(TtmlNode.TAG_STYLE);
                    if (abstractC18817l8 != null) {
                        AbstractC18803B abstractC18803BM25070l8 = C18818m.m25070l(abstractC18817l8);
                        String strMo25048d8 = abstractC18803BM25070l8 instanceof C18828w ? null : abstractC18803BM25070l8.mo25048d();
                        if (strMo25048d8 != null) {
                            templateParameters.setDisplayStyle(TemplateParameters.DisplayStyle.getEnum(strMo25048d8));
                        }
                    }
                    AbstractC18817l abstractC18817l9 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("type");
                    if (abstractC18817l9 != null) {
                        AbstractC18803B abstractC18803BM25070l9 = C18818m.m25070l(abstractC18817l9);
                        String strMo25048d9 = abstractC18803BM25070l9 instanceof C18828w ? null : abstractC18803BM25070l9.mo25048d();
                        if (strMo25048d9 != null) {
                            templateParameters.setType(strMo25048d9);
                        }
                    }
                    AbstractC18817l abstractC18817l10 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get(MimeTypes.BASE_TYPE_TEXT);
                    if (abstractC18817l10 != null) {
                        AbstractC18803B abstractC18803BM25070l10 = C18818m.m25070l(abstractC18817l10);
                        String strMo25048d10 = abstractC18803BM25070l10 instanceof C18828w ? null : abstractC18803BM25070l10.mo25048d();
                        if (strMo25048d10 != null) {
                            templateParameters.setText(strMo25048d10);
                        }
                    }
                    AbstractC18817l abstractC18817l11 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("compactText");
                    if (abstractC18817l11 != null) {
                        AbstractC18803B abstractC18803BM25070l11 = C18818m.m25070l(abstractC18817l11);
                        String strMo25048d11 = abstractC18803BM25070l11 instanceof C18828w ? null : abstractC18803BM25070l11.mo25048d();
                        if (strMo25048d11 != null) {
                            templateParameters.setCompactText(strMo25048d11);
                        }
                    }
                    return templateParameters;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static final String m19288s(Throwable exception) {
        C19981l.m26525g(exception, "exception");
        Pair pair = new Pair("message", exception.getMessage());
        Pair pair2 = new Pair("className", exception.getClass().getName());
        StackTraceElement[] stackTrace = exception.getStackTrace();
        C19981l.m26524f(stackTrace, "getStackTrace(...)");
        ArrayList arrayList = new ArrayList(stackTrace.length);
        for (StackTraceElement stackTraceElement : stackTrace) {
            arrayList.add(stackTraceElement.toString());
        }
        return m19281l(C10056H.m14324s(pair, pair2, new Pair("stackTrace", arrayList)));
    }

    /* JADX INFO: renamed from: t */
    public static final String m19289t(MediaPlayerException mediaPlayerException) {
        Pair pair = new Pair("message", mediaPlayerException.getMessage());
        Pair pair2 = new Pair("className", MediaPlayerException.class.getName());
        StackTraceElement[] stackTrace = mediaPlayerException.getStackTrace();
        C19981l.m26524f(stackTrace, "getStackTrace(...)");
        ArrayList arrayList = new ArrayList(stackTrace.length);
        for (StackTraceElement stackTraceElement : stackTrace) {
            arrayList.add(stackTraceElement.toString());
        }
        LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(pair, pair2, new Pair("stackTrace", arrayList), new Pair("type", Integer.valueOf(mediaPlayerException.getType())), new Pair("canSuppressSequential", Boolean.valueOf(mediaPlayerException.getCanSuppressSequential())), new Pair("extraParams", mediaPlayerException.getExtraParams()));
        Throwable cause = mediaPlayerException.getCause();
        if (cause != null) {
            Pair pair3 = new Pair("message", cause.getMessage());
            Pair pair4 = new Pair("className", cause.getClass().getName());
            StackTraceElement[] stackTrace2 = cause.getStackTrace();
            C19981l.m26524f(stackTrace2, "getStackTrace(...)");
            ArrayList arrayList2 = new ArrayList(stackTrace2.length);
            for (StackTraceElement stackTraceElement2 : stackTrace2) {
                arrayList2.add(stackTraceElement2.toString());
            }
            linkedHashMapM14325t.put("cause", C10056H.m14324s(pair3, pair4, new Pair("stackTrace", arrayList2)));
        }
        return m19281l(linkedHashMapM14325t);
    }

    /* JADX INFO: renamed from: u */
    public static void m19290u(Object obj, String str, Serializable serializable) {
        Field declaredField;
        try {
            Class<?> superclass = obj.getClass();
            while (true) {
                if (superclass == null) {
                    declaredField = null;
                    break;
                } else {
                    try {
                        declaredField = superclass.getDeclaredField(str);
                        break;
                    } catch (NoSuchFieldException unused) {
                        superclass = superclass.getSuperclass();
                    }
                }
            }
            if (declaredField != null) {
                declaredField.setAccessible(true);
                declaredField.set(obj, serializable);
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: v */
    public static final String m19291v(Object obj) {
        boolean z10 = obj instanceof ITunes.CarrierWrapper;
        C18823r c18823r = f52437a;
        if (z10) {
            return c18823r.m25053d(C1097b.m1804d(c18823r.f60461b, C19965G.f64588a.mo26494b(ITunes.CarrierWrapper.class)), obj);
        }
        if (obj instanceof AcknowledgementRequest) {
            c18823r.getClass();
            return c18823r.m25053d(AcknowledgementRequest.INSTANCE.serializer(), obj);
        }
        if (obj instanceof StoreLoc) {
            c18823r.getClass();
            return c18823r.m25053d(StoreLoc.INSTANCE.serializer(), obj);
        }
        if (obj instanceof CoverArtworkRecipe) {
            c18823r.getClass();
            return c18823r.m25053d(CoverArtworkRecipe.INSTANCE.serializer(), obj);
        }
        if (obj instanceof SocialProfileAdditionalSettings) {
            c18823r.getClass();
            return c18823r.m25053d(SocialProfileAdditionalSettings.INSTANCE.serializer(), obj);
        }
        if (obj instanceof AccountDataResponse) {
            c18823r.getClass();
            return c18823r.m25053d(AccountDataResponse.INSTANCE.serializer(), obj);
        }
        if (obj instanceof ChildAccount) {
            c18823r.getClass();
            return c18823r.m25053d(ChildAccount.INSTANCE.serializer(), obj);
        }
        if (obj instanceof TosDataRequest) {
            c18823r.getClass();
            return c18823r.m25053d(TosDataRequest.INSTANCE.serializer(), obj);
        }
        if (obj instanceof ICloudFamilyMember) {
            c18823r.getClass();
            return c18823r.m25053d(ICloudFamilyMember.INSTANCE.serializer(), obj);
        }
        if (obj instanceof C23716c) {
            c18823r.getClass();
            return c18823r.m25053d(C23716c.Companion.serializer(), obj);
        }
        boolean z11 = obj instanceof Payload;
        C18823r c18823r2 = f52439c;
        if (z11) {
            return c18823r2.m25053d(new C10094f(C19965G.f64588a.mo26494b(Payload.class)), obj);
        }
        if (!(obj instanceof PendingDialog)) {
            throw new C10097i(C1364j.m2297c("Serializer not found for class '", obj.getClass().getSimpleName(), "'."));
        }
        c18823r2.getClass();
        return c18823r2.m25053d(PendingDialog.INSTANCE.serializer(), obj);
    }
}
