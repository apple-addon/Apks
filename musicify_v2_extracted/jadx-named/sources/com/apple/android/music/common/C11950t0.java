package com.apple.android.music.common;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import bi.C10075n;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.C11625J;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.data.storeplatform.ContentTypeToMediaLibraryEntityType;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.library3.librarypin.C13018p;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Multiroom;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.SocialUpsell;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialCard;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.SongLibraryAttributes;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Curator;
import com.apple.android.music.model.Editor;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.room.MultiRoomVM;
import com.apple.android.music.utils.C15548c1;
import com.apple.android.music.utils.C15582q0;
import com.apple.mediaservices.amskit.AMSException;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p017Ah.C0135a;
import p053C9.C0584G;
import p083Dh.InterfaceC0873e;
import p087E.C0911a;
import p089E1.C0953M;
import p118F9.C1358d;
import p118F9.C1360f;
import p118F9.C1361g;
import p259M6.C3651d;
import p262M9.C3671p;
import p262M9.C3674s;
import p282N8.C3938j;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p298O4.C4360Q;
import p355Qj.InterfaceC4864g;
import p388Sa.C5801g;
import p487Xa.C7754c;
import p524Z6.InterfaceC8239f;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p814p7.C21528a;
import p979yh.C25431a;

/* JADX INFO: renamed from: com.apple.android.music.common.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C11950t0 extends C11931r implements InterfaceC11585S0 {

    /* JADX INFO: renamed from: Y */
    public static final /* synthetic */ int f42961Y = 0;

    /* JADX INFO: renamed from: T */
    public final C8543t f42962T;

    /* JADX INFO: renamed from: U */
    public LinkedHashMap f42963U;

    /* JADX INFO: renamed from: V */
    public String f42964V;

    /* JADX INFO: renamed from: W */
    public MediaEntity f42965W;

    /* JADX INFO: renamed from: X */
    public boolean f42966X;

    /* JADX INFO: renamed from: com.apple.android.music.common.t0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC0873e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Bundle f42967a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l<Bundle, Object> f42968b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C11950t0 f42969c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Bundle bundle, InterfaceC21233l<? super Bundle, ? extends Object> interfaceC21233l, C11950t0 c11950t0) {
            this.f42967a = bundle;
            this.f42968b = interfaceC21233l;
            this.f42969c = c11950t0;
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            AbstractC10525l results = (AbstractC10525l) obj;
            C19981l.m26525g(results, "results");
            int itemCount = results.getItemCount();
            Bundle bundle = this.f42967a;
            if (itemCount > 0) {
                CollectionItemView itemAtIndex = results.getItemAtIndex(0);
                bundle.putLong(MediaEntity.KEY_PERSISTENT_ID, itemAtIndex.getPersistentId());
                bundle.putString("adamId", itemAtIndex.getId());
            }
            try {
                this.f42968b.invoke(bundle);
            } catch (Exception e10) {
                e10.getMessage();
            }
            ((C0135a) this.f42969c.f42962T.getValue()).m317d();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.t0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC0873e {
        public b() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            Throwable throwable = (Throwable) obj;
            C19981l.m26525g(throwable, "throwable");
            throwable.getMessage();
            ((C0135a) C11950t0.this.f42962T.getValue()).m317d();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.t0$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.MediaEntityViewController$onItemClicked$4", m24904f = "MediaEntityViewController.kt", m24905l = {C13449BR.isUsedInSwipingLists}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42971a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CollectionItemView f42973c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ View f42974d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f42975e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C11625J f42976f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Bundle f42977g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(CollectionItemView collectionItemView, View view, int i10, C11625J c11625j, Bundle bundle, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f42973c = collectionItemView;
            this.f42974d = view;
            this.f42975e = i10;
            this.f42976f = c11625j;
            this.f42977g = bundle;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C11950t0.this.new c(this.f42973c, this.f42974d, this.f42975e, this.f42976f, this.f42977g, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42971a;
            CollectionItemView collectionItemView = this.f42973c;
            C11950t0 c11950t0 = C11950t0.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f42971a = 1;
                obj = C11950t0.m16099w0(c11950t0, collectionItemView, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaEntity mediaEntity = (MediaEntity) obj;
            int i11 = this.f42975e;
            View view = this.f42974d;
            if (mediaEntity == null || (mediaEntity instanceof Multiroom)) {
                c11950t0.m16077a0(collectionItemView, view, i11, this.f42976f);
            } else {
                c11950t0.mo2719j(mediaEntity, view, i11, this.f42977g);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11950t0(Context ctx, C21528a c21528a) {
        super(ctx, c21528a);
        C19981l.m26525g(ctx, "ctx");
        this.f42962T = C8535l.m11031b(new C5801g(1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: w0 */
    public static final Serializable m16099w0(C11950t0 c11950t0, CollectionItemView collectionItemView, AbstractC18775c abstractC18775c) {
        C11924n0 c11924n0;
        String url;
        BaseActivityFragment baseActivityFragmentMo15792Y0;
        MediaEntity[] data;
        c11950t0.getClass();
        if (abstractC18775c instanceof C11924n0) {
            c11924n0 = (C11924n0) abstractC18775c;
            int i10 = c11924n0.f42868c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11924n0.f42868c = i10 - Integer.MIN_VALUE;
            } else {
                c11924n0 = new C11924n0(c11950t0, abstractC18775c);
            }
        } else {
            c11924n0 = new C11924n0(c11950t0, abstractC18775c);
        }
        Object objM16694x = c11924n0.f42866a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11924n0.f42868c;
        MediaEntity mediaEntity = null;
        if (i11 == 0) {
            C8541r.m11034b(objM16694x);
            if (collectionItemView != null && collectionItemView.getContentType() == 15 && (url = collectionItemView.getUrl()) != null && url.length() != 0) {
                BaseActivity baseActivityM16067K = c11950t0.m16067K();
                String url2 = collectionItemView.getUrl();
                C19981l.m26524f(url2, "getUrl(...)");
                Bundle bundle = C15548c1.m19391a(baseActivityM16067K, Uri.parse(url2), true).f12519a;
                if (!bundle.getBoolean("is_store_page_intent", false)) {
                    BaseActivity baseActivityM16067K2 = c11950t0.m16067K();
                    TopNavigationActivity topNavigationActivity = baseActivityM16067K2 instanceof TopNavigationActivity ? (TopNavigationActivity) baseActivityM16067K2 : null;
                    if (topNavigationActivity != null && (baseActivityFragmentMo15792Y0 = topNavigationActivity.mo15792Y0()) != null) {
                        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C11928p0(new C11926o0(baseActivityFragmentMo15792Y0, 0)));
                        C9163d0 c9163d0M12306a = C9009a0.m12306a(baseActivityFragmentMo15792Y0, C19965G.f64588a.mo26494b(MultiRoomVM.class), new C11930q0(interfaceC8534kM11030a, 0), new C11932r0(interfaceC8534kM11030a), new C11948s0(baseActivityFragmentMo15792Y0, interfaceC8534kM11030a));
                        ((MultiRoomVM) c9163d0M12306a.getValue()).setRoomUrl(bundle.getString("url"));
                        MutableLiveData mutableLiveData = new MutableLiveData();
                        ((MultiRoomVM) c9163d0M12306a.getValue()).loadData(mutableLiveData);
                        InterfaceC4864g interfaceC4864gM12818a = C9180n.m12818a(mutableLiveData);
                        c11924n0.f42868c = 1;
                        objM16694x = C12947Q0.m16694x(interfaceC4864gM12818a, c11924n0);
                        if (objM16694x == enumC18475a) {
                            return enumC18475a;
                        }
                    }
                }
            }
            return mediaEntity;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(objM16694x);
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objM16694x;
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
            mediaEntity = (MediaEntity) C10075n.m14359S(data);
        }
        Objects.toString(mediaEntity);
        return mediaEntity;
    }

    /* JADX INFO: renamed from: x0 */
    public static LinkedHashMap m16100x0(MediaEntity mediaEntity, String str, String str2, String str3) {
        String explanation;
        Pair pair = new Pair("kind", mediaEntity.getKind());
        Pair pair2 = new Pair("locationType", str);
        EditorialCard editorialCard = mediaEntity.getEditorialCard();
        if (editorialCard == null || (explanation = editorialCard.getExplanation()) == null) {
            explanation = mediaEntity.getExplanation();
        }
        Pair pair3 = new Pair("heading", explanation);
        String description = mediaEntity.getDescription();
        if (description == null) {
            description = mediaEntity.getSubtitle();
        }
        LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(pair, pair2, pair3, new Pair(AMSException.ErrorDescription, description));
        if (str2 != null) {
            linkedHashMapM14325t.put("name", str2);
        }
        if (str3 != null) {
            linkedHashMapM14325t.put("id", str3);
        }
        return linkedHashMapM14325t;
    }

    /* JADX INFO: renamed from: z0 */
    public static int m16101z0(MediaEntity[] mediaEntityArr, String[] strArr, boolean z10) {
        MediaEntity mediaEntity;
        if ((strArr == null || strArr.length != 1) && !z10) {
            if (mediaEntityArr != null) {
                int contentType = 0;
                for (MediaEntity mediaEntity2 : mediaEntityArr) {
                    if (contentType == 0) {
                        contentType = mediaEntity2.getContentType();
                    } else if (contentType != mediaEntity2.getContentType()) {
                    }
                }
                return contentType;
            }
        } else if (mediaEntityArr != null && (mediaEntity = (MediaEntity) C10075n.m14359S(mediaEntityArr)) != null) {
            return mediaEntity.getContentType();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: A */
    public final void mo2716A(MediaEntity item, View view) {
        Album album;
        MediaEntity[] trackEntities;
        String artistId;
        Attributes attributes;
        Relationship relationship;
        boolean z10;
        Relationship relationship2;
        Relationship relationship3;
        Meta meta;
        Metrics metrics;
        Relationship relationship4;
        MediaEntity[] entities;
        C19981l.m26525g(item, "item");
        int contentType = item.getContentType();
        if (contentType == 3) {
            CollectionItemView collectionItemView = item.toCollectionItemView(null);
            C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.Album");
            com.apple.android.music.model.Album album2 = (com.apple.android.music.model.Album) collectionItemView;
            ArtistCollectionItem artistCollectionItem = new ArtistCollectionItem();
            artistCollectionItem.setId(album2.getArtistId());
            artistCollectionItem.setPersistentId(album2.getArtistPersistentId());
            artistCollectionItem.setUrl(album2.getArtistUrl());
            artistCollectionItem.setTitle(album2.getArtistName());
            if (artistCollectionItem.getId() == null) {
                String title = artistCollectionItem.getTitle();
                C19981l.m26524f(title, "getTitle(...)");
                Map<String, Relationship> relationships = item.getRelationships();
                if ((relationships != null && relationships.containsKey(Relationship.ARTISTS_RELATIONSHIP_KEY)) || (trackEntities = (album = (Album) item).getTrackEntities()) == null) {
                    artistId = null;
                    break;
                }
                int length = trackEntities.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        artistId = null;
                        break;
                    }
                    MediaEntity mediaEntity = trackEntities[i10];
                    if (mediaEntity.getLibraryAttributes() instanceof SongLibraryAttributes) {
                        Attributes attributes2 = album.getAttributes();
                        if (title.equals(attributes2 != null ? attributes2.getArtistName() : null)) {
                            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                            C19981l.m26523e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.SongLibraryAttributes");
                            artistId = ((SongLibraryAttributes) libraryAttributes).getArtistId();
                            break;
                        }
                    }
                    i10++;
                }
                artistCollectionItem.setId(artistId);
            }
            m16077a0(artistCollectionItem, view, 0, null);
            return;
        }
        if (contentType == 4) {
            Map<String, Relationship> views = item.getViews();
            MediaEntity[] entities2 = (views == null || (relationship = views.get("collaborators")) == null) ? null : relationship.getEntities();
            if (entities2 != null) {
                if ((entities2.length == 0) ^ true) {
                    if (entities2.length != 1) {
                        Bundle bundle = new Bundle();
                        bundle.putSerializable("collection_item_view", item.toCollectionItemView(null, false));
                        Long persistentId = item.getPersistentId();
                        if (persistentId != null) {
                            bundle.putLong("medialibrary_pid", persistentId.longValue());
                        }
                        C3671p.m5699p(C4360Q.m6690a(view), R.id.collab_list, bundle, null, null, 12);
                        return;
                    }
                    MediaEntity mediaEntity2 = (MediaEntity) C10075n.m14363W(0, entities2);
                    if (mediaEntity2 == null || (attributes = mediaEntity2.getAttributes()) == null || !attributes.isLightSocialProfile()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("key_profile_id", entities2[0].getId());
                        bundle2.putString("titleOfPage", entities2[0].getTitle());
                        C3671p.m5699p(C4360Q.m6690a(view), R.id.action_social_profile, bundle2, null, null, 12);
                        return;
                    }
                    return;
                }
            }
            CollectionItemView collectionItemView2 = item.toCollectionItemView(null);
            C19981l.m26523e(collectionItemView2, "null cannot be cast to non-null type com.apple.android.music.model.Playlist");
            Playlist playlist = (Playlist) collectionItemView2;
            if (C19981l.m26521c(playlist.getPlaylistCuratorType(), PlaylistCollectionItem.EXTERNAL)) {
                Curator curator = new Curator();
                curator.setId(playlist.getCuratorId());
                curator.setUrl(playlist.getCuratorUrl());
                curator.setTitle(playlist.getSubTitle());
                curator.setPersistentId(playlist.getArtistPersistentId());
                m16077a0(curator, view, 0, null);
                return;
            }
            if (C19981l.m26521c(playlist.getPlaylistCuratorType(), PlaylistCollectionItem.EDITORIAL)) {
                Editor editor = new Editor();
                editor.setId(playlist.getCuratorId());
                editor.setUrl(playlist.getCuratorUrl());
                editor.setTitle(playlist.getSubTitle());
                editor.setPersistentId(playlist.getArtistPersistentId());
                m16077a0(editor, view, 0, null);
                return;
            }
            return;
        }
        if (contentType == 13) {
            this.f42963U = m16100x0(item, ClickEvent.ClickTargetType.button.getTargetName(), "seeAll", "seeAll");
            CollectionItemView collectionItemView3 = item.toCollectionItemView(null);
            EnumC13331b.m16904K(m16067K(), collectionItemView3, "seeAll", mo2725L(0, collectionItemView3));
            C3674s.a aVarMo16064G = mo16064G(m16067K(), R.id.action_listen_now_room, collectionItemView3, null, view);
            if (m16067K() != null) {
                aVarMo16064G.f12519a.putString(Event.PAGE_TYPE, m16067K().getMetricPageType());
            }
            aVarMo16064G.f12519a.putString("sectionName", item.getTitle());
            String recommendationId = item.getRecommendationId();
            Bundle bundle3 = aVarMo16064G.f12519a;
            bundle3.putString("recoID", recommendationId);
            Recommendation recommendation = item instanceof Recommendation ? (Recommendation) item : null;
            if (recommendation != null) {
                bundle3.putBoolean("intent_key_media_api_force_refresh", Recommendation.AttributeKind.RECENTLY_PLAYED.equals(recommendation.getRecommendationKind()));
                bundle3.putBoolean("intent_key_enable_animation", Recommendation.AttributeKind.RECENTLY_PLAYED.equals(recommendation.getRecommendationKind()));
            }
            C3671p.m5699p(C4360Q.m6690a(view), R.id.action_listen_now_room, aVarMo16064G.f12519a, null, null, 12);
            return;
        }
        if (contentType != 37) {
            if (contentType == 48) {
                Map<String, Relationship> relationships2 = item.getRelationships();
                MediaEntity mediaEntity3 = (relationships2 == null || (relationship4 = relationships2.get(EditorialElement.Relationship.ROOM)) == null || (entities = relationship4.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
                Map<String, Relationship> relationships3 = item.getRelationships();
                String recoId = (relationships3 == null || (relationship3 = relationships3.get("contents")) == null || (meta = relationship3.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId();
                if (mediaEntity3 == null) {
                    item.getTitle();
                    return;
                }
                Map<String, Relationship> relationships4 = item.getRelationships();
                MediaEntity[] entities3 = (relationships4 == null || (relationship2 = relationships4.get("contents")) == null) ? null : relationship2.getEntities();
                Attributes attributes3 = item.getAttributes();
                int iM16101z0 = m16101z0(entities3, attributes3 != null ? attributes3.getResourceTypes() : null, mediaEntity3.getNext() != null);
                Integer numM19467b = C15582q0.m19467b(mediaEntity3.getNext());
                MediaEntity mediaEntity4 = mediaEntity3;
                String url = mediaEntity4.getUrl();
                z10 = mediaEntity4.getNext() != null;
                String title2 = item.getTitle();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("KEY_INCLUDE_RELATIONSHIPS", true);
                bundle4.putString(MediaEntity.KEY_RECOMMENDATION_ID, recoId);
                if (numM19467b != null) {
                    bundle4.putInt("KEY_PAGINATION_OFFSET", numM19467b.intValue());
                }
                Unit unit = Unit.f64582a;
                m16104C0(url, z10, title2, iM16101z0, bundle4, view, false);
                return;
            }
            if (contentType != 54) {
                C19965G.f64588a.mo26494b(item.getClass()).mo26515i();
                new Throwable().fillInStackTrace();
                return;
            }
        }
        m16067K();
        if (C7754c.m10237e()) {
            this.f42963U = m16100x0(item, this.f42964V, null, null);
            z10 = item.getContentType() == 54;
            Bundle bundleM2287b = C1360f.m2287b(R.id.action_social_profile, "intent_destination_id");
            if (!z10) {
                bundleM2287b.putString("key_profile_id", item.getId());
            }
            bundleM2287b.putBoolean("intent_key_is_top_level_activity", true);
            bundleM2287b.putString("titleOfPage", item.getTitle());
            C3674s.a aVar = new C3674s.a(bundleM2287b);
            CollectionItemView collectionItemView4 = item.toCollectionItemView(null);
            if (collectionItemView4 != null) {
                m16076Z(aVar, collectionItemView4, view);
            } else {
                C11931r.m16057V(view, aVar);
            }
        }
    }

    /* JADX INFO: renamed from: A0 */
    public final void m16102A0(String str, boolean z10, int i10, Bundle bundle, InterfaceC21233l<? super Bundle, ? extends Object> interfaceC21233l) {
        C8543t c8543t = this.f42962T;
        ((C0135a) c8543t.getValue()).m317d();
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return;
        }
        ((C0135a) c8543t.getValue()).mo316c(((C10503a) mediaLibraryM15114d0).mo15063C(z10 ? C3651d.m5647b(ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(i10), str) : new C3651d(ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(i10), C3651d.b.ID_TYPE_STORE_CLOUD_ID, str), null).m32294i(C25431a.m31570a()).m32295j(new a(bundle, interfaceC21233l, this), new b()));
    }

    /* JADX INFO: renamed from: B0 */
    public final void m16103B0(Relationship extraSection, View view, String str, Bundle bundle) {
        MediaEntity mediaEntity;
        C19981l.m26525g(extraSection, "extraSection");
        MediaEntity[] entities = extraSection.getEntities();
        if (entities == null || (mediaEntity = (MediaEntity) C10075n.m14359S(entities)) == null) {
            return;
        }
        mediaEntity.getContentType();
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        bundle2.putString("profileViewRelationShipKey", str);
        bundle2.putInt("intent_key_fragments_to_pop", this.f42899y + 1);
        Integer numM19466a = C15582q0.m19466a(extraSection);
        if (numM19466a != null) {
            bundle2.putInt("KEY_PAGINATION_OFFSET", numM19466a.intValue());
        }
        m16104C0(extraSection.getHref(), extraSection.getNext() != null, extraSection.getTitle(), m16101z0(extraSection.getEntities(), null, extraSection.getNext() != null), bundle2, view, false);
    }

    /* JADX INFO: renamed from: C0 */
    public final void m16104C0(String str, boolean z10, String str2, int i10, Bundle bundle, View view, boolean z11) {
        View view2;
        int i11;
        C3674s.a aVarMo16064G;
        C11931r c11931r;
        BaseContentItem baseContentItem = new BaseContentItem(i10);
        baseContentItem.setTitle(str2);
        baseContentItem.setUrl(str);
        EnumC13331b.m16904K(m16067K(), baseContentItem, "seeAll", mo2725L(0, baseContentItem));
        if (bundle.getLong("collabroom_playlist_pid") > 0) {
            C11931r c11931r2 = this;
            view2 = view;
            aVarMo16064G = c11931r2.mo16064G(m16067K(), R.id.action_id_room, baseContentItem, null, view2);
            c11931r = c11931r2;
        } else {
            C11931r c11931r3 = this;
            view2 = view;
            BaseActivity baseActivityM16067K = c11931r3.m16067K();
            if (z10) {
                i11 = R.id.action_paginated_path_room;
            } else {
                i11 = z11 ? R.id.action_compose_path_room : R.id.action_path_room;
            }
            aVarMo16064G = c11931r3.mo16064G(baseActivityM16067K, i11, baseContentItem, null, view2);
            c11931r = c11931r3;
        }
        aVarMo16064G.f12519a.putAll(bundle);
        if (c11931r.m16067K() != null) {
            aVarMo16064G.f12519a.putString(Event.PAGE_TYPE, c11931r.m16067K().getMetricPageType());
        }
        Bundle bundle2 = aVarMo16064G.f12519a;
        C3671p.m5699p(C0953M.m1666g(C13018p.m16744g(view2)), bundle2.getInt("intent_destination_id", R.id.destination_none), bundle2, null, null, 12);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m16105D0(MediaEntity item, HashMap map, int i10, Bundle bundle) {
        C19981l.m26525g(item, "item");
        View view = new View(m16067K());
        for (Map.Entry entry : map.entrySet()) {
            view.setTag(((Number) entry.getKey()).intValue(), entry.getValue());
        }
        mo2719j(item, view, i10, bundle);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m16106E0(MediaEntity item, Map map, int i10, Bundle bundle) {
        C19981l.m26525g(item, "item");
        View view = new View(m16067K());
        for (Map.Entry entry : map.entrySet()) {
            view.setTag(((Number) entry.getKey()).intValue(), entry.getValue());
        }
        Unit unit = Unit.f64582a;
        mo2721q(item, view, i10, bundle);
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: G */
    public final C3674s.a mo16064G(BaseActivity baseActivity, int i10, CollectionItemView collectionItemView, String str, View view) {
        C3674s.a aVarMo16064G = super.mo16064G(baseActivity, i10, collectionItemView, str, view);
        MediaEntity mediaEntity = this.f42965W;
        Recommendation recommendation = mediaEntity instanceof Recommendation ? (Recommendation) mediaEntity : null;
        if (recommendation != null) {
            aVarMo16064G.f12519a.putString("playActivityFeatureNameSuffix", C19981l.m26521c(recommendation.getRecommendationKind(), Recommendation.AttributeKind.RECENTLY_PLAYED) ? "recently_played" : null);
        }
        return aVarMo16064G;
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: L */
    public final ArrayList mo2725L(int i10, CollectionItemView collectionItemView) {
        Object next;
        ArrayList arrayListMo2725L = super.mo2725L(i10, collectionItemView);
        LinkedHashMap linkedHashMap = this.f42963U;
        if (linkedHashMap != null) {
            Iterator it = arrayListMo2725L.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Map) next) == this.f42891e);
            Map map = (Map) next;
            if (map != null) {
                map.putAll(linkedHashMap);
            }
        }
        return arrayListMo2725L;
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: M */
    public final ArrayList mo16068M(CollectionItemView collectionItemView, int i10, String str, String str2) {
        Object next;
        ArrayList arrayListM16069N = m16069N(collectionItemView, i10, str, null, null, str2);
        LinkedHashMap linkedHashMap = this.f42963U;
        if (linkedHashMap != null) {
            Iterator it = arrayListM16069N.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Map) next) == this.f42891e);
            Map map = (Map) next;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (map != null && !map.containsKey(entry.getKey())) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return arrayListM16069N;
    }

    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: a */
    public final void mo2717a(String str) {
        this.f42964V = str;
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: b */
    public final void mo15840b(View view, CollectionItemView collectionItemView) {
        m16079c0(collectionItemView, view, null);
    }

    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: g */
    public final void mo2718g(MediaEntity mediaEntity, View view, int i10) {
        if (((mediaEntity instanceof SocialUpsell) && ((SocialUpsell) mediaEntity).isFriendsUpsell()) || (mediaEntity instanceof SocialProfile)) {
            mo15844n(i10, view, mediaEntity.toCollectionItemView(null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:151:0x02b4  */
    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: j */
    public void mo2719j(MediaEntity item, View view, int i10, Bundle bundle) {
        Attributes attributes;
        String universalCloudLibraryId;
        CollectionItemView collectionItemView;
        String metricPageContext;
        C19981l.m26525g(item, "item");
        C19981l.m26525g(view, "view");
        int contentType = item.getContentType();
        bundleM2291d = null;
        Bundle bundleM2291d = null;
        if (contentType != 27 && contentType != 30 && contentType != 33 && contentType != 37 && contentType != 42) {
            if (contentType == 48) {
                String kind = item.getKind();
                Integer numValueOf = kind != null ? Integer.valueOf(Integer.parseInt(kind)) : null;
                if (numValueOf != null && numValueOf.intValue() == 489) {
                    if (view.getId() == R.id.multiply_radio_full_schedule) {
                        Serializable serializable = bundle != null ? bundle.getSerializable("KEY_CONTENT_ITEM") : null;
                        CollectionItemView collectionItemView2 = serializable instanceof CollectionItemView ? (CollectionItemView) serializable : null;
                        if (collectionItemView2 != null) {
                            Bundle bundleM2287b = C1360f.m2287b(R.id.live_station_schedule_fragment, "intent_destination_id");
                            bundleM2287b.putSerializable("key_multiply_radio_upcoming_shows", bundle.getSerializable("key_multiply_radio_upcoming_shows"));
                            bundleM2287b.putString("key_multiply_radio_station_id", collectionItemView2.getId());
                            bundleM2287b.putString("titleOfPage", collectionItemView2.getTitle());
                            C3671p.m5698o(view, bundleM2287b.getInt("intent_destination_id", R.id.destination_none), bundleM2287b);
                            EnumC13331b.m16921t(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "fullSchedule", null, mo2725L(i10, collectionItemView2), C1358d.m2285a(Relationship.STATION_RELATIONSHIP_KEY, collectionItemView2.getId()));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if ((numValueOf == null || numValueOf.intValue() != 320) && ((numValueOf == null || numValueOf.intValue() != 317) && ((numValueOf == null || numValueOf.intValue() != 394) && (numValueOf == null || numValueOf.intValue() != 386)))) {
                    C19965G.f64588a.mo26494b(item.getClass()).mo26515i();
                    item.getKind();
                    new Throwable().fillInStackTrace();
                    return;
                }
                String string = bundle != null ? bundle.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null;
                C11625J.a aVar = new C11625J.a();
                aVar.f42001g = string;
                C11625J c11625jM15895a = aVar.m15895a();
                Integer num = numValueOf;
                CollectionItemView collectionItemView3 = item.toCollectionItemView(bundle);
                BaseActivity baseActivityM16067K = m16067K();
                if (num == null || num.intValue() != 394 || baseActivityM16067K == null) {
                    m16077a0(collectionItemView3, view, i10, c11625jM15895a);
                    return;
                } else {
                    C4101g.m6221c(C0911a.m1575g(baseActivityM16067K), null, null, new c(collectionItemView3, view, i10, c11625jM15895a, bundle, null), 3);
                    return;
                }
            }
            if (contentType != 52 && contentType != 57) {
                switch (contentType) {
                    case 0:
                        if (!(item instanceof SocialUpsell) || !((SocialUpsell) item).isFriendsUpsell()) {
                            C19965G.f64588a.mo26494b(item.getClass()).mo26515i();
                            new Throwable().fillInStackTrace();
                            return;
                        }
                        HashMap map = new HashMap();
                        map.put("title", m16067K().getString(R.string.get_started));
                        BaseActivity baseActivityM16067K2 = m16067K();
                        ClickEvent clickEvent = new ClickEvent(baseActivityM16067K2 != null ? baseActivityM16067K2 : null, ClickEvent.ClickActionType.NAVIGATE, ClickEvent.ClickTargetType.button, null, null, null, map);
                        HashMap<String, Object> eventData = clickEvent.getEventData();
                        C19981l.m26524f(eventData, "getEventData(...)");
                        eventData.put("actiongetContext()", "FriendsForYouCTA");
                        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                        C3938j.m6044c().m6046d(clickEvent);
                        BaseActivity baseActivityM16067K3 = m16067K();
                        C19981l.m26524f(baseActivityM16067K3, "getContext(...)");
                        BaseActivity baseActivityM16067K4 = m16067K();
                        if (baseActivityM16067K4 == null) {
                            baseActivityM16067K4 = null;
                        }
                        if (baseActivityM16067K4 != null && (metricPageContext = baseActivityM16067K4.getMetricPageContext()) != null) {
                            bundleM2291d = C1361g.m2291d(Event.PAGE_CONTEXT, metricPageContext);
                        }
                        C3671p.m5687d(baseActivityM16067K3, R.id.social_onboarding_profile_setup, bundleM2291d, 4);
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        break;
                    default:
                        switch (contentType) {
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                                break;
                            default:
                                switch (contentType) {
                                    case 14:
                                    case 15:
                                    case 16:
                                        break;
                                    default:
                                        C19965G.f64588a.mo26494b(item.getClass()).mo26515i();
                                        new Throwable().fillInStackTrace();
                                        break;
                                }
                                return;
                        }
                        break;
                }
            }
        }
        if ((item.getContentType() == 37 || item.getContentType() == 52) && (attributes = item.getAttributes()) != null && attributes.isLightSocialProfile()) {
            item.getTitle();
            Attributes attributes2 = item.getAttributes();
            if (attributes2 != null) {
                attributes2.isLightSocialProfile();
                return;
            }
            return;
        }
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        String string2 = bundle2.getString(MediaEntity.KEY_RECOMMENDATION_ID);
        if (string2 == null || string2.length() == 0) {
            MediaEntity mediaEntity = this.f42965W;
            bundle2.putString(MediaEntity.KEY_RECOMMENDATION_ID, mediaEntity != null ? mediaEntity.getRecommendationId() : null);
        }
        this.f42963U = m16100x0(item, this.f42964V, null, null);
        if (C0584G.m1152j(item)) {
            universalCloudLibraryId = item.getUniversalCloudLibraryId();
            if (universalCloudLibraryId == null && (universalCloudLibraryId = item.getCloudId()) == null) {
                universalCloudLibraryId = item.getId();
            }
        } else {
            universalCloudLibraryId = null;
        }
        if ((item instanceof LibraryPlaylist) && ((LibraryPlaylist) item).isFavoritePlaylist()) {
            bundle2.putInt("launchMode", 1);
        }
        if (universalCloudLibraryId != null && universalCloudLibraryId.length() != 0) {
            m16102A0(universalCloudLibraryId, item.getUniversalCloudLibraryId() != null, item.getContentType(), bundle2, new C11922m0(item, this, view, i10));
            return;
        }
        InterfaceC8239f interfaceC8239f = this.f42887a;
        if (interfaceC8239f == null || interfaceC8239f.getItemCount() <= i10) {
            collectionItemView = item.toCollectionItemView(bundle2);
        } else {
            CollectionItemView itemAtIndex = this.f42887a.getItemAtIndex(i10);
            if (C19981l.m26521c(itemAtIndex != null ? itemAtIndex.getId() : null, item.getId())) {
                collectionItemView = this.f42887a.getItemAtIndex(i10);
            } else {
                collectionItemView = item.toCollectionItemView(bundle2);
            }
        }
        if (item.getContentType() == 27) {
            m16079c0(collectionItemView, view, Integer.valueOf(i10));
            return;
        }
        String string3 = bundle != null ? bundle.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null;
        C11625J.a aVar2 = new C11625J.a();
        aVar2.f42001g = string3;
        m16077a0(collectionItemView, view, i10, aVar2.m15895a());
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: p0 */
    public boolean mo2720p0() {
        if (!this.f42966X) {
            return false;
        }
        this.f42966X = false;
        return true;
    }

    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: q */
    public boolean mo2721q(final MediaEntity item, final View view, final int i10, Bundle bundle) {
        String str;
        C19981l.m26525g(item, "item");
        C19981l.m26525g(view, "view");
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        String string = bundle2.getString(MediaEntity.KEY_RECOMMENDATION_ID);
        if (string == null || string.length() == 0) {
            MediaEntity mediaEntity = this.f42965W;
            bundle2.putString(MediaEntity.KEY_RECOMMENDATION_ID, mediaEntity != null ? mediaEntity.getRecommendationId() : null);
        }
        if (item.getLibraryAttributes() instanceof ItemLibraryAttributes) {
            LibraryAttributes libraryAttributes = item.getLibraryAttributes();
            C19981l.m26523e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
            bundle2.putString(MediaEntity.KEY_ARTIST_ID, ((ItemLibraryAttributes) libraryAttributes).getArtistId());
        }
        if (C0584G.m1152j(item)) {
            String universalCloudLibraryId = item.getUniversalCloudLibraryId();
            if (universalCloudLibraryId == null && (universalCloudLibraryId = item.getCloudId()) == null) {
                universalCloudLibraryId = item.getId();
            }
            str = universalCloudLibraryId;
        } else {
            str = null;
        }
        String string2 = bundle != null ? bundle.getString("ARGS_METRICS_TARGET_ID") : null;
        C11625J.a aVar = new C11625J.a();
        aVar.f42000f = string2;
        aVar.f42002h = bundle2.getSerializable("key_multiply_radio_upcoming_shows");
        aVar.f42003i = bundle2.getBoolean("is_song_credits");
        final C11625J c11625jM15895a = aVar.m15895a();
        InterfaceC21233l<? super Bundle, ? extends Object> interfaceC21233l = new InterfaceC21233l() { // from class: com.apple.android.music.common.l0
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                Bundle pressExtras = (Bundle) obj;
                C19981l.m26525g(pressExtras, "pressExtras");
                return Boolean.valueOf(this.f42850a.m16078b0(item.toCollectionItemView(pressExtras, false), i10, c11625jM15895a));
            }
        };
        if (str == null || str.length() == 0) {
            return ((Boolean) interfaceC21233l.invoke(bundle2)).booleanValue();
        }
        m16102A0(str, item.getUniversalCloudLibraryId() != null, item.getContentType(), bundle2, interfaceC21233l);
        return true;
    }

    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: u */
    public final void mo2722u(MediaEntity mediaEntity, View view, int i10) {
        int contentType = mediaEntity.getContentType();
        if (contentType != 13 && contentType != 37) {
            C19965G.f64588a.mo26494b(mediaEntity.getClass()).mo26515i();
            new Throwable().fillInStackTrace();
        } else {
            Bundle bundle = new Bundle();
            MediaEntity mediaEntity2 = this.f42965W;
            bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, mediaEntity2 != null ? mediaEntity2.getRecommendationId() : null);
            mo15848y(i10, view, mediaEntity.toCollectionItemView(bundle));
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final List m16107y0(String str, int i10, String str2, String str3, String str4) {
        Object next;
        ArrayList arrayList = new ArrayList();
        arrayList.add(EnumC13331b.m16915g(str, i10, str2, str3, str4));
        Map<String, Object> map = this.f42891e;
        if (map != null) {
            arrayList.add(map);
        }
        LinkedHashMap linkedHashMap = this.f42963U;
        if (linkedHashMap != null) {
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Map) next) == this.f42891e);
            Map map2 = (Map) next;
            if (map2 != null) {
                map2.putAll(linkedHashMap);
            }
        }
        return arrayList;
    }
}
