package com.apple.android.music.common;

import O.g1;
import O4.C1808s;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.MutableLiveData;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.navigation.fragment.NavHostFragment;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC3326v;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.C3442h;
import com.apple.android.music.common.activity.C3443i;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.activity.ViewOnClickListenerC3448n;
import com.apple.android.music.common.activity.ViewOnClickListenerC3449o;
import com.apple.android.music.common.fragment.C3464a;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.DialogFrameLayout;
import com.apple.android.music.download.controller.DownloadService;
import com.apple.android.music.library.fragments.LibraryActivityFragment;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.navigation.NavigationIntentFragmentRequestCode;
import com.apple.android.music.playback.controller.SimpleMediaPlayerController;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.utils.f1;
import com.apple.android.music.utils.i1;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import p020ai.InterfaceC2824d;
import p202ja.C5107c;
import p338q8.AbstractC6220yf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC2824d
public final class MainContentActivity extends PlayerActivity implements M9.m, M9.r, E, B8.b {

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final Integer[] f40549v1 = {Integer.valueOf(R.id.action_listen_now_deprecated), Integer.valueOf(R.id.action_browse_deprecated), Integer.valueOf(R.id.action_multiply_radio_deprecated), Integer.valueOf(R.id.action_library_deprecated), Integer.valueOf(R.id.search_fragment_deprecated)};

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public static final String f40550w1 = MainContentActivity.class.getName().concat(".BUNDLE_IS_ACTION_MODE");

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public p338q8.V f40551q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public M9.h f40552r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public final ArrayList f40553s1 = new ArrayList();

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40554t1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public p289o.b f40555u1;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.B {
        public a() {
        }

        @androidx.lifecycle.L(AbstractC2922u.a.ON_CREATE)
        public final void activateMediaPlayerPool() {
            Y7.e.f26802a.getClass();
            Y7.e.f26804c = true;
        }

        @androidx.lifecycle.L(AbstractC2922u.a.ON_DESTROY)
        public final void removeSelf() {
            Integer[] numArr = MainContentActivity.f40549v1;
            MainContentActivity.this.f61764a.d(this);
            Y7.e.f26802a.getClass();
            Y7.e.f26804c = false;
            while (true) {
                SimpleMediaPlayerController simpleMediaPlayerControllerA = Y7.e.f26803b.a();
                if (simpleMediaPlayerControllerA == null) {
                    return;
                } else {
                    simpleMediaPlayerControllerA.release();
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            return MainContentActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return MainContentActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return MainContentActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            return MainContentActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return MainContentActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return MainContentActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            return MainContentActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return MainContentActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public j() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return MainContentActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    public MainContentActivity() {
        e eVar = new e();
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f40554t1 = new androidx.lifecycle.d0(h3.b(NavTabsViewModel.class), new f(), eVar, new g());
        new androidx.lifecycle.d0(h3.b(FamilyViewModel.class), new i(), new h(), new j());
    }

    @Override // com.apple.android.music.common.E
    public final String B() {
        androidx.lifecycle.C cJ1 = j1();
        E e10 = cJ1 instanceof E ? (E) cJ1 : null;
        if (e10 != null) {
            return e10.B();
        }
        return null;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final void C0() {
        super.C0();
        M9.o.b().getClass();
        M9.o.d(this, R.id.action_new_playlist);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final void D0(com.apple.android.medialibrary.playlist.events.f fVar) {
        BaseActivityFragment baseActivityFragmentJ1 = j1();
        if (baseActivityFragmentJ1 == null || baseActivityFragmentJ1.isDetached()) {
            return;
        }
        androidx.lifecycle.f0 store = baseActivityFragmentJ1.getViewModelStore();
        androidx.lifecycle.e0.c factory = baseActivityFragmentJ1.getDefaultViewModelProviderFactory();
        p374s3.a defaultViewModelCreationExtras = baseActivityFragmentJ1.getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(factory, "factory");
        p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        p445vi.d dVarK = p287ni.a.k(BaseActivityFragmentViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ((com.apple.android.music.viewmodel.c) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK)).notifyEvent(58, fVar);
    }

    @Override // B8.b
    public final void E(B8.a error) {
        String string;
        String string2;
        kotlin.jvm.internal.l.g(error, "error");
        B8.a.EnumC0014a enumC0014a = error.f965a;
        Objects.toString(enumC0014a);
        com.apple.android.music.download.controller.a.f43025a.getClass();
        int i10 = f1.f51264a;
        p080dc.c.d("DH_1", "DF:Finish:" + (new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.z").format(new Date(System.currentTimeMillis())) + ": " + ("DownloadError:" + enumC0014a)), false);
        int i11 = com.apple.android.music.download.controller.a.b.f43036a[enumC0014a.ordinal()];
        C3368b.c cVar = null;
        if (i11 == 1) {
            string = kotlin.jvm.internal.l.c(p202ja.J.a(), getResources().getStringArray(R.array.download_locations_values)[1]) ? getResources().getString(R.string.download_error_dialog_title_sd_card_no_storage_space) : getResources().getString(R.string.download_error_dialog_title_no_storage_space);
            string2 = getResources().getString(R.string.download_error_dialog_message_no_storage_space);
        } else if (i11 == 2) {
            string = getResources().getString(R.string.download_error_dialog_title_reached_max_slots);
            string2 = getResources().getString(R.string.download_error_dialog_message_reached_mac_slots);
        } else if (i11 == 3) {
            string = getResources().getString(R.string.download_error_dialog_title_items_no_available);
            string2 = getResources().getString(R.string.download_error_dialog_message_items_no_available);
        } else if (i11 == 4) {
            string = getResources().getString(R.string.download_error_dialog_title_heavy_item);
            string2 = getResources().getString(R.string.download_error_dialog_message_heavy_item);
        } else if (i11 != 5) {
            string = null;
            string2 = null;
        } else {
            string = getResources().getString(R.string.explicit_dialog_title_first_launch);
            string2 = getResources().getString(R.string.show_download_explicit_container_with_content_restriction_action_with_pin);
        }
        if (string != null) {
            cVar = new C3368b.c();
            cVar.f40223a = string;
            cVar.f40224b = string2;
        }
        if (cVar != null) {
            l0(cVar);
        }
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity
    public final void E0() {
        int i10;
        String[] strArr;
        int i11 = 1;
        super.E0();
        p338q8.V v9 = this.f40551q1;
        if (v9 != null) {
            CollapsingToolbarLayout collapsingToolbarLayout = v9.f71286X.f74003c0;
            A6.m mVar = new A6.m();
            WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
            x2.E.d.m(collapsingToolbarLayout, mVar);
            String[] strArr2 = {EnumC3570z.HOME.p(), EnumC3570z.NEW.p(), EnumC3570z.RADIO.p(), EnumC3570z.LIBRARY.p(), EnumC3570z.SEARCH.p()};
            boolean z10 = getResources().getBoolean(R.bool.skip_letter_spacing_nav_tabs);
            int i12 = 0;
            while (i12 < 5) {
                String str = strArr2[i12];
                ArrayList<View> arrayList = new ArrayList<>();
                View viewFindViewById = findViewById(R.id.bottom_navigation_root_stacked);
                if (viewFindViewById == null) {
                    viewFindViewById = findViewById(R.id.bottom_navigation_root_flat);
                }
                viewFindViewById.findViewsWithText(arrayList, str, i11);
                Iterator<View> it = arrayList.iterator();
                kotlin.jvm.internal.l.f(it, "iterator(...)");
                while (true) {
                    if (!it.hasNext()) {
                        i10 = i11;
                        strArr = strArr2;
                        break;
                    }
                    View next = it.next();
                    kotlin.jvm.internal.l.f(next, "next(...)");
                    View view = next;
                    if (view instanceof TextView) {
                        TextView textView = (TextView) view;
                        i10 = i11;
                        strArr = strArr2;
                        boolean z11 = !z10;
                        i1.q(textView, null, new p140g8.a(O1.q.p(4294967296L, f1.c(textView.getTextSize(), textView.getContext())), R.font.medium, 28, 0L), z11, 2);
                        int id2 = textView.getId();
                        int i13 = R.id.navigation_bar_item_small_label_view;
                        if (R.id.navigation_bar_item_small_label_view == id2) {
                            i13 = R.id.navigation_bar_item_large_label_view;
                        }
                        ViewParent parent = textView.getParent();
                        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                        View viewFindViewById2 = viewGroup != null ? viewGroup.findViewById(i13) : null;
                        if (!(viewFindViewById2 instanceof TextView)) {
                            break;
                        }
                        TextView textView2 = (TextView) viewFindViewById2;
                        i1.q(textView2, null, new p140g8.a(O1.q.p(4294967296L, f1.c(textView2.getTextSize(), textView2.getContext())), R.font.medium, 28, 0L), z11, 2);
                        break;
                    }
                }
                i12 += i10;
                i11 = i10;
                strArr2 = strArr;
            }
        }
    }

    @Override // com.apple.android.music.common.E
    public final long G() {
        androidx.lifecycle.C cJ1 = j1();
        E e10 = cJ1 instanceof E ? (E) cJ1 : null;
        if (e10 != null) {
            return e10.G();
        }
        return 0L;
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity
    public final void L0() {
        super.L0();
        this.f41154I0.observeAttribute(32, new BasePropertiesChangeViewModelObserver<J9.a>() { // from class: com.apple.android.music.common.MainContentActivity$setUpViewModel$1
            {
                super(this.this$0);
            }

            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(J9.a session) {
                MainContentActivity mainContentActivity = this.this$0;
                Integer[] numArr = MainContentActivity.f40549v1;
                mainContentActivity.getClass();
                if (session == null || session.sessionLiveData() == null) {
                    return;
                }
                session.sessionLiveData().observe(mainContentActivity, mainContentActivity.f41160O0);
            }
        });
        this.f41154I0.observeAttribute(24, new BasePropertiesChangeViewModelObserver<String>() { // from class: com.apple.android.music.common.MainContentActivity$setUpViewModel$2
            {
                super(this.this$0);
            }

            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(String actionModeTitle) {
                p289o.b bVar = this.this$0.f40555u1;
                if (bVar != null) {
                    bVar.o(actionModeTitle);
                }
            }
        });
        this.f41154I0.observeAttribute(29, new BasePropertiesChangeViewModelObserver<p225kc.a>() { // from class: com.apple.android.music.common.MainContentActivity$setUpViewModel$3
            {
                super(this.this$0);
            }

            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(p225kc.a payload) {
                final MainContentActivity mainContentActivity;
                p338q8.V v9;
                if (payload == null || (v9 = (mainContentActivity = this.this$0).f40551q1) == null) {
                    return;
                }
                AbstractC6220yf abstractC6220yf = v9.f71286X;
                AutosizeTextView headerPageTitle = abstractC6220yf.f74007g0;
                kotlin.jvm.internal.l.f(headerPageTitle, "headerPageTitle");
                AutosizeTextView headerPageSubtitle = abstractC6220yf.f74005e0;
                kotlin.jvm.internal.l.f(headerPageSubtitle, "headerPageSubtitle");
                SwitchCompat headerPageSwitch = abstractC6220yf.f74006f0;
                kotlin.jvm.internal.l.f(headerPageSwitch, "headerPageSwitch");
                headerPageTitle.setText(payload.f62810a);
                headerPageTitle.setVisibility(0);
                headerPageTitle.setTextColor(mainContentActivity.getColor(R.color.label_color));
                if (f1.j(mainContentActivity)) {
                    headerPageSubtitle.setText(payload.f62811b);
                    headerPageSubtitle.setVisibility(payload.f62812c ? 0 : 8);
                    headerPageSubtitle.setTextColor(payload.f62813d);
                    headerPageSwitch.setVisibility(payload.f62814e ? 0 : 8);
                    headerPageSwitch.setChecked(payload.f62815f);
                    mainContentActivity.k1(payload.f62815f);
                }
                RelativeLayout headerPageLayout = abstractC6220yf.f74004d0;
                kotlin.jvm.internal.l.f(headerPageLayout, "headerPageLayout");
                ViewGroup.LayoutParams layoutParams = headerPageLayout.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = payload.f62816g;
                headerPageLayout.setLayoutParams(marginLayoutParams);
                headerPageSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.apple.android.music.common.d0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton buttonView, boolean z10) {
                        kotlin.jvm.internal.l.g(buttonView, "buttonView");
                        p202ja.Y.u(z10);
                        Boolean boolValueOf = Boolean.valueOf(z10);
                        MainContentActivity mainContentActivity2 = mainContentActivity;
                        mainContentActivity2.B0(53, boolValueOf);
                        mainContentActivity2.k1(z10);
                    }
                });
                if (f1.j(mainContentActivity.getApplicationContext())) {
                    mainContentActivity.B0(53, Boolean.valueOf(p202ja.Y.f()));
                }
                headerPageSubtitle.setOnClickListener(new ViewOnClickListenerC3326v(mainContentActivity, 1));
            }
        });
        this.f41154I0.observeAttribute(32, new BasePropertiesChangeViewModelObserver<J9.a>() { // from class: com.apple.android.music.common.MainContentActivity$setUpViewModel$4
            {
                super(this.this$0);
            }

            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(J9.a session) {
                int i10;
                O4.J jD1;
                MainContentActivity mainContentActivity = this.this$0;
                Boolean bool = (Boolean) mainContentActivity.f41155J0.getAttributeValue(47, Boolean.class);
                boolean z10 = mainContentActivity.f41155J0.getAttributeValue(32, J9.a.class) != null;
                O4.G gF = null;
                if (bool == null) {
                    bool = null;
                }
                if (mainContentActivity.findViewById(R.id.activity_offline_feedback) == null || mainContentActivity.b() == null) {
                    return;
                }
                if (z10) {
                    NavHostFragment navHostFragmentB = mainContentActivity.b();
                    if (navHostFragmentB != null && (jD1 = navHostFragmentB.d1()) != null) {
                        gF = jD1.f14735b.f();
                    }
                    if (gF != null && ((i10 = gF.f14633b.f16919e) == R.id.action_album_legacy || i10 == R.id.action_playlist)) {
                        bool = Boolean.FALSE;
                    }
                }
                View viewFindViewById = mainContentActivity.findViewById(R.id.activity_offline_feedback);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(kotlin.jvm.internal.l.c(bool, Boolean.TRUE) ? 0 : 8);
                }
            }
        });
        this.f41154I0.observeEvent(75, new BasePropertiesChangeViewModelObserver<Bundle>(this) { // from class: com.apple.android.music.common.MainContentActivity$setUpViewModel$5
            {
                super(this);
            }

            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Bundle bundle) {
                Integer[] numArr = MainContentActivity.f40549v1;
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    @Override // com.apple.android.music.common.activity.BaseActivity, p212k.d
    public final boolean R() {
        NavHostFragment navHostFragmentA;
        boolean zQ;
        androidx.fragment.app.G childFragmentManager;
        androidx.fragment.app.G childFragmentManager2;
        p338q8.V v9 = this.f40551q1;
        if (v9 != null) {
            DialogFrameLayout dialogView = v9.f71289a0;
            kotlin.jvm.internal.l.f(dialogView, "dialogView");
            if (dialogView.getChildCount() > 0) {
                zQ = M().Q();
            } else {
                navHostFragmentA = this.f40552r1.a(M());
                if (navHostFragmentA == null && (childFragmentManager = navHostFragmentA.getChildFragmentManager()) != null && childFragmentManager.Q()) {
                    zQ = true;
                } else {
                    zQ = false;
                }
            }
        } else {
            navHostFragmentA = this.f40552r1.a(M());
            if (navHostFragmentA == null) {
                zQ = false;
            } else {
                zQ = false;
            }
        }
        if (zQ) {
            return false;
        }
        NavHostFragment navHostFragmentA2 = this.f40552r1.a(M());
        ComponentCallbacksC2867o componentCallbacksC2867o = (navHostFragmentA2 == null || (childFragmentManager2 = navHostFragmentA2.getChildFragmentManager()) == null) ? null : childFragmentManager2.f30903y;
        if (componentCallbacksC2867o != null) {
            Bundle arguments = componentCallbacksC2867o.getArguments();
            navHostFragmentA2.d1().a(new C3475k0(arguments != null ? arguments.getString("playActivityFeatureName") : null, this));
        }
        super.R();
        return true;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final void U0(boolean z10) {
        AbstractC6220yf abstractC6220yf;
        p338q8.V v9 = this.f40551q1;
        FrameLayout frameLayout = (v9 == null || (abstractC6220yf = v9.f71286X) == null) ? null : abstractC6220yf.f74001a0;
        if (v9 != null) {
            AbstractC6220yf abstractC6220yf2 = v9.f71286X;
        }
        if (z10) {
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
        } else if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    @Override // M9.r
    public final NavHostFragment b() {
        return this.f40552r1.a(M());
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    public final boolean e0() {
        NavHostFragment navHostFragmentG;
        androidx.fragment.app.G childFragmentManager;
        p338q8.V v9 = this.f40551q1;
        if (v9 == null) {
            return super.e0();
        }
        DialogFrameLayout dialogView = v9.f71289a0;
        kotlin.jvm.internal.l.f(dialogView, "dialogView");
        ComponentCallbacksC2867o componentCallbacksC2867o = null;
        componentCallbacksC2867o = null;
        if (dialogView.getChildCount() > 0) {
            ComponentCallbacksC2867o componentCallbacksC2867oD = M().D(R.id.dialog_view);
            if (!(componentCallbacksC2867oD instanceof C3464a) || !((C3464a) componentCallbacksC2867oD).onBackPressed()) {
                M9.i.a().getClass();
                BaseActivity baseActivityJ = D1.v.j(this);
                if (baseActivityJ == null) {
                    baseActivityJ = null;
                }
                if (baseActivityJ != null && !baseActivityJ.M().Q()) {
                    Bundle arguments = componentCallbacksC2867oD.getArguments();
                    arguments.getInt("finishEnterTransition");
                    arguments.getInt("finishExitTransition");
                    BaseActivity baseActivityJ2 = D1.v.j(this);
                    BaseActivity baseActivity = baseActivityJ2 != null ? baseActivityJ2 : null;
                    if (baseActivity != null) {
                        androidx.fragment.app.H hM = baseActivity.M();
                        if (!hM.Q()) {
                            hM.T();
                            return true;
                        }
                    }
                }
            }
        } else {
            NavHostFragment navHostFragmentA = this.f40552r1.a(M());
            if (navHostFragmentA != null && (childFragmentManager = navHostFragmentA.getChildFragmentManager()) != null) {
                componentCallbacksC2867o = childFragmentManager.f30903y;
            }
            if (componentCallbacksC2867o instanceof Da.a) {
                BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f41243Z0;
                if (bottomSheetBehavior != null && bottomSheetBehavior.f54409n0 == 3) {
                    return super.e0();
                }
                Da.a aVar = (Da.a) componentCallbacksC2867o;
                aVar.onBackPressed();
                if ((componentCallbacksC2867o instanceof RecentlySearchedFragment) || (componentCallbacksC2867o instanceof SearchViewPagerFragment) || (componentCallbacksC2867o instanceof Search2ResultsPagerFragment)) {
                    M9.o oVarB = M9.o.b();
                    Context context = aVar.getContext();
                    oVarB.getClass();
                    BaseActivity baseActivityJ3 = D1.v.j(context);
                    if ((baseActivityJ3 == null || !baseActivityJ3.M().Q()) && (navHostFragmentG = M9.p.g(context)) != null && !navHostFragmentG.getChildFragmentManager().Q()) {
                        navHostFragmentG.d1().f();
                        return true;
                    }
                }
            } else if (!(componentCallbacksC2867o instanceof BaseActivityFragment) || !((BaseActivityFragment) componentCallbacksC2867o).onBackPressed()) {
                return super.e0();
            }
        }
        return true;
    }

    @Override // p212k.d, p212k.e
    public final void g(p289o.b actionMode) {
        kotlin.jvm.internal.l.g(actionMode, "actionMode");
        K0(23, Boolean.TRUE);
    }

    public final BaseActivityFragment j1() {
        ComponentCallbacksC2867o componentCallbacksC2867oE;
        NavHostFragment navHostFragmentB = b();
        if (navHostFragmentB != null && navHostFragmentB.isAdded()) {
            try {
                O4.T t9 = navHostFragmentB.d1().f14735b.f16906s;
                t9.getClass();
                C1808s c1808s = (C1808s) p042bi.v.m0((List) ((M9.l) t9.b(O4.T.a.a(M9.l.class))).b().f14702e.f16135a.getValue());
                String str = c1808s != null ? c1808s.f14725f : null;
                ComponentCallbacksC2867o componentCallbacksC2867oE2 = str != null ? navHostFragmentB.getChildFragmentManager().E(str) : null;
                if (componentCallbacksC2867oE2 instanceof DialogHostFragment) {
                    DialogHostFragment dialogHostFragment = (DialogHostFragment) componentCallbacksC2867oE2;
                    componentCallbacksC2867oE = dialogHostFragment.getChildFragmentManager().E(dialogHostFragment.f38415a);
                } else {
                    componentCallbacksC2867oE = navHostFragmentB.getChildFragmentManager().f30903y;
                }
                if (componentCallbacksC2867oE instanceof BaseActivityFragment) {
                    return (BaseActivityFragment) componentCallbacksC2867oE;
                }
                Objects.toString(componentCallbacksC2867oE);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    public final void k1(boolean z10) {
        AbstractC6220yf abstractC6220yf;
        p338q8.V v9 = this.f40551q1;
        CustomTextView customTextView = (v9 == null || (abstractC6220yf = v9.f71286X) == null) ? null : abstractC6220yf.f74002b0;
        BaseActivityFragment baseActivityFragmentJ1 = j1();
        boolean z11 = (baseActivityFragmentJ1 instanceof LibraryActivityFragment) || (baseActivityFragmentJ1 instanceof LibraryTabbedContentFragment);
        if (!z10 || !z11) {
            if (customTextView != null) {
                customTextView.setVisibility(4);
            }
        } else {
            if (customTextView != null) {
                customTextView.setText(getText(R.string.offline_filter_on_banner));
            }
            if (customTextView != null) {
                customTextView.setVisibility(0);
            }
        }
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        o.b.a aVar;
        Object obj;
        int i10;
        NavHostFragment k10;
        int i11;
        super.onCreate(bundle);
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.l.f(decorView, "getDecorView(...)");
        int systemUiVisibility = decorView.getSystemUiVisibility();
        boolean z10 = getResources().getBoolean(R.bool.draws_under_system_bars);
        decorView.setSystemUiVisibility(systemUiVisibility | (z10 ? 1792 : 1024));
        Jc.a.e(decorView, this);
        p338q8.V v9 = (p338q8.V) androidx.databinding.g.d(getLayoutInflater(), R.layout.activity_main_content_layout, null, false, androidx.databinding.g.f30585b);
        this.f40551q1 = v9;
        if (v9 != null) {
            View view = v9.f30564d;
            setContentView(view);
            ComposeView composeView = v9.f71287Y;
            kotlin.jvm.internal.l.f(composeView, "composeView");
            com.apple.android.music.commerce.activities.p.T(composeView);
            if (z10) {
                v9.g0(this);
                v9.p0(this.f41240W0);
                v9.o0(this.f41241X0);
            }
            BottomNavigationView bottomNavigationView = (BottomNavigationView) findViewById(R.id.bottom_navigation);
            if (bottomNavigationView == null) {
                bottomNavigationView = (BottomNavigationView) view.findViewById(R.id.bottom_navigation);
            }
            if (this.f41164p0 == null) {
                this.f41164p0 = bottomNavigationView;
            }
            ArrayList<Integer> arrayList = this.f40553s1;
            Collections.addAll(arrayList, Arrays.copyOf(f40549v1, 5));
            Intent intent = getIntent();
            kotlin.jvm.internal.l.f(intent, "getIntent(...)");
            Bundle extras = getIntent().getExtras();
            Bundle bundle2 = new Bundle();
            if (extras != null) {
                bundle2.putAll(extras);
            }
            bundle2.putBoolean("social_profile_offboard", intent.getBooleanExtra("social_profile_offboard", false));
            if (intent.getBundleExtra("intent_nav_argument_bundle") != null && extras != null) {
                extras.putAll(intent.getBundleExtra("intent_nav_argument_bundle"));
            }
            BottomNavigationView bottomNavigationView2 = this.f41164p0;
            androidx.fragment.app.H hM = M();
            Intent intent2 = getIntent();
            M9.h hVar = new M9.h();
            if (bundle != null) {
                bottomNavigationView2.setSelectedItemId(bundle.getInt("intent_fragment_key_id", 0));
            } else {
                int intExtra = intent2.getIntExtra("intent_destination_id", R.id.destination_none);
                int intExtra2 = intent2.getIntExtra("intent_start_navigation_tab", R.id.destination_none);
                if (intExtra2 != R.id.destination_none) {
                    bottomNavigationView2.setSelectedItemId(intExtra2);
                    if (bottomNavigationView2.getSelectedItemId() != intExtra2) {
                        bottomNavigationView2.setSelectedItemId(intExtra);
                    }
                } else {
                    bottomNavigationView2.setSelectedItemId(intExtra);
                }
            }
            if (bundle != null) {
                hVar.f12341c = bundle.getString("initial_fragment", null);
            }
            hVar.f12342d = R.id.navigation_host_group;
            ArrayList arrayList2 = new ArrayList();
            for (Integer num : arrayList) {
                if (bottomNavigationView2.getSelectedItemId() != num.intValue()) {
                    arrayList2.add(num);
                }
            }
            arrayList2.add(Integer.valueOf(bottomNavigationView2.getSelectedItemId()));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Integer num2 = (Integer) it.next();
                String strE = EnumC3570z.e(num2.intValue());
                boolean z11 = hM.E(strE) == null;
                int iIntValue = num2.intValue();
                NavHostFragment navHostFragment = (NavHostFragment) hM.E(strE);
                if (navHostFragment != null || hM.Q()) {
                    i10 = R.id.navigation_host_group;
                    k10 = navHostFragment;
                } else {
                    k10 = new K0();
                    C2853a c2853a = new C2853a(hM);
                    i10 = R.id.navigation_host_group;
                    c2853a.d(R.id.navigation_host_group, k10, strE, 1);
                    c2853a.i();
                }
                FragmentNavigator fragmentNavigator = new FragmentNavigator(this, k10.getChildFragmentManager(), i10);
                M9.l lVar = new M9.l(this, k10.getChildFragmentManager());
                k10.d1().f14735b.f16906s.a(fragmentNavigator);
                k10.d1().f14735b.f16906s.a(lVar);
                O4.K kC = k10.d1().c();
                O4.H hB = kC.b(R.navigation.nav_graph);
                hB.f14644g.d(iIntValue);
                hB.u(kC.b(R.navigation.library_navigation));
                switch (iIntValue) {
                    case R.id.action_browse_deprecated /* 2131361889 */:
                        i11 = R.id.browse_graph;
                        break;
                    case R.id.action_library_deprecated /* 2131361904 */:
                        i11 = R.id.library_graph;
                        break;
                    case R.id.action_listen_now_deprecated /* 2131361906 */:
                        i11 = R.id.listen_now_graph;
                        break;
                    case R.id.action_multiply_radio_deprecated /* 2131361919 */:
                        i11 = R.id.radio_graph;
                        break;
                    case R.id.search_fragment_deprecated /* 2131364216 */:
                        i11 = R.id.search_graph;
                        break;
                    default:
                        i11 = -1;
                        break;
                }
                R4.o oVar = hB.f14633b;
                oVar.f16919e = i11;
                oVar.f16916b = null;
                k10.d1().f14735b.r(hB, bundle2);
                HashMap<Integer, String> map = M9.h.f12338e;
                map.put(num2, strE);
                hVar.f12340b.add(k10);
                if (bottomNavigationView2.getSelectedItemId() == num2.intValue()) {
                    if (hM.f30903y == null) {
                        hVar.b(hM, num2.intValue());
                    }
                    if (hVar.f12341c == null) {
                        hVar.f12341c = map.get(num2);
                    }
                } else if (!hM.Q()) {
                    if (z11) {
                        C2853a c2853a2 = new C2853a(hM);
                        c2853a2.l(k10);
                        c2853a2.i();
                    } else {
                        C2853a c2853a3 = new C2853a(hM);
                        c2853a3.l(k10);
                        c2853a3.i();
                    }
                }
                it = it;
                arrayList2 = arrayList2;
            }
            ArrayList arrayList3 = arrayList2;
            aVar = null;
            hVar.f12339a = M9.h.f12338e.get(Integer.valueOf(bottomNavigationView2.getSelectedItemId()));
            bottomNavigationView2.setOnNavigationItemSelectedListener(new M9.f(hVar, hM, this));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                NavHostFragment navHostFragment2 = (NavHostFragment) hM.E(EnumC3570z.e(((Integer) it2.next()).intValue()));
                if (navHostFragment2.d1().d(intent2)) {
                    bottomNavigationView2.setSelectedItemId(navHostFragment2.d1().f14735b.g().f14644g.f16926c);
                }
            }
            hM.b(new M9.g(hVar, hM, this, arrayList3, bottomNavigationView2));
            ComponentCallbacksC2867o componentCallbacksC2867o = hM.f30903y;
            if (componentCallbacksC2867o instanceof NavHostFragment) {
                hVar.f12339a = ((NavHostFragment) componentCallbacksC2867o).getTag();
            }
            this.f40552r1 = hVar;
            this.f41164p0.setOnNavigationItemReselectedListener(new I3.M(this));
        } else {
            aVar = null;
        }
        View decorView2 = getWindow().getDecorView();
        kotlin.jvm.internal.l.f(decorView2, "getDecorView(...)");
        Jc.a.e(decorView2, this);
        int i12 = 0;
        getIntent().getBooleanExtra("KEY_CARRIER_COLD_START", false);
        if (getIntent().getBooleanExtra("KEY_CARRIER_COLD_START", false)) {
            D1.v.e();
            Pb.a aVarC = p243lb.b.c();
            aVarC.f15360b = new C3442h(this, i12);
            aVarC.f15361c = new C3443i();
            aVarC.b();
            getIntent().removeExtra("intent_destination_id");
        } else {
            if (bundle == null) {
                Intent intent3 = getIntent();
                kotlin.jvm.internal.l.f(intent3, "getIntent(...)");
                obj = (NavigationIntentFragmentRequestCode) ExtensionsKt.m("intent_destination_id", intent3);
                Intent intent4 = getIntent();
                kotlin.jvm.internal.l.f(intent4, "getIntent(...)");
            } else {
                obj = aVar;
            }
            Objects.toString(obj);
        }
        Qj.k0 k0Var = com.apple.android.music.common.activity.F.f41212a;
        androidx.lifecycle.D lifecycle = this.f61764a;
        kotlin.jvm.internal.l.g(lifecycle, "lifecycle");
        lifecycle.a(new a());
        if (bundle != null && bundle.getBoolean(f40550w1, false) && this.f40555u1 == null) {
            androidx.lifecycle.C cJ1 = j1();
            o.b.a aVar2 = cJ1 instanceof o.b.a ? (o.b.a) cJ1 : aVar;
            if (aVar2 != null) {
                p289o.b bVarS = O().s(aVar2);
                this.f40555u1 = bVarS;
                if (bVarS != null) {
                    bVarS.o((CharSequence) this.f41155J0.getAttributeValue(24, String.class));
                }
            }
        }
        MutableLiveData<Boolean> mutableLiveData = StoreListener.f51181k;
        if (mutableLiveData != null) {
            mutableLiveData.observe(this, new MainContentActivity$sam$androidx_lifecycle_Observer$0(new g1(this, 6)));
        }
        C5107c.f60731a.getClass();
        p202ja.E0 e0F = C5107c.f();
        Boolean bool = Boolean.TRUE;
        O2.e.a<Boolean> aVar3 = C5107c.f60715K;
        if (((Boolean) e0F.d(aVar3, bool)).booleanValue()) {
            if (((Boolean) C5107c.f().d(C5107c.f60716L, Boolean.FALSE)).booleanValue()) {
                return;
            }
        }
        ArrayList arrayList4 = new ArrayList(3);
        arrayList4.add(new C3368b.d(getString(R.string.diagnostics_dialog_send_button), new ViewOnClickListenerC3448n()));
        arrayList4.add(new C3368b.d(getString(R.string.diagnostics_dialog_dont_send_button), new ViewOnClickListenerC3449o()));
        arrayList4.add(new C3368b.d(getString(R.string.diagnostics_about), new com.apple.android.music.common.activity.p(this)));
        n0(getString(R.string.diagnostics_title), arrayList4, getString(R.string.diagnostics_dialog_text));
        C5107c.f().h(aVar3, bool);
        C5107c.f().h(C5107c.f60716L, bool);
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onDestroy() {
        DownloadService downloadService;
        p379s8.a aVar;
        Ah.b bVarRemove;
        com.apple.android.music.download.controller.a.f43025a.getClass();
        DownloadService.d dVar = com.apple.android.music.download.controller.a.f43027c;
        if (dVar != null && (downloadService = dVar.f43022f.get()) != null && (aVar = downloadService.f43007b) != null) {
            ArrayMap<B8.b, Ah.b> arrayMap = aVar.f75455a;
            if (arrayMap.containsKey(this) && (bVarRemove = arrayMap.remove(this)) != null) {
                bVarRemove.dispose();
            }
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i10, KeyEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        if (event.getKeyCode() == 4 && (isFinishing() || M().Q() || M().Q())) {
            return false;
        }
        if (event.getKeyCode() == 24 || event.getKeyCode() == 25) {
            Object systemService = getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                int streamVolume = audioManager.getStreamVolume(3);
                com.apple.android.music.player.X xA = com.apple.android.music.player.X.a();
                if (xA != null) {
                    xA.b().setVolume(streamVolume / streamMaxVolume);
                }
            }
        }
        try {
            return super.onKeyUp(i10, event);
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0075  */
    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, p089e.i, android.app.Activity
    public final void onNewIntent(Intent newIntent) {
        kotlin.jvm.internal.l.g(newIntent, "newIntent");
        super.onNewIntent(newIntent);
        newIntent.setExtrasClassLoader(getClassLoader());
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        if (AppleMusicApplication.a.c().f37876H != null) {
            A0(88);
        }
        if (newIntent.getExtras() != null) {
            boolean booleanExtra = newIntent.getBooleanExtra("intent_close_offers_if_subscribed", false);
            Qb.a.f15781a.getClass();
            Qb.a.j();
            R6.b.f("MainContentActivity", "onNewIntent: closeOffers? " + booleanExtra + ", isSubscribed?" + Qb.a.j(), false);
            if (booleanExtra && Qb.a.j()) {
                Z();
            }
            Bundle extras = newIntent.getExtras();
            if (extras != null) {
                try {
                    if (extras.containsKey("intent_start_navigation_tab")) {
                        extras.getInt("intent_start_navigation_tab", R.id.action_browse_deprecated);
                    } else if (extras != null && extras.containsKey("intent_destination_id")) {
                        extras.getInt("intent_destination_id", R.id.action_browse_deprecated);
                    }
                } catch (Exception e10) {
                    W6.a aVar = R6.b.f16945b;
                    if (aVar != null) {
                        aVar.a(5, "MainContentActivity", "MainActivity - Exception when reading serializable from bundle", e10, false);
                    }
                    if (C5107c.g()) {
                        FirebaseCrashlytics.getInstance().recordException(new Throwable("MainActivity - Exception when reading serializable from bundle", e10));
                    }
                }
            } else if (extras != null) {
                extras.getInt("intent_destination_id", R.id.action_browse_deprecated);
            }
        }
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle savedInstanceState) {
        kotlin.jvm.internal.l.g(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        A0(79);
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onResume() {
        super.onResume();
        Intent intent = getIntent();
        kotlin.jvm.internal.l.d(intent);
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, p089e.i, p215k2.f, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt("intent_fragment_key_id", this.f41164p0.getSelectedItemId());
        outState.putBoolean(f40550w1, this.f40555u1 != null);
        outState.putString("initial_fragment", this.f40552r1.f12341c);
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStart() {
        super.onStart();
        BottomNavigationView bottomNavigationView = this.f41164p0;
        androidx.lifecycle.d0 d0Var = this.f40554t1;
        ((NavTabsViewModel) d0Var.getValue()).getGetBottomTabsLiveData().observe(this, new MainContentActivity$sam$androidx_lifecycle_Observer$0(new C3457e0(bottomNavigationView, 0, this)));
        ((NavTabsViewModel) d0Var.getValue()).getTabs();
        androidx.lifecycle.d0 d0Var2 = new androidx.lifecycle.d0(kotlin.jvm.internal.G.f62970a.b(ExplicitSettingViewModel.class), new c(), new b(), new d());
        Boolean currentExplicitSettingUsed = ((ExplicitSettingViewModel) d0Var2.getValue()).getCurrentExplicitSettingUsed();
        boolean zC = p202ja.U.c();
        if (currentExplicitSettingUsed == null || !Boolean.valueOf(zC).equals(currentExplicitSettingUsed)) {
            K0(45, Boolean.valueOf(zC));
            ((ExplicitSettingViewModel) d0Var2.getValue()).setCurrentExplicitSettingUsed(zC);
        }
    }

    @Override // p212k.d, p212k.e
    public final void p(p289o.b actionMode) {
        kotlin.jvm.internal.l.g(actionMode, "actionMode");
        K0(23, Boolean.FALSE);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final View y0() {
        p338q8.V v9 = this.f40551q1;
        if (v9 != null) {
            return v9.f71288Z;
        }
        return null;
    }
}
