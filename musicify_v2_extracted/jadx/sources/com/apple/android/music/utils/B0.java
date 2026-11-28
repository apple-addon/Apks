package com.apple.android.music.utils;

import Sb.A2;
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
import gk.AbstractC5005c;
import gk.C5006d;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gk.r f51059a = gk.s.a(new Ck.J(7));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gk.r f51060b = gk.s.a(new A2(6));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final gk.r f51061c = gk.s.a(new E7.b(4));

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p044bk.c<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f51062a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final p088dk.f f51063b = p088dk.h.c("Any", dk.i.a.f56974a, new p088dk.e[0], new Vb.N(4));

        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            kotlin.jvm.internal.l.g(decoder, "decoder");
            gk.k kVar = decoder instanceof gk.k ? (gk.k) decoder : null;
            if (kVar != null) {
                return kVar.A();
            }
            throw new p044bk.i("Expected JsonDecoder");
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
            return f51063b;
        }

        @Override // p044bk.j
        public final void serialize(ek.d encoder, Object value) {
            kotlin.jvm.internal.l.g(encoder, "encoder");
            kotlin.jvm.internal.l.g(value, "value");
            if (value instanceof Map) {
                gk.z zVar = new gk.z();
                for (Map.Entry entry : ((Map) value).entrySet()) {
                    Object key = entry.getKey();
                    Object value2 = entry.getValue();
                    String strValueOf = String.valueOf(key);
                    if (value2 != null) {
                        zVar.b(B0.e(value2), strValueOf);
                    } else {
                        zVar.b(gk.w.INSTANCE, strValueOf);
                    }
                }
                encoder.P(gk.y.Companion.serializer(), zVar.a());
                return;
            }
            if (value instanceof List) {
                gk.e eVar = new gk.e();
                for (Object obj : (Iterable) value) {
                    if (obj != null) {
                        eVar.a(B0.e(obj));
                    } else {
                        eVar.a(gk.w.INSTANCE);
                    }
                }
                encoder.P(C5006d.Companion.serializer(), eVar.b());
                return;
            }
            if (value instanceof String) {
                encoder.D0((String) value);
                return;
            }
            if (value instanceof Number) {
                encoder.D0(value.toString());
                return;
            }
            if (value instanceof Boolean) {
                encoder.h0(((Boolean) value).booleanValue());
                return;
            }
            if (value instanceof Artwork) {
                encoder.P(ArtworkSerializer.INSTANCE, value);
                return;
            }
            if (value instanceof Gradient) {
                encoder.P(Gradient.INSTANCE.serializer(), value);
                return;
            }
            try {
                p044bk.c cVarQ0 = encoder.a().Q0(kotlin.jvm.internal.G.f62970a.b(value.getClass()), p042bi.x.f36258a);
                if (cVarQ0 == null) {
                    cVarQ0 = null;
                }
                if (cVarQ0 != null) {
                    encoder.P(cVarQ0, value);
                    return;
                }
                gk.r rVar = B0.f51059a;
                value.toString();
                encoder.D0(value.toString());
            } catch (p044bk.i e10) {
                throw new p044bk.i(G4.A.b(value, "AnySerializer: fell through to encodeString for "), e10);
            }
        }
    }

    public static final String a(CollectionItemView item) {
        kotlin.jvm.internal.l.g(item, "item");
        gk.z zVar = new gk.z();
        String caption = item.getCaption();
        if (caption != null) {
            E1.M.q(zVar, "caption", caption);
        }
        zVar.b(gk.m.b(Integer.valueOf(item.getContentType())), "contentType");
        String id2 = item.getId();
        if (id2 != null) {
            E1.M.q(zVar, "id", id2);
        }
        zVar.b(gk.m.b(Float.valueOf(item.getImageAspectRatio())), "imageAspectRatio");
        String imageUrl = item.getImageUrl();
        if (imageUrl != null) {
            E1.M.q(zVar, "imageUrl", imageUrl);
        }
        String imageUrlCacheKey = item.getImageUrlCacheKey();
        if (imageUrlCacheKey != null) {
            E1.M.q(zVar, "imageUrlCacheKey", imageUrlCacheKey);
        }
        String secondaryImageUrl = item.getSecondaryImageUrl();
        if (secondaryImageUrl != null) {
            E1.M.q(zVar, "secondaryImageUrl", secondaryImageUrl);
        }
        String[] imageUrls = item.getImageUrls();
        if (imageUrls != null) {
            ArrayList arrayList = new ArrayList(imageUrls.length);
            for (String str : imageUrls) {
                arrayList.add(gk.m.c(str));
            }
            zVar.b(new C5006d(arrayList), "imageUrls");
        }
        zVar.b(gk.m.b(Integer.valueOf(item.getPosition())), "position");
        zVar.b(gk.m.b(Integer.valueOf(item.getPositionInPlaylist())), "positionInPlaylist");
        zVar.b(gk.m.b(Long.valueOf(item.getPlaylistItemPersistentId())), "playlistItemPersistentId");
        String shortUrl = item.getShortUrl();
        if (shortUrl != null) {
            E1.M.q(zVar, "shortUrl", shortUrl);
        }
        String title = item.getTitle();
        if (title != null) {
            E1.M.q(zVar, "title", title);
        }
        String subTitle = item.getSubTitle();
        if (subTitle != null) {
            E1.M.q(zVar, "subTitle", subTitle);
        }
        String secondarySubTitle = item.getSecondarySubTitle();
        if (secondarySubTitle != null) {
            E1.M.q(zVar, "secondarySubTitle", secondarySubTitle);
        }
        String stationProviderName = item.getStationProviderName();
        if (stationProviderName != null) {
            E1.M.q(zVar, "stationProviderName", stationProviderName);
        }
        String description = item.getDescription();
        if (description != null) {
            E1.M.q(zVar, AMSException.ErrorDescription, description);
        }
        String url = item.getUrl();
        if (url != null) {
            E1.M.q(zVar, "url", url);
        }
        E1.M.p(zVar, PlaybackSource.DOWNLOADED, Boolean.valueOf(item.isDownloaded()));
        String label = item.getLabel();
        if (label != null) {
            E1.M.q(zVar, Constants.ScionAnalytics.PARAM_LABEL, label);
        }
        E1.M.p(zVar, ContentRating.EXPLICIT_VALUE, Boolean.valueOf(item.isExplicit()));
        E1.M.p(zVar, "playableContent", Boolean.valueOf(item.isPlayableContent()));
        E1.M.p(zVar, "inLibrary", Boolean.valueOf(item.isInLibrary()));
        zVar.b(gk.m.b(Integer.valueOf(item.getLibraryContainerState())), "libraryContainerState");
        zVar.b(gk.m.b(Long.valueOf(item.getPersistentId())), "persistentId");
        zVar.b(gk.m.b(Long.valueOf(item.getCollectionPersistentId())), "collectionPersistentId");
        zVar.b(gk.m.b(Integer.valueOf(item.getLikeState())), "likeState");
        zVar.b(gk.m.b(Float.valueOf(item.getProgress())), "progress");
        String roomUrl = item.getRoomUrl();
        if (roomUrl != null) {
            E1.M.q(zVar, "roomUrl", roomUrl);
        }
        String shortDescription = item.getShortDescription();
        if (shortDescription != null) {
            E1.M.q(zVar, "shortDescription", shortDescription);
        }
        E1.M.p(zVar, "following", Boolean.valueOf(item.isFollowing()));
        E1.M.p(zVar, "loading", Boolean.valueOf(item.isLoading()));
        E1.M.p(zVar, "available", Boolean.valueOf(item.isAvailable()));
        E1.M.p(zVar, "folder", Boolean.valueOf(item.isFolder()));
        zVar.b(gk.m.b(Long.valueOf(item.getParentPersistentId())), "parentPersistentId");
        E1.M.p(zVar, "linkExternal", Boolean.valueOf(item.isLinkExternal()));
        E1.M.p(zVar, "smart", Boolean.valueOf(item.isSmart()));
        String recommendationId = item.getRecommendationId();
        if (recommendationId != null) {
            E1.M.q(zVar, "recommendationId", recommendationId);
        }
        E1.M.p(zVar, EditorialElement.DisplayStyle.COMPACT, Boolean.valueOf(item.isCompact()));
        E1.M.p(zVar, "smartGenius", Boolean.valueOf(item.isSmartGenius()));
        E1.M.p(zVar, "dividerVisible", Boolean.valueOf(item.isDividerVisible()));
        E1.M.p(zVar, "popular", Boolean.valueOf(item.isPopular()));
        zVar.b(gk.m.b(Float.valueOf(item.getPopularity())), "popularity");
        String workName = item.getWorkName();
        if (workName != null) {
            E1.M.q(zVar, "workName", workName);
        }
        String movementName = item.getMovementName();
        if (movementName != null) {
            E1.M.q(zVar, "movementName", movementName);
        }
        String pieceId = item.getPieceId();
        if (pieceId != null) {
            E1.M.q(zVar, "pieceId", pieceId);
        }
        zVar.b(gk.m.b(Integer.valueOf(item.getShowWorkAsDisplayName())), "showWorkAsDisplayName");
        E1.M.p(zVar, "impressionEnabled", Boolean.valueOf(item.isImpressionEnabled()));
        zVar.b(gk.m.b(Integer.valueOf(item.getKind())), "kind");
        String workArtistName = item.getWorkArtistName();
        if (workArtistName != null) {
            E1.M.q(zVar, "workArtistName", workArtistName);
        }
        zVar.b(gk.m.b(Integer.valueOf(item.getMovementNumber())), "movementNumber");
        E1.M.p(zVar, "groupedCollection", Boolean.valueOf(item.isGroupedCollection()));
        Collection<CollectionItemView> socialProfiles = item.getSocialProfiles();
        if (socialProfiles != null) {
            ArrayList arrayList2 = new ArrayList();
            for (CollectionItemView collectionItemView : socialProfiles) {
                gk.B bC = collectionItemView != null ? gk.m.c(a(collectionItemView)) : null;
                if (bC != null) {
                    arrayList2.add(bC);
                }
            }
            zVar.b(new C5006d(arrayList2), "socialProfiles");
        }
        zVar.b(gk.m.b(Integer.valueOf(item.getBackgroundColor())), TtmlNode.ATTR_TTS_BACKGROUND_COLOR);
        String artworkBGColor = item.getArtworkBGColor();
        if (artworkBGColor != null) {
            E1.M.q(zVar, "artworkBGColor", artworkBGColor);
        }
        String[] artworkJoeColors = item.getArtworkJoeColors();
        if (artworkJoeColors != null) {
            ArrayList arrayList3 = new ArrayList(artworkJoeColors.length);
            for (String str2 : artworkJoeColors) {
                arrayList3.add(gk.m.c(str2));
            }
            zVar.b(new C5006d(arrayList3), "artworkJoeColors");
        }
        CoverArtworkRecipe coverArtworkRecipe = item.getCoverArtworkRecipe();
        if (coverArtworkRecipe != null) {
            gk.r rVar = f51059a;
            rVar.getClass();
            zVar.b(gk.m.c(rVar.d(CoverArtworkRecipe.INSTANCE.serializer(), coverArtworkRecipe)), "coverArtworkRecipe");
        }
        SocialProfileStatus socialProfileFollowStatus = item.getSocialProfileFollowStatus();
        if (socialProfileFollowStatus != null) {
            zVar.b(gk.m.c("\"" + socialProfileFollowStatus.name() + "\""), "socialProfileFollowStatus");
        }
        E1.M.p(zVar, "sharedPlaylist", Boolean.valueOf(item.isSharedPlaylist()));
        E1.M.p(zVar, "editable", Boolean.valueOf(item.isEditable()));
        E1.M.p(zVar, "hiddenOnSocialProfile", Boolean.valueOf(item.isHiddenOnSocialProfile()));
        String reason = item.getReason();
        if (reason != null) {
            E1.M.q(zVar, "reason", reason);
        }
        zVar.b(gk.m.b(Long.valueOf(item.getFileSize())), "fileSize");
        String cropCode = item.getCropCode();
        if (cropCode != null) {
            E1.M.q(zVar, "cropCode", cropCode);
        }
        String contentTitle1 = item.getContentTitle1();
        if (contentTitle1 != null) {
            E1.M.q(zVar, "contentTitle1", contentTitle1);
        }
        String contentBody1 = item.getContentBody1();
        if (contentBody1 != null) {
            E1.M.q(zVar, "contentBody1", contentBody1);
        }
        String contentTitle2 = item.getContentTitle2();
        if (contentTitle2 != null) {
            E1.M.q(zVar, "contentTitle2", contentTitle2);
        }
        String contentBody2 = item.getContentBody2();
        if (contentBody2 != null) {
            E1.M.q(zVar, "contentBody2", contentBody2);
        }
        String contentTitle3 = item.getContentTitle3();
        if (contentTitle3 != null) {
            E1.M.q(zVar, "contentTitle3", contentTitle3);
        }
        String contentBody3 = item.getContentBody3();
        if (contentBody3 != null) {
            E1.M.q(zVar, "contentBody3", contentBody3);
        }
        String sectionName = item.getSectionName();
        if (sectionName != null) {
            E1.M.q(zVar, "sectionName", sectionName);
        }
        String sectionTitle = item.getSectionTitle();
        if (sectionTitle != null) {
            E1.M.q(zVar, "sectionTitle", sectionTitle);
        }
        String[] formerIds = item.getFormerIds();
        if (formerIds != null) {
            ArrayList arrayList4 = new ArrayList(formerIds.length);
            for (String str3 : formerIds) {
                arrayList4.add(gk.m.c(str3));
            }
            zVar.b(new C5006d(arrayList4), "formerIds");
        }
        E1.M.p(zVar, "preOrder", Boolean.valueOf(item.isPreOrder()));
        String collectionId = item.getCollectionId();
        if (collectionId != null) {
            E1.M.q(zVar, "collectionId", collectionId);
        }
        String artworkToken = item.getArtworkToken();
        if (artworkToken != null) {
            E1.M.q(zVar, PersonalSocialProfile.Attribute.ARTWORK_TOKEN, artworkToken);
        }
        E1.M.p(zVar, "playing", Boolean.valueOf(item.isPlaying()));
        E1.M.p(zVar, "hasExtraBackgroundColor", Boolean.valueOf(item.getHasExtraBackgroundColor()));
        String nameRaw = item.getNameRaw();
        if (nameRaw != null) {
            E1.M.q(zVar, "nameRaw", nameRaw);
        }
        zVar.b(gk.m.b(Integer.valueOf(item.getSearchWeight())), "searchWeight");
        zVar.b(gk.m.b(Integer.valueOf(item.getAudioTraits())), "audioTraits");
        E1.M.p(zVar, "mediaKindVideo", Boolean.valueOf(item.getIsMediaKindVideo()));
        E1.M.p(zVar, "masteredForItunes", Boolean.valueOf(item.getIsMasteredForItunes()));
        zVar.b(gk.m.b(Long.valueOf(item.getReportingAdamId())), "reportingAdamId");
        zVar.b(gk.m.b(Integer.valueOf(item.getCachedAudioTraits())), "cachedAudioTraits");
        zVar.b(gk.m.b(Integer.valueOf(item.getDownloadedAudioTrait())), "downloadedAudioTrait");
        E1.M.p(zVar, "artistUploadedContent", Boolean.valueOf(item.isArtistUploadedContent()));
        E1.M.p(zVar, "fromCollaborativeContainer", Boolean.valueOf(item.isFromCollaborativeContainer()));
        zVar.b(gk.m.b(Integer.valueOf(item.containerCollaboratorStatus())), "containerCollaboratorStatus");
        zVar.b(gk.m.b(Long.valueOf(item.reactionCount())), "reactionCount");
        zVar.b(gk.m.b(Long.valueOf(item.getAssetAdamId())), "assetAdamId");
        return zVar.a().toString();
    }

    public static final Contact b(String str) {
        gk.l lVar;
        Boolean boolF;
        Boolean boolF2;
        Float fP;
        Boolean boolF3;
        try {
            gk.l lVarE = AbstractC5005c.f58899d.e(str);
            if (lVarE instanceof gk.y) {
                Contact contact = new Contact();
                gk.l lVar2 = (gk.l) ((gk.y) lVarE).get("contactId");
                if (lVar2 != null) {
                    gk.B bL = gk.m.l(lVar2);
                    String strD = bL instanceof gk.w ? null : bL.d();
                    if (strD != null) {
                        c(contact, "contactId", strD);
                    }
                }
                gk.l lVar3 = (gk.l) ((gk.y) lVarE).get("payload");
                if (lVar3 != null) {
                    gk.B bL2 = gk.m.l(lVar3);
                    String strD2 = bL2 instanceof gk.w ? null : bL2.d();
                    if (strD2 != null) {
                        c(contact, "payload", strD2);
                    }
                }
                gk.l lVar4 = (gk.l) ((gk.y) lVarE).get("socialProfileId");
                if (lVar4 != null) {
                    gk.B bL3 = gk.m.l(lVar4);
                    String strD3 = bL3 instanceof gk.w ? null : bL3.d();
                    if (strD3 != null) {
                        c(contact, "socialProfileId", strD3);
                    }
                }
                gk.l lVar5 = (gk.l) ((gk.y) lVarE).get("isOnBoarded");
                if (lVar5 != null && (boolF3 = gk.m.f(gk.m.l(lVar5))) != null) {
                    c(contact, "isOnBoarded", boolF3);
                }
                gk.l lVar6 = (gk.l) ((gk.y) lVarE).get("weight");
                if (lVar6 != null && (fP = Gj.v.p(gk.m.l(lVar6).d())) != null) {
                    c(contact, "weight", Float.valueOf(fP.floatValue()));
                }
                gk.l lVar7 = (gk.l) ((gk.y) lVarE).get(PersonalSocialProfile.Attribute.IS_PRIVATE);
                if (lVar7 != null && (boolF2 = gk.m.f(gk.m.l(lVar7))) != null) {
                    c(contact, PersonalSocialProfile.Attribute.IS_PRIVATE, boolF2);
                }
                gk.l lVar8 = (gk.l) ((gk.y) lVarE).get("isVerified");
                if (lVar8 != null && (boolF = gk.m.f(gk.m.l(lVar8))) != null) {
                    c(contact, "isVerified", boolF);
                }
                gk.l lVar9 = (gk.l) ((gk.y) lVarE).get("name");
                if (lVar9 != null) {
                    gk.B bL4 = gk.m.l(lVar9);
                    String strD4 = bL4 instanceof gk.w ? null : bL4.d();
                    if (strD4 != null) {
                        c(contact, "name", strD4);
                    }
                }
                gk.l lVar10 = (gk.l) ((gk.y) lVarE).get("reason");
                if (lVar10 != null && (lVar10 instanceof gk.y)) {
                    Iterator<Map.Entry<String, gk.l>> it = ((gk.y) lVar10).f58943a.entrySet().iterator();
                    while (it.hasNext()) {
                        gk.l value = it.next().getValue();
                        if ((value instanceof gk.B) && ((gk.B) value).f()) {
                            c(contact, "stringForDisplay", ((gk.B) value).d());
                            break;
                        }
                    }
                }
                gk.l lVar11 = (gk.l) ((gk.y) lVarE).get("profileImage");
                if (lVar11 != null && (lVar11 instanceof gk.y) && (lVar = (gk.l) ((gk.y) lVar11).get("url")) != null) {
                    gk.B bL5 = gk.m.l(lVar);
                    String strD5 = bL5 instanceof gk.w ? null : bL5.d();
                    if (strD5 != null) {
                        c(contact, "profileImage", strD5);
                    }
                }
                return contact;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static final void c(Contact contact, String str, Object obj) {
        try {
            Field declaredField = Contact.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(contact, obj);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Serializable d(gk.l lVar) {
        Double dValueOf = null;
        if (lVar instanceof gk.w) {
            return null;
        }
        if (lVar instanceof gk.B) {
            gk.B b10 = (gk.B) lVar;
            if (b10.f()) {
                return b10.d();
            }
            if (gk.m.f(b10) != null) {
                return Boolean.valueOf(gk.m.e(b10));
            }
            if (gk.m.i(b10) != null) {
                return Integer.valueOf(gk.m.h(b10));
            }
            if (gk.m.n(b10) != null) {
                return Long.valueOf(gk.m.m(b10));
            }
            String strD = b10.d();
            kotlin.jvm.internal.l.g(strD, "<this>");
            try {
                if (Gj.v.n(strD)) {
                    dValueOf = Double.valueOf(Double.parseDouble(strD));
                }
            } catch (NumberFormatException unused) {
            }
            return dValueOf != null ? Double.valueOf(Double.parseDouble(b10.d())) : b10.toString();
        }
        if (lVar instanceof C5006d) {
            Iterable iterable = (Iterable) lVar;
            ArrayList arrayList = new ArrayList(p042bi.p.A(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(d((gk.l) it.next()));
            }
            return arrayList;
        }
        if (!(lVar instanceof gk.y)) {
            throw new p020ai.n();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, gk.l> entry : ((gk.y) lVar).f58943a.entrySet()) {
            linkedHashMap.put(entry.getKey(), d(entry.getValue()));
        }
        return linkedHashMap;
    }

    public static gk.l e(Object obj) {
        if (obj instanceof String) {
            return gk.m.c((String) obj);
        }
        if (obj instanceof Number) {
            return gk.m.b((Number) obj);
        }
        if (obj instanceof Boolean) {
            return gk.m.a((Boolean) obj);
        }
        boolean z10 = obj instanceof Artwork;
        gk.r rVar = f51059a;
        if (z10) {
            return rVar.c(ArtworkSerializer.INSTANCE, obj);
        }
        if (obj instanceof Gradient) {
            return rVar.c(Gradient.INSTANCE.serializer(), obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                return gk.m.c(obj.toString());
            }
            gk.e eVar = new gk.e();
            for (Object obj2 : (Iterable) obj) {
                if (obj2 != null) {
                    eVar.a(e(obj2));
                } else {
                    eVar.a(gk.w.INSTANCE);
                }
            }
            return eVar.b();
        }
        gk.z zVar = new gk.z();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            String strValueOf = String.valueOf(key);
            if (value != null) {
                zVar.b(e(value), strValueOf);
            } else {
                zVar.b(gk.w.INSTANCE, strValueOf);
            }
        }
        return zVar.a();
    }

    public static Object f(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                return ((obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof String)) ? obj : obj.toString();
            }
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(p042bi.p.A(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(f(it.next()));
            }
            return arrayList;
        }
        Set<Map.Entry> setEntrySet = ((Map) obj).entrySet();
        int iN = p042bi.G.n(p042bi.p.A(setEntrySet, 10));
        if (iN < 16) {
            iN = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
        for (Map.Entry entry : setEntrySet) {
            Pair pair = new Pair(String.valueOf(entry.getKey()), f(entry.getValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public static final MediaPlayerException g(String jsonString) {
        Boolean boolF;
        Integer numI;
        kotlin.jvm.internal.l.g(jsonString, "jsonString");
        try {
            gk.y yVarK = gk.m.k(AbstractC5005c.f58899d.e(jsonString));
            gk.l lVar = (gk.l) yVarK.get("type");
            MediaPlayerException mediaPlayerException = new MediaPlayerException((lVar == null || (numI = gk.m.i(gk.m.l(lVar))) == null) ? 0 : numI.intValue(), null);
            gk.l lVar2 = (gk.l) yVarK.get("canSuppressSequential");
            if (lVar2 != null && (boolF = gk.m.f(gk.m.l(lVar2))) != null) {
                mediaPlayerException.setCanSuppressSequential(boolF.booleanValue());
            }
            gk.l lVar3 = (gk.l) yVarK.get("extraParams");
            if (lVar3 instanceof gk.y) {
                for (Map.Entry<String, gk.l> entry : ((gk.y) lVar3).f58943a.entrySet()) {
                    String key = entry.getKey();
                    gk.l value = entry.getValue();
                    if ((value instanceof gk.B) && ((gk.B) value).f()) {
                        mediaPlayerException.setParams(key, ((gk.B) value).d());
                    }
                }
            }
            return mediaPlayerException;
        } catch (Exception unused) {
            return new MediaPlayerException();
        }
    }

    public static final PendingDialog h(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            gk.r rVar = f51061c;
            rVar.getClass();
            return (PendingDialog) rVar.b(PendingDialog.INSTANCE.serializer(), str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Exception i(String jsonString, String className) {
        String strD;
        kotlin.jvm.internal.l.g(jsonString, "jsonString");
        kotlin.jvm.internal.l.g(className, "className");
        try {
            gk.l lVar = (gk.l) gk.m.k(AbstractC5005c.f58899d.e(jsonString)).get("message");
            if (lVar != null) {
                gk.B bL = gk.m.l(lVar);
                strD = bL instanceof gk.w ? null : bL.d();
            }
            if (className.equals("java.io.IOException")) {
                return new IOException(strD);
            }
            return className.equals("java.lang.IllegalStateException") ? new IllegalStateException(strD) : new Exception(strD);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Integer j(gk.l lVar) {
        gk.B b10 = lVar instanceof gk.B ? (gk.B) lVar : null;
        if (b10 != null) {
            return gk.m.i(b10);
        }
        return null;
    }

    public static final SocialProfile k(String str) {
        Boolean boolF;
        Boolean boolF2;
        try {
            gk.l lVarE = AbstractC5005c.f58899d.e(str);
            if (lVarE instanceof gk.y) {
                SocialProfile socialProfile = new SocialProfile();
                gk.l lVar = (gk.l) ((gk.y) lVarE).get(PersonalSocialProfile.Attribute.HANDLE);
                if (lVar != null) {
                    gk.B bL = gk.m.l(lVar);
                    String strD = bL instanceof gk.w ? null : bL.d();
                    if (strD != null) {
                        socialProfile.setHandle(strD);
                    }
                }
                gk.l lVar2 = (gk.l) ((gk.y) lVarE).get("name");
                if (lVar2 != null) {
                    gk.B bL2 = gk.m.l(lVar2);
                    String strD2 = bL2 instanceof gk.w ? null : bL2.d();
                    if (strD2 != null) {
                        socialProfile.setName(strD2);
                    }
                }
                gk.l lVar3 = (gk.l) ((gk.y) lVarE).get("socialProfileId");
                if (lVar3 != null) {
                    gk.B bL3 = gk.m.l(lVar3);
                    String strD3 = bL3 instanceof gk.w ? null : bL3.d();
                    if (strD3 != null) {
                        socialProfile.socialProfileId = strD3;
                    }
                }
                gk.l lVar4 = (gk.l) ((gk.y) lVarE).get(PersonalSocialProfile.Attribute.IS_PRIVATE);
                if (lVar4 != null && (boolF2 = gk.m.f(gk.m.l(lVar4))) != null) {
                    socialProfile.isPrivate = boolF2.booleanValue();
                }
                gk.l lVar5 = (gk.l) ((gk.y) lVarE).get("shortUrl");
                if (lVar5 != null) {
                    gk.B bL4 = gk.m.l(lVar5);
                    String strD4 = bL4 instanceof gk.w ? null : bL4.d();
                    if (strD4 != null) {
                        socialProfile.setShortUrl(strD4);
                    }
                }
                gk.l lVar6 = (gk.l) ((gk.y) lVarE).get("networkBadgeUrl");
                if (lVar6 != null) {
                    gk.B bL5 = gk.m.l(lVar6);
                    String strD5 = bL5 instanceof gk.w ? null : bL5.d();
                    if (strD5 != null) {
                        socialProfile.setNetworkBadgeUrl(strD5);
                    }
                }
                gk.l lVar7 = (gk.l) ((gk.y) lVarE).get("isVerified");
                if (lVar7 != null && (boolF = gk.m.f(gk.m.l(lVar7))) != null) {
                    socialProfile.isVerified = boolF.booleanValue();
                }
                gk.l lVar8 = (gk.l) ((gk.y) lVarE).get(SocialProfileRoomViewModel.ATTRIBUTE_FOLLOW_STATE);
                if (lVar8 != null) {
                    gk.B bL6 = gk.m.l(lVar8);
                    String strD6 = bL6 instanceof gk.w ? null : bL6.d();
                    if (strD6 != null) {
                        try {
                            socialProfile.setSocialProfileFollowStatus(SocialProfileStatus.valueOf(strD6));
                            Unit unit = Unit.f62964a;
                        } catch (Exception unused) {
                        }
                    }
                }
                gk.l lVar9 = (gk.l) ((gk.y) lVarE).get("topGenres");
                if (lVar9 != null) {
                    C5006d c5006dJ = gk.m.j(lVar9);
                    ArrayList arrayList = new ArrayList();
                    Iterator<gk.l> it = c5006dJ.f58903a.iterator();
                    while (it.hasNext()) {
                        gk.B bL7 = gk.m.l(it.next());
                        String strD7 = bL7 instanceof gk.w ? null : bL7.d();
                        if (strD7 != null) {
                            arrayList.add(strD7);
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

    public static final String l(Map<?, ?> map) {
        if (map.isEmpty()) {
            return "{}";
        }
        Set<Map.Entry<?, ?>> setEntrySet = map.entrySet();
        int iN = p042bi.G.n(p042bi.p.A(setEntrySet, 10));
        if (iN < 16) {
            iN = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pair = new Pair(String.valueOf(entry.getKey()), f(entry.getValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        gk.r rVar = f51060b;
        return rVar.d(new fk.L(fk.o0.f58340a, p066ck.a.b(Eg.b.d(rVar.f58901b, kotlin.jvm.internal.G.f62970a.b(Object.class)))), linkedHashMap);
    }

    public static final CommandPayload m(String str) {
        TemplateParameters templateParametersR;
        Integer numI;
        Integer numI2;
        Long lN;
        Long lN2;
        Integer numI3;
        if (str != null && str.length() != 0) {
            try {
                gk.l lVarE = f51059a.e(str);
                if (lVarE instanceof gk.y) {
                    CommandPayload commandPayload = new CommandPayload();
                    gk.l lVar = (gk.l) ((gk.y) lVarE).get("messageType");
                    if (lVar != null) {
                        gk.B bL = gk.m.l(lVar);
                        String strD = bL instanceof gk.w ? null : bL.d();
                        if (strD != null) {
                            commandPayload.setMessageType(CommandPayload.InAppMessageType.getEnum(strD));
                        }
                    }
                    gk.l lVar2 = (gk.l) ((gk.y) lVarE).get("priority");
                    if (lVar2 != null && (numI3 = gk.m.i(gk.m.l(lVar2))) != null) {
                        commandPayload.setPriority(numI3.intValue());
                    }
                    gk.l lVar3 = (gk.l) ((gk.y) lVarE).get(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_STARTS_AT);
                    if (lVar3 != null && (lN2 = gk.m.n(gk.m.l(lVar3))) != null) {
                        commandPayload.setNotBefore(lN2.longValue());
                    }
                    gk.l lVar4 = (gk.l) ((gk.y) lVarE).get(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_EXPIRES_AT);
                    if (lVar4 != null && (lN = gk.m.n(gk.m.l(lVar4))) != null) {
                        commandPayload.setNotAfter(lN.longValue());
                    }
                    gk.l lVar5 = (gk.l) ((gk.y) lVarE).get("maxUsage");
                    if (lVar5 != null && (numI2 = gk.m.i(gk.m.l(lVar5))) != null) {
                        commandPayload.setMaxUsage(numI2.intValue());
                    }
                    gk.l lVar6 = (gk.l) ((gk.y) lVarE).get("currentUsage");
                    if (lVar6 != null && (numI = gk.m.i(gk.m.l(lVar6))) != null) {
                        commandPayload.setCurrentUsage(numI.intValue());
                    }
                    gk.l lVar7 = (gk.l) ((gk.y) lVarE).get(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TEMPLATE_PARAMETERS);
                    if (lVar7 != null && (templateParametersR = r(lVar7.toString())) != null) {
                        commandPayload.setParameters(templateParametersR);
                    }
                    gk.l lVar8 = (gk.l) ((gk.y) lVarE).get("parameterString");
                    if (lVar8 != null) {
                        gk.B bL2 = gk.m.l(lVar8);
                        String strD2 = bL2 instanceof gk.w ? null : bL2.d();
                        if (strD2 != null) {
                            commandPayload.setParameterString(strD2);
                        }
                    }
                    return commandPayload;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static final InappPayload n(String str) {
        CommandPayload commandPayloadM;
        Long lN;
        if (str != null && str.length() != 0) {
            try {
                gk.l lVarE = f51059a.e(str);
                if (lVarE instanceof gk.y) {
                    InappPayload inappPayload = new InappPayload();
                    gk.l lVar = (gk.l) ((gk.y) lVarE).get(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_SERIALNUMBER);
                    if (lVar != null && (lN = gk.m.n(gk.m.l(lVar))) != null) {
                        inappPayload.setSerialNumber(lN.longValue());
                    }
                    gk.l lVar2 = (gk.l) ((gk.y) lVarE).get("commandType");
                    if (lVar2 != null) {
                        gk.B bL = gk.m.l(lVar2);
                        String strD = bL instanceof gk.w ? null : bL.d();
                        if (strD != null) {
                            inappPayload.setCommandType(InappNotifcationCommandType.valueOf(strD));
                        }
                    }
                    gk.l lVar3 = (gk.l) ((gk.y) lVarE).get(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_BUNDLEID);
                    if (lVar3 != null) {
                        gk.B bL2 = gk.m.l(lVar3);
                        String strD2 = bL2 instanceof gk.w ? null : bL2.d();
                        if (strD2 != null) {
                            inappPayload.setBundleId(strD2);
                        }
                    }
                    gk.l lVar4 = (gk.l) ((gk.y) lVarE).get(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_BANNERID);
                    if (lVar4 != null) {
                        gk.B bL3 = gk.m.l(lVar4);
                        String strD3 = bL3 instanceof gk.w ? null : bL3.d();
                        if (strD3 != null) {
                            inappPayload.setBannerId(strD3);
                        }
                    }
                    gk.l lVar5 = (gk.l) ((gk.y) lVarE).get("bannerSetId");
                    if (lVar5 != null) {
                        gk.B bL4 = gk.m.l(lVar5);
                        String strD4 = bL4 instanceof gk.w ? null : bL4.d();
                        if (strD4 != null) {
                            inappPayload.setBannerSetId(strD4);
                        }
                    }
                    gk.l lVar6 = (gk.l) ((gk.y) lVarE).get("bannerTarget");
                    if (lVar6 != null) {
                        gk.B bL5 = gk.m.l(lVar6);
                        String strD5 = bL5 instanceof gk.w ? null : bL5.d();
                        if (strD5 != null) {
                            inappPayload.setBannerTarget(BannerTargetLocation.getEnum(strD5));
                        }
                    }
                    gk.l lVar7 = (gk.l) ((gk.y) lVarE).get("payload");
                    if (lVar7 == null) {
                        lVar7 = (gk.l) ((gk.y) lVarE).get("commandPayload");
                    }
                    if (lVar7 != null && (commandPayloadM = m(lVar7.toString())) != null) {
                        inappPayload.setCommandPayload(commandPayloadM);
                    }
                    return inappPayload;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static final InappPayloadAps o(String str) {
        InappPayload inappPayloadN;
        Integer numI;
        if (str != null && str.length() != 0) {
            try {
                gk.l lVarE = f51059a.e(str);
                if (lVarE instanceof gk.y) {
                    Constructor declaredConstructor = InappPayloadAps.class.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    InappPayloadAps inappPayloadAps = (InappPayloadAps) declaredConstructor.newInstance(new Object[0]);
                    gk.l lVar = (gk.l) ((gk.y) lVarE).get("payloadType");
                    if (lVar != null) {
                        gk.B bL = gk.m.l(lVar);
                        String strD = bL instanceof gk.w ? null : bL.d();
                        if (strD != null) {
                            kotlin.jvm.internal.l.d(inappPayloadAps);
                            u(inappPayloadAps, "payloadType", strD);
                        }
                    }
                    gk.l lVar2 = (gk.l) ((gk.y) lVarE).get("payloadVersion");
                    if (lVar2 != null && (numI = gk.m.i(gk.m.l(lVar2))) != null) {
                        int iIntValue = numI.intValue();
                        kotlin.jvm.internal.l.d(inappPayloadAps);
                        u(inappPayloadAps, "payloadVersion", Integer.valueOf(iIntValue));
                    }
                    gk.l lVar3 = (gk.l) ((gk.y) lVarE).get("payload");
                    if (lVar3 != null && (inappPayloadN = n(lVar3.toString())) != null) {
                        kotlin.jvm.internal.l.d(inappPayloadAps);
                        u(inappPayloadAps, "payload", inappPayloadN);
                    }
                    return inappPayloadAps;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static final StoreLoc p(String str) {
        if (str == null) {
            return null;
        }
        gk.r rVar = f51059a;
        rVar.getClass();
        return (StoreLoc) rVar.b(p066ck.a.b(StoreLoc.INSTANCE.serializer()), str);
    }

    public static final LinkedHashMap q(String str) {
        if (str == null) {
            return null;
        }
        try {
            gk.l lVarE = AbstractC5005c.f58899d.e(str);
            if (!(lVarE instanceof gk.y)) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, gk.l> entry : ((gk.y) lVarE).f58943a.entrySet()) {
                linkedHashMap.put(entry.getKey(), d(entry.getValue()));
            }
            return linkedHashMap;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final TemplateParameters r(String str) {
        if (str != null && str.length() != 0) {
            try {
                gk.l lVarE = f51059a.e(str);
                if (lVarE instanceof gk.y) {
                    TemplateParameters templateParameters = new TemplateParameters();
                    gk.l lVar = (gk.l) ((gk.y) lVarE).get("artworkUrl");
                    if (lVar != null) {
                        gk.B bL = gk.m.l(lVar);
                        String strD = bL instanceof gk.w ? null : bL.d();
                        if (strD != null) {
                            u(templateParameters, "artworkUrl", strD);
                        }
                    }
                    gk.l lVar2 = (gk.l) ((gk.y) lVarE).get("titleCopy");
                    if (lVar2 != null) {
                        gk.B bL2 = gk.m.l(lVar2);
                        String strD2 = bL2 instanceof gk.w ? null : bL2.d();
                        if (strD2 != null) {
                            u(templateParameters, "titleCopy", strD2);
                        }
                    }
                    gk.l lVar3 = (gk.l) ((gk.y) lVarE).get("bodyCopy");
                    if (lVar3 != null) {
                        gk.B bL3 = gk.m.l(lVar3);
                        String strD3 = bL3 instanceof gk.w ? null : bL3.d();
                        if (strD3 != null) {
                            u(templateParameters, "bodyCopy", strD3);
                        }
                    }
                    gk.l lVar4 = (gk.l) ((gk.y) lVarE).get("legalNoticeCopy");
                    if (lVar4 != null) {
                        gk.B bL4 = gk.m.l(lVar4);
                        String strD4 = bL4 instanceof gk.w ? null : bL4.d();
                        if (strD4 != null) {
                            u(templateParameters, "legalNoticeCopy", strD4);
                        }
                    }
                    gk.l lVar5 = (gk.l) ((gk.y) lVarE).get("buttonCopy");
                    if (lVar5 != null) {
                        gk.B bL5 = gk.m.l(lVar5);
                        String strD5 = bL5 instanceof gk.w ? null : bL5.d();
                        if (strD5 != null) {
                            u(templateParameters, "buttonCopy", strD5);
                        }
                    }
                    gk.l lVar6 = (gk.l) ((gk.y) lVarE).get("actionType");
                    if (lVar6 != null) {
                        gk.B bL6 = gk.m.l(lVar6);
                        String strD6 = bL6 instanceof gk.w ? null : bL6.d();
                        if (strD6 != null) {
                            templateParameters.setActionType(strD6);
                        }
                    }
                    gk.l lVar7 = (gk.l) ((gk.y) lVarE).get(SearchEvent.SEARCH_URL);
                    if (lVar7 != null) {
                        gk.B bL7 = gk.m.l(lVar7);
                        String strD7 = bL7 instanceof gk.w ? null : bL7.d();
                        if (strD7 != null) {
                            templateParameters.setActionUrl(strD7);
                        }
                    }
                    gk.l lVar8 = (gk.l) ((gk.y) lVarE).get(TtmlNode.TAG_STYLE);
                    if (lVar8 != null) {
                        gk.B bL8 = gk.m.l(lVar8);
                        String strD8 = bL8 instanceof gk.w ? null : bL8.d();
                        if (strD8 != null) {
                            templateParameters.setDisplayStyle(TemplateParameters.DisplayStyle.getEnum(strD8));
                        }
                    }
                    gk.l lVar9 = (gk.l) ((gk.y) lVarE).get("type");
                    if (lVar9 != null) {
                        gk.B bL9 = gk.m.l(lVar9);
                        String strD9 = bL9 instanceof gk.w ? null : bL9.d();
                        if (strD9 != null) {
                            templateParameters.setType(strD9);
                        }
                    }
                    gk.l lVar10 = (gk.l) ((gk.y) lVarE).get(MimeTypes.BASE_TYPE_TEXT);
                    if (lVar10 != null) {
                        gk.B bL10 = gk.m.l(lVar10);
                        String strD10 = bL10 instanceof gk.w ? null : bL10.d();
                        if (strD10 != null) {
                            templateParameters.setText(strD10);
                        }
                    }
                    gk.l lVar11 = (gk.l) ((gk.y) lVarE).get("compactText");
                    if (lVar11 != null) {
                        gk.B bL11 = gk.m.l(lVar11);
                        String strD11 = bL11 instanceof gk.w ? null : bL11.d();
                        if (strD11 != null) {
                            templateParameters.setCompactText(strD11);
                        }
                    }
                    return templateParameters;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static final String s(Throwable exception) {
        kotlin.jvm.internal.l.g(exception, "exception");
        Pair pair = new Pair("message", exception.getMessage());
        Pair pair2 = new Pair("className", exception.getClass().getName());
        StackTraceElement[] stackTrace = exception.getStackTrace();
        kotlin.jvm.internal.l.f(stackTrace, "getStackTrace(...)");
        ArrayList arrayList = new ArrayList(stackTrace.length);
        for (StackTraceElement stackTraceElement : stackTrace) {
            arrayList.add(stackTraceElement.toString());
        }
        return l(p042bi.H.s(pair, pair2, new Pair("stackTrace", arrayList)));
    }

    public static final String t(MediaPlayerException mediaPlayerException) {
        Pair pair = new Pair("message", mediaPlayerException.getMessage());
        Pair pair2 = new Pair("className", MediaPlayerException.class.getName());
        StackTraceElement[] stackTrace = mediaPlayerException.getStackTrace();
        kotlin.jvm.internal.l.f(stackTrace, "getStackTrace(...)");
        ArrayList arrayList = new ArrayList(stackTrace.length);
        for (StackTraceElement stackTraceElement : stackTrace) {
            arrayList.add(stackTraceElement.toString());
        }
        LinkedHashMap linkedHashMapT = p042bi.H.t(pair, pair2, new Pair("stackTrace", arrayList), new Pair("type", Integer.valueOf(mediaPlayerException.getType())), new Pair("canSuppressSequential", Boolean.valueOf(mediaPlayerException.getCanSuppressSequential())), new Pair("extraParams", mediaPlayerException.getExtraParams()));
        Throwable cause = mediaPlayerException.getCause();
        if (cause != null) {
            Pair pair3 = new Pair("message", cause.getMessage());
            Pair pair4 = new Pair("className", cause.getClass().getName());
            StackTraceElement[] stackTrace2 = cause.getStackTrace();
            kotlin.jvm.internal.l.f(stackTrace2, "getStackTrace(...)");
            ArrayList arrayList2 = new ArrayList(stackTrace2.length);
            for (StackTraceElement stackTraceElement2 : stackTrace2) {
                arrayList2.add(stackTraceElement2.toString());
            }
            linkedHashMapT.put("cause", p042bi.H.s(pair3, pair4, new Pair("stackTrace", arrayList2)));
        }
        return l(linkedHashMapT);
    }

    public static void u(Object obj, String str, Serializable serializable) {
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

    public static final String v(Object obj) {
        boolean z10 = obj instanceof ITunes.CarrierWrapper;
        gk.r rVar = f51059a;
        if (z10) {
            return rVar.d(Eg.b.d(rVar.f58901b, kotlin.jvm.internal.G.f62970a.b(ITunes.CarrierWrapper.class)), obj);
        }
        if (obj instanceof AcknowledgementRequest) {
            rVar.getClass();
            return rVar.d(AcknowledgementRequest.INSTANCE.serializer(), obj);
        }
        if (obj instanceof StoreLoc) {
            rVar.getClass();
            return rVar.d(StoreLoc.INSTANCE.serializer(), obj);
        }
        if (obj instanceof CoverArtworkRecipe) {
            rVar.getClass();
            return rVar.d(CoverArtworkRecipe.INSTANCE.serializer(), obj);
        }
        if (obj instanceof SocialProfileAdditionalSettings) {
            rVar.getClass();
            return rVar.d(SocialProfileAdditionalSettings.INSTANCE.serializer(), obj);
        }
        if (obj instanceof AccountDataResponse) {
            rVar.getClass();
            return rVar.d(AccountDataResponse.INSTANCE.serializer(), obj);
        }
        if (obj instanceof ChildAccount) {
            rVar.getClass();
            return rVar.d(ChildAccount.INSTANCE.serializer(), obj);
        }
        if (obj instanceof TosDataRequest) {
            rVar.getClass();
            return rVar.d(TosDataRequest.INSTANCE.serializer(), obj);
        }
        if (obj instanceof ICloudFamilyMember) {
            rVar.getClass();
            return rVar.d(ICloudFamilyMember.INSTANCE.serializer(), obj);
        }
        if (obj instanceof p437va.c) {
            rVar.getClass();
            return rVar.d(p437va.c.Companion.serializer(), obj);
        }
        boolean z11 = obj instanceof Payload;
        gk.r rVar2 = f51061c;
        if (z11) {
            return rVar2.d(new p044bk.f(kotlin.jvm.internal.G.f62970a.b(Payload.class)), obj);
        }
        if (!(obj instanceof PendingDialog)) {
            throw new p044bk.i(F9.j.c("Serializer not found for class '", obj.getClass().getSimpleName(), "'."));
        }
        rVar2.getClass();
        return rVar2.d(PendingDialog.INSTANCE.serializer(), obj);
    }
}
