package com.apple.android.music.common.activity;

import C3.C0993k;
import I6.P;
import J4.C1483x;
import J4.N0;
import J4.Z;
import J4.r4;
import J4.v4;
import N5.T;
import Nj.C1699g;
import android.animation.ArgbEvaluator;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2910h;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.behavior.StaticCollapsedBottomSheetBehavior;
import com.apple.android.music.common.event.MediaControllerReadyEvent;
import com.apple.android.music.common.event.UpsellEvent;
import com.apple.android.music.events.FuseEvictionAlertCustomMessageEvent;
import com.apple.android.music.events.FuseEvictionAlertEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.model.notifications.Button;
import com.apple.android.music.model.notifications.Payload;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.model.DrmException;
import com.apple.android.music.playback.model.EmptyPlaybackQueueException;
import com.apple.android.music.playback.model.ErrorConditionException;
import com.apple.android.music.playback.model.HTTPErrorException;
import com.apple.android.music.playback.model.MediaPlayerException;
import com.apple.android.music.playback.model.NetworkConnectionDeniedException;
import com.apple.android.music.playback.model.PlaybackQueueReplaceException;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.RadioPlaybackQueueException;
import com.apple.android.music.playback.queue.UtilsKt;
import com.apple.android.music.playback.util.FailedActionException;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.player.L0;
import com.apple.android.music.player.PlayerBottomSheetBehavior;
import com.apple.android.music.player.f1;
import com.apple.android.music.player.fragment.AbstractC3918m;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.player.mediarouter.cast.CastPlaybackNotSupportedException;
import com.apple.android.music.player.mediarouter.cast.CastRemoteErrorException;
import com.apple.android.music.player.mediarouter.cast.ChromecastHelper;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.utils.B0;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.C4166o0;
import com.apple.android.music.utils.K0;
import com.apple.android.music.viewmodel.PlayerActivityViewModel;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import p202ja.C5143u0;
import p202ja.I0;
import p468x2.Q;
import p509z3.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PlayerActivity extends BaseActivity implements p182ia.a.InterfaceC0705a, ia.a.c {

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static m f41235p1;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public m f41236S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public boolean f41237T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public int f41238U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public int f41239V0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public BottomSheetBehavior<FrameLayout> f41243Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public Kh.b.a f41244a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public Hh.i f41245b1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public FrameLayout f41247d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public l f41248e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public k f41249f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public boolean f41250g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public Handler f41251h1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public C3368b f41253j1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public boolean f41255l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public PlayerActivityViewModel f41256m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public Integer f41257n1;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public final MutableLiveData<Integer> f41240W0 = new MutableLiveData<>();

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public final MutableLiveData<Integer> f41241X0 = new MutableLiveData<>();

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public final MutableLiveData<Boolean> f41242Y0 = new MutableLiveData<>();

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public final Ah.a f41246c1 = new Ah.a();

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final c f41252i1 = new c();

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public final d f41254k1 = new d();

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public HashSet f41258o1 = new HashSet(Arrays.asList(2, 3, 4, 7, 6));

    /* JADX INFO: compiled from: MusicApp */
    public class FlatBottomNavigationHolder extends M9.e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final StaticCollapsedBottomSheetBehavior f41259c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final BottomNavigationView f41260d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final View f41261e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final View f41262f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final View f41263g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final androidx.lifecycle.K<Integer> f41264h;

        public FlatBottomNavigationHolder(View view, StaticCollapsedBottomSheetBehavior staticCollapsedBottomSheetBehavior, final PlayerBottomSheetBehavior playerBottomSheetBehavior) {
            this.f41259c = staticCollapsedBottomSheetBehavior;
            this.f12330a = playerBottomSheetBehavior;
            this.f41260d = (BottomNavigationView) view.findViewById(R.id.bottom_navigation);
            this.f41261e = view.findViewById(R.id.bottom_navigation_tabs_frame);
            this.f41262f = view.findViewById(R.id.divider);
            this.f41263g = view.findViewById(R.id.fullscreen_player_fragments_host);
            androidx.lifecycle.K<Integer> k10 = new androidx.lifecycle.K<Integer>() { // from class: com.apple.android.music.common.activity.PlayerActivity.FlatBottomNavigationHolder.1
                @Override // androidx.lifecycle.K
                public void onChanged(Integer num) {
                    if (num != null) {
                        playerBottomSheetBehavior.L(num.intValue() + PlayerActivity.this.getResources().getDimensionPixelSize(R.dimen.miniplayer_height), true);
                    }
                }
            };
            this.f41264h = k10;
            PlayerActivity.this.f41241X0.observe(PlayerActivity.this, k10);
        }

        @Override // M9.e
        public final boolean a() {
            return true;
        }

        @Override // M9.e
        public final void b(float f10) {
            float f11 = this.f12331b * f10;
            this.f41259c.f46094H0 = f11;
            PlayerActivity playerActivity = PlayerActivity.this;
            int iF = com.apple.android.music.utils.F.f(f11, playerActivity.getResources().getColor(R.color.background_color_layer1));
            ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{android.R.attr.state_checked}, new int[0]}, new int[]{com.apple.android.music.utils.F.f(f11, playerActivity.getColor(R.color.color_primary)), com.apple.android.music.utils.F.f(f11, playerActivity.getColor(R.color.secondary_label_color))});
            BottomNavigationView bottomNavigationView = this.f41260d;
            if (bottomNavigationView != null) {
                bottomNavigationView.setBackgroundColor(iF);
                bottomNavigationView.setItemIconTintList(colorStateList);
                bottomNavigationView.setItemTextColor(colorStateList);
            }
            View view = this.f41261e;
            if (view != null) {
                view.setBackgroundColor(iF);
            }
            View view2 = this.f41262f;
            if (view2 != null) {
                view2.setBackgroundColor(com.apple.android.music.utils.F.f(f11, playerActivity.getResources().getColor(R.color.separator_color)));
            }
            View view3 = this.f41263g;
            if (view3.getVisibility() == 0) {
                View viewFindViewById = view3.findViewById(R.id.recycler_view_gradients);
                if (viewFindViewById != null) {
                    viewFindViewById.setTranslationY((1.0f - f10) * viewFindViewById.getHeight());
                }
                view3.setAlpha(Math.max(0.0f, ((float) (Math.log(f10) * 0.25d)) + 1.0f));
            }
        }

        @Override // M9.e
        public final void c(int i10) {
            PlayerActivity playerActivity = PlayerActivity.this;
            if (!playerActivity.getResources().getBoolean(R.bool.draws_under_system_bars) || Build.VERSION.SDK_INT < 35) {
                return;
            }
            if (i10 == 3) {
                if (playerActivity.f41257n1 == null) {
                    playerActivity.f41257n1 = Integer.valueOf(playerActivity.getWindow().getDecorView().getSystemUiVisibility());
                }
                playerActivity.getWindow().getDecorView().setSystemUiVisibility(playerActivity.f41257n1.intValue() & (-8209));
            } else if (i10 == 4 && playerActivity.f41257n1 != null) {
                playerActivity.getWindow().getDecorView().setSystemUiVisibility(playerActivity.f41257n1.intValue());
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class StackedBottomNavigationHolder extends M9.e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final View f41266c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final View f41267d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final View f41268e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f41269f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final androidx.lifecycle.K<Integer> f41270g;

        public StackedBottomNavigationHolder(View view, final PlayerBottomSheetBehavior playerBottomSheetBehavior) {
            this.f41266c = view;
            this.f12330a = playerBottomSheetBehavior;
            this.f41267d = view.findViewById(R.id.bottom_navigation_tabs_frame);
            this.f41268e = view.findViewById(R.id.navigation_tabs_divider);
            this.f41269f = f1.a(PlayerActivity.this);
            androidx.lifecycle.K<Integer> k10 = new androidx.lifecycle.K<Integer>() { // from class: com.apple.android.music.common.activity.PlayerActivity.StackedBottomNavigationHolder.1
                @Override // androidx.lifecycle.K
                public void onChanged(Integer num) {
                    if (num != null) {
                        int dimensionPixelSize = PlayerActivity.this.getResources().getDimensionPixelSize(R.dimen.miniplayer_height);
                        int dimensionPixelSize2 = PlayerActivity.this.getResources().getDimensionPixelSize(R.dimen.navigation_tabs_height);
                        playerBottomSheetBehavior.L(num.intValue() + dimensionPixelSize + dimensionPixelSize2, true);
                    }
                }
            };
            this.f41270g = k10;
            PlayerActivity.this.f41241X0.observe(PlayerActivity.this, k10);
        }

        @Override // M9.e
        public final boolean a() {
            return false;
        }

        @Override // M9.e
        public final void b(float f10) {
            boolean z10;
            float f11 = this.f12331b * f10;
            if (this.f41269f) {
                this.f12330a.getClass();
                this.f41266c.setBackgroundColor(p272n2.a.i(-16777216, Math.round(f11 * 255.0f)));
            }
            View view = this.f41267d;
            PlayerActivity playerActivity = PlayerActivity.this;
            if (view != null) {
                float fExp = 1.0f - ((float) Math.exp(f10 * (-20.0f)));
                MutableLiveData<Integer> mutableLiveData = playerActivity.f41241X0;
                view.setTranslationY(fExp * (view.getHeight() + (mutableLiveData.getValue() != null ? mutableLiveData.getValue().intValue() : 0)));
            }
            ArgbEvaluator argbEvaluator = new ArgbEvaluator();
            View viewFindViewById = playerActivity.findViewById(R.id.bottom_navigation_root_stacked);
            if (viewFindViewById == null) {
                viewFindViewById = playerActivity.findViewById(R.id.bottom_navigation_root_flat);
            }
            if (viewFindViewById != null) {
                View viewFindViewById2 = playerActivity.findViewById(R.id.bottom_navigation_root_stacked);
                if (viewFindViewById2 == null) {
                    viewFindViewById2 = playerActivity.findViewById(R.id.bottom_navigation_root_flat);
                }
                z10 = !viewFindViewById2.getFitsSystemWindows();
            } else {
                z10 = false;
            }
            if (z10 ? f1.a(playerActivity) : false) {
                playerActivity.getWindow().setStatusBarColor(((Integer) argbEvaluator.evaluate((float) Math.exp((f10 - 1.0f) * 5.0f), 0, 0)).intValue());
            }
            if ((playerActivity.getWindow().getDecorView().getSystemUiVisibility() & 514) != 0) {
                playerActivity.getWindow().setNavigationBarColor(((Integer) argbEvaluator.evaluate(Math.min(1.0f - ((float) Math.exp(f10 * (-20.0f))), 0.998f), Integer.valueOf(playerActivity.getColor(R.color.background_color_layer1)), 0)).intValue());
            }
        }

        @Override // M9.e
        public final void c(int i10) {
            PlayerActivity playerActivity = PlayerActivity.this;
            if (playerActivity.getResources().getBoolean(R.bool.draws_under_system_bars)) {
                if (i10 == 3) {
                    if (playerActivity.f41257n1 == null) {
                        playerActivity.f41257n1 = Integer.valueOf(playerActivity.getWindow().getDecorView().getSystemUiVisibility());
                    }
                    playerActivity.getWindow().getDecorView().setSystemUiVisibility(playerActivity.f41257n1.intValue() & (-8209));
                } else if (i10 == 4 && playerActivity.f41257n1 != null) {
                    playerActivity.getWindow().getDecorView().setSystemUiVisibility(playerActivity.f41257n1.intValue());
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41272a;

        static {
            int[] iArr = new int[m.values().length];
            f41272a = iArr;
            try {
                iArr[m.SHOW_MINI_PLAYER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41272a[m.HIDE_PLAYER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41272a[m.EXPAND_PLAYER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41272a[m.COLLAPSE_PLAYER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerActivity playerActivity = PlayerActivity.this;
            if (playerActivity.f41243Z0 != null) {
                playerActivity.f41244a1.c(m.EXPAND_PLAYER);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements InterfaceC2910h {
        public d() {
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onDestroy(androidx.lifecycle.C c10) {
            c10.getLifecycle().d(this);
            PlayerActivity.this.f41253j1 = null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e {
        public e() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements Dh.e<m> {
        public f() {
        }

        @Override // Dh.e
        public final void accept(m mVar) throws Throwable {
            PlayerActivity.this.i1(mVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g extends AppBarLayout.Behavior {
        public g() {
        }

        @Override // Ye.d, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean l(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = PlayerActivity.this.f41243Z0;
            if (bottomSheetBehavior == null || bottomSheetBehavior.f54409n0 != 3) {
                m mVar = PlayerActivity.f41235p1;
                return super.l(coordinatorLayout, appBarLayout, motionEvent);
            }
            m mVar2 = PlayerActivity.f41235p1;
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerActivity playerActivity = PlayerActivity.this;
            PlayerActivity.Y0(playerActivity, playerActivity.getIntent());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Intent f41279a;

        public i(Intent intent) {
            this.f41279a = intent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerActivity.Y0(PlayerActivity.this, this.f41279a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class j implements InterfaceC2910h {
        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onDestroy(androidx.lifecycle.C c10) {
            c10.getLifecycle().d(this);
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onResume(androidx.lifecycle.C c10) {
            c10.getLifecycle().d(this);
            PushNotificationsHandler.showPendingDialogs();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class k implements C1483x.a {

        /* JADX INFO: compiled from: MusicApp */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlayerMainFragment playerMainFragmentZ0;
                PlayerActivity playerActivity = PlayerActivity.this;
                m mVar = PlayerActivity.f41235p1;
                playerActivity.c1(true);
                PlayerMainFragment.l value = playerActivity.Z0().f46642X.getValue();
                PlayerMainFragment.l lVar = PlayerMainFragment.l.QUEUE;
                if (value != lVar && (playerMainFragmentZ0 = playerActivity.Z0()) != null) {
                    playerMainFragmentZ0.s1(lVar, null);
                }
                W7.d.a();
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlayerMainFragment playerMainFragmentZ0;
                PlayerActivity playerActivity = PlayerActivity.this;
                m mVar = PlayerActivity.f41235p1;
                playerActivity.c1(true);
                PlayerMainFragment.l value = playerActivity.Z0().f46642X.getValue();
                PlayerMainFragment.l lVar = PlayerMainFragment.l.QUEUE;
                if (value != lVar && (playerMainFragmentZ0 = playerActivity.Z0()) != null) {
                    playerMainFragmentZ0.s1(lVar, null);
                }
                W7.d.a();
            }
        }

        public k() {
        }

        @Override // J4.B.a
        public final Zf.q<v4> i(J4.B b10, r4 r4Var, Bundle bundle) {
            String str = r4Var.f8990b;
            boolean zEquals = MediaSessionConstants.EVENT_QUEUE_ITEMS_ADDED.equals(str);
            PlayerActivity playerActivity = PlayerActivity.this;
            if (zEquals) {
                int i10 = bundle.getInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_TYPE);
                int i11 = bundle.getInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_CONTAINER_TYPE);
                if (bundle.getInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_NOTIFICATION_MODE) == 2 && i11 != 6) {
                    int iConvertTypesForQueueItemsAdded = UtilsKt.convertTypesForQueueItemsAdded(i11, bundle.getInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_ITEM_TYPE));
                    if (i10 == 3) {
                        W7.d.e(playerActivity.y0(), iConvertTypesForQueueItemsAdded, W7.d.c.PLAY_NEXT, new b());
                    } else if (i10 == 10) {
                        W7.d.e(playerActivity.y0(), iConvertTypesForQueueItemsAdded, W7.d.c.ADDED_TO_QUEUE, new a());
                    }
                }
            } else if (MediaSessionConstants.EVENT_OVERWRITE_CAST_REMOTE_QUEUE.equals(str)) {
                m mVar = PlayerActivity.f41235p1;
                playerActivity.H0(new G8.p(b10, 4));
            } else if (MediaSessionConstants.EVENT_QUEUE_REPLACE_EXCEPTION.equals(str)) {
                PlaybackQueueItemProvider playbackQueueItemProvider = (PlaybackQueueItemProvider) bundle.getParcelable(MediaSessionConstants.ACTION_ARGUMENT_PROVIDER);
                int i12 = bundle.getInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_REPLACE_REMAINING_COUNT);
                if (playbackQueueItemProvider != null) {
                    C3368b c3368b = playerActivity.f41253j1;
                    d dVar = playerActivity.f41254k1;
                    if (c3368b != null) {
                        c3368b.getLifecycle().d(dVar);
                        playerActivity.f41253j1.dismissAllowingStateLoss();
                    }
                    C3368b c3368bS = L0.S(playerActivity, new PlaybackQueueReplaceException(playbackQueueItemProvider, i12));
                    playerActivity.f41253j1 = c3368bS;
                    if (c3368bS != null) {
                        c3368bS.getLifecycle().a(dVar);
                    }
                }
            }
            return F9.i.e(0);
        }

        @Override // J4.B.a
        public final void u(J4.B b10, Bundle bundle) {
            m mVar = PlayerActivity.f41235p1;
            if (bundle.containsKey(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED)) {
                boolean z10 = bundle.getBoolean(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED);
                PlayerActivity.this.M0(new T(this, 5), z10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class l implements z3.F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f41284a;

        public l() {
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0048  */
        public final void i() {
            Surface surfaceK1;
            PlayerActivity playerActivity = PlayerActivity.this;
            if (playerActivity.f41255l1 && this.f41284a) {
                playerActivity.f41255l1 = false;
                ComponentCallbacksC2867o componentCallbacksC2867oD = playerActivity.M().D(R.id.player_sheet_container);
                if (componentCallbacksC2867oD instanceof PlayerMainFragment) {
                    PlayerMainFragment playerMainFragment = (PlayerMainFragment) componentCallbacksC2867oD;
                    if (playerMainFragment.n1()) {
                        surfaceK1 = playerMainFragment.k1();
                    } else {
                        BottomSheetBehavior<View> bottomSheetBehavior = playerMainFragment.f46649c;
                        if ((bottomSheetBehavior != null ? bottomSheetBehavior.f54409n0 : -1) == 1) {
                            surfaceK1 = playerMainFragment.k1();
                        } else {
                            SurfaceTexture surfaceTexture = playerMainFragment.f46651d.f71690a0.f71367k0.getVideoDisplay().getSurfaceTexture();
                            surfaceK1 = surfaceTexture != null ? new Surface(surfaceTexture) : null;
                        }
                    }
                    if (surfaceK1 != null) {
                        playerMainFragment.u1(surfaceK1);
                    }
                } else {
                    m mVar = PlayerActivity.f41235p1;
                    Objects.toString(componentCallbacksC2867oD);
                    new ClassCastException().fillInStackTrace();
                }
                Intent intent = new Intent(playerActivity, (Class<?>) FullScreenVideoActivity.class);
                intent.putExtra("startEnterTransition", R.anim.activity_fade_in);
                intent.putExtra("startExitTransition", R.anim.activity_fade_out);
                int i10 = FullScreenVideoActivity.f47214n0;
                playerActivity.startActivityForResult(intent, R.id.full_screen_video_activity_request_code);
            }
        }

        @Override // z3.F.c
        public final void onEvents(p509z3.F f10, z3.F.b bVar) {
            if (bVar.f86462a.a(4, 5, 1)) {
                boolean z10 = f10.c() != null;
                int playbackState = f10.getPlaybackState();
                PlayerActivity playerActivity = PlayerActivity.this;
                if (z10) {
                    if (playerActivity.f41243Z0 != null && !playerActivity.f41250g1) {
                        playerActivity.f41244a1.c(m.SHOW_MINI_PLAYER);
                    }
                } else if (playerActivity.f41243Z0 != null) {
                    playerActivity.f41244a1.c(m.HIDE_PLAYER);
                }
                if (z10) {
                    this.f41284a = (f10.O().f86692a == 0 || f10.O().f86693b == 0) ? false : true;
                    i();
                } else {
                    this.f41284a = false;
                }
                playerActivity.f41256m1.setAttributeValue(40, Integer.valueOf(f1.b(playbackState, f10.getPlayWhenReady())));
            }
        }

        @Override // z3.F.c
        public final void onMediaMetadataChanged(p509z3.y yVar) {
            m mVar = PlayerActivity.f41235p1;
            PlayerActivity playerActivity = PlayerActivity.this;
            boolean z10 = playerActivity.f41255l1;
            i();
            Bundle bundle = yVar.f87167J;
            if (bundle != null) {
                bundle.getString(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_ID);
                playerActivity.getClass();
                Bundle bundle2 = yVar.f87167J;
                String string = bundle2.getString(MediaSessionConstants.METADATA_KEY_MEDIA_ID);
                long j10 = bundle2.getLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID);
                playerActivity.f41256m1.setAttributeValue(41, string);
                playerActivity.f41256m1.setAttributeValue(39, Long.valueOf(j10));
            }
        }

        @Override // z3.F.c
        public final void onPlayerError(p509z3.D d10) {
            if (d10.getMessage().equals(MediaSessionConstants.EVENT_PLAYBACK_ERROR)) {
                try {
                    MediaPlayerException mediaPlayerException = (MediaPlayerException) d10.getCause();
                    if (mediaPlayerException != null) {
                        PlayerActivity.this.f1(mediaPlayerException);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(B0.t(mediaPlayerException));
                        if (mediaPlayerException.getCause() != null) {
                            arrayList.add(B0.s(mediaPlayerException.getCause()));
                            arrayList.add(mediaPlayerException.getCause().getClass().getCanonicalName());
                        }
                        m mVar = PlayerActivity.f41235p1;
                        C5143u0.m(arrayList);
                    }
                } catch (Exception unused) {
                    m mVar2 = PlayerActivity.f41235p1;
                }
            }
        }

        @Override // z3.F.c
        public final void onVideoSizeChanged(W w) {
            C1483x mediaBrowser = PlayerActivity.this.getMediaBrowser();
            if (mediaBrowser == null || mediaBrowser.c() == null) {
                return;
            }
            this.f41284a = (w.f86692a == 0 || w.f86693b == 0) ? false : true;
            i();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class m {
        private static final /* synthetic */ m[] $VALUES;
        public static final m COLLAPSE_PLAYER;
        public static final m EXPAND_PLAYER;
        public static final m HIDE_PLAYER;
        public static final m SHOW_MINI_PLAYER;

        static {
            m mVar = new m("SHOW_MINI_PLAYER", 0);
            SHOW_MINI_PLAYER = mVar;
            m mVar2 = new m("HIDE_PLAYER", 1);
            HIDE_PLAYER = mVar2;
            m mVar3 = new m("EXPAND_PLAYER", 2);
            EXPAND_PLAYER = mVar3;
            m mVar4 = new m("COLLAPSE_PLAYER", 3);
            COLLAPSE_PLAYER = mVar4;
            $VALUES = new m[]{mVar, mVar2, mVar3, mVar4};
        }

        public m() {
            throw null;
        }

        public static m valueOf(String str) {
            return (m) Enum.valueOf(m.class, str);
        }

        public static m[] values() {
            return (m[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    public static void Y0(PlayerActivity playerActivity, Intent intent) {
        CollectionItemView collectionItemView;
        if (intent == null) {
            intent = playerActivity.getIntent();
        }
        playerActivity.getClass();
        if (intent != null) {
            String str = com.apple.android.music.utils.G.f51109f;
            if (intent.hasExtra(str)) {
                collectionItemView = (CollectionItemView) intent.getExtras().getSerializable(str);
            } else {
                collectionItemView = null;
            }
        } else {
            collectionItemView = null;
        }
        if (collectionItemView != null) {
            intent.removeExtra(com.apple.android.music.utils.G.f51109f);
            if ("*/lyrics/*".equals(intent.getStringExtra("page_type"))) {
                String stringExtra = intent.getStringExtra(com.apple.android.music.utils.G.w);
                C1483x mediaBrowser = playerActivity.getMediaBrowser();
                kotlin.jvm.internal.l.g(mediaBrowser, "mediaBrowser");
                collectionItemView.getId();
                collectionItemView.getTitle();
                C1699g.c(E.a.g(playerActivity), null, null, new C4166o0(playerActivity, stringExtra, mediaBrowser, collectionItemView, null), 3).G(new I.f1(3));
            }
        }
    }

    public static int b1(int i10) {
        int i11;
        int iAbs = Math.abs(i10);
        int i12 = (iAbs >> 24) & 255;
        int i13 = (iAbs >> 16) & 255;
        int i14 = (iAbs >> 8) & 255;
        int i15 = iAbs & 255;
        if (i12 != 0) {
            i11 = 8;
        } else {
            i12 = 0;
            i11 = 0;
        }
        if (i13 != 0) {
            i12 |= i13 << i11;
            i11 += 8;
        }
        if (i14 != 0) {
            i12 |= i14 << i11;
            i11 += 8;
        }
        return i15 != 0 ? (i15 << i11) | i12 : i12;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void E0() {
        if (y0() != null) {
            View viewY0 = y0();
            N0 n10 = new N0(this, 7);
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            x2.E.d.m(viewY0, n10);
        }
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.app_bar_layout);
        if (appBarLayout == null || !(appBarLayout.getLayoutParams() instanceof CoordinatorLayout.f)) {
            return;
        }
        ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).b(new g());
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void L0() {
        super.L0();
        f0 viewModelStore = getViewModelStore();
        e0.c defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(PlayerActivityViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f41256m1 = (PlayerActivityViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final boolean W0(boolean z10) {
        boolean zW0 = super.W0(z10);
        if (zW0) {
            ComponentCallbacksC2867o componentCallbacksC2867oD = M().D(R.id.player_sheet_container);
            if (componentCallbacksC2867oD instanceof PlayerMainFragment) {
                PlayerMainFragment playerMainFragment = (PlayerMainFragment) componentCallbacksC2867oD;
                if (playerMainFragment.isAdded()) {
                    ComponentCallbacksC2867o componentCallbacksC2867oM1 = playerMainFragment.m1();
                    if (componentCallbacksC2867oM1 instanceof AbstractC3918m) {
                        ((AbstractC3918m) componentCallbacksC2867oM1).I1(ChromecastHelper.isChromecastEnabled());
                        return zW0;
                    }
                }
            } else {
                Objects.toString(componentCallbacksC2867oD);
                new ClassCastException().fillInStackTrace();
            }
        }
        return zW0;
    }

    public final PlayerMainFragment Z0() {
        if (!isFinishing() || !M().Q()) {
            androidx.fragment.app.H hM = M();
            if (!hM.f30874I) {
                PlayerMainFragment playerMainFragment = (PlayerMainFragment) hM.D(R.id.player_sheet_container);
                if (playerMainFragment == null) {
                    String str = PlayerMainFragment.f46629g0;
                    Bundle bundle = new Bundle();
                    PlayerMainFragment playerMainFragment2 = new PlayerMainFragment();
                    playerMainFragment2.setArguments(bundle);
                    playerMainFragment = playerMainFragment2;
                }
                if (!playerMainFragment.isAdded()) {
                    C2853a c2853a = new C2853a(hM);
                    c2853a.e(R.id.player_sheet_container, playerMainFragment, null);
                    c2853a.h(true);
                    hM.B();
                }
                return playerMainFragment;
            }
        }
        return null;
    }

    public final boolean a1(boolean... zArr) {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f41243Z0;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.K(false);
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior2 = this.f41243Z0;
            int i10 = bottomSheetBehavior2.f54409n0;
            if ((zArr.length > 0 && zArr[0]) || i10 == 3) {
                bottomSheetBehavior2.M(4);
                return true;
            }
            g1();
        }
        return false;
    }

    public final void c1(boolean... zArr) {
        this.f41250g1 = false;
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f41243Z0;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.K(false);
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior2 = this.f41243Z0;
            int i10 = bottomSheetBehavior2.f54409n0;
            if ((zArr.length > 0 && zArr[0]) || i10 == 4 || i10 == 2) {
                bottomSheetBehavior2.M(3);
            }
            g1();
        }
    }

    public final N8.e d1() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior;
        ComponentCallbacksC2867o componentCallbacksC2867oM1;
        PlayerMainFragment playerMainFragment = (PlayerMainFragment) M().D(R.id.player_sheet_container);
        if (playerMainFragment == null || (bottomSheetBehavior = this.f41243Z0) == null || bottomSheetBehavior.f54409n0 != 3 || (componentCallbacksC2867oM1 = playerMainFragment.m1()) == null || !(componentCallbacksC2867oM1 instanceof AbstractC3918m)) {
            return null;
        }
        return ((AbstractC3918m) componentCallbacksC2867oM1).q1();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    public boolean e0() {
        toString();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f41243Z0;
        if ((bottomSheetBehavior == null || bottomSheetBehavior.f54409n0 != 5) ? a1(new boolean[0]) : false) {
            return true;
        }
        super.e0();
        return false;
    }

    public final FrameLayout e1() {
        if (this.f41247d1 == null) {
            this.f41247d1 = (FrameLayout) findViewById(R.id.player_sheet_container);
        }
        return this.f41247d1;
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    public final void f0() {
        o0(false);
    }

    public final void f1(MediaPlayerException mediaPlayerException) {
        RadioPlaybackQueueException radioPlaybackQueueException;
        int errorCode;
        RadioStation radioStation;
        mediaPlayerException.getType();
        Objects.toString(mediaPlayerException.getCause());
        int type = mediaPlayerException.getType();
        if (type == 1) {
            p144gc.d.d().getClass();
            if (!p144gc.d.f(this)) {
                p144gc.d.j(this, mediaPlayerException.getType(), null);
            }
            if (p144gc.d.e(this) && !C5143u0.a()) {
                p144gc.d.k(this);
            }
            if (mediaPlayerException.getCause() instanceof FailedActionException) {
                C3368b.c cVar = new C3368b.c();
                cVar.f40223a = getString(R.string.radio_error_dialog_title);
                cVar.f40224b = getString(R.string.radio_error_dialog_message);
                l0(cVar);
                return;
            }
            return;
        }
        if (type == 2) {
            Throwable cause = mediaPlayerException.getCause();
            if (cause instanceof DrmException) {
                DrmException drmException = (DrmException) cause;
                int componentErrorCode = drmException.getComponentErrorCode();
                if (componentErrorCode == -42587) {
                    C3368b.c cVar2 = new C3368b.c();
                    cVar2.f40223a = null;
                    cVar2.f40224b = getString(R.string.subscription_drm_expiration_error);
                    l0(cVar2);
                    return;
                }
                if (componentErrorCode != -42017) {
                    C3368b.c cVar3 = new C3368b.c();
                    cVar3.f40223a = getString(R.string.subscription_drm_error_title);
                    cVar3.f40224b = getString(R.string.subscription_drm_error_body, Integer.valueOf(b1(componentErrorCode)));
                    l0(cVar3);
                    return;
                }
                long itemPersistentId = drmException.getItemPersistentId();
                I i10 = new I(this);
                M6.d dVarH = F9.o.h(1, itemPersistentId);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null) {
                    this.f41246c1.c(((com.apple.android.medialibrary.library.a) mediaLibraryD0).C(dVarH, null).l(Wh.a.f25062c).i(p502yh.a.a()).j(new Z(i10, 4), Fh.a.f4432e));
                }
                C3368b.c cVar4 = new C3368b.c();
                cVar4.f40223a = getString(R.string.subscription_drm_error_title);
                cVar4.f40224b = getString(R.string.subscription_drm_error_body, Integer.valueOf(b1(componentErrorCode)));
                l0(cVar4);
                return;
            }
            return;
        }
        if (type != 3) {
            if (type == 5) {
                CastRemoteErrorException castRemoteErrorException = (CastRemoteErrorException) mediaPlayerException.getCause();
                String message = castRemoteErrorException.getMessage();
                C3368b.c cVarD = P.d(new ArrayList(1), new C3368b.d(getString(R.string.ok), null));
                cVarD.f40223a = getString(R.string.chromecast_error_title);
                cVarD.f40224b = message;
                l0(cVarD);
                p080dc.c.c(castRemoteErrorException);
                C5143u0.m(null);
                return;
            }
            if (type == 6) {
                if (((p262mb.b) p262mb.a.f()).h(this)) {
                    HashMap<String, String> mapB = mediaPlayerException.getExtraParams() != null ? J3.B.b("adamId", mediaPlayerException.getExtraParams().get(PlayerConstants.KEY_ITEMID)) : null;
                    K0 k10 = new K0("korAgeVerificationUrl");
                    k10.f51143c = "";
                    k10.f51142b = "";
                    k10.f51144d = mapB;
                    q0(k10);
                } else {
                    C3368b.c cVar5 = new C3368b.c();
                    cVar5.f40223a = getString(R.string.dialog_title_verify_age_offline);
                    cVar5.f40224b = getString(R.string.dialog_message_verify_age_offline);
                    l0(cVar5);
                }
                C5143u0.m(null);
                return;
            }
            if (type == 8) {
                C3368b.c cVar6 = new C3368b.c();
                cVar6.f40223a = getString(R.string.dialog_title_playback_size_limit);
                cVar6.f40224b = getString(R.string.dialog_message_playback_size_limit);
                l0(cVar6);
                return;
            }
            if (type == 14 && (mediaPlayerException.getCause() instanceof FailedActionException)) {
                C3368b.c cVar7 = new C3368b.c();
                cVar7.f40223a = getString(R.string.radio_error_dialog_title);
                cVar7.f40224b = getString(R.string.radio_error_dialog_message);
                l0(cVar7);
                C5143u0.m(null);
                a1(new boolean[0]);
                return;
            }
            return;
        }
        if ((mediaPlayerException.getCause() instanceof EmptyPlaybackQueueException) && !p202ja.L0.d()) {
            C4153i c4153i = C4153i.f51285a;
            C4153i.b bVar = C4153i.b.PLAY;
            C4153i.f51285a.getClass();
            C4153i.D(this, bVar);
            C5143u0.m(null);
            return;
        }
        if (mediaPlayerException.getCause() instanceof NetworkConnectionDeniedException) {
            p144gc.d.d().getClass();
            p144gc.d.e(this);
            C5143u0.a();
            if (!p144gc.d.f(this)) {
                p144gc.d.j(this, mediaPlayerException.getType(), null);
            }
            if (!p144gc.d.e(this) || C5143u0.a()) {
                return;
            }
            p144gc.d.k(this);
            return;
        }
        if (mediaPlayerException.getCause() instanceof CastPlaybackNotSupportedException) {
            if (((CastPlaybackNotSupportedException) mediaPlayerException.getCause()).getReason() == 1) {
                W7.d.f(y0(), W7.d.c.CHROMECAST_ON_CANT_PLAY_MUSIC_VIDEOS, new K(this));
            } else if (((CastPlaybackNotSupportedException) mediaPlayerException.getCause()).getReason() == 2) {
                W7.d.f(y0(), W7.d.c.CHROMECAST_ON_CANT_PLAY_LIVE_RADIO, new K(this));
            } else {
                W7.d.f(y0(), W7.d.c.CHROMECAST_ON_CANT_PLAY_GENERAL, new K(this));
            }
            C5143u0.m(null);
            return;
        }
        if ((mediaPlayerException.getCause() instanceof HTTPErrorException) && ((HTTPErrorException) mediaPlayerException.getCause()).getHttpStatus() == 401) {
            p0(null);
            return;
        }
        if (mediaPlayerException.getCause() != null && (mediaPlayerException.getCause() instanceof ErrorConditionException)) {
            mediaPlayerException.getCause();
            C3368b.c cVar8 = new C3368b.c();
            cVar8.f40223a = getString(R.string.radio_error_dialog_title);
            cVar8.f40224b = getString(R.string.radio_error_dialog_message);
            l0(cVar8);
            C5143u0.m(null);
            return;
        }
        Throwable cause2 = mediaPlayerException.getCause();
        while (true) {
            if (cause2 == null) {
                radioPlaybackQueueException = null;
                break;
            } else {
                if (cause2 instanceof RadioPlaybackQueueException) {
                    radioPlaybackQueueException = (RadioPlaybackQueueException) cause2;
                    break;
                }
                cause2 = cause2.getCause();
            }
        }
        if (radioPlaybackQueueException != null) {
            RadioPlaybackQueueException radioPlaybackQueueException2 = (RadioPlaybackQueueException) mediaPlayerException.getCause().getCause();
            errorCode = radioPlaybackQueueException2.getErrorCode();
            radioStation = radioPlaybackQueueException2.getRadioStation();
        } else {
            errorCode = -1;
            radioStation = null;
        }
        if (errorCode != -1) {
            if (!A.b.g() || errorCode == 140) {
                if (A.b.g()) {
                    Qb.a.f15781a.getClass();
                    if (!Qb.a.j()) {
                        p248lh.b.b().f(new UpsellEvent(radioStation));
                    }
                } else {
                    p0(null);
                    if (!isDestroyed() || !isFinishing()) {
                        p0(null);
                    }
                }
            } else if (errorCode == 125) {
                if (!p202ja.L0.d()) {
                    C4153i c4153i2 = C4153i.f51285a;
                    C4153i.b bVar2 = C4153i.b.PLAY;
                    C4153i.f51285a.getClass();
                    C4153i.D(this, bVar2);
                }
            } else if (errorCode == 141) {
                C3368b.c cVar9 = new C3368b.c();
                cVar9.f40223a = getString(R.string.radio_error_not_available_region);
                cVar9.f40224b = null;
                l0(cVar9);
            } else {
                C3368b.c cVar10 = new C3368b.c();
                cVar10.f40223a = getString(R.string.radio_error_dialog_title);
                cVar10.f40224b = getString(R.string.radio_error_dialog_message);
                l0(cVar10);
            }
        }
        C5143u0.m(null);
    }

    public final void g1() {
        if (this.f41164p0 != null) {
            View viewFindViewById = findViewById(R.id.bottom_navigation_root_stacked);
            if (viewFindViewById == null) {
                viewFindViewById = findViewById(R.id.bottom_navigation_root_flat);
            }
            DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.g.f30584a;
            p338q8.K0 k10 = (p338q8.K0) ViewDataBinding.o(viewFindViewById);
            if (k10 != null) {
                k10.o0(true);
            }
        }
        Boolean bool = Boolean.TRUE;
        MutableLiveData<Boolean> mutableLiveData = this.f41242Y0;
        if (bool.equals(mutableLiveData.getValue())) {
            return;
        }
        mutableLiveData.setValue(bool);
    }

    public final void h1() {
        C3368b.e eVar = C3368b.e.HORIZONTAL;
        String string = getString(R.string.fuse_eviction_alert_title);
        String string2 = getString(R.string.fuse_eviction_alert_desc);
        ArrayList<C3368b.d> arrayList = new ArrayList<>(1);
        C3368b.c cVarD = P.d(arrayList, new C3368b.d(getString(R.string.OK), new a()));
        cVarD.f40223a = string;
        cVarD.f40224b = string2;
        cVarD.f40225c = arrayList;
        cVarD.f40226d = true;
        if (eVar != null) {
            cVarD.f40228f = eVar;
        }
        l0(cVarD);
    }

    public final void i1(m mVar) {
        int i10 = b.f41272a[mVar.ordinal()];
        boolean z10 = true;
        boolean z11 = false;
        if (i10 == 1) {
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f41243Z0;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.K(false);
                BottomSheetBehavior<FrameLayout> bottomSheetBehavior2 = this.f41243Z0;
                int i11 = bottomSheetBehavior2.f54409n0;
                if ((bottomSheetBehavior2.f54396f ? -1 : bottomSheetBehavior2.f54394e) == 0 || i11 == 5) {
                    bottomSheetBehavior2.M(4);
                } else {
                    z10 = false;
                }
                g1();
                z11 = z10;
            }
            if (!z11 && this.f41236S0 != m.HIDE_PLAYER) {
                return;
            }
        } else if (i10 == 2) {
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior3 = this.f41243Z0;
            if (bottomSheetBehavior3 != null) {
                int i12 = bottomSheetBehavior3.f54409n0;
                bottomSheetBehavior3.K(true);
                BottomSheetBehavior<FrameLayout> bottomSheetBehavior4 = this.f41243Z0;
                if ((bottomSheetBehavior4.f54396f ? -1 : bottomSheetBehavior4.f54394e) > 0 && (i12 == 4 || i12 == 2)) {
                    bottomSheetBehavior4.M(5);
                }
                if (this.f41164p0 != null) {
                    View viewFindViewById = findViewById(R.id.bottom_navigation_root_stacked);
                    if (viewFindViewById == null) {
                        viewFindViewById = findViewById(R.id.bottom_navigation_root_flat);
                    }
                    DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.g.f30584a;
                    p338q8.K0 k10 = (p338q8.K0) ViewDataBinding.o(viewFindViewById);
                    if (k10 != null) {
                        k10.o0(false);
                    }
                }
                Boolean bool = Boolean.FALSE;
                MutableLiveData<Boolean> mutableLiveData = this.f41242Y0;
                if (!bool.equals(mutableLiveData.getValue())) {
                    mutableLiveData.setValue(bool);
                }
            }
        } else if (i10 == 3) {
            c1(new boolean[0]);
        } else if (i10 == 4) {
            a1(new boolean[0]);
        }
        this.f41236S0 = mVar;
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    public final void l0(C3368b.c cVar) {
        C5143u0.m(null);
        super.l0(cVar);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, androidx.fragment.app.ActivityC2871t, p089e.i, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == R.id.full_screen_video_activity_request_code) {
            this.f41251h1.removeCallbacks(this.f41252i1);
            if (i11 == R.id.full_screen_video_activity_fuse_slot_eviction) {
                this.f61764a.a(new j());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    @Override // p182ia.a.InterfaceC0705a
    public final void onBrowserConnected(C1483x c1483x) {
        CollectionItemView collectionItemView;
        C3890e c3890e = C3890e.f46359a;
        c1483x.m(c3890e);
        c1483x.Y(c3890e);
        C3890e.E(this.f41248e1);
        C3890e.F(this.f41249f1);
        if (e1() != null) {
            PlayerMainFragment playerMainFragmentZ0 = Z0();
            if (playerMainFragmentZ0 != null) {
                playerMainFragmentZ0.r1();
            }
            this.f41248e1.onMediaMetadataChanged(c1483x.i0());
            this.f41248e1.onEvents(c1483x, f1.c(4));
        } else if (this.f41243Z0 != null) {
            this.f41244a1.c(m.HIDE_PLAYER);
        }
        p248lh.b.b().f(new MediaControllerReadyEvent());
        Intent intent = getIntent();
        if (intent == null) {
            intent = getIntent();
        }
        if (intent != null) {
            String str = com.apple.android.music.utils.G.f51109f;
            if (intent.hasExtra(str)) {
                collectionItemView = (CollectionItemView) intent.getExtras().getSerializable(str);
            } else {
                collectionItemView = null;
            }
        } else {
            collectionItemView = null;
        }
        if (collectionItemView != null) {
            this.f41256m1.notifyPlayActionAvailable(new h());
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p212k.d, android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
        super.onContentChanged();
        FrameLayout frameLayoutE1 = e1();
        if (frameLayoutE1 != null) {
            Z0();
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorD = BottomSheetBehavior.D(frameLayoutE1);
            this.f41243Z0 = bottomSheetBehaviorD;
            bottomSheetBehaviorD.f54375H = true;
            getResources().getDimensionPixelSize(R.dimen.miniplayer_height);
            this.f41243Z0.K(true);
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f41236S0 = (m) bundle.getSerializable("PLAYER_STATE");
        }
        this.f41245b1 = new Kh.b(new e()).e(1L, TimeUnit.SECONDS).i(p502yh.a.a()).j(new f(), new I.W(7));
        this.f41251h1 = new Handler(getMainLooper());
        this.f41248e1 = new l();
        this.f41249f1 = new k();
        p182ia.a.a(this);
        C1483x c1483x = p182ia.a.f59746f;
        if (c1483x == null || !c1483x.f7996c.k()) {
            p182ia.a.b();
        } else {
            onBrowserConnected(getMediaBrowser());
        }
        PlayerActivityViewModel playerActivityViewModel = this.f41256m1;
        Intent intent = getIntent();
        playerActivityViewModel.setAttributeValue(30, Boolean.valueOf((intent == null || !intent.hasExtra("intent_key_automatic_play")) ? false : intent.getExtras().getBoolean("intent_key_automatic_play")));
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onDestroy() {
        p182ia.a.f(this);
        Hh.i iVar = this.f41245b1;
        if (iVar != null && !iVar.e()) {
            Hh.i iVar2 = this.f41245b1;
            iVar2.getClass();
            Eh.b.a(iVar2);
        }
        this.f41246c1.dispose();
        this.f41258o1 = null;
        C3890e.release();
        super.onDestroy();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(FuseEvictionAlertCustomMessageEvent fuseEvictionAlertCustomMessageEvent) {
        Payload payload = fuseEvictionAlertCustomMessageEvent.f43081a;
        if (payload == null) {
            h1();
            return;
        }
        String title = payload.getTitle();
        String text = payload.getText();
        C3368b.e eVar = C3368b.e.HORIZONTAL;
        ArrayList<C3368b.d> arrayList = new ArrayList<>();
        if (payload.getButtons() != null) {
            for (Button button : payload.getButtons()) {
                arrayList.add(new C3368b.d(button.getTitle(), new L(this, button, button.getClientActionDeepLink())));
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

    @Override // com.apple.android.music.common.activity.BaseActivity, p089e.i, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent.getExtras() != null) {
            if (intent.getExtras().containsKey("com.apple.android.music.intent.showfullplayer")) {
                this.f41237T0 = intent.getExtras().getBoolean("com.apple.android.music.intent.showfullplayer", false);
            }
            if (intent.getExtras().containsKey("com.apple.android.music.intent.fullscreenvideo")) {
                this.f41255l1 = intent.getExtras().getBoolean("com.apple.android.music.intent.fullscreenvideo", false);
            }
        }
        if (getMediaBrowser() != null) {
            String str = com.apple.android.music.utils.G.f51109f;
            if ((intent.hasExtra(str) ? (CollectionItemView) intent.getExtras().getSerializable(str) : null) != null) {
                this.f41256m1.notifyPlayActionAvailable(new i(intent));
            }
        }
        if (this.f41237T0) {
            return;
        }
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f41243Z0;
        if (bottomSheetBehavior == null || bottomSheetBehavior.f54409n0 != 5) {
            a1(new boolean[0]);
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onPause() {
        super.onPause();
        f41235p1 = this.f41236S0;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onResume() {
        l lVar;
        super.onResume();
        Intent intent = getIntent();
        if (intent != null && intent.getExtras() != null) {
            if (intent.getExtras().containsKey("com.apple.android.music.intent.showfullplayer")) {
                this.f41237T0 = intent.getExtras().getBoolean("com.apple.android.music.intent.showfullplayer", false);
            }
            if (intent.getExtras().containsKey("com.apple.android.music.intent.fullscreenvideo")) {
                this.f41255l1 = intent.getExtras().getBoolean("com.apple.android.music.intent.fullscreenvideo", false);
            }
        }
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null && (lVar = this.f41248e1) != null) {
            lVar.onMediaMetadataChanged(mediaBrowser.i0());
            this.f41248e1.onEvents(mediaBrowser, f1.c(4));
            p248lh.b.b().f(new MediaControllerReadyEvent());
        }
        if (this.f41237T0) {
            c1(new boolean[0]);
            this.f41237T0 = false;
        }
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable("PLAYER_STATE", this.f41236S0);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStart() {
        ArrayList arrayList;
        PlayerMainFragment playerMainFragmentZ0;
        int i10;
        super.onStart();
        m mVar = f41235p1;
        if (mVar != null) {
            m mVar2 = m.SHOW_MINI_PLAYER;
            m mVar3 = m.EXPAND_PLAYER;
            if (mVar == mVar3 && this.f41236S0 == null) {
                mVar = m.COLLAPSE_PLAYER;
            } else if ((mVar == m.COLLAPSE_PLAYER && this.f41236S0 == m.HIDE_PLAYER) || (mVar2 = this.f41236S0) != null) {
                mVar = mVar2;
            }
            i1(mVar);
            if (mVar == mVar3) {
                i10 = 3;
            } else if (mVar == m.COLLAPSE_PLAYER) {
                i10 = 4;
            } else {
                i10 = mVar == m.HIDE_PLAYER ? 5 : -1;
            }
            FrameLayout frameLayoutE1 = e1();
            if (frameLayoutE1 != null) {
                PlayerBottomSheetBehavior playerBottomSheetBehavior = (PlayerBottomSheetBehavior) BottomSheetBehavior.D(frameLayoutE1);
                if (i10 != -1) {
                    playerBottomSheetBehavior.M(i10);
                }
            }
        }
        C1483x mediaBrowser = getMediaBrowser();
        Objects.toString(mediaBrowser);
        if (mediaBrowser != null) {
            C3890e c3890e = C3890e.f46359a;
            c3890e.onMediaMetadataChanged(mediaBrowser.i0());
            mediaBrowser.m(c3890e);
            mediaBrowser.Y(c3890e);
            C3890e.E(this.f41248e1);
            C3890e.F(this.f41249f1);
            this.f41248e1.onMediaMetadataChanged(mediaBrowser.i0());
            if (e1() != null && (playerMainFragmentZ0 = Z0()) != null) {
                playerMainFragmentZ0.r1();
                View view = playerMainFragmentZ0.getView();
                if (view != null) {
                    view.findViewById(R.id.player_fragments_host).getViewTreeObserver().addOnGlobalLayoutListener(new M(view));
                }
            }
        }
        View viewFindViewById = findViewById(R.id.bottom_navigation_root_flat);
        if (viewFindViewById != null) {
            viewFindViewById.setOnTouchListener(new J(this));
        }
        try {
            if (C5143u0.f60981v) {
                arrayList = new ArrayList();
            } else {
                String strB = I0.b(C5143u0.f60968h);
                ArrayList arrayList2 = new ArrayList();
                if (strB != null && strB.length() != 0) {
                    try {
                        JSONArray jSONArray = new JSONArray(strB);
                        int length = jSONArray.length();
                        for (int i11 = 0; i11 < length; i11++) {
                            arrayList2.add(jSONArray.get(i11).toString());
                        }
                    } catch (JSONException unused) {
                    }
                }
                arrayList = arrayList2;
            }
            if (arrayList.isEmpty()) {
                return;
            }
            arrayList.toString();
            arrayList.size();
            f1(new MediaPlayerException(B0.g((String) arrayList.get(0)).getType(), arrayList.size() > 1 ? B0.i((String) arrayList.get(1), (String) arrayList.get(2)) : null));
        } catch (Exception unused2) {
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStop() {
        super.onStop();
        C3890e.G(this.f41248e1);
        C3890e.H(this.f41249f1);
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p089e.i, android.app.Activity
    public final void startActivityForResult(Intent intent, int i10) {
        String stringExtra = intent.getStringExtra("playActivityFeatureName");
        if (stringExtra == null || stringExtra.isEmpty()) {
            String stringExtra2 = intent.getStringExtra("playActivityFeatureNameSuffix");
            String strConcat = (stringExtra2 == null || stringExtra2.isEmpty()) ? "" : " / ".concat(stringExtra2);
            if (strConcat != null) {
                intent.putExtra("playActivityFeatureName", strConcat);
            }
        }
        if (i10 == R.id.full_screen_video_activity_request_code) {
            this.f41250g1 = true;
            if (this.f41236S0 != m.HIDE_PLAYER) {
                this.f41251h1.postDelayed(this.f41252i1, 1000L);
            }
        }
        super.startActivityForResult(intent, i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        if ((p202ja.B.a() || !r7.f41258o1.contains(java.lang.Integer.valueOf(r0))) != false) goto L46;
     */
    @Override // com.apple.android.music.player.mediarouter.cast.CastSender
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean tryConnectToCast() {
        /*
            r7 = this;
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            r1 = 0
            if (r0 != 0) goto L19
            lh.b r7 = p248lh.b.b()
            com.apple.android.music.common.event.UpsellEvent r0 = new com.apple.android.music.common.event.UpsellEvent
            r0.<init>()
            r7.f(r0)
            return r1
        L19:
            J4.x r0 = r7.getMediaBrowser()
            r2 = 1
            if (r0 == 0) goto Lae
            boolean r3 = r7.f41172x0
            if (r3 != 0) goto Lae
            z3.y r0 = r0.i0()
            android.os.Bundle r0 = r0.f87167J
            if (r0 == 0) goto Lae
            java.lang.String r3 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"
            java.lang.String r3 = r0.getString(r3)
            java.lang.String r4 = "com.apple.android.music.playback.metadata.IS_LIVE_RADIO_STATION"
            boolean r4 = r0.getBoolean(r4)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.METADATA_KEY_STREAM_TYPE"
            int r5 = r0.getInt(r5)
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r6 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.HLS
            int r6 = r6.ordinal()
            if (r5 != r6) goto L48
            r5 = r2
            goto L49
        L48:
            r5 = r1
        L49:
            if (r4 == 0) goto L53
            boolean r3 = com.apple.android.music.playback.queue.radio.LiveRadioConstants.isAppleMusicLiveRadio(r3)
            if (r3 == 0) goto L53
            r3 = r2
            goto L54
        L53:
            r3 = r1
        L54:
            if (r4 != 0) goto L5a
            if (r5 != 0) goto L5a
            r5 = r2
            goto L5b
        L5a:
            r5 = r1
        L5b:
            java.lang.String r6 = "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"
            int r0 = r0.getInt(r6)
            if (r3 != 0) goto L65
            if (r5 == 0) goto L7e
        L65:
            boolean r3 = p202ja.B.a()
            if (r3 != 0) goto L7a
            java.util.HashSet r3 = r7.f41258o1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            boolean r3 = r3.contains(r5)
            if (r3 != 0) goto L78
            goto L7a
        L78:
            r3 = 0
            goto L7b
        L7a:
            r3 = 1
        L7b:
            if (r3 == 0) goto L7e
            goto Lae
        L7e:
            r2 = 2
            r3 = 0
            if (r0 != r2) goto L90
            android.view.View r7 = r7.y0()
            W7.d$c r0 = W7.d.c.CHROMECAST_CANT_PLAY_MUSIC_VIDEOS
            java.lang.String r2 = r0.g(r1, r3)
            W7.d.g(r7, r2, r0, r3, r1)
            return r1
        L90:
            if (r4 == 0) goto La0
            android.view.View r7 = r7.y0()
            W7.d$c r0 = W7.d.c.CHROMECAST_CANT_PLAY_LIVE_RADIO
            java.lang.String r2 = r0.g(r1, r3)
            W7.d.g(r7, r2, r0, r3, r1)
            return r1
        La0:
            android.view.View r7 = r7.y0()
            W7.d$c r0 = W7.d.c.CHROMECAST_CANT_PLAY_GENERAL
            java.lang.String r2 = r0.g(r1, r3)
            W7.d.g(r7, r2, r0, r3, r1)
            return r1
        Lae:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.activity.PlayerActivity.tryConnectToCast():boolean");
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(FuseEvictionAlertEvent fuseEvictionAlertEvent) {
        h1();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }
}
