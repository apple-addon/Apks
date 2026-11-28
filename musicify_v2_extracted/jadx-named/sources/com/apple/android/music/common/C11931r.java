package com.apple.android.music.common;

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
import androidx.appcompat.app.DialogInterfaceC8598d;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9016e;
import androidx.fragment.app.C9018f;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.commerce.events.ShowStorePageEvent;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.actionsheet.ActionSheetDialogFragment;
import com.apple.android.music.common.actionsheet.C11625J;
import com.apple.android.music.common.actionsheet.C11649U;
import com.apple.android.music.common.actionsheet.C11663e;
import com.apple.android.music.common.actionsheet.C11721s;
import com.apple.android.music.common.actionsheet.ViewOnClickListenerC11657b;
import com.apple.android.music.common.actionsheet.ViewOnClickListenerC11659c;
import com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.event.ShowSongRevokedDialogEvent;
import com.apple.android.music.common.event.UpsellEvent;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library2.LibraryDownloadsEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.EnumC13331b;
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
import com.apple.android.music.navigation.deeplink.C13397e;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.player.C13626S0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.apple.android.music.settings.services.MediaTransferService;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.utils.C15506L0;
import com.apple.android.music.utils.C15540a;
import com.apple.android.music.utils.C15548c1;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.EnumC15618e;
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
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000A.C0001b;
import p046C2.C0479e;
import p067D1.C0767v;
import p083Dh.InterfaceC0873e;
import p1000zh.AbstractC25923i;
import p1000zh.AbstractC25927m;
import p118F9.C1355a;
import p118F9.C1360f;
import p118F9.C1361g;
import p118F9.C1369o;
import p126Fh.C1434a;
import p150H.C1787a;
import p177I6.C2282P;
import p201J9.InterfaceC2854a;
import p230Kh.C3333n;
import p259M6.C3651d;
import p262M9.C3664i;
import p262M9.C3671p;
import p262M9.C3672q;
import p262M9.C3674s;
import p262M9.C3675t;
import p262M9.InterfaceC3668m;
import p270Mh.C3747a;
import p280N6.AbstractC3920h;
import p280N6.C3913a;
import p280N6.C3918f;
import p280N6.C3921i;
import p280N6.InterfaceC3919g;
import p282N8.C3934f;
import p286Nd.C3977g;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p324P9.C4589a;
import p324P9.C4594f;
import p347Qb.C4777a;
import p456Vi.C7234N;
import p465W7.C7421c;
import p465W7.C7422d;
import p487Xa.C7754c;
import p487Xa.C7757f;
import p487Xa.C7758g;
import p487Xa.C7759h;
import p487Xa.C7761j;
import p487Xa.C7762k;
import p487Xa.C7765n;
import p487Xa.C7766o;
import p487Xa.C7767p;
import p504Y6.EnumC7941a;
import p524Z6.InterfaceC8239f;
import p550ab.C8470d;
import p550ab.EnumC8471e;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p658gc.C18715d;
import p670h9.C18886a;
import p710j8.C19360w;
import p712ja.C19403T0;
import p712ja.C19418a1;
import p712ja.C19422c;
import p734kb.C19877A;
import p747l7.InterfaceC20132b;
import p753lh.C20390b;
import p764m8.C20595d;
import p764m8.C20596e;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import p922w2.C24287b;
import p979yh.C25431a;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: com.apple.android.music.common.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C11931r implements InterfaceC11571R0, InterfaceC11571R0.a, InterfaceC20132b {

    /* JADX INFO: renamed from: Q */
    public static final /* synthetic */ int f42883Q = 0;

    /* JADX INFO: renamed from: H */
    public boolean f42884H;

    /* JADX INFO: renamed from: a */
    public InterfaceC8239f f42887a;

    /* JADX INFO: renamed from: b */
    public InterfaceC2854a f42888b;

    /* JADX INFO: renamed from: c */
    public int f42889c;

    /* JADX INFO: renamed from: d */
    public CollectionItemView f42890d;

    /* JADX INFO: renamed from: e */
    public Map<String, Object> f42891e;

    /* JADX INFO: renamed from: f */
    public Map<String, Object> f42892f;

    /* JADX INFO: renamed from: g */
    public ArrayList f42893g;

    /* JADX INFO: renamed from: j */
    public BaseContentItem f42895j;

    /* JADX INFO: renamed from: k */
    public BagConfig f42896k;

    /* JADX INFO: renamed from: l */
    public final WeakReference<BaseActivity> f42897l;

    /* JADX INFO: renamed from: x */
    public C1355a f42898x;

    /* JADX INFO: renamed from: y */
    public int f42899y;

    /* JADX INFO: renamed from: h */
    public boolean f42894h = false;

    /* JADX INFO: renamed from: L */
    public boolean f42885L = false;

    /* JADX INFO: renamed from: M */
    public String f42886M = null;

    /* JADX INFO: renamed from: com.apple.android.music.common.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Continuation<String> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f42900a;

        public a(View view) {
            this.f42900a = view;
        }

        @Override // kotlin.coroutines.Continuation
        public final InterfaceC18310e getContext() {
            return C18311f.f58862a;
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
            BaseActivity baseActivityM16067K = C11931r.this.m16067K();
            C3674s.a aVarM19391a = C15548c1.m19391a(baseActivityM16067K, Uri.parse((String) obj), false);
            try {
                C11931r.m16057V(this.f42900a, aVarM19391a);
            } catch (Exception unused) {
                if (!C15564i.m19439v(baseActivityM16067K)) {
                    Intent intent = aVarM19391a.f12520b;
                    if (intent != null) {
                        baseActivityM16067K.m15653s0(intent, 34);
                        return;
                    } else {
                        Objects.toString(intent);
                        return;
                    }
                }
                C3664i.m5668a().getClass();
                if (aVarM19391a.f12520b == null && (baseActivityM16067K instanceof InterfaceC3668m)) {
                    Bundle bundle = aVarM19391a.f12519a;
                    C3664i.m5669b(baseActivityM16067K, NavigationIntentFragmentRequestCode.getFragmentForRequestCode((NavigationIntentFragmentRequestCode) ExtensionsKt.m19306l(bundle, "dialog_overlay", NavigationIntentFragmentRequestCode.class)), bundle, new C3672q(false));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.r$b */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f42902a;

        static {
            int[] iArr = new int[SocialProfileStatus.values().length];
            f42902a = iArr;
            try {
                iArr[SocialProfileStatus.PROFILE_NOT_FOLLOWING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42902a[SocialProfileStatus.PROFILE_FOLLOWING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42902a[SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f42902a[SocialProfileStatus.PROFILE_BLOCKED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C11931r(Context context, InterfaceC8239f interfaceC8239f) {
        this.f42887a = interfaceC8239f;
        this.f42897l = new WeakReference<>(C0767v.m1398j(context));
        BagConfig bagConfigM3016b = C1787a.m3016b();
        this.f42896k = bagConfigM3016b;
        if (bagConfigM3016b == null) {
            C0767v.m1394e().m26792d().awaitBagConfigWithTimeout(new C7234N(this, 1), new C11929q());
        }
    }

    /* JADX INFO: renamed from: J */
    public static C3333n m16052J(CollectionItemView collectionItemView) {
        String strM16053O = m16053O(collectionItemView);
        if (strM16053O == null) {
            return null;
        }
        Uri.parse(strM16053O);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(AppleHeaderName.ContentTypePlainText);
        intent.putExtra("android.intent.extra.TEXT", strM16053O);
        intent.putExtra("android.intent.extra.SUBJECT", "");
        intent.putExtra("sms_body", strM16053O);
        intent.setClipData(ClipData.newPlainText(Constants.ScionAnalytics.PARAM_LABEL, strM16053O));
        return AbstractC25923i.m32273h(intent);
    }

    /* JADX INFO: renamed from: O */
    public static String m16053O(CollectionItemView collectionItemView) {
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

    /* JADX INFO: renamed from: P */
    public static void m16054P(BaseActivity baseActivity) {
        if (baseActivity instanceof MainActivity) {
            MainActivity owner = (MainActivity) baseActivity;
            C19981l.m26525g(owner, "owner");
            C9167f0 viewModelStore = owner.getViewModelStore();
            C9165e0.c factory = owner.getDefaultViewModelProviderFactory();
            AbstractC23015a defaultCreationExtras = owner.getDefaultViewModelCreationExtras();
            C19981l.m26525g(factory, "factory");
            C19981l.m26525g(defaultCreationExtras, "defaultCreationExtras");
            C23411d c23411d = new C23411d(viewModelStore, factory, defaultCreationExtras);
            InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(MainActivityViewModel.class);
            String strMo26514h = interfaceC23815dM27454k.mo26514h();
            if (strMo26514h == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            ((MainActivityViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k)).requestPlayerSheetCollapse();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: R */
    public static boolean m16055R(BaseActivity baseActivity, CollectionItemView collectionItemView) {
        if (!(baseActivity instanceof InterfaceC11498E)) {
            return false;
        }
        InterfaceC11498E interfaceC11498E = (InterfaceC11498E) baseActivity;
        if (interfaceC11498E.mo15768B() != null && !"0".equals(interfaceC11498E.mo15768B()) && interfaceC11498E.mo15768B().equals(collectionItemView.getId())) {
            return true;
        }
        int contentType = collectionItemView.getContentType();
        return (contentType == 3 || contentType == 4) && interfaceC11498E.mo15769G() != 0 && interfaceC11498E.mo15769G() == collectionItemView.getPersistentId();
    }

    /* JADX INFO: renamed from: T */
    public static boolean m16056T(int i10) {
        return i10 == 2 || i10 == 14 || i10 == 27 || i10 == 30 || i10 == 31;
    }

    /* JADX INFO: renamed from: V */
    public static void m16057V(View view, C3674s.a aVar) {
        Bundle bundle = aVar.f12519a;
        C3671p.m5698o(view, bundle.getInt("intent_destination_id", R.id.destination_none), bundle);
    }

    /* JADX INFO: renamed from: h0 */
    public static void m16058h0(CollectionItemView collectionItemView) {
        if (m16056T(collectionItemView != null ? collectionItemView.getContentType() : 0)) {
            C3671p.m5695l();
        }
    }

    /* JADX INFO: renamed from: u0 */
    public static void m16059u0(Activity activity) {
        if (activity != null) {
            int i10 = (C10503a.m15114d0() == null || !(((C10503a) C10503a.m15114d0()).f38372h == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS || ((C10503a) C10503a.m15114d0()).f38372h == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS)) ? R.string.library_loading_error_msg : R.string.library_updating_error_msg;
            Resources resources = activity.getResources();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(new C11378b.d(resources.getString(R.string.ok), null));
            ((BaseActivity) activity).m15648n0("", arrayList, resources.getString(i10));
        }
    }

    /* JADX INFO: renamed from: B */
    public final Pair<String, Object>[] m16060B(View view) {
        ArrayList arrayList = new ArrayList();
        Map<String, Object> map = this.f42892f;
        if (map != null && map.containsKey("sectionName")) {
            arrayList.add(new Pair("sectionName", this.f42892f.get("sectionName")));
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

    /* JADX INFO: renamed from: C */
    public final void m16061C(Bundle bundle) {
        if (this.f42888b != null) {
            bundle.putInt("intent_key_playlist_track_count", this.f42889c);
            bundle.putInt("intent_key_fragments_to_pop", this.f42899y + 1);
        }
    }

    /* JADX INFO: renamed from: D */
    public C3674s.a mo15927D(int i10, View view, BaseActivity baseActivity, CollectionItemView collectionItemView) {
        return mo16062E(baseActivity, i10, collectionItemView, null, view);
    }

    /* JADX INFO: renamed from: E */
    public C3674s.a mo16062E(BaseActivity baseActivity, int i10, CollectionItemView collectionItemView, String str, View view) {
        return mo16064G(baseActivity, i10, collectionItemView, str, view);
    }

    /* JADX INFO: renamed from: F */
    public C3674s.a mo16063F(int i10, View view, BaseActivity baseActivity, CollectionItemView collectionItemView) {
        return mo16064G(baseActivity, i10, collectionItemView, null, view);
    }

    /* JADX INFO: renamed from: G */
    public C3674s.a mo16064G(BaseActivity baseActivity, int i10, CollectionItemView collectionItemView, String str, View view) {
        ArtistCollectionItem artistCollectionItem;
        Artwork artwork;
        if (str == null) {
            str = collectionItemView.getUrl();
        }
        InterfaceC8239f interfaceC8239f = this.f42887a;
        String playActivityFeatureName = interfaceC8239f instanceof PageModule ? ((PageModule) interfaceC8239f).getPlayActivityFeatureName() : null;
        Bundle bundle = new Bundle();
        if (view != null) {
            DialogHostFragmentKt.m15262e(view, bundle);
        }
        bundle.putInt("intent_destination_id", i10);
        bundle.putString("adamId", collectionItemView.getId());
        bundle.putString("url", str);
        bundle.putLong("medialibrary_pid", collectionItemView.getPersistentId());
        bundle.putInt("intent_key_content_type", collectionItemView.getContentType());
        bundle.putString("titleOfPage", collectionItemView.getTitle());
        bundle.putString("intent_key_recommendation_id", collectionItemView.getRecommendationId());
        bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, collectionItemView.getRecommendationId());
        bundle.putBoolean("intent_key_library_downloaded_music", mo16071S());
        bundle.putString("playActivityFeatureNameSuffix", playActivityFeatureName);
        bundle.putBoolean("intent_key_ignore_downloadd_mode", mo2729l0());
        if ((collectionItemView instanceof ArtistCollectionItem) && (artwork = (artistCollectionItem = (ArtistCollectionItem) collectionItemView).artwork) != null) {
            bundle.putString("artwork_url", artwork.url);
            bundle.putInt("artwork_background_color", artistCollectionItem.artwork.getBgColor());
        }
        if (this.f42888b != null) {
            m16061C(bundle);
        }
        C1355a c1355a = this.f42898x;
        if (c1355a != null) {
            bundle.putParcelable("intent_key_filter_by_entity", c1355a);
        }
        return new C3674s.a(bundle);
    }

    /* JADX INFO: renamed from: H */
    public final C3674s.a m16065H(int i10, View view, BaseActivity baseActivity, CollectionItemView collectionItemView) {
        C3674s.a aVarMo15927D = mo15927D(((this.f42888b == null || !DialogHostFragmentKt.m15261d(view)) && collectionItemView.getContentType() != 26) ? R.id.action_album_compose : R.id.action_album_legacy, view, baseActivity, collectionItemView);
        Bundle bundle = aVarMo15927D.f12519a;
        if (mo2731m0(baseActivity, collectionItemView)) {
            bundle.putInt("launchMode", 1);
        } else {
            bundle.putInt("launchMode", 0);
        }
        bundle.putInt("intent_key_item_adapter_position", i10);
        bundle.putBoolean("intent_key_add_item_to_playlist_in_mode", mo2731m0(baseActivity, collectionItemView));
        bundle.putBoolean("intent_key_library_downloaded_music", mo16071S());
        String str = this.f42886M;
        if (str != null) {
            bundle.putString("highlightItemId", str);
        }
        m16061C(bundle);
        return aVarMo15927D;
    }

    /* JADX INFO: renamed from: I */
    public final BaseActivity m16066I() {
        return this.f42897l.get();
    }

    /* JADX INFO: renamed from: K */
    public final BaseActivity m16067K() {
        return this.f42897l.get();
    }

    /* JADX INFO: renamed from: L */
    public ArrayList mo2725L(int i10, CollectionItemView collectionItemView) {
        return m16069N(collectionItemView, i10, null, null, null, null);
    }

    /* JADX INFO: renamed from: M */
    public ArrayList mo16068M(CollectionItemView collectionItemView, int i10, String str, String str2) {
        return m16069N(collectionItemView, i10, str, null, null, str2);
    }

    /* JADX INFO: renamed from: N */
    public final ArrayList m16069N(CollectionItemView collectionItemView, int i10, String str, String str2, String str3, String str4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(EnumC13331b.m16913a(collectionItemView, i10, str, str2, str3, str4));
        Map<String, Object> map = this.f42891e;
        if (map != null) {
            arrayList.add(map);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Q */
    public boolean mo16070Q() {
        return false;
    }

    /* JADX INFO: renamed from: S */
    public boolean mo16071S() {
        return this instanceof LibraryDownloadsEpoxyController.C12787a;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX INFO: renamed from: U */
    public final void m16072U(final ActivityC9033t activityC9033t, final CollectionItemView collectionItemView, final CollectionItemView collectionItemView2, final int i10, final boolean z10, final C11625J c11625j) {
        AbstractC3920h.a aVar;
        InterfaceC3919g interfaceC3919gMo5990a = null;
        C3651d c3651dM2314k = collectionItemView.getPersistentId() != 0 ? C1369o.m2314k(String.valueOf(collectionItemView.getPersistentId()), collectionItemView.getContentType(), true, null) : C1369o.m2314k(collectionItemView.getId(), collectionItemView.getContentType(), false, null);
        if (C10503a.m15114d0() == null || !((C10503a) C10503a.m15114d0()).isReady() || c3651dM2314k == null) {
            mo16088q0(activityC9033t, collectionItemView, collectionItemView2, i10, z10);
            return;
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        int contentType = collectionItemView.getContentType();
        if (contentType == 1 || contentType == 2) {
            aVar = new C3918f.a();
        } else if (contentType == 3) {
            C3913a.b bVar = new C3913a.b();
            bVar.m5991b(C3913a.a.COMPILATION);
            aVar = bVar;
        } else if (contentType == 4) {
            aVar = new C3921i.a();
        } else if (contentType == 5) {
            C3913a.b bVar2 = new C3913a.b();
            bVar2.m5991b(C3913a.a.COMPILATION);
            aVar = bVar2;
        } else if (contentType == 27) {
            C3918f.a aVar2 = new C3918f.a();
            aVar2.m5996c(InterfaceC3919g.c.MediaTypeTVShow);
            aVar = aVar2;
        } else if (contentType != 30) {
            aVar = null;
        } else {
            C3918f.a aVar3 = new C3918f.a();
            aVar3.m5996c(InterfaceC3919g.c.MediaTypeMovie);
            aVar = aVar3;
        }
        if (aVar != null) {
            aVar.f13347f = false;
            interfaceC3919gMo5990a = aVar.mo5990a();
        }
        ((C10503a) mediaLibraryM15114d0).mo15063C(c3651dM2314k, interfaceC3919gMo5990a).m32294i(C25431a.m31570a()).m32295j(new InterfaceC0873e() { // from class: com.apple.android.music.common.h
            /* JADX WARN: Code duplicated, block: B:39:0x00e2  */
            @Override // p083Dh.InterfaceC0873e
            public final void accept(Object obj) {
                AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
                final C11931r c11931r = this.f42816a;
                final CollectionItemView collectionItemView3 = collectionItemView;
                final ActivityC9033t activityC9033t2 = activityC9033t;
                final CollectionItemView collectionItemView4 = collectionItemView2;
                final int i11 = i10;
                final boolean z11 = z10;
                if (abstractC10525l != null) {
                    c11931r.getClass();
                    if (abstractC10525l.getItemCount() > 0) {
                        CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(0);
                        if ((collectionItemView3 instanceof BaseContentItem) && (itemAtIndex instanceof BaseContentItem)) {
                            boolean zIsInLibrary = collectionItemView3.isInLibrary();
                            BaseContentItem baseContentItem = (BaseContentItem) collectionItemView3;
                            baseContentItem.uniteDataFrom((BaseContentItem) itemAtIndex);
                            if (collectionItemView3.getContentType() == 3 || collectionItemView3.getContentType() == 5) {
                                if (itemAtIndex.getLibraryContainerState() == 1) {
                                    collectionItemView3.setInLibrary(zIsInLibrary);
                                }
                                if (!baseContentItem.isStrictLibraryInstance() && collectionItemView3.getLibraryContainerState() == 2) {
                                    c11931r.mo16088q0(activityC9033t2, collectionItemView3, collectionItemView4, i11, z11);
                                } else if (baseContentItem.isStrictLibraryInstance() || collectionItemView3.getLibraryContainerState() == 3) {
                                    C1369o.m2319p(3, Long.valueOf(itemAtIndex.getPersistentId()), false).m32294i(C25431a.m31570a()).m32295j(new InterfaceC0873e() { // from class: com.apple.android.music.common.p
                                        @Override // p083Dh.InterfaceC0873e
                                        public final void accept(Object obj2) {
                                            C11931r c11931r2 = c11931r;
                                            c11931r2.getClass();
                                            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                                            CollectionItemView collectionItemView5 = collectionItemView3;
                                            collectionItemView5.setDownloaded(zBooleanValue);
                                            c11931r2.mo16088q0(activityC9033t2, collectionItemView5, collectionItemView4, i11, z11);
                                        }
                                    }, new InterfaceC0873e() { // from class: com.apple.android.music.common.i
                                        @Override // p083Dh.InterfaceC0873e
                                        public final void accept(Object obj2) {
                                            c11931r.mo16088q0(activityC9033t2, collectionItemView3, collectionItemView4, i11, z11);
                                        }
                                    });
                                } else {
                                    c11931r.mo16088q0(activityC9033t2, collectionItemView3, collectionItemView4, i11, z11);
                                }
                            } else {
                                if (itemAtIndex.getContentType() == 2 && itemAtIndex.isArtistUploadedContent() && (collectionItemView3 instanceof BasePlaybackItem)) {
                                    ((BasePlaybackItem) collectionItemView3).setIsArtistUploadedContent(1L);
                                }
                                c11931r.m16089r0(activityC9033t2, collectionItemView3, collectionItemView4, i11, false, z11, false, c11625j);
                            }
                        } else {
                            itemAtIndex.setRecommendationId(collectionItemView3.getRecommendationId());
                            c11931r.mo16088q0(activityC9033t2, itemAtIndex, collectionItemView4, i11, z11);
                        }
                    } else {
                        c11931r.mo16088q0(activityC9033t2, collectionItemView3, collectionItemView4, i11, z11);
                    }
                } else {
                    c11931r.mo16088q0(activityC9033t2, collectionItemView3, collectionItemView4, i11, z11);
                }
                if (abstractC10525l != null) {
                    abstractC10525l.release();
                }
            }
        }, new InterfaceC0873e() { // from class: com.apple.android.music.common.k
            @Override // p083Dh.InterfaceC0873e
            public final void accept(Object obj) {
                this.mo16088q0(activityC9033t, collectionItemView, collectionItemView2, i10, z10);
            }
        });
    }

    /* JADX INFO: renamed from: W */
    public final void m16073W(CollectionItemView collectionItemView, int i10, boolean z10, String str, ClickEvent.ClickTargetType clickTargetType, View view, String str2) {
        C3674s.a aVarMo15927D;
        BaseActivity baseActivityM16067K = m16067K();
        if (collectionItemView.isFolder()) {
            C3674s.a aVarMo15927D2 = mo15927D(R.id.library_details_fragment, view, baseActivityM16067K, collectionItemView);
            Bundle bundle = aVarMo15927D2.f12519a;
            bundle.putString("intent_key_library_detail_title", collectionItemView.getTitle());
            bundle.putInt("launchMode", 1);
            CollectionItemView collectionItemView2 = this.f42890d;
            if (collectionItemView2 != null) {
                bundle.putSerializable("intent_key_add_item_to_playlist", collectionItemView2);
            }
            int i11 = this.f42899y;
            if (i11 != 0) {
                this.f42899y = i11 + 1;
                bundle.putInt("intent_key_fragments_to_pop", i11);
            }
            bundle.putBoolean("intent_key_is_editing_collaboration_playlist", this.f42885L);
            bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.PLAYLISTS.getPosition());
            bundle.putBoolean("intent_key_is_playlist_folder", true);
            aVarMo15927D = aVarMo15927D2;
        } else {
            aVarMo15927D = mo15927D(R.id.action_playlist, view, baseActivityM16067K, collectionItemView);
            if (collectionItemView instanceof Playlist) {
                Playlist playlist = (Playlist) collectionItemView;
                aVarMo15927D.f12519a.putString("cloudUId", playlist.getCloudLibraryUniversalId());
                boolean zIsFavoritesPlaylist = playlist.isFavoritesPlaylist();
                Bundle bundle2 = aVarMo15927D.f12519a;
                bundle2.putBoolean("intent_key_favorite_songs_playlist", zIsFavoritesPlaylist);
                bundle2.putBoolean("query_collaboration_data", playlist.getIsCollaborativeInCatalog());
                bundle2.putBoolean("intent_key_is_playlist_public", playlist.isPublic());
                bundle2.putBoolean("intent_key_is_editing_collaboration_playlist", this.f42885L);
            }
            Bundle bundle3 = aVarMo15927D.f12519a;
            if (mo2731m0(baseActivityM16067K, collectionItemView)) {
                bundle3.putInt("launchMode", 1);
            } else {
                bundle3.putInt("launchMode", 0);
            }
            bundle3.putBoolean("hasTrackBadges", ((PlaylistCollectionItem) collectionItemView).hasTrackBadges());
        }
        long parentPersistentId = collectionItemView.getParentPersistentId();
        Bundle bundle4 = aVarMo15927D.f12519a;
        bundle4.putLong("intent_key_new_playlist_parent_pid", parentPersistentId);
        m16061C(bundle4);
        if (this.f42888b != null) {
            m16057V(view, aVarMo15927D);
            return;
        }
        if (this.f42890d != null && collectionItemView.isFolder()) {
            m16057V(view, aVarMo15927D);
            return;
        }
        if (!mo2720p0()) {
            if (z10) {
                BaseActivity baseActivityM16067K2 = m16067K();
                ArrayList arrayListMo16068M = mo16068M(collectionItemView, i10, str, str2);
                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                String roomUrl = collectionItemView.getRoomUrl();
                if (roomUrl == null) {
                    roomUrl = collectionItemView.getUrl();
                }
                HashMap map = new HashMap();
                map.put("navigateTo", collectionItemView.getTitle());
                EnumC13331b.m16921t(baseActivityM16067K2, ClickEvent.ClickTargetType.playlist, ClickEvent.ClickActionType.NAVIGATE, collectionItemView.getId(), roomUrl, arrayListMo16068M, map);
            } else {
                BaseActivity baseActivityM16067K3 = m16067K();
                ArrayList arrayListMo16068M2 = mo16068M(collectionItemView, i10, str, str2);
                Map<String, Object> map2 = this.f42892f;
                EnumC13331b enumC13331b2 = EnumC13331b.INSTANCE;
                EnumC13331b.m16897D(baseActivityM16067K3, collectionItemView, arrayListMo16068M2, collectionItemView.getId(), clickTargetType, map2);
            }
        }
        m16057V(view, aVarMo15927D);
    }

    /* JADX INFO: renamed from: X */
    public final void m16074X(MediaEntity mediaEntity) {
        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
        EnumC13331b.m16909P(m16067K(), collectionItemView);
        C13606L0.m17227b(this.f42898x, m16067K(), collectionItemView);
    }

    /* JADX INFO: renamed from: Y */
    public final void m16075Y(MediaEntity mediaEntity, String str, boolean z10) {
        CollectionItemView collectionItemView;
        int i10 = 0;
        if (mediaEntity == null || (collectionItemView = mediaEntity.toCollectionItemView(null)) == null || m16067K() == null || !(collectionItemView instanceof BaseContentItem)) {
            return;
        }
        if (collectionItemView.isDownloaded() && MediaTransferService.f50588f == MediaTransferService.EnumC14813b.ONGOING) {
            BaseActivity baseActivityM16067K = m16067K();
            C11378b.c cVar = new C11378b.c();
            cVar.f41406a = m16067K().getResources().getString(R.string.move_offline_assets_while_removing_alert_title);
            cVar.f41407b = MediaTransferService.f50587e == EnumC12368g.SDCARD ? m16067K().getResources().getString(R.string.move_offline_assets_to_sdcard_while_removing_alert_message) : m16067K().getResources().getString(R.string.move_offline_assets_to_device_while_removing_alert_message);
            baseActivityM16067K.mo15647l0(cVar);
            return;
        }
        if (collectionItemView.isDownloaded()) {
            BasePlaybackItem basePlaybackItem = collectionItemView instanceof BasePlaybackItem ? (BasePlaybackItem) collectionItemView : null;
            if (basePlaybackItem != null && basePlaybackItem.getPlaybackEndpointType() == 2) {
                C11663e.m15921C0(null, m16067K(), (BaseContentItem) collectionItemView, true);
                return;
            }
            if (!z10) {
                EnumC13331b.m16907N(m16067K(), collectionItemView);
                C1369o.m2328y(m16067K(), (BaseContentItem) collectionItemView, str);
                return;
            }
            BaseActivity baseActivityM16067K2 = m16067K();
            BaseContentItem baseContentItem = (BaseContentItem) collectionItemView;
            ArrayList<C11378b.d> arrayList = new ArrayList<>(3);
            String string = baseActivityM16067K2.getString(C11721s.m15939a(R.string.unfavorite_or_delete_from_medialibrary_confirmation_dialog_message, R.string.unfavorite_or_delete_from_medialibrary_confirmation_dialog_message_playlists, R.string.unfavorite_or_delete_from_medialibrary_confirmation_dialog_message_favorites, R.string.unfavorite_or_delete_from_medialibrary_confirmation_dialog_message_favorites_playlists));
            C11378b.e eVar = C11378b.e.VERTICAL;
            arrayList.add(new C11378b.d(baseActivityM16067K2.getString(R.string.undo_favorite_item), new ViewOnClickListenerC11657b(baseActivityM16067K2, i10, baseContentItem)));
            C11378b.d dVar = new C11378b.d(baseActivityM16067K2.getString(R.string.delete_from_library), new ViewOnClickListenerC11659c(baseActivityM16067K2, i10, baseContentItem));
            dVar.f41414c = Integer.valueOf(baseActivityM16067K2.getColor(R.color.system_red));
            arrayList.add(dVar);
            C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(baseActivityM16067K2.getString(R.string.cancel), null));
            cVarM3638d.f41407b = string;
            cVarM3638d.f41408c = arrayList;
            cVarM3638d.f41409d = true;
            if (eVar != null) {
                cVarM3638d.f41411f = eVar;
            }
            baseActivityM16067K2.mo15647l0(cVarM3638d);
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m16076Z(C3674s.a aVar, CollectionItemView collectionItemView, View view) {
        if (this.f42888b != null) {
            m16057V(view, aVar);
            return;
        }
        BaseActivity baseActivityM16067K = m16067K();
        ArrayList arrayListMo2725L = mo2725L(0, collectionItemView);
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        String roomUrl = collectionItemView.getRoomUrl();
        if (roomUrl == null) {
            roomUrl = collectionItemView.getUrl();
        }
        EnumC13331b.m16921t(baseActivityM16067K, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, collectionItemView.getTitle(), roomUrl, arrayListMo2725L, ClickEvent.ClickActionDetail.SEE_ALL.getActionDetail());
        m16057V(view, aVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:243:0x050f  */
    /* JADX WARN: Code duplicated, block: B:253:0x0533  */
    /* JADX WARN: Code duplicated, block: B:83:0x0110  */
    /* JADX INFO: renamed from: a0 */
    public final void m16077a0(CollectionItemView collectionItemView, View view, int i10, C11625J c11625j) {
        String str;
        View view2;
        ClickEvent.ClickTargetType clickTargetType;
        int i11;
        C11931r c11931r;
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
        bundleM2291d = null;
        Bundle bundleM2291d = null;
        map = null;
        String str3 = c11625j != null ? c11625j.f41992g : null;
        m16054P(m16067K());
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
                                    C19422c.f62311a.getClass();
                                    C19422c.m25780f().m25683h(C19422c.f62303S, Boolean.TRUE);
                                    InappNotificationsDB.getInstance(m16067K()).setBannerSetClicked(collectionItemView2.getPieceId());
                                }
                                if (!TextUtils.isEmpty(collectionItemView2.getUrl())) {
                                    collectionItemView2.getUrl();
                                    C15540a.a.m19388a().m19387c(collectionItemView2.getUrl(), new a(view));
                                }
                                String str4 = collectionItemView2.getReason() == TemplateParameters.DisplayStyle.WARNING.getDisplayStyle() ? "errorBanner" : "upsellBanner";
                                HashMap map2 = new HashMap();
                                map2.put("navigateTo", collectionItemView2.getDescription());
                                EnumC13331b.m16921t(m16067K(), ClickEvent.ClickTargetType.banner, ClickEvent.ClickActionType.NAVIGATE, str4, collectionItemView2.getUrl(), null, map2);
                                return;
                            }
                            if (contentType != 42) {
                                if (contentType != 45) {
                                    if (contentType != 52) {
                                        if (contentType == 57) {
                                            ClickEvent.ClickTargetType clickTargetType3 = clickTargetType2;
                                            String str5 = str3;
                                            Bundle bundleM2287b = C1360f.m2287b(R.id.concert_details, "intent_destination_id");
                                            bundleM2287b.putString("adamId", collectionItemView2.getId());
                                            Concert concert = (Concert) collectionItemView2;
                                            bundleM2287b.putString("artist", concert.getArtistId());
                                            if (str5 != null) {
                                                bundleM2287b.putString("intent_key_recommendation_id", str5);
                                            }
                                            C3671p.m5698o(view, bundleM2287b.getInt("intent_destination_id", R.id.destination_none), bundleM2287b);
                                            if (!(collectionItemView2 instanceof Concert) || (artist = concert.getArtist()) == null) {
                                                return;
                                            }
                                            EnumC13331b.m16897D(m16067K(), collectionItemView2, mo16068M(collectionItemView2, i10, targetName, str5), artist.getId(), clickTargetType3, this.f42892f);
                                            return;
                                        }
                                        if (contentType != 36) {
                                            if (contentType != 37) {
                                                switch (contentType) {
                                                    case 0:
                                                        if ((collectionItemView2 instanceof C8470d) && !C19403T0.m25714b()) {
                                                            new HashMap().put("title", collectionItemView2.getLabel());
                                                            EnumC13331b.m16922u(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "SocialProfile", null, null, null, null, null);
                                                            BaseActivity baseActivityM16067K = m16067K();
                                                            if (baseActivityM16067K != null) {
                                                                BaseActivity baseActivityM16067K2 = m16067K();
                                                                if (baseActivityM16067K2 != null && (metricPageContext = baseActivityM16067K2.getMetricPageContext()) != null) {
                                                                    bundleM2291d = C1361g.m2291d(Event.PAGE_CONTEXT, metricPageContext);
                                                                }
                                                                C3671p.m5685b(baseActivityM16067K, R.id.social_onboarding_profile_setup, bundleM2291d);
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
                                                        c11931r = this;
                                                        if (c11931r.f42888b != null) {
                                                            if (!c11931r.mo2720p0()) {
                                                                BaseActivity baseActivityM16067K3 = c11931r.m16067K();
                                                                ArrayList arrayListMo16068M = c11931r.mo16068M(collectionItemView2, i11, targetName, str);
                                                                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                                                                EnumC13331b.m16897D(baseActivityM16067K3, collectionItemView2, arrayListMo16068M, collectionItemView2.getId(), clickTargetType, null);
                                                                collectionItemView2 = collectionItemView2;
                                                            }
                                                            if (str != null) {
                                                                collectionItemView2.setRecommendationId(str);
                                                            }
                                                            m16057V(view2, c11931r.m16065H(i11, view2, c11931r.m16067K(), collectionItemView2));
                                                        }
                                                        break;
                                                    case 4:
                                                        String str6 = str3;
                                                        if (str6 != null) {
                                                            collectionItemView2.setRecommendationId(str6);
                                                        }
                                                        m16073W(collectionItemView2, i10, false, targetName, clickTargetType2, view, str6);
                                                        break;
                                                    case 6:
                                                        String str7 = str3;
                                                        if (collectionItemView2.getId() != null) {
                                                            if (this.f42888b == null) {
                                                                ArrayList arrayListMo16068M2 = mo16068M(collectionItemView2, i10, targetName, str7);
                                                                if (view == null || view.getTag(R.id.metrics_action_context) == null || !(view.getTag(R.id.metrics_action_context) instanceof String)) {
                                                                    BaseActivity baseActivityM16067K4 = m16067K();
                                                                    Map<String, Object> map3 = this.f42892f;
                                                                    EnumC13331b enumC13331b2 = EnumC13331b.INSTANCE;
                                                                    EnumC13331b.m16897D(baseActivityM16067K4, collectionItemView2, arrayListMo16068M2, collectionItemView2.getId(), clickTargetType2, map3);
                                                                } else {
                                                                    String roomUrl = collectionItemView2.getRoomUrl() != null ? collectionItemView2.getRoomUrl() : collectionItemView2.getUrl();
                                                                    HashMap map4 = new HashMap();
                                                                    map4.put("navigateTo", collectionItemView2.getTitle());
                                                                    String strM19367b = C15506L0.m19367b(m16067K(), collectionItemView2.getContentType());
                                                                    if (!TextUtils.isEmpty(strM19367b)) {
                                                                        map4.put("kind", strM19367b);
                                                                    }
                                                                    BaseActivity baseActivityM16067K5 = m16067K();
                                                                    if (clickTargetType2 == null) {
                                                                        clickTargetType2 = ClickEvent.ClickTargetType.shelfItem;
                                                                    }
                                                                    EnumC13331b.m16922u(baseActivityM16067K5, clickTargetType2, ClickEvent.ClickActionType.NAVIGATE, collectionItemView2.getId(), roomUrl, arrayListMo16068M2, map4, null, (String) view.getTag(R.id.metrics_action_context));
                                                                }
                                                            }
                                                            BaseActivity baseActivityM16067K6 = m16067K();
                                                            if (collectionItemView2 instanceof ArtistCollectionItem) {
                                                                String artistId = ((ArtistCollectionItem) collectionItemView2).getArtistId();
                                                                ComponentCallbacksC9028o componentCallbacksC9028oM5693j = C3671p.m5693j(baseActivityM16067K6);
                                                                if ((componentCallbacksC9028oM5693j instanceof GenericProfileFragment) && (id3 = ((GenericProfileFragment) componentCallbacksC9028oM5693j).getVm().getId()) != null && id3.equals(artistId)) {
                                                                    z10 = true;
                                                                } else {
                                                                    z10 = false;
                                                                }
                                                            } else {
                                                                z10 = false;
                                                            }
                                                            if (collectionItemView2 instanceof CuratorCollectionItem) {
                                                                String id4 = collectionItemView2.getId();
                                                                ComponentCallbacksC9028o componentCallbacksC9028oM5693j2 = C3671p.m5693j(baseActivityM16067K6);
                                                                z11 = (componentCallbacksC9028oM5693j2 instanceof GenericProfileFragment) && (id2 = ((GenericProfileFragment) componentCallbacksC9028oM5693j2).getVm().getId()) != null && id2.equals(id4);
                                                            }
                                                            if (!z10 && !z11) {
                                                                m16057V(view, mo16063F(R.id.artist_fragment, view, m16067K(), collectionItemView2));
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                    case 7:
                                                    case 8:
                                                        String str8 = str3;
                                                        Bundle bundle = mo15927D(R.id.library_details_fragment, view, m16067K(), collectionItemView2).f12519a;
                                                        bundle.putInt("intent_destination_id", R.id.library_details_fragment);
                                                        bundle.putInt("intent_key_library_detail_pagetype_position", collectionItemView2.getContentType() != 7 ? LibrarySections.ALBUMS.getPosition() : LibrarySections.COMPOSERS.getPosition());
                                                        bundle.putBoolean("intent_key_ignore_downloadd_mode", mo2729l0());
                                                        bundle.putBoolean("intent_key_show_albums", true);
                                                        bundle.putInt("intent_key_show_albums_for_type", collectionItemView2.getContentType());
                                                        bundle.putString("intent_key_library_detail_title", collectionItemView2.getTitle());
                                                        if (mo2720p0()) {
                                                            str2 = "intent_destination_id";
                                                        } else {
                                                            BaseActivity baseActivityM16067K7 = m16067K();
                                                            ArrayList arrayListMo16068M3 = mo16068M(collectionItemView2, i10, targetName, str8);
                                                            EnumC13331b enumC13331b3 = EnumC13331b.INSTANCE;
                                                            str2 = "intent_destination_id";
                                                            EnumC13331b.m16897D(baseActivityM16067K7, collectionItemView2, arrayListMo16068M3, collectionItemView2.getId(), clickTargetType2, null);
                                                        }
                                                        C3671p.m5698o(view, bundle.getInt(str2, R.id.destination_none), bundle);
                                                        break;
                                                    case 9:
                                                        if (this.f42888b == null) {
                                                            if (collectionItemView2 instanceof RadioStation) {
                                                                Object tag = view.getTag(R.id.metrics_action_detail);
                                                                if (tag instanceof C24287b) {
                                                                    C24287b c24287b = (C24287b) tag;
                                                                    pair = new Pair(c24287b.f82021a, c24287b.f82022b);
                                                                } else if (tag instanceof kotlin.Pair) {
                                                                    kotlin.Pair pair2 = (kotlin.Pair) tag;
                                                                    pair = new Pair(pair2.getFirst(), pair2.getSecond());
                                                                } else if (tag instanceof Pair) {
                                                                    Pair pair3 = (Pair) tag;
                                                                    pair = new Pair(pair3.first, pair3.second);
                                                                } else {
                                                                    pair = null;
                                                                }
                                                                Map<String, Object> map5 = this.f42892f;
                                                                Pair pair4 = (map5 == null || !map5.containsKey("sectionName")) ? null : new Pair("sectionName", this.f42892f.get("sectionName"));
                                                                ArrayList arrayList = new ArrayList();
                                                                if (clickTargetType2 == ClickEvent.ClickTargetType.card) {
                                                                    arrayList.add(new Pair("actionSubType", EnumC7941a.NAVIGATE.name()));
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
                                                            C3934f.a aVar = new C3934f.a();
                                                            aVar.f13432b = true;
                                                            if (str3 != null) {
                                                                collectionItemView2.setRecommendationId(str3);
                                                            }
                                                            C13606L0.m17211F(aVar.m6042a(), m16067K(), clickTargetType2, collectionItemView2, null, m16069N(collectionItemView2, i10, clickTargetType2.getTargetName(), str9, str10, str3), pairArr);
                                                        }
                                                        break;
                                                    case 10:
                                                        if (collectionItemView2.getId() != null) {
                                                            if (this.f42888b == null && !mo2720p0()) {
                                                                BaseActivity baseActivityM16067K8 = m16067K();
                                                                ArrayList arrayListMo16068M4 = mo16068M(collectionItemView2, i10, targetName, str3);
                                                                EnumC13331b enumC13331b4 = EnumC13331b.INSTANCE;
                                                                EnumC13331b.m16897D(baseActivityM16067K8, collectionItemView2, arrayListMo16068M4, collectionItemView2.getId(), clickTargetType2, null);
                                                            }
                                                            m16057V(view, mo16063F(R.id.curator_label_fragment, view, m16067K(), collectionItemView2));
                                                            break;
                                                        }
                                                        break;
                                                    case 11:
                                                        break;
                                                    case 12:
                                                        if (collectionItemView2.getId() != null) {
                                                            if (!mo2720p0()) {
                                                                BaseActivity baseActivityM16067K9 = m16067K();
                                                                ArrayList arrayListMo16068M5 = mo16068M(collectionItemView2, i10, targetName, str3);
                                                                EnumC13331b enumC13331b5 = EnumC13331b.INSTANCE;
                                                                EnumC13331b.m16897D(baseActivityM16067K9, collectionItemView2, arrayListMo16068M5, collectionItemView2.getId(), clickTargetType2, null);
                                                            }
                                                            m16057V(view, mo16063F(R.id.curator_label_fragment, view, m16067K(), collectionItemView2));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        switch (contentType) {
                                                            case 15:
                                                                if (collectionItemView2.getUrl() != null && !collectionItemView2.getUrl().isEmpty()) {
                                                                    C3674s.a aVarM19391a = C15548c1.m19391a(m16067K(), Uri.parse(collectionItemView2.getUrl()), true);
                                                                    Bundle bundle2 = aVarM19391a.f12519a;
                                                                    if (!bundle2.getBoolean("is_store_page_intent", false)) {
                                                                        Uri uri = Uri.parse(collectionItemView2.getUrl());
                                                                        Bundle bundle3 = new Bundle();
                                                                        C15548c1.f52620a.m19393b(uri, bundle3);
                                                                        if (bundle3.getInt("page_code", -1) == 27) {
                                                                            BaseActivity baseActivityM16067K10 = m16067K();
                                                                            ArrayList arrayListMo16068M6 = mo16068M(collectionItemView2, i10, targetName, str3);
                                                                            EnumC13331b enumC13331b6 = EnumC13331b.INSTANCE;
                                                                            String roomUrl2 = collectionItemView2.getRoomUrl();
                                                                            if (roomUrl2 == null) {
                                                                                roomUrl2 = collectionItemView2.getUrl();
                                                                            }
                                                                            String str11 = roomUrl2;
                                                                            HashMap map6 = new HashMap();
                                                                            map6.put("navigateTo", collectionItemView2.getTitle());
                                                                            EnumC13331b.m16921t(baseActivityM16067K10, ClickEvent.ClickTargetType.menuItem, ClickEvent.ClickActionType.NAVIGATE, collectionItemView2.getTitle(), str11, arrayListMo16068M6, map6);
                                                                        } else {
                                                                            Object tag2 = view.getTag(R.id.metrics_action_detail);
                                                                            HashMap map7 = new HashMap();
                                                                            if (tag2 instanceof C24287b) {
                                                                                C24287b c24287b2 = (C24287b) tag2;
                                                                                map7.put(c24287b2.f82021a.toString(), c24287b2.f82022b);
                                                                            } else if (tag2 instanceof kotlin.Pair) {
                                                                                kotlin.Pair pair5 = (kotlin.Pair) tag2;
                                                                                map7.put(pair5.getFirst().toString(), pair5.getSecond());
                                                                            } else if (tag2 instanceof Pair) {
                                                                                Pair pair6 = (Pair) tag2;
                                                                                map7.put(pair6.first.toString(), pair6.second);
                                                                            }
                                                                            Object tag3 = view.getTag(R.id.metrics_target_id);
                                                                            EnumC13331b.m16897D(m16067K(), collectionItemView2, mo16068M(collectionItemView2, i10, targetName, str3), tag3 instanceof String ? (String) tag3 : null, clickTargetType2, map7);
                                                                        }
                                                                        bundle2.putString("titleOfPage", collectionItemView2.getTitle());
                                                                        if (str3 != null) {
                                                                            bundle2.putString(MediaEntity.KEY_RECOMMENDATION_ID, str3);
                                                                        }
                                                                        m16057V(view, aVarM19391a);
                                                                    } else {
                                                                        BaseActivity baseActivityM16067K11 = m16067K();
                                                                        if (baseActivityM16067K11 != null) {
                                                                            C3671p.m5685b(baseActivityM16067K11, R.id.store_page_fragment_dialog, bundle2);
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
                                                                    C19360w.m25663c();
                                                                    BagConfig bagConfig = this.f42896k;
                                                                    if (bagConfig != null && bagConfig.getIsReplayInAppWebViewEnabled() && (z12 || z13)) {
                                                                        if (C0001b.m7g()) {
                                                                            C4777a.f15977a.getClass();
                                                                            if (C4777a.m7056j()) {
                                                                                Bundle bundleM2287b2 = C1360f.m2287b(R.id.replay_in_app_fragment, "intent_destination_id");
                                                                                C3671p.m5698o(view, bundleM2287b2.getInt("intent_destination_id", R.id.destination_none), bundleM2287b2);
                                                                            } else {
                                                                                C20390b.m26863b().m26867f(new CommerceUIPageEventPayload("subscribe", null, null));
                                                                            }
                                                                        } else {
                                                                            C20390b.m26863b().m26867f(new CommerceUIPageEventPayload("subscribe", null, null));
                                                                        }
                                                                        BaseActivity baseActivityM16067K12 = m16067K();
                                                                        ArrayList arrayListMo16068M7 = mo16068M(collectionItemView2, i10, targetName, str3);
                                                                        Map<String, Object> map8 = this.f42892f;
                                                                        EnumC13331b enumC13331b7 = EnumC13331b.INSTANCE;
                                                                        EnumC13331b.m16897D(baseActivityM16067K12, collectionItemView2, arrayListMo16068M7, collectionItemView2.getId(), clickTargetType2, map8);
                                                                    } else {
                                                                        ClickEvent.ClickTargetType clickTargetType4 = clickTargetType2;
                                                                        if (z11 && C19360w.m25663c()) {
                                                                            C19360w.m25662b(view, collectionItemView2.getUrl());
                                                                            BaseActivity baseActivityM16067K13 = m16067K();
                                                                            ArrayList arrayListMo16068M8 = mo16068M(collectionItemView2, i10, targetName, str3);
                                                                            Map<String, Object> map9 = this.f42892f;
                                                                            EnumC13331b enumC13331b8 = EnumC13331b.INSTANCE;
                                                                            EnumC13331b.m16897D(baseActivityM16067K13, collectionItemView2, arrayListMo16068M8, collectionItemView2.getId(), clickTargetType4, map9);
                                                                        } else {
                                                                            BaseActivity activity = m16067K();
                                                                            C13397e c13397e = C13397e.f46855a;
                                                                            C19981l.m26525g(activity, "activity");
                                                                            C13397e.m16992c(uri2, activity, null, 12);
                                                                            BaseActivity baseActivityM16067K14 = m16067K();
                                                                            ArrayList arrayListMo16068M9 = mo16068M(collectionItemView2, i10, targetName, str3);
                                                                            Map<String, Object> map10 = this.f42892f;
                                                                            EnumC13331b enumC13331b9 = EnumC13331b.INSTANCE;
                                                                            EnumC13331b.m16897D(baseActivityM16067K14, collectionItemView2, arrayListMo16068M9, collectionItemView2.getId(), clickTargetType4, map10);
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
                                    if (!mo2720p0()) {
                                        HashMap map11 = new HashMap();
                                        map11.put("navigateTo", collectionItemView2.getSocialProfileFollowStatus().toString());
                                        EnumC13331b.m16921t(m16067K(), ClickEvent.ClickTargetType.circle, ClickEvent.ClickActionType.NAVIGATE, null, null, null, map11);
                                    }
                                    Bundle bundleM2287b3 = C1360f.m2287b(R.id.action_social_profile, "intent_destination_id");
                                    bundleM2287b3.putString("key_profile_id", collectionItemView2.getId());
                                    bundleM2287b3.putString("titleOfPage", collectionItemView2.getTitle());
                                    C3671p.m5698o(view, bundleM2287b3.getInt("intent_destination_id", R.id.destination_none), bundleM2287b3);
                                    return;
                                }
                                m16057V(view, mo15927D(R.id.curator_label_fragment, view, m16067K(), collectionItemView2));
                                return;
                            }
                        }
                    }
                    String str12 = str3;
                    if (this.f42888b == null) {
                        m16067K();
                        m16058h0(collectionItemView2);
                        Pair<String, Object>[] pairArrM16060B = m16060B(view);
                        InterfaceC8239f interfaceC8239f = this.f42887a;
                        if (interfaceC8239f != null && interfaceC8239f.getItemCount() >= 1) {
                            if (pairArrM16060B == null || pairArrM16060B.length <= 0) {
                                C13606L0.m17247v(this.f42887a, collectionItemView2, m16067K(), str12, mo16068M(collectionItemView2, i10, targetName, str12), new Pair[0]);
                                return;
                            } else {
                                C13606L0.m17247v(this.f42887a, collectionItemView2, m16067K(), str12, mo16068M(collectionItemView2, i10, targetName, str12), pairArrM16060B);
                                return;
                            }
                        }
                        if (str12 != null) {
                            collectionItemView2.setRecommendationId(str12);
                        }
                        if (pairArrM16060B == null || pairArrM16060B.length <= 0) {
                            C13606L0.m17245t(collectionItemView2, m16067K(), mo2720p0(), mo16068M(collectionItemView2, i10, targetName, str12), new Pair[0]);
                            return;
                        } else {
                            C13606L0.m17245t(collectionItemView2, m16067K(), mo2720p0(), mo16068M(collectionItemView2, i10, targetName, str12), pairArrM16060B);
                            return;
                        }
                    }
                    return;
                }
                i12 = 0;
                if (!mo2720p0()) {
                    Pair<String, Object>[] pairArrM16060B2 = m16060B(view);
                    if (pairArrM16060B2 != null && pairArrM16060B2.length > 0) {
                        map = new HashMap();
                        int length = pairArrM16060B2.length;
                        while (i12 < length) {
                            Pair<String, Object> pair7 = pairArrM16060B2[i12];
                            if (pair7 != null) {
                                map.put((String) pair7.first, pair7.second);
                            }
                            i12++;
                        }
                    }
                    HashMap map12 = map;
                    BaseActivity baseActivityM16067K15 = m16067K();
                    ArrayList arrayListMo16068M10 = mo16068M(collectionItemView2, i10, targetName, str3);
                    EnumC13331b enumC13331b10 = EnumC13331b.INSTANCE;
                    EnumC13331b.m16897D(baseActivityM16067K15, collectionItemView2, arrayListMo16068M10, collectionItemView2.getId(), clickTargetType2, map12);
                    collectionItemView2 = collectionItemView2;
                }
                if (str3 != 0) {
                    collectionItemView2.setRecommendationId(str3);
                }
                m16057V(r6, mo15927D(R.id.shows_fragment, r6, m16067K(), collectionItemView2));
                return;
            }
            str = str3;
            view2 = view;
            clickTargetType = clickTargetType2;
            i11 = i10;
            c11931r = this;
            if (!c11931r.mo2720p0()) {
                BaseActivity baseActivityM16067K16 = c11931r.m16067K();
                ArrayList arrayListMo16068M11 = c11931r.mo16068M(collectionItemView2, i11, targetName, str);
                Map<String, Object> map13 = c11931r.f42892f;
                EnumC13331b enumC13331b11 = EnumC13331b.INSTANCE;
                EnumC13331b.m16897D(baseActivityM16067K16, collectionItemView2, arrayListMo16068M11, collectionItemView2.getId(), clickTargetType, map13);
                collectionItemView2 = collectionItemView2;
            }
            if (collectionItemView2 instanceof AlbumCollectionItem) {
                AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) collectionItemView2;
                ComponentCallbacksC9028o componentCallbacksC9028oM5693j3 = C3671p.m5693j(c11931r.m16067K());
                if (componentCallbacksC9028oM5693j3 instanceof AlbumFragment) {
                    String id5 = ((AlbumFragment) componentCallbacksC9028oM5693j3).m15451w1().getId();
                    String id6 = albumCollectionItem.getId();
                    if (id5 != null && id5.equals(id6)) {
                        return;
                    }
                }
            }
            if (str != null) {
                collectionItemView2.setRecommendationId(str);
            }
            m16057V(view2, c11931r.m16065H(i11, view2, c11931r.m16067K(), collectionItemView2));
        }
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: b */
    public void mo15840b(View view, CollectionItemView collectionItemView) {
        m16079c0(collectionItemView, view, null);
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m16078b0(CollectionItemView collectionItemView, int i10, C11625J c11625j) {
        if (collectionItemView instanceof ItemWrapper) {
            collectionItemView = ((ItemWrapper) collectionItemView).getSourceItem();
        }
        CollectionItemView collectionItemView2 = collectionItemView;
        if (collectionItemView2 == null || !m16087o0(collectionItemView2) || m16067K() == null || this.f42888b != null) {
            return false;
        }
        m16090s0(m16067K(), collectionItemView2, this.f42895j, i10, c11625j);
        return true;
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: c */
    public PlayerMainFragment.EnumC13745l mo15849c() {
        return null;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m16079c0(CollectionItemView collectionItemView, View view, Integer num) {
        if (collectionItemView != null) {
            int contentType = collectionItemView.getContentType();
            if (contentType != 1 && contentType != 2) {
                if (contentType == 9) {
                    BaseActivity context = m16067K();
                    C13606L0 c13606l0 = C13606L0.f47246a;
                    C19981l.m26525g(context, "context");
                    C13606L0.m17212G(context, collectionItemView, false);
                    return;
                }
                if (contentType != 14 && contentType != 27 && contentType != 36 && contentType != 42 && contentType != 30 && contentType != 31) {
                    C13606L0.m17242q(C1355a.f4117h, m16067K(), collectionItemView);
                    return;
                }
            }
            m16067K();
            m16058h0(collectionItemView);
            Object tag = view.getTag(R.id.metrics_kind);
            Pair[] pairArr = tag != null ? new Pair[]{new Pair("kind", tag)} : null;
            ArrayList arrayListMo2725L = num != null ? mo2725L(num.intValue(), collectionItemView) : null;
            if (pairArr != null) {
                C13606L0.m17245t(collectionItemView, m16067K(), mo2720p0(), arrayListMo2725L, pairArr);
            } else {
                C13606L0.m17245t(collectionItemView, m16067K(), mo2720p0(), arrayListMo2725L, new Pair[0]);
            }
        }
    }

    @Override // p747l7.InterfaceC20132b
    /* JADX INFO: renamed from: d */
    public final boolean mo16080d(int i10) {
        if (this.f42888b != null) {
            CollectionItemView itemAtIndex = this.f42887a.getItemAtIndex(i10);
            if (itemAtIndex instanceof BasePlaybackItem) {
                int playbackEndpointType = ((BasePlaybackItem) itemAtIndex).getPlaybackEndpointType();
                boolean z10 = playbackEndpointType == 2 || playbackEndpointType == 1;
                if (this.f42888b.mo3665C() && z10) {
                    itemAtIndex.getTitle();
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m16081d0(MediaEntity mediaEntity) {
        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
        EnumC13331b.m16910Q(m16067K(), collectionItemView);
        BaseActivity context = m16067K();
        C1355a c1355a = this.f42898x;
        C13606L0 c13606l0 = C13606L0.f47246a;
        C19981l.m26525g(context, "context");
        C13606L0.m17208C(collectionItemView, context, c1355a, 2, null);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m16082e0(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
        if (mediaEntity2 == null) {
            return;
        }
        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
        CollectionItemView container = mediaEntity2.toCollectionItemView(null, false);
        EnumC13331b.m16910Q(m16067K(), collectionItemView);
        BaseActivity context = m16067K();
        C1355a c1355a = this.f42898x;
        C13606L0 c13606l0 = C13606L0.f47246a;
        C19981l.m26525g(container, "container");
        C19981l.m26525g(context, "context");
        C13606L0.f47246a.getClass();
        if (C13606L0.m17234i(collectionItemView) && C13606L0.m17230e(null, collectionItemView)) {
            C4101g.m6221c(C13606L0.m17220O(context), null, null, new C13626S0(collectionItemView, context, container, c1355a, null), 3);
        }
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: f */
    public final void mo15841f(View view, CollectionItemView collectionItemView) {
        mo15846s(0, view, collectionItemView);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m16083f0(BaseShow baseShow, BaseActivity baseActivity, View view) {
        Bundle bundle = mo15927D(R.id.library_details_fragment, view, baseActivity, baseShow).f12519a;
        bundle.putString("intent_key_library_detail_title", baseShow.getTitle());
        bundle.putBoolean("intent_key_show_albums", true);
        bundle.putInt("intent_key_show_albums_for_type", 26);
        if (baseShow instanceof TvSeason) {
            bundle.putString("intent_key_library_see_more_title", baseShow.getArtistName());
        }
        bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.SHOWS.getPosition());
        C3671p.m5698o(view, bundle.getInt("intent_destination_id", R.id.destination_none), bundle);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m16084g0(CollectionItemView collectionItemView, BaseActivity baseActivity, boolean z10, View view) {
        new LibraryQueryHelper(z10).getShowSeasons(collectionItemView.getPersistentId()).m32294i(C25431a.m31570a()).m32295j(new C9018f(this, baseActivity, view, collectionItemView), C1369o.m2308e());
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: h */
    public void mo15842h(View view) {
        if (view.getId() == R.id.subscription_upsell_button) {
            boolean zM25779e = C19422c.m25779e();
            boolean z10 = C19418a1.m25761b() > 0;
            if (zM25779e || z10) {
                C20390b.m26863b().m26867f(new ShowStorePageEvent());
            } else {
                C20390b.m26863b().m26867f(new CommerceUIPageEventPayload("subscribe", "", "banner"));
            }
            EnumC13331b.m16921t(m16067K(), ClickEvent.ClickTargetType.headerItem, ClickEvent.ClickActionType.NAVIGATE, "FUSE.UpsellBanner.Subscribe", null, null, null);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public void mo2728i0(InterfaceC8239f interfaceC8239f) {
        this.f42887a = interfaceC8239f;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m16085j0(final Context context, final CollectionItemView collectionItemView, final String str, final String str2) {
        String strM16053O = m16053O(collectionItemView);
        if (strM16053O == null || strM16053O.isEmpty()) {
            C7421c.m9861a(context, collectionItemView, true).m32271a(new InterfaceC0873e() { // from class: com.apple.android.music.common.j
                @Override // p083Dh.InterfaceC0873e
                public final void accept(Object obj) {
                    String str3 = (String) obj;
                    C11931r c11931r = this.f42831a;
                    c11931r.getClass();
                    if (str3 != null) {
                        CollectionItemView collectionItemView2 = collectionItemView;
                        collectionItemView2.setUrl(str3);
                        c11931r.m16085j0(context, collectionItemView2, str, str2);
                    }
                }
            }, new C11497D0().m15767a());
            return;
        }
        if (collectionItemView.getContentType() != 3 && collectionItemView.getContentType() != 4 && collectionItemView.getContentType() != 1 && collectionItemView.getContentType() != 36) {
            m16052J(collectionItemView).m32279j(new InterfaceC0873e() { // from class: com.apple.android.music.common.l
                @Override // p083Dh.InterfaceC0873e
                public final void accept(Object obj) {
                    Intent intent = (Intent) obj;
                    C11931r c11931r = this.f42846a;
                    c11931r.getClass();
                    Intent intentCreateChooser = Intent.createChooser(intent, str);
                    intentCreateChooser.addFlags(268435456);
                    Context context2 = context;
                    if (intent.resolveActivity(context2.getPackageManager()) != null) {
                        String str3 = str2;
                        if (str3 != null) {
                            EnumC13331b.m16905L(c11931r.m16067K(), str3);
                        } else {
                            EnumC13331b.m16906M(c11931r.m16067K());
                        }
                        context2.startActivity(intentCreateChooser);
                    }
                }
            }, C1434a.f4452e);
            return;
        }
        C11649U c11649u = new C11649U();
        Bundle bundle = new Bundle();
        bundle.putSerializable("BUNDLE_KEY_ITEM", collectionItemView);
        bundle.putString("BUNDLE_KEY_TITLE", str);
        c11649u.setArguments(bundle);
        c11649u.show(m16066I().m12337M(), "ShareSheet");
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: k */
    public final void mo15850k(int i10, CollectionItemView collectionItemView) {
        ArrayList<InterfaceC11571R0.a> arrayList = this.f42893g;
        if (arrayList != null) {
            for (InterfaceC11571R0.a aVar : arrayList) {
                if (aVar != null) {
                    aVar.mo15850k(i10, collectionItemView);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m16086k0(Context context, CollectionItemView collectionItemView, int i10, Bundle bundle) {
        C4777a.f15977a.getClass();
        if (!C4777a.m7054h() || !(collectionItemView instanceof PlaybackItem) || !((PlaybackItem) collectionItemView).hasLyrics()) {
            try {
                m16052J(collectionItemView).m32279j(new C9016e(this, context), C1434a.f4452e);
                return;
            } catch (Exception unused) {
                DialogInterfaceC8598d.a aVar = new DialogInterfaceC8598d.a(context);
                aVar.m11192a(R.string.unable_to_share_lyrics);
                aVar.setPositiveButton(R.string.ok, null).m11195d();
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
        shareLyricsActionSheetFragment.show(m16066I().m12337M(), ShareLyricsActionSheetFragment.class.getSimpleName());
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: l */
    public final void mo15843l(InterfaceC11571R0.a aVar) {
        if (this.f42893g == null) {
            this.f42893g = new ArrayList();
        }
        this.f42893g.add(aVar);
    }

    /* JADX INFO: renamed from: l0 */
    public boolean mo2729l0() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo2730m(int i10) {
        if (this.f42888b == null) {
            return false;
        }
        CollectionItemView itemAtIndex = this.f42887a.getItemAtIndex(i10);
        if (this.f42888b == null) {
            return false;
        }
        if (itemAtIndex.getId() == null && itemAtIndex.getPersistentId() == 0) {
            return false;
        }
        boolean zMo3690o = this.f42888b.mo3690o(itemAtIndex.getId());
        itemAtIndex.toString();
        itemAtIndex.getTitle();
        return zMo3690o;
    }

    /* JADX INFO: renamed from: m0 */
    public boolean mo2731m0(BaseActivity baseActivity, CollectionItemView collectionItemView) {
        if (C3671p.m5694k(baseActivity) && collectionItemView.isInLibrary()) {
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

    @Override // com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: n */
    public void mo15844n(int i10, View view, CollectionItemView collectionItemView) {
        if (collectionItemView instanceof C8470d) {
            new HashMap().put("title", ((C8470d) collectionItemView).getLabel());
            BaseActivity baseActivityM16067K = m16067K();
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.DISMISS;
            ((C8470d) collectionItemView).getClass();
            EnumC13331b.m16922u(baseActivityM16067K, clickTargetType, clickActionType, "DismissX", null, null, null, null, null);
        }
        ArrayList arrayList = this.f42893g;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC11571R0.a) it.next()).mo15850k(i10, collectionItemView);
            }
        }
    }

    /* JADX INFO: renamed from: n0 */
    public boolean mo2732n0(CollectionItemView collectionItemView) {
        if (C10503a.m15114d0() == null || !((C10503a) C10503a.m15114d0()).isReady()) {
            return false;
        }
        int contentType = collectionItemView.getContentType();
        return contentType == 3 || contentType == 4 || contentType == 1 || contentType == 36 || contentType == 2 || contentType == 27 || contentType == 30 || contentType == 5;
    }

    /* JADX INFO: renamed from: o */
    public void mo15473o(int i10, CollectionItemView collectionItemView) {
        ArrayList<InterfaceC11571R0.a> arrayList = this.f42893g;
        if (arrayList != null) {
            for (InterfaceC11571R0.a aVar : arrayList) {
                if (aVar != null) {
                    aVar.mo15473o(i10, collectionItemView);
                }
            }
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final boolean m16087o0(CollectionItemView collectionItemView) {
        if (this.f42888b != null) {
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

    @Override // com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: p */
    public final void mo15845p(Map<String, Object> map) {
        this.f42891e = map;
    }

    /* JADX INFO: renamed from: p0 */
    public boolean mo2720p0() {
        return this instanceof C18886a;
    }

    /* JADX INFO: renamed from: q0 */
    public void mo16088q0(ActivityC9033t activityC9033t, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, int i10, boolean z10) {
        m16089r0(activityC9033t, collectionItemView, collectionItemView2, i10, false, z10, false, null);
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: r */
    public boolean mo15851r() {
        return false;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m16089r0(ActivityC9033t activity, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, int i10, boolean z10, boolean z11, boolean z12, C11625J c11625j) {
        C4059J0 c4059j0;
        if (z10) {
            m16072U(activity, collectionItemView, collectionItemView2, i10, z11, c11625j);
            return;
        }
        if (z11) {
            if (collectionItemView.getContentType() == 37 && collectionItemView.getSocialProfileFollowStatus() == SocialProfileStatus.PROFILE_NONE) {
                return;
            }
            C20596e c20596eM27140b = C20596e.m27140b();
            c20596eM27140b.getClass();
            C0767v.m1394e().m26791a().dsid();
            (c20596eM27140b.f66819a == null ? C20596e.m27139a(null).m32292f(c20596eM27140b.f66820b).m32293h(new C20595d(c20596eM27140b, collectionItemView)) : AbstractC25927m.m32287g(Boolean.valueOf(c20596eM27140b.f66819a.contains(collectionItemView.getId())))).m32294i(C25431a.m31570a()).m32295j(new C11953v(this, collectionItemView, activity, i10), new C11497D0().m15767a());
            return;
        }
        if (collectionItemView.getSocialProfileFollowStatus() != SocialProfileStatus.PROFILE_SELF && collectionItemView.getContentType() == 37) {
            C7759h.a aVar = C7759h.f26473a;
            C19981l.m26525g(activity, "activity");
            C4059J0 c4059j1 = C7759h.f26476d;
            if (c4059j1 != null && c4059j1.isActive() && (c4059j0 = C7759h.f26476d) != null) {
                c4059j0.mo6132a(null);
            }
            C7759h.f26476d = C4101g.m6221c(C7759h.f26474b, new C7757f(InterfaceC4046D.a.f13735a), null, new C7758g(collectionItemView, new WeakReference(activity), new WeakReference(this), null), 2);
            return;
        }
        Objects.toString(c11625j);
        boolean z13 = collectionItemView.getContentType() != 27;
        boolean z14 = c11625j != null ? c11625j.f41994j : false;
        ActionSheetDialogFragment.C11604a c11604a = new ActionSheetDialogFragment.C11604a(collectionItemView);
        c11604a.f41940b = z13 && !(this instanceof C13655e1);
        c11604a.f41941c = this.f42898x;
        c11604a.f41946h = z12;
        c11604a.f41945g = mo2731m0(m16067K(), collectionItemView);
        c11604a.f41943e = collectionItemView2;
        c11604a.f41944f = c11625j;
        c11604a.f41947i = mo16070Q();
        c11604a.f41948j = z14;
        ActionSheetDialogFragment actionSheetDialogFragmentM15886d1 = ActionSheetDialogFragment.m15886d1(c11604a);
        actionSheetDialogFragmentM15886d1.f41929c = this;
        actionSheetDialogFragmentM15886d1.show(activity.m12337M(), "actionsheet");
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null) {
            currentFocus.clearFocus();
        }
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: s */
    public boolean mo15846s(int i10, View view, CollectionItemView collectionItemView) {
        if (collectionItemView instanceof ItemWrapper) {
            collectionItemView = ((ItemWrapper) collectionItemView).getSourceItem();
        }
        CollectionItemView collectionItemView2 = collectionItemView;
        if (collectionItemView2 == null || !m16087o0(collectionItemView2) || m16067K() == null || this.f42888b != null) {
            return false;
        }
        m16090s0(m16067K(), collectionItemView2, this.f42895j, i10, null);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    /* JADX INFO: renamed from: s0 */
    public final void m16090s0(BaseActivity baseActivity, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, int i10, C11625J c11625j) {
        boolean z10;
        boolean zMo2732n0 = mo2732n0(collectionItemView);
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
        m16089r0(baseActivity, collectionItemView, collectionItemView2, i10, zMo2732n0, z10, false, c11625j);
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: t */
    public void mo15847t(View view, CollectionItemView collectionItemView) {
        if (this.f42888b != null) {
            return;
        }
        if (collectionItemView instanceof ItemWrapper) {
            collectionItemView = ((ItemWrapper) collectionItemView).getSourceItem();
        }
        if (C10503a.m15114d0() == null || !((C10503a) C10503a.m15114d0()).isReady()) {
            m16059u0(m16067K());
            return;
        }
        if (C10503a.m15114d0() == null || !((C10503a) C10503a.m15114d0()).isReady()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7054h()) {
                return;
            }
            C20390b.m26863b().m26867f(new UpsellEvent(collectionItemView));
            return;
        }
        if (collectionItemView instanceof BaseContentItem) {
            if (!collectionItemView.isAvailable()) {
                C20390b c20390bM26863b = C20390b.m26863b();
                collectionItemView.getTitle();
                c20390bM26863b.m26867f(new ShowSongRevokedDialogEvent());
                return;
            }
            if (!collectionItemView.isInLibrary()) {
                BaseContentItem baseContentItem = (BaseContentItem) collectionItemView;
                if (!baseContentItem.isDownloading()) {
                    C18715d c18715dM24829d = C18715d.m24829d();
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                    c18715dM24829d.getClass();
                    if (C18715d.m24831f(contextM15193a)) {
                        EnumC13331b.m16919r(m16067K(), collectionItemView);
                        C1369o.m2304a(baseContentItem, m16067K());
                        return;
                    } else {
                        C18715d c18715dM24829d2 = C18715d.m24829d();
                        BaseActivity baseActivityM16067K = m16067K();
                        c18715dM24829d2.getClass();
                        C18715d.m24834i(baseActivityM16067K);
                        return;
                    }
                }
            }
            if (!collectionItemView.isDownloaded()) {
                BaseActivity context = m16067K();
                BaseContentItem downloadItem = (BaseContentItem) collectionItemView;
                C12357a c12357a = C12357a.f44236a;
                C19981l.m26525g(context, "context");
                C19981l.m26525g(downloadItem, "downloadItem");
                C12357a.m16308d(context, downloadItem, false, 28);
                return;
            }
            if (MediaTransferService.f50588f == MediaTransferService.EnumC14813b.ONGOING) {
                BaseActivity baseActivityM16067K2 = m16067K();
                C11378b.c cVar = new C11378b.c();
                cVar.f41406a = m16067K().getResources().getString(R.string.move_offline_assets_while_removing_alert_title);
                cVar.f41407b = MediaTransferService.f50587e == EnumC12368g.SDCARD ? m16067K().getResources().getString(R.string.move_offline_assets_to_sdcard_while_removing_alert_message) : m16067K().getResources().getString(R.string.move_offline_assets_to_device_while_removing_alert_message);
                baseActivityM16067K2.mo15647l0(cVar);
                return;
            }
            if (m16067K() != null) {
                if (!collectionItemView.isInLibrary()) {
                    C1369o.m2329z((BaseContentItem) collectionItemView, this.f42884H);
                    return;
                }
                BaseActivity activity = m16067K();
                BaseContentItem item = (BaseContentItem) collectionItemView;
                boolean z10 = this.f42884H;
                C19981l.m26525g(activity, "activity");
                C19981l.m26525g(item, "item");
                C11721s.m15944f(activity, item, z10, false, 48);
            }
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m16091t0(CollectionItemView collectionItemView, C7754c.b bVar, int i10) {
        new C7754c();
        List listAsList = Arrays.asList(collectionItemView.getId());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ids", new JSONArray((Collection) listAsList));
            jSONObject.put("actionType", bVar.name());
        } catch (JSONException unused) {
        }
        String jsonBody = jSONObject.toString();
        C19981l.m26525g(jsonBody, "jsonBody");
        new C3747a(new C19877A(jsonBody)).m32294i(C25431a.m31570a()).m32295j(new C12173w(this, bVar, collectionItemView, i10), new C11497D0().m15767a());
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: v */
    public boolean mo15852v() {
        return false;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m16092v0(CollectionItemView collectionItemView, boolean z10) {
        BaseActivity baseActivityM16067K = m16067K();
        if (baseActivityM16067K != null && (collectionItemView instanceof BaseContentItem) && collectionItemView.isInLibrary()) {
            if (C10503a.m15114d0() == null || !((C10503a) C10503a.m15114d0()).isReady()) {
                m16059u0(baseActivityM16067K);
                return;
            }
            BaseContentItem item = (BaseContentItem) collectionItemView;
            C19981l.m26525g(item, "item");
            C11721s.m15944f(baseActivityM16067K, item, z10, true, 32);
        }
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: x */
    public void mo2734x(View view, CollectionItemView collectionItemView) {
        C3674s.a aVarMo16062E = mo16062E(m16067K(), R.id.action_room, collectionItemView, collectionItemView.getRoomUrl(), view);
        Bundle bundle = aVarMo16062E.f12519a;
        if (m16067K() != null) {
            bundle.putString(Event.PAGE_TYPE, m16067K().getMetricPageType());
            if (bundle.getString("adamId") == null) {
                bundle.putString("adamId", m16067K().getMetricPageId());
            }
        }
        if (collectionItemView instanceof PageModule) {
            PageModule pageModule = (PageModule) collectionItemView;
            bundle.putString("sectionName", pageModule.getSectionName());
            pageModule.getContentItems();
            bundle.putSerializable("arrayListOfIds", new ArrayList(pageModule.getContentIds()));
        }
        if (collectionItemView instanceof C3675t) {
            UserProfile userProfile = ((C3675t) collectionItemView).f12521a;
            Bundle bundleM2287b = C1360f.m2287b(R.id.action_social_profile, "intent_destination_id");
            bundleM2287b.putString("key_profile_id", userProfile.getSocialProfileId());
            bundleM2287b.putBoolean("intent_key_is_top_level_activity", true);
            bundleM2287b.putString("titleOfPage", userProfile.getName());
            aVarMo16062E = new C3674s.a(bundleM2287b);
        }
        m16076Z(aVarMo16062E, collectionItemView, view);
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: y */
    public final void mo15848y(final int i10, View view, final CollectionItemView collectionItemView) {
        String metricPageContext;
        int i11 = 5;
        m16067K();
        if (C7754c.m10237e()) {
            Bundle bundleM2291d = null;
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
                    BaseActivity baseActivityM16067K = m16067K();
                    if (baseActivityM16067K != null) {
                        BaseActivity baseActivityM16067K2 = m16067K();
                        if (baseActivityM16067K2 != null && (metricPageContext = baseActivityM16067K2.getMetricPageContext()) != null) {
                            bundleM2291d = C1361g.m2291d(Event.PAGE_CONTEXT, metricPageContext);
                        }
                        C3671p.m5685b(baseActivityM16067K, R.id.social_onboarding_follow_friends, bundleM2291d);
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
                C3671p.m5698o(view, bundle.getInt("intent_destination_id", R.id.destination_none), bundle);
                HashMap map = new HashMap();
                map.put("action", "edit");
                EnumC13331b.m16921t(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, str, collectionItemView.getUrl(), null, map);
                return;
            }
            C4777a.f15977a.getClass();
            if (!C4777a.m7056j()) {
                Bundle bundle2 = new Bundle();
                bundle2.putSerializable("SOCIAL_ITEM", collectionItemView);
                BaseActivity baseActivityM16067K3 = m16067K();
                if (baseActivityM16067K3 != null) {
                    C3671p.m5685b(baseActivityM16067K3, R.id.social_upsell_fragment, bundle2);
                }
                if (view instanceof CustomTextToggleButton) {
                    CustomTextToggleButton customTextToggleButton = (CustomTextToggleButton) view;
                    customTextToggleButton.setChecked(!customTextToggleButton.isChecked());
                }
            }
            int i12 = b.f42902a[collectionItemView.getSocialProfileFollowStatus().ordinal()];
            if (i12 == 1) {
                String profileId = collectionItemView.getId();
                C7767p c7767p = C7767p.f26509a;
                C19981l.m26525g(profileId, "profileId");
                C7761j c7761j = new C7761j(profileId, null);
                C7767p.f26509a.getClass();
                new C3747a(new C7762k(c7761j, "follow", profileId)).m32294i(C25431a.m31570a()).m32295j(new InterfaceC0873e() { // from class: com.apple.android.music.common.m
                    @Override // p083Dh.InterfaceC0873e
                    public final void accept(Object obj) {
                        SocialProfileStatus socialProfileStatus2 = (SocialProfileStatus) obj;
                        C11931r c11931r = this.f42855a;
                        c11931r.getClass();
                        SocialProfileStatus socialProfileStatus3 = SocialProfileStatus.PROFILE_NONE;
                        CollectionItemView collectionItemView2 = collectionItemView;
                        if (socialProfileStatus2 != socialProfileStatus3) {
                            collectionItemView2.setSocialProfileFollowStatus(socialProfileStatus2);
                        }
                        c11931r.mo15473o(i10, collectionItemView2);
                        if (socialProfileStatus2 == SocialProfileStatus.PROFILE_FOLLOWING) {
                            C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.PROFILE_FOLLOW, collectionItemView2.getTitle().trim()));
                        } else if (socialProfileStatus2 == SocialProfileStatus.PROFILE_FOLLOW_REQUESTED) {
                            C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.PROFILE_FOLLOW_REQUESTED, collectionItemView2.getTitle().trim()));
                        }
                    }
                }, new C0479e(view, i11));
                HashMap map2 = new HashMap();
                map2.put("action", EnumC8471e.follow.name());
                EnumC13331b.m16921t(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, null, null, null, map2);
                return;
            }
            if (i12 == 2) {
                String profileId2 = collectionItemView.getId();
                C7767p c7767p2 = C7767p.f26509a;
                C19981l.m26525g(profileId2, "profileId");
                C7766o c7766o = new C7766o(profileId2, null);
                C7767p.f26509a.getClass();
                new C3747a(new C7762k(c7766o, "unfollow", profileId2)).m32294i(C25431a.m31570a()).m32295j(new InterfaceC0873e() { // from class: com.apple.android.music.common.n
                    @Override // p083Dh.InterfaceC0873e
                    public final void accept(Object obj) {
                        SocialProfileStatus socialProfileStatus2 = (SocialProfileStatus) obj;
                        C11931r c11931r = this.f42863a;
                        c11931r.getClass();
                        C19403T0.m25717e().m25683h(C19403T0.f62145m, Boolean.TRUE);
                        SocialProfileStatus socialProfileStatus3 = SocialProfileStatus.PROFILE_NONE;
                        CollectionItemView collectionItemView2 = collectionItemView;
                        if (socialProfileStatus2 != socialProfileStatus3) {
                            collectionItemView2.setSocialProfileFollowStatus(socialProfileStatus2);
                        }
                        c11931r.mo15473o(i10, collectionItemView2);
                        C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.PROFILE_UNFOLLOW, collectionItemView2.getTitle().trim()));
                    }
                }, new C0479e(view, i11));
                HashMap map3 = new HashMap();
                map3.put("action", EnumC8471e.unfollow.name());
                EnumC13331b.m16921t(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, str, collectionItemView.getUrl(), null, map3);
                return;
            }
            if (i12 == 3) {
                String profileId3 = collectionItemView.getId();
                C7767p c7767p3 = C7767p.f26509a;
                C19981l.m26525g(profileId3, "profileId");
                C7766o c7766o2 = new C7766o(profileId3, null);
                C7767p.f26509a.getClass();
                new C3747a(new C7762k(c7766o2, "unfollow", profileId3)).m32294i(C25431a.m31570a()).m32295j(new C3977g(this, i10, collectionItemView), new C0479e(view, i11));
                HashMap map4 = new HashMap();
                map4.put("action", EnumC8471e.removeFollowRequest.name());
                EnumC13331b.m16921t(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, str, collectionItemView.getUrl(), null, map4);
                return;
            }
            if (i12 != 4) {
                return;
            }
            String profileId4 = collectionItemView.getId();
            C7767p c7767p4 = C7767p.f26509a;
            C19981l.m26525g(profileId4, "profileId");
            C7765n c7765n = new C7765n(profileId4, null);
            C7767p.f26509a.getClass();
            new C3747a(new C7762k(c7765n, "unblock", profileId4)).m32294i(C25431a.m31570a()).m32295j(new InterfaceC0873e() { // from class: com.apple.android.music.common.o
                @Override // p083Dh.InterfaceC0873e
                public final void accept(Object obj) {
                    SocialProfileStatus socialProfileStatus2 = (SocialProfileStatus) obj;
                    C11931r c11931r = this.f42869a;
                    c11931r.getClass();
                    SocialProfileStatus socialProfileStatus3 = SocialProfileStatus.PROFILE_NONE;
                    CollectionItemView collectionItemView2 = collectionItemView;
                    if (socialProfileStatus2 != socialProfileStatus3) {
                        collectionItemView2.setSocialProfileFollowStatus(socialProfileStatus2);
                    }
                    c11931r.mo15473o(i10, collectionItemView2);
                    C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.PROFILE_UNBLOCK, collectionItemView2.getTitle().trim()));
                    C4594f.m6896a(new C4589a(EnumC15618e.SOCIAL_PROFILE_BLOCK_STATUS_CHANGED));
                }
            }, new C0479e(view, i11));
            HashMap map5 = new HashMap();
            map5.put("action", EnumC8471e.unblock.name());
            EnumC13331b.m16921t(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, str, collectionItemView.getUrl(), null, map5);
        }
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: z */
    public void mo2737z(int i10, View view, CollectionItemView collectionItemView) {
        m16077a0(collectionItemView, view, i10, null);
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: e */
    public void mo2727e(CompoundButton compoundButton, boolean z10, CollectionItemView collectionItemView, int i10) {
    }
}
