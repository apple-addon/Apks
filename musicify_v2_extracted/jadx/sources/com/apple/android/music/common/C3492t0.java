package com.apple.android.music.common;

import Nj.C1699g;
import Qj.InterfaceC1832g;
import Sa.C2133g;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.data.storeplatform.ContentTypeToMediaLibraryEntityType;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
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
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Curator;
import com.apple.android.music.model.Editor;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.room.MultiRoomVM;
import com.apple.android.music.utils.C4170q0;
import com.apple.android.music.utils.c1;
import com.apple.mediaservices.amskit.AMSException;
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

/* JADX INFO: renamed from: com.apple.android.music.common.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3492t0 extends r implements S0 {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f41767Y = 0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p020ai.t f41768T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public LinkedHashMap f41769U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public String f41770V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public MediaEntity f41771W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f41772X;

    /* JADX INFO: renamed from: com.apple.android.music.common.t0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Bundle f41773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<Bundle, Object> f41774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C3492t0 f41775c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Bundle bundle, p308oi.l<? super Bundle, ? extends Object> lVar, C3492t0 c3492t0) {
            this.f41773a = bundle;
            this.f41774b = lVar;
            this.f41775c = c3492t0;
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            com.apple.android.medialibrary.results.l results = (com.apple.android.medialibrary.results.l) obj;
            kotlin.jvm.internal.l.g(results, "results");
            int itemCount = results.getItemCount();
            Bundle bundle = this.f41773a;
            if (itemCount > 0) {
                CollectionItemView itemAtIndex = results.getItemAtIndex(0);
                bundle.putLong(MediaEntity.KEY_PERSISTENT_ID, itemAtIndex.getPersistentId());
                bundle.putString("adamId", itemAtIndex.getId());
            }
            try {
                this.f41774b.invoke(bundle);
            } catch (Exception e10) {
                e10.getMessage();
            }
            ((Ah.a) this.f41775c.f41768T.getValue()).d();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.t0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Dh.e {
        public b() {
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            Throwable throwable = (Throwable) obj;
            kotlin.jvm.internal.l.g(throwable, "throwable");
            throwable.getMessage();
            ((Ah.a) C3492t0.this.f41768T.getValue()).d();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.t0$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.MediaEntityViewController$onItemClicked$4", f = "MediaEntityViewController.kt", l = {BR.isUsedInSwipingLists}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41777a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CollectionItemView f41779c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ View f41780d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f41781e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.J f41782f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Bundle f41783g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(CollectionItemView collectionItemView, View view, int i10, com.apple.android.music.common.actionsheet.J j10, Bundle bundle, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f41779c = collectionItemView;
            this.f41780d = view;
            this.f41781e = i10;
            this.f41782f = j10;
            this.f41783g = bundle;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3492t0.this.new c(this.f41779c, this.f41780d, this.f41781e, this.f41782f, this.f41783g, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41777a;
            CollectionItemView collectionItemView = this.f41779c;
            C3492t0 c3492t0 = C3492t0.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f41777a = 1;
                obj = C3492t0.w0(c3492t0, collectionItemView, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            MediaEntity mediaEntity = (MediaEntity) obj;
            int i11 = this.f41781e;
            View view = this.f41780d;
            if (mediaEntity == null || (mediaEntity instanceof Multiroom)) {
                c3492t0.a0(collectionItemView, view, i11, this.f41782f);
            } else {
                c3492t0.j(mediaEntity, view, i11, this.f41783g);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3492t0(Context ctx, p318p7.a aVar) {
        super(ctx, aVar);
        kotlin.jvm.internal.l.g(ctx, "ctx");
        this.f41768T = p020ai.l.b(new C2133g(1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Serializable w0(C3492t0 c3492t0, CollectionItemView collectionItemView, p150gi.c cVar) {
        C3481n0 c3481n0;
        String url;
        BaseActivityFragment baseActivityFragmentY0;
        MediaEntity[] data;
        c3492t0.getClass();
        if (cVar instanceof C3481n0) {
            c3481n0 = (C3481n0) cVar;
            int i10 = c3481n0.f41675c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3481n0.f41675c = i10 - Integer.MIN_VALUE;
            } else {
                c3481n0 = new C3481n0(c3492t0, cVar);
            }
        } else {
            c3481n0 = new C3481n0(c3492t0, cVar);
        }
        Object objX = c3481n0.f41673a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c3481n0.f41675c;
        MediaEntity mediaEntity = null;
        if (i11 == 0) {
            p020ai.r.b(objX);
            if (collectionItemView != null && collectionItemView.getContentType() == 15 && (url = collectionItemView.getUrl()) != null && url.length() != 0) {
                BaseActivity baseActivityK = c3492t0.K();
                String url2 = collectionItemView.getUrl();
                kotlin.jvm.internal.l.f(url2, "getUrl(...)");
                Bundle bundle = c1.a(baseActivityK, Uri.parse(url2), true).f12367a;
                if (!bundle.getBoolean("is_store_page_intent", false)) {
                    BaseActivity baseActivityK2 = c3492t0.K();
                    TopNavigationActivity topNavigationActivity = baseActivityK2 instanceof TopNavigationActivity ? (TopNavigationActivity) baseActivityK2 : null;
                    if (topNavigationActivity != null && (baseActivityFragmentY0 = topNavigationActivity.Y0()) != null) {
                        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new C3485p0(new C3483o0(baseActivityFragmentY0, 0)));
                        androidx.lifecycle.d0 d0VarA = androidx.fragment.app.a0.a(baseActivityFragmentY0, kotlin.jvm.internal.G.f62970a.b(MultiRoomVM.class), new C3487q0(kVarA, 0), new C3488r0(kVarA), new C3490s0(baseActivityFragmentY0, kVarA));
                        ((MultiRoomVM) d0VarA.getValue()).setRoomUrl(bundle.getString("url"));
                        MutableLiveData mutableLiveData = new MutableLiveData();
                        ((MultiRoomVM) d0VarA.getValue()).loadData(mutableLiveData);
                        InterfaceC1832g interfaceC1832gA = C2916n.a(mutableLiveData);
                        c3481n0.f41675c = 1;
                        objX = com.apple.android.music.library3.Q0.x(interfaceC1832gA, c3481n0);
                        if (objX == aVar) {
                            return aVar;
                        }
                    }
                }
            }
            return mediaEntity;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(objX);
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objX;
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
            mediaEntity = (MediaEntity) p042bi.n.S(data);
        }
        Objects.toString(mediaEntity);
        return mediaEntity;
    }

    public static LinkedHashMap x0(MediaEntity mediaEntity, String str, String str2, String str3) {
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
        LinkedHashMap linkedHashMapT = p042bi.H.t(pair, pair2, pair3, new Pair(AMSException.ErrorDescription, description));
        if (str2 != null) {
            linkedHashMapT.put("name", str2);
        }
        if (str3 != null) {
            linkedHashMapT.put("id", str3);
        }
        return linkedHashMapT;
    }

    public static int z0(MediaEntity[] mediaEntityArr, String[] strArr, boolean z10) {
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
        } else if (mediaEntityArr != null && (mediaEntity = (MediaEntity) p042bi.n.S(mediaEntityArr)) != null) {
            return mediaEntity.getContentType();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.common.S0
    public final void A(MediaEntity item, View view) {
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
        kotlin.jvm.internal.l.g(item, "item");
        int contentType = item.getContentType();
        if (contentType == 3) {
            CollectionItemView collectionItemView = item.toCollectionItemView(null);
            kotlin.jvm.internal.l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.Album");
            com.apple.android.music.model.Album album2 = (com.apple.android.music.model.Album) collectionItemView;
            ArtistCollectionItem artistCollectionItem = new ArtistCollectionItem();
            artistCollectionItem.setId(album2.getArtistId());
            artistCollectionItem.setPersistentId(album2.getArtistPersistentId());
            artistCollectionItem.setUrl(album2.getArtistUrl());
            artistCollectionItem.setTitle(album2.getArtistName());
            if (artistCollectionItem.getId() == null) {
                String title = artistCollectionItem.getTitle();
                kotlin.jvm.internal.l.f(title, "getTitle(...)");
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
                            kotlin.jvm.internal.l.e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.SongLibraryAttributes");
                            artistId = ((SongLibraryAttributes) libraryAttributes).getArtistId();
                            break;
                        }
                    }
                    i10++;
                }
                artistCollectionItem.setId(artistId);
            }
            a0(artistCollectionItem, view, 0, null);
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
                        M9.p.p(O4.Q.a(view), R.id.collab_list, bundle, null, null, 12);
                        return;
                    }
                    MediaEntity mediaEntity2 = (MediaEntity) p042bi.n.W(0, entities2);
                    if (mediaEntity2 == null || (attributes = mediaEntity2.getAttributes()) == null || !attributes.isLightSocialProfile()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("key_profile_id", entities2[0].getId());
                        bundle2.putString("titleOfPage", entities2[0].getTitle());
                        M9.p.p(O4.Q.a(view), R.id.action_social_profile, bundle2, null, null, 12);
                        return;
                    }
                    return;
                }
            }
            CollectionItemView collectionItemView2 = item.toCollectionItemView(null);
            kotlin.jvm.internal.l.e(collectionItemView2, "null cannot be cast to non-null type com.apple.android.music.model.Playlist");
            Playlist playlist = (Playlist) collectionItemView2;
            if (kotlin.jvm.internal.l.c(playlist.getPlaylistCuratorType(), PlaylistCollectionItem.EXTERNAL)) {
                Curator curator = new Curator();
                curator.setId(playlist.getCuratorId());
                curator.setUrl(playlist.getCuratorUrl());
                curator.setTitle(playlist.getSubTitle());
                curator.setPersistentId(playlist.getArtistPersistentId());
                a0(curator, view, 0, null);
                return;
            }
            if (kotlin.jvm.internal.l.c(playlist.getPlaylistCuratorType(), PlaylistCollectionItem.EDITORIAL)) {
                Editor editor = new Editor();
                editor.setId(playlist.getCuratorId());
                editor.setUrl(playlist.getCuratorUrl());
                editor.setTitle(playlist.getSubTitle());
                editor.setPersistentId(playlist.getArtistPersistentId());
                a0(editor, view, 0, null);
                return;
            }
            return;
        }
        if (contentType == 13) {
            this.f41769U = x0(item, ClickEvent.ClickTargetType.button.getTargetName(), "seeAll", "seeAll");
            CollectionItemView collectionItemView3 = item.toCollectionItemView(null);
            com.apple.android.music.metrics.b.K(K(), collectionItemView3, "seeAll", L(0, collectionItemView3));
            M9.s.a aVarG = G(K(), R.id.action_listen_now_room, collectionItemView3, null, view);
            if (K() != null) {
                aVarG.f12367a.putString(Event.PAGE_TYPE, K().getMetricPageType());
            }
            aVarG.f12367a.putString("sectionName", item.getTitle());
            String recommendationId = item.getRecommendationId();
            Bundle bundle3 = aVarG.f12367a;
            bundle3.putString("recoID", recommendationId);
            Recommendation recommendation = item instanceof Recommendation ? (Recommendation) item : null;
            if (recommendation != null) {
                bundle3.putBoolean("intent_key_media_api_force_refresh", Recommendation.AttributeKind.RECENTLY_PLAYED.equals(recommendation.getRecommendationKind()));
                bundle3.putBoolean("intent_key_enable_animation", Recommendation.AttributeKind.RECENTLY_PLAYED.equals(recommendation.getRecommendationKind()));
            }
            M9.p.p(O4.Q.a(view), R.id.action_listen_now_room, aVarG.f12367a, null, null, 12);
            return;
        }
        if (contentType != 37) {
            if (contentType == 48) {
                Map<String, Relationship> relationships2 = item.getRelationships();
                MediaEntity mediaEntity3 = (relationships2 == null || (relationship4 = relationships2.get(EditorialElement.Relationship.ROOM)) == null || (entities = relationship4.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities);
                Map<String, Relationship> relationships3 = item.getRelationships();
                String recoId = (relationships3 == null || (relationship3 = relationships3.get("contents")) == null || (meta = relationship3.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId();
                if (mediaEntity3 == null) {
                    item.getTitle();
                    return;
                }
                Map<String, Relationship> relationships4 = item.getRelationships();
                MediaEntity[] entities3 = (relationships4 == null || (relationship2 = relationships4.get("contents")) == null) ? null : relationship2.getEntities();
                Attributes attributes3 = item.getAttributes();
                int iZ0 = z0(entities3, attributes3 != null ? attributes3.getResourceTypes() : null, mediaEntity3.getNext() != null);
                Integer numB = C4170q0.b(mediaEntity3.getNext());
                MediaEntity mediaEntity4 = mediaEntity3;
                String url = mediaEntity4.getUrl();
                z10 = mediaEntity4.getNext() != null;
                String title2 = item.getTitle();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("KEY_INCLUDE_RELATIONSHIPS", true);
                bundle4.putString(MediaEntity.KEY_RECOMMENDATION_ID, recoId);
                if (numB != null) {
                    bundle4.putInt("KEY_PAGINATION_OFFSET", numB.intValue());
                }
                Unit unit = Unit.f62964a;
                C0(url, z10, title2, iZ0, bundle4, view, false);
                return;
            }
            if (contentType != 54) {
                kotlin.jvm.internal.G.f62970a.b(item.getClass()).i();
                new Throwable().fillInStackTrace();
                return;
            }
        }
        K();
        if (Xa.c.e()) {
            this.f41769U = x0(item, this.f41770V, null, null);
            z10 = item.getContentType() == 54;
            Bundle bundleB = F9.f.b(R.id.action_social_profile, "intent_destination_id");
            if (!z10) {
                bundleB.putString("key_profile_id", item.getId());
            }
            bundleB.putBoolean("intent_key_is_top_level_activity", true);
            bundleB.putString("titleOfPage", item.getTitle());
            M9.s.a aVar = new M9.s.a(bundleB);
            CollectionItemView collectionItemView4 = item.toCollectionItemView(null);
            if (collectionItemView4 != null) {
                Z(aVar, collectionItemView4, view);
            } else {
                r.V(view, aVar);
            }
        }
    }

    public final void A0(String str, boolean z10, int i10, Bundle bundle, p308oi.l<? super Bundle, ? extends Object> lVar) {
        p020ai.t tVar = this.f41768T;
        ((Ah.a) tVar.getValue()).d();
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return;
        }
        ((Ah.a) tVar.getValue()).c(((com.apple.android.medialibrary.library.a) mediaLibraryD0).C(z10 ? M6.d.b(ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(i10), str) : new M6.d(ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(i10), M6.d.b.ID_TYPE_STORE_CLOUD_ID, str), null).i(p502yh.a.a()).j(new a(bundle, lVar, this), new b()));
    }

    public final void B0(Relationship extraSection, View view, String str, Bundle bundle) {
        MediaEntity mediaEntity;
        kotlin.jvm.internal.l.g(extraSection, "extraSection");
        MediaEntity[] entities = extraSection.getEntities();
        if (entities == null || (mediaEntity = (MediaEntity) p042bi.n.S(entities)) == null) {
            return;
        }
        mediaEntity.getContentType();
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        bundle2.putString("profileViewRelationShipKey", str);
        bundle2.putInt("intent_key_fragments_to_pop", this.f41705y + 1);
        Integer numA = C4170q0.a(extraSection);
        if (numA != null) {
            bundle2.putInt("KEY_PAGINATION_OFFSET", numA.intValue());
        }
        C0(extraSection.getHref(), extraSection.getNext() != null, extraSection.getTitle(), z0(extraSection.getEntities(), null, extraSection.getNext() != null), bundle2, view, false);
    }

    public final void C0(String str, boolean z10, String str2, int i10, Bundle bundle, View view, boolean z11) {
        View view2;
        int i11;
        M9.s.a aVarG;
        r rVar;
        BaseContentItem baseContentItem = new BaseContentItem(i10);
        baseContentItem.setTitle(str2);
        baseContentItem.setUrl(str);
        com.apple.android.music.metrics.b.K(K(), baseContentItem, "seeAll", L(0, baseContentItem));
        if (bundle.getLong("collabroom_playlist_pid") > 0) {
            r rVar2 = this;
            view2 = view;
            aVarG = rVar2.G(K(), R.id.action_id_room, baseContentItem, null, view2);
            rVar = rVar2;
        } else {
            r rVar3 = this;
            view2 = view;
            BaseActivity baseActivityK = rVar3.K();
            if (z10) {
                i11 = R.id.action_paginated_path_room;
            } else {
                i11 = z11 ? R.id.action_compose_path_room : R.id.action_path_room;
            }
            aVarG = rVar3.G(baseActivityK, i11, baseContentItem, null, view2);
            rVar = rVar3;
        }
        aVarG.f12367a.putAll(bundle);
        if (rVar.K() != null) {
            aVarG.f12367a.putString(Event.PAGE_TYPE, rVar.K().getMetricPageType());
        }
        Bundle bundle2 = aVarG.f12367a;
        M9.p.p(E1.M.g(com.apple.android.music.library3.librarypin.p.g(view2)), bundle2.getInt("intent_destination_id", R.id.destination_none), bundle2, null, null, 12);
    }

    public final void D0(MediaEntity item, HashMap map, int i10, Bundle bundle) {
        kotlin.jvm.internal.l.g(item, "item");
        View view = new View(K());
        for (Map.Entry entry : map.entrySet()) {
            view.setTag(((Number) entry.getKey()).intValue(), entry.getValue());
        }
        j(item, view, i10, bundle);
    }

    public final void E0(MediaEntity item, Map map, int i10, Bundle bundle) {
        kotlin.jvm.internal.l.g(item, "item");
        View view = new View(K());
        for (Map.Entry entry : map.entrySet()) {
            view.setTag(((Number) entry.getKey()).intValue(), entry.getValue());
        }
        Unit unit = Unit.f62964a;
        q(item, view, i10, bundle);
    }

    @Override // com.apple.android.music.common.r
    public final M9.s.a G(BaseActivity baseActivity, int i10, CollectionItemView collectionItemView, String str, View view) {
        M9.s.a aVarG = super.G(baseActivity, i10, collectionItemView, str, view);
        MediaEntity mediaEntity = this.f41771W;
        Recommendation recommendation = mediaEntity instanceof Recommendation ? (Recommendation) mediaEntity : null;
        if (recommendation != null) {
            aVarG.f12367a.putString("playActivityFeatureNameSuffix", kotlin.jvm.internal.l.c(recommendation.getRecommendationKind(), Recommendation.AttributeKind.RECENTLY_PLAYED) ? "recently_played" : null);
        }
        return aVarG;
    }

    @Override // com.apple.android.music.common.r
    public final ArrayList L(int i10, CollectionItemView collectionItemView) {
        Object next;
        ArrayList arrayListL = super.L(i10, collectionItemView);
        LinkedHashMap linkedHashMap = this.f41769U;
        if (linkedHashMap != null) {
            Iterator it = arrayListL.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Map) next) == this.f41698e);
            Map map = (Map) next;
            if (map != null) {
                map.putAll(linkedHashMap);
            }
        }
        return arrayListL;
    }

    @Override // com.apple.android.music.common.r
    public final ArrayList M(CollectionItemView collectionItemView, int i10, String str, String str2) {
        Object next;
        ArrayList arrayListN = N(collectionItemView, i10, str, null, null, str2);
        LinkedHashMap linkedHashMap = this.f41769U;
        if (linkedHashMap != null) {
            Iterator it = arrayListN.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Map) next) == this.f41698e);
            Map map = (Map) next;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (map != null && !map.containsKey(entry.getKey())) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return arrayListN;
    }

    @Override // com.apple.android.music.common.S0
    public final void a(String str) {
        this.f41770V = str;
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void b(View view, CollectionItemView collectionItemView) {
        c0(collectionItemView, view, null);
    }

    @Override // com.apple.android.music.common.S0
    public final void g(MediaEntity mediaEntity, View view, int i10) {
        if (((mediaEntity instanceof SocialUpsell) && ((SocialUpsell) mediaEntity).isFriendsUpsell()) || (mediaEntity instanceof SocialProfile)) {
            n(i10, view, mediaEntity.toCollectionItemView(null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:151:0x02b4  */
    @Override // com.apple.android.music.common.S0
    public void j(MediaEntity item, View view, int i10, Bundle bundle) {
        Attributes attributes;
        String universalCloudLibraryId;
        CollectionItemView collectionItemView;
        String metricPageContext;
        kotlin.jvm.internal.l.g(item, "item");
        kotlin.jvm.internal.l.g(view, "view");
        int contentType = item.getContentType();
        bundleD = null;
        Bundle bundleD = null;
        if (contentType != 27 && contentType != 30 && contentType != 33 && contentType != 37 && contentType != 42) {
            if (contentType == 48) {
                String kind = item.getKind();
                Integer numValueOf = kind != null ? Integer.valueOf(Integer.parseInt(kind)) : null;
                if (numValueOf != null && numValueOf.intValue() == 489) {
                    if (view.getId() == R.id.multiply_radio_full_schedule) {
                        Serializable serializable = bundle != null ? bundle.getSerializable("KEY_CONTENT_ITEM") : null;
                        CollectionItemView collectionItemView2 = serializable instanceof CollectionItemView ? (CollectionItemView) serializable : null;
                        if (collectionItemView2 != null) {
                            Bundle bundleB = F9.f.b(R.id.live_station_schedule_fragment, "intent_destination_id");
                            bundleB.putSerializable("key_multiply_radio_upcoming_shows", bundle.getSerializable("key_multiply_radio_upcoming_shows"));
                            bundleB.putString("key_multiply_radio_station_id", collectionItemView2.getId());
                            bundleB.putString("titleOfPage", collectionItemView2.getTitle());
                            M9.p.o(view, bundleB.getInt("intent_destination_id", R.id.destination_none), bundleB);
                            com.apple.android.music.metrics.b.t(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "fullSchedule", null, L(i10, collectionItemView2), F9.d.a(Relationship.STATION_RELATIONSHIP_KEY, collectionItemView2.getId()));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if ((numValueOf == null || numValueOf.intValue() != 320) && ((numValueOf == null || numValueOf.intValue() != 317) && ((numValueOf == null || numValueOf.intValue() != 394) && (numValueOf == null || numValueOf.intValue() != 386)))) {
                    kotlin.jvm.internal.G.f62970a.b(item.getClass()).i();
                    item.getKind();
                    new Throwable().fillInStackTrace();
                    return;
                }
                String string = bundle != null ? bundle.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null;
                com.apple.android.music.common.actionsheet.J.a aVar = new com.apple.android.music.common.actionsheet.J.a();
                aVar.f40811g = string;
                com.apple.android.music.common.actionsheet.J jA = aVar.a();
                Integer num = numValueOf;
                CollectionItemView collectionItemView3 = item.toCollectionItemView(bundle);
                BaseActivity baseActivityK = K();
                if (num == null || num.intValue() != 394 || baseActivityK == null) {
                    a0(collectionItemView3, view, i10, jA);
                    return;
                } else {
                    C1699g.c(E.a.g(baseActivityK), null, null, new c(collectionItemView3, view, i10, jA, bundle, null), 3);
                    return;
                }
            }
            if (contentType != 52 && contentType != 57) {
                switch (contentType) {
                    case 0:
                        if (!(item instanceof SocialUpsell) || !((SocialUpsell) item).isFriendsUpsell()) {
                            kotlin.jvm.internal.G.f62970a.b(item.getClass()).i();
                            new Throwable().fillInStackTrace();
                            return;
                        }
                        HashMap map = new HashMap();
                        map.put("title", K().getString(R.string.get_started));
                        BaseActivity baseActivityK2 = K();
                        ClickEvent clickEvent = new ClickEvent(baseActivityK2 != null ? baseActivityK2 : null, ClickEvent.ClickActionType.NAVIGATE, ClickEvent.ClickTargetType.button, null, null, null, map);
                        HashMap<String, Object> eventData = clickEvent.getEventData();
                        kotlin.jvm.internal.l.f(eventData, "getEventData(...)");
                        eventData.put("actiongetContext()", "FriendsForYouCTA");
                        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                        N8.j.c().d(clickEvent);
                        BaseActivity baseActivityK3 = K();
                        kotlin.jvm.internal.l.f(baseActivityK3, "getContext(...)");
                        BaseActivity baseActivityK4 = K();
                        if (baseActivityK4 == null) {
                            baseActivityK4 = null;
                        }
                        if (baseActivityK4 != null && (metricPageContext = baseActivityK4.getMetricPageContext()) != null) {
                            bundleD = F9.g.d(Event.PAGE_CONTEXT, metricPageContext);
                        }
                        M9.p.d(baseActivityK3, R.id.social_onboarding_profile_setup, bundleD, 4);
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
                                        kotlin.jvm.internal.G.f62970a.b(item.getClass()).i();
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
            MediaEntity mediaEntity = this.f41771W;
            bundle2.putString(MediaEntity.KEY_RECOMMENDATION_ID, mediaEntity != null ? mediaEntity.getRecommendationId() : null);
        }
        this.f41769U = x0(item, this.f41770V, null, null);
        if (C9.G.j(item)) {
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
            A0(universalCloudLibraryId, item.getUniversalCloudLibraryId() != null, item.getContentType(), bundle2, new C3479m0(item, this, view, i10));
            return;
        }
        Z6.f fVar = this.f41694a;
        if (fVar == null || fVar.getItemCount() <= i10) {
            collectionItemView = item.toCollectionItemView(bundle2);
        } else {
            CollectionItemView itemAtIndex = this.f41694a.getItemAtIndex(i10);
            if (kotlin.jvm.internal.l.c(itemAtIndex != null ? itemAtIndex.getId() : null, item.getId())) {
                collectionItemView = this.f41694a.getItemAtIndex(i10);
            } else {
                collectionItemView = item.toCollectionItemView(bundle2);
            }
        }
        if (item.getContentType() == 27) {
            c0(collectionItemView, view, Integer.valueOf(i10));
            return;
        }
        String string3 = bundle != null ? bundle.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null;
        com.apple.android.music.common.actionsheet.J.a aVar2 = new com.apple.android.music.common.actionsheet.J.a();
        aVar2.f40811g = string3;
        a0(collectionItemView, view, i10, aVar2.a());
    }

    @Override // com.apple.android.music.common.r
    public boolean p0() {
        if (!this.f41772X) {
            return false;
        }
        this.f41772X = false;
        return true;
    }

    @Override // com.apple.android.music.common.S0
    public boolean q(final MediaEntity item, final View view, final int i10, Bundle bundle) {
        String str;
        kotlin.jvm.internal.l.g(item, "item");
        kotlin.jvm.internal.l.g(view, "view");
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        String string = bundle2.getString(MediaEntity.KEY_RECOMMENDATION_ID);
        if (string == null || string.length() == 0) {
            MediaEntity mediaEntity = this.f41771W;
            bundle2.putString(MediaEntity.KEY_RECOMMENDATION_ID, mediaEntity != null ? mediaEntity.getRecommendationId() : null);
        }
        if (item.getLibraryAttributes() instanceof ItemLibraryAttributes) {
            LibraryAttributes libraryAttributes = item.getLibraryAttributes();
            kotlin.jvm.internal.l.e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
            bundle2.putString(MediaEntity.KEY_ARTIST_ID, ((ItemLibraryAttributes) libraryAttributes).getArtistId());
        }
        if (C9.G.j(item)) {
            String universalCloudLibraryId = item.getUniversalCloudLibraryId();
            if (universalCloudLibraryId == null && (universalCloudLibraryId = item.getCloudId()) == null) {
                universalCloudLibraryId = item.getId();
            }
            str = universalCloudLibraryId;
        } else {
            str = null;
        }
        String string2 = bundle != null ? bundle.getString("ARGS_METRICS_TARGET_ID") : null;
        com.apple.android.music.common.actionsheet.J.a aVar = new com.apple.android.music.common.actionsheet.J.a();
        aVar.f40810f = string2;
        aVar.f40812h = bundle2.getSerializable("key_multiply_radio_upcoming_shows");
        aVar.f40813i = bundle2.getBoolean("is_song_credits");
        final com.apple.android.music.common.actionsheet.J jA = aVar.a();
        p308oi.l<? super Bundle, ? extends Object> lVar = new p308oi.l() { // from class: com.apple.android.music.common.l0
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                Bundle pressExtras = (Bundle) obj;
                kotlin.jvm.internal.l.g(pressExtras, "pressExtras");
                return Boolean.valueOf(this.f41657a.b0(item.toCollectionItemView(pressExtras, false), i10, jA));
            }
        };
        if (str == null || str.length() == 0) {
            return ((Boolean) lVar.invoke(bundle2)).booleanValue();
        }
        A0(str, item.getUniversalCloudLibraryId() != null, item.getContentType(), bundle2, lVar);
        return true;
    }

    @Override // com.apple.android.music.common.S0
    public final void u(MediaEntity mediaEntity, View view, int i10) {
        int contentType = mediaEntity.getContentType();
        if (contentType != 13 && contentType != 37) {
            kotlin.jvm.internal.G.f62970a.b(mediaEntity.getClass()).i();
            new Throwable().fillInStackTrace();
        } else {
            Bundle bundle = new Bundle();
            MediaEntity mediaEntity2 = this.f41771W;
            bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, mediaEntity2 != null ? mediaEntity2.getRecommendationId() : null);
            y(i10, view, mediaEntity.toCollectionItemView(bundle));
        }
    }

    public final List y0(String str, int i10, String str2, String str3, String str4) {
        Object next;
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.apple.android.music.metrics.b.g(str, i10, str2, str3, str4));
        Map<String, Object> map = this.f41698e;
        if (map != null) {
            arrayList.add(map);
        }
        LinkedHashMap linkedHashMap = this.f41769U;
        if (linkedHashMap != null) {
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Map) next) == this.f41698e);
            Map map2 = (Map) next;
            if (map2 != null) {
                map2.putAll(linkedHashMap);
            }
        }
        return arrayList;
    }
}
