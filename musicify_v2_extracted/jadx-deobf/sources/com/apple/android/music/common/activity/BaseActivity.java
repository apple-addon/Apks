package com.apple.android.music.common.activity;

import ai.C8540q;
import ai.C8541r;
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
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9134D;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9130B;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.InterfaceC9142L;
import bb.C9907a;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.playlist.events.C10512f;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C10595U;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.C10962b2;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC10918Q;
import com.apple.android.music.commerce.activities.C11270h;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import com.apple.android.music.commerce.events.OpenAppInternalUriEvent;
import com.apple.android.music.commerce.events.ShowStorePageEvent;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.commerce.fragments.ViewOnClickListenerC11397s;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.AppSettingsViewModel;
import com.apple.android.music.common.BaseActivityFragmentViewModel;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C11843f;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.InterfaceC11560P0;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.common.activity.BaseActivity.RunnableC11753d;
import com.apple.android.music.common.event.ShowSongRevokedDialogEvent;
import com.apple.android.music.download.controller.C12357a;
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
import com.apple.android.music.metrics.C13335f;
import com.apple.android.music.metrics.EnumC13331b;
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
import com.apple.android.music.social.lightidentity.C15221a;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15497H;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.utils.C15548c1;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.EnumC15620g;
import com.apple.android.music.viewmodel.InterfaceC15616c;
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
import je.C19515e;
import je.C19516f;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import ne.C20856m;
import ni.C20883a;
import p017Ah.C0135a;
import p041Bj.C0433a;
import p047C3.C0532k;
import p064Ck.C0661I;
import p067D1.C0767v;
import p083Dh.InterfaceC0870b;
import p083Dh.InterfaceC0873e;
import p087E.C0911a;
import p118F9.C1369o;
import p127Fi.C1439e;
import p137G7.C1573a;
import p174I3.C2212d;
import p177I6.C2282P;
import p178I7.C2314a;
import p178I7.C2315b;
import p195J3.C2499g;
import p201J9.InterfaceC2854a;
import p242L9.C3483a;
import p243La.C3484a;
import p259M6.C3651d;
import p262M9.C3671p;
import p262M9.C3674s;
import p262M9.C3675t;
import p282N8.C3932d;
import p282N8.C3938j;
import p282N8.InterfaceC3945q;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p293O.C4142A0;
import p296O2.AbstractC4310e;
import p309Of.AbstractC4494b;
import p309Of.C4493a;
import p309Of.C4498f;
import p309Of.C4499g;
import p309Of.C4501i;
import p309Of.ResultReceiverC4497e;
import p313Oj.AbstractC4538e;
import p324P9.C4593e;
import p324P9.C4594f;
import p324P9.C4596h;
import p326Pb.C4599a;
import p330Pf.C4649g;
import p330Pf.C4652j;
import p330Pf.C4658p;
import p347Qb.C4777a;
import p351Qf.C4789a;
import p363R6.C5033b;
import p436Uj.C6877d;
import p436Uj.C6890q;
import p452Ve.AbstractC7201k;
import p452Ve.C7190F;
import p452Ve.C7202l;
import p452Ve.C7204n;
import p452Ve.InterfaceC7195e;
import p465W7.C7420b;
import p465W7.C7422d;
import p487Xa.C7754c;
import p496Xj.C7858c;
import p582ce.AbstractC10316i;
import p582ce.C10309b;
import p582ce.C10312e;
import p582ce.C10317j;
import p582ce.InterfaceC10318k;
import p658gc.C18715d;
import p658gc.C18716e;
import p658gc.C18717f;
import p658gc.C18718g;
import p712ja.C19374E0;
import p712ja.C19383J;
import p712ja.C19403T0;
import p712ja.C19418a1;
import p712ja.C19422c;
import p722k.AbstractC19606a;
import p722k.AbstractC19611f;
import p722k.C19627v;
import p722k.C19630y;
import p722k.LayoutInflaterFactory2C19613h;
import p735kc.C19914b;
import p753lh.C20390b;
import p764m8.C20596e;
import p766mb.C20602b;
import p766mb.InterfaceC20601a;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC21953Ef;
import p829q8.C21972G0;
import p865s3.AbstractC23015a;
import p881t8.C23301b;
import p881t8.C23304e;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;
import p890u3.C23411d;
import p925w5.C24315d;
import p979yh.C25431a;
import ua.C23435a;
import ua.C23437c;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BaseActivity extends StoreBaseActivity implements InterfaceC23302c, InterfaceC3945q, InterfaceC11571R0.a, InterfaceC10318k<AbstractC10316i>, InterfaceC11560P0, CastSender {

    /* JADX INFO: renamed from: R0 */
    public static final /* synthetic */ int f42337R0 = 0;

    /* JADX INFO: renamed from: A0 */
    public AbstractC21953Ef f42338A0;

    /* JADX INFO: renamed from: B0 */
    public MenuItem f42339B0;

    /* JADX INFO: renamed from: C0 */
    public C3675t f42340C0;

    /* JADX INFO: renamed from: D0 */
    public MenuItem f42341D0;

    /* JADX INFO: renamed from: E0 */
    public Menu f42342E0;

    /* JADX INFO: renamed from: F0 */
    public Intent f42343F0;

    /* JADX INFO: renamed from: H0 */
    public int f42345H0;

    /* JADX INFO: renamed from: I0 */
    public ActivityViewModel f42346I0;

    /* JADX INFO: renamed from: J0 */
    public ActivityViewModel f42347J0;

    /* JADX INFO: renamed from: L0 */
    public C3484a f42349L0;

    /* JADX INFO: renamed from: M0 */
    public C18717f f42350M0;

    /* JADX INFO: renamed from: O0 */
    public InterfaceC9141K<C10512f> f42352O0;

    /* JADX INFO: renamed from: P0 */
    public C4059J0 f42353P0;

    /* JADX INFO: renamed from: Q0 */
    public C4059J0 f42354Q0;

    /* JADX INFO: renamed from: o0 */
    public LibraryViewModel f42355o0;

    /* JADX INFO: renamed from: p0 */
    public BottomNavigationView f42356p0;

    /* JADX INFO: renamed from: q0 */
    public C23304e f42357q0;

    /* JADX INFO: renamed from: r0 */
    public Toolbar f42358r0;

    /* JADX INFO: renamed from: s0 */
    public View f42359s0;

    /* JADX INFO: renamed from: t0 */
    public View f42360t0;

    /* JADX INFO: renamed from: u0 */
    public ViewGroup f42361u0;

    /* JADX INFO: renamed from: v0 */
    public Handler f42362v0;

    /* JADX INFO: renamed from: w0 */
    public boolean f42363w0;

    /* JADX INFO: renamed from: x0 */
    public boolean f42364x0;

    /* JADX INFO: renamed from: y0 */
    public C3932d f42365y0;

    /* JADX INFO: renamed from: z0 */
    public C3932d f42366z0;

    /* JADX INFO: renamed from: G0 */
    public final C0135a f42344G0 = new C0135a();

    /* JADX INFO: renamed from: K0 */
    public final HashSet<WeakReference<InterfaceC15616c>> f42348K0 = new HashSet<>();

    /* JADX INFO: renamed from: N0 */
    public boolean f42351N0 = false;

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.BaseActivity$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C11750a implements InterfaceC9130B {
        public C11750a() {
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_CREATE)
        public void backupInitializeViews() {
            BaseActivity baseActivity = BaseActivity.this;
            if (baseActivity.f42351N0) {
                return;
            }
            baseActivity.onContentChanged();
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_DESTROY)
        public void removeSelf() {
            int i10 = BaseActivity.f42337R0;
            BaseActivity.this.f63366a.mo12772d(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.BaseActivity$b */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC11751b implements View.OnClickListener {
        public ViewOnClickListenerC11751b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseActivity.this.mo15964I0();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.BaseActivity$c */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC11752c implements View.OnClickListener {
        public ViewOnClickListenerC11752c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseActivity baseActivity = BaseActivity.this;
            Intent intent = new Intent(baseActivity, (Class<?>) StaticHtmlActivity.class);
            intent.putExtra(baseActivity.getString(R.string.INTENT_KEY_SETTINGS_DETAILPAGE_TYPE), "cancel_sub_info");
            baseActivity.startActivity(intent);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.BaseActivity$d */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC11753d implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4498f f42370a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC4494b f42371b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f42372c;

        public RunnableC11753d(C4498f c4498f, AbstractC4494b abstractC4494b, long j10) {
            this.f42370a = c4498f;
            this.f42371b = abstractC4494b;
            this.f42372c = j10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C7190F c7190fM9693e;
            C4498f c4498f = this.f42370a;
            AbstractC4494b abstractC4494b = this.f42371b;
            if (abstractC4494b.mo6826b()) {
                c7190fM9693e = C7204n.m9693e(null);
            } else {
                BaseActivity baseActivity = BaseActivity.this;
                Intent intent = new Intent(baseActivity, (Class<?>) PlayCoreDialogWrapperActivity.class);
                intent.putExtra("confirmation_intent", abstractC4494b.mo6825a());
                intent.putExtra("window_flags", baseActivity.getWindow().getDecorView().getWindowSystemUiVisibility());
                C7202l c7202l = new C7202l();
                intent.putExtra("result_receiver", new ResultReceiverC4497e(c4498f.f15245b, c7202l));
                baseActivity.startActivity(intent);
                c7190fM9693e = c7202l.f24506a;
            }
            final long j10 = this.f42372c;
            c7190fM9693e.mo9662b(new InterfaceC7195e() { // from class: com.apple.android.music.common.activity.u
                @Override // p452Ve.InterfaceC7195e
                /* JADX INFO: renamed from: b */
                public final void mo388b(AbstractC7201k abstractC7201k) {
                    if (!abstractC7201k.mo9675o()) {
                        int i10 = BaseActivity.f42337R0;
                        Objects.toString(abstractC7201k.mo9670j());
                        return;
                    }
                    long millis = TimeUnit.DAYS.toMillis(45L) + j10;
                    int i11 = BaseActivity.f42337R0;
                    C0433a.m807c(System.currentTimeMillis() + 20000);
                    C0433a.m807c(millis);
                    C19422c.f62316c0 = Long.valueOf(millis);
                    C19422c.f62311a.getClass();
                    C19422c.m25780f().m25683h(C19422c.f62301Q, Long.valueOf(millis));
                }
            });
        }
    }

    /* JADX INFO: renamed from: t0 */
    public static InterfaceC0873e m15957t0(BaseActivity baseActivity) {
        C9167f0 viewModelStore = baseActivity.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = baseActivity.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, baseActivity.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(ActivityViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h != null) {
            return ((ActivityViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k)).getEditSessionItemsProcessedConsumer();
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    /* JADX INFO: renamed from: u0 */
    public static void m15958u0(BaseActivity baseActivity, boolean z10) {
        LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(baseActivity.f42355o0.getCurrentLibraryState());
        baseActivity.m15977X0(stateGenerateState.isDownloadMode(), z10, stateGenerateState.isLibrarySectionEditMode());
    }

    /* JADX INFO: renamed from: A0 */
    public final void m15959A0(int i10) {
        Iterator it = new ArrayList(this.f42348K0).iterator();
        while (it.hasNext()) {
            InterfaceC15616c interfaceC15616c = (InterfaceC15616c) ((WeakReference) it.next()).get();
            if (interfaceC15616c != null) {
                interfaceC15616c.notifyEvent(i10);
            }
        }
    }

    /* JADX INFO: renamed from: B0 */
    public final void m15960B0(int i10, Object obj) {
        Iterator it = new ArrayList(this.f42348K0).iterator();
        while (it.hasNext()) {
            InterfaceC15616c interfaceC15616c = (InterfaceC15616c) ((WeakReference) it.next()).get();
            if (interfaceC15616c != null) {
                interfaceC15616c.notifyEvent(i10, obj);
            }
        }
    }

    /* JADX INFO: renamed from: C0 */
    public void mo15808C0() {
        C9167f0 viewModelStore = getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(com.apple.android.music.library.model.LibraryViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ((com.apple.android.music.library.model.LibraryViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k)).setPlaylistSessionEvent(null);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m15961G0(boolean z10) {
        C9167f0 viewModelStore = getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(AppSettingsViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ((AppSettingsViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k)).updateInvoiceSettings(Boolean.valueOf(z10), Boolean.TRUE);
        C9167f0 viewModelStore2 = getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory2 = getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c2 = C0532k.m1027c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k2 = C20883a.m27454k(ActivityViewModel.class);
        String strMo26514h2 = interfaceC23815dM27454k2.mo26514h();
        if (strMo26514h2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ActivityViewModel activityViewModel = (ActivityViewModel) c23411dM1027c2.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dM27454k2);
        m15981z0(activityViewModel.popPostInvoiceAction());
        activityViewModel.pushPostInvoiceAction(null);
    }

    @Override // p725k2.ActivityC19646f
    /* JADX INFO: renamed from: H */
    public final void mo15962H(Intent intent) {
        intent.putExtra("upNavigation", true);
        navigateUpTo(intent);
    }

    /* JADX INFO: renamed from: H0 */
    public final void m15963H0(final InterfaceC0873e<Boolean> interfaceC0873e) {
        String string = getString(R.string.chromecast_queue_replace_dialog_title);
        String string2 = getString(R.string.chromecast_queue_replace_dialog_message);
        String string3 = getString(R.string.chromecast_queue_replace_possitive_button);
        String string4 = getString(R.string.chromecast_queue_replace_negative_button);
        final ArrayList<C11378b.d> arrayList = new ArrayList<>(2);
        arrayList.add(new C11378b.d(string3, new ViewOnClickListenerC11397s(interfaceC0873e, 1, arrayList)));
        C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(string4, new ViewOnClickListenerC11797e(interfaceC0873e, 0, arrayList)));
        cVarM3638d.f41406a = string;
        cVarM3638d.f41407b = string2;
        cVarM3638d.f41408c = arrayList;
        cVarM3638d.f41410e = new DialogInterface.OnDismissListener() { // from class: com.apple.android.music.common.activity.f
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                InterfaceC0873e interfaceC0873e2 = interfaceC0873e;
                ArrayList arrayList2 = arrayList;
                int i10 = BaseActivity.f42337R0;
                try {
                    interfaceC0873e2.accept(Boolean.FALSE);
                    EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                    C3938j.m6044c().m6046d(new C3483a("CastRemoteQueueOverwrite", arrayList2, 1, null));
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        };
        mo15647l0(cVarM3638d);
    }

    /* JADX INFO: renamed from: J0 */
    public final void m15965J0() {
        ViewGroup viewGroup = this.f42361u0;
        if (viewGroup != null && viewGroup.getParent() != null) {
            ((ViewGroup) this.f42361u0.getParent()).removeView(this.f42361u0);
        }
        this.f42361u0 = null;
    }

    /* JADX INFO: renamed from: K0 */
    public final void m15966K0(int i10, Object obj) {
        Iterator it = new ArrayList(this.f42348K0).iterator();
        while (it.hasNext()) {
            InterfaceC15616c interfaceC15616c = (InterfaceC15616c) ((WeakReference) it.next()).get();
            if (interfaceC15616c != null) {
                interfaceC15616c.setAndNotifyAttributeChange(i10, obj);
            }
        }
    }

    /* JADX INFO: renamed from: L0 */
    public void mo15811L0() {
        C9167f0 viewModelStore = getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(ActivityViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ActivityViewModel activityViewModel = (ActivityViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        this.f42346I0 = activityViewModel;
        this.f42347J0 = activityViewModel;
        activityViewModel.observeAttribute(28, new BasePropertiesChangeViewModelObserver<Boolean>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.5
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Boolean bool) {
                BaseActivity.this.mo15812U0(bool.booleanValue());
                BaseActivity baseActivity = BaseActivity.this;
                if (baseActivity.f42359s0 == null) {
                    return;
                }
                if (((Boolean) baseActivity.f42347J0.getAttributeValue(28, Boolean.class, Boolean.TRUE)).booleanValue()) {
                    baseActivity.f42359s0.setVisibility(8);
                } else {
                    baseActivity.f42359s0.setVisibility(0);
                }
            }
        });
        this.f42346I0.observeEvent(6, new BasePropertiesChangeViewModelObserver<String>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.6
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(String str) {
                BaseActivity.this.getClass();
            }
        });
        this.f42346I0.observeEvent(12, new BasePropertiesChangeViewModelObserver(this) { // from class: com.apple.android.music.common.activity.BaseActivity.7
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Object obj) {
                BaseActivity.this.m15650p0(null);
            }
        });
        this.f42346I0.observeEvent(17, new BasePropertiesChangeViewModelObserver<C11378b.c>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.8
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(C11378b.c cVar) {
                BaseActivity.this.mo15647l0(cVar);
            }
        });
        this.f42346I0.observeEvent(22, new BasePropertiesChangeViewModelObserver(this) { // from class: com.apple.android.music.common.activity.BaseActivity.9
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Object obj) {
                BaseActivity.this.invalidateOptionsMenu();
            }
        });
        this.f42346I0.observeEvent(47, new BasePropertiesChangeViewModelObserver<String>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.10
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(String str) {
                BaseActivity.this.f42357q0.m29610d(str);
            }
        });
        this.f42346I0.observeEvent(52, new BasePropertiesChangeViewModelObserver<C19914b>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.11
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(C19914b c19914b) {
                BaseActivity.this.m15653s0(c19914b.f64433b, c19914b.f64432a);
            }
        });
        this.f42346I0.observeEvent(69, new BasePropertiesChangeViewModelObserver<Boolean>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.12
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Boolean bool) {
                BaseActivity.m15958u0(BaseActivity.this, bool.booleanValue());
            }
        });
        this.f42346I0.observeEvent(70, new BasePropertiesChangeViewModelObserver<Boolean>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.13
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Boolean bool) {
                BaseActivity baseActivity = BaseActivity.this;
                boolean zBooleanValue = bool.booleanValue();
                LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(baseActivity.f42355o0.getCurrentLibraryState());
                baseActivity.m15977X0(zBooleanValue, stateGenerateState.isAddMusicMode(), stateGenerateState.isLibrarySectionEditMode());
            }
        });
        this.f42346I0.observeEvent(71, new BasePropertiesChangeViewModelObserver<Boolean>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.14
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Boolean bool) {
                BaseActivity baseActivity = BaseActivity.this;
                bool.booleanValue();
                int i10 = BaseActivity.f42337R0;
                baseActivity.getClass();
                C4594f.m6896a(new C4593e(EnumC15620g.LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM));
            }
        });
        this.f42346I0.observeEvent(56, new BasePropertiesChangeViewModelObserver<InterfaceC2854a>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.15
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(InterfaceC2854a interfaceC2854a) {
                BaseActivity.this.f42347J0.setAttributeValue(32, interfaceC2854a);
                BaseActivity.this.m15966K0(32, interfaceC2854a);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                AppleMusicApplication.C10541a.m15195c().f38473H = interfaceC2854a;
                BaseActivity baseActivity = BaseActivity.this;
                baseActivity.getClass();
                if (interfaceC2854a == null || interfaceC2854a.sessionLiveData() == null) {
                    return;
                }
                interfaceC2854a.sessionLiveData().observe(baseActivity, baseActivity.f42352O0);
            }
        });
        this.f42346I0.observeEvent(57, new BasePropertiesChangeViewModelObserver<InterfaceC2854a>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.16
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(InterfaceC2854a interfaceC2854a) {
                if (interfaceC2854a != null) {
                    int i10 = BaseActivity.f42337R0;
                    Objects.toString(interfaceC2854a.mo3700y());
                    interfaceC2854a.release();
                    BaseActivity.this.f42347J0.setAttributeValue(32, null);
                    BaseActivity.this.m15966K0(32, null);
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    AppleMusicApplication.C10541a.m15195c().f38473H = null;
                    BaseActivity.this.getClass();
                }
            }
        });
        this.f42346I0.observeEvent(61, new BasePropertiesChangeViewModelObserver(this) { // from class: com.apple.android.music.common.activity.BaseActivity.17
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Object obj) {
                InterfaceC2854a interfaceC2854a;
                if (C10503a.m15114d0() != null && (interfaceC2854a = (InterfaceC2854a) BaseActivity.this.f42347J0.getAttributeValue(32, InterfaceC2854a.class)) != null) {
                    interfaceC2854a.mo3677a();
                }
                BaseActivity.this.mo15808C0();
                BaseActivity.m15958u0(BaseActivity.this, false);
            }
        });
        this.f42346I0.observeEvent(62, new BasePropertiesChangeViewModelObserver(this) { // from class: com.apple.android.music.common.activity.BaseActivity.18
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Object obj) {
                InterfaceC2854a interfaceC2854a;
                if (C10503a.m15114d0() != null && (interfaceC2854a = (InterfaceC2854a) BaseActivity.this.f42347J0.getAttributeValue(32, InterfaceC2854a.class)) != null) {
                    interfaceC2854a.mo3669G();
                }
                BaseActivity.this.mo15808C0();
                BaseActivity.m15958u0(BaseActivity.this, false);
            }
        });
        this.f42346I0.observeEvent(58, new BasePropertiesChangeViewModelObserver<C10512f>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.19
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(C10512f c10512f) {
                if (c10512f.f38408a == C10512f.a.DUPLICATES_DIALOG) {
                    BaseActivity.this.mo15809D0(c10512f);
                    return;
                }
                BaseActivity owner = BaseActivity.this;
                C19981l.m26525g(owner, "owner");
                C9167f0 viewModelStore2 = owner.getViewModelStore();
                C9165e0.c defaultViewModelProviderFactory2 = owner.getDefaultViewModelProviderFactory();
                C23411d c23411dM1027c2 = C0532k.m1027c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, owner.getDefaultViewModelCreationExtras());
                InterfaceC23815d interfaceC23815dM27454k2 = C20883a.m27454k(com.apple.android.music.library.model.LibraryViewModel.class);
                String strMo26514h2 = interfaceC23815dM27454k2.mo26514h();
                if (strMo26514h2 == null) {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                ((com.apple.android.music.library.model.LibraryViewModel) c23411dM1027c2.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dM27454k2)).setPlaylistSessionEvent(c10512f);
            }
        });
        this.f42346I0.observeEvent(72, new BasePropertiesChangeViewModelObserver<Object>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.20
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Object obj) {
                BaseActivity.this.m15959A0(72);
            }
        });
        this.f42346I0.observeEvent(15, new BasePropertiesChangeViewModelObserver<CommerceUIPageEventPayload>(this) { // from class: com.apple.android.music.common.activity.BaseActivity.21
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(CommerceUIPageEventPayload commerceUIPageEventPayload) {
                int i10 = BaseActivity.f42337R0;
                BaseActivity baseActivity = BaseActivity.this;
                C15504K0 c15504k0 = new C15504K0(commerceUIPageEventPayload.f52936a);
                c15504k0.f52523c = commerceUIPageEventPayload.f52937b;
                c15504k0.f52522b = commerceUIPageEventPayload.f52938c;
                c15504k0.f52525e = commerceUIPageEventPayload.f52939d;
                baseActivity.mo15651q0(c15504k0);
            }
        });
        StoreListener.f52560j.observe(this, new C10962b2(this, 2));
        SleepTimer.INSTANCE.getOnSleepTimerEndedLiveData().observe(this, new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.common.activity.BaseActivity.22
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                int i10 = BaseActivity.f42337R0;
                if (bool.booleanValue()) {
                    C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.SLEEPTIMER_ENDED));
                }
            }
        });
    }

    /* JADX INFO: renamed from: M0 */
    public final void m15967M0(InterfaceC21222a interfaceC21222a, boolean z10) {
        Objects.toString(m12337M());
        C15221a c15221a = (C15221a) m12337M().m12158E(C15221a.class.getSimpleName());
        Objects.toString(c15221a);
        if (c15221a != null) {
            c15221a.showLoader(false);
            if (!z10) {
                c15221a.m19161h1();
                return;
            }
            ExtensionsKt.m19317w(c15221a);
            if (getIntent() != null && getIntent().getExtras() != null) {
                getIntent().getExtras().remove("intent_key_open_share_play_dialog_path");
            }
            interfaceC21222a.invoke();
        }
    }

    /* JADX INFO: renamed from: N0 */
    public final void m15968N0() {
        C11378b.e eVar = C11378b.e.HORIZONTAL;
        String string = getString(R.string.fuse_eviction_alert_title);
        String string2 = getString(R.string.fuse_eviction_alert_desc);
        ArrayList<C11378b.d> arrayList = new ArrayList<>(1);
        C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(getString(R.string.OK), new ViewOnClickListenerC11815w()));
        cVarM3638d.f41406a = string;
        cVarM3638d.f41407b = string2;
        cVarM3638d.f41408c = arrayList;
        cVarM3638d.f41409d = true;
        if (eVar != null) {
            cVarM3638d.f41411f = eVar;
        }
        mo15647l0(cVarM3638d);
    }

    /* JADX INFO: renamed from: O0 */
    public final void m15969O0() {
        long jCurrentTimeMillis;
        long jLongValue;
        C7190F c7190fM9692d;
        C4777a.f15977a.getClass();
        if (C4777a.m7054h()) {
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            C19422c.f62311a.getClass();
            if (TimeUnit.MILLISECONDS.toDays(jCurrentTimeMillis2 - ((Number) C19422c.m25780f().m25679d(C19422c.f62300P, 0L)).longValue()) < 5) {
                return;
            }
            Long l = C19422c.f62316c0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                synchronized (C19422c.f62318d0) {
                    Long l10 = C19422c.f62316c0;
                    if (l10 != null) {
                        jCurrentTimeMillis = l10.longValue();
                    } else {
                        C19374E0 c19374e0M25780f = C19422c.m25780f();
                        AbstractC4310e.a<Long> aVar = C19422c.f62301Q;
                        long jLongValue2 = ((Number) c19374e0M25780f.m25679d(aVar, 0L)).longValue();
                        if (jLongValue2 == 0) {
                            jCurrentTimeMillis = System.currentTimeMillis() + TimeUnit.DAYS.toMillis(30L);
                            C19422c.m25780f().m25683h(aVar, Long.valueOf(jCurrentTimeMillis));
                        } else {
                            jCurrentTimeMillis = jLongValue2;
                        }
                        C19422c.f62316c0 = Long.valueOf(jCurrentTimeMillis);
                    }
                }
                jLongValue = jCurrentTimeMillis;
            }
            if (jCurrentTimeMillis2 < jLongValue) {
                C0433a.m807c(jLongValue);
                return;
            }
            Context applicationContext = getApplicationContext();
            if (applicationContext == null) {
                applicationContext = this;
            }
            final C4498f c4498f = new C4498f(new C4501i(applicationContext));
            C4501i c4501i = c4498f.f15244a;
            C4649g c4649g = C4501i.f15251c;
            c4649g.m6914a("requestInAppReview (%s)", c4501i.f15253b);
            if (c4501i.f15252a == null) {
                Object[] objArr = new Object[0];
                if (Log.isLoggable("PlayCore", 6)) {
                    C4649g.m6913b(c4649g.f15626a, "Play Store app is either not installed or not the official version", objArr);
                }
                Locale locale = Locale.getDefault();
                HashMap map = C4789a.f16019a;
                c7190fM9692d = C7204n.m9692d(new C4493a(new Status(-1, String.format(locale, "Review Error(%d): %s", -1, !map.containsKey(-1) ? "" : C2212d.m3577d((String) map.get(-1), " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#", (String) C4789a.f16020b.get(-1), ")")), null, null)));
            } else {
                C7202l c7202l = new C7202l();
                C4658p c4658p = c4501i.f15252a;
                C4499g c4499g = new C4499g(c4501i, c7202l, c7202l);
                synchronized (c4658p.f15642f) {
                    c4658p.f15641e.add(c7202l);
                    C7190F c7190f = c7202l.f24506a;
                    C4142A0 c4142a0 = new C4142A0();
                    c4142a0.f13866a = c4658p;
                    c4142a0.f13867b = c7202l;
                    c7190f.mo9662b(c4142a0);
                }
                synchronized (c4658p.f15642f) {
                    try {
                        if (c4658p.f15647k.getAndIncrement() > 0) {
                            C4649g c4649g2 = c4658p.f15638b;
                            Object[] objArr2 = new Object[0];
                            c4649g2.getClass();
                            if (Log.isLoggable("PlayCore", 3)) {
                                C4649g.m6913b(c4649g2.f15626a, "Already connected to the service.", objArr2);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                c4658p.m6916a().post(new C4652j(c4658p, c7202l, c4499g));
                c7190fM9692d = c7202l.f24506a;
            }
            c7190fM9692d.mo9662b(new InterfaceC7195e() { // from class: com.apple.android.music.common.activity.g
                @Override // p452Ve.InterfaceC7195e
                /* JADX INFO: renamed from: b */
                public final void mo388b(AbstractC7201k abstractC7201k) {
                    int i10 = BaseActivity.f42337R0;
                    BaseActivity baseActivity = this.f42509a;
                    baseActivity.getClass();
                    if (!abstractC7201k.mo9675o()) {
                        Objects.toString(abstractC7201k.mo9670j());
                    } else {
                        baseActivity.f42362v0.postDelayed(baseActivity.new RunnableC11753d(c4498f, (AbstractC4494b) abstractC7201k.mo9671k(), jCurrentTimeMillis2), 900L);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final void m15970P0() {
        if (C21972G0.m28618i()) {
            if (C2314a.f7451c == null) {
                C2314a.f7451c = new C2314a();
            }
            C2314a c2314a = C2314a.f7451c;
            boolean z10 = c2314a.f7452a;
            boolean z11 = c2314a.f7453b;
            if (!z10 || z11) {
                return;
            }
            ArrayList<C11378b.d> arrayList = new ArrayList<>(2);
            arrayList.add(new C11378b.d(getString(R.string.invoice_dialog_button_turn_off), new ViewOnClickListenerC10918Q(this, 2)));
            C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(getString(R.string.invoice_dialog_button_later), new ViewOnClickListenerC11803k(this, 0)));
            cVarM3638d.f41406a = getString(R.string.invoice_dialog_title);
            cVarM3638d.f41407b = getString(R.string.invoice_dialog_description);
            cVarM3638d.f41408c = arrayList;
            cVarM3638d.f41410e = new DialogInterface.OnDismissListener() { // from class: com.apple.android.music.common.activity.l
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    int i10 = BaseActivity.f42337R0;
                    this.f42518a.m15961G0(true);
                }
            };
            cVarM3638d.f41409d = false;
            C11378b.m15723e1(cVarM3638d).show(m12337M(), "InvoiceDialog");
            if (C2314a.f7451c == null) {
                C2314a.f7451c = new C2314a();
            }
            C2314a.f7451c.f7453b = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002f  */
    /* JADX INFO: renamed from: Q0 */
    public final void m15971Q0() {
        ViewGroup viewGroup = (ViewGroup) mo15807y0();
        if (viewGroup != null) {
            m15965J0();
            if (MediaPlaybackPreferences.getInstance().getUseCellularData(this)) {
                this.f42361u0 = C7420b.m9860a(this, C7420b.f25122a, false, "NETWORK_ERROR_TAG", null);
            } else {
                C18715d.m24829d().getClass();
                if (C18715d.m24830e(this)) {
                    this.f42361u0 = C7420b.m9860a(this, C7420b.f25124c, false, "NETWORK_ERROR_TAG", null);
                } else {
                    this.f42361u0 = C7420b.m9860a(this, C7420b.f25122a, false, "NETWORK_ERROR_TAG", null);
                }
            }
            if (this instanceof MainContentActivity) {
                return;
            }
            viewGroup.addView(this.f42361u0, -1, -1);
            if (viewGroup.getVisibility() != 0) {
                viewGroup.setVisibility(0);
            }
            viewGroup.requestLayout();
        }
    }

    @Override // p722k.ActivityC19609d
    /* JADX INFO: renamed from: R */
    public boolean mo15791R() {
        C8990H c8990hM12337M = m12337M();
        ComponentCallbacksC9028o componentCallbacksC9028o = c8990hM12337M.f31362y;
        if ((componentCallbacksC9028o != null && componentCallbacksC9028o.getChildFragmentManager().m12166Q()) || c8990hM12337M.m12166Q()) {
            return false;
        }
        onBackPressed();
        return true;
    }

    /* JADX INFO: renamed from: R0 */
    public final void m15972R0(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) mo15807y0();
        if (viewGroup != null) {
            m15965J0();
            ViewGroup viewGroupM9860a = C7420b.m9860a(this, C7420b.f25125d, z10, "RESPONSE_ERROR_TAG", new ViewOnClickListenerC11751b());
            this.f42361u0 = viewGroupM9860a;
            viewGroup.addView(viewGroupM9860a, -1, -1);
            viewGroup.requestLayout();
        }
    }

    /* JADX INFO: renamed from: S0 */
    public final void m15973S0() {
        C4059J0 c4059j0 = this.f42353P0;
        if (c4059j0 != null && c4059j0.isActive()) {
            this.f42353P0.mo6280Q(new CancellationException("Stop listening ML app events."));
        }
        C4059J0 c4059j1 = this.f42354Q0;
        if (c4059j1 == null || !c4059j1.isActive()) {
            return;
        }
        this.f42354Q0.mo6280Q(new CancellationException("Stop listening to app events."));
    }

    /* JADX INFO: renamed from: T0 */
    public final void m15974T0(ComponentCallbacksC9028o componentCallbacksC9028o) {
        BaseActivityFragmentViewModel baseActivityFragmentViewModel = (BaseActivityFragmentViewModel) new C9165e0(componentCallbacksC9028o).m12812a(BaseActivityFragmentViewModel.class);
        HashSet<WeakReference<InterfaceC15616c>> hashSet = this.f42348K0;
        C19981l.m26525g(hashSet, "<this>");
        if (!hashSet.isEmpty()) {
            Iterator<WeakReference<InterfaceC15616c>> it = hashSet.iterator();
            while (it.hasNext()) {
                if (it.next().get() == baseActivityFragmentViewModel) {
                    return;
                }
            }
        }
        hashSet.add(new WeakReference<>(baseActivityFragmentViewModel));
    }

    /* JADX INFO: renamed from: V0 */
    public final void m15975V0(ComponentCallbacksC9028o componentCallbacksC9028o) {
        BaseActivityFragmentViewModel baseActivityFragmentViewModel = (BaseActivityFragmentViewModel) new C9165e0(componentCallbacksC9028o).m12812a(BaseActivityFragmentViewModel.class);
        Iterator<WeakReference<InterfaceC15616c>> it = this.f42348K0.iterator();
        while (it.hasNext()) {
            InterfaceC15616c interfaceC15616c = it.next().get();
            if (interfaceC15616c == null) {
                it.remove();
            } else if (interfaceC15616c.equals(baseActivityFragmentViewModel)) {
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: W0 */
    public boolean mo15976W0(boolean z10) {
        try {
            boolean z11 = C19515e.f62742d.m25890b(this, C19516f.f62743a) == 0;
            boolean z12 = z11 != this.f42363w0;
            this.f42363w0 = z11;
            return z12 && !z10;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: X0 */
    public final void m15977X0(boolean z10, boolean z11, boolean z12) {
        LibraryStateInterpretor.State state = new LibraryStateInterpretor.State();
        state.setDownloadMode(z10);
        state.setAddMusicMode(z11);
        state.setLibrarySectionEditMode(z12);
        C9167f0 viewModelStore = getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(com.apple.android.music.library.model.LibraryViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ((com.apple.android.music.library.model.LibraryViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k)).setLibraryStateLiveData(LibraryStateInterpretor.interpretState(state));
        this.f42355o0.notifyModeChanged(state);
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: b0 */
    public final int[] mo15637b0() {
        return new int[]{R.anim.activity_fade_in, R.anim.activity_fade_out, R.anim.activity_fade_in, R.anim.activity_fade_out};
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: c */
    public final PlayerMainFragment.EnumC13745l mo15849c() {
        return null;
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: e0 */
    public boolean mo15640e0() {
        BaseActivity baseActivity;
        toString();
        String strMo15980x0 = mo15980x0();
        if (strMo15980x0 == null || !strMo15980x0.startsWith("search")) {
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            baseActivity = this;
            EnumC13331b.m16921t(baseActivity, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, null, null, null, ClickEvent.ClickActionDetail.BACK.getActionDetail());
        } else {
            baseActivity = this;
        }
        baseActivity.m15645j0(null);
        SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
        StoreListener.EnumC15521a value = StoreListener.EnumC15521a.DISMISS_DIALOGS;
        C19981l.m26525g(value, "value");
        value.toString();
        SingleLiveEventObservable<StoreListener.EnumC15521a> singleLiveEventObservable2 = StoreListener.f52556f;
        if (singleLiveEventObservable2 == null) {
            return false;
        }
        singleLiveEventObservable2.postEvent(value);
        return false;
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: g0 */
    public void mo15642g0(Error error) {
        super.mo15642g0(error);
        PushNotificationsHandler.sendRegistrationToServer(this);
    }

    @Override // p881t8.InterfaceC23302c
    public final String getIdForDownloadProgress() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public final C3932d getF27290a() {
        if (!getF50353g0()) {
            return null;
        }
        C3932d c3932d = this.f42366z0;
        return c3932d != null ? c3932d : this.f42365y0;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPage() {
        if (getMetricPageType() == null || getMetricPageId() == null) {
            return null;
        }
        return getMetricPageType() + "_" + getMetricPageId();
    }

    @Override // p282N8.InterfaceC3945q
    public String getMetricPageContext() {
        return EnumC13331b.INSTANCE.m16929n();
    }

    @Override // p282N8.InterfaceC3945q
    public HashMap<String, Object> getMetricPageDetails() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public String getMetricPageId() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageSearchTerm() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public String getMetricPageType() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        return (String) this.f42347J0.getAttributeValue(6, String.class);
    }

    @Override // p282N8.InterfaceC3945q
    public String getRefApp() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getRefUrl() {
        return null;
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    @Deprecated
    /* JADX INFO: renamed from: h0 */
    public void mo15643h0(C2315b c2315b) {
        toString();
        c2315b.m3645b();
        if (c2315b.m3645b()) {
            m15960B0(10, c2315b);
        }
    }

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled */
    public boolean getF50353g0() {
        return !(this instanceof MainContentActivity);
    }

    @Override // p282N8.InterfaceC3945q
    public boolean isMetricImpressionEnabled() {
        return false;
    }

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public boolean getIsPageReadyForMetric() {
        return true;
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: k */
    public final void mo15850k(int i10, CollectionItemView collectionItemView) {
        throw null;
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: o */
    public final void mo15473o(int i10, CollectionItemView collectionItemView) {
        Objects.toString(collectionItemView);
        if (collectionItemView instanceof C3675t) {
            Objects.toString(((C3675t) collectionItemView).f12521a.getProfileImage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00da  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e5  */
    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        String str;
        ArrayList<C23435a> arrayList;
        if (i10 == 1001 || i10 == 1007) {
            if (i11 == -1) {
                if (intent != null) {
                    str = "key_needs_family_setup";
                    if (intent.hasExtra("key_needs_family_setup")) {
                        this.f42343F0 = intent;
                    } else if (intent != null) {
                        str = "key_close_goto_url";
                        if (intent.hasExtra("key_close_goto_url")) {
                            this.f42343F0 = intent;
                        } else {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                } else if (intent != null) {
                    str = "key_close_goto_url";
                    if (intent.hasExtra("key_close_goto_url")) {
                        this.f42343F0 = intent;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (str != null) {
                    Objects.toString(m12337M().m12158E("InvoiceDialog"));
                    if (m12337M().m12158E("InvoiceDialog") != null) {
                        C9167f0 viewModelStore = getViewModelStore();
                        C9165e0.c factory = getDefaultViewModelProviderFactory();
                        AbstractC23015a defaultCreationExtras = getDefaultViewModelCreationExtras();
                        C19981l.m26525g(factory, "factory");
                        C19981l.m26525g(defaultCreationExtras, "defaultCreationExtras");
                        C23411d c23411d = new C23411d(viewModelStore, factory, defaultCreationExtras);
                        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(ActivityViewModel.class);
                        String strMo26514h = interfaceC23815dM27454k.mo26514h();
                        if (strMo26514h == null) {
                            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                        }
                        ((ActivityViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k)).pushPostInvoiceAction(str);
                    } else {
                        m15981z0(str);
                    }
                }
            }
        } else if (i10 == 4915) {
            ActivityManager activityManager = (ActivityManager) getSystemService("activity");
            activityManager.isBackgroundRestricted();
            if (!activityManager.isBackgroundRestricted()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C19422c.f62311a.getClass();
                C19422c.m25780f().m25683h(C19422c.f62292H, Long.valueOf(jCurrentTimeMillis));
            }
        } else if (i10 == 33) {
            C5033b.m7331g();
            C5033b.m7330f("BaseActivity", "Log file sucessfully sent", false);
        } else if (i10 == 1003) {
            SingleLiveEventObservable<C1573a.a> singleLiveEventObservable = StoreListener.f52555e;
            if (singleLiveEventObservable != null) {
                singleLiveEventObservable.hasActiveObservers();
            }
            Objects.toString(intent);
            SingleLiveEventObservable<Intent> singleLiveEventObservable2 = StoreListener.f52562l;
            if (singleLiveEventObservable2 != null) {
                singleLiveEventObservable2.postEvent(intent);
            }
        } else if (i10 == 112) {
            try {
                C23437c c23437c = C23437c.f78255d;
                int iM29723a = c23437c.m29724a().m29723a();
                Equalizer.Settings properties = new Equalizer(0, iM29723a).getProperties();
                synchronized (c23437c) {
                    c23437c.m29725b();
                    c23437c.f78257b.size();
                    arrayList = c23437c.f78257b;
                }
                for (C23435a c23435a : arrayList) {
                    if (c23435a.m29723a() != iM29723a) {
                        new Equalizer(0, c23435a.m29723a()).setProperties(properties);
                        c23435a.m29723a();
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

    @Override // p722k.ActivityC19609d, android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        this.f42356p0 = (BottomNavigationView) findViewById(R.id.bottom_navigation);
        m15978v0();
        this.f42351N0 = true;
        C0532k.m1028e();
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.ActivityC11278p, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public void onCreate(Bundle bundle) {
        C3484a c3484a;
        int i10 = 1;
        super.onCreate(bundle);
        C9167f0 viewModelStore = getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(LibraryViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f42355o0 = (LibraryViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        C11750a c11750a = new C11750a();
        C9134D c9134d = this.f63366a;
        c9134d.mo12769a(c11750a);
        this.f42352O0 = new InterfaceC9141K<C10512f>() { // from class: com.apple.android.music.common.activity.BaseActivity.2
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(C10512f c10512f) {
                try {
                    BaseActivity.m15957t0(BaseActivity.this).accept(c10512f);
                } catch (Throwable unused) {
                    int i11 = BaseActivity.f42337R0;
                }
            }
        };
        mo15811L0();
        C18715d.m24829d().getClass();
        C18715d.m24829d().getClass();
        if (((C20602b) InterfaceC20601a.m27159f()).mo27161b(this)) {
            c3484a = new C3484a();
            getApplicationContext().registerReceiver(c3484a, new IntentFilter("android.net.conn.RESTRICT_BACKGROUND_CHANGED"));
        } else {
            c3484a = null;
        }
        this.f42349L0 = c3484a;
        C18718g.m24837a();
        C18717f c18717f = new C18717f();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
        intentFilter.addAction("android.intent.action.MEDIA_EJECT");
        intentFilter.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
        intentFilter.addAction("android.intent.action.MEDIA_SHARED");
        intentFilter.addAction("android.intent.action.MEDIA_NOFS");
        intentFilter.addDataScheme("file");
        getApplicationContext().registerReceiver(c18717f, intentFilter);
        this.f42350M0 = c18717f;
        this.f42365y0 = new C3932d();
        this.f42362v0 = new Handler();
        this.f42357q0 = C23304e.m29607a();
        setVolumeControlStream(3);
        Intent intent = getIntent();
        if (intent.hasExtra("url")) {
            this.f42347J0.setAttributeValue(6, intent.getStringExtra("url"));
        }
        if (intent.hasExtra("content_uri")) {
            intent.getStringExtra("content_uri");
        } else if (intent.hasExtra("original_url")) {
            intent.getStringExtra("original_url");
        }
        if (!C20390b.m26863b().m26866e(this)) {
            C20390b.m26863b().m26871j(0, this, false);
        }
        mo15976W0(true);
        if (this.f42363w0) {
            try {
                C10317j c10317jM14783c = C10309b.m14779e(this).m14783c();
                c10317jM14783c.getClass();
                C20856m.m27423d("Must be called from the main thread.");
                c10317jM14783c.m14802a(this, AbstractC10316i.class);
                C10312e c10312eM14804c = C10309b.m14779e(this).m14783c().m14804c();
                this.f42364x0 = c10312eM14804c != null && c10312eM14804c.m14800c();
            } catch (Exception unused) {
                this.f42364x0 = false;
                this.f42363w0 = false;
            }
        }
        c9134d.mo12769a(new C11843f(this, AbstractC9187u.b.CREATED, this.f42344G0));
        this.f42345H0 = AbstractC19611f.f63150b;
        m15973S0();
        C7858c c7858c = C4087Y.f13770a;
        AbstractC4538e dispatcher = C6890q.f23247a;
        C19981l.m26525g(dispatcher, "dispatcher");
        C6877d c6877dM6142a = C4054H.m6142a(dispatcher);
        C11816x c11816x = new C11816x(this);
        C4594f c4594f = C4594f.f15522a;
        this.f42353P0 = C4101g.m6221c(c6877dM6142a, null, null, new C4596h(c11816x, null), 3);
        this.f42354Q0 = C4594f.m6897b(c6877dM6142a, new C1439e(this, i10));
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        this.f42342E0 = menu;
        if (mo15979w0() <= 0) {
            return super.onCreateOptionsMenu(menu);
        }
        getMenuInflater().inflate(mo15979w0(), menu);
        this.f42342E0 = menu;
        return true;
    }

    @Override // p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f42363w0) {
            C10317j c10317jM14783c = C10309b.m14779e(this).m14783c();
            c10317jM14783c.getClass();
            C20856m.m27423d("Must be called from the main thread.");
            c10317jM14783c.m14806e(this, AbstractC10316i.class);
        }
        if (this.f42349L0 != null) {
            C18715d c18715dM24829d = C18715d.m24829d();
            C3484a c3484a = this.f42349L0;
            c18715dM24829d.getClass();
            if (c3484a != null) {
                getApplicationContext().unregisterReceiver(c3484a);
            }
        }
        if (this.f42350M0 != null) {
            C18718g.m24837a();
            C18717f c18717f = this.f42350M0;
            if (c18717f != null) {
                getApplicationContext().unregisterReceiver(c18717f);
            }
        }
        HashSet<WeakReference<InterfaceC15616c>> hashSet = this.f42348K0;
        if (hashSet != null) {
            hashSet.clear();
        }
        m15973S0();
        this.f42346I0 = null;
        this.f42347J0 = null;
        this.f42366z0 = null;
    }

    @Override // p881t8.InterfaceC23302c
    public final void onDownloadEventData(C23301b c23301b, Object obj) {
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        C13335f.m16940f().m6046d(new DownloadCompleteEvent(obj));
    }

    public void onDownloadStateChanged(C23301b c23301b, EnumC23303d enumC23303d) {
        HashMap<String, String> map;
        Menu menu;
        enumC23303d.name();
        Objects.toString(this.f42341D0);
        if (this.f42341D0 != null) {
            if (c23301b == null) {
                enumC23303d.name();
                if ((enumC23303d == EnumC23303d.SERVICE_DOWNLOAD_START || enumC23303d == EnumC23303d.SERVICE_COMPLETE_ALL_UI || enumC23303d == EnumC23303d.SERVICE_COMPLETE_ALL || enumC23303d == EnumC23303d.SERVICE_CANCEL_ALL) && (menu = this.f42342E0) != null) {
                    onPrepareOptionsMenu(menu);
                }
            }
            if (enumC23303d == EnumC23303d.SERVER_ERROR_3770) {
                if (c23301b != null) {
                    map = new HashMap<>();
                    map.put("adamId", c23301b.getId());
                } else {
                    map = null;
                }
                C15504K0 c15504k0 = new C15504K0("korAgeVerificationUrl");
                c15504k0.f52523c = mo15980x0();
                c15504k0.f52522b = "";
                c15504k0.f52524d = map;
                mo15651q0(c15504k0);
            }
        }
        if (enumC23303d == EnumC23303d.SERVICE_COMPLETE_ALL_UI || enumC23303d == EnumC23303d.SERVICE_COMPLETE_ALL || enumC23303d == EnumC23303d.SERVICE_CANCEL_ALL) {
            C19383J.f62054a.getClass();
            C19383J.m25691g().m25683h(C19383J.f62063j, Boolean.FALSE);
        }
    }

    public void onEventMainThread(RecentlyPlayedUpdateEvent recentlyPlayedUpdateEvent) {
    }

    @Override // p609e.ActivityC18198i, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent.getBooleanExtra("upNavigation", false)) {
            m15645j0(intent);
        } else {
            m15646k0(intent);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (m15639d0()) {
            return super.onOptionsItemSelected(menuItem);
        }
        int itemId = menuItem.getItemId();
        if (itemId == R.id.settings) {
            C3671p.m5684a(this, R.id.action_settings);
        } else if (itemId == R.id.debug_settings) {
            C3671p.m5684a(this, R.id.action_internal_debug_settings);
        } else if (itemId == R.id.active_downloads_menu_item) {
            Bundle bundle = new Bundle();
            DialogHostFragmentKt.m15259b(bundle);
            C3671p.m5685b(this, R.id.downloading_fragment, bundle);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onPause() {
        super.onPause();
        if (C20390b.m26863b().m26866e(this)) {
            try {
                C20390b.m26863b().m26873l(this);
            } catch (Exception unused) {
            }
        }
        C18716e c18716e = C18715d.m24829d().f60267a;
        if (c18716e != null) {
            try {
                if (c18716e.f60276a) {
                    getApplicationContext().unregisterReceiver(c18716e);
                    c18716e.f60276a = false;
                }
            } catch (Exception unused2) {
            }
        }
    }

    @Override // android.app.Activity
    public final boolean onPrepareOptionsMenu(Menu menu) {
        boolean zOnPrepareOptionsMenu = super.onPrepareOptionsMenu(menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.app_bar_profile);
        this.f42339B0 = menuItemFindItem;
        if (menuItemFindItem != null) {
            if (C15557f1.m19406j(this) && C19403T0.m25716d()) {
                if (this.f42338A0 == null) {
                    LayoutInflater layoutInflater = getLayoutInflater();
                    int i10 = AbstractC21953Ef.f71595b0;
                    AbstractC21953Ef abstractC21953Ef = (AbstractC21953Ef) ViewDataBinding.m11680w(layoutInflater, R.layout.user_profile_badge, null, false, C8878g.f31039b);
                    this.f42338A0 = abstractC21953Ef;
                    abstractC21953Ef.mo11688j0(95, new C11931r(this, null));
                }
                this.f42339B0.setActionView(this.f42338A0.f31017d);
                UserProfile userProfileM10235c = C7754c.m10235c();
                C3675t c3675t = new C3675t();
                this.f42340C0 = c3675t;
                c3675t.f12521a = userProfileM10235c;
                C19403T0 c19403t0 = C19403T0.f62133a;
                int iIntValue = ((Number) C19403T0.m25717e().m25679d(C19403T0.f62141i, 0)).intValue();
                this.f42340C0.setCaption(iIntValue != 0 ? Integer.toString(iIntValue) : null);
                if (this.f42338A0 != null) {
                    this.f42340C0.getCaption();
                    this.f42338A0.mo28599o0(this.f42340C0);
                    this.f42338A0.notifyChange();
                    C19403T0.m25726n(false);
                }
            } else if (this.f42339B0.isVisible()) {
                this.f42339B0.setVisible(false);
            }
        }
        MenuItem menuItemFindItem2 = menu.findItem(R.id.active_downloads_menu_item);
        this.f42341D0 = menuItemFindItem2;
        Objects.toString(menuItemFindItem2);
        if (menuItemFindItem2 != null) {
            C24315d c24315dM30523a = C24315d.m30523a(this, R.drawable.ic_active_download);
            menuItemFindItem2.setIcon(c24315dM30523a);
            boolean zM16316l = C12357a.m16316l();
            if (menuItemFindItem2.isVisible() && !zM16316l) {
                if (c24315dM30523a.isRunning()) {
                    c24315dM30523a.stop();
                }
                menuItemFindItem2.setVisible(false);
                return zOnPrepareOptionsMenu;
            }
            if (zM16316l) {
                if (!menuItemFindItem2.isVisible()) {
                    menuItemFindItem2.setVisible(true);
                }
                c24315dM30523a.isRunning();
                if (!c24315dM30523a.isRunning()) {
                    this.f42362v0.postDelayed(new RunnableC11805m(this, c24315dM30523a), 500L);
                }
            }
        }
        return zOnPrepareOptionsMenu;
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        if (AbstractC19611f.f63150b != this.f42345H0) {
            recreate();
        }
    }

    @Override // androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onResume() {
        int i10 = 0;
        super.onResume();
        if (!C20390b.m26863b().m26866e(this)) {
            C20390b.m26863b().m26871j(0, this, false);
        }
        C12357a.m16321q(this);
        C18716e c18716e = C18715d.m24829d().f60267a;
        c18716e.f60276a = true;
        getApplicationContext().registerReceiver(c18716e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        C15497H.m19338b("BaseActivity", new RunnableC11802j(this, i10));
    }

    @Override // p582ce.InterfaceC10318k
    public final void onSessionEnded(AbstractC10316i abstractC10316i, int i10) {
        this.f42364x0 = false;
    }

    @Override // p582ce.InterfaceC10318k
    public final void onSessionEnding(AbstractC10316i abstractC10316i) {
        this.f42364x0 = false;
    }

    @Override // p582ce.InterfaceC10318k
    public final void onSessionResumeFailed(AbstractC10316i abstractC10316i, int i10) {
        this.f42364x0 = false;
    }

    @Override // p582ce.InterfaceC10318k
    public final void onSessionResumed(AbstractC10316i abstractC10316i, boolean z10) {
        this.f42364x0 = true;
    }

    @Override // p582ce.InterfaceC10318k
    public final void onSessionResuming(AbstractC10316i abstractC10316i, String str) {
        this.f42364x0 = true;
    }

    @Override // p582ce.InterfaceC10318k
    public final void onSessionStartFailed(AbstractC10316i abstractC10316i, int i10) {
        this.f42364x0 = false;
    }

    @Override // p582ce.InterfaceC10318k
    public final void onSessionStarted(AbstractC10316i abstractC10316i, String str) {
        this.f42364x0 = true;
    }

    @Override // p582ce.InterfaceC10318k
    public final void onSessionStarting(AbstractC10316i abstractC10316i) {
        this.f42364x0 = true;
    }

    @Override // p582ce.InterfaceC10318k
    public final void onSessionSuspended(AbstractC10316i abstractC10316i, int i10) {
        this.f42364x0 = false;
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onStart() {
        super.onStart();
        invalidateOptionsMenu();
        ViewGroup viewGroup = this.f42361u0;
        if (viewGroup != null && viewGroup.getTag().equals("NETWORK_ERROR_TAG")) {
            mo15964I0();
        }
        this.f42365y0 = new C3932d();
        EnumC13331b.INSTANCE.m16928T(this);
        if (this.f42363w0) {
            mo15976W0(false);
        }
        mo15810E0();
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onStop() {
        MenuItem menuItem;
        super.onStop();
        C12357a.m16325u(this);
        if (getF50353g0()) {
            EnumC13331b.m16895B(this, this.f42365y0);
        }
        Handler handler = this.f42362v0;
        if (handler != null) {
            handler.removeCallbacks(null);
        }
        if (this.f42342E0 == null || (menuItem = this.f42341D0) == null || !menuItem.isVisible()) {
            return;
        }
        ((C24315d) this.f42341D0.getIcon()).stop();
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: q0 */
    public final void mo15651q0(C15504K0 c15504k0) {
        C0661I c0661i = new C0661I(this, 3, c15504k0);
        C0767v.m1394e().m26792d().awaitBagConfigWithTimeout(C0911a.m1575g(this), new C9907a(c0661i, this), new C11270h(c0661i, this));
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: r */
    public final boolean mo15851r() {
        return false;
    }

    @Override // p881t8.InterfaceC23302c
    public final boolean shouldReceiveDownloadProgress() {
        return false;
    }

    @Override // com.apple.android.music.common.InterfaceC11560P0
    public boolean useWidescreenLayout() {
        return C15557f1.m19406j(this);
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: v */
    public final boolean mo15852v() {
        return false;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m15978v0() {
        boolean z10 = this instanceof MainContentActivity;
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_actionbar);
        this.f42358r0 = toolbar;
        if (toolbar == null) {
            this.f42358r0 = (Toolbar) findViewById(R.id.main_toolbar);
        }
        this.f42359s0 = findViewById(R.id.toolbar_divider);
        this.f42360t0 = findViewById(R.id.app_bar_layout);
        Toolbar toolbar2 = this.f42358r0;
        if (toolbar2 == null) {
            return;
        }
        Toolbar toolbar3 = this.f42358r0;
        LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = (LayoutInflaterFactory2C19613h) m26101O();
        Object obj = layoutInflaterFactory2C19613h.f63198k;
        if (obj instanceof Activity) {
            layoutInflaterFactory2C19613h.m26133G();
            AbstractC19606a abstractC19606a = layoutInflaterFactory2C19613h.f63178L;
            if (abstractC19606a instanceof C19630y) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            layoutInflaterFactory2C19613h.f63179M = null;
            if (abstractC19606a != null) {
                abstractC19606a.mo26078h();
            }
            layoutInflaterFactory2C19613h.f63178L = null;
            if (toolbar3 != null) {
                C19627v c19627v = new C19627v(toolbar3, obj != null ? ((Activity) obj).getTitle() : layoutInflaterFactory2C19613h.f63180Q, layoutInflaterFactory2C19613h.f63215y);
                layoutInflaterFactory2C19613h.f63178L = c19627v;
                layoutInflaterFactory2C19613h.f63215y.f63224b = c19627v.f63275c;
                toolbar3.setBackInvokedCallbackEnabled(true);
            } else {
                layoutInflaterFactory2C19613h.f63215y.f63224b = null;
            }
            layoutInflaterFactory2C19613h.mo26111h();
        }
        AbstractC19606a abstractC19606aM26102P = m26102P();
        if (abstractC19606aM26102P != null) {
            boolean z11 = !z10;
            abstractC19606aM26102P.mo26090t(z11);
            abstractC19606aM26102P.mo26083m(z11);
            abstractC19606aM26102P.mo26084n(z11);
            abstractC19606aM26102P.mo26085o(false);
            C15557f1.m19400d(this);
        }
    }

    /* JADX INFO: renamed from: w0 */
    public int mo15979w0() {
        return R.menu.app_bar;
    }

    /* JADX INFO: renamed from: x0 */
    public String mo15980x0() {
        return "";
    }

    /* JADX INFO: renamed from: y0 */
    public View mo15807y0() {
        return findViewById(R.id.coordinator_layout);
    }

    /* JADX INFO: renamed from: z0 */
    public final void m15981z0(String str) {
        Object objM11033a;
        SubscriptionStatusFamily subscriptionStatusFamily;
        if (str == null) {
            return;
        }
        if (str.equals("key_close_goto_url")) {
            Uri uri = Uri.parse(this.f42343F0.getStringExtra("key_close_goto_url"));
            if (this.f42343F0.getBooleanExtra("key_close_goto_url_internal", true)) {
                C3674s.a aVarM19391a = C15548c1.m19391a(this, uri, false);
                if (!C3674s.m5701a(this, aVarM19391a)) {
                    m15653s0(aVarM19391a.f12520b, 0);
                }
            } else {
                Intent intent = new Intent("android.intent.action.VIEW", uri);
                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent);
                }
            }
            this.f42343F0 = null;
            return;
        }
        if (str.equals("key_needs_family_setup")) {
            C19418a1.f62237a.getClass();
            String str2 = (String) C19418a1.m25769j().m25679d(C19418a1.f62256t, "");
            if (str2.length() == 0) {
                subscriptionStatusFamily = null;
            } else {
                try {
                    objM11033a = (SubscriptionStatusFamily) new Gson().fromJson(str2, SubscriptionStatusFamily.class);
                } catch (Throwable th2) {
                    objM11033a = C8541r.m11033a(th2);
                }
                if (objM11033a instanceof C8540q.a) {
                    objM11033a = null;
                }
                subscriptionStatusFamily = (SubscriptionStatusFamily) objM11033a;
            }
            if (subscriptionStatusFamily != null) {
                C19418a1.f62237a.getClass();
                if (((Boolean) C19418a1.m25769j().m25679d(C19418a1.f62260x, Boolean.FALSE)).booleanValue()) {
                    if (subscriptionStatusFamily.getHasFamily()) {
                        C3671p.m5685b(this, R.id.family_info_fragment, null);
                    } else {
                        C3671p.m5685b(this, R.id.family_setup_fragment, null);
                    }
                }
            }
        }
    }

    public void onEventMainThread(ExternalSDCardUnmountedEvent externalSDCardUnmountedEvent) {
        if (externalSDCardUnmountedEvent.f44259a) {
            String string = getString(R.string.external_sd_card_unmounted_message);
            C11378b.c cVar = new C11378b.c();
            cVar.f41406a = getString(R.string.external_sd_card_unmounted_title);
            cVar.f41407b = string;
            mo15647l0(cVar);
        }
    }

    public void onEventMainThread(ShowAgeGateRatingDialog showAgeGateRatingDialog) {
        C15564i.m19414C(this, showAgeGateRatingDialog.f51376a, showAgeGateRatingDialog.f51377b);
    }

    public void onEventMainThread(FuseEvictionAlertCustomMessageEvent fuseEvictionAlertCustomMessageEvent) {
        Payload payload = fuseEvictionAlertCustomMessageEvent.f44293a;
        if (payload == null) {
            m15968N0();
            return;
        }
        String title = payload.getTitle();
        String text = payload.getText();
        C11378b.e eVar = C11378b.e.HORIZONTAL;
        ArrayList<C11378b.d> arrayList = new ArrayList<>();
        if (payload.getButtons() != null) {
            for (Button button : payload.getButtons()) {
                arrayList.add(new C11378b.d(button.getTitle(), new ViewOnClickListenerC11814v(this, button, button.getClientActionDeepLink())));
            }
        }
        C11378b.c cVar = new C11378b.c();
        cVar.f41406a = title;
        cVar.f41407b = text;
        cVar.f41408c = arrayList;
        cVar.f41409d = true;
        if (eVar != null) {
            cVar.f41411f = eVar;
        }
        mo15647l0(cVar);
    }

    /* JADX INFO: renamed from: E0 */
    public void mo15810E0() {
    }

    /* JADX INFO: renamed from: I0 */
    public void mo15964I0() {
    }

    /* JADX INFO: renamed from: D0 */
    public void mo15809D0(C10512f c10512f) {
    }

    /* JADX INFO: renamed from: U0 */
    public void mo15812U0(boolean z10) {
    }

    @Override // p881t8.InterfaceC23302c
    public final void onDownloadProgressChanged(float f10) {
    }

    public void onEventMainThread(OpenAppInternalUriEvent openAppInternalUriEvent) {
        openAppInternalUriEvent.f41221a.toString();
        C3674s.a aVarM19391a = C15548c1.m19391a(this, openAppInternalUriEvent.f41221a, true);
        if (C3674s.m5701a(this, aVarM19391a)) {
            return;
        }
        m15653s0(aVarM19391a.f12520b, 0);
    }

    public void onEventMainThread(ShowStorePageEvent showStorePageEvent) {
        boolean zEquals = "banner".equals(showStorePageEvent.f41223b);
        String str = showStorePageEvent.f41222a;
        if (zEquals && "welcome-carrier".equals(str)) {
            C0767v.m1394e();
            C4599a c4599aM26790c = C20307b.m26790c();
            c4599aM26790c.f15550b = new C11800h(this, 0);
            c4599aM26790c.f15551c = new C11801i();
            c4599aM26790c.m6899b();
            return;
        }
        C15504K0 c15504k0 = new C15504K0(str);
        c15504k0.f52522b = showStorePageEvent.f41223b;
        c15504k0.f52524d = showStorePageEvent.f41224c;
        c15504k0.f52523c = mo15980x0();
        mo15651q0(c15504k0);
    }

    public void onEventMainThread(MediaTransferStatusEvent mediaTransferStatusEvent) {
        boolean z10 = mediaTransferStatusEvent.f50490a;
        MediaTransferStatusEvent.EnumC14773a enumC14773a = mediaTransferStatusEvent.f50491b;
        if (z10) {
            if (enumC14773a == MediaTransferStatusEvent.EnumC14773a.SUCCESS) {
                C20390b.m26863b().m26867f(new SnackBarEvent(enumC14773a.m18960a()));
                return;
            }
            return;
        }
        String string = getString(enumC14773a.m18961e());
        String string2 = getString(enumC14773a.m18960a());
        ArrayList<C11378b.d> arrayList = new ArrayList<>(1);
        C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(getString(R.string.ok), null));
        cVarM3638d.f41406a = string;
        cVarM3638d.f41407b = string2;
        cVarM3638d.f41408c = arrayList;
        mo15647l0(cVarM3638d);
    }

    public void onEventMainThread(SnackBarEvent snackBarEvent) {
        Snackbar.C17660a c17660a;
        WeakReference<View.OnClickListener> weakReference = snackBarEvent.f44303f;
        View.OnClickListener onClickListener = weakReference != null ? weakReference.get() : null;
        String str = snackBarEvent.f44299b;
        int i10 = snackBarEvent.f44298a;
        C7422d.c cVar = snackBarEvent.f44301d;
        if (onClickListener == null && cVar == null) {
            if (i10 != 0) {
                View viewMo15807y0 = mo15807y0();
                Context context = C7422d.f25127a;
                if (viewMo15807y0 != null) {
                    C7422d.m9864c(viewMo15807y0, viewMo15807y0.getResources().getText(i10), -1).m22495l();
                    return;
                }
                return;
            }
            View viewMo15807y1 = mo15807y0();
            if (viewMo15807y1 != null) {
                C7422d.m9864c(viewMo15807y1, str, -1).m22495l();
                return;
            } else {
                Context context2 = C7422d.f25127a;
                return;
            }
        }
        if (cVar != null) {
            if (str != null) {
                View viewMo15807y2 = mo15807y0();
                WeakReference<Snackbar.C17660a> weakReference2 = snackBarEvent.f44304g;
                C7422d.m9868g(viewMo15807y2, str, cVar, weakReference2 != null ? weakReference2.get() : null, -1);
                return;
            }
            View viewMo15807y3 = mo15807y0();
            WeakReference<Snackbar.C17660a> weakReference3 = snackBarEvent.f44304g;
            c17660a = weakReference3 != null ? weakReference3.get() : null;
            int iM9863b = C7422d.m9863b(cVar, snackBarEvent.f44302e);
            C7422d.m9868g(viewMo15807y3, C7422d.f25127a.getString(iM9863b), cVar, c17660a, -1);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15193a().getResources().getResourceEntryName(iM9863b);
            return;
        }
        View viewMo15807y4 = mo15807y0();
        WeakReference<View.OnClickListener> weakReference4 = snackBarEvent.f44303f;
        View.OnClickListener onClickListener2 = weakReference4 != null ? weakReference4.get() : null;
        WeakReference<Snackbar.C17660a> weakReference5 = snackBarEvent.f44304g;
        c17660a = weakReference5 != null ? weakReference5.get() : null;
        Context context3 = C7422d.f25127a;
        if (viewMo15807y4 != null) {
            Snackbar snackbarM9864c = C7422d.m9864c(viewMo15807y4, viewMo15807y4.getResources().getText(i10), 0);
            if (c17660a != null) {
                snackbarM9864c.m22480a(c17660a);
            }
            snackbarM9864c.m22494k(snackBarEvent.f44300c, onClickListener2);
            C15493F c15493f = C15493F.f52463a;
            ((SnackbarContentLayout) snackbarM9864c.f56504i.getChildAt(0)).getActionView().setTextColor(C10595U.m15213a().getColor(R.color.color_primary));
            snackbarM9864c.m22495l();
        }
    }

    public void onEventMainThread(ShowDownloadExplicitDialog showDownloadExplicitDialog) {
        C15564i c15564i = C15564i.f52666a;
        C15564i.b bVar = C15564i.b.DOWNLOAD;
        c15564i.getClass();
        C15564i.m19415D(this, bVar);
    }

    public void onEventMainThread(DownloadConstraintError downloadConstraintError) {
        downloadConstraintError.getClass();
        C3651d c3651dM2314k = C1369o.m2314k(null, 1, false, null);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return;
        }
        this.f42344G0.mo316c(((C10503a) mediaLibraryM15114d0).mo15063C(c3651dM2314k, null).m32294i(C25431a.m31570a()).m32295j(new C2499g(this, 5), new C11497D0().m15767a()));
    }

    public void onEventMainThread(ShowDownloadShowsMoviesRatingDialog showDownloadShowsMoviesRatingDialog) {
        C15564i c15564i = C15564i.f52666a;
        C15564i.f52666a.getClass();
        C15564i.m19416E(this, true);
    }

    public void onEventMainThread(ShowSongRevokedDialogEvent showSongRevokedDialogEvent) {
        C11378b.c cVar = new C11378b.c();
        cVar.f41406a = null;
        cVar.f41407b = getString(R.string.store_error_unavailable_content);
        mo15647l0(cVar);
    }

    public void onEventMainThread(DownloadServiceProgressAvailableEvent downloadServiceProgressAvailableEvent) {
        InterfaceC0870b<InterfaceC23302c, Boolean> interfaceC0870bM16328a = downloadServiceProgressAvailableEvent.m16328a();
        if (interfaceC0870bM16328a != null) {
            try {
                Boolean bool = Boolean.TRUE;
                interfaceC0870bM16328a.mo1534a(bool, this);
                interfaceC0870bM16328a.mo1534a(bool, this.f42357q0);
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
    }

    public void onEventMainThread(OutOfStorageEvent outOfStorageEvent) {
        String string;
        if (C19383J.m25686a().equals(getResources().getStringArray(R.array.download_locations_values)[1])) {
            string = getString(R.string.download_out_of_storage_message_sd_card);
        } else {
            string = getString(R.string.download_out_of_storage_message_device);
        }
        C11378b.c cVar = new C11378b.c();
        cVar.f41406a = getString(R.string.download_out_of_storage_title);
        cVar.f41407b = string;
        mo15647l0(cVar);
    }

    public void onEventMainThread(ConnectedToCellularEvent connectedToCellularEvent) {
        ViewGroup viewGroup = this.f42361u0;
        if (viewGroup == null || !viewGroup.getTag().equals("NETWORK_ERROR_TAG")) {
            return;
        }
        mo15964I0();
    }

    public void onEventMainThread(ConnectedToWifiEvent connectedToWifiEvent) {
        ViewGroup viewGroup = this.f42361u0;
        if (viewGroup == null || !viewGroup.getTag().equals("NETWORK_ERROR_TAG")) {
            return;
        }
        mo15964I0();
    }

    public void onEventMainThread(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        this.f42357q0.m29610d(removeFromLibrarySuccessMLEvent.f3293a);
    }

    public void onEventMainThread(RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent) {
        this.f42357q0.m29610d(removeOfflineAvailableSuccessMLEvent.f3293a);
    }

    public void onEventMainThread(BookKeeperUpdateEvent bookKeeperUpdateEvent) {
        m15960B0(64, bookKeeperUpdateEvent);
    }

    public void onEventMainThread(FuseCancelSubscriptionEvent fuseCancelSubscriptionEvent) {
        C11378b.e eVar = C11378b.e.HORIZONTAL;
        String string = getString(R.string.subscription_canceled_title);
        String string2 = getString(R.string.subscription_canceled_body);
        ArrayList<C11378b.d> arrayList = new ArrayList<>(1);
        arrayList.add(new C11378b.d(getString(R.string.OK), null));
        C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(getString(R.string.learn_more), new ViewOnClickListenerC11752c()));
        cVarM3638d.f41406a = string;
        cVarM3638d.f41407b = string2;
        cVarM3638d.f41408c = arrayList;
        cVarM3638d.f41409d = true;
        if (eVar != null) {
            cVarM3638d.f41411f = eVar;
        }
        mo15647l0(cVarM3638d);
    }

    public void onEventMainThread(FusePUEvent fusePUEvent) {
        Objects.toString(fusePUEvent);
        PUPayload pUPayload = fusePUEvent.f44294a;
        C19418a1 c19418a1 = C19418a1.f62237a;
        c19418a1.getClass();
        String str = (String) C19418a1.m25769j().m25679d(C19418a1.f62249m, "");
        toString();
        Objects.toString(pUPayload);
        if (pUPayload != null) {
            C4777a.f15977a.getClass();
            if (!C4777a.m7054h() || str == null) {
                return;
            }
            int i10 = Calendar.getInstance().get(6) + (Calendar.getInstance().get(1) * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
            c19418a1.getClass();
            boolean zBooleanValue = ((Boolean) C19418a1.m25769j().m25679d(C19418a1.f62248l, Boolean.FALSE)).booleanValue();
            C19374E0 c19374e0M25769j = C19418a1.m25769j();
            AbstractC4310e.a<Integer> aVar = C19418a1.f62250n;
            if (i10 > ((Number) c19374e0M25769j.m25679d(aVar, 0)).intValue() || zBooleanValue) {
                C19418a1.m25769j().m25683h(aVar, Integer.valueOf(i10));
                toString();
                pUPayload.getPriceChangeSkuId();
                Bundle bundle = new Bundle();
                bundle.putString("sku_id", pUPayload.getPriceChangeSkuId());
                C3671p.m5685b(this, R.id.price_change_dialog_fragment, bundle);
            }
        }
    }

    public void onEventMainThread(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent) {
        addToLibrarySuccessMLEvent.getClass();
        C20596e.m27140b().getClass();
    }

    public void onEventMainThread(FuseEvictionAlertEvent fuseEvictionAlertEvent) {
        m15968N0();
    }
}
