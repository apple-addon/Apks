package com.apple.android.music.common;

import H.C1151a;
import Nj.C1699g;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.C2857e;
import androidx.fragment.app.C2858f;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.commerce.events.ShowStorePageEvent;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.actionsheet.ActionSheetDialogFragment;
import com.apple.android.music.common.actionsheet.C3413e;
import com.apple.android.music.common.actionsheet.C3427s;
import com.apple.android.music.common.actionsheet.ViewOnClickListenerC3410b;
import com.apple.android.music.common.actionsheet.ViewOnClickListenerC3411c;
import com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.event.ShowSongRevokedDialogEvent;
import com.apple.android.music.common.event.UpsellEvent;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library2.LibraryDownloadsEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.Artwork;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Concert;
import com.apple.android.music.model.CuratorCollectionItem;
import com.apple.android.music.model.ItemWrapper;
import com.apple.android.music.model.Link;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.model.TvSeason;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.model.notifications.TemplateParameters;
import com.apple.android.music.navigation.NavigationIntentFragmentRequestCode;
import com.apple.android.music.navigation.deeplink.C3836e;
import com.apple.android.music.player.e1;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.apple.android.music.settings.services.MediaTransferService;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.utils.C4137a;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.c1;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import com.google.firebase.messaging.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p202ja.C5107c;
import p202ja.a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class r implements R0, R0.a, p239l7.b {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f41690Q = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f41691H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Z6.f f41694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public J9.a f41695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CollectionItemView f41697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<String, Object> f41698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<String, Object> f41699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f41700g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BaseContentItem f41702j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public BagConfig f41703k;
    public final WeakReference<BaseActivity> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public F9.a f41704x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f41705y;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f41701h = false;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f41692L = false;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f41693M = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Continuation<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f41706a;

        public a(View view) {
            this.f41706a = view;
        }

        @Override // kotlin.coroutines.Continuation
        public final p108ei.e getContext() {
            return p108ei.f.f57341a;
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
            BaseActivity baseActivityK = r.this.K();
            M9.s.a aVarA = c1.a(baseActivityK, Uri.parse((String) obj), false);
            try {
                r.V(this.f41706a, aVarA);
            } catch (Exception unused) {
                if (!C4153i.v(baseActivityK)) {
                    Intent intent = aVarA.f12368b;
                    if (intent != null) {
                        baseActivityK.s0(intent, 34);
                        return;
                    } else {
                        Objects.toString(intent);
                        return;
                    }
                }
                M9.i.a().getClass();
                if (aVarA.f12368b == null && (baseActivityK instanceof M9.m)) {
                    Bundle bundle = aVarA.f12367a;
                    M9.i.b(baseActivityK, NavigationIntentFragmentRequestCode.getFragmentForRequestCode((NavigationIntentFragmentRequestCode) ExtensionsKt.l(bundle, "dialog_overlay", NavigationIntentFragmentRequestCode.class)), bundle, new M9.q(false));
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41708a;

        static {
            int[] iArr = new int[SocialProfileStatus.values().length];
            f41708a = iArr;
            try {
                iArr[SocialProfileStatus.PROFILE_NOT_FOLLOWING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41708a[SocialProfileStatus.PROFILE_FOLLOWING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41708a[SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41708a[SocialProfileStatus.PROFILE_BLOCKED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public r(Context context, Z6.f fVar) {
        this.f41694a = fVar;
        this.l = new WeakReference<>(D1.v.j(context));
        BagConfig bagConfigB = C1151a.b();
        this.f41703k = bagConfigB;
        if (bagConfigB == null) {
            D1.v.e().d().awaitBagConfigWithTimeout(new Vi.N(this, 1), new C3486q());
        }
    }

    public static Kh.n J(CollectionItemView collectionItemView) {
        String strO = O(collectionItemView);
        if (strO == null) {
            return null;
        }
        Uri.parse(strO);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(AppleHeaderName.ContentTypePlainText);
        intent.putExtra("android.intent.extra.TEXT", strO);
        intent.putExtra("android.intent.extra.SUBJECT", "");
        intent.putExtra("sms_body", strO);
        intent.setClipData(ClipData.newPlainText(Constants.ScionAnalytics.PARAM_LABEL, strO));
        return p522zh.i.h(intent);
    }

    public static String O(CollectionItemView collectionItemView) {
        String shortUrl = collectionItemView.getShortUrl();
        if (shortUrl == null || shortUrl.isEmpty()) {
            shortUrl = collectionItemView.getUrl();
        }
        if (shortUrl != null && !shortUrl.isEmpty()) {
            Uri uri = Uri.parse(shortUrl);
            if (uri.getQueryParameterNames().isEmpty()) {
                if (!shortUrl.contains("?ls")) {
                    return shortUrl.concat("?ls");
                }
            } else if (uri.getQueryParameterNames().contains("ls")) {
                return shortUrl.concat("&ls");
            }
        }
        return shortUrl;
    }

    public static void P(BaseActivity baseActivity) {
        if (baseActivity instanceof MainActivity) {
            MainActivity owner = (MainActivity) baseActivity;
            kotlin.jvm.internal.l.g(owner, "owner");
            androidx.lifecycle.f0 viewModelStore = owner.getViewModelStore();
            androidx.lifecycle.e0.c factory = owner.getDefaultViewModelProviderFactory();
            p374s3.a defaultCreationExtras = owner.getDefaultViewModelCreationExtras();
            kotlin.jvm.internal.l.g(factory, "factory");
            kotlin.jvm.internal.l.g(defaultCreationExtras, "defaultCreationExtras");
            p413u3.d dVar = new p413u3.d(viewModelStore, factory, defaultCreationExtras);
            p445vi.d dVarK = p287ni.a.k(MainActivityViewModel.class);
            String strH = dVarK.h();
            if (strH == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            ((MainActivityViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK)).requestPlayerSheetCollapse();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean R(BaseActivity baseActivity, CollectionItemView collectionItemView) {
        if (!(baseActivity instanceof E)) {
            return false;
        }
        E e10 = (E) baseActivity;
        if (e10.B() != null && !"0".equals(e10.B()) && e10.B().equals(collectionItemView.getId())) {
            return true;
        }
        int contentType = collectionItemView.getContentType();
        return (contentType == 3 || contentType == 4) && e10.G() != 0 && e10.G() == collectionItemView.getPersistentId();
    }

    public static boolean T(int i10) {
        return i10 == 2 || i10 == 14 || i10 == 27 || i10 == 30 || i10 == 31;
    }

    public static void V(View view, M9.s.a aVar) {
        Bundle bundle = aVar.f12367a;
        M9.p.o(view, bundle.getInt("intent_destination_id", R.id.destination_none), bundle);
    }

    public static void h0(CollectionItemView collectionItemView) {
        if (T(collectionItemView != null ? collectionItemView.getContentType() : 0)) {
            M9.p.l();
        }
    }

    public static void u0(Activity activity) {
        if (activity != null) {
            int i10 = (com.apple.android.medialibrary.library.a.d0() == null || !(((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37779h == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS || ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37779h == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS)) ? R.string.library_loading_error_msg : R.string.library_updating_error_msg;
            Resources resources = activity.getResources();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(new C3368b.d(resources.getString(R.string.ok), null));
            ((BaseActivity) activity).n0("", arrayList, resources.getString(i10));
        }
    }

    public final Pair<String, Object>[] B(View view) {
        ArrayList arrayList = new ArrayList();
        Map<String, Object> map = this.f41699f;
        if (map != null && map.containsKey("sectionName")) {
            arrayList.add(new Pair("sectionName", this.f41699f.get("sectionName")));
        }
        if (view != null && view.getTag(R.id.metrics_kind) != null) {
            arrayList.add(new Pair("kind", view.getTag(R.id.metrics_kind)));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Pair<String, Object>[] pairArr = new Pair[arrayList.size()];
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            pairArr[i10] = (Pair) arrayList.get(i10);
        }
        return pairArr;
    }

    public final void C(Bundle bundle) {
        if (this.f41695b != null) {
            bundle.putInt("intent_key_playlist_track_count", this.f41696c);
            bundle.putInt("intent_key_fragments_to_pop", this.f41705y + 1);
        }
    }

    public M9.s.a D(int i10, View view, BaseActivity baseActivity, CollectionItemView collectionItemView) {
        return E(baseActivity, i10, collectionItemView, null, view);
    }

    public M9.s.a E(BaseActivity baseActivity, int i10, CollectionItemView collectionItemView, String str, View view) {
        return G(baseActivity, i10, collectionItemView, str, view);
    }

    public M9.s.a F(int i10, View view, BaseActivity baseActivity, CollectionItemView collectionItemView) {
        return G(baseActivity, i10, collectionItemView, null, view);
    }

    public M9.s.a G(BaseActivity baseActivity, int i10, CollectionItemView collectionItemView, String str, View view) {
        ArtistCollectionItem artistCollectionItem;
        Artwork artwork;
        if (str == null) {
            str = collectionItemView.getUrl();
        }
        Z6.f fVar = this.f41694a;
        String playActivityFeatureName = fVar instanceof PageModule ? ((PageModule) fVar).getPlayActivityFeatureName() : null;
        Bundle bundle = new Bundle();
        if (view != null) {
            DialogHostFragmentKt.e(view, bundle);
        }
        bundle.putInt("intent_destination_id", i10);
        bundle.putString("adamId", collectionItemView.getId());
        bundle.putString("url", str);
        bundle.putLong("medialibrary_pid", collectionItemView.getPersistentId());
        bundle.putInt("intent_key_content_type", collectionItemView.getContentType());
        bundle.putString("titleOfPage", collectionItemView.getTitle());
        bundle.putString("intent_key_recommendation_id", collectionItemView.getRecommendationId());
        bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, collectionItemView.getRecommendationId());
        bundle.putBoolean("intent_key_library_downloaded_music", S());
        bundle.putString("playActivityFeatureNameSuffix", playActivityFeatureName);
        bundle.putBoolean("intent_key_ignore_downloadd_mode", l0());
        if ((collectionItemView instanceof ArtistCollectionItem) && (artwork = (artistCollectionItem = (ArtistCollectionItem) collectionItemView).artwork) != null) {
            bundle.putString("artwork_url", artwork.url);
            bundle.putInt("artwork_background_color", artistCollectionItem.artwork.getBgColor());
        }
        if (this.f41695b != null) {
            C(bundle);
        }
        F9.a aVar = this.f41704x;
        if (aVar != null) {
            bundle.putParcelable("intent_key_filter_by_entity", aVar);
        }
        return new M9.s.a(bundle);
    }

    public final M9.s.a H(int i10, View view, BaseActivity baseActivity, CollectionItemView collectionItemView) {
        M9.s.a aVarD = D(((this.f41695b == null || !DialogHostFragmentKt.d(view)) && collectionItemView.getContentType() != 26) ? R.id.action_album_compose : R.id.action_album_legacy, view, baseActivity, collectionItemView);
        Bundle bundle = aVarD.f12367a;
        if (m0(baseActivity, collectionItemView)) {
            bundle.putInt("launchMode", 1);
        } else {
            bundle.putInt("launchMode", 0);
        }
        bundle.putInt("intent_key_item_adapter_position", i10);
        bundle.putBoolean("intent_key_add_item_to_playlist_in_mode", m0(baseActivity, collectionItemView));
        bundle.putBoolean("intent_key_library_downloaded_music", S());
        String str = this.f41693M;
        if (str != null) {
            bundle.putString("highlightItemId", str);
        }
        C(bundle);
        return aVarD;
    }

    public final BaseActivity I() {
        return this.l.get();
    }

    public final BaseActivity K() {
        return this.l.get();
    }

    public ArrayList L(int i10, CollectionItemView collectionItemView) {
        return N(collectionItemView, i10, null, null, null, null);
    }

    public ArrayList M(CollectionItemView collectionItemView, int i10, String str, String str2) {
        return N(collectionItemView, i10, str, null, null, str2);
    }

    public final ArrayList N(CollectionItemView collectionItemView, int i10, String str, String str2, String str3, String str4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.apple.android.music.metrics.b.a(collectionItemView, i10, str, str2, str3, str4));
        Map<String, Object> map = this.f41698e;
        if (map != null) {
            arrayList.add(map);
        }
        return arrayList;
    }

    public boolean Q() {
        return false;
    }

    public boolean S() {
        return this instanceof LibraryDownloadsEpoxyController.a;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    public final void U(final ActivityC2871t activityC2871t, final CollectionItemView collectionItemView, final CollectionItemView collectionItemView2, final int i10, final boolean z10, final com.apple.android.music.common.actionsheet.J j10) {
        N6.h.a aVar;
        N6.g gVarA = null;
        M6.d dVarK = collectionItemView.getPersistentId() != 0 ? F9.o.k(String.valueOf(collectionItemView.getPersistentId()), collectionItemView.getContentType(), true, null) : F9.o.k(collectionItemView.getId(), collectionItemView.getContentType(), false, null);
        if (com.apple.android.medialibrary.library.a.d0() == null || !((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady() || dVarK == null) {
            q0(activityC2871t, collectionItemView, collectionItemView2, i10, z10);
            return;
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        int contentType = collectionItemView.getContentType();
        if (contentType == 1 || contentType == 2) {
            aVar = new N6.f.a();
        } else if (contentType == 3) {
            N6.a.b bVar = new N6.a.b();
            bVar.b(N6.a.EnumC0127a.COMPILATION);
            aVar = bVar;
        } else if (contentType == 4) {
            aVar = new N6.i.a();
        } else if (contentType == 5) {
            N6.a.b bVar2 = new N6.a.b();
            bVar2.b(N6.a.EnumC0127a.COMPILATION);
            aVar = bVar2;
        } else if (contentType == 27) {
            N6.f.a aVar2 = new N6.f.a();
            aVar2.c(N6.g.c.MediaTypeTVShow);
            aVar = aVar2;
        } else if (contentType != 30) {
            aVar = null;
        } else {
            N6.f.a aVar3 = new N6.f.a();
            aVar3.c(N6.g.c.MediaTypeMovie);
            aVar = aVar3;
        }
        if (aVar != null) {
            aVar.f13181f = false;
            gVarA = aVar.a();
        }
        ((com.apple.android.medialibrary.library.a) mediaLibraryD0).C(dVarK, gVarA).i(p502yh.a.a()).j(new Dh.e() { // from class: com.apple.android.music.common.h
            /* JADX WARN: Code duplicated, block: B:39:0x00e2  */
            @Override // Dh.e
            public final void accept(Object obj) {
                com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj;
                final r rVar = this.f41623a;
                final CollectionItemView collectionItemView3 = collectionItemView;
                final ActivityC2871t activityC2871t2 = activityC2871t;
                final CollectionItemView collectionItemView4 = collectionItemView2;
                final int i11 = i10;
                final boolean z11 = z10;
                if (lVar != null) {
                    rVar.getClass();
                    if (lVar.getItemCount() > 0) {
                        CollectionItemView itemAtIndex = lVar.getItemAtIndex(0);
                        if ((collectionItemView3 instanceof BaseContentItem) && (itemAtIndex instanceof BaseContentItem)) {
                            boolean zIsInLibrary = collectionItemView3.isInLibrary();
                            BaseContentItem baseContentItem = (BaseContentItem) collectionItemView3;
                            baseContentItem.uniteDataFrom((BaseContentItem) itemAtIndex);
                            if (collectionItemView3.getContentType() == 3 || collectionItemView3.getContentType() == 5) {
                                if (itemAtIndex.getLibraryContainerState() == 1) {
                                    collectionItemView3.setInLibrary(zIsInLibrary);
                                }
                                if (!baseContentItem.isStrictLibraryInstance() && collectionItemView3.getLibraryContainerState() == 2) {
                                    rVar.q0(activityC2871t2, collectionItemView3, collectionItemView4, i11, z11);
                                } else if (baseContentItem.isStrictLibraryInstance() || collectionItemView3.getLibraryContainerState() == 3) {
                                    F9.o.p(3, Long.valueOf(itemAtIndex.getPersistentId()), false).i(p502yh.a.a()).j(new Dh.e() { // from class: com.apple.android.music.common.p
                                        @Override // Dh.e
                                        public final void accept(Object obj2) {
                                            r rVar2 = rVar;
                                            rVar2.getClass();
                                            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                                            CollectionItemView collectionItemView5 = collectionItemView3;
                                            collectionItemView5.setDownloaded(zBooleanValue);
                                            rVar2.q0(activityC2871t2, collectionItemView5, collectionItemView4, i11, z11);
                                        }
                                    }, new Dh.e() { // from class: com.apple.android.music.common.i
                                        @Override // Dh.e
                                        public final void accept(Object obj2) {
                                            rVar.q0(activityC2871t2, collectionItemView3, collectionItemView4, i11, z11);
                                        }
                                    });
                                } else {
                                    rVar.q0(activityC2871t2, collectionItemView3, collectionItemView4, i11, z11);
                                }
                            } else {
                                if (itemAtIndex.getContentType() == 2 && itemAtIndex.isArtistUploadedContent() && (collectionItemView3 instanceof BasePlaybackItem)) {
                                    ((BasePlaybackItem) collectionItemView3).setIsArtistUploadedContent(1L);
                                }
                                rVar.r0(activityC2871t2, collectionItemView3, collectionItemView4, i11, false, z11, false, j10);
                            }
                        } else {
                            itemAtIndex.setRecommendationId(collectionItemView3.getRecommendationId());
                            rVar.q0(activityC2871t2, itemAtIndex, collectionItemView4, i11, z11);
                        }
                    } else {
                        rVar.q0(activityC2871t2, collectionItemView3, collectionItemView4, i11, z11);
                    }
                } else {
                    rVar.q0(activityC2871t2, collectionItemView3, collectionItemView4, i11, z11);
                }
                if (lVar != null) {
                    lVar.release();
                }
            }
        }, new Dh.e() { // from class: com.apple.android.music.common.k
            @Override // Dh.e
            public final void accept(Object obj) {
                this.q0(activityC2871t, collectionItemView, collectionItemView2, i10, z10);
            }
        });
    }

    public final void W(CollectionItemView collectionItemView, int i10, boolean z10, String str, ClickEvent.ClickTargetType clickTargetType, View view, String str2) {
        M9.s.a aVarD;
        BaseActivity baseActivityK = K();
        if (collectionItemView.isFolder()) {
            M9.s.a aVarD2 = D(R.id.library_details_fragment, view, baseActivityK, collectionItemView);
            Bundle bundle = aVarD2.f12367a;
            bundle.putString("intent_key_library_detail_title", collectionItemView.getTitle());
            bundle.putInt("launchMode", 1);
            CollectionItemView collectionItemView2 = this.f41697d;
            if (collectionItemView2 != null) {
                bundle.putSerializable("intent_key_add_item_to_playlist", collectionItemView2);
            }
            int i11 = this.f41705y;
            if (i11 != 0) {
                this.f41705y = i11 + 1;
                bundle.putInt("intent_key_fragments_to_pop", i11);
            }
            bundle.putBoolean("intent_key_is_editing_collaboration_playlist", this.f41692L);
            bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.PLAYLISTS.getPosition());
            bundle.putBoolean("intent_key_is_playlist_folder", true);
            aVarD = aVarD2;
        } else {
            aVarD = D(R.id.action_playlist, view, baseActivityK, collectionItemView);
            if (collectionItemView instanceof Playlist) {
                Playlist playlist = (Playlist) collectionItemView;
                aVarD.f12367a.putString("cloudUId", playlist.getCloudLibraryUniversalId());
                boolean zIsFavoritesPlaylist = playlist.isFavoritesPlaylist();
                Bundle bundle2 = aVarD.f12367a;
                bundle2.putBoolean("intent_key_favorite_songs_playlist", zIsFavoritesPlaylist);
                bundle2.putBoolean("query_collaboration_data", playlist.getIsCollaborativeInCatalog());
                bundle2.putBoolean("intent_key_is_playlist_public", playlist.isPublic());
                bundle2.putBoolean("intent_key_is_editing_collaboration_playlist", this.f41692L);
            }
            Bundle bundle3 = aVarD.f12367a;
            if (m0(baseActivityK, collectionItemView)) {
                bundle3.putInt("launchMode", 1);
            } else {
                bundle3.putInt("launchMode", 0);
            }
            bundle3.putBoolean("hasTrackBadges", ((PlaylistCollectionItem) collectionItemView).hasTrackBadges());
        }
        long parentPersistentId = collectionItemView.getParentPersistentId();
        Bundle bundle4 = aVarD.f12367a;
        bundle4.putLong("intent_key_new_playlist_parent_pid", parentPersistentId);
        C(bundle4);
        if (this.f41695b != null) {
            V(view, aVarD);
            return;
        }
        if (this.f41697d != null && collectionItemView.isFolder()) {
            V(view, aVarD);
            return;
        }
        if (!p0()) {
            if (z10) {
                BaseActivity baseActivityK2 = K();
                ArrayList arrayListM = M(collectionItemView, i10, str, str2);
                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                String roomUrl = collectionItemView.getRoomUrl();
                if (roomUrl == null) {
                    roomUrl = collectionItemView.getUrl();
                }
                HashMap map = new HashMap();
                map.put("navigateTo", collectionItemView.getTitle());
                com.apple.android.music.metrics.b.t(baseActivityK2, ClickEvent.ClickTargetType.playlist, ClickEvent.ClickActionType.NAVIGATE, collectionItemView.getId(), roomUrl, arrayListM, map);
            } else {
                BaseActivity baseActivityK3 = K();
                ArrayList arrayListM2 = M(collectionItemView, i10, str, str2);
                Map<String, Object> map2 = this.f41699f;
                com.apple.android.music.metrics.b bVar2 = com.apple.android.music.metrics.b.INSTANCE;
                com.apple.android.music.metrics.b.D(baseActivityK3, collectionItemView, arrayListM2, collectionItemView.getId(), clickTargetType, map2);
            }
        }
        V(view, aVarD);
    }

    public final void X(MediaEntity mediaEntity) {
        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
        com.apple.android.music.metrics.b.P(K(), collectionItemView);
        com.apple.android.music.player.L0.b(this.f41704x, K(), collectionItemView);
    }

    public final void Y(MediaEntity mediaEntity, String str, boolean z10) {
        CollectionItemView collectionItemView;
        int i10 = 0;
        if (mediaEntity == null || (collectionItemView = mediaEntity.toCollectionItemView(null)) == null || K() == null || !(collectionItemView instanceof BaseContentItem)) {
            return;
        }
        if (collectionItemView.isDownloaded() && MediaTransferService.f49220f == MediaTransferService.b.ONGOING) {
            BaseActivity baseActivityK = K();
            C3368b.c cVar = new C3368b.c();
            cVar.f40223a = K().getResources().getString(R.string.move_offline_assets_while_removing_alert_title);
            cVar.f40224b = MediaTransferService.f49219e == com.apple.android.music.download.g.SDCARD ? K().getResources().getString(R.string.move_offline_assets_to_sdcard_while_removing_alert_message) : K().getResources().getString(R.string.move_offline_assets_to_device_while_removing_alert_message);
            baseActivityK.l0(cVar);
            return;
        }
        if (collectionItemView.isDownloaded()) {
            BasePlaybackItem basePlaybackItem = collectionItemView instanceof BasePlaybackItem ? (BasePlaybackItem) collectionItemView : null;
            if (basePlaybackItem != null && basePlaybackItem.getPlaybackEndpointType() == 2) {
                C3413e.C0(null, K(), (BaseContentItem) collectionItemView, true);
                return;
            }
            if (!z10) {
                com.apple.android.music.metrics.b.N(K(), collectionItemView);
                F9.o.y(K(), (BaseContentItem) collectionItemView, str);
                return;
            }
            BaseActivity baseActivityK2 = K();
            BaseContentItem baseContentItem = (BaseContentItem) collectionItemView;
            ArrayList<C3368b.d> arrayList = new ArrayList<>(3);
            String string = baseActivityK2.getString(C3427s.a(R.string.unfavorite_or_delete_from_medialibrary_confirmation_dialog_message, R.string.unfavorite_or_delete_from_medialibrary_confirmation_dialog_message_playlists, R.string.unfavorite_or_delete_from_medialibrary_confirmation_dialog_message_favorites, R.string.unfavorite_or_delete_from_medialibrary_confirmation_dialog_message_favorites_playlists));
            C3368b.e eVar = C3368b.e.VERTICAL;
            arrayList.add(new C3368b.d(baseActivityK2.getString(R.string.undo_favorite_item), new ViewOnClickListenerC3410b(baseActivityK2, i10, baseContentItem)));
            C3368b.d dVar = new C3368b.d(baseActivityK2.getString(R.string.delete_from_library), new ViewOnClickListenerC3411c(baseActivityK2, i10, baseContentItem));
            dVar.f40231c = Integer.valueOf(baseActivityK2.getColor(R.color.system_red));
            arrayList.add(dVar);
            C3368b.c cVarD = I6.P.d(arrayList, new C3368b.d(baseActivityK2.getString(R.string.cancel), null));
            cVarD.f40224b = string;
            cVarD.f40225c = arrayList;
            cVarD.f40226d = true;
            if (eVar != null) {
                cVarD.f40228f = eVar;
            }
            baseActivityK2.l0(cVarD);
        }
    }

    public final void Z(M9.s.a aVar, CollectionItemView collectionItemView, View view) {
        if (this.f41695b != null) {
            V(view, aVar);
            return;
        }
        BaseActivity baseActivityK = K();
        ArrayList arrayListL = L(0, collectionItemView);
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        String roomUrl = collectionItemView.getRoomUrl();
        if (roomUrl == null) {
            roomUrl = collectionItemView.getUrl();
        }
        com.apple.android.music.metrics.b.t(baseActivityK, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, collectionItemView.getTitle(), roomUrl, arrayListL, ClickEvent.ClickActionDetail.SEE_ALL.getActionDetail());
        V(view, aVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:243:0x050f  */
    /* JADX WARN: Code duplicated, block: B:253:0x0533  */
    /* JADX WARN: Code duplicated, block: B:83:0x0110  */
    public final void a0(CollectionItemView collectionItemView, View view, int i10, com.apple.android.music.common.actionsheet.J j10) {
        String str;
        View view2;
        ClickEvent.ClickTargetType clickTargetType;
        int i11;
        r rVar;
        int i12;
        CollectionItemView artist;
        String metricPageContext;
        boolean z10;
        boolean z11;
        String id2;
        String id3;
        String str2;
        Pair[] pairArr;
        Pair pair;
        CollectionItemView sourceItem = collectionItemView;
        if (sourceItem instanceof ItemWrapper) {
            sourceItem = ((ItemWrapper) sourceItem).getSourceItem();
        }
        CollectionItemView collectionItemView2 = sourceItem;
        HashMap map = null;
        bundleD = null;
        Bundle bundleD = null;
        map = null;
        String str3 = j10 != null ? j10.f40802g : null;
        P(K());
        if (collectionItemView2 != null) {
            ClickEvent.ClickTargetType clickTargetType2 = (view == null || !(view.getTag(R.id.metrics_target_type) instanceof ClickEvent.ClickTargetType)) ? null : (ClickEvent.ClickTargetType) view.getTag(R.id.metrics_target_type);
            String targetName = clickTargetType2 != null ? clickTargetType2.getTargetName() : null;
            int contentType = collectionItemView2.getContentType();
            if (contentType != 26) {
                if (contentType != 27 && contentType != 30) {
                    if (contentType != 31) {
                        if (contentType == 33) {
                            i12 = 0;
                        } else {
                            if (contentType == 40) {
                                if (!TextUtils.isEmpty(collectionItemView2.getPieceId())) {
                                    C5107c.f60731a.getClass();
                                    C5107c.f().h(C5107c.f60723S, Boolean.TRUE);
                                    InappNotificationsDB.getInstance(K()).setBannerSetClicked(collectionItemView2.getPieceId());
                                }
                                if (!TextUtils.isEmpty(collectionItemView2.getUrl())) {
                                    collectionItemView2.getUrl();
                                    C4137a.C0614a.a().c(collectionItemView2.getUrl(), new a(view));
                                }
                                String str4 = collectionItemView2.getReason() == TemplateParameters.DisplayStyle.WARNING.getDisplayStyle() ? "errorBanner" : "upsellBanner";
                                HashMap map2 = new HashMap();
                                map2.put("navigateTo", collectionItemView2.getDescription());
                                com.apple.android.music.metrics.b.t(K(), ClickEvent.ClickTargetType.banner, ClickEvent.ClickActionType.NAVIGATE, str4, collectionItemView2.getUrl(), null, map2);
                                return;
                            }
                            if (contentType != 42) {
                                if (contentType != 45) {
                                    if (contentType != 52) {
                                        if (contentType == 57) {
                                            ClickEvent.ClickTargetType clickTargetType3 = clickTargetType2;
                                            String str5 = str3;
                                            Bundle bundleB = F9.f.b(R.id.concert_details, "intent_destination_id");
                                            bundleB.putString("adamId", collectionItemView2.getId());
                                            Concert concert = (Concert) collectionItemView2;
                                            bundleB.putString("artist", concert.getArtistId());
                                            if (str5 != null) {
                                                bundleB.putString("intent_key_recommendation_id", str5);
                                            }
                                            M9.p.o(view, bundleB.getInt("intent_destination_id", R.id.destination_none), bundleB);
                                            if (!(collectionItemView2 instanceof Concert) || (artist = concert.getArtist()) == null) {
                                                return;
                                            }
                                            com.apple.android.music.metrics.b.D(K(), collectionItemView2, M(collectionItemView2, i10, targetName, str5), artist.getId(), clickTargetType3, this.f41699f);
                                            return;
                                        }
                                        if (contentType != 36) {
                                            if (contentType != 37) {
                                                switch (contentType) {
                                                    case 0:
                                                        if ((collectionItemView2 instanceof p013ab.d) && !p202ja.T0.b()) {
                                                            new HashMap().put("title", collectionItemView2.getLabel());
                                                            com.apple.android.music.metrics.b.u(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "SocialProfile", null, null, null, null, null);
                                                            BaseActivity baseActivityK = K();
                                                            if (baseActivityK != null) {
                                                                BaseActivity baseActivityK2 = K();
                                                                if (baseActivityK2 != null && (metricPageContext = baseActivityK2.getMetricPageContext()) != null) {
                                                                    bundleD = F9.g.d(Event.PAGE_CONTEXT, metricPageContext);
                                                                }
                                                                M9.p.b(baseActivityK, R.id.social_onboarding_profile_setup, bundleD);
                                                            }
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                    case 2:
                                                        break;
                                                    case 3:
                                                    case 5:
                                                        str = str3;
                                                        view2 = view;
                                                        clickTargetType = clickTargetType2;
                                                        i11 = i10;
                                                        rVar = this;
                                                        if (rVar.f41695b != null) {
                                                            if (!rVar.p0()) {
                                                                BaseActivity baseActivityK3 = rVar.K();
                                                                ArrayList arrayListM = rVar.M(collectionItemView2, i11, targetName, str);
                                                                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                                                                com.apple.android.music.metrics.b.D(baseActivityK3, collectionItemView2, arrayListM, collectionItemView2.getId(), clickTargetType, null);
                                                                collectionItemView2 = collectionItemView2;
                                                            }
                                                            if (str != null) {
                                                                collectionItemView2.setRecommendationId(str);
                                                            }
                                                            V(view2, rVar.H(i11, view2, rVar.K(), collectionItemView2));
                                                        }
                                                        break;
                                                    case 4:
                                                        String str6 = str3;
                                                        if (str6 != null) {
                                                            collectionItemView2.setRecommendationId(str6);
                                                        }
                                                        W(collectionItemView2, i10, false, targetName, clickTargetType2, view, str6);
                                                        break;
                                                    case 6:
                                                        String str7 = str3;
                                                        if (collectionItemView2.getId() != null) {
                                                            if (this.f41695b == null) {
                                                                ArrayList arrayListM2 = M(collectionItemView2, i10, targetName, str7);
                                                                if (view == null || view.getTag(R.id.metrics_action_context) == null || !(view.getTag(R.id.metrics_action_context) instanceof String)) {
                                                                    BaseActivity baseActivityK4 = K();
                                                                    Map<String, Object> map3 = this.f41699f;
                                                                    com.apple.android.music.metrics.b bVar2 = com.apple.android.music.metrics.b.INSTANCE;
                                                                    com.apple.android.music.metrics.b.D(baseActivityK4, collectionItemView2, arrayListM2, collectionItemView2.getId(), clickTargetType2, map3);
                                                                } else {
                                                                    String roomUrl = collectionItemView2.getRoomUrl() != null ? collectionItemView2.getRoomUrl() : collectionItemView2.getUrl();
                                                                    HashMap map4 = new HashMap();
                                                                    map4.put("navigateTo", collectionItemView2.getTitle());
                                                                    String strB = com.apple.android.music.utils.L0.b(K(), collectionItemView2.getContentType());
                                                                    if (!TextUtils.isEmpty(strB)) {
                                                                        map4.put("kind", strB);
                                                                    }
                                                                    BaseActivity baseActivityK5 = K();
                                                                    if (clickTargetType2 == null) {
                                                                        clickTargetType2 = ClickEvent.ClickTargetType.shelfItem;
                                                                    }
                                                                    com.apple.android.music.metrics.b.u(baseActivityK5, clickTargetType2, ClickEvent.ClickActionType.NAVIGATE, collectionItemView2.getId(), roomUrl, arrayListM2, map4, null, (String) view.getTag(R.id.metrics_action_context));
                                                                }
                                                            }
                                                            BaseActivity baseActivityK6 = K();
                                                            if (collectionItemView2 instanceof ArtistCollectionItem) {
                                                                String artistId = ((ArtistCollectionItem) collectionItemView2).getArtistId();
                                                                ComponentCallbacksC2867o componentCallbacksC2867oJ = M9.p.j(baseActivityK6);
                                                                if ((componentCallbacksC2867oJ instanceof GenericProfileFragment) && (id3 = ((GenericProfileFragment) componentCallbacksC2867oJ).getVm().getId()) != null && id3.equals(artistId)) {
                                                                    z10 = true;
                                                                } else {
                                                                    z10 = false;
                                                                }
                                                            } else {
                                                                z10 = false;
                                                            }
                                                            if (collectionItemView2 instanceof CuratorCollectionItem) {
                                                                String id4 = collectionItemView2.getId();
                                                                ComponentCallbacksC2867o componentCallbacksC2867oJ2 = M9.p.j(baseActivityK6);
                                                                z11 = (componentCallbacksC2867oJ2 instanceof GenericProfileFragment) && (id2 = ((GenericProfileFragment) componentCallbacksC2867oJ2).getVm().getId()) != null && id2.equals(id4);
                                                            }
                                                            if (!z10 && !z11) {
                                                                V(view, F(R.id.artist_fragment, view, K(), collectionItemView2));
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                    case 7:
                                                    case 8:
                                                        String str8 = str3;
                                                        Bundle bundle = D(R.id.library_details_fragment, view, K(), collectionItemView2).f12367a;
                                                        bundle.putInt("intent_destination_id", R.id.library_details_fragment);
                                                        bundle.putInt("intent_key_library_detail_pagetype_position", collectionItemView2.getContentType() != 7 ? LibrarySections.ALBUMS.getPosition() : LibrarySections.COMPOSERS.getPosition());
                                                        bundle.putBoolean("intent_key_ignore_downloadd_mode", l0());
                                                        bundle.putBoolean("intent_key_show_albums", true);
                                                        bundle.putInt("intent_key_show_albums_for_type", collectionItemView2.getContentType());
                                                        bundle.putString("intent_key_library_detail_title", collectionItemView2.getTitle());
                                                        if (p0()) {
                                                            str2 = "intent_destination_id";
                                                        } else {
                                                            BaseActivity baseActivityK7 = K();
                                                            ArrayList arrayListM3 = M(collectionItemView2, i10, targetName, str8);
                                                            com.apple.android.music.metrics.b bVar3 = com.apple.android.music.metrics.b.INSTANCE;
                                                            str2 = "intent_destination_id";
                                                            com.apple.android.music.metrics.b.D(baseActivityK7, collectionItemView2, arrayListM3, collectionItemView2.getId(), clickTargetType2, null);
                                                        }
                                                        M9.p.o(view, bundle.getInt(str2, R.id.destination_none), bundle);
                                                        break;
                                                    case 9:
                                                        if (this.f41695b == null) {
                                                            if (collectionItemView2 instanceof RadioStation) {
                                                                Object tag = view.getTag(R.id.metrics_action_detail);
                                                                if (tag instanceof p448w2.b) {
                                                                    p448w2.b bVar4 = (p448w2.b) tag;
                                                                    pair = new Pair(bVar4.f80194a, bVar4.f80195b);
                                                                } else if (tag instanceof kotlin.Pair) {
                                                                    kotlin.Pair pair2 = (kotlin.Pair) tag;
                                                                    pair = new Pair(pair2.getFirst(), pair2.getSecond());
                                                                } else if (tag instanceof Pair) {
                                                                    Pair pair3 = (Pair) tag;
                                                                    pair = new Pair(pair3.first, pair3.second);
                                                                } else {
                                                                    pair = null;
                                                                }
                                                                Map<String, Object> map5 = this.f41699f;
                                                                Pair pair4 = (map5 == null || !map5.containsKey("sectionName")) ? null : new Pair("sectionName", this.f41699f.get("sectionName"));
                                                                ArrayList arrayList = new ArrayList();
                                                                if (clickTargetType2 == ClickEvent.ClickTargetType.card) {
                                                                    arrayList.add(new Pair("actionSubType", Y6.a.NAVIGATE.name()));
                                                                } else {
                                                                    RadioStation radioStation = (RadioStation) collectionItemView2;
                                                                    arrayList.add(new Pair("isLive", Boolean.valueOf(radioStation.isLiveEventNow() || radioStation.isLiveRadio())));
                                                                    arrayList.add(new Pair("kind", "radioStation"));
                                                                }
                                                                if (pair != null) {
                                                                    arrayList.add(pair);
                                                                }
                                                                if (pair4 != null) {
                                                                    arrayList.add(pair4);
                                                                }
                                                                Pair[] pairArr2 = new Pair[arrayList.size()];
                                                                arrayList.toArray(pairArr2);
                                                                pairArr = pairArr2;
                                                            } else {
                                                                pairArr = null;
                                                            }
                                                            String str9 = view.getTag(R.id.metrics_location_heading) instanceof String ? (String) view.getTag(R.id.metrics_location_heading) : null;
                                                            String str10 = view.getTag(R.id.metrics_location_description) instanceof String ? (String) view.getTag(R.id.metrics_location_description) : null;
                                                            if (clickTargetType2 == 0) {
                                                                clickTargetType2 = ClickEvent.ClickTargetType.shelfItem;
                                                            }
                                                            N8.f.a aVar = new N8.f.a();
                                                            aVar.f13263b = true;
                                                            if (str3 != null) {
                                                                collectionItemView2.setRecommendationId(str3);
                                                            }
                                                            com.apple.android.music.player.L0.F(aVar.a(), K(), clickTargetType2, collectionItemView2, null, N(collectionItemView2, i10, clickTargetType2.getTargetName(), str9, str10, str3), pairArr);
                                                        }
                                                        break;
                                                    case 10:
                                                        if (collectionItemView2.getId() != null) {
                                                            if (this.f41695b == null && !p0()) {
                                                                BaseActivity baseActivityK8 = K();
                                                                ArrayList arrayListM4 = M(collectionItemView2, i10, targetName, str3);
                                                                com.apple.android.music.metrics.b bVar5 = com.apple.android.music.metrics.b.INSTANCE;
                                                                com.apple.android.music.metrics.b.D(baseActivityK8, collectionItemView2, arrayListM4, collectionItemView2.getId(), clickTargetType2, null);
                                                            }
                                                            V(view, F(R.id.curator_label_fragment, view, K(), collectionItemView2));
                                                            break;
                                                        }
                                                        break;
                                                    case 11:
                                                        break;
                                                    case 12:
                                                        if (collectionItemView2.getId() != null) {
                                                            if (!p0()) {
                                                                BaseActivity baseActivityK9 = K();
                                                                ArrayList arrayListM5 = M(collectionItemView2, i10, targetName, str3);
                                                                com.apple.android.music.metrics.b bVar6 = com.apple.android.music.metrics.b.INSTANCE;
                                                                com.apple.android.music.metrics.b.D(baseActivityK9, collectionItemView2, arrayListM5, collectionItemView2.getId(), clickTargetType2, null);
                                                            }
                                                            V(view, F(R.id.curator_label_fragment, view, K(), collectionItemView2));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        switch (contentType) {
                                                            case 15:
                                                                if (collectionItemView2.getUrl() != null && !collectionItemView2.getUrl().isEmpty()) {
                                                                    M9.s.a aVarA = c1.a(K(), Uri.parse(collectionItemView2.getUrl()), true);
                                                                    Bundle bundle2 = aVarA.f12367a;
                                                                    if (!bundle2.getBoolean("is_store_page_intent", false)) {
                                                                        Uri uri = Uri.parse(collectionItemView2.getUrl());
                                                                        Bundle bundle3 = new Bundle();
                                                                        c1.f51239a.b(uri, bundle3);
                                                                        if (bundle3.getInt("page_code", -1) == 27) {
                                                                            BaseActivity baseActivityK10 = K();
                                                                            ArrayList arrayListM6 = M(collectionItemView2, i10, targetName, str3);
                                                                            com.apple.android.music.metrics.b bVar7 = com.apple.android.music.metrics.b.INSTANCE;
                                                                            String roomUrl2 = collectionItemView2.getRoomUrl();
                                                                            if (roomUrl2 == null) {
                                                                                roomUrl2 = collectionItemView2.getUrl();
                                                                            }
                                                                            String str11 = roomUrl2;
                                                                            HashMap map6 = new HashMap();
                                                                            map6.put("navigateTo", collectionItemView2.getTitle());
                                                                            com.apple.android.music.metrics.b.t(baseActivityK10, ClickEvent.ClickTargetType.menuItem, ClickEvent.ClickActionType.NAVIGATE, collectionItemView2.getTitle(), str11, arrayListM6, map6);
                                                                        } else {
                                                                            Object tag2 = view.getTag(R.id.metrics_action_detail);
                                                                            HashMap map7 = new HashMap();
                                                                            if (tag2 instanceof p448w2.b) {
                                                                                p448w2.b bVar8 = (p448w2.b) tag2;
                                                                                map7.put(bVar8.f80194a.toString(), bVar8.f80195b);
                                                                            } else if (tag2 instanceof kotlin.Pair) {
                                                                                kotlin.Pair pair5 = (kotlin.Pair) tag2;
                                                                                map7.put(pair5.getFirst().toString(), pair5.getSecond());
                                                                            } else if (tag2 instanceof Pair) {
                                                                                Pair pair6 = (Pair) tag2;
                                                                                map7.put(pair6.first.toString(), pair6.second);
                                                                            }
                                                                            Object tag3 = view.getTag(R.id.metrics_target_id);
                                                                            com.apple.android.music.metrics.b.D(K(), collectionItemView2, M(collectionItemView2, i10, targetName, str3), tag3 instanceof String ? (String) tag3 : null, clickTargetType2, map7);
                                                                        }
                                                                        bundle2.putString("titleOfPage", collectionItemView2.getTitle());
                                                                        if (str3 != null) {
                                                                            bundle2.putString(MediaEntity.KEY_RECOMMENDATION_ID, str3);
                                                                        }
                                                                        V(view, aVarA);
                                                                    } else {
                                                                        BaseActivity baseActivityK11 = K();
                                                                        if (baseActivityK11 != null) {
                                                                            M9.p.b(baseActivityK11, R.id.store_page_fragment_dialog, bundle2);
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                                break;
                                                            case 16:
                                                                if (collectionItemView2 instanceof Link) {
                                                                    String feature = ((Link) collectionItemView2).getFeature();
                                                                    Uri uri2 = Uri.parse(collectionItemView2.getUrl());
                                                                    String host = uri2.getHost();
                                                                    String path = uri2.getPath();
                                                                    boolean z12 = (feature == null || feature.isEmpty() || !feature.equalsIgnoreCase(com.apple.android.music.mediaapi.models.Link.FEATURE_REPLAY)) ? false : true;
                                                                    boolean z13 = host != null && host.contains("replay.music.apple.com");
                                                                    z11 = path != null && path.contains("concerts");
                                                                    if (z11) {
                                                                        clickTargetType2 = ClickEvent.ClickTargetType.category;
                                                                        targetName = "categoryBrick";
                                                                    }
                                                                    p200j8.w.c();
                                                                    BagConfig bagConfig = this.f41703k;
                                                                    if (bagConfig != null && bagConfig.getIsReplayInAppWebViewEnabled() && (z12 || z13)) {
                                                                        if (A.b.g()) {
                                                                            Qb.a.f15781a.getClass();
                                                                            if (Qb.a.j()) {
                                                                                Bundle bundleB2 = F9.f.b(R.id.replay_in_app_fragment, "intent_destination_id");
                                                                                M9.p.o(view, bundleB2.getInt("intent_destination_id", R.id.destination_none), bundleB2);
                                                                            } else {
                                                                                p248lh.b.b().f(new CommerceUIPageEventPayload("subscribe", null, null));
                                                                            }
                                                                        } else {
                                                                            p248lh.b.b().f(new CommerceUIPageEventPayload("subscribe", null, null));
                                                                        }
                                                                        BaseActivity baseActivityK12 = K();
                                                                        ArrayList arrayListM7 = M(collectionItemView2, i10, targetName, str3);
                                                                        Map<String, Object> map8 = this.f41699f;
                                                                        com.apple.android.music.metrics.b bVar9 = com.apple.android.music.metrics.b.INSTANCE;
                                                                        com.apple.android.music.metrics.b.D(baseActivityK12, collectionItemView2, arrayListM7, collectionItemView2.getId(), clickTargetType2, map8);
                                                                    } else {
                                                                        ClickEvent.ClickTargetType clickTargetType4 = clickTargetType2;
                                                                        if (z11 && p200j8.w.c()) {
                                                                            p200j8.w.b(view, collectionItemView2.getUrl());
                                                                            BaseActivity baseActivityK13 = K();
                                                                            ArrayList arrayListM8 = M(collectionItemView2, i10, targetName, str3);
                                                                            Map<String, Object> map9 = this.f41699f;
                                                                            com.apple.android.music.metrics.b bVar10 = com.apple.android.music.metrics.b.INSTANCE;
                                                                            com.apple.android.music.metrics.b.D(baseActivityK13, collectionItemView2, arrayListM8, collectionItemView2.getId(), clickTargetType4, map9);
                                                                        } else {
                                                                            BaseActivity activity = K();
                                                                            C3836e c3836e = C3836e.f45607a;
                                                                            kotlin.jvm.internal.l.g(activity, "activity");
                                                                            C3836e.c(uri2, activity, null, 12);
                                                                            BaseActivity baseActivityK14 = K();
                                                                            ArrayList arrayListM9 = M(collectionItemView2, i10, targetName, str3);
                                                                            Map<String, Object> map10 = this.f41699f;
                                                                            com.apple.android.music.metrics.b bVar11 = com.apple.android.music.metrics.b.INSTANCE;
                                                                            com.apple.android.music.metrics.b.D(baseActivityK14, collectionItemView2, arrayListM9, collectionItemView2.getId(), clickTargetType4, map10);
                                                                        }
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                return;
                                            }
                                        }
                                    }
                                    if (!p0()) {
                                        HashMap map11 = new HashMap();
                                        map11.put("navigateTo", collectionItemView2.getSocialProfileFollowStatus().toString());
                                        com.apple.android.music.metrics.b.t(K(), ClickEvent.ClickTargetType.circle, ClickEvent.ClickActionType.NAVIGATE, null, null, null, map11);
                                    }
                                    Bundle bundleB3 = F9.f.b(R.id.action_social_profile, "intent_destination_id");
                                    bundleB3.putString("key_profile_id", collectionItemView2.getId());
                                    bundleB3.putString("titleOfPage", collectionItemView2.getTitle());
                                    M9.p.o(view, bundleB3.getInt("intent_destination_id", R.id.destination_none), bundleB3);
                                    return;
                                }
                                V(view, D(R.id.curator_label_fragment, view, K(), collectionItemView2));
                                return;
                            }
                        }
                    }
                    String str12 = str3;
                    if (this.f41695b == null) {
                        K();
                        h0(collectionItemView2);
                        Pair<String, Object>[] pairArrB = B(view);
                        Z6.f fVar = this.f41694a;
                        if (fVar != null && fVar.getItemCount() >= 1) {
                            if (pairArrB == null || pairArrB.length <= 0) {
                                com.apple.android.music.player.L0.v(this.f41694a, collectionItemView2, K(), str12, M(collectionItemView2, i10, targetName, str12), new Pair[0]);
                                return;
                            } else {
                                com.apple.android.music.player.L0.v(this.f41694a, collectionItemView2, K(), str12, M(collectionItemView2, i10, targetName, str12), pairArrB);
                                return;
                            }
                        }
                        if (str12 != null) {
                            collectionItemView2.setRecommendationId(str12);
                        }
                        if (pairArrB == null || pairArrB.length <= 0) {
                            com.apple.android.music.player.L0.t(collectionItemView2, K(), p0(), M(collectionItemView2, i10, targetName, str12), new Pair[0]);
                            return;
                        } else {
                            com.apple.android.music.player.L0.t(collectionItemView2, K(), p0(), M(collectionItemView2, i10, targetName, str12), pairArrB);
                            return;
                        }
                    }
                    return;
                }
                i12 = 0;
                if (!p0()) {
                    Pair<String, Object>[] pairArrB2 = B(view);
                    if (pairArrB2 != null && pairArrB2.length > 0) {
                        map = new HashMap();
                        int length = pairArrB2.length;
                        while (i12 < length) {
                            Pair<String, Object> pair7 = pairArrB2[i12];
                            if (pair7 != null) {
                                map.put((String) pair7.first, pair7.second);
                            }
                            i12++;
                        }
                    }
                    HashMap map12 = map;
                    BaseActivity baseActivityK15 = K();
                    ArrayList arrayListM10 = M(collectionItemView2, i10, targetName, str3);
                    com.apple.android.music.metrics.b bVar12 = com.apple.android.music.metrics.b.INSTANCE;
                    com.apple.android.music.metrics.b.D(baseActivityK15, collectionItemView2, arrayListM10, collectionItemView2.getId(), clickTargetType2, map12);
                    collectionItemView2 = collectionItemView2;
                }
                if (str3 != 0) {
                    collectionItemView2.setRecommendationId(str3);
                }
                V(r6, D(R.id.shows_fragment, r6, K(), collectionItemView2));
                return;
            }
            str = str3;
            view2 = view;
            clickTargetType = clickTargetType2;
            i11 = i10;
            rVar = this;
            if (!rVar.p0()) {
                BaseActivity baseActivityK16 = rVar.K();
                ArrayList arrayListM11 = rVar.M(collectionItemView2, i11, targetName, str);
                Map<String, Object> map13 = rVar.f41699f;
                com.apple.android.music.metrics.b bVar13 = com.apple.android.music.metrics.b.INSTANCE;
                com.apple.android.music.metrics.b.D(baseActivityK16, collectionItemView2, arrayListM11, collectionItemView2.getId(), clickTargetType, map13);
                collectionItemView2 = collectionItemView2;
            }
            if (collectionItemView2 instanceof AlbumCollectionItem) {
                AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) collectionItemView2;
                ComponentCallbacksC2867o componentCallbacksC2867oJ3 = M9.p.j(rVar.K());
                if (componentCallbacksC2867oJ3 instanceof AlbumFragment) {
                    String id5 = ((AlbumFragment) componentCallbacksC2867oJ3).w1().getId();
                    String id6 = albumCollectionItem.getId();
                    if (id5 != null && id5.equals(id6)) {
                        return;
                    }
                }
            }
            if (str != null) {
                collectionItemView2.setRecommendationId(str);
            }
            V(view2, rVar.H(i11, view2, rVar.K(), collectionItemView2));
        }
    }

    @Override // com.apple.android.music.common.R0
    public void b(View view, CollectionItemView collectionItemView) {
        c0(collectionItemView, view, null);
    }

    public final boolean b0(CollectionItemView collectionItemView, int i10, com.apple.android.music.common.actionsheet.J j10) {
        if (collectionItemView instanceof ItemWrapper) {
            collectionItemView = ((ItemWrapper) collectionItemView).getSourceItem();
        }
        CollectionItemView collectionItemView2 = collectionItemView;
        if (collectionItemView2 == null || !o0(collectionItemView2) || K() == null || this.f41695b != null) {
            return false;
        }
        s0(K(), collectionItemView2, this.f41702j, i10, j10);
        return true;
    }

    @Override // com.apple.android.music.common.R0.a
    public PlayerMainFragment.l c() {
        return null;
    }

    public final void c0(CollectionItemView collectionItemView, View view, Integer num) {
        if (collectionItemView != null) {
            int contentType = collectionItemView.getContentType();
            if (contentType != 1 && contentType != 2) {
                if (contentType == 9) {
                    BaseActivity context = K();
                    com.apple.android.music.player.L0 l10 = com.apple.android.music.player.L0.f45981a;
                    kotlin.jvm.internal.l.g(context, "context");
                    com.apple.android.music.player.L0.G(context, collectionItemView, false);
                    return;
                }
                if (contentType != 14 && contentType != 27 && contentType != 36 && contentType != 42 && contentType != 30 && contentType != 31) {
                    com.apple.android.music.player.L0.q(F9.a.f4102h, K(), collectionItemView);
                    return;
                }
            }
            K();
            h0(collectionItemView);
            Object tag = view.getTag(R.id.metrics_kind);
            Pair[] pairArr = tag != null ? new Pair[]{new Pair("kind", tag)} : null;
            ArrayList arrayListL = num != null ? L(num.intValue(), collectionItemView) : null;
            if (pairArr != null) {
                com.apple.android.music.player.L0.t(collectionItemView, K(), p0(), arrayListL, pairArr);
            } else {
                com.apple.android.music.player.L0.t(collectionItemView, K(), p0(), arrayListL, new Pair[0]);
            }
        }
    }

    @Override // p239l7.b
    public final boolean d(int i10) {
        if (this.f41695b != null) {
            CollectionItemView itemAtIndex = this.f41694a.getItemAtIndex(i10);
            if (itemAtIndex instanceof BasePlaybackItem) {
                int playbackEndpointType = ((BasePlaybackItem) itemAtIndex).getPlaybackEndpointType();
                boolean z10 = playbackEndpointType == 2 || playbackEndpointType == 1;
                if (this.f41695b.C() && z10) {
                    itemAtIndex.getTitle();
                    return false;
                }
            }
        }
        return true;
    }

    public final void d0(MediaEntity mediaEntity) {
        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
        com.apple.android.music.metrics.b.Q(K(), collectionItemView);
        BaseActivity context = K();
        F9.a aVar = this.f41704x;
        com.apple.android.music.player.L0 l10 = com.apple.android.music.player.L0.f45981a;
        kotlin.jvm.internal.l.g(context, "context");
        com.apple.android.music.player.L0.C(collectionItemView, context, aVar, 2, null);
    }

    public final void e0(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
        if (mediaEntity2 == null) {
            return;
        }
        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
        CollectionItemView container = mediaEntity2.toCollectionItemView(null, false);
        com.apple.android.music.metrics.b.Q(K(), collectionItemView);
        BaseActivity context = K();
        F9.a aVar = this.f41704x;
        com.apple.android.music.player.L0 l10 = com.apple.android.music.player.L0.f45981a;
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(context, "context");
        com.apple.android.music.player.L0.f45981a.getClass();
        if (com.apple.android.music.player.L0.i(collectionItemView) && com.apple.android.music.player.L0.e(null, collectionItemView)) {
            C1699g.c(com.apple.android.music.player.L0.O(context), null, null, new com.apple.android.music.player.S0(collectionItemView, context, container, aVar, null), 3);
        }
    }

    @Override // com.apple.android.music.common.R0
    public final void f(View view, CollectionItemView collectionItemView) {
        s(0, view, collectionItemView);
    }

    public final void f0(BaseShow baseShow, BaseActivity baseActivity, View view) {
        Bundle bundle = D(R.id.library_details_fragment, view, baseActivity, baseShow).f12367a;
        bundle.putString("intent_key_library_detail_title", baseShow.getTitle());
        bundle.putBoolean("intent_key_show_albums", true);
        bundle.putInt("intent_key_show_albums_for_type", 26);
        if (baseShow instanceof TvSeason) {
            bundle.putString("intent_key_library_see_more_title", baseShow.getArtistName());
        }
        bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.SHOWS.getPosition());
        M9.p.o(view, bundle.getInt("intent_destination_id", R.id.destination_none), bundle);
    }

    public final void g0(CollectionItemView collectionItemView, BaseActivity baseActivity, boolean z10, View view) {
        new LibraryQueryHelper(z10).getShowSeasons(collectionItemView.getPersistentId()).i(p502yh.a.a()).j(new C2858f(this, baseActivity, view, collectionItemView), F9.o.e());
    }

    @Override // com.apple.android.music.common.R0
    public void h(View view) {
        if (view.getId() == R.id.subscription_upsell_button) {
            boolean zE = C5107c.e();
            boolean z10 = a1.b() > 0;
            if (zE || z10) {
                p248lh.b.b().f(new ShowStorePageEvent());
            } else {
                p248lh.b.b().f(new CommerceUIPageEventPayload("subscribe", "", "banner"));
            }
            com.apple.android.music.metrics.b.t(K(), ClickEvent.ClickTargetType.headerItem, ClickEvent.ClickActionType.NAVIGATE, "FUSE.UpsellBanner.Subscribe", null, null, null);
        }
    }

    public void i0(Z6.f fVar) {
        this.f41694a = fVar;
    }

    public final void j0(final Context context, final CollectionItemView collectionItemView, final String str, final String str2) {
        String strO = O(collectionItemView);
        if (strO == null || strO.isEmpty()) {
            W7.c.a(context, collectionItemView, true).a(new Dh.e() { // from class: com.apple.android.music.common.j
                @Override // Dh.e
                public final void accept(Object obj) {
                    String str3 = (String) obj;
                    r rVar = this.f41638a;
                    rVar.getClass();
                    if (str3 != null) {
                        CollectionItemView collectionItemView2 = collectionItemView;
                        collectionItemView2.setUrl(str3);
                        rVar.j0(context, collectionItemView2, str, str2);
                    }
                }
            }, new D0().a());
            return;
        }
        if (collectionItemView.getContentType() != 3 && collectionItemView.getContentType() != 4 && collectionItemView.getContentType() != 1 && collectionItemView.getContentType() != 36) {
            J(collectionItemView).j(new Dh.e() { // from class: com.apple.android.music.common.l
                @Override // Dh.e
                public final void accept(Object obj) {
                    Intent intent = (Intent) obj;
                    r rVar = this.f41653a;
                    rVar.getClass();
                    Intent intentCreateChooser = Intent.createChooser(intent, str);
                    intentCreateChooser.addFlags(268435456);
                    Context context2 = context;
                    if (intent.resolveActivity(context2.getPackageManager()) != null) {
                        String str3 = str2;
                        if (str3 != null) {
                            com.apple.android.music.metrics.b.L(rVar.K(), str3);
                        } else {
                            com.apple.android.music.metrics.b.M(rVar.K());
                        }
                        context2.startActivity(intentCreateChooser);
                    }
                }
            }, Fh.a.f4432e);
            return;
        }
        com.apple.android.music.common.actionsheet.U u9 = new com.apple.android.music.common.actionsheet.U();
        Bundle bundle = new Bundle();
        bundle.putSerializable("BUNDLE_KEY_ITEM", collectionItemView);
        bundle.putString("BUNDLE_KEY_TITLE", str);
        u9.setArguments(bundle);
        u9.show(I().M(), "ShareSheet");
    }

    @Override // com.apple.android.music.common.R0.a
    public final void k(int i10, CollectionItemView collectionItemView) {
        ArrayList<R0.a> arrayList = this.f41700g;
        if (arrayList != null) {
            for (R0.a aVar : arrayList) {
                if (aVar != null) {
                    aVar.k(i10, collectionItemView);
                }
            }
        }
    }

    public final void k0(Context context, CollectionItemView collectionItemView, int i10, Bundle bundle) {
        Qb.a.f15781a.getClass();
        if (!Qb.a.h() || !(collectionItemView instanceof PlaybackItem) || !((PlaybackItem) collectionItemView).hasLyrics()) {
            try {
                J(collectionItemView).j(new C2857e(this, context), Fh.a.f4432e);
                return;
            } catch (Exception unused) {
                androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(context);
                aVar.a(R.string.unable_to_share_lyrics);
                aVar.setPositiveButton(R.string.ok, null).d();
                return;
            }
        }
        ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = new ShareLyricsActionSheetFragment();
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putSerializable("BUNDLE_KEY_ITEM", collectionItemView);
        bundle2.putInt("BUNDLE_INITIAL_SELECTED_LINE", i10);
        shareLyricsActionSheetFragment.setArguments(bundle2);
        shareLyricsActionSheetFragment.show(I().M(), ShareLyricsActionSheetFragment.class.getSimpleName());
    }

    @Override // com.apple.android.music.common.R0
    public final void l(R0.a aVar) {
        if (this.f41700g == null) {
            this.f41700g = new ArrayList();
        }
        this.f41700g.add(aVar);
    }

    public boolean l0() {
        return false;
    }

    public boolean m(int i10) {
        if (this.f41695b == null) {
            return false;
        }
        CollectionItemView itemAtIndex = this.f41694a.getItemAtIndex(i10);
        if (this.f41695b == null) {
            return false;
        }
        if (itemAtIndex.getId() == null && itemAtIndex.getPersistentId() == 0) {
            return false;
        }
        boolean zO = this.f41695b.o(itemAtIndex.getId());
        itemAtIndex.toString();
        itemAtIndex.getTitle();
        return zO;
    }

    public boolean m0(BaseActivity baseActivity, CollectionItemView collectionItemView) {
        if (M9.p.k(baseActivity) && collectionItemView.isInLibrary()) {
            return true;
        }
        if ((collectionItemView instanceof PlaylistCollectionItem) && ((PlaylistCollectionItem) collectionItemView).isOwner()) {
            return true;
        }
        if (collectionItemView.isInLibrary()) {
            return collectionItemView.getId() == null || collectionItemView.getId().equals("0");
        }
        return false;
    }

    @Override // com.apple.android.music.common.R0
    public void n(int i10, View view, CollectionItemView collectionItemView) {
        if (collectionItemView instanceof p013ab.d) {
            new HashMap().put("title", ((p013ab.d) collectionItemView).getLabel());
            BaseActivity baseActivityK = K();
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.DISMISS;
            ((p013ab.d) collectionItemView).getClass();
            com.apple.android.music.metrics.b.u(baseActivityK, clickTargetType, clickActionType, "DismissX", null, null, null, null, null);
        }
        ArrayList arrayList = this.f41700g;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((R0.a) it.next()).k(i10, collectionItemView);
            }
        }
    }

    public boolean n0(CollectionItemView collectionItemView) {
        if (com.apple.android.medialibrary.library.a.d0() == null || !((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady()) {
            return false;
        }
        int contentType = collectionItemView.getContentType();
        return contentType == 3 || contentType == 4 || contentType == 1 || contentType == 36 || contentType == 2 || contentType == 27 || contentType == 30 || contentType == 5;
    }

    public void o(int i10, CollectionItemView collectionItemView) {
        ArrayList<R0.a> arrayList = this.f41700g;
        if (arrayList != null) {
            for (R0.a aVar : arrayList) {
                if (aVar != null) {
                    aVar.o(i10, collectionItemView);
                }
            }
        }
    }

    public final boolean o0(CollectionItemView collectionItemView) {
        if (this.f41695b != null) {
            return false;
        }
        int contentType = collectionItemView.getContentType();
        if (contentType == 14 || contentType == 30 || contentType == 33 || contentType == 42 || contentType == 45 || contentType == 26 || contentType == 27 || contentType == 36 || contentType == 37) {
            return true;
        }
        switch (contentType) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
                return true;
            case 4:
                return !collectionItemView.isFolder();
            default:
                switch (contentType) {
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        return true;
                    default:
                        switch (contentType) {
                            case 55:
                            case 56:
                            case 57:
                                return true;
                            default:
                                return false;
                        }
                }
        }
    }

    @Override // com.apple.android.music.common.R0
    public final void p(Map<String, Object> map) {
        this.f41698e = map;
    }

    public boolean p0() {
        return this instanceof h9.a;
    }

    public void q0(ActivityC2871t activityC2871t, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, int i10, boolean z10) {
        r0(activityC2871t, collectionItemView, collectionItemView2, i10, false, z10, false, null);
    }

    @Override // com.apple.android.music.common.R0.a
    public boolean r() {
        return false;
    }

    public final void r0(ActivityC2871t activity, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, int i10, boolean z10, boolean z11, boolean z12, com.apple.android.music.common.actionsheet.J j10) {
        Nj.J0 j11;
        if (z10) {
            U(activity, collectionItemView, collectionItemView2, i10, z11, j10);
            return;
        }
        if (z11) {
            if (collectionItemView.getContentType() == 37 && collectionItemView.getSocialProfileFollowStatus() == SocialProfileStatus.PROFILE_NONE) {
                return;
            }
            p259m8.e eVarB = p259m8.e.b();
            eVarB.getClass();
            D1.v.e().a().dsid();
            (eVarB.f65167a == null ? p259m8.e.a(null).f(eVarB.f65168b).h(new p259m8.d(eVarB, collectionItemView)) : p522zh.m.g(Boolean.valueOf(eVarB.f65167a.contains(collectionItemView.getId())))).i(p502yh.a.a()).j(new C3495v(this, collectionItemView, activity, i10), new D0().a());
            return;
        }
        if (collectionItemView.getSocialProfileFollowStatus() != SocialProfileStatus.PROFILE_SELF && collectionItemView.getContentType() == 37) {
            Xa.h.a aVar = Xa.h.f26124a;
            kotlin.jvm.internal.l.g(activity, "activity");
            Nj.J0 j12 = Xa.h.f26127d;
            if (j12 != null && j12.isActive() && (j11 = Xa.h.f26127d) != null) {
                j11.a(null);
            }
            Xa.h.f26127d = C1699g.c(Xa.h.f26125b, new Xa.f(Nj.D.a.f13561a), null, new Xa.g(collectionItemView, new WeakReference(activity), new WeakReference(this), null), 2);
            return;
        }
        Objects.toString(j10);
        boolean z13 = collectionItemView.getContentType() != 27;
        boolean z14 = j10 != null ? j10.f40804j : false;
        ActionSheetDialogFragment.a aVar2 = new ActionSheetDialogFragment.a(collectionItemView);
        aVar2.f40750b = z13 && !(this instanceof e1);
        aVar2.f40751c = this.f41704x;
        aVar2.f40756h = z12;
        aVar2.f40755g = m0(K(), collectionItemView);
        aVar2.f40753e = collectionItemView2;
        aVar2.f40754f = j10;
        aVar2.f40757i = Q();
        aVar2.f40758j = z14;
        ActionSheetDialogFragment actionSheetDialogFragmentD1 = ActionSheetDialogFragment.d1(aVar2);
        actionSheetDialogFragmentD1.f40740c = this;
        actionSheetDialogFragmentD1.show(activity.M(), "actionsheet");
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null) {
            currentFocus.clearFocus();
        }
    }

    @Override // com.apple.android.music.common.R0
    public boolean s(int i10, View view, CollectionItemView collectionItemView) {
        if (collectionItemView instanceof ItemWrapper) {
            collectionItemView = ((ItemWrapper) collectionItemView).getSourceItem();
        }
        CollectionItemView collectionItemView2 = collectionItemView;
        if (collectionItemView2 == null || !o0(collectionItemView2) || K() == null || this.f41695b != null) {
            return false;
        }
        s0(K(), collectionItemView2, this.f41702j, i10, null);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    public final void s0(BaseActivity baseActivity, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, int i10, com.apple.android.music.common.actionsheet.J j10) {
        boolean z10;
        boolean zN0 = n0(collectionItemView);
        int contentType = collectionItemView.getContentType();
        if (contentType != 6 && contentType != 37) {
            switch (contentType) {
                case 10:
                case 11:
                case 12:
                    z10 = true;
                    break;
                default:
                    z10 = false;
                    break;
            }
        } else {
            z10 = true;
        }
        r0(baseActivity, collectionItemView, collectionItemView2, i10, zN0, z10, false, j10);
    }

    @Override // com.apple.android.music.common.R0
    public void t(View view, CollectionItemView collectionItemView) {
        if (this.f41695b != null) {
            return;
        }
        if (collectionItemView instanceof ItemWrapper) {
            collectionItemView = ((ItemWrapper) collectionItemView).getSourceItem();
        }
        if (com.apple.android.medialibrary.library.a.d0() == null || !((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady()) {
            u0(K());
            return;
        }
        if (com.apple.android.medialibrary.library.a.d0() == null || !((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.h()) {
                return;
            }
            p248lh.b.b().f(new UpsellEvent(collectionItemView));
            return;
        }
        if (collectionItemView instanceof BaseContentItem) {
            if (!collectionItemView.isAvailable()) {
                p248lh.b bVarB = p248lh.b.b();
                collectionItemView.getTitle();
                bVarB.f(new ShowSongRevokedDialogEvent());
                return;
            }
            if (!collectionItemView.isInLibrary()) {
                BaseContentItem baseContentItem = (BaseContentItem) collectionItemView;
                if (!baseContentItem.isDownloading()) {
                    p144gc.d dVarD = p144gc.d.d();
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    Context contextA = AppleMusicApplication.a.a();
                    dVarD.getClass();
                    if (p144gc.d.f(contextA)) {
                        com.apple.android.music.metrics.b.r(K(), collectionItemView);
                        F9.o.a(baseContentItem, K());
                        return;
                    } else {
                        p144gc.d dVarD2 = p144gc.d.d();
                        BaseActivity baseActivityK = K();
                        dVarD2.getClass();
                        p144gc.d.i(baseActivityK);
                        return;
                    }
                }
            }
            if (!collectionItemView.isDownloaded()) {
                BaseActivity context = K();
                BaseContentItem downloadItem = (BaseContentItem) collectionItemView;
                com.apple.android.music.download.controller.a aVar = com.apple.android.music.download.controller.a.f43025a;
                kotlin.jvm.internal.l.g(context, "context");
                kotlin.jvm.internal.l.g(downloadItem, "downloadItem");
                com.apple.android.music.download.controller.a.d(context, downloadItem, false, 28);
                return;
            }
            if (MediaTransferService.f49220f == MediaTransferService.b.ONGOING) {
                BaseActivity baseActivityK2 = K();
                C3368b.c cVar = new C3368b.c();
                cVar.f40223a = K().getResources().getString(R.string.move_offline_assets_while_removing_alert_title);
                cVar.f40224b = MediaTransferService.f49219e == com.apple.android.music.download.g.SDCARD ? K().getResources().getString(R.string.move_offline_assets_to_sdcard_while_removing_alert_message) : K().getResources().getString(R.string.move_offline_assets_to_device_while_removing_alert_message);
                baseActivityK2.l0(cVar);
                return;
            }
            if (K() != null) {
                if (!collectionItemView.isInLibrary()) {
                    F9.o.z((BaseContentItem) collectionItemView, this.f41691H);
                    return;
                }
                BaseActivity activity = K();
                BaseContentItem item = (BaseContentItem) collectionItemView;
                boolean z10 = this.f41691H;
                kotlin.jvm.internal.l.g(activity, "activity");
                kotlin.jvm.internal.l.g(item, "item");
                C3427s.f(activity, item, z10, false, 48);
            }
        }
    }

    public final void t0(CollectionItemView collectionItemView, Xa.c.b bVar, int i10) {
        new Xa.c();
        List listAsList = Arrays.asList(collectionItemView.getId());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ids", new JSONArray((Collection) listAsList));
            jSONObject.put("actionType", bVar.name());
        } catch (JSONException unused) {
        }
        String jsonBody = jSONObject.toString();
        kotlin.jvm.internal.l.g(jsonBody, "jsonBody");
        new Mh.a(new p224kb.A(jsonBody)).i(p502yh.a.a()).j(new C3567w(this, bVar, collectionItemView, i10), new D0().a());
    }

    @Override // com.apple.android.music.common.R0.a
    public boolean v() {
        return false;
    }

    public final void v0(CollectionItemView collectionItemView, boolean z10) {
        BaseActivity baseActivityK = K();
        if (baseActivityK != null && (collectionItemView instanceof BaseContentItem) && collectionItemView.isInLibrary()) {
            if (com.apple.android.medialibrary.library.a.d0() == null || !((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady()) {
                u0(baseActivityK);
                return;
            }
            BaseContentItem item = (BaseContentItem) collectionItemView;
            kotlin.jvm.internal.l.g(item, "item");
            C3427s.f(baseActivityK, item, z10, true, 32);
        }
    }

    @Override // com.apple.android.music.common.R0
    public void x(View view, CollectionItemView collectionItemView) {
        M9.s.a aVarE = E(K(), R.id.action_room, collectionItemView, collectionItemView.getRoomUrl(), view);
        Bundle bundle = aVarE.f12367a;
        if (K() != null) {
            bundle.putString(Event.PAGE_TYPE, K().getMetricPageType());
            if (bundle.getString("adamId") == null) {
                bundle.putString("adamId", K().getMetricPageId());
            }
        }
        if (collectionItemView instanceof PageModule) {
            PageModule pageModule = (PageModule) collectionItemView;
            bundle.putString("sectionName", pageModule.getSectionName());
            pageModule.getContentItems();
            bundle.putSerializable("arrayListOfIds", new ArrayList(pageModule.getContentIds()));
        }
        if (collectionItemView instanceof M9.t) {
            UserProfile userProfile = ((M9.t) collectionItemView).f12369a;
            Bundle bundleB = F9.f.b(R.id.action_social_profile, "intent_destination_id");
            bundleB.putString("key_profile_id", userProfile.getSocialProfileId());
            bundleB.putBoolean("intent_key_is_top_level_activity", true);
            bundleB.putString("titleOfPage", userProfile.getName());
            aVarE = new M9.s.a(bundleB);
        }
        Z(aVarE, collectionItemView, view);
    }

    @Override // com.apple.android.music.common.R0
    public final void y(final int i10, View view, final CollectionItemView collectionItemView) {
        String metricPageContext;
        int i11 = 5;
        K();
        if (Xa.c.e()) {
            Bundle bundleD = null;
            if (collectionItemView.getContentType() != 37) {
                if (collectionItemView.getContentType() == 13) {
                    if (!"InlineUpsellContacts".equals(collectionItemView.getId())) {
                        if ("InlineUpsellFacebook".equals(collectionItemView.getId())) {
                            collectionItemView.getId();
                            return;
                        } else {
                            collectionItemView.getId();
                            return;
                        }
                    }
                    BaseActivity baseActivityK = K();
                    if (baseActivityK != null) {
                        BaseActivity baseActivityK2 = K();
                        if (baseActivityK2 != null && (metricPageContext = baseActivityK2.getMetricPageContext()) != null) {
                            bundleD = F9.g.d(Event.PAGE_CONTEXT, metricPageContext);
                        }
                        M9.p.b(baseActivityK, R.id.social_onboarding_follow_friends, bundleD);
                        return;
                    }
                    return;
                }
                return;
            }
            String str = ((SocialProfile) collectionItemView).socialProfileId;
            SocialProfileStatus socialProfileFollowStatus = collectionItemView.getSocialProfileFollowStatus();
            SocialProfileStatus socialProfileStatus = SocialProfileStatus.PROFILE_SELF;
            if (socialProfileFollowStatus == socialProfileStatus) {
                collectionItemView.setSocialProfileFollowStatus(socialProfileStatus);
                Bundle bundle = new Bundle();
                bundle.putInt("intent_destination_id", R.id.action_social_profile);
                bundle.putString("key_profile_id", str);
                M9.p.o(view, bundle.getInt("intent_destination_id", R.id.destination_none), bundle);
                HashMap map = new HashMap();
                map.put("action", "edit");
                com.apple.android.music.metrics.b.t(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, str, collectionItemView.getUrl(), null, map);
                return;
            }
            Qb.a.f15781a.getClass();
            if (!Qb.a.j()) {
                Bundle bundle2 = new Bundle();
                bundle2.putSerializable("SOCIAL_ITEM", collectionItemView);
                BaseActivity baseActivityK3 = K();
                if (baseActivityK3 != null) {
                    M9.p.b(baseActivityK3, R.id.social_upsell_fragment, bundle2);
                }
                if (view instanceof CustomTextToggleButton) {
                    CustomTextToggleButton customTextToggleButton = (CustomTextToggleButton) view;
                    customTextToggleButton.setChecked(!customTextToggleButton.isChecked());
                }
            }
            int i12 = b.f41708a[collectionItemView.getSocialProfileFollowStatus().ordinal()];
            if (i12 == 1) {
                String profileId = collectionItemView.getId();
                Xa.p pVar = Xa.p.f26160a;
                kotlin.jvm.internal.l.g(profileId, "profileId");
                Xa.j jVar = new Xa.j(profileId, null);
                Xa.p.f26160a.getClass();
                new Mh.a(new Xa.k(jVar, "follow", profileId)).i(p502yh.a.a()).j(new Dh.e() { // from class: com.apple.android.music.common.m
                    @Override // Dh.e
                    public final void accept(Object obj) {
                        SocialProfileStatus socialProfileStatus2 = (SocialProfileStatus) obj;
                        r rVar = this.f41662a;
                        rVar.getClass();
                        SocialProfileStatus socialProfileStatus3 = SocialProfileStatus.PROFILE_NONE;
                        CollectionItemView collectionItemView2 = collectionItemView;
                        if (socialProfileStatus2 != socialProfileStatus3) {
                            collectionItemView2.setSocialProfileFollowStatus(socialProfileStatus2);
                        }
                        rVar.o(i10, collectionItemView2);
                        if (socialProfileStatus2 == SocialProfileStatus.PROFILE_FOLLOWING) {
                            p248lh.b.b().f(new SnackBarEvent(W7.d.c.PROFILE_FOLLOW, collectionItemView2.getTitle().trim()));
                        } else if (socialProfileStatus2 == SocialProfileStatus.PROFILE_FOLLOW_REQUESTED) {
                            p248lh.b.b().f(new SnackBarEvent(W7.d.c.PROFILE_FOLLOW_REQUESTED, collectionItemView2.getTitle().trim()));
                        }
                    }
                }, new C2.e(view, i11));
                HashMap map2 = new HashMap();
                map2.put("action", p013ab.e.follow.name());
                com.apple.android.music.metrics.b.t(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, null, null, null, map2);
                return;
            }
            if (i12 == 2) {
                String profileId2 = collectionItemView.getId();
                Xa.p pVar2 = Xa.p.f26160a;
                kotlin.jvm.internal.l.g(profileId2, "profileId");
                Xa.o oVar = new Xa.o(profileId2, null);
                Xa.p.f26160a.getClass();
                new Mh.a(new Xa.k(oVar, "unfollow", profileId2)).i(p502yh.a.a()).j(new Dh.e() { // from class: com.apple.android.music.common.n
                    @Override // Dh.e
                    public final void accept(Object obj) {
                        SocialProfileStatus socialProfileStatus2 = (SocialProfileStatus) obj;
                        r rVar = this.f41670a;
                        rVar.getClass();
                        p202ja.T0.e().h(p202ja.T0.f60569m, Boolean.TRUE);
                        SocialProfileStatus socialProfileStatus3 = SocialProfileStatus.PROFILE_NONE;
                        CollectionItemView collectionItemView2 = collectionItemView;
                        if (socialProfileStatus2 != socialProfileStatus3) {
                            collectionItemView2.setSocialProfileFollowStatus(socialProfileStatus2);
                        }
                        rVar.o(i10, collectionItemView2);
                        p248lh.b.b().f(new SnackBarEvent(W7.d.c.PROFILE_UNFOLLOW, collectionItemView2.getTitle().trim()));
                    }
                }, new C2.e(view, i11));
                HashMap map3 = new HashMap();
                map3.put("action", p013ab.e.unfollow.name());
                com.apple.android.music.metrics.b.t(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, str, collectionItemView.getUrl(), null, map3);
                return;
            }
            if (i12 == 3) {
                String profileId3 = collectionItemView.getId();
                Xa.p pVar3 = Xa.p.f26160a;
                kotlin.jvm.internal.l.g(profileId3, "profileId");
                Xa.o oVar2 = new Xa.o(profileId3, null);
                Xa.p.f26160a.getClass();
                new Mh.a(new Xa.k(oVar2, "unfollow", profileId3)).i(p502yh.a.a()).j(new Nd.g(this, i10, collectionItemView), new C2.e(view, i11));
                HashMap map4 = new HashMap();
                map4.put("action", p013ab.e.removeFollowRequest.name());
                com.apple.android.music.metrics.b.t(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, str, collectionItemView.getUrl(), null, map4);
                return;
            }
            if (i12 != 4) {
                return;
            }
            String profileId4 = collectionItemView.getId();
            Xa.p pVar4 = Xa.p.f26160a;
            kotlin.jvm.internal.l.g(profileId4, "profileId");
            Xa.n nVar = new Xa.n(profileId4, null);
            Xa.p.f26160a.getClass();
            new Mh.a(new Xa.k(nVar, "unblock", profileId4)).i(p502yh.a.a()).j(new Dh.e() { // from class: com.apple.android.music.common.o
                @Override // Dh.e
                public final void accept(Object obj) {
                    SocialProfileStatus socialProfileStatus2 = (SocialProfileStatus) obj;
                    r rVar = this.f41676a;
                    rVar.getClass();
                    SocialProfileStatus socialProfileStatus3 = SocialProfileStatus.PROFILE_NONE;
                    CollectionItemView collectionItemView2 = collectionItemView;
                    if (socialProfileStatus2 != socialProfileStatus3) {
                        collectionItemView2.setSocialProfileFollowStatus(socialProfileStatus2);
                    }
                    rVar.o(i10, collectionItemView2);
                    p248lh.b.b().f(new SnackBarEvent(W7.d.c.PROFILE_UNBLOCK, collectionItemView2.getTitle().trim()));
                    P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.SOCIAL_PROFILE_BLOCK_STATUS_CHANGED));
                }
            }, new C2.e(view, i11));
            HashMap map5 = new HashMap();
            map5.put("action", p013ab.e.unblock.name());
            com.apple.android.music.metrics.b.t(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, str, collectionItemView.getUrl(), null, map5);
        }
    }

    @Override // com.apple.android.music.common.R0
    public void z(int i10, View view, CollectionItemView collectionItemView) {
        a0(collectionItemView, view, i10, null);
    }

    @Override // com.apple.android.music.common.R0
    public void e(CompoundButton compoundButton, boolean z10, CollectionItemView collectionItemView, int i10) {
    }
}
