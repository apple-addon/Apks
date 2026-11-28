package com.apple.android.music.common;

import ai.InterfaceC8527d;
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
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.C8878g;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9134D;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9130B;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9142L;
import androidx.lifecycle.MutableLiveData;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.navigation.fragment.NavHostFragment;
import bi.C10083v;
import com.apple.android.medialibrary.playlist.events.C10512f;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC11029v;
import com.apple.android.music.commerce.activities.ActivityC11278p;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.C11760F;
import com.apple.android.music.common.activity.C11800h;
import com.apple.android.music.common.activity.C11801i;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.activity.ViewOnClickListenerC11806n;
import com.apple.android.music.common.activity.ViewOnClickListenerC11807o;
import com.apple.android.music.common.activity.ViewOnClickListenerC11808p;
import com.apple.android.music.common.fragment.C11883a;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.DialogFrameLayout;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.download.controller.DownloadService;
import com.apple.android.music.library.fragments.LibraryActivityFragment;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.navigation.NavigationIntentFragmentRequestCode;
import com.apple.android.music.playback.controller.SimpleMediaPlayerController;
import com.apple.android.music.player.C13635X;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15566i1;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.InterfaceC15616c;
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
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import ni.C20883a;
import p006A6.C0087m;
import p017Ah.InterfaceC0136b;
import p025B3.C0230b;
import p030B8.C0265a;
import p030B8.InterfaceC0266b;
import p067D1.C0767v;
import p076Da.AbstractC0841a;
import p174I3.C2193M;
import p201J9.InterfaceC2854a;
import p204Jc.C2859a;
import p262M9.C3661f;
import p262M9.C3662g;
import p262M9.C3663h;
import p262M9.C3664i;
import p262M9.C3667l;
import p262M9.C3670o;
import p262M9.C3671p;
import p262M9.InterfaceC3668m;
import p262M9.InterfaceC3673r;
import p293O.C4214g1;
import p295O1.C4303q;
import p296O2.AbstractC4310e;
import p298O4.C4350G;
import p298O4.C4351H;
import p298O4.C4353J;
import p298O4.C4354K;
import p298O4.C4362T;
import p298O4.C4386s;
import p326Pb.C4599a;
import p347Qb.C4777a;
import p355Qj.C4873k0;
import p361R4.C5018o;
import p363R6.C5033b;
import p464W6.C7418a;
import p505Y7.C7946e;
import p603dc.C18088c;
import p656g8.C18688a;
import p712ja.C19374E0;
import p712ja.C19383J;
import p712ja.C19404U;
import p712ja.C19412Y;
import p712ja.C19422c;
import p735kc.C19913a;
import p784o.AbstractC20923b;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22225V;
import p829q8.AbstractC22745yf;
import p865s3.AbstractC23015a;
import p870s8.C23119a;
import p890u3.C23411d;
import p943x2.C24861E;
import p943x2.C24873Q;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC8527d
public final class MainContentActivity extends PlayerActivity implements InterfaceC3668m, InterfaceC3673r, InterfaceC11498E, InterfaceC0266b {

    /* JADX INFO: renamed from: v1 */
    public static final Integer[] f41735v1 = {Integer.valueOf(R.id.action_listen_now_deprecated), Integer.valueOf(R.id.action_browse_deprecated), Integer.valueOf(R.id.action_multiply_radio_deprecated), Integer.valueOf(R.id.action_library_deprecated), Integer.valueOf(R.id.search_fragment_deprecated)};

    /* JADX INFO: renamed from: w1 */
    public static final String f41736w1 = MainContentActivity.class.getName().concat(".BUNDLE_IS_ACTION_MODE");

    /* JADX INFO: renamed from: q1 */
    public AbstractC22225V f41737q1;

    /* JADX INFO: renamed from: r1 */
    public C3663h f41738r1;

    /* JADX INFO: renamed from: s1 */
    public final ArrayList f41739s1 = new ArrayList();

    /* JADX INFO: renamed from: t1 */
    public final C9163d0 f41740t1;

    /* JADX INFO: renamed from: u1 */
    public AbstractC20923b f41741u1;

