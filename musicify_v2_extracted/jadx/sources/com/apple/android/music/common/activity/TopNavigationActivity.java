package com.apple.android.music.common.activity;

import C3.C0993k;
import C9.C1012e;
import J3.C1364v;
import J3.C1365w;
import M5.EnumC1649i;
import N5.Z;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.DialogFlowViewModel;
import com.apple.android.music.commerce.events.ExplicitTimeStampUpdatedEvent;
import com.apple.android.music.commerce.events.StoreFrontUpdateEvent;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.event.UpsellEvent;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.events.ConnectedToCellularEvent;
import com.apple.android.music.events.ConnectedToNetworkEvent;
import com.apple.android.music.events.ConnectedToWifiEvent;
import com.apple.android.music.events.NoNetworkEvent;
import com.apple.android.music.events.RecentlyPlayedUpdateEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.medialibrary.actions.AddToLibraryMLAction;
import com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.ItemLoveSuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromPlaylistSuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.model.subscription.MusicReason;
import com.apple.android.music.navigation.deeplink.C3836e;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.pushnotifications.jobschedule.InappNotificationSyncWorker;
import com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.B0;
import com.apple.android.music.utils.C4147f;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.EnumC4182x;
import com.apple.android.music.utils.J0;
import com.apple.android.music.utils.K0;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.utils.f1;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p202ja.C5107c;
import p202ja.E0;
import p202ja.L0;
import p202ja.T0;
import p202ja.U;
import p202ja.a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TopNavigationActivity extends BaseActivity {

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static boolean f41292a1;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public C4147f f41293S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public Q7.i f41294T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public boolean f41295U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public boolean f41296V0 = false;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public String f41297W0 = "";

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public DialogFlowViewModel f41298X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public final a f41299Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public O f41300Z0;

    public TopNavigationActivity() {
        new p204jc.a();
        new Q7.g();
        this.f41299Y0 = new a();
    }

    public static void c1(UserProfile userProfile) {
        if (userProfile == null || !userProfile.getIsOnBoarded()) {
            return;
        }
        T0 t9 = T0.f60558a;
        new Mh.a(new p224kb.v(((Boolean) T0.e().d(T0.f60569m, Boolean.TRUE)).booleanValue())).j(new C1364v(4), new C1365w(3));
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final void L0() {
        super.L0();
        this.f41154I0.observeEvent(13, new BasePropertiesChangeViewModelObserver(this) { // from class: com.apple.android.music.common.activity.TopNavigationActivity.2
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Object obj) {
                boolean z10 = TopNavigationActivity.f41292a1;
                TopNavigationActivity.this.d1(true, false);
            }
        });
        this.f41154I0.observeEvent(14, new BasePropertiesChangeViewModelObserver(this) { // from class: com.apple.android.music.common.activity.TopNavigationActivity.3
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Object obj) {
                boolean z10 = TopNavigationActivity.f41292a1;
                TopNavigationActivity.this.d1(true, true);
            }
        });
        this.f41154I0.observeAttribute(46, new BasePropertiesChangeViewModelObserver<Integer>(this) { // from class: com.apple.android.music.common.activity.TopNavigationActivity.4
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Integer num) {
                TopNavigationActivity topNavigationActivity = TopNavigationActivity.this;
                int iIntValue = num.intValue();
                J9.a aVar = (J9.a) topNavigationActivity.f41155J0.getAttributeValue(32, J9.a.class);
                if (aVar != null) {
                    String playlistProperty = aVar.getPlaylistProperty(J6.f.a.PLAYLIST_NAME);
                    int iCharCount = 0;
                    if (iIntValue > 0) {
                        if (playlistProperty != null) {
                            int length = playlistProperty.length();
                            while (iCharCount < length) {
                                int iCodePointAt = playlistProperty.codePointAt(iCharCount);
                                if (!Character.isWhitespace(iCodePointAt)) {
                                    topNavigationActivity.f41298X0.notifyPromptMessage(topNavigationActivity.getResources().getQuantityString(R.plurals.playlist_edit_add_music_feedback, iIntValue, num, playlistProperty));
                                    return;
                                }
                                iCharCount += Character.charCount(iCodePointAt);
                            }
                        }
                        topNavigationActivity.f41298X0.notifyPromptMessage(topNavigationActivity.getResources().getQuantityString(R.plurals.playlist_edit_add_music_feedback_newplaylist, iIntValue, num));
                        return;
                    }
                    if (playlistProperty != null) {
                        int length2 = playlistProperty.length();
                        while (iCharCount < length2) {
                            int iCodePointAt2 = playlistProperty.codePointAt(iCharCount);
                            if (!Character.isWhitespace(iCodePointAt2)) {
                                topNavigationActivity.f41298X0.notifyPromptMessage(topNavigationActivity.getString(R.string.playlist_edit_add_music_header, playlistProperty));
                                return;
                            }
                            iCharCount += Character.charCount(iCodePointAt2);
                        }
                    }
                    topNavigationActivity.f41298X0.notifyPromptMessage(topNavigationActivity.getString(R.string.playlist_edit_add_music_header_newplaylist));
                }
            }
        });
        this.f41154I0.observeEvent(69, new BasePropertiesChangeViewModelObserver<Boolean>(this) { // from class: com.apple.android.music.common.activity.TopNavigationActivity.5
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Boolean bool) {
                TopNavigationActivity.this.f41155J0.setAttributeValue(46, 0);
            }
        });
        this.f41154I0.observeEvent(80, new BasePropertiesChangeViewModelObserver<Bundle>(this) { // from class: com.apple.android.music.common.activity.TopNavigationActivity.6
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Bundle bundle) {
                boolean z10 = TopNavigationActivity.f41292a1;
                TopNavigationActivity.this.B0(80, bundle);
            }
        });
        this.f41154I0.observeAttribute(47, new BasePropertiesChangeViewModelObserver<Boolean>(this) { // from class: com.apple.android.music.common.activity.TopNavigationActivity.7
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Boolean bool) {
                TopNavigationActivity topNavigationActivity = TopNavigationActivity.this;
                boolean zBooleanValue = ((Boolean) topNavigationActivity.f41155J0.getAttributeValue(47, Boolean.class)).booleanValue();
                if (topNavigationActivity.findViewById(R.id.activity_offline_feedback) != null) {
                    topNavigationActivity.findViewById(R.id.activity_offline_feedback).setVisibility(zBooleanValue ? 0 : 8);
                }
            }
        });
    }

    public abstract BaseActivityFragment Y0();

    public abstract BaseActivityFragment Z0();

    public final N8.q a1() {
        p218k5.e eVar = M().f30903y;
        return eVar instanceof N8.q ? (N8.q) eVar : new N8.a();
    }

    public final void b1() {
        C5107c c5107c = C5107c.f60731a;
        c5107c.getClass();
        E0 e0F = C5107c.f();
        Boolean bool = Boolean.FALSE;
        O2.e.a<Boolean> aVar = C5107c.f60723S;
        if (((Boolean) e0F.d(aVar, bool)).booleanValue()) {
            c5107c.getClass();
            C5107c.f().h(aVar, bool);
            PushNotificationsHandler.forceInappNotificationsSyncJob();
        }
        if (this.f41294T0 == null) {
            this.f41294T0 = new Q7.i(this);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            InappNotificationsDB.getInstance(AppleMusicApplication.a.a()).addDBChangeListener(this.f41294T0);
        }
    }

    public final void d1(boolean z10, boolean z11) {
        final int i10 = C4153i.i();
        Objects.toString(D1.v.e().d().lastBagConfig());
        if (L0.d()) {
            return;
        }
        if (!z10) {
            L0 l10 = L0.f60507a;
            if (((Boolean) L0.a().d(L0.f60518m, Boolean.FALSE)).booleanValue()) {
                return;
            }
        }
        if (i10 != 2 || (i10 == 2 && !C4153i.z())) {
            C4153i.z();
            com.apple.android.music.settings.fragment.p pVar = new com.apple.android.music.settings.fragment.p(this, new com.apple.android.music.settings.fragment.p.a() { // from class: com.apple.android.music.common.activity.N
                @Override // com.apple.android.music.settings.fragment.p.a
                public final void b(View view, boolean z12) {
                    boolean z13 = TopNavigationActivity.f41292a1;
                    int i11 = i10;
                    if (i11 == 1) {
                        U.d(z12);
                    }
                    Context context = view.getContext();
                    if (!z12) {
                        L0.g(false);
                        C4153i.A(context, false);
                        return;
                    }
                    if (L0.f()) {
                        M9.p.a(context, R.id.action_settings);
                        return;
                    }
                    if (i11 != 2) {
                        L0.g(true);
                        C4153i.A(context, true);
                        if (context instanceof TopNavigationActivity) {
                            ((TopNavigationActivity) context).A0(8);
                            return;
                        }
                        return;
                    }
                    if (C4153i.z()) {
                        C4153i.z();
                        L0.g(true);
                        C4153i.A(context, true);
                        if (context instanceof TopNavigationActivity) {
                            ((TopNavigationActivity) context).A0(8);
                            return;
                        }
                        return;
                    }
                    if (context instanceof TopNavigationActivity) {
                        TopNavigationActivity topNavigationActivity = (TopNavigationActivity) context;
                        K0 k10 = new K0("korAgeVerificationUrl");
                        k10.f51143c = topNavigationActivity.f41297W0;
                        topNavigationActivity.q0(k10);
                    }
                }
            });
            String string = getResources().getString(z11 ? R.string.play_explicit_container_with_content_restriction_title : R.string.explicit_dialog_title_first_launch);
            String string2 = getResources().getString(z11 ? R.string.play_explicit_container_with_content_restriction_action_without_pin : R.string.explicit_dialog_desc_first_launch);
            pVar.f40223a = string;
            pVar.f40224b = string2;
            C3368b c3368bA = pVar.a();
            c3368bA.setCancelable(false);
            c3368bA.show(M(), "b");
            L0.a().h(L0.f60518m, Boolean.TRUE);
        }
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    public final void f0() {
        A0(3);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    public final void g0(Error error) {
        super.g0(error);
        A0(2);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    public final String getMetricPageContext() {
        return a1().getMetricPageContext();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        return new HashMap<>();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    public final String getMetricPageId() {
        return a1().getMetricPageId();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    public final String getMetricPageType() {
        return a1().getMetricPageType();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    public final boolean isMetricImpressionEnabled() {
        return a1().isMetricImpressionEnabled();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, androidx.fragment.app.ActivityC2871t, p089e.i, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        a1.m();
        Objects.toString(intent);
        if (i10 == 1008 || i10 == 3457) {
            Qb.a.f15781a.getClass();
            Qb.a.h();
            if (i11 != -1 || !Qb.a.h()) {
                C3836e c3836e = C3836e.f45607a;
                com.apple.android.music.navigation.deeplink.A.f45557a.getClass();
                com.apple.android.music.navigation.deeplink.A.c(i11, intent, this);
                return;
            } else {
                Objects.toString(intent);
                com.apple.android.music.navigation.deeplink.A.a aVar = com.apple.android.music.navigation.deeplink.A.f45558b;
                if (aVar == null) {
                    return;
                }
                com.apple.android.music.navigation.deeplink.A.f45557a.getClass();
                com.apple.android.music.navigation.deeplink.A.f(aVar.f45564d, aVar.f45565e, aVar.f45562b, this);
                return;
            }
        }
        if (i10 == 1007 && i11 == -1 && intent != null) {
            toString();
            if (intent.hasExtra("key_needs_family_setup")) {
                super.onActivityResult(i10, i11, intent);
                return;
            } else {
                super.onActivityResult(i10, i11, intent);
                return;
            }
        }
        if (i10 != 1001 || i11 != -1) {
            if (i10 == 34) {
                b1();
                if (intent == null || !intent.hasExtra("key_close_goto_url")) {
                    return;
                }
                super.onActivityResult(1001, i11, intent);
                return;
            }
            if (i10 != 21) {
                super.onActivityResult(i10, i11, intent);
                return;
            }
            Qb.a.f15781a.getClass();
            if (Qb.a.j()) {
                P0();
                return;
            }
            return;
        }
        toString();
        Objects.toString(intent);
        if (intent != null && (intent.hasExtra("key_needs_family_setup") || intent.hasExtra("key_close_goto_url"))) {
            super.onActivityResult(i10, i11, intent);
            return;
        }
        if (intent != null && intent.hasExtra("key_needs_subscription_management")) {
            startActivity(new Intent(this, (Class<?>) AccountSettingsSubscriptionActivity.class));
            return;
        }
        if (intent != null && intent.hasExtra("key_cancel_url")) {
            i0(new G7.a(intent.getStringExtra("key_cancel_url"), true));
        } else if (!this.f41296V0) {
            super.onActivityResult(i10, i11, intent);
        } else {
            this.f41296V0 = false;
            d1(false, false);
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p212k.d, android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
        super.onContentChanged();
        UserProfile userProfileC = Xa.c.c();
        if (userProfileC == null || !Xa.c.e() || this.f41164p0 == null) {
            c1(userProfileC);
            return;
        }
        Qb.a.f15781a.getClass();
        if (Qb.a.h()) {
            T0 t9 = T0.f60558a;
            ((Boolean) T0.e().d(T0.l, Boolean.FALSE)).getClass();
            if (Xa.c.e() && userProfileC.getIsOnBoarded() && !userProfileC.getIsOnboardingBlocked() && userProfileC.getDiscoverabilityConsentVersion() < 1) {
                M9.p.a(this, R.id.social_privacy_consent);
            }
        }
        c1(userProfileC);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View[] viewArr = {findViewById(R.id.activity_offline_feedback), findViewById(R.id.activity_addmusic_feedback)};
        View viewFindViewById = findViewById(R.id.main_title);
        if (this.f41300Z0 == null) {
            this.f41300Z0 = new O(this, viewFindViewById, viewArr);
            if (viewFindViewById != null) {
                viewFindViewById.getViewTreeObserver().addOnGlobalLayoutListener(this.f41300Z0);
            }
        }
        f0 viewModelStore = getViewModelStore();
        e0.c defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(DialogFlowViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f41298X0 = (DialogFlowViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        Intent intent = getIntent();
        if (bundle == null && intent != null) {
            Intent intent2 = getIntent();
            a1.f60659a.getClass();
            if (!((Boolean) a1.j().d(a1.f60655F, Boolean.FALSE)).booleanValue()) {
                this.f41295U0 = true;
            } else if (intent2.hasExtra("key_close_goto_url")) {
                Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(intent2.getStringExtra("key_close_goto_url")));
                if (intent3.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent3);
                }
            } else if (intent2.getBundleExtra("intent_key_bundle_extra") != null && intent2.getBundleExtra("intent_key_bundle_extra").getBoolean("intent_key_is_nativepage_url", false)) {
                Bundle bundleExtra = intent2.getBundleExtra("intent_key_bundle_extra");
                K0 k10 = new K0(bundleExtra.getString(Event.PAGE_TYPE));
                k10.f51144d = (HashMap) bundleExtra.getSerializable("intent_key_bundle_extra");
                W(k10);
            }
        }
        this.f41293S0 = new C4147f(this, M());
        if (bundle != null) {
            this.f39974k0 = bundle.getString("store_front_id");
        }
        if (f41292a1 || !A.b.g()) {
            return;
        }
        f41292a1 = true;
        Z zE = Z.e();
        if (zE == null) {
            throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
        }
        M5.B.a aVar = new M5.B.a(InappNotificationSyncWorker.class, 7L, TimeUnit.DAYS);
        aVar.f12245c.add(PushNotificationsHandler.TAG_INAPP_NOTIF_PERIODIC_WORK_REQUEST);
        zE.d(PushNotificationsHandler.TAG_INAPP_NOTIF_PERIODIC_WORK_REQUEST, EnumC1649i.KEEP, aVar.a());
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onDestroy() {
        this.f41293S0 = null;
        if (this.f41294T0 != null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            InappNotificationsDB.getInstance(AppleMusicApplication.a.a()).removeDBChangeListener(this.f41294T0);
            this.f41294T0 = null;
        }
        this.f41154I0.clearAllObservers(this);
        View viewFindViewById = findViewById(R.id.main_title);
        if (this.f41300Z0 != null && viewFindViewById != null) {
            viewFindViewById.getViewTreeObserver().removeOnGlobalLayoutListener(this.f41300Z0);
            this.f41300Z0 = null;
        }
        super.onDestroy();
    }

    public void onEventMainThread(CommerceUIPageEventPayload commerceUIPageEventPayload) {
        K0 k10 = new K0(commerceUIPageEventPayload.f51550a);
        k10.f51143c = commerceUIPageEventPayload.f51551b;
        k10.f51142b = commerceUIPageEventPayload.f51552c;
        k10.f51145e = commerceUIPageEventPayload.f51553d;
        q0(k10);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p089e.i, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        B0(4, intent);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onResume() {
        super.onResume();
        Qb.a.f15781a.getClass();
        if (a1.h() == MusicReason.INVALID_TOKEN) {
            p0(null);
        }
        if (this.f41295U0) {
            this.f41295U0 = false;
            a1.m();
            if (C4153i.s() == EnumC4182x.HAS_CIP_LINKED_INDICATOR) {
                SingleLiveEventObservable<G7.a> singleLiveEventObservable = StoreListener.f51171a;
                StoreListener.c(new StoreListener.c());
            } else {
                K0 k10 = new K0("subscribe");
                k10.f51142b = "welcomeAppLaunch";
                q0(k10);
            }
        }
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("store_front_id", this.f39974k0);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f41293S0.a();
        String strK = D1.v.e().k();
        String str = this.f39974k0;
        if (str != null && !str.equals(strK)) {
            this.f39974k0 = strK;
            d1(false, false);
            A0(8);
        }
        b1();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.common.P0
    public final boolean useWidescreenLayout() {
        return Y0() != null ? Y0().useWidescreenLayout() : f1.j(this);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final int w0() {
        return 0;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final String x0() {
        return this.f41297W0;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public View y0() {
        return findViewById(R.id.content_layout);
    }

    public void onEventMainThread(UpsellEvent upsellEvent) {
        Intent intentE;
        Qb.a.f15781a.getClass();
        if (Qb.a.k()) {
            J0 j10 = this.f39973j0;
            String str = this.f41297W0;
            j10.getClass();
            s0(J0.e(this, "carrierAccountLinking", "upsell", null, str, null), 1001);
            return;
        }
        if (C4153i.s() != EnumC4182x.NOT_CIP_ELIGIBLE) {
            return;
        }
        if (J0.h(this, "contextualUpsell")) {
            CollectionItemView collectionItemView = upsellEvent.f41427a;
            K0 k10 = new K0("contextualUpsell");
            k10.f51143c = this.f41297W0;
            if (collectionItemView != null) {
                k10.f51145e = C1012e.i(collectionItemView);
            }
            W(k10);
            return;
        }
        CollectionItemView collectionItemView2 = upsellEvent.f41427a;
        String str2 = this.f41297W0;
        HashMap map = new HashMap();
        if (collectionItemView2 == null) {
            intentE = J0.e(this, "subscribe", "upsell", null, null, map);
        } else {
            String strA = B0.a(collectionItemView2);
            map.put("adamId", collectionItemView2.getId());
            intentE = J0.e(this, "contextualUpsell", "upsell", strA, str2, map);
        }
        s0(intentE, 1001);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.fragment.app.G.m {
        public a() {
        }

        @Override // androidx.fragment.app.G.m
        public final void a(ComponentCallbacksC2867o componentCallbacksC2867o) {
            if (i(componentCallbacksC2867o)) {
                return;
            }
            BaseActivityFragment baseActivityFragment = (BaseActivityFragment) componentCallbacksC2867o;
            baseActivityFragment.onFragmentChange(false);
            TopNavigationActivity.this.f41174z0 = baseActivityFragment.getF26924a();
        }

        @Override // androidx.fragment.app.G.m
        public final void b(ComponentCallbacksC2867o componentCallbacksC2867o) {
            i(componentCallbacksC2867o);
        }

        @Override // androidx.fragment.app.G.m
        public final void c(ComponentCallbacksC2867o componentCallbacksC2867o) {
            if (i(componentCallbacksC2867o)) {
                return;
            }
            TopNavigationActivity.this.V0(componentCallbacksC2867o);
        }

        @Override // androidx.fragment.app.G.m
        public final void e(ComponentCallbacksC2867o componentCallbacksC2867o) {
            if (i(componentCallbacksC2867o)) {
                return;
            }
            BaseActivityFragment baseActivityFragment = (BaseActivityFragment) componentCallbacksC2867o;
            baseActivityFragment.onFragmentChange(false);
            TopNavigationActivity topNavigationActivity = TopNavigationActivity.this;
            topNavigationActivity.f41174z0 = baseActivityFragment.getF26924a();
            topNavigationActivity.T0(componentCallbacksC2867o);
        }

        @Override // androidx.fragment.app.G.m
        public final void g(androidx.fragment.app.G g10, ComponentCallbacksC2867o componentCallbacksC2867o, View view, Bundle bundle) {
            if (i(componentCallbacksC2867o)) {
                return;
            }
            BaseActivityFragment baseActivityFragment = (BaseActivityFragment) componentCallbacksC2867o;
            baseActivityFragment.onFragmentChange(false);
            TopNavigationActivity topNavigationActivity = TopNavigationActivity.this;
            topNavigationActivity.f41174z0 = baseActivityFragment.getF26924a();
            topNavigationActivity.T0(componentCallbacksC2867o);
        }

        @Override // androidx.fragment.app.G.m
        public final void h(ComponentCallbacksC2867o componentCallbacksC2867o) {
            if (i(componentCallbacksC2867o)) {
                return;
            }
            TopNavigationActivity.this.V0(componentCallbacksC2867o);
        }

        public final boolean i(ComponentCallbacksC2867o componentCallbacksC2867o) {
            if (!(componentCallbacksC2867o instanceof BaseActivityFragment)) {
                return true;
            }
            if (componentCallbacksC2867o.getLifecycle().b() == AbstractC2922u.b.DESTROYED) {
                return false;
            }
            TopNavigationActivity topNavigationActivity = TopNavigationActivity.this;
            return (componentCallbacksC2867o == topNavigationActivity.Y0() || componentCallbacksC2867o == topNavigationActivity.Z0()) ? false : true;
        }

        @Override // androidx.fragment.app.G.m
        public final void f(ComponentCallbacksC2867o componentCallbacksC2867o) {
        }

        @Override // androidx.fragment.app.G.m
        public final void d(ComponentCallbacksC2867o componentCallbacksC2867o, Bundle bundle) {
        }
    }

    public void onEventMainThread(StoreFrontUpdateEvent storeFrontUpdateEvent) {
        A0(8);
        storeFrontUpdateEvent.getClass();
        this.f39974k0 = null;
        L0.a().h(L0.f60518m, Boolean.FALSE);
        if (d0()) {
            this.f41296V0 = true;
        } else {
            d1(false, false);
        }
    }

    public void onEventMainThread(UpdateLibraryEvent updateLibraryEvent) {
        Iterator it = new ArrayList(this.f41156K0).iterator();
        while (it.hasNext()) {
            com.apple.android.music.viewmodel.c cVar = (com.apple.android.music.viewmodel.c) ((WeakReference) it.next()).get();
            if (cVar != null) {
                cVar.notifyStickyEvent(60, updateLibraryEvent);
            }
        }
    }

    public void onEventMainThread(UndoRemoveFromLibraryEvent undoRemoveFromLibraryEvent) {
        B0(76, undoRemoveFromLibraryEvent);
    }

    public void onEventMainThread(RemoveFromPlaylistSuccessMLEvent removeFromPlaylistSuccessMLEvent) {
        B0(73, removeFromPlaylistSuccessMLEvent);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent) {
        super.onEventMainThread(addToLibrarySuccessMLEvent);
        B0(27, addToLibrarySuccessMLEvent);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        super.onEventMainThread(removeFromLibrarySuccessMLEvent);
        B0(29, removeFromLibrarySuccessMLEvent);
    }

    public void onEventMainThread(ItemLoveSuccessMLEvent itemLoveSuccessMLEvent) {
        B0(33, itemLoveSuccessMLEvent);
    }

    public void onEventMainThread(ExplicitTimeStampUpdatedEvent explicitTimeStampUpdatedEvent) {
        B0(36, explicitTimeStampUpdatedEvent);
    }

    public void onEventMainThread(RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent removeOfflineAvailableFailedMLEvent) {
        B0(37, removeOfflineAvailableFailedMLEvent);
    }

    public void onEventMainThread(SetOfflineAvailableSuccessMLEvent setOfflineAvailableSuccessMLEvent) {
        B0(38, setOfflineAvailableSuccessMLEvent);
    }

    public void onEventMainThread(RemoveFromLibraryFailedMLEvent removeFromLibraryFailedMLEvent) {
        B0(39, removeFromLibraryFailedMLEvent);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(DownloadServiceProgressAvailableEvent downloadServiceProgressAvailableEvent) {
        super.onEventMainThread(downloadServiceProgressAvailableEvent);
        B0(63, downloadServiceProgressAvailableEvent);
    }

    public void onEventMainThread(AddToLibraryMLAction.AddToLibraryStartMLEvent addToLibraryStartMLEvent) {
        B0(40, addToLibraryStartMLEvent);
    }

    public void onEventMainThread(AddToLibraryFailedMLEvent addToLibraryFailedMLEvent) {
        B0(41, addToLibraryFailedMLEvent);
    }

    public void onEventMainThread(RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent removeFromLibraryStartMLEvent) {
        B0(42, removeFromLibraryStartMLEvent);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent) {
        super.onEventMainThread(removeOfflineAvailableSuccessMLEvent);
        B0(44, removeOfflineAvailableSuccessMLEvent);
    }

    public void onEventMainThread(ConnectedToNetworkEvent connectedToNetworkEvent) {
        B0(45, connectedToNetworkEvent);
    }

    public void onEventMainThread(NoNetworkEvent noNetworkEvent) {
        B0(46, noNetworkEvent);
    }

    public void onEventMainThread(MediaLibrary.MediaLibraryState mediaLibraryState) {
        B0(55, mediaLibraryState);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(ConnectedToCellularEvent connectedToCellularEvent) {
        super.onEventMainThread(connectedToCellularEvent);
        B0(65, connectedToCellularEvent);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(ConnectedToWifiEvent connectedToWifiEvent) {
        super.onEventMainThread(connectedToWifiEvent);
        B0(66, connectedToWifiEvent);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(RecentlyPlayedUpdateEvent recentlyPlayedUpdateEvent) {
        super.onEventMainThread(recentlyPlayedUpdateEvent);
        B0(74, recentlyPlayedUpdateEvent);
    }
}
