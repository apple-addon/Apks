package com.apple.android.music.common.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.DialogFlowViewModel;
import com.apple.android.music.commerce.events.ExplicitTimeStampUpdatedEvent;
import com.apple.android.music.commerce.events.StoreFrontUpdateEvent;
import com.apple.android.music.commerce.fragments.C11378b;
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
import com.apple.android.music.navigation.deeplink.C13383A;
import com.apple.android.music.navigation.deeplink.C13397e;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.pushnotifications.jobschedule.InappNotificationSyncWorker;
import com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity;
import com.apple.android.music.settings.fragment.C14809p;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.C15483B0;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.utils.C15555f;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.EnumC15595x;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import ni.C20883a;
import p000A.C0001b;
import p047C3.C0532k;
import p053C9.C0589e;
import p067D1.C0767v;
import p137G7.C1573a;
import p195J3.C2529v;
import p195J3.C2531w;
import p198J6.InterfaceC2836f;
import p201J9.InterfaceC2854a;
import p258M5.C3614B;
import p258M5.EnumC3630i;
import p262M9.C3671p;
import p270Mh.C3747a;
import p279N5.C3870Z;
import p282N8.C3929a;
import p282N8.InterfaceC3945q;
import p296O2.AbstractC4310e;
import p343Q7.C4748g;
import p343Q7.C4750i;
import p347Qb.C4777a;
import p487Xa.C7754c;
import p712ja.C19374E0;
import p712ja.C19388L0;
import p712ja.C19403T0;
import p712ja.C19404U;
import p712ja.C19418a1;
import p712ja.C19422c;
import p714jc.C19496a;
import p728k5.InterfaceC19679e;
import p734kb.C19908v;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TopNavigationActivity extends BaseActivity {

    /* JADX INFO: renamed from: a1 */
    public static boolean f42484a1;

    /* JADX INFO: renamed from: S0 */
    public C15555f f42485S0;

    /* JADX INFO: renamed from: T0 */
    public C4750i f42486T0;

    /* JADX INFO: renamed from: U0 */
    public boolean f42487U0;

    /* JADX INFO: renamed from: V0 */
    public boolean f42488V0 = false;

    /* JADX INFO: renamed from: W0 */
    public String f42489W0 = "";

    /* JADX INFO: renamed from: X0 */
    public DialogFlowViewModel f42490X0;

    /* JADX INFO: renamed from: Y0 */
    public final C11792a f42491Y0;

    /* JADX INFO: renamed from: Z0 */
    public ViewTreeObserverOnGlobalLayoutListenerC11769O f42492Z0;

    public TopNavigationActivity() {
        new C19496a();
        new C4748g();
        this.f42491Y0 = new C11792a();
    }

    /* JADX INFO: renamed from: c1 */
    public static void m15999c1(UserProfile userProfile) {
        if (userProfile == null || !userProfile.getIsOnBoarded()) {
            return;
        }
        C19403T0 c19403t0 = C19403T0.f62133a;
        new C3747a(new C19908v(((Boolean) C19403T0.m25717e().m25679d(C19403T0.f62145m, Boolean.TRUE)).booleanValue())).m32295j(new C2529v(4), new C2531w(3));
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: L0 */
    public final void mo15811L0() {
        super.mo15811L0();
        this.f42346I0.observeEvent(13, new BasePropertiesChangeViewModelObserver(this) { // from class: com.apple.android.music.common.activity.TopNavigationActivity.2
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Object obj) {
                boolean z10 = TopNavigationActivity.f42484a1;
                TopNavigationActivity.this.m16002d1(true, false);
            }
        });
        this.f42346I0.observeEvent(14, new BasePropertiesChangeViewModelObserver(this) { // from class: com.apple.android.music.common.activity.TopNavigationActivity.3
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Object obj) {
                boolean z10 = TopNavigationActivity.f42484a1;
                TopNavigationActivity.this.m16002d1(true, true);
            }
        });
        this.f42346I0.observeAttribute(46, new BasePropertiesChangeViewModelObserver<Integer>(this) { // from class: com.apple.android.music.common.activity.TopNavigationActivity.4
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Integer num) {
                TopNavigationActivity topNavigationActivity = TopNavigationActivity.this;
                int iIntValue = num.intValue();
                InterfaceC2854a interfaceC2854a = (InterfaceC2854a) topNavigationActivity.f42347J0.getAttributeValue(32, InterfaceC2854a.class);
                if (interfaceC2854a != null) {
                    String playlistProperty = interfaceC2854a.getPlaylistProperty(InterfaceC2836f.a.PLAYLIST_NAME);
                    int iCharCount = 0;
                    if (iIntValue > 0) {
                        if (playlistProperty != null) {
                            int length = playlistProperty.length();
                            while (iCharCount < length) {
                                int iCodePointAt = playlistProperty.codePointAt(iCharCount);
                                if (!Character.isWhitespace(iCodePointAt)) {
                                    topNavigationActivity.f42490X0.notifyPromptMessage(topNavigationActivity.getResources().getQuantityString(R.plurals.playlist_edit_add_music_feedback, iIntValue, num, playlistProperty));
                                    return;
                                }
                                iCharCount += Character.charCount(iCodePointAt);
                            }
                        }
                        topNavigationActivity.f42490X0.notifyPromptMessage(topNavigationActivity.getResources().getQuantityString(R.plurals.playlist_edit_add_music_feedback_newplaylist, iIntValue, num));
                        return;
                    }
                    if (playlistProperty != null) {
                        int length2 = playlistProperty.length();
                        while (iCharCount < length2) {
                            int iCodePointAt2 = playlistProperty.codePointAt(iCharCount);
                            if (!Character.isWhitespace(iCodePointAt2)) {
                                topNavigationActivity.f42490X0.notifyPromptMessage(topNavigationActivity.getString(R.string.playlist_edit_add_music_header, playlistProperty));
                                return;
                            }
                            iCharCount += Character.charCount(iCodePointAt2);
                        }
                    }
                    topNavigationActivity.f42490X0.notifyPromptMessage(topNavigationActivity.getString(R.string.playlist_edit_add_music_header_newplaylist));
                }
            }
        });
        this.f42346I0.observeEvent(69, new BasePropertiesChangeViewModelObserver<Boolean>(this) { // from class: com.apple.android.music.common.activity.TopNavigationActivity.5
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Boolean bool) {
                TopNavigationActivity.this.f42347J0.setAttributeValue(46, 0);
            }
        });
        this.f42346I0.observeEvent(80, new BasePropertiesChangeViewModelObserver<Bundle>(this) { // from class: com.apple.android.music.common.activity.TopNavigationActivity.6
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Bundle bundle) {
                boolean z10 = TopNavigationActivity.f42484a1;
                TopNavigationActivity.this.m15960B0(80, bundle);
            }
        });
        this.f42346I0.observeAttribute(47, new BasePropertiesChangeViewModelObserver<Boolean>(this) { // from class: com.apple.android.music.common.activity.TopNavigationActivity.7
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Boolean bool) {
                TopNavigationActivity topNavigationActivity = TopNavigationActivity.this;
                boolean zBooleanValue = ((Boolean) topNavigationActivity.f42347J0.getAttributeValue(47, Boolean.class)).booleanValue();
                if (topNavigationActivity.findViewById(R.id.activity_offline_feedback) != null) {
                    topNavigationActivity.findViewById(R.id.activity_offline_feedback).setVisibility(zBooleanValue ? 0 : 8);
                }
            }
        });
    }

    /* JADX INFO: renamed from: Y0 */
    public abstract BaseActivityFragment mo15792Y0();

    /* JADX INFO: renamed from: Z0 */
    public abstract BaseActivityFragment mo15793Z0();

    /* JADX INFO: renamed from: a1 */
    public final InterfaceC3945q m16000a1() {
        InterfaceC19679e interfaceC19679e = m12337M().f31362y;
        return interfaceC19679e instanceof InterfaceC3945q ? (InterfaceC3945q) interfaceC19679e : new C3929a();
    }

    /* JADX INFO: renamed from: b1 */
    public final void m16001b1() {
        C19422c c19422c = C19422c.f62311a;
        c19422c.getClass();
        C19374E0 c19374e0M25780f = C19422c.m25780f();
        Boolean bool = Boolean.FALSE;
        AbstractC4310e.a<Boolean> aVar = C19422c.f62303S;
        if (((Boolean) c19374e0M25780f.m25679d(aVar, bool)).booleanValue()) {
            c19422c.getClass();
            C19422c.m25780f().m25683h(aVar, bool);
            PushNotificationsHandler.forceInappNotificationsSyncJob();
        }
        if (this.f42486T0 == null) {
            this.f42486T0 = new C4750i(this);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            InappNotificationsDB.getInstance(AppleMusicApplication.C10541a.m15193a()).addDBChangeListener(this.f42486T0);
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final void m16002d1(boolean z10, boolean z11) {
        final int iM19426i = C15564i.m19426i();
        Objects.toString(C0767v.m1394e().m26792d().lastBagConfig());
        if (C19388L0.m25697d()) {
            return;
        }
        if (!z10) {
            C19388L0 c19388l0 = C19388L0.f62081a;
            if (((Boolean) C19388L0.m25696a().m25679d(C19388L0.f62093m, Boolean.FALSE)).booleanValue()) {
                return;
            }
        }
        if (iM19426i != 2 || (iM19426i == 2 && !C15564i.m19443z())) {
            C15564i.m19443z();
            C14809p c14809p = new C14809p(this, new C14809p.a() { // from class: com.apple.android.music.common.activity.N
                @Override // com.apple.android.music.settings.fragment.C14809p.a
                /* JADX INFO: renamed from: b */
                public final void mo4034b(View view, boolean z12) {
                    boolean z13 = TopNavigationActivity.f42484a1;
                    int i10 = iM19426i;
                    if (i10 == 1) {
                        C19404U.m25732d(z12);
                    }
                    Context context = view.getContext();
                    if (!z12) {
                        C19388L0.m25700g(false);
                        C15564i.m19412A(context, false);
                        return;
                    }
                    if (C19388L0.m25699f()) {
                        C3671p.m5684a(context, R.id.action_settings);
                        return;
                    }
                    if (i10 != 2) {
                        C19388L0.m25700g(true);
                        C15564i.m19412A(context, true);
                        if (context instanceof TopNavigationActivity) {
                            ((TopNavigationActivity) context).m15959A0(8);
                            return;
                        }
                        return;
                    }
                    if (C15564i.m19443z()) {
                        C15564i.m19443z();
                        C19388L0.m25700g(true);
                        C15564i.m19412A(context, true);
                        if (context instanceof TopNavigationActivity) {
                            ((TopNavigationActivity) context).m15959A0(8);
                            return;
                        }
                        return;
                    }
                    if (context instanceof TopNavigationActivity) {
                        TopNavigationActivity topNavigationActivity = (TopNavigationActivity) context;
                        C15504K0 c15504k0 = new C15504K0("korAgeVerificationUrl");
                        c15504k0.f52523c = topNavigationActivity.f42489W0;
                        topNavigationActivity.mo15651q0(c15504k0);
                    }
                }
            });
            String string = getResources().getString(z11 ? R.string.play_explicit_container_with_content_restriction_title : R.string.explicit_dialog_title_first_launch);
            String string2 = getResources().getString(z11 ? R.string.play_explicit_container_with_content_restriction_action_without_pin : R.string.explicit_dialog_desc_first_launch);
            c14809p.f41406a = string;
            c14809p.f41407b = string2;
            C11378b c11378bMo15725a = c14809p.mo15725a();
            c11378bMo15725a.setCancelable(false);
            c11378bMo15725a.show(m12337M(), "b");
            C19388L0.m25696a().m25683h(C19388L0.f62093m, Boolean.TRUE);
        }
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: f0 */
    public final void mo15641f0() {
        m15959A0(3);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: g0 */
    public final void mo15642g0(Error error) {
        super.mo15642g0(error);
        m15959A0(2);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return m16000a1().getMetricPageContext();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        return new HashMap<>();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return m16000a1().getMetricPageId();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return m16000a1().getMetricPageType();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return m16000a1().isMetricImpressionEnabled();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        C19418a1.m25772m();
        Objects.toString(intent);
        if (i10 == 1008 || i10 == 3457) {
            C4777a.f15977a.getClass();
            C4777a.m7054h();
            if (i11 != -1 || !C4777a.m7054h()) {
                C13397e c13397e = C13397e.f46855a;
                C13383A.f46805a.getClass();
                C13383A.m16979c(i11, intent, this);
                return;
            } else {
                Objects.toString(intent);
                C13383A.a aVar = C13383A.f46806b;
                if (aVar == null) {
                    return;
                }
                C13383A.f46805a.getClass();
                C13383A.m16982f(aVar.f46812d, aVar.f46813e, aVar.f46810b, this);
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
                m16001b1();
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
            C4777a.f15977a.getClass();
            if (C4777a.m7056j()) {
                m15970P0();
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
            m15644i0(new C1573a(intent.getStringExtra("key_cancel_url"), true));
        } else if (!this.f42488V0) {
            super.onActivityResult(i10, i11, intent);
        } else {
            this.f42488V0 = false;
            m16002d1(false, false);
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p722k.ActivityC19609d, android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
        super.onContentChanged();
        UserProfile userProfileM10235c = C7754c.m10235c();
        if (userProfileM10235c == null || !C7754c.m10237e() || this.f42356p0 == null) {
            m15999c1(userProfileM10235c);
            return;
        }
        C4777a.f15977a.getClass();
        if (C4777a.m7054h()) {
            C19403T0 c19403t0 = C19403T0.f62133a;
            ((Boolean) C19403T0.m25717e().m25679d(C19403T0.f62144l, Boolean.FALSE)).getClass();
            if (C7754c.m10237e() && userProfileM10235c.getIsOnBoarded() && !userProfileM10235c.getIsOnboardingBlocked() && userProfileM10235c.getDiscoverabilityConsentVersion() < 1) {
                C3671p.m5684a(this, R.id.social_privacy_consent);
            }
        }
        m15999c1(userProfileM10235c);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.ActivityC11278p, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View[] viewArr = {findViewById(R.id.activity_offline_feedback), findViewById(R.id.activity_addmusic_feedback)};
        View viewFindViewById = findViewById(R.id.main_title);
        if (this.f42492Z0 == null) {
            this.f42492Z0 = new ViewTreeObserverOnGlobalLayoutListenerC11769O(this, viewFindViewById, viewArr);
            if (viewFindViewById != null) {
                viewFindViewById.getViewTreeObserver().addOnGlobalLayoutListener(this.f42492Z0);
            }
        }
        C9167f0 viewModelStore = getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(DialogFlowViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f42490X0 = (DialogFlowViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        Intent intent = getIntent();
        if (bundle == null && intent != null) {
            Intent intent2 = getIntent();
            C19418a1.f62237a.getClass();
            if (!((Boolean) C19418a1.m25769j().m25679d(C19418a1.f62233F, Boolean.FALSE)).booleanValue()) {
                this.f42487U0 = true;
            } else if (intent2.hasExtra("key_close_goto_url")) {
                Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(intent2.getStringExtra("key_close_goto_url")));
                if (intent3.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent3);
                }
            } else if (intent2.getBundleExtra("intent_key_bundle_extra") != null && intent2.getBundleExtra("intent_key_bundle_extra").getBoolean("intent_key_is_nativepage_url", false)) {
                Bundle bundleExtra = intent2.getBundleExtra("intent_key_bundle_extra");
                C15504K0 c15504k0 = new C15504K0(bundleExtra.getString(Event.PAGE_TYPE));
                c15504k0.f52524d = (HashMap) bundleExtra.getSerializable("intent_key_bundle_extra");
                m15658W(c15504k0);
            }
        }
        this.f42485S0 = new C15555f(this, m12337M());
        if (bundle != null) {
            this.f41154k0 = bundle.getString("store_front_id");
        }
        if (f42484a1 || !C0001b.m7g()) {
            return;
        }
        f42484a1 = true;
        C3870Z c3870zM5948e = C3870Z.m5948e();
        if (c3870zM5948e == null) {
            throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
        }
        C3614B.a aVar = new C3614B.a(InappNotificationSyncWorker.class, 7L, TimeUnit.DAYS);
        aVar.f12397c.add(PushNotificationsHandler.TAG_INAPP_NOTIF_PERIODIC_WORK_REQUEST);
        c3870zM5948e.m5952d(PushNotificationsHandler.TAG_INAPP_NOTIF_PERIODIC_WORK_REQUEST, EnumC3630i.KEEP, aVar.m5630a());
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onDestroy() {
        this.f42485S0 = null;
        if (this.f42486T0 != null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            InappNotificationsDB.getInstance(AppleMusicApplication.C10541a.m15193a()).removeDBChangeListener(this.f42486T0);
            this.f42486T0 = null;
        }
        this.f42346I0.clearAllObservers(this);
        View viewFindViewById = findViewById(R.id.main_title);
        if (this.f42492Z0 != null && viewFindViewById != null) {
            viewFindViewById.getViewTreeObserver().removeOnGlobalLayoutListener(this.f42492Z0);
            this.f42492Z0 = null;
        }
        super.onDestroy();
    }

    public void onEventMainThread(CommerceUIPageEventPayload commerceUIPageEventPayload) {
        C15504K0 c15504k0 = new C15504K0(commerceUIPageEventPayload.f52936a);
        c15504k0.f52523c = commerceUIPageEventPayload.f52937b;
        c15504k0.f52522b = commerceUIPageEventPayload.f52938c;
        c15504k0.f52525e = commerceUIPageEventPayload.f52939d;
        mo15651q0(c15504k0);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p609e.ActivityC18198i, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        m15960B0(4, intent);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onResume() {
        super.onResume();
        C4777a.f15977a.getClass();
        if (C19418a1.m25767h() == MusicReason.INVALID_TOKEN) {
            m15650p0(null);
        }
        if (this.f42487U0) {
            this.f42487U0 = false;
            C19418a1.m25772m();
            if (C15564i.m19436s() == EnumC15595x.HAS_CIP_LINKED_INDICATOR) {
                SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
                StoreListener.m19379c(new StoreListener.C15523c());
            } else {
                C15504K0 c15504k0 = new C15504K0("subscribe");
                c15504k0.f52522b = "welcomeAppLaunch";
                mo15651q0(c15504k0);
            }
        }
    }

    @Override // p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("store_front_id", this.f41154k0);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f42485S0.m19394a();
        String strM26799k = C0767v.m1394e().m26799k();
        String str = this.f41154k0;
        if (str != null && !str.equals(strM26799k)) {
            this.f41154k0 = strM26799k;
            m16002d1(false, false);
            m15959A0(8);
        }
        m16001b1();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.common.InterfaceC11560P0
    public final boolean useWidescreenLayout() {
        return mo15792Y0() != null ? mo15792Y0().useWidescreenLayout() : C15557f1.m19406j(this);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: w0 */
    public final int mo15979w0() {
        return 0;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: x0 */
    public final String mo15980x0() {
        return this.f42489W0;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: y0 */
    public View mo15807y0() {
        return findViewById(R.id.content_layout);
    }

    public void onEventMainThread(UpsellEvent upsellEvent) {
        Intent intentM19361e;
        C4777a.f15977a.getClass();
        if (C4777a.m7057k()) {
            C15502J0 c15502j0 = this.f41153j0;
            String str = this.f42489W0;
            c15502j0.getClass();
            m15653s0(C15502J0.m19361e(this, "carrierAccountLinking", "upsell", null, str, null), 1001);
            return;
        }
        if (C15564i.m19436s() != EnumC15595x.NOT_CIP_ELIGIBLE) {
            return;
        }
        if (C15502J0.m19364h(this, "contextualUpsell")) {
            CollectionItemView collectionItemView = upsellEvent.f42619a;
            C15504K0 c15504k0 = new C15504K0("contextualUpsell");
            c15504k0.f52523c = this.f42489W0;
            if (collectionItemView != null) {
                c15504k0.f52525e = C0589e.m1173i(collectionItemView);
            }
            m15658W(c15504k0);
            return;
        }
        CollectionItemView collectionItemView2 = upsellEvent.f42619a;
        String str2 = this.f42489W0;
        HashMap map = new HashMap();
        if (collectionItemView2 == null) {
            intentM19361e = C15502J0.m19361e(this, "subscribe", "upsell", null, null, map);
        } else {
            String strM19270a = C15483B0.m19270a(collectionItemView2);
            map.put("adamId", collectionItemView2.getId());
            intentM19361e = C15502J0.m19361e(this, "contextualUpsell", "upsell", strM19270a, str2, map);
        }
        m15653s0(intentM19361e, 1001);
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.TopNavigationActivity$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C11792a extends AbstractC8989G.m {
        public C11792a() {
        }

        @Override // androidx.fragment.app.AbstractC8989G.m
        /* JADX INFO: renamed from: a */
        public final void mo12222a(ComponentCallbacksC9028o componentCallbacksC9028o) {
            if (m16003i(componentCallbacksC9028o)) {
                return;
            }
            BaseActivityFragment baseActivityFragment = (BaseActivityFragment) componentCallbacksC9028o;
            baseActivityFragment.onFragmentChange(false);
            TopNavigationActivity.this.f42366z0 = baseActivityFragment.getF27290a();
        }

        @Override // androidx.fragment.app.AbstractC8989G.m
        /* JADX INFO: renamed from: b */
        public final void mo12223b(ComponentCallbacksC9028o componentCallbacksC9028o) {
            m16003i(componentCallbacksC9028o);
        }

        @Override // androidx.fragment.app.AbstractC8989G.m
        /* JADX INFO: renamed from: c */
        public final void mo12224c(ComponentCallbacksC9028o componentCallbacksC9028o) {
            if (m16003i(componentCallbacksC9028o)) {
                return;
            }
            TopNavigationActivity.this.m15975V0(componentCallbacksC9028o);
        }

        @Override // androidx.fragment.app.AbstractC8989G.m
        /* JADX INFO: renamed from: e */
        public final void mo7031e(ComponentCallbacksC9028o componentCallbacksC9028o) {
            if (m16003i(componentCallbacksC9028o)) {
                return;
            }
            BaseActivityFragment baseActivityFragment = (BaseActivityFragment) componentCallbacksC9028o;
            baseActivityFragment.onFragmentChange(false);
            TopNavigationActivity topNavigationActivity = TopNavigationActivity.this;
            topNavigationActivity.f42366z0 = baseActivityFragment.getF27290a();
            topNavigationActivity.m15974T0(componentCallbacksC9028o);
        }

        @Override // androidx.fragment.app.AbstractC8989G.m
        /* JADX INFO: renamed from: g */
        public final void mo214g(AbstractC8989G abstractC8989G, ComponentCallbacksC9028o componentCallbacksC9028o, View view, Bundle bundle) {
            if (m16003i(componentCallbacksC9028o)) {
                return;
            }
            BaseActivityFragment baseActivityFragment = (BaseActivityFragment) componentCallbacksC9028o;
            baseActivityFragment.onFragmentChange(false);
            TopNavigationActivity topNavigationActivity = TopNavigationActivity.this;
            topNavigationActivity.f42366z0 = baseActivityFragment.getF27290a();
            topNavigationActivity.m15974T0(componentCallbacksC9028o);
        }

        @Override // androidx.fragment.app.AbstractC8989G.m
        /* JADX INFO: renamed from: h */
        public final void mo12227h(ComponentCallbacksC9028o componentCallbacksC9028o) {
            if (m16003i(componentCallbacksC9028o)) {
                return;
            }
            TopNavigationActivity.this.m15975V0(componentCallbacksC9028o);
        }

        /* JADX INFO: renamed from: i */
        public final boolean m16003i(ComponentCallbacksC9028o componentCallbacksC9028o) {
            if (!(componentCallbacksC9028o instanceof BaseActivityFragment)) {
                return true;
            }
            if (componentCallbacksC9028o.getLifecycle().mo12770b() == AbstractC9187u.b.DESTROYED) {
                return false;
            }
            TopNavigationActivity topNavigationActivity = TopNavigationActivity.this;
            return (componentCallbacksC9028o == topNavigationActivity.mo15792Y0() || componentCallbacksC9028o == topNavigationActivity.mo15793Z0()) ? false : true;
        }

        @Override // androidx.fragment.app.AbstractC8989G.m
        /* JADX INFO: renamed from: f */
        public final void mo12226f(ComponentCallbacksC9028o componentCallbacksC9028o) {
        }

        @Override // androidx.fragment.app.AbstractC8989G.m
        /* JADX INFO: renamed from: d */
        public final void mo12225d(ComponentCallbacksC9028o componentCallbacksC9028o, Bundle bundle) {
        }
    }

    public void onEventMainThread(StoreFrontUpdateEvent storeFrontUpdateEvent) {
        m15959A0(8);
        storeFrontUpdateEvent.getClass();
        this.f41154k0 = null;
        C19388L0.m25696a().m25683h(C19388L0.f62093m, Boolean.FALSE);
        if (m15639d0()) {
            this.f42488V0 = true;
        } else {
            m16002d1(false, false);
        }
    }

    public void onEventMainThread(UpdateLibraryEvent updateLibraryEvent) {
        Iterator it = new ArrayList(this.f42348K0).iterator();
        while (it.hasNext()) {
            InterfaceC15616c interfaceC15616c = (InterfaceC15616c) ((WeakReference) it.next()).get();
            if (interfaceC15616c != null) {
                interfaceC15616c.notifyStickyEvent(60, updateLibraryEvent);
            }
        }
    }

    public void onEventMainThread(UndoRemoveFromLibraryEvent undoRemoveFromLibraryEvent) {
        m15960B0(76, undoRemoveFromLibraryEvent);
    }

    public void onEventMainThread(RemoveFromPlaylistSuccessMLEvent removeFromPlaylistSuccessMLEvent) {
        m15960B0(73, removeFromPlaylistSuccessMLEvent);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent) {
        super.onEventMainThread(addToLibrarySuccessMLEvent);
        m15960B0(27, addToLibrarySuccessMLEvent);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        super.onEventMainThread(removeFromLibrarySuccessMLEvent);
        m15960B0(29, removeFromLibrarySuccessMLEvent);
    }

    public void onEventMainThread(ItemLoveSuccessMLEvent itemLoveSuccessMLEvent) {
        m15960B0(33, itemLoveSuccessMLEvent);
    }

    public void onEventMainThread(ExplicitTimeStampUpdatedEvent explicitTimeStampUpdatedEvent) {
        m15960B0(36, explicitTimeStampUpdatedEvent);
    }

    public void onEventMainThread(RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent removeOfflineAvailableFailedMLEvent) {
        m15960B0(37, removeOfflineAvailableFailedMLEvent);
    }

    public void onEventMainThread(SetOfflineAvailableSuccessMLEvent setOfflineAvailableSuccessMLEvent) {
        m15960B0(38, setOfflineAvailableSuccessMLEvent);
    }

    public void onEventMainThread(RemoveFromLibraryFailedMLEvent removeFromLibraryFailedMLEvent) {
        m15960B0(39, removeFromLibraryFailedMLEvent);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(DownloadServiceProgressAvailableEvent downloadServiceProgressAvailableEvent) {
        super.onEventMainThread(downloadServiceProgressAvailableEvent);
        m15960B0(63, downloadServiceProgressAvailableEvent);
    }

    public void onEventMainThread(AddToLibraryMLAction.AddToLibraryStartMLEvent addToLibraryStartMLEvent) {
        m15960B0(40, addToLibraryStartMLEvent);
    }

    public void onEventMainThread(AddToLibraryFailedMLEvent addToLibraryFailedMLEvent) {
        m15960B0(41, addToLibraryFailedMLEvent);
    }

    public void onEventMainThread(RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent removeFromLibraryStartMLEvent) {
        m15960B0(42, removeFromLibraryStartMLEvent);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent) {
        super.onEventMainThread(removeOfflineAvailableSuccessMLEvent);
        m15960B0(44, removeOfflineAvailableSuccessMLEvent);
    }

    public void onEventMainThread(ConnectedToNetworkEvent connectedToNetworkEvent) {
        m15960B0(45, connectedToNetworkEvent);
    }

    public void onEventMainThread(NoNetworkEvent noNetworkEvent) {
        m15960B0(46, noNetworkEvent);
    }

    public void onEventMainThread(MediaLibrary.MediaLibraryState mediaLibraryState) {
        m15960B0(55, mediaLibraryState);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(ConnectedToCellularEvent connectedToCellularEvent) {
        super.onEventMainThread(connectedToCellularEvent);
        m15960B0(65, connectedToCellularEvent);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(ConnectedToWifiEvent connectedToWifiEvent) {
        super.onEventMainThread(connectedToWifiEvent);
        m15960B0(66, connectedToWifiEvent);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(RecentlyPlayedUpdateEvent recentlyPlayedUpdateEvent) {
        super.onEventMainThread(recentlyPlayedUpdateEvent);
        m15960B0(74, recentlyPlayedUpdateEvent);
    }
}