    /* JADX INFO: renamed from: com.apple.android.music.common.MainContentActivity$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11541a implements InterfaceC9130B {
        public C11541a() {
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_CREATE)
        public final void activateMediaPlayerPool() {
            C7946e.f27167a.getClass();
            C7946e.f27169c = true;
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_DESTROY)
        public final void removeSelf() {
            Integer[] numArr = MainContentActivity.f41735v1;
            MainContentActivity.this.f63366a.mo12772d(this);
            C7946e.f27167a.getClass();
            C7946e.f27169c = false;
            while (true) {
                SimpleMediaPlayerController simpleMediaPlayerControllerMo30512a = C7946e.f27168b.mo30512a();
                if (simpleMediaPlayerControllerMo30512a == null) {
                    return;
                } else {
                    simpleMediaPlayerControllerMo30512a.release();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainContentActivity$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11542b extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11542b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return MainContentActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainContentActivity$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11543c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11543c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return MainContentActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainContentActivity$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11544d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11544d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return MainContentActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainContentActivity$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11545e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11545e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return MainContentActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainContentActivity$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11546f extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11546f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return MainContentActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainContentActivity$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11547g extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11547g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return MainContentActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainContentActivity$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11548h extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11548h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return MainContentActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainContentActivity$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11549i extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11549i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return MainContentActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainContentActivity$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11550j extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11550j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return MainContentActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    public MainContentActivity() {
        C11545e c11545e = new C11545e();
        C19966H c19966h = C19965G.f64588a;
        this.f41740t1 = new C9163d0(c19966h.mo26494b(NavTabsViewModel.class), new C11546f(), c11545e, new C11547g());
        new C9163d0(c19966h.mo26494b(FamilyViewModel.class), new C11549i(), new C11548h(), new C11550j());
    }

    @Override // com.apple.android.music.common.InterfaceC11498E
    /* JADX INFO: renamed from: B */
    public final String mo15768B() {
        InterfaceC9131C interfaceC9131CM15814j1 = m15814j1();
        InterfaceC11498E interfaceC11498E = interfaceC9131CM15814j1 instanceof InterfaceC11498E ? (InterfaceC11498E) interfaceC9131CM15814j1 : null;
        if (interfaceC11498E != null) {
            return interfaceC11498E.mo15768B();
        }
        return null;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: C0 */
    public final void mo15808C0() {
        super.mo15808C0();
        C3670o.m5680b().getClass();
        C3670o.m5682d(this, R.id.action_new_playlist);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: D0 */
    public final void mo15809D0(C10512f c10512f) {
        BaseActivityFragment baseActivityFragmentM15814j1 = m15814j1();
        if (baseActivityFragmentM15814j1 == null || baseActivityFragmentM15814j1.isDetached()) {
            return;
        }
        C9167f0 store = baseActivityFragmentM15814j1.getViewModelStore();
        C9165e0.c factory = baseActivityFragmentM15814j1.getDefaultViewModelProviderFactory();
        AbstractC23015a defaultViewModelCreationExtras = baseActivityFragmentM15814j1.getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(factory, "factory");
        C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(BaseActivityFragmentViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ((InterfaceC15616c) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k)).notifyEvent(58, c10512f);
    }

    @Override // p030B8.InterfaceC0266b
    /* JADX INFO: renamed from: E */
    public final void mo521E(C0265a error) {
        String string;
        String string2;
        C19981l.m26525g(error, "error");
        C0265a.a aVar = error.f947a;
        Objects.toString(aVar);
        C12357a.f44236a.getClass();
        int i10 = C15557f1.f52645a;
        C18088c.m24077d("DH_1", "DF:Finish:" + (new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.z").format(new Date(System.currentTimeMillis())) + ": " + ("DownloadError:" + aVar)), false);
        int i11 = C12357a.b.f44247a[aVar.ordinal()];
        C11378b.c cVar = null;
        if (i11 == 1) {
            string = C19981l.m26521c(C19383J.m25686a(), getResources().getStringArray(R.array.download_locations_values)[1]) ? getResources().getString(R.string.download_error_dialog_title_sd_card_no_storage_space) : getResources().getString(R.string.download_error_dialog_title_no_storage_space);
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
            cVar = new C11378b.c();
            cVar.f41406a = string;
            cVar.f41407b = string2;
        }
        if (cVar != null) {
            mo15647l0(cVar);
        }
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: E0 */
    public final void mo15810E0() {
        int i10;
        String[] strArr;
        int i11 = 1;
        super.mo15810E0();
        AbstractC22225V abstractC22225V = this.f41737q1;
        if (abstractC22225V != null) {
            CollapsingToolbarLayout collapsingToolbarLayout = abstractC22225V.f72994X.f75711c0;
            C0087m c0087m = new C0087m();
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.d.m30944m(collapsingToolbarLayout, c0087m);
            String[] strArr2 = {EnumC12179z.HOME.m16209p(), EnumC12179z.NEW.m16209p(), EnumC12179z.RADIO.m16209p(), EnumC12179z.LIBRARY.m16209p(), EnumC12179z.SEARCH.m16209p()};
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
                C19981l.m26524f(it, "iterator(...)");
                while (true) {
                    if (!it.hasNext()) {
                        i10 = i11;
                        strArr = strArr2;
                        break;
                    }
                    View next = it.next();
                    C19981l.m26524f(next, "next(...)");
                    View view = next;
                    if (view instanceof TextView) {
                        TextView textView = (TextView) view;
                        i10 = i11;
                        strArr = strArr2;
                        boolean z11 = !z10;
                        C15566i1.m19449q(textView, null, new C18688a(C4303q.m6517p(4294967296L, C15557f1.m19399c(textView.getTextSize(), textView.getContext())), R.font.medium, 28, 0L), z11, 2);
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
                        C15566i1.m19449q(textView2, null, new C18688a(C4303q.m6517p(4294967296L, C15557f1.m19399c(textView2.getTextSize(), textView2.getContext())), R.font.medium, 28, 0L), z11, 2);
                        break;
                    }
                }
                i12 += i10;
                i11 = i10;
                strArr2 = strArr;
            }
        }
    }

    @Override // com.apple.android.music.common.InterfaceC11498E
    /* JADX INFO: renamed from: G */
    public final long mo15769G() {
        InterfaceC9131C interfaceC9131CM15814j1 = m15814j1();
        InterfaceC11498E interfaceC11498E = interfaceC9131CM15814j1 instanceof InterfaceC11498E ? (InterfaceC11498E) interfaceC9131CM15814j1 : null;
        if (interfaceC11498E != null) {
            return interfaceC11498E.mo15769G();
        }
        return 0L;
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: L0 */
    public final void mo15811L0() {
        super.mo15811L0();
        this.f42346I0.observeAttribute(32, new BasePropertiesChangeViewModelObserver<InterfaceC2854a>() { // from class: com.apple.android.music.common.MainContentActivity$setUpViewModel$1
            {
                super(this.this$0);
            }

            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(InterfaceC2854a session) {
                MainContentActivity mainContentActivity = this.this$0;
                Integer[] numArr = MainContentActivity.f41735v1;
                mainContentActivity.getClass();
                if (session == null || session.sessionLiveData() == null) {
                    return;
                }
                session.sessionLiveData().observe(mainContentActivity, mainContentActivity.f42352O0);
            }
        });
        this.f42346I0.observeAttribute(24, new BasePropertiesChangeViewModelObserver<String>() { // from class: com.apple.android.music.common.MainContentActivity$setUpViewModel$2
            {
                super(this.this$0);
            }

            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(String actionModeTitle) {
                AbstractC20923b abstractC20923b = this.this$0.f41741u1;
                if (abstractC20923b != null) {
                    abstractC20923b.mo26192o(actionModeTitle);
                }
            }
        });
        this.f42346I0.observeAttribute(29, new BasePropertiesChangeViewModelObserver<C19913a>() { // from class: com.apple.android.music.common.MainContentActivity$setUpViewModel$3
            {
                super(this.this$0);
            }

            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(C19913a payload) {
                final MainContentActivity mainContentActivity;
                AbstractC22225V abstractC22225V;
                if (payload == null || (abstractC22225V = (mainContentActivity = this.this$0).f41737q1) == null) {
                    return;
                }
                AbstractC22745yf abstractC22745yf = abstractC22225V.f72994X;
                AutosizeTextView headerPageTitle = abstractC22745yf.f75715g0;
                C19981l.m26524f(headerPageTitle, "headerPageTitle");
                AutosizeTextView headerPageSubtitle = abstractC22745yf.f75713e0;
                C19981l.m26524f(headerPageSubtitle, "headerPageSubtitle");
                SwitchCompat headerPageSwitch = abstractC22745yf.f75714f0;
                C19981l.m26524f(headerPageSwitch, "headerPageSwitch");
                headerPageTitle.setText(payload.f64425a);
                headerPageTitle.setVisibility(0);
                headerPageTitle.setTextColor(mainContentActivity.getColor(R.color.label_color));
                if (C15557f1.m19406j(mainContentActivity)) {
                    headerPageSubtitle.setText(payload.f64426b);
                    headerPageSubtitle.setVisibility(payload.f64427c ? 0 : 8);
                    headerPageSubtitle.setTextColor(payload.f64428d);
                    headerPageSwitch.setVisibility(payload.f64429e ? 0 : 8);
                    headerPageSwitch.setChecked(payload.f64430f);
                    mainContentActivity.m15815k1(payload.f64430f);
                }
                RelativeLayout headerPageLayout = abstractC22745yf.f75712d0;
                C19981l.m26524f(headerPageLayout, "headerPageLayout");
                ViewGroup.LayoutParams layoutParams = headerPageLayout.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = payload.f64431g;
                headerPageLayout.setLayoutParams(marginLayoutParams);
                headerPageSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.apple.android.music.common.d0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton buttonView, boolean z10) {
                        C19981l.m26525g(buttonView, "buttonView");
                        C19412Y.m25751u(z10);
                        Boolean boolValueOf = Boolean.valueOf(z10);
                        MainContentActivity mainContentActivity2 = mainContentActivity;
                        mainContentActivity2.m15960B0(53, boolValueOf);
                        mainContentActivity2.m15815k1(z10);
                    }
                });
                if (C15557f1.m19406j(mainContentActivity.getApplicationContext())) {
                    mainContentActivity.m15960B0(53, Boolean.valueOf(C19412Y.m25738f()));
                }
                headerPageSubtitle.setOnClickListener(new ViewOnClickListenerC11029v(mainContentActivity, 1));
            }
        });
        this.f42346I0.observeAttribute(32, new BasePropertiesChangeViewModelObserver<InterfaceC2854a>() { // from class: com.apple.android.music.common.MainContentActivity$setUpViewModel$4
            {
                super(this.this$0);
            }

            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(InterfaceC2854a session) {
                int i10;
                C4353J c4353jM13112d1;
                MainContentActivity mainContentActivity = this.this$0;
                Boolean bool = (Boolean) mainContentActivity.f42347J0.getAttributeValue(47, Boolean.class);
                boolean z10 = mainContentActivity.f42347J0.getAttributeValue(32, InterfaceC2854a.class) != null;
                C4350G c4350gM7307f = null;
                if (bool == null) {
                    bool = null;
                }
                if (mainContentActivity.findViewById(R.id.activity_offline_feedback) == null || mainContentActivity.mo5700b() == null) {
                    return;
                }
                if (z10) {
                    NavHostFragment navHostFragmentMo5700b = mainContentActivity.mo5700b();
                    if (navHostFragmentMo5700b != null && (c4353jM13112d1 = navHostFragmentMo5700b.m13112d1()) != null) {
                        c4350gM7307f = c4353jM13112d1.f14923b.m7307f();
                    }
                    if (c4350gM7307f != null && ((i10 = c4350gM7307f.f14820b.f17135e) == R.id.action_album_legacy || i10 == R.id.action_playlist)) {
                        bool = Boolean.FALSE;
                    }
                }
                View viewFindViewById = mainContentActivity.findViewById(R.id.activity_offline_feedback);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(C19981l.m26521c(bool, Boolean.TRUE) ? 0 : 8);
                }
            }
        });
        this.f42346I0.observeEvent(75, new BasePropertiesChangeViewModelObserver<Bundle>(this) { // from class: com.apple.android.music.common.MainContentActivity$setUpViewModel$5
            {
                super(this);
            }

            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Bundle bundle) {
                Integer[] numArr = MainContentActivity.f41735v1;
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    @Override // com.apple.android.music.common.activity.BaseActivity, p722k.ActivityC19609d
    /* JADX INFO: renamed from: R */
    public final boolean mo15791R() {
        NavHostFragment navHostFragmentM5666a;
        boolean zM12166Q;
        AbstractC8989G childFragmentManager;
        AbstractC8989G childFragmentManager2;
        AbstractC22225V abstractC22225V = this.f41737q1;
        if (abstractC22225V != null) {
            DialogFrameLayout dialogView = abstractC22225V.f72997a0;
            C19981l.m26524f(dialogView, "dialogView");
            if (dialogView.getChildCount() > 0) {
                zM12166Q = m12337M().m12166Q();
            } else {
                navHostFragmentM5666a = this.f41738r1.m5666a(m12337M());
                if (navHostFragmentM5666a == null && (childFragmentManager = navHostFragmentM5666a.getChildFragmentManager()) != null && childFragmentManager.m12166Q()) {
                    zM12166Q = true;
                } else {
                    zM12166Q = false;
                }
            }
        } else {
            navHostFragmentM5666a = this.f41738r1.m5666a(m12337M());
            if (navHostFragmentM5666a == null) {
                zM12166Q = false;
            } else {
                zM12166Q = false;
            }
        }
        if (zM12166Q) {
            return false;
        }
        NavHostFragment navHostFragmentM5666a2 = this.f41738r1.m5666a(m12337M());
        ComponentCallbacksC9028o componentCallbacksC9028o = (navHostFragmentM5666a2 == null || (childFragmentManager2 = navHostFragmentM5666a2.getChildFragmentManager()) == null) ? null : childFragmentManager2.f31362y;
        if (componentCallbacksC9028o != null) {
            Bundle arguments = componentCallbacksC9028o.getArguments();
            navHostFragmentM5666a2.m13112d1().m6716a(new C11918k0(arguments != null ? arguments.getString("playActivityFeatureName") : null, this));
        }
        super.mo15791R();
        return true;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: U0 */
    public final void mo15812U0(boolean z10) {
        AbstractC22745yf abstractC22745yf;
        AbstractC22225V abstractC22225V = this.f41737q1;
        FrameLayout frameLayout = (abstractC22225V == null || (abstractC22745yf = abstractC22225V.f72994X) == null) ? null : abstractC22745yf.f75709a0;
        if (abstractC22225V != null) {
            AbstractC22745yf abstractC22745yf2 = abstractC22225V.f72994X;
        }
        if (z10) {
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
        } else if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    @Override // p262M9.InterfaceC3673r
    /* JADX INFO: renamed from: b */
    public final NavHostFragment mo5700b() {
        return this.f41738r1.m5666a(m12337M());
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: e0 */
    public final boolean mo15640e0() {
        NavHostFragment navHostFragmentM5690g;
        AbstractC8989G childFragmentManager;
        AbstractC22225V abstractC22225V = this.f41737q1;
        if (abstractC22225V == null) {
            return super.mo15640e0();
        }
        DialogFrameLayout dialogView = abstractC22225V.f72997a0;
        C19981l.m26524f(dialogView, "dialogView");
        ComponentCallbacksC9028o componentCallbacksC9028o = null;
        componentCallbacksC9028o = null;
        if (dialogView.getChildCount() > 0) {
            ComponentCallbacksC9028o componentCallbacksC9028oM12157D = m12337M().m12157D(R.id.dialog_view);
            if (!(componentCallbacksC9028oM12157D instanceof C11883a) || !((C11883a) componentCallbacksC9028oM12157D).onBackPressed()) {
                C3664i.m5668a().getClass();
                BaseActivity baseActivityM1398j = C0767v.m1398j(this);
                if (baseActivityM1398j == null) {
                    baseActivityM1398j = null;
                }
                if (baseActivityM1398j != null && !baseActivityM1398j.m12337M().m12166Q()) {
                    Bundle arguments = componentCallbacksC9028oM12157D.getArguments();
                    arguments.getInt("finishEnterTransition");
                    arguments.getInt("finishExitTransition");
                    BaseActivity baseActivityM1398j2 = C0767v.m1398j(this);
                    BaseActivity baseActivity = baseActivityM1398j2 != null ? baseActivityM1398j2 : null;
                    if (baseActivity != null) {
                        C8990H c8990hM12337M = baseActivity.m12337M();
                        if (!c8990hM12337M.m12166Q()) {
                            c8990hM12337M.m12169T();
                            return true;
                        }
                    }
                }
            }
        } else {
            NavHostFragment navHostFragmentM5666a = this.f41738r1.m5666a(m12337M());
            if (navHostFragmentM5666a != null && (childFragmentManager = navHostFragmentM5666a.getChildFragmentManager()) != null) {
                componentCallbacksC9028o = childFragmentManager.f31362y;
            }
            if (componentCallbacksC9028o instanceof AbstractC0841a) {
                BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f42435Z0;
                if (bottomSheetBehavior != null && bottomSheetBehavior.f55859n0 == 3) {
                    return super.mo15640e0();
                }
                AbstractC0841a abstractC0841a = (AbstractC0841a) componentCallbacksC9028o;
                abstractC0841a.onBackPressed();
                if ((componentCallbacksC9028o instanceof RecentlySearchedFragment) || (componentCallbacksC9028o instanceof SearchViewPagerFragment) || (componentCallbacksC9028o instanceof Search2ResultsPagerFragment)) {
                    C3670o c3670oM5680b = C3670o.m5680b();
                    Context context = abstractC0841a.getContext();
                    c3670oM5680b.getClass();
                    BaseActivity baseActivityM1398j3 = C0767v.m1398j(context);
                    if ((baseActivityM1398j3 == null || !baseActivityM1398j3.m12337M().m12166Q()) && (navHostFragmentM5690g = C3671p.m5690g(context)) != null && !navHostFragmentM5690g.getChildFragmentManager().m12166Q()) {
                        navHostFragmentM5690g.m13112d1().m6721f();
                        return true;
                    }
                }
            } else if (!(componentCallbacksC9028o instanceof BaseActivityFragment) || !((BaseActivityFragment) componentCallbacksC9028o).onBackPressed()) {
                return super.mo15640e0();
            }
        }
        return true;
    }

    @Override // p722k.ActivityC19609d, p722k.InterfaceC19610e
    /* JADX INFO: renamed from: g */
    public final void mo15813g(AbstractC20923b actionMode) {
        C19981l.m26525g(actionMode, "actionMode");
        m15966K0(23, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: j1 */
    public final BaseActivityFragment m15814j1() {
        ComponentCallbacksC9028o componentCallbacksC9028oM12158E;
        NavHostFragment navHostFragmentMo5700b = mo5700b();
        if (navHostFragmentMo5700b != null && navHostFragmentMo5700b.isAdded()) {
            try {
                C4362T c4362t = navHostFragmentMo5700b.m13112d1().f14923b.f17121s;
                c4362t.getClass();
                C4386s c4386s = (C4386s) C10083v.m14457m0((List) ((C3667l) c4362t.m6697b(C4362T.a.m6698a(C3667l.class))).m6691b().f14890e.f16334a.getValue());
                String str = c4386s != null ? c4386s.f14913f : null;
                ComponentCallbacksC9028o componentCallbacksC9028oM12158E2 = str != null ? navHostFragmentMo5700b.getChildFragmentManager().m12158E(str) : null;
                if (componentCallbacksC9028oM12158E2 instanceof DialogHostFragment) {
                    DialogHostFragment dialogHostFragment = (DialogHostFragment) componentCallbacksC9028oM12158E2;
                    componentCallbacksC9028oM12158E = dialogHostFragment.getChildFragmentManager().m12158E(dialogHostFragment.f39584a);
                } else {
                    componentCallbacksC9028oM12158E = navHostFragmentMo5700b.getChildFragmentManager().f31362y;
                }
                if (componentCallbacksC9028oM12158E instanceof BaseActivityFragment) {
                    return (BaseActivityFragment) componentCallbacksC9028oM12158E;
                }
                Objects.toString(componentCallbacksC9028oM12158E);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k1 */
    public final void m15815k1(boolean z10) {
        AbstractC22745yf abstractC22745yf;
        AbstractC22225V abstractC22225V = this.f41737q1;
        CustomTextView customTextView = (abstractC22225V == null || (abstractC22745yf = abstractC22225V.f72994X) == null) ? null : abstractC22745yf.f75710b0;
        BaseActivityFragment baseActivityFragmentM15814j1 = m15814j1();
        boolean z11 = (baseActivityFragmentM15814j1 instanceof LibraryActivityFragment) || (baseActivityFragmentM15814j1 instanceof LibraryTabbedContentFragment);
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

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.ActivityC11278p, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AbstractC20923b.a aVar;
        Object obj;
        int i10;
        NavHostFragment c11511k0;
        int i11;
        super.onCreate(bundle);
        View decorView = getWindow().getDecorView();
        C19981l.m26524f(decorView, "getDecorView(...)");
        int systemUiVisibility = decorView.getSystemUiVisibility();
        boolean z10 = getResources().getBoolean(R.bool.draws_under_system_bars);
        decorView.setSystemUiVisibility(systemUiVisibility | (z10 ? 1792 : 1024));
        C2859a.m4707e(decorView, this);
        AbstractC22225V abstractC22225V = (AbstractC22225V) C8878g.m11715d(getLayoutInflater(), R.layout.activity_main_content_layout, null, false, C8878g.f31039b);
        this.f41737q1 = abstractC22225V;
        if (abstractC22225V != null) {
            View view = abstractC22225V.f31017d;
            setContentView(view);
            ComposeView composeView = abstractC22225V.f72995Y;
            C19981l.m26524f(composeView, "composeView");
            ActivityC11278p.m15654T(composeView);
            if (z10) {
                abstractC22225V.mo11685g0(this);
                abstractC22225V.mo28795p0(this.f42432W0);
                abstractC22225V.mo28794o0(this.f42433X0);
            }
            BottomNavigationView bottomNavigationView = (BottomNavigationView) findViewById(R.id.bottom_navigation);
            if (bottomNavigationView == null) {
                bottomNavigationView = (BottomNavigationView) view.findViewById(R.id.bottom_navigation);
            }
            if (this.f42356p0 == null) {
                this.f42356p0 = bottomNavigationView;
            }
            ArrayList<Integer> arrayList = this.f41739s1;
            Collections.addAll(arrayList, Arrays.copyOf(f41735v1, 5));
            Intent intent = getIntent();
            C19981l.m26524f(intent, "getIntent(...)");
            Bundle extras = getIntent().getExtras();
            Bundle bundle2 = new Bundle();
            if (extras != null) {
                bundle2.putAll(extras);
            }
            bundle2.putBoolean("social_profile_offboard", intent.getBooleanExtra("social_profile_offboard", false));
            if (intent.getBundleExtra("intent_nav_argument_bundle") != null && extras != null) {
                extras.putAll(intent.getBundleExtra("intent_nav_argument_bundle"));
            }
            BottomNavigationView bottomNavigationView2 = this.f42356p0;
            C8990H c8990hM12337M = m12337M();
            Intent intent2 = getIntent();
            C3663h c3663h = new C3663h();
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
                c3663h.f12493c = bundle.getString("initial_fragment", null);
            }
            c3663h.f12494d = R.id.navigation_host_group;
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
                String strM16205e = EnumC12179z.m16205e(num2.intValue());
                boolean z11 = c8990hM12337M.m12158E(strM16205e) == null;
                int iIntValue = num2.intValue();
                NavHostFragment navHostFragment = (NavHostFragment) c8990hM12337M.m12158E(strM16205e);
                if (navHostFragment != null || c8990hM12337M.m12166Q()) {
                    i10 = R.id.navigation_host_group;
                    c11511k0 = navHostFragment;
                } else {
                    c11511k0 = new C11511K0();
                    C9008a c9008a = new C9008a(c8990hM12337M);
                    i10 = R.id.navigation_host_group;
                    c9008a.mo12268d(R.id.navigation_host_group, c11511k0, strM16205e, 1);
                    c9008a.m12298i();
                }
                FragmentNavigator fragmentNavigator = new FragmentNavigator(this, c11511k0.getChildFragmentManager(), i10);
                C3667l c3667l = new C3667l(this, c11511k0.getChildFragmentManager());
                c11511k0.m13112d1().f14923b.f17121s.m6696a(fragmentNavigator);
                c11511k0.m13112d1().f14923b.f17121s.m6696a(c3667l);
                C4354K c4354kM6718c = c11511k0.m13112d1().m6718c();
                C4351H c4351hM6677b = c4354kM6718c.m6677b(R.navigation.nav_graph);
                c4351hM6677b.f14831g.m7324d(iIntValue);
                c4351hM6677b.m6672u(c4354kM6718c.m6677b(R.navigation.library_navigation));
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
                C5018o c5018o = c4351hM6677b.f14820b;
                c5018o.f17135e = i11;
                c5018o.f17132b = null;
                c11511k0.m13112d1().f14923b.m7318r(c4351hM6677b, bundle2);
                HashMap<Integer, String> map = C3663h.f12490e;
                map.put(num2, strM16205e);
                c3663h.f12492b.add(c11511k0);
                if (bottomNavigationView2.getSelectedItemId() == num2.intValue()) {
                    if (c8990hM12337M.f31362y == null) {
                        c3663h.m5667b(c8990hM12337M, num2.intValue());
                    }
                    if (c3663h.f12493c == null) {
                        c3663h.f12493c = map.get(num2);
                    }
                } else if (!c8990hM12337M.m12166Q()) {
                    if (z11) {
                        C9008a c9008a2 = new C9008a(c8990hM12337M);
                        c9008a2.m12301l(c11511k0);
                        c9008a2.m12298i();
                    } else {
                        C9008a c9008a3 = new C9008a(c8990hM12337M);
                        c9008a3.m12301l(c11511k0);
                        c9008a3.m12298i();
                    }
                }
                it = it;
                arrayList2 = arrayList2;
            }
            ArrayList arrayList3 = arrayList2;
            aVar = null;
            c3663h.f12491a = C3663h.f12490e.get(Integer.valueOf(bottomNavigationView2.getSelectedItemId()));
            bottomNavigationView2.setOnNavigationItemSelectedListener(new C3661f(c3663h, c8990hM12337M, this));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                NavHostFragment navHostFragment2 = (NavHostFragment) c8990hM12337M.m12158E(EnumC12179z.m16205e(((Integer) it2.next()).intValue()));
                if (navHostFragment2.m13112d1().m6719d(intent2)) {
                    bottomNavigationView2.setSelectedItemId(navHostFragment2.m13112d1().f14923b.m7308g().f14831g.f17142c);
                }
            }
            c8990hM12337M.m12178b(new C3662g(c3663h, c8990hM12337M, this, arrayList3, bottomNavigationView2));
            ComponentCallbacksC9028o componentCallbacksC9028o = c8990hM12337M.f31362y;
            if (componentCallbacksC9028o instanceof NavHostFragment) {
                c3663h.f12491a = ((NavHostFragment) componentCallbacksC9028o).getTag();
            }
            this.f41738r1 = c3663h;
            this.f42356p0.setOnNavigationItemReselectedListener(new C2193M(this));
        } else {
            aVar = null;
        }
        View decorView2 = getWindow().getDecorView();
        C19981l.m26524f(decorView2, "getDecorView(...)");
        C2859a.m4707e(decorView2, this);
        int i12 = 0;
        getIntent().getBooleanExtra("KEY_CARRIER_COLD_START", false);
        if (getIntent().getBooleanExtra("KEY_CARRIER_COLD_START", false)) {
            C0767v.m1394e();
            C4599a c4599aM26790c = C20307b.m26790c();
            c4599aM26790c.f15550b = new C11800h(this, i12);
            c4599aM26790c.f15551c = new C11801i();
            c4599aM26790c.m6899b();
            getIntent().removeExtra("intent_destination_id");
        } else {
            if (bundle == null) {
                Intent intent3 = getIntent();
                C19981l.m26524f(intent3, "getIntent(...)");
                obj = (NavigationIntentFragmentRequestCode) ExtensionsKt.m19307m("intent_destination_id", intent3);
                Intent intent4 = getIntent();
                C19981l.m26524f(intent4, "getIntent(...)");
            } else {
                obj = aVar;
            }
            Objects.toString(obj);
        }
        C4873k0 c4873k0 = C11760F.f42404a;
        C9134D lifecycle = this.f63366a;
        C19981l.m26525g(lifecycle, "lifecycle");
        lifecycle.mo12769a(new C11541a());
        if (bundle != null && bundle.getBoolean(f41736w1, false) && this.f41741u1 == null) {
            InterfaceC9131C interfaceC9131CM15814j1 = m15814j1();
            AbstractC20923b.a aVar2 = interfaceC9131CM15814j1 instanceof AbstractC20923b.a ? (AbstractC20923b.a) interfaceC9131CM15814j1 : aVar;
            if (aVar2 != null) {
                AbstractC20923b abstractC20923bMo26120s = m26101O().mo26120s(aVar2);
                this.f41741u1 = abstractC20923bMo26120s;
                if (abstractC20923bMo26120s != null) {
                    abstractC20923bMo26120s.mo26192o((CharSequence) this.f42347J0.getAttributeValue(24, String.class));
                }
            }
        }
        MutableLiveData<Boolean> mutableLiveData = StoreListener.f52561k;
        if (mutableLiveData != null) {
            mutableLiveData.observe(this, new MainContentActivity$sam$androidx_lifecycle_Observer$0(new C4214g1(this, 6)));
        }
        C19422c.f62311a.getClass();
        C19374E0 c19374e0M25780f = C19422c.m25780f();
        Boolean bool = Boolean.TRUE;
        AbstractC4310e.a<Boolean> aVar3 = C19422c.f62295K;
        if (((Boolean) c19374e0M25780f.m25679d(aVar3, bool)).booleanValue()) {
            if (((Boolean) C19422c.m25780f().m25679d(C19422c.f62296L, Boolean.FALSE)).booleanValue()) {
                return;
            }
        }
        ArrayList arrayList4 = new ArrayList(3);
        arrayList4.add(new C11378b.d(getString(R.string.diagnostics_dialog_send_button), new ViewOnClickListenerC11806n()));
        arrayList4.add(new C11378b.d(getString(R.string.diagnostics_dialog_dont_send_button), new ViewOnClickListenerC11807o()));
        arrayList4.add(new C11378b.d(getString(R.string.diagnostics_about), new ViewOnClickListenerC11808p(this)));
        m15648n0(getString(R.string.diagnostics_title), arrayList4, getString(R.string.diagnostics_dialog_text));
        C19422c.m25780f().m25683h(aVar3, bool);
        C19422c.m25780f().m25683h(C19422c.f62296L, bool);
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onDestroy() {
        DownloadService downloadService;
        C23119a c23119a;
        InterfaceC0136b interfaceC0136bRemove;
        C12357a.f44236a.getClass();
        DownloadService.BinderC12354d binderC12354d = C12357a.f44238c;
        if (binderC12354d != null && (downloadService = binderC12354d.f44233f.get()) != null && (c23119a = downloadService.f44217b) != null) {
            ArrayMap<InterfaceC0266b, InterfaceC0136b> arrayMap = c23119a.f77186a;
            if (arrayMap.containsKey(this) && (interfaceC0136bRemove = arrayMap.remove(this)) != null) {
                interfaceC0136bRemove.dispose();
            }
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i10, KeyEvent event) {
        C19981l.m26525g(event, "event");
        if (event.getKeyCode() == 4 && (isFinishing() || m12337M().m12166Q() || m12337M().m12166Q())) {
            return false;
        }
        if (event.getKeyCode() == 24 || event.getKeyCode() == 25) {
            Object systemService = getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                int streamVolume = audioManager.getStreamVolume(3);
                C13635X c13635xM17273a = C13635X.m17273a();
                if (c13635xM17273a != null) {
                    c13635xM17273a.m17274b().setVolume(streamVolume / streamMaxVolume);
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
    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, p609e.ActivityC18198i, android.app.Activity
    public final void onNewIntent(Intent newIntent) {
        C19981l.m26525g(newIntent, "newIntent");
        super.onNewIntent(newIntent);
        newIntent.setExtrasClassLoader(getClassLoader());
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        if (AppleMusicApplication.C10541a.m15195c().f38473H != null) {
            m15959A0(88);
        }
        if (newIntent.getExtras() != null) {
            boolean booleanExtra = newIntent.getBooleanExtra("intent_close_offers_if_subscribed", false);
            C4777a.f15977a.getClass();
            C4777a.m7056j();
            C5033b.m7330f("MainContentActivity", "onNewIntent: closeOffers? " + booleanExtra + ", isSubscribed?" + C4777a.m7056j(), false);
            if (booleanExtra && C4777a.m7056j()) {
                m15635Z();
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
                    C7418a c7418a = C5033b.f17161b;
                    if (c7418a != null) {
                        c7418a.m9859a(5, "MainContentActivity", "MainActivity - Exception when reading serializable from bundle", e10, false);
                    }
                    if (C19422c.m25781g()) {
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
        C19981l.m26525g(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        m15959A0(79);
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onResume() {
        super.onResume();
        Intent intent = getIntent();
        C19981l.m26522d(intent);
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt("intent_fragment_key_id", this.f42356p0.getSelectedItemId());
        outState.putBoolean(f41736w1, this.f41741u1 != null);
        outState.putString("initial_fragment", this.f41738r1.f12493c);
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onStart() {
        super.onStart();
        BottomNavigationView bottomNavigationView = this.f42356p0;
        C9163d0 c9163d0 = this.f41740t1;
        ((NavTabsViewModel) c9163d0.getValue()).getGetBottomTabsLiveData().observe(this, new MainContentActivity$sam$androidx_lifecycle_Observer$0(new C11841e0(bottomNavigationView, 0, this)));
        ((NavTabsViewModel) c9163d0.getValue()).getTabs();
        C9163d0 c9163d1 = new C9163d0(C19965G.f64588a.mo26494b(ExplicitSettingViewModel.class), new C11543c(), new C11542b(), new C11544d());
        Boolean currentExplicitSettingUsed = ((ExplicitSettingViewModel) c9163d1.getValue()).getCurrentExplicitSettingUsed();
        boolean zM25731c = C19404U.m25731c();
        if (currentExplicitSettingUsed == null || !Boolean.valueOf(zM25731c).equals(currentExplicitSettingUsed)) {
            m15966K0(45, Boolean.valueOf(zM25731c));
            ((ExplicitSettingViewModel) c9163d1.getValue()).setCurrentExplicitSettingUsed(zM25731c);
        }
    }

    @Override // p722k.ActivityC19609d, p722k.InterfaceC19610e
    /* JADX INFO: renamed from: p */
    public final void mo15816p(AbstractC20923b actionMode) {
        C19981l.m26525g(actionMode, "actionMode");
        m15966K0(23, Boolean.FALSE);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: y0 */
    public final View mo15807y0() {
        AbstractC22225V abstractC22225V = this.f41737q1;
        if (abstractC22225V != null) {
            return abstractC22225V.f72996Z;
        }
        return null;
    }
}
