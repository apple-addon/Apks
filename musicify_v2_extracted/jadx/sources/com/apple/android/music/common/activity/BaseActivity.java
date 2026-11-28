package com.apple.android.music.common.activity;

import C3.C0993k;
import I3.C1283d;
import I6.P;
import J3.C1338g;
import Nj.C1699g;
import Nj.J0;
import Nj.Y;
import O.A0;
import Uj.C2505d;
import Ve.InterfaceC2602e;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.audiofx.Equalizer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.U;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.Q;
import com.apple.android.music.collection.mediaapi.fragment.b2;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import com.apple.android.music.commerce.events.OpenAppInternalUriEvent;
import com.apple.android.music.commerce.events.ShowStorePageEvent;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.commerce.fragments.ViewOnClickListenerC3384s;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.AppSettingsViewModel;
import com.apple.android.music.common.BaseActivityFragmentViewModel;
import com.apple.android.music.common.C3458f;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.common.P0;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.activity.BaseActivity.d;
import com.apple.android.music.common.event.ShowSongRevokedDialogEvent;
import com.apple.android.music.download.data.DownloadConstraintError;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.download.events.ExternalSDCardUnmountedEvent;
import com.apple.android.music.download.events.OutOfStorageEvent;
import com.apple.android.music.download.events.ShowDownloadExplicitDialog;
import com.apple.android.music.events.ConnectedToCellularEvent;
import com.apple.android.music.events.ConnectedToWifiEvent;
import com.apple.android.music.events.FuseCancelSubscriptionEvent;
import com.apple.android.music.events.FuseEvictionAlertCustomMessageEvent;
import com.apple.android.music.events.FuseEvictionAlertEvent;
import com.apple.android.music.events.FusePUEvent;
import com.apple.android.music.events.RecentlyPlayedUpdateEvent;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.DownloadCompleteEvent;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.notifications.Button;
import com.apple.android.music.model.notifications.PUPayload;
import com.apple.android.music.model.notifications.Payload;
import com.apple.android.music.playback.SleepTimer;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.player.bookkeeper.BookKeeperUpdateEvent;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.player.mediarouter.cast.CastSender;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.settings.events.MediaTransferStatusEvent;
import com.apple.android.music.shows.ShowAgeGateRatingDialog;
import com.apple.android.music.shows.ShowDownloadShowsMoviesRatingDialog;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.K0;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.utils.c1;
import com.apple.android.music.utils.f1;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import com.google.android.gms.common.api.Status;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import p060ce.AbstractC3209i;
import p060ce.C3202b;
import p060ce.C3205e;
import p060ce.C3210j;
import p060ce.InterfaceC3211k;
import p202ja.C5107c;
import p202ja.E0;
import p202ja.T0;
import p202ja.a1;
import p206je.C5158e;
import p206je.C5159f;
import p283ne.C5538m;
import p338q8.Ef;
import p338q8.G0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BaseActivity extends StoreBaseActivity implements p398t8.c, N8.q, R0.a, InterfaceC3211k<AbstractC3209i>, P0, CastSender {

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public static final /* synthetic */ int f41145R0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public Ef f41146A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public MenuItem f41147B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public M9.t f41148C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public MenuItem f41149D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public Menu f41150E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public Intent f41151F0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public int f41153H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public ActivityViewModel f41154I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public ActivityViewModel f41155J0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public La.a f41157L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public p144gc.f f41158M0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public androidx.lifecycle.K<com.apple.android.medialibrary.playlist.events.f> f41160O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public J0 f41161P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public J0 f41162Q0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public LibraryViewModel f41163o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public BottomNavigationView f41164p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public p398t8.e f41165q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public Toolbar f41166r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public View f41167s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public View f41168t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public ViewGroup f41169u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public Handler f41170v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f41171w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f41172x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public N8.d f41173y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public N8.d f41174z0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public final Ah.a f41152G0 = new Ah.a();

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public final HashSet<WeakReference<com.apple.android.music.viewmodel.c>> f41156K0 = new HashSet<>();

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public boolean f41159N0 = false;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.lifecycle.B {
        public a() {
        }

        @androidx.lifecycle.L(AbstractC2922u.a.ON_CREATE)
        public void backupInitializeViews() {
            BaseActivity baseActivity = BaseActivity.this;
            if (baseActivity.f41159N0) {
                return;
            }
            baseActivity.onContentChanged();
        }

        @androidx.lifecycle.L(AbstractC2922u.a.ON_DESTROY)
        public void removeSelf() {
            int i10 = BaseActivity.f41145R0;
            BaseActivity.this.f61764a.d(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseActivity.this.I0();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseActivity baseActivity = BaseActivity.this;
            Intent intent = new Intent(baseActivity, (Class<?>) StaticHtmlActivity.class);
            intent.putExtra(baseActivity.getString(R.string.INTENT_KEY_SETTINGS_DETAILPAGE_TYPE), "cancel_sub_info");
            baseActivity.startActivity(intent);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Of.f f41178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Of.b f41179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f41180c;

        public d(Of.f fVar, Of.b bVar, long j10) {
            this.f41178a = fVar;
            this.f41179b = bVar;
            this.f41180c = j10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Ve.F fE;
            Of.f fVar = this.f41178a;
            Of.b bVar = this.f41179b;
            if (bVar.b()) {
                fE = Ve.n.e(null);
            } else {
                BaseActivity baseActivity = BaseActivity.this;
                Intent intent = new Intent(baseActivity, (Class<?>) PlayCoreDialogWrapperActivity.class);
                intent.putExtra("confirmation_intent", bVar.a());
                intent.putExtra("window_flags", baseActivity.getWindow().getDecorView().getWindowSystemUiVisibility());
                Ve.l lVar = new Ve.l();
                intent.putExtra("result_receiver", new Of.e(fVar.f15056b, lVar));
                baseActivity.startActivity(intent);
                fE = lVar.f24187a;
            }
            final long j10 = this.f41180c;
            fE.b(new InterfaceC2602e() { // from class: com.apple.android.music.common.activity.u
                @Override // Ve.InterfaceC2602e
                public final void b(Ve.k kVar) {
                    if (!kVar.o()) {
                        int i10 = BaseActivity.f41145R0;
                        Objects.toString(kVar.j());
                        return;
                    }
                    long millis = TimeUnit.DAYS.toMillis(45L) + j10;
                    int i11 = BaseActivity.f41145R0;
                    Bj.a.c(System.currentTimeMillis() + 20000);
                    Bj.a.c(millis);
                    C5107c.f60736c0 = Long.valueOf(millis);
                    C5107c.f60731a.getClass();
                    C5107c.f().h(C5107c.f60721Q, Long.valueOf(millis));
                }
            });
        }
    }

    public static Dh.e t0(BaseActivity baseActivity) {
        f0 viewModelStore = baseActivity.getViewModelStore();
        e0.c defaultViewModelProviderFactory = baseActivity.getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, baseActivity.getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(ActivityViewModel.class);
        String strH = dVarK.h();
        if (strH != null) {
            return ((ActivityViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK)).getEditSessionItemsProcessedConsumer();
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public static void u0(BaseActivity baseActivity, boolean z10) {
        LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(baseActivity.f41163o0.getCurrentLibraryState());
        baseActivity.X0(stateGenerateState.isDownloadMode(), z10, stateGenerateState.isLibrarySectionEditMode());
    }

    public final void A0(int i10) {
        Iterator it = new ArrayList(this.f41156K0).iterator();
        while (it.hasNext()) {
            com.apple.android.music.viewmodel.c cVar = (com.apple.android.music.viewmodel.c) ((WeakReference) it.next()).get();
            if (cVar != null) {
                cVar.notifyEvent(i10);
            }
        }
    }

    public final void B0(int i10, Object obj) {
        Iterator it = new ArrayList(this.f41156K0).iterator();
        while (it.hasNext()) {
            com.apple.android.music.viewmodel.c cVar = (com.apple.android.music.viewmodel.c) ((WeakReference) it.next()).get();
            if (cVar != null) {
                cVar.notifyEvent(i10, obj);
            }
        }
    }

    public void C0() {
        f0 viewModelStore = getViewModelStore();
        e0.c defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(com.apple.android.music.library.model.LibraryViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ((com.apple.android.music.library.model.LibraryViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK)).setPlaylistSessionEvent(null);
    }

    public final void G0(boolean z10) {
        f0 viewModelStore = getViewModelStore();
        e0.c defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(AppSettingsViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ((AppSettingsViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK)).updateInvoiceSettings(Boolean.valueOf(z10), Boolean.TRUE);
        f0 viewModelStore2 = getViewModelStore();
        e0.c defaultViewModelProviderFactory2 = getDefaultViewModelProviderFactory();
        p413u3.d dVarC2 = C0993k.c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, getDefaultViewModelCreationExtras());
        p445vi.d dVarK2 = p287ni.a.k(ActivityViewModel.class);
        String strH2 = dVarK2.h();
        if (strH2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ActivityViewModel activityViewModel = (ActivityViewModel) dVarC2.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarK2);
        z0(activityViewModel.popPostInvoiceAction());
        activityViewModel.pushPostInvoiceAction(null);
    }

    @Override // p215k2.f
    public final void H(Intent intent) {
        intent.putExtra("upNavigation", true);
        navigateUpTo(intent);
    }

    public final void H0(final Dh.e<Boolean> eVar) {
        String string = getString(R.string.chromecast_queue_replace_dialog_title);
        String string2 = getString(R.string.chromecast_queue_replace_dialog_message);
        String string3 = getString(R.string.chromecast_queue_replace_possitive_button);
        String string4 = getString(R.string.chromecast_queue_replace_negative_button);
        final ArrayList<C3368b.d> arrayList = new ArrayList<>(2);
        arrayList.add(new C3368b.d(string3, new ViewOnClickListenerC3384s(eVar, 1, arrayList)));
        C3368b.c cVarD = P.d(arrayList, new C3368b.d(string4, new ViewOnClickListenerC3439e(eVar, 0, arrayList)));
        cVarD.f40223a = string;
        cVarD.f40224b = string2;
        cVarD.f40225c = arrayList;
        cVarD.f40227e = new DialogInterface.OnDismissListener() { // from class: com.apple.android.music.common.activity.f
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                Dh.e eVar2 = eVar;
                ArrayList arrayList2 = arrayList;
                int i10 = BaseActivity.f41145R0;
                try {
                    eVar2.accept(Boolean.FALSE);
                    com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                    N8.j.c().d(new L9.a("CastRemoteQueueOverwrite", arrayList2, 1, null));
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        };
        l0(cVarD);
    }

    public final void J0() {
        ViewGroup viewGroup = this.f41169u0;
        if (viewGroup != null && viewGroup.getParent() != null) {
            ((ViewGroup) this.f41169u0.getParent()).removeView(this.f41169u0);
        }
        this.f41169u0 = null;
    }

    public final void K0(int i10, Object obj) {
        Iterator it = new ArrayList(this.f41156K0).iterator();
        while (it.hasNext()) {
            com.apple.android.music.viewmodel.c cVar = (com.apple.android.music.viewmodel.c) ((WeakReference) it.next()).get();
            if (cVar != null) {
                cVar.setAndNotifyAttributeChange(i10, obj);
            }
        }
    }

    public void L0() {
        f0 viewModelStore = getViewModelStore();
        e0.c defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(ActivityViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ActivityViewModel activityViewModel = (ActivityViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        this.f41154I0 = activityViewModel;
        this.f41155J0 = activityViewModel;
        activityViewModel.observeAttribute(28, new BasePropertiesChangeViewModelObserver<Boolean>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.5
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Boolean bool) {
                BaseActivity.this.U0(bool.booleanValue());
                BaseActivity baseActivity = BaseActivity.this;
                if (baseActivity.f41167s0 == null) {
                    return;
                }
                if (((Boolean) baseActivity.f41155J0.getAttributeValue(28, Boolean.class, Boolean.TRUE)).booleanValue()) {
                    baseActivity.f41167s0.setVisibility(8);
                } else {
                    baseActivity.f41167s0.setVisibility(0);
                }
            }
        });
        this.f41154I0.observeEvent(6, new BasePropertiesChangeViewModelObserver<String>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.6
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(String str) {
                BaseActivity.this.getClass();
            }
        });
        this.f41154I0.observeEvent(12, new BasePropertiesChangeViewModelObserver(this) { // from class: com.apple.android.music.common.activity.BaseActivity.7
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Object obj) {
                BaseActivity.this.p0(null);
            }
        });
        this.f41154I0.observeEvent(17, new BasePropertiesChangeViewModelObserver<C3368b.c>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.8
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(C3368b.c cVar) {
                BaseActivity.this.l0(cVar);
            }
        });
        this.f41154I0.observeEvent(22, new BasePropertiesChangeViewModelObserver(this) { // from class: com.apple.android.music.common.activity.BaseActivity.9
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Object obj) {
                BaseActivity.this.invalidateOptionsMenu();
            }
        });
        this.f41154I0.observeEvent(47, new BasePropertiesChangeViewModelObserver<String>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.10
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(String str) {
                BaseActivity.this.f41165q0.d(str);
            }
        });
        this.f41154I0.observeEvent(52, new BasePropertiesChangeViewModelObserver<p225kc.b>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.11
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(p225kc.b bVar) {
                BaseActivity.this.s0(bVar.f62818b, bVar.f62817a);
            }
        });
        this.f41154I0.observeEvent(69, new BasePropertiesChangeViewModelObserver<Boolean>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.12
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Boolean bool) {
                BaseActivity.u0(BaseActivity.this, bool.booleanValue());
            }
        });
        this.f41154I0.observeEvent(70, new BasePropertiesChangeViewModelObserver<Boolean>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.13
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Boolean bool) {
                BaseActivity baseActivity = BaseActivity.this;
                boolean zBooleanValue = bool.booleanValue();
                LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(baseActivity.f41163o0.getCurrentLibraryState());
                baseActivity.X0(zBooleanValue, stateGenerateState.isAddMusicMode(), stateGenerateState.isLibrarySectionEditMode());
            }
        });
        this.f41154I0.observeEvent(71, new BasePropertiesChangeViewModelObserver<Boolean>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.14
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Boolean bool) {
                BaseActivity baseActivity = BaseActivity.this;
                bool.booleanValue();
                int i10 = BaseActivity.f41145R0;
                baseActivity.getClass();
                P9.f.a(new P9.e(com.apple.android.music.viewmodel.g.LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM));
            }
        });
        this.f41154I0.observeEvent(56, new BasePropertiesChangeViewModelObserver<J9.a>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.15
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(J9.a aVar) {
                BaseActivity.this.f41155J0.setAttributeValue(32, aVar);
                BaseActivity.this.K0(32, aVar);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                AppleMusicApplication.a.c().f37876H = aVar;
                BaseActivity baseActivity = BaseActivity.this;
                baseActivity.getClass();
                if (aVar == null || aVar.sessionLiveData() == null) {
                    return;
                }
                aVar.sessionLiveData().observe(baseActivity, baseActivity.f41160O0);
            }
        });
        this.f41154I0.observeEvent(57, new BasePropertiesChangeViewModelObserver<J9.a>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.16
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(J9.a aVar) {
                if (aVar != null) {
                    int i10 = BaseActivity.f41145R0;
                    Objects.toString(aVar.y());
                    aVar.release();
                    BaseActivity.this.f41155J0.setAttributeValue(32, null);
                    BaseActivity.this.K0(32, null);
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    AppleMusicApplication.a.c().f37876H = null;
                    BaseActivity.this.getClass();
                }
            }
        });
        this.f41154I0.observeEvent(61, new BasePropertiesChangeViewModelObserver(this) { // from class: com.apple.android.music.common.activity.BaseActivity.17
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Object obj) {
                J9.a aVar;
                if (com.apple.android.medialibrary.library.a.d0() != null && (aVar = (J9.a) BaseActivity.this.f41155J0.getAttributeValue(32, J9.a.class)) != null) {
                    aVar.a();
                }
                BaseActivity.this.C0();
                BaseActivity.u0(BaseActivity.this, false);
            }
        });
        this.f41154I0.observeEvent(62, new BasePropertiesChangeViewModelObserver(this) { // from class: com.apple.android.music.common.activity.BaseActivity.18
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Object obj) {
                J9.a aVar;
                if (com.apple.android.medialibrary.library.a.d0() != null && (aVar = (J9.a) BaseActivity.this.f41155J0.getAttributeValue(32, J9.a.class)) != null) {
                    aVar.G();
                }
                BaseActivity.this.C0();
                BaseActivity.u0(BaseActivity.this, false);
            }
        });
        this.f41154I0.observeEvent(58, new BasePropertiesChangeViewModelObserver<com.apple.android.medialibrary.playlist.events.f>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.19
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(com.apple.android.medialibrary.playlist.events.f fVar) {
                if (fVar.f37813a == com.apple.android.medialibrary.playlist.events.f.a.DUPLICATES_DIALOG) {
                    BaseActivity.this.D0(fVar);
                    return;
                }
                BaseActivity owner = BaseActivity.this;
                kotlin.jvm.internal.l.g(owner, "owner");
                f0 viewModelStore2 = owner.getViewModelStore();
                e0.c defaultViewModelProviderFactory2 = owner.getDefaultViewModelProviderFactory();
                p413u3.d dVarC2 = C0993k.c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, owner.getDefaultViewModelCreationExtras());
                p445vi.d dVarK2 = p287ni.a.k(com.apple.android.music.library.model.LibraryViewModel.class);
                String strH2 = dVarK2.h();
                if (strH2 == null) {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                ((com.apple.android.music.library.model.LibraryViewModel) dVarC2.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarK2)).setPlaylistSessionEvent(fVar);
            }
        });
        this.f41154I0.observeEvent(72, new BasePropertiesChangeViewModelObserver<Object>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.20
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Object obj) {
                BaseActivity.this.A0(72);
            }
        });
        this.f41154I0.observeEvent(15, new BasePropertiesChangeViewModelObserver<CommerceUIPageEventPayload>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.21
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(CommerceUIPageEventPayload commerceUIPageEventPayload) {
                int i10 = BaseActivity.f41145R0;
                BaseActivity baseActivity = BaseActivity.this;
                K0 k10 = new K0(commerceUIPageEventPayload.f51550a);
                k10.f51143c = commerceUIPageEventPayload.f51551b;
                k10.f51142b = commerceUIPageEventPayload.f51552c;
                k10.f51145e = commerceUIPageEventPayload.f51553d;
                baseActivity.q0(k10);
            }
        });
        StoreListener.f51180j.observe(this, new b2(this, 2));
        SleepTimer.INSTANCE.getOnSleepTimerEndedLiveData().observe(this, new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.common.activity.BaseActivity.22
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                int i10 = BaseActivity.f41145R0;
                if (bool.booleanValue()) {
                    p248lh.b.b().f(new SnackBarEvent(W7.d.c.SLEEPTIMER_ENDED));
                }
            }
        });
    }

    public final void M0(p308oi.a aVar, boolean z10) {
        Objects.toString(M());
        com.apple.android.music.social.lightidentity.a aVar2 = (com.apple.android.music.social.lightidentity.a) M().E(com.apple.android.music.social.lightidentity.a.class.getSimpleName());
        Objects.toString(aVar2);
        if (aVar2 != null) {
            aVar2.showLoader(false);
            if (!z10) {
                aVar2.h1();
                return;
            }
            ExtensionsKt.w(aVar2);
            if (getIntent() != null && getIntent().getExtras() != null) {
                getIntent().getExtras().remove("intent_key_open_share_play_dialog_path");
            }
            aVar.invoke();
        }
    }

    public final void N0() {
        C3368b.e eVar = C3368b.e.HORIZONTAL;
        String string = getString(R.string.fuse_eviction_alert_title);
        String string2 = getString(R.string.fuse_eviction_alert_desc);
        ArrayList<C3368b.d> arrayList = new ArrayList<>(1);
        C3368b.c cVarD = P.d(arrayList, new C3368b.d(getString(R.string.OK), new w()));
        cVarD.f40223a = string;
        cVarD.f40224b = string2;
        cVarD.f40225c = arrayList;
        cVarD.f40226d = true;
        if (eVar != null) {
            cVarD.f40228f = eVar;
        }
        l0(cVarD);
    }

    public final void O0() {
        long jCurrentTimeMillis;
        long jLongValue;
        Ve.F fD;
        Qb.a.f15781a.getClass();
        if (Qb.a.h()) {
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            C5107c.f60731a.getClass();
            if (TimeUnit.MILLISECONDS.toDays(jCurrentTimeMillis2 - ((Number) C5107c.f().d(C5107c.f60720P, 0L)).longValue()) < 5) {
                return;
            }
            Long l = C5107c.f60736c0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                synchronized (C5107c.f60738d0) {
                    Long l10 = C5107c.f60736c0;
                    if (l10 != null) {
                        jCurrentTimeMillis = l10.longValue();
                    } else {
                        E0 e0F = C5107c.f();
                        O2.e.a<Long> aVar = C5107c.f60721Q;
                        long jLongValue2 = ((Number) e0F.d(aVar, 0L)).longValue();
                        if (jLongValue2 == 0) {
                            jCurrentTimeMillis = System.currentTimeMillis() + TimeUnit.DAYS.toMillis(30L);
                            C5107c.f().h(aVar, Long.valueOf(jCurrentTimeMillis));
                        } else {
                            jCurrentTimeMillis = jLongValue2;
                        }
                        C5107c.f60736c0 = Long.valueOf(jCurrentTimeMillis);
                    }
                }
                jLongValue = jCurrentTimeMillis;
            }
            if (jCurrentTimeMillis2 < jLongValue) {
                Bj.a.c(jLongValue);
                return;
            }
            Context applicationContext = getApplicationContext();
            if (applicationContext == null) {
                applicationContext = this;
            }
            final Of.f fVar = new Of.f(new Of.i(applicationContext));
            Of.i iVar = fVar.f15055a;
            Pf.g gVar = Of.i.f15062c;
            gVar.a("requestInAppReview (%s)", iVar.f15064b);
            if (iVar.f15063a == null) {
                Object[] objArr = new Object[0];
                if (Log.isLoggable("PlayCore", 6)) {
                    Pf.g.b(gVar.f15435a, "Play Store app is either not installed or not the official version", objArr);
                }
                Locale locale = Locale.getDefault();
                HashMap map = Qf.a.f15823a;
                fD = Ve.n.d(new Of.a(new Status(-1, String.format(locale, "Review Error(%d): %s", -1, !map.containsKey(-1) ? "" : C1283d.d((String) map.get(-1), " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#", (String) Qf.a.f15824b.get(-1), ")")), null, null)));
            } else {
                Ve.l lVar = new Ve.l();
                Pf.p pVar = iVar.f15063a;
                Of.g gVar2 = new Of.g(iVar, lVar, lVar);
                synchronized (pVar.f15451f) {
                    pVar.f15450e.add(lVar);
                    Ve.F f10 = lVar.f24187a;
                    A0 a10 = new A0();
                    a10.f13692a = pVar;
                    a10.f13693b = lVar;
                    f10.b(a10);
                }
                synchronized (pVar.f15451f) {
                    try {
                        if (pVar.f15456k.getAndIncrement() > 0) {
                            Pf.g gVar3 = pVar.f15447b;
                            Object[] objArr2 = new Object[0];
                            gVar3.getClass();
                            if (Log.isLoggable("PlayCore", 3)) {
                                Pf.g.b(gVar3.f15435a, "Already connected to the service.", objArr2);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                pVar.a().post(new Pf.j(pVar, lVar, gVar2));
                fD = lVar.f24187a;
            }
            fD.b(new InterfaceC2602e() { // from class: com.apple.android.music.common.activity.g
                @Override // Ve.InterfaceC2602e
                public final void b(Ve.k kVar) {
                    int i10 = BaseActivity.f41145R0;
                    BaseActivity baseActivity = this.f41317a;
                    baseActivity.getClass();
                    if (!kVar.o()) {
                        Objects.toString(kVar.j());
                    } else {
                        baseActivity.f41170v0.postDelayed(baseActivity.new d(fVar, (Of.b) kVar.k(), jCurrentTimeMillis2), 900L);
                    }
                }
            });
        }
    }

    public final void P0() {
        if (G0.i()) {
            if (I7.a.f7374c == null) {
                I7.a.f7374c = new I7.a();
            }
            I7.a aVar = I7.a.f7374c;
            boolean z10 = aVar.f7375a;
            boolean z11 = aVar.f7376b;
            if (!z10 || z11) {
                return;
            }
            ArrayList<C3368b.d> arrayList = new ArrayList<>(2);
            arrayList.add(new C3368b.d(getString(R.string.invoice_dialog_button_turn_off), new Q(this, 2)));
            C3368b.c cVarD = P.d(arrayList, new C3368b.d(getString(R.string.invoice_dialog_button_later), new ViewOnClickListenerC3445k(this, 0)));
            cVarD.f40223a = getString(R.string.invoice_dialog_title);
            cVarD.f40224b = getString(R.string.invoice_dialog_description);
            cVarD.f40225c = arrayList;
            cVarD.f40227e = new DialogInterface.OnDismissListener() { // from class: com.apple.android.music.common.activity.l
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    int i10 = BaseActivity.f41145R0;
                    this.f41326a.G0(true);
                }
            };
            cVarD.f40226d = false;
            C3368b.e1(cVarD).show(M(), "InvoiceDialog");
            if (I7.a.f7374c == null) {
                I7.a.f7374c = new I7.a();
            }
            I7.a.f7374c.f7376b = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002f  */
    public final void Q0() {
        ViewGroup viewGroup = (ViewGroup) y0();
        if (viewGroup != null) {
            J0();
            if (MediaPlaybackPreferences.getInstance().getUseCellularData(this)) {
                this.f41169u0 = W7.b.a(this, W7.b.f24792a, false, "NETWORK_ERROR_TAG", null);
            } else {
                p144gc.d.d().getClass();
                if (p144gc.d.e(this)) {
                    this.f41169u0 = W7.b.a(this, W7.b.f24794c, false, "NETWORK_ERROR_TAG", null);
                } else {
                    this.f41169u0 = W7.b.a(this, W7.b.f24792a, false, "NETWORK_ERROR_TAG", null);
                }
            }
            if (this instanceof MainContentActivity) {
                return;
            }
            viewGroup.addView(this.f41169u0, -1, -1);
            if (viewGroup.getVisibility() != 0) {
                viewGroup.setVisibility(0);
            }
            viewGroup.requestLayout();
        }
    }

    @Override // p212k.d
    public boolean R() {
        androidx.fragment.app.H hM = M();
        ComponentCallbacksC2867o componentCallbacksC2867o = hM.f30903y;
        if ((componentCallbacksC2867o != null && componentCallbacksC2867o.getChildFragmentManager().Q()) || hM.Q()) {
            return false;
        }
        onBackPressed();
        return true;
    }

    public final void R0(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) y0();
        if (viewGroup != null) {
            J0();
            ViewGroup viewGroupA = W7.b.a(this, W7.b.f24795d, z10, "RESPONSE_ERROR_TAG", new b());
            this.f41169u0 = viewGroupA;
            viewGroup.addView(viewGroupA, -1, -1);
            viewGroup.requestLayout();
        }
    }

    public final void S0() {
        J0 j10 = this.f41161P0;
        if (j10 != null && j10.isActive()) {
            this.f41161P0.Q(new CancellationException("Stop listening ML app events."));
        }
        J0 j11 = this.f41162Q0;
        if (j11 == null || !j11.isActive()) {
            return;
        }
        this.f41162Q0.Q(new CancellationException("Stop listening to app events."));
    }

    public final void T0(ComponentCallbacksC2867o componentCallbacksC2867o) {
        BaseActivityFragmentViewModel baseActivityFragmentViewModel = (BaseActivityFragmentViewModel) new e0(componentCallbacksC2867o).a(BaseActivityFragmentViewModel.class);
        HashSet<WeakReference<com.apple.android.music.viewmodel.c>> hashSet = this.f41156K0;
        kotlin.jvm.internal.l.g(hashSet, "<this>");
        if (!hashSet.isEmpty()) {
            Iterator<WeakReference<com.apple.android.music.viewmodel.c>> it = hashSet.iterator();
            while (it.hasNext()) {
                if (it.next().get() == baseActivityFragmentViewModel) {
                    return;
                }
            }
        }
        hashSet.add(new WeakReference<>(baseActivityFragmentViewModel));
    }

    public final void V0(ComponentCallbacksC2867o componentCallbacksC2867o) {
        BaseActivityFragmentViewModel baseActivityFragmentViewModel = (BaseActivityFragmentViewModel) new e0(componentCallbacksC2867o).a(BaseActivityFragmentViewModel.class);
        Iterator<WeakReference<com.apple.android.music.viewmodel.c>> it = this.f41156K0.iterator();
        while (it.hasNext()) {
            com.apple.android.music.viewmodel.c cVar = it.next().get();
            if (cVar == null) {
                it.remove();
            } else if (cVar.equals(baseActivityFragmentViewModel)) {
                it.remove();
            }
        }
    }

    public boolean W0(boolean z10) {
        try {
            boolean z11 = C5158e.f61153d.b(this, C5159f.f61154a) == 0;
            boolean z12 = z11 != this.f41171w0;
            this.f41171w0 = z11;
            return z12 && !z10;
        } catch (Exception unused) {
        }
    }

    public final void X0(boolean z10, boolean z11, boolean z12) {
        LibraryStateInterpretor.State state = new LibraryStateInterpretor.State();
        state.setDownloadMode(z10);
        state.setAddMusicMode(z11);
        state.setLibrarySectionEditMode(z12);
        f0 viewModelStore = getViewModelStore();
        e0.c defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(com.apple.android.music.library.model.LibraryViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ((com.apple.android.music.library.model.LibraryViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK)).setLibraryStateLiveData(LibraryStateInterpretor.interpretState(state));
        this.f41163o0.notifyModeChanged(state);
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    public final int[] b0() {
        return new int[]{R.anim.activity_fade_in, R.anim.activity_fade_out, R.anim.activity_fade_in, R.anim.activity_fade_out};
    }

    @Override // com.apple.android.music.common.R0.a
    public final PlayerMainFragment.l c() {
        return null;
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    public boolean e0() {
        BaseActivity baseActivity;
        toString();
        String strX0 = x0();
        if (strX0 == null || !strX0.startsWith("search")) {
            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
            baseActivity = this;
            com.apple.android.music.metrics.b.t(baseActivity, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, null, null, null, ClickEvent.ClickActionDetail.BACK.getActionDetail());
        } else {
            baseActivity = this;
        }
        baseActivity.j0(null);
        SingleLiveEventObservable<G7.a> singleLiveEventObservable = StoreListener.f51171a;
        StoreListener.a value = StoreListener.a.DISMISS_DIALOGS;
        kotlin.jvm.internal.l.g(value, "value");
        value.toString();
        SingleLiveEventObservable<StoreListener.a> singleLiveEventObservable2 = StoreListener.f51176f;
        if (singleLiveEventObservable2 == null) {
            return false;
        }
        singleLiveEventObservable2.postEvent(value);
        return false;
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    public void g0(Error error) {
        super.g0(error);
        PushNotificationsHandler.sendRegistrationToServer(this);
    }

    @Override // p398t8.c
    public final String getIdForDownloadProgress() {
        return null;
    }

    @Override // N8.q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public final N8.d getF26924a() {
        if (!getF48986g0()) {
            return null;
        }
        N8.d dVar = this.f41174z0;
        return dVar != null ? dVar : this.f41173y0;
    }

    @Override // N8.q
    public final String getMetricPage() {
        if (getMetricPageType() == null || getMetricPageId() == null) {
            return null;
        }
        return getMetricPageType() + "_" + getMetricPageId();
    }

    @Override // N8.q
    public String getMetricPageContext() {
        return com.apple.android.music.metrics.b.INSTANCE.n();
    }

    @Override // N8.q
    public HashMap<String, Object> getMetricPageDetails() {
        return null;
    }

    @Override // N8.q
    public String getMetricPageId() {
        return null;
    }

    @Override // N8.q
    public final String getMetricPageSearchTerm() {
        return null;
    }

    @Override // N8.q
    public String getMetricPageType() {
        return null;
    }

    @Override // N8.q
    public final String getMetricPageUrl() {
        return (String) this.f41155J0.getAttributeValue(6, String.class);
    }

    @Override // N8.q
    public String getRefApp() {
        return null;
    }

    @Override // N8.q
    public final String getRefUrl() {
        return null;
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    @Deprecated
    public void h0(I7.b bVar) {
        toString();
        bVar.b();
        if (bVar.b()) {
            B0(10, bVar);
        }
    }

    @Override // N8.q
    /* JADX INFO: renamed from: isMetricEnabled */
    public boolean getF48986g0() {
        return !(this instanceof MainContentActivity);
    }

    @Override // N8.q
    public boolean isMetricImpressionEnabled() {
        return false;
    }

    @Override // N8.q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public boolean getIsPageReadyForMetric() {
        return true;
    }

    @Override // com.apple.android.music.common.R0.a
    public final void k(int i10, CollectionItemView collectionItemView) {
        throw null;
    }

    @Override // com.apple.android.music.common.R0.a
    public final void o(int i10, CollectionItemView collectionItemView) {
        Objects.toString(collectionItemView);
        if (collectionItemView instanceof M9.t) {
            Objects.toString(((M9.t) collectionItemView).f12369a.getProfileImage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00da  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e5  */
    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, androidx.fragment.app.ActivityC2871t, p089e.i, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        String str;
        ArrayList<p419ua.a> arrayList;
        if (i10 == 1001 || i10 == 1007) {
            if (i11 == -1) {
                if (intent != null) {
                    str = "key_needs_family_setup";
                    if (intent.hasExtra("key_needs_family_setup")) {
                        this.f41151F0 = intent;
                    } else if (intent != null) {
                        str = "key_close_goto_url";
                        if (intent.hasExtra("key_close_goto_url")) {
                            this.f41151F0 = intent;
                        } else {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                } else if (intent != null) {
                    str = "key_close_goto_url";
                    if (intent.hasExtra("key_close_goto_url")) {
                        this.f41151F0 = intent;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (str != null) {
                    Objects.toString(M().E("InvoiceDialog"));
                    if (M().E("InvoiceDialog") != null) {
                        f0 viewModelStore = getViewModelStore();
                        e0.c factory = getDefaultViewModelProviderFactory();
                        p374s3.a defaultCreationExtras = getDefaultViewModelCreationExtras();
                        kotlin.jvm.internal.l.g(factory, "factory");
                        kotlin.jvm.internal.l.g(defaultCreationExtras, "defaultCreationExtras");
                        p413u3.d dVar = new p413u3.d(viewModelStore, factory, defaultCreationExtras);
                        p445vi.d dVarK = p287ni.a.k(ActivityViewModel.class);
                        String strH = dVarK.h();
                        if (strH == null) {
                            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                        }
                        ((ActivityViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK)).pushPostInvoiceAction(str);
                    } else {
                        z0(str);
                    }
                }
            }
        } else if (i10 == 4915) {
            ActivityManager activityManager = (ActivityManager) getSystemService("activity");
            activityManager.isBackgroundRestricted();
            if (!activityManager.isBackgroundRestricted()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C5107c.f60731a.getClass();
                C5107c.f().h(C5107c.f60712H, Long.valueOf(jCurrentTimeMillis));
            }
        } else if (i10 == 33) {
            R6.b.g();
            R6.b.f("BaseActivity", "Log file sucessfully sent", false);
        } else if (i10 == 1003) {
            SingleLiveEventObservable<G7.a.C0056a> singleLiveEventObservable = StoreListener.f51175e;
            if (singleLiveEventObservable != null) {
                singleLiveEventObservable.hasActiveObservers();
            }
            Objects.toString(intent);
            SingleLiveEventObservable<Intent> singleLiveEventObservable2 = StoreListener.l;
            if (singleLiveEventObservable2 != null) {
                singleLiveEventObservable2.postEvent(intent);
            }
        } else if (i10 == 112) {
            try {
                p419ua.c cVar = p419ua.c.f76507d;
                int iA = cVar.a().a();
                Equalizer.Settings properties = new Equalizer(0, iA).getProperties();
                synchronized (cVar) {
                    cVar.b();
                    cVar.f76509b.size();
                    arrayList = cVar.f76509b;
                }
                for (p419ua.a aVar : arrayList) {
                    if (aVar.a() != iA) {
                        new Equalizer(0, aVar.a()).setProperties(properties);
                        aVar.a();
                    }
                }
            } catch (IllegalArgumentException e10) {
                e10.getMessage();
            } catch (IllegalStateException e11) {
                e11.getMessage();
            } catch (UnsupportedOperationException e12) {
                e12.getMessage();
            } catch (RuntimeException e13) {
                e13.getMessage();
            }
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // p212k.d, android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        this.f41164p0 = (BottomNavigationView) findViewById(R.id.bottom_navigation);
        v0();
        this.f41159N0 = true;
        C0993k.e();
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        La.a aVar;
        int i10 = 1;
        super.onCreate(bundle);
        f0 viewModelStore = getViewModelStore();
        e0.c defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(LibraryViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f41163o0 = (LibraryViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        a aVar2 = new a();
        androidx.lifecycle.D d10 = this.f61764a;
        d10.a(aVar2);
        this.f41160O0 = new androidx.lifecycle.K<com.apple.android.medialibrary.playlist.events.f>() { // from class: com.apple.android.music.common.activity.BaseActivity.2
            @Override // androidx.lifecycle.K
            public void onChanged(com.apple.android.medialibrary.playlist.events.f fVar) {
                try {
                    BaseActivity.t0(BaseActivity.this).accept(fVar);
                } catch (Throwable unused) {
                    int i11 = BaseActivity.f41145R0;
                }
            }
        };
        L0();
        p144gc.d.d().getClass();
        p144gc.d.d().getClass();
        if (((p262mb.b) p262mb.a.f()).b(this)) {
            aVar = new La.a();
            getApplicationContext().registerReceiver(aVar, new IntentFilter("android.net.conn.RESTRICT_BACKGROUND_CHANGED"));
        } else {
            aVar = null;
        }
        this.f41157L0 = aVar;
        p144gc.g.a();
        p144gc.f fVar = new p144gc.f();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
        intentFilter.addAction("android.intent.action.MEDIA_EJECT");
        intentFilter.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
        intentFilter.addAction("android.intent.action.MEDIA_SHARED");
        intentFilter.addAction("android.intent.action.MEDIA_NOFS");
        intentFilter.addDataScheme("file");
        getApplicationContext().registerReceiver(fVar, intentFilter);
        this.f41158M0 = fVar;
        this.f41173y0 = new N8.d();
        this.f41170v0 = new Handler();
        this.f41165q0 = p398t8.e.a();
        setVolumeControlStream(3);
        Intent intent = getIntent();
        if (intent.hasExtra("url")) {
            this.f41155J0.setAttributeValue(6, intent.getStringExtra("url"));
        }
        if (intent.hasExtra("content_uri")) {
            intent.getStringExtra("content_uri");
        } else if (intent.hasExtra("original_url")) {
            intent.getStringExtra("original_url");
        }
        if (!p248lh.b.b().e(this)) {
            p248lh.b.b().j(0, this, false);
        }
        W0(true);
        if (this.f41171w0) {
            try {
                C3210j c3210jC = C3202b.e(this).c();
                c3210jC.getClass();
                C5538m.d("Must be called from the main thread.");
                c3210jC.a(this, AbstractC3209i.class);
                C3205e c3205eC = C3202b.e(this).c().c();
                this.f41172x0 = c3205eC != null && c3205eC.c();
            } catch (Exception unused) {
                this.f41172x0 = false;
                this.f41171w0 = false;
            }
        }
        d10.a(new C3458f(this, AbstractC2922u.b.CREATED, this.f41152G0));
        this.f41153H0 = p212k.f.f61552b;
        S0();
        Xj.c cVar = Y.f13596a;
        Oj.e dispatcher = Uj.q.f22955a;
        kotlin.jvm.internal.l.g(dispatcher, "dispatcher");
        C2505d c2505dA = Nj.H.a(dispatcher);
        x xVar = new x(this);
        P9.f fVar2 = P9.f.f15333a;
        this.f41161P0 = C1699g.c(c2505dA, null, null, new P9.h(xVar, null), 3);
        this.f41162Q0 = P9.f.b(c2505dA, new Fi.e(this, i10));
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        this.f41150E0 = menu;
        if (w0() <= 0) {
            return super.onCreateOptionsMenu(menu);
        }
        getMenuInflater().inflate(w0(), menu);
        this.f41150E0 = menu;
        return true;
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f41171w0) {
            C3210j c3210jC = C3202b.e(this).c();
            c3210jC.getClass();
            C5538m.d("Must be called from the main thread.");
            c3210jC.e(this, AbstractC3209i.class);
        }
        if (this.f41157L0 != null) {
            p144gc.d dVarD = p144gc.d.d();
            La.a aVar = this.f41157L0;
            dVarD.getClass();
            if (aVar != null) {
                getApplicationContext().unregisterReceiver(aVar);
            }
        }
        if (this.f41158M0 != null) {
            p144gc.g.a();
            p144gc.f fVar = this.f41158M0;
            if (fVar != null) {
                getApplicationContext().unregisterReceiver(fVar);
            }
        }
        HashSet<WeakReference<com.apple.android.music.viewmodel.c>> hashSet = this.f41156K0;
        if (hashSet != null) {
            hashSet.clear();
        }
        S0();
        this.f41154I0 = null;
        this.f41155J0 = null;
        this.f41174z0 = null;
    }

    @Override // p398t8.c
    public final void onDownloadEventData(p398t8.b bVar, Object obj) {
        com.apple.android.music.metrics.b bVar2 = com.apple.android.music.metrics.b.INSTANCE;
        com.apple.android.music.metrics.f.f().d(new DownloadCompleteEvent(obj));
    }

    public void onDownloadStateChanged(p398t8.b bVar, p398t8.d dVar) {
        HashMap<String, String> map;
        Menu menu;
        dVar.name();
        Objects.toString(this.f41149D0);
        if (this.f41149D0 != null) {
            if (bVar == null) {
                dVar.name();
                if ((dVar == p398t8.d.SERVICE_DOWNLOAD_START || dVar == p398t8.d.SERVICE_COMPLETE_ALL_UI || dVar == p398t8.d.SERVICE_COMPLETE_ALL || dVar == p398t8.d.SERVICE_CANCEL_ALL) && (menu = this.f41150E0) != null) {
                    onPrepareOptionsMenu(menu);
                }
            }
            if (dVar == p398t8.d.SERVER_ERROR_3770) {
                if (bVar != null) {
                    map = new HashMap<>();
                    map.put("adamId", bVar.getId());
                } else {
                    map = null;
                }
                K0 k10 = new K0("korAgeVerificationUrl");
                k10.f51143c = x0();
                k10.f51142b = "";
                k10.f51144d = map;
                q0(k10);
            }
        }
        if (dVar == p398t8.d.SERVICE_COMPLETE_ALL_UI || dVar == p398t8.d.SERVICE_COMPLETE_ALL || dVar == p398t8.d.SERVICE_CANCEL_ALL) {
            p202ja.J.f60481a.getClass();
            p202ja.J.g().h(p202ja.J.f60490j, Boolean.FALSE);
        }
    }

    public void onEventMainThread(RecentlyPlayedUpdateEvent recentlyPlayedUpdateEvent) {
    }

    @Override // p089e.i, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent.getBooleanExtra("upNavigation", false)) {
            j0(intent);
        } else {
            k0(intent);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (d0()) {
            return super.onOptionsItemSelected(menuItem);
        }
        int itemId = menuItem.getItemId();
        if (itemId == R.id.settings) {
            M9.p.a(this, R.id.action_settings);
        } else if (itemId == R.id.debug_settings) {
            M9.p.a(this, R.id.action_internal_debug_settings);
        } else if (itemId == R.id.active_downloads_menu_item) {
            Bundle bundle = new Bundle();
            DialogHostFragmentKt.b(bundle);
            M9.p.b(this, R.id.downloading_fragment, bundle);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onPause() {
        super.onPause();
        if (p248lh.b.b().e(this)) {
            try {
                p248lh.b.b().l(this);
            } catch (Exception unused) {
            }
        }
        p144gc.e eVar = p144gc.d.d().f58710a;
        if (eVar != null) {
            try {
                if (eVar.f58719a) {
                    getApplicationContext().unregisterReceiver(eVar);
                    eVar.f58719a = false;
                }
            } catch (Exception unused2) {
            }
        }
    }

    @Override // android.app.Activity
    public final boolean onPrepareOptionsMenu(Menu menu) {
        boolean zOnPrepareOptionsMenu = super.onPrepareOptionsMenu(menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.app_bar_profile);
        this.f41147B0 = menuItemFindItem;
        if (menuItemFindItem != null) {
            if (f1.j(this) && T0.d()) {
                if (this.f41146A0 == null) {
                    LayoutInflater layoutInflater = getLayoutInflater();
                    int i10 = Ef.f69887b0;
                    Ef ef2 = (Ef) ViewDataBinding.w(layoutInflater, R.layout.user_profile_badge, null, false, androidx.databinding.g.f30585b);
                    this.f41146A0 = ef2;
                    ef2.j0(95, new com.apple.android.music.common.r(this, null));
                }
                this.f41147B0.setActionView(this.f41146A0.f30564d);
                UserProfile userProfileC = Xa.c.c();
                M9.t tVar = new M9.t();
                this.f41148C0 = tVar;
                tVar.f12369a = userProfileC;
                T0 t9 = T0.f60558a;
                int iIntValue = ((Number) T0.e().d(T0.f60566i, 0)).intValue();
                this.f41148C0.setCaption(iIntValue != 0 ? Integer.toString(iIntValue) : null);
                if (this.f41146A0 != null) {
                    this.f41148C0.getCaption();
                    this.f41146A0.o0(this.f41148C0);
                    this.f41146A0.notifyChange();
                    T0.n(false);
                }
            } else if (this.f41147B0.isVisible()) {
                this.f41147B0.setVisible(false);
            }
        }
        MenuItem menuItemFindItem2 = menu.findItem(R.id.active_downloads_menu_item);
        this.f41149D0 = menuItemFindItem2;
        Objects.toString(menuItemFindItem2);
        if (menuItemFindItem2 != null) {
            p451w5.d dVarA = p451w5.d.a(this, R.drawable.ic_active_download);
            menuItemFindItem2.setIcon(dVarA);
            boolean zL = com.apple.android.music.download.controller.a.l();
            if (menuItemFindItem2.isVisible() && !zL) {
                if (dVarA.isRunning()) {
                    dVarA.stop();
                }
                menuItemFindItem2.setVisible(false);
                return zOnPrepareOptionsMenu;
            }
            if (zL) {
                if (!menuItemFindItem2.isVisible()) {
                    menuItemFindItem2.setVisible(true);
                }
                dVarA.isRunning();
                if (!dVarA.isRunning()) {
                    this.f41170v0.postDelayed(new RunnableC3447m(this, dVarA), 500L);
                }
            }
        }
        return zOnPrepareOptionsMenu;
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        if (p212k.f.f61552b != this.f41153H0) {
            recreate();
        }
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onResume() {
        int i10 = 0;
        super.onResume();
        if (!p248lh.b.b().e(this)) {
            p248lh.b.b().j(0, this, false);
        }
        com.apple.android.music.download.controller.a.q(this);
        p144gc.e eVar = p144gc.d.d().f58710a;
        eVar.f58719a = true;
        getApplicationContext().registerReceiver(eVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        com.apple.android.music.utils.H.b("BaseActivity", new RunnableC3444j(this, i10));
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionEnded(AbstractC3209i abstractC3209i, int i10) {
        this.f41172x0 = false;
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionEnding(AbstractC3209i abstractC3209i) {
        this.f41172x0 = false;
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionResumeFailed(AbstractC3209i abstractC3209i, int i10) {
        this.f41172x0 = false;
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionResumed(AbstractC3209i abstractC3209i, boolean z10) {
        this.f41172x0 = true;
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionResuming(AbstractC3209i abstractC3209i, String str) {
        this.f41172x0 = true;
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionStartFailed(AbstractC3209i abstractC3209i, int i10) {
        this.f41172x0 = false;
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionStarted(AbstractC3209i abstractC3209i, String str) {
        this.f41172x0 = true;
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionStarting(AbstractC3209i abstractC3209i) {
        this.f41172x0 = true;
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionSuspended(AbstractC3209i abstractC3209i, int i10) {
        this.f41172x0 = false;
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStart() {
        super.onStart();
        invalidateOptionsMenu();
        ViewGroup viewGroup = this.f41169u0;
        if (viewGroup != null && viewGroup.getTag().equals("NETWORK_ERROR_TAG")) {
            I0();
        }
        this.f41173y0 = new N8.d();
        com.apple.android.music.metrics.b.INSTANCE.T(this);
        if (this.f41171w0) {
            W0(false);
        }
        E0();
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStop() {
        MenuItem menuItem;
        super.onStop();
        com.apple.android.music.download.controller.a.u(this);
        if (getF48986g0()) {
            com.apple.android.music.metrics.b.B(this, this.f41173y0);
        }
        Handler handler = this.f41170v0;
        if (handler != null) {
            handler.removeCallbacks(null);
        }
        if (this.f41150E0 == null || (menuItem = this.f41149D0) == null || !menuItem.isVisible()) {
            return;
        }
        ((p451w5.d) this.f41149D0.getIcon()).stop();
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    public final void q0(K0 k10) {
        Ck.I i10 = new Ck.I(this, 3, k10);
        D1.v.e().d().awaitBagConfigWithTimeout(E.a.g(this), new p035bb.a(i10, this), new com.apple.android.music.commerce.activities.h(i10, this));
    }

    @Override // com.apple.android.music.common.R0.a
    public final boolean r() {
        return false;
    }

    @Override // p398t8.c
    public final boolean shouldReceiveDownloadProgress() {
        return false;
    }

    @Override // com.apple.android.music.common.P0
    public boolean useWidescreenLayout() {
        return f1.j(this);
    }

    @Override // com.apple.android.music.common.R0.a
    public final boolean v() {
        return false;
    }

    public final void v0() {
        boolean z10 = this instanceof MainContentActivity;
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_actionbar);
        this.f41166r0 = toolbar;
        if (toolbar == null) {
            this.f41166r0 = (Toolbar) findViewById(R.id.main_toolbar);
        }
        this.f41167s0 = findViewById(R.id.toolbar_divider);
        this.f41168t0 = findViewById(R.id.app_bar_layout);
        Toolbar toolbar2 = this.f41166r0;
        if (toolbar2 == null) {
            return;
        }
        Toolbar toolbar3 = this.f41166r0;
        p212k.h hVar = (p212k.h) O();
        Object obj = hVar.f61600k;
        if (obj instanceof Activity) {
            hVar.G();
            p212k.a aVar = hVar.f61580L;
            if (aVar instanceof p212k.y) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            hVar.f61581M = null;
            if (aVar != null) {
                aVar.h();
            }
            hVar.f61580L = null;
            if (toolbar3 != null) {
                p212k.v vVar = new p212k.v(toolbar3, obj != null ? ((Activity) obj).getTitle() : hVar.f61582Q, hVar.f61616y);
                hVar.f61580L = vVar;
                hVar.f61616y.f61625b = vVar.f61675c;
                toolbar3.setBackInvokedCallbackEnabled(true);
            } else {
                hVar.f61616y.f61625b = null;
            }
            hVar.h();
        }
        p212k.a aVarP = P();
        if (aVarP != null) {
            boolean z11 = !z10;
            aVarP.t(z11);
            aVarP.m(z11);
            aVarP.n(z11);
            aVarP.o(false);
            f1.d(this);
        }
    }

    public int w0() {
        return R.menu.app_bar;
    }

    public String x0() {
        return "";
    }

    public View y0() {
        return findViewById(R.id.coordinator_layout);
    }

    public final void z0(String str) {
        Object objA;
        SubscriptionStatusFamily subscriptionStatusFamily;
        if (str == null) {
            return;
        }
        if (str.equals("key_close_goto_url")) {
            Uri uri = Uri.parse(this.f41151F0.getStringExtra("key_close_goto_url"));
            if (this.f41151F0.getBooleanExtra("key_close_goto_url_internal", true)) {
                M9.s.a aVarA = c1.a(this, uri, false);
                if (!M9.s.a(this, aVarA)) {
                    s0(aVarA.f12368b, 0);
                }
            } else {
                Intent intent = new Intent("android.intent.action.VIEW", uri);
                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent);
                }
            }
            this.f41151F0 = null;
            return;
        }
        if (str.equals("key_needs_family_setup")) {
            a1.f60659a.getClass();
            String str2 = (String) a1.j().d(a1.f60677t, "");
            if (str2.length() == 0) {
                subscriptionStatusFamily = null;
            } else {
                try {
                    objA = (SubscriptionStatusFamily) new Gson().fromJson(str2, SubscriptionStatusFamily.class);
                } catch (Throwable th2) {
                    objA = p020ai.r.a(th2);
                }
                if (objA instanceof ai.q.a) {
                    objA = null;
                }
                subscriptionStatusFamily = (SubscriptionStatusFamily) objA;
            }
            if (subscriptionStatusFamily != null) {
                a1.f60659a.getClass();
                if (((Boolean) a1.j().d(a1.f60680x, Boolean.FALSE)).booleanValue()) {
                    if (subscriptionStatusFamily.getHasFamily()) {
                        M9.p.b(this, R.id.family_info_fragment, null);
                    } else {
                        M9.p.b(this, R.id.family_setup_fragment, null);
                    }
                }
            }
        }
    }

    public void onEventMainThread(ExternalSDCardUnmountedEvent externalSDCardUnmountedEvent) {
        if (externalSDCardUnmountedEvent.f43048a) {
            String string = getString(R.string.external_sd_card_unmounted_message);
            C3368b.c cVar = new C3368b.c();
            cVar.f40223a = getString(R.string.external_sd_card_unmounted_title);
            cVar.f40224b = string;
            l0(cVar);
        }
    }

    public void onEventMainThread(ShowAgeGateRatingDialog showAgeGateRatingDialog) {
        C4153i.C(this, showAgeGateRatingDialog.f50005a, showAgeGateRatingDialog.f50006b);
    }

    public void onEventMainThread(FuseEvictionAlertCustomMessageEvent fuseEvictionAlertCustomMessageEvent) {
        Payload payload = fuseEvictionAlertCustomMessageEvent.f43081a;
        if (payload == null) {
            N0();
            return;
        }
        String title = payload.getTitle();
        String text = payload.getText();
        C3368b.e eVar = C3368b.e.HORIZONTAL;
        ArrayList<C3368b.d> arrayList = new ArrayList<>();
        if (payload.getButtons() != null) {
            for (Button button : payload.getButtons()) {
                arrayList.add(new C3368b.d(button.getTitle(), new v(this, button, button.getClientActionDeepLink())));
            }
        }
        C3368b.c cVar = new C3368b.c();
        cVar.f40223a = title;
        cVar.f40224b = text;
        cVar.f40225c = arrayList;
        cVar.f40226d = true;
        if (eVar != null) {
            cVar.f40228f = eVar;
        }
        l0(cVar);
    }

    public void E0() {
    }

    public void I0() {
    }

    public void D0(com.apple.android.medialibrary.playlist.events.f fVar) {
    }

    public void U0(boolean z10) {
    }

    @Override // p398t8.c
    public final void onDownloadProgressChanged(float f10) {
    }

    public void onEventMainThread(OpenAppInternalUriEvent openAppInternalUriEvent) {
        openAppInternalUriEvent.f40041a.toString();
        M9.s.a aVarA = c1.a(this, openAppInternalUriEvent.f40041a, true);
        if (M9.s.a(this, aVarA)) {
            return;
        }
        s0(aVarA.f12368b, 0);
    }

    public void onEventMainThread(ShowStorePageEvent showStorePageEvent) {
        boolean zEquals = "banner".equals(showStorePageEvent.f40043b);
        String str = showStorePageEvent.f40042a;
        if (zEquals && "welcome-carrier".equals(str)) {
            D1.v.e();
            Pb.a aVarC = p243lb.b.c();
            aVarC.f15360b = new C3442h(this, 0);
            aVarC.f15361c = new C3443i();
            aVarC.b();
            return;
        }
        K0 k10 = new K0(str);
        k10.f51142b = showStorePageEvent.f40043b;
        k10.f51144d = showStorePageEvent.f40044c;
        k10.f51143c = x0();
        q0(k10);
    }

    public void onEventMainThread(MediaTransferStatusEvent mediaTransferStatusEvent) {
        boolean z10 = mediaTransferStatusEvent.f49123a;
        MediaTransferStatusEvent.a aVar = mediaTransferStatusEvent.f49124b;
        if (z10) {
            if (aVar == MediaTransferStatusEvent.a.SUCCESS) {
                p248lh.b.b().f(new SnackBarEvent(aVar.a()));
                return;
            }
            return;
        }
        String string = getString(aVar.e());
        String string2 = getString(aVar.a());
        ArrayList<C3368b.d> arrayList = new ArrayList<>(1);
        C3368b.c cVarD = P.d(arrayList, new C3368b.d(getString(R.string.ok), null));
        cVarD.f40223a = string;
        cVarD.f40224b = string2;
        cVarD.f40225c = arrayList;
        l0(cVarD);
    }

    public void onEventMainThread(SnackBarEvent snackBarEvent) {
        Snackbar.a aVar;
        WeakReference<View.OnClickListener> weakReference = snackBarEvent.f43091f;
        View.OnClickListener onClickListener = weakReference != null ? weakReference.get() : null;
        String str = snackBarEvent.f43087b;
        int i10 = snackBarEvent.f43086a;
        W7.d.c cVar = snackBarEvent.f43089d;
        if (onClickListener == null && cVar == null) {
            if (i10 != 0) {
                View viewY0 = y0();
                Context context = W7.d.f24797a;
                if (viewY0 != null) {
                    W7.d.c(viewY0, viewY0.getResources().getText(i10), -1).l();
                    return;
                }
                return;
            }
            View viewY1 = y0();
            if (viewY1 != null) {
                W7.d.c(viewY1, str, -1).l();
                return;
            } else {
                Context context2 = W7.d.f24797a;
                return;
            }
        }
        if (cVar != null) {
            if (str != null) {
                View viewY2 = y0();
                WeakReference<Snackbar.a> weakReference2 = snackBarEvent.f43092g;
                W7.d.g(viewY2, str, cVar, weakReference2 != null ? weakReference2.get() : null, -1);
                return;
            }
            View viewY3 = y0();
            WeakReference<Snackbar.a> weakReference3 = snackBarEvent.f43092g;
            aVar = weakReference3 != null ? weakReference3.get() : null;
            int iB = W7.d.b(cVar, snackBarEvent.f43090e);
            W7.d.g(viewY3, W7.d.f24797a.getString(iB), cVar, aVar, -1);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            AppleMusicApplication.a.a().getResources().getResourceEntryName(iB);
            return;
        }
        View viewY4 = y0();
        WeakReference<View.OnClickListener> weakReference4 = snackBarEvent.f43091f;
        View.OnClickListener onClickListener2 = weakReference4 != null ? weakReference4.get() : null;
        WeakReference<Snackbar.a> weakReference5 = snackBarEvent.f43092g;
        aVar = weakReference5 != null ? weakReference5.get() : null;
        Context context3 = W7.d.f24797a;
        if (viewY4 != null) {
            Snackbar snackbarC = W7.d.c(viewY4, viewY4.getResources().getText(i10), 0);
            if (aVar != null) {
                snackbarC.a(aVar);
            }
            snackbarC.k(snackBarEvent.f43088c, onClickListener2);
            com.apple.android.music.utils.F f10 = com.apple.android.music.utils.F.f51085a;
            ((SnackbarContentLayout) snackbarC.f55039i.getChildAt(0)).getActionView().setTextColor(U.a().getColor(R.color.color_primary));
            snackbarC.l();
        }
    }

    public void onEventMainThread(ShowDownloadExplicitDialog showDownloadExplicitDialog) {
        C4153i c4153i = C4153i.f51285a;
        C4153i.b bVar = C4153i.b.DOWNLOAD;
        c4153i.getClass();
        C4153i.D(this, bVar);
    }

    public void onEventMainThread(DownloadConstraintError downloadConstraintError) {
        downloadConstraintError.getClass();
        M6.d dVarK = F9.o.k(null, 1, false, null);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return;
        }
        this.f41152G0.c(((com.apple.android.medialibrary.library.a) mediaLibraryD0).C(dVarK, null).i(p502yh.a.a()).j(new C1338g(this, 5), new D0().a()));
    }

    public void onEventMainThread(ShowDownloadShowsMoviesRatingDialog showDownloadShowsMoviesRatingDialog) {
        C4153i c4153i = C4153i.f51285a;
        C4153i.f51285a.getClass();
        C4153i.E(this, true);
    }

    public void onEventMainThread(ShowSongRevokedDialogEvent showSongRevokedDialogEvent) {
        C3368b.c cVar = new C3368b.c();
        cVar.f40223a = null;
        cVar.f40224b = getString(R.string.store_error_unavailable_content);
        l0(cVar);
    }

    public void onEventMainThread(DownloadServiceProgressAvailableEvent downloadServiceProgressAvailableEvent) {
        Dh.b<p398t8.c, Boolean> bVarA = downloadServiceProgressAvailableEvent.a();
        if (bVarA != null) {
            try {
                Boolean bool = Boolean.TRUE;
                bVarA.a(bool, this);
                bVarA.a(bool, this.f41165q0);
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
    }

    public void onEventMainThread(OutOfStorageEvent outOfStorageEvent) {
        String string;
        if (p202ja.J.a().equals(getResources().getStringArray(R.array.download_locations_values)[1])) {
            string = getString(R.string.download_out_of_storage_message_sd_card);
        } else {
            string = getString(R.string.download_out_of_storage_message_device);
        }
        C3368b.c cVar = new C3368b.c();
        cVar.f40223a = getString(R.string.download_out_of_storage_title);
        cVar.f40224b = string;
        l0(cVar);
    }

    public void onEventMainThread(ConnectedToCellularEvent connectedToCellularEvent) {
        ViewGroup viewGroup = this.f41169u0;
        if (viewGroup == null || !viewGroup.getTag().equals("NETWORK_ERROR_TAG")) {
            return;
        }
        I0();
    }

    public void onEventMainThread(ConnectedToWifiEvent connectedToWifiEvent) {
        ViewGroup viewGroup = this.f41169u0;
        if (viewGroup == null || !viewGroup.getTag().equals("NETWORK_ERROR_TAG")) {
            return;
        }
        I0();
    }

    public void onEventMainThread(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        this.f41165q0.d(removeFromLibrarySuccessMLEvent.f3287a);
    }

    public void onEventMainThread(RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent) {
        this.f41165q0.d(removeOfflineAvailableSuccessMLEvent.f3287a);
    }

    public void onEventMainThread(BookKeeperUpdateEvent bookKeeperUpdateEvent) {
        B0(64, bookKeeperUpdateEvent);
    }

    public void onEventMainThread(FuseCancelSubscriptionEvent fuseCancelSubscriptionEvent) {
        C3368b.e eVar = C3368b.e.HORIZONTAL;
        String string = getString(R.string.subscription_canceled_title);
        String string2 = getString(R.string.subscription_canceled_body);
        ArrayList<C3368b.d> arrayList = new ArrayList<>(1);
        arrayList.add(new C3368b.d(getString(R.string.OK), null));
        C3368b.c cVarD = P.d(arrayList, new C3368b.d(getString(R.string.learn_more), new c()));
        cVarD.f40223a = string;
        cVarD.f40224b = string2;
        cVarD.f40225c = arrayList;
        cVarD.f40226d = true;
        if (eVar != null) {
            cVarD.f40228f = eVar;
        }
        l0(cVarD);
    }

    public void onEventMainThread(FusePUEvent fusePUEvent) {
        Objects.toString(fusePUEvent);
        PUPayload pUPayload = fusePUEvent.f43082a;
        a1 a1Var = a1.f60659a;
        a1Var.getClass();
        String str = (String) a1.j().d(a1.f60670m, "");
        toString();
        Objects.toString(pUPayload);
        if (pUPayload != null) {
            Qb.a.f15781a.getClass();
            if (!Qb.a.h() || str == null) {
                return;
            }
            int i10 = Calendar.getInstance().get(6) + (Calendar.getInstance().get(1) * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
            a1Var.getClass();
            boolean zBooleanValue = ((Boolean) a1.j().d(a1.l, Boolean.FALSE)).booleanValue();
            E0 e0J = a1.j();
            O2.e.a<Integer> aVar = a1.f60671n;
            if (i10 > ((Number) e0J.d(aVar, 0)).intValue() || zBooleanValue) {
                a1.j().h(aVar, Integer.valueOf(i10));
                toString();
                pUPayload.getPriceChangeSkuId();
                Bundle bundle = new Bundle();
                bundle.putString("sku_id", pUPayload.getPriceChangeSkuId());
                M9.p.b(this, R.id.price_change_dialog_fragment, bundle);
            }
        }
    }

    public void onEventMainThread(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent) {
        addToLibrarySuccessMLEvent.getClass();
        p259m8.e.b().getClass();
    }

    public void onEventMainThread(FuseEvictionAlertEvent fuseEvictionAlertEvent) {
        N0();
    }
}
