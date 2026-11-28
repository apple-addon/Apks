package com.apple.android.music.common.activity;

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
import androidx.databinding.C8878g;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.InterfaceC9170h;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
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
import com.apple.android.music.playback.model.PlayerRadioMediaItem;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.RadioPlaybackQueueException;
import com.apple.android.music.playback.queue.UtilsKt;
import com.apple.android.music.playback.queue.radio.LiveRadioConstants;
import com.apple.android.music.playback.util.FailedActionException;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.player.C13653e;
import com.apple.android.music.player.C13658f1;
import com.apple.android.music.player.PlayerBottomSheetBehavior;
import com.apple.android.music.player.fragment.AbstractC13790m;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.player.mediarouter.cast.CastPlaybackNotSupportedException;
import com.apple.android.music.player.mediarouter.cast.CastRemoteErrorException;
import com.apple.android.music.player.mediarouter.cast.ChromecastHelper;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.utils.C15483B0;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15495G;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15578o0;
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
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import org.json.JSONArray;
import org.json.JSONException;
import p000A.C0001b;
import p017Ah.C0135a;
import p047C3.C0532k;
import p083Dh.InterfaceC0873e;
import p087E.C0911a;
import p105Eh.EnumC1101b;
import p118F9.C1363i;
import p118F9.C1369o;
import p126Fh.C1434a;
import p138G8.C1595p;
import p167Hh.C1976i;
import p170I.C2084W;
import p170I.C2109f1;
import p177I6.C2282P;
import p195J3.C2446B;
import p196J4.C2544B;
import p196J4.C2605N0;
import p196J4.C2663Z;
import p196J4.C2775r4;
import p196J4.C2799v4;
import p196J4.C2806x;
import p230Kh.C3321b;
import p259M6.C3651d;
import p262M9.AbstractC3660e;
import p279N5.C3864T;
import p282N8.C3933e;
import p292Nj.C4101g;
import p347Qb.C4777a;
import p465W7.C7422d;
import p475Wh.C7482a;
import p533Zf.InterfaceFutureC8297q;
import p603dc.C18088c;
import p658gc.C18715d;
import p692ia.C19132a;
import p712ja.C19382I0;
import p712ja.C19388L0;
import p712ja.C19465u0;
import p753lh.C20390b;
import p766mb.C20602b;
import p766mb.InterfaceC20601a;
import p771n2.C20727a;
import p829q8.AbstractC22040K0;
import p890u3.C23411d;
import p943x2.C24861E;
import p943x2.C24873Q;
import p979yh.C25431a;
import p987z3.C25703D;
import p987z3.C25721W;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PlayerActivity extends BaseActivity implements C19132a.a, C19132a.c {

    /* JADX INFO: renamed from: p1 */
    public static EnumC11784m f42427p1;

    /* JADX INFO: renamed from: S0 */
    public EnumC11784m f42428S0;

    /* JADX INFO: renamed from: T0 */
    public boolean f42429T0;

    /* JADX INFO: renamed from: U0 */
    public int f42430U0;

    /* JADX INFO: renamed from: V0 */
    public int f42431V0;

    /* JADX INFO: renamed from: Z0 */
    public BottomSheetBehavior<FrameLayout> f42435Z0;

    /* JADX INFO: renamed from: a1 */
    public C3321b.a f42436a1;

    /* JADX INFO: renamed from: b1 */
    public C1976i f42437b1;

    /* JADX INFO: renamed from: d1 */
    public FrameLayout f42439d1;

    /* JADX INFO: renamed from: e1 */
    public C11783l f42440e1;

    /* JADX INFO: renamed from: f1 */
    public C11782k f42441f1;

    /* JADX INFO: renamed from: g1 */
    public boolean f42442g1;

    /* JADX INFO: renamed from: h1 */
    public Handler f42443h1;

    /* JADX INFO: renamed from: j1 */
    public C11378b f42445j1;

    /* JADX INFO: renamed from: l1 */
    public boolean f42447l1;

    /* JADX INFO: renamed from: m1 */
    public PlayerActivityViewModel f42448m1;

    /* JADX INFO: renamed from: n1 */
    public Integer f42449n1;

    /* JADX INFO: renamed from: W0 */
    public final MutableLiveData<Integer> f42432W0 = new MutableLiveData<>();

    /* JADX INFO: renamed from: X0 */
    public final MutableLiveData<Integer> f42433X0 = new MutableLiveData<>();

    /* JADX INFO: renamed from: Y0 */
    public final MutableLiveData<Boolean> f42434Y0 = new MutableLiveData<>();

    /* JADX INFO: renamed from: c1 */
    public final C0135a f42438c1 = new C0135a();

    /* JADX INFO: renamed from: i1 */
    public final RunnableC11774c f42444i1 = new RunnableC11774c();

    /* JADX INFO: renamed from: k1 */
    public final C11775d f42446k1 = new C11775d();

    /* JADX INFO: renamed from: o1 */
    public HashSet f42450o1 = new HashSet(Arrays.asList(2, 3, 4, 7, 6));

    /* JADX INFO: compiled from: MusicApp */
    public class FlatBottomNavigationHolder extends AbstractC3660e {

        /* JADX INFO: renamed from: c */
        public final StaticCollapsedBottomSheetBehavior f42451c;

        /* JADX INFO: renamed from: d */
        public final BottomNavigationView f42452d;

        /* JADX INFO: renamed from: e */
        public final View f42453e;

        /* JADX INFO: renamed from: f */
        public final View f42454f;

        /* JADX INFO: renamed from: g */
        public final View f42455g;

        /* JADX INFO: renamed from: h */
        public final InterfaceC9141K<Integer> f42456h;

        public FlatBottomNavigationHolder(View view, StaticCollapsedBottomSheetBehavior staticCollapsedBottomSheetBehavior, final PlayerBottomSheetBehavior playerBottomSheetBehavior) {
            this.f42451c = staticCollapsedBottomSheetBehavior;
            this.f12482a = playerBottomSheetBehavior;
            this.f42452d = (BottomNavigationView) view.findViewById(R.id.bottom_navigation);
            this.f42453e = view.findViewById(R.id.bottom_navigation_tabs_frame);
            this.f42454f = view.findViewById(R.id.divider);
            this.f42455g = view.findViewById(R.id.fullscreen_player_fragments_host);
            InterfaceC9141K<Integer> interfaceC9141K = new InterfaceC9141K<Integer>() { // from class: com.apple.android.music.common.activity.PlayerActivity.FlatBottomNavigationHolder.1
                @Override // androidx.lifecycle.InterfaceC9141K
                public void onChanged(Integer num) {
                    if (num != null) {
                        playerBottomSheetBehavior.m22238L(num.intValue() + PlayerActivity.this.getResources().getDimensionPixelSize(R.dimen.miniplayer_height), true);
                    }
                }
            };
            this.f42456h = interfaceC9141K;
            PlayerActivity.this.f42433X0.observe(PlayerActivity.this, interfaceC9141K);
        }

        @Override // p262M9.AbstractC3660e
        /* JADX INFO: renamed from: a */
        public final boolean mo5661a() {
            return true;
        }

        @Override // p262M9.AbstractC3660e
        /* JADX INFO: renamed from: b */
        public final void mo5662b(float f10) {
            float f11 = this.f12483b * f10;
            this.f42451c.f47362H0 = f11;
            PlayerActivity playerActivity = PlayerActivity.this;
            int iM19326f = C15493F.m19326f(f11, playerActivity.getResources().getColor(R.color.background_color_layer1));
            ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{android.R.attr.state_checked}, new int[0]}, new int[]{C15493F.m19326f(f11, playerActivity.getColor(R.color.color_primary)), C15493F.m19326f(f11, playerActivity.getColor(R.color.secondary_label_color))});
            BottomNavigationView bottomNavigationView = this.f42452d;
            if (bottomNavigationView != null) {
                bottomNavigationView.setBackgroundColor(iM19326f);
                bottomNavigationView.setItemIconTintList(colorStateList);
                bottomNavigationView.setItemTextColor(colorStateList);
            }
            View view = this.f42453e;
            if (view != null) {
                view.setBackgroundColor(iM19326f);
            }
            View view2 = this.f42454f;
            if (view2 != null) {
                view2.setBackgroundColor(C15493F.m19326f(f11, playerActivity.getResources().getColor(R.color.separator_color)));
            }
            View view3 = this.f42455g;
            if (view3.getVisibility() == 0) {
                View viewFindViewById = view3.findViewById(R.id.recycler_view_gradients);
                if (viewFindViewById != null) {
                    viewFindViewById.setTranslationY((1.0f - f10) * viewFindViewById.getHeight());
                }
                view3.setAlpha(Math.max(0.0f, ((float) (Math.log(f10) * 0.25d)) + 1.0f));
            }
        }

        @Override // p262M9.AbstractC3660e
        /* JADX INFO: renamed from: c */
        public final void mo5663c(int i10) {
            PlayerActivity playerActivity = PlayerActivity.this;
            if (!playerActivity.getResources().getBoolean(R.bool.draws_under_system_bars) || Build.VERSION.SDK_INT < 35) {
                return;
            }
            if (i10 == 3) {
                if (playerActivity.f42449n1 == null) {
                    playerActivity.f42449n1 = Integer.valueOf(playerActivity.getWindow().getDecorView().getSystemUiVisibility());
                }
                playerActivity.getWindow().getDecorView().setSystemUiVisibility(playerActivity.f42449n1.intValue() & (-8209));
            } else if (i10 == 4 && playerActivity.f42449n1 != null) {
                playerActivity.getWindow().getDecorView().setSystemUiVisibility(playerActivity.f42449n1.intValue());
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class StackedBottomNavigationHolder extends AbstractC3660e {

        /* JADX INFO: renamed from: c */
        public final View f42458c;

        /* JADX INFO: renamed from: d */
        public final View f42459d;

        /* JADX INFO: renamed from: e */
        public final View f42460e;

        /* JADX INFO: renamed from: f */
        public final boolean f42461f;

        /* JADX INFO: renamed from: g */
        public final InterfaceC9141K<Integer> f42462g;

        public StackedBottomNavigationHolder(View view, final PlayerBottomSheetBehavior playerBottomSheetBehavior) {
            this.f42458c = view;
            this.f12482a = playerBottomSheetBehavior;
            this.f42459d = view.findViewById(R.id.bottom_navigation_tabs_frame);
            this.f42460e = view.findViewById(R.id.navigation_tabs_divider);
            this.f42461f = C13658f1.m17308a(PlayerActivity.this);
            InterfaceC9141K<Integer> interfaceC9141K = new InterfaceC9141K<Integer>() { // from class: com.apple.android.music.common.activity.PlayerActivity.StackedBottomNavigationHolder.1
                @Override // androidx.lifecycle.InterfaceC9141K
                public void onChanged(Integer num) {
                    if (num != null) {
                        int dimensionPixelSize = PlayerActivity.this.getResources().getDimensionPixelSize(R.dimen.miniplayer_height);
                        int dimensionPixelSize2 = PlayerActivity.this.getResources().getDimensionPixelSize(R.dimen.navigation_tabs_height);
                        playerBottomSheetBehavior.m22238L(num.intValue() + dimensionPixelSize + dimensionPixelSize2, true);
                    }
                }
            };
            this.f42462g = interfaceC9141K;
            PlayerActivity.this.f42433X0.observe(PlayerActivity.this, interfaceC9141K);
        }

        @Override // p262M9.AbstractC3660e
        /* JADX INFO: renamed from: a */
        public final boolean mo5661a() {
            return false;
        }

        @Override // p262M9.AbstractC3660e
        /* JADX INFO: renamed from: b */
        public final void mo5662b(float f10) {
            boolean z10;
            float f11 = this.f12483b * f10;
            if (this.f42461f) {
                this.f12482a.getClass();
                this.f42458c.setBackgroundColor(C20727a.m27293i(-16777216, Math.round(f11 * 255.0f)));
            }
            View view = this.f42459d;
            PlayerActivity playerActivity = PlayerActivity.this;
            if (view != null) {
                float fExp = 1.0f - ((float) Math.exp(f10 * (-20.0f)));
                MutableLiveData<Integer> mutableLiveData = playerActivity.f42433X0;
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
            if (z10 ? C13658f1.m17308a(playerActivity) : false) {
                playerActivity.getWindow().setStatusBarColor(((Integer) argbEvaluator.evaluate((float) Math.exp((f10 - 1.0f) * 5.0f), 0, 0)).intValue());
            }
            if ((playerActivity.getWindow().getDecorView().getSystemUiVisibility() & 514) != 0) {
                playerActivity.getWindow().setNavigationBarColor(((Integer) argbEvaluator.evaluate(Math.min(1.0f - ((float) Math.exp(f10 * (-20.0f))), 0.998f), Integer.valueOf(playerActivity.getColor(R.color.background_color_layer1)), 0)).intValue());
            }
        }

        @Override // p262M9.AbstractC3660e
        /* JADX INFO: renamed from: c */
        public final void mo5663c(int i10) {
            PlayerActivity playerActivity = PlayerActivity.this;
            if (playerActivity.getResources().getBoolean(R.bool.draws_under_system_bars)) {
                if (i10 == 3) {
                    if (playerActivity.f42449n1 == null) {
                        playerActivity.f42449n1 = Integer.valueOf(playerActivity.getWindow().getDecorView().getSystemUiVisibility());
                    }
                    playerActivity.getWindow().getDecorView().setSystemUiVisibility(playerActivity.f42449n1.intValue() & (-8209));
                } else if (i10 == 4 && playerActivity.f42449n1 != null) {
                    playerActivity.getWindow().getDecorView().setSystemUiVisibility(playerActivity.f42449n1.intValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.PlayerActivity$b */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C11773b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f42464a;

        static {
            int[] iArr = new int[EnumC11784m.values().length];
            f42464a = iArr;
            try {
                iArr[EnumC11784m.SHOW_MINI_PLAYER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42464a[EnumC11784m.HIDE_PLAYER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42464a[EnumC11784m.EXPAND_PLAYER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f42464a[EnumC11784m.COLLAPSE_PLAYER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.PlayerActivity$c */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC11774c implements Runnable {
        public RunnableC11774c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerActivity playerActivity = PlayerActivity.this;
            if (playerActivity.f42435Z0 != null) {
                playerActivity.f42436a1.mo3796c(EnumC11784m.EXPAND_PLAYER);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.PlayerActivity$d */
    /* JADX INFO: compiled from: MusicApp */
    public class C11775d implements InterfaceC9170h {
        public C11775d() {
        }

        @Override // androidx.lifecycle.InterfaceC9170h
        public final void onDestroy(InterfaceC9131C interfaceC9131C) {
            interfaceC9131C.getLifecycle().mo12772d(this);
            PlayerActivity.this.f42445j1 = null;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.PlayerActivity$e */
    /* JADX INFO: compiled from: MusicApp */
    public class C11776e {
        public C11776e() {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.PlayerActivity$f */
    /* JADX INFO: compiled from: MusicApp */
    public class C11777f implements InterfaceC0873e<EnumC11784m> {
        public C11777f() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(EnumC11784m enumC11784m) throws Throwable {
            PlayerActivity.this.m15996i1(enumC11784m);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.PlayerActivity$g */
    /* JADX INFO: compiled from: MusicApp */
    public class C11778g extends AppBarLayout.Behavior {
        public C11778g() {
        }

        @Override // p511Ye.AbstractC7986d, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: l */
        public final boolean mo10434l(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = PlayerActivity.this.f42435Z0;
            if (bottomSheetBehavior == null || bottomSheetBehavior.f55859n0 != 3) {
                EnumC11784m enumC11784m = PlayerActivity.f42427p1;
                return super.mo10434l(coordinatorLayout, appBarLayout, motionEvent);
            }
            EnumC11784m enumC11784m2 = PlayerActivity.f42427p1;
            return false;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.PlayerActivity$h */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC11779h implements Runnable {
        public RunnableC11779h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerActivity playerActivity = PlayerActivity.this;
            PlayerActivity.m15986Y0(playerActivity, playerActivity.getIntent());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.PlayerActivity$i */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC11780i implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Intent f42471a;

        public RunnableC11780i(Intent intent) {
            this.f42471a = intent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerActivity.m15986Y0(PlayerActivity.this, this.f42471a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.PlayerActivity$j */
    /* JADX INFO: compiled from: MusicApp */
    public class C11781j implements InterfaceC9170h {
        @Override // androidx.lifecycle.InterfaceC9170h
        public final void onDestroy(InterfaceC9131C interfaceC9131C) {
            interfaceC9131C.getLifecycle().mo12772d(this);
        }

        @Override // androidx.lifecycle.InterfaceC9170h
        public final void onResume(InterfaceC9131C interfaceC9131C) {
            interfaceC9131C.getLifecycle().mo12772d(this);
            PushNotificationsHandler.showPendingDialogs();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.PlayerActivity$k */
    /* JADX INFO: compiled from: MusicApp */
    public class C11782k implements C2806x.a {

        /* JADX INFO: renamed from: com.apple.android.music.common.activity.PlayerActivity$k$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlayerMainFragment playerMainFragmentM15988Z0;
                PlayerActivity playerActivity = PlayerActivity.this;
                EnumC11784m enumC11784m = PlayerActivity.f42427p1;
                playerActivity.m15990c1(true);
                PlayerMainFragment.EnumC13745l value = playerActivity.m15988Z0().f47913X.getValue();
                PlayerMainFragment.EnumC13745l enumC13745l = PlayerMainFragment.EnumC13745l.QUEUE;
                if (value != enumC13745l && (playerMainFragmentM15988Z0 = playerActivity.m15988Z0()) != null) {
                    playerMainFragmentM15988Z0.m17401s1(enumC13745l, null);
                }
                C7422d.m9862a();
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.activity.PlayerActivity$k$b */
        /* JADX INFO: compiled from: MusicApp */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlayerMainFragment playerMainFragmentM15988Z0;
                PlayerActivity playerActivity = PlayerActivity.this;
                EnumC11784m enumC11784m = PlayerActivity.f42427p1;
                playerActivity.m15990c1(true);
                PlayerMainFragment.EnumC13745l value = playerActivity.m15988Z0().f47913X.getValue();
                PlayerMainFragment.EnumC13745l enumC13745l = PlayerMainFragment.EnumC13745l.QUEUE;
                if (value != enumC13745l && (playerMainFragmentM15988Z0 = playerActivity.m15988Z0()) != null) {
                    playerMainFragmentM15988Z0.m17401s1(enumC13745l, null);
                }
                C7422d.m9862a();
            }
        }

        public C11782k() {
        }

        @Override // p196J4.C2544B.a
        /* JADX INFO: renamed from: i */
        public final InterfaceFutureC8297q<C2799v4> mo4140i(C2544B c2544b, C2775r4 c2775r4, Bundle bundle) {
            String str = c2775r4.f9098b;
            boolean zEquals = MediaSessionConstants.EVENT_QUEUE_ITEMS_ADDED.equals(str);
            PlayerActivity playerActivity = PlayerActivity.this;
            if (zEquals) {
                int i10 = bundle.getInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_TYPE);
                int i11 = bundle.getInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_CONTAINER_TYPE);
                if (bundle.getInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_NOTIFICATION_MODE) == 2 && i11 != 6) {
                    int iConvertTypesForQueueItemsAdded = UtilsKt.convertTypesForQueueItemsAdded(i11, bundle.getInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_ITEM_TYPE));
                    if (i10 == 3) {
                        C7422d.m9866e(playerActivity.mo15807y0(), iConvertTypesForQueueItemsAdded, C7422d.c.PLAY_NEXT, new b());
                    } else if (i10 == 10) {
                        C7422d.m9866e(playerActivity.mo15807y0(), iConvertTypesForQueueItemsAdded, C7422d.c.ADDED_TO_QUEUE, new a());
                    }
                }
            } else if (MediaSessionConstants.EVENT_OVERWRITE_CAST_REMOTE_QUEUE.equals(str)) {
                EnumC11784m enumC11784m = PlayerActivity.f42427p1;
                playerActivity.m15963H0(new C1595p(c2544b, 4));
            } else if (MediaSessionConstants.EVENT_QUEUE_REPLACE_EXCEPTION.equals(str)) {
                PlaybackQueueItemProvider playbackQueueItemProvider = (PlaybackQueueItemProvider) bundle.getParcelable(MediaSessionConstants.ACTION_ARGUMENT_PROVIDER);
                int i12 = bundle.getInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_REPLACE_REMAINING_COUNT);
                if (playbackQueueItemProvider != null) {
                    C11378b c11378b = playerActivity.f42445j1;
                    C11775d c11775d = playerActivity.f42446k1;
                    if (c11378b != null) {
                        c11378b.getLifecycle().mo12772d(c11775d);
                        playerActivity.f42445j1.dismissAllowingStateLoss();
                    }
                    C11378b c11378bM17224S = C13606L0.m17224S(playerActivity, new PlaybackQueueReplaceException(playbackQueueItemProvider, i12));
                    playerActivity.f42445j1 = c11378bM17224S;
                    if (c11378bM17224S != null) {
                        c11378bM17224S.getLifecycle().mo12769a(c11775d);
                    }
                }
            }
            return C1363i.m2294e(0);
        }

        @Override // p196J4.C2544B.a
        /* JADX INFO: renamed from: u */
        public final void mo4143u(C2544B c2544b, Bundle bundle) {
            EnumC11784m enumC11784m = PlayerActivity.f42427p1;
            if (bundle.containsKey(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED)) {
                boolean z10 = bundle.getBoolean(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED);
                PlayerActivity.this.m15967M0(new C3864T(this, 5), z10);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.PlayerActivity$l */
    /* JADX INFO: compiled from: MusicApp */
    public class C11783l implements InterfaceC25705F.c {

        /* JADX INFO: renamed from: a */
        public boolean f42476a;

        public C11783l() {
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0048  */
        /* JADX INFO: renamed from: i */
        public final void m15997i() {
            Surface surfaceM17393k1;
            PlayerActivity playerActivity = PlayerActivity.this;
            if (playerActivity.f42447l1 && this.f42476a) {
                playerActivity.f42447l1 = false;
                ComponentCallbacksC9028o componentCallbacksC9028oM12157D = playerActivity.m12337M().m12157D(R.id.player_sheet_container);
                if (componentCallbacksC9028oM12157D instanceof PlayerMainFragment) {
                    PlayerMainFragment playerMainFragment = (PlayerMainFragment) componentCallbacksC9028oM12157D;
                    if (playerMainFragment.m17396n1()) {
                        surfaceM17393k1 = playerMainFragment.m17393k1();
                    } else {
                        BottomSheetBehavior<View> bottomSheetBehavior = playerMainFragment.f47920c;
                        if ((bottomSheetBehavior != null ? bottomSheetBehavior.f55859n0 : -1) == 1) {
                            surfaceM17393k1 = playerMainFragment.m17393k1();
                        } else {
                            SurfaceTexture surfaceTexture = playerMainFragment.f47922d.f73398a0.f73075k0.getVideoDisplay().getSurfaceTexture();
                            surfaceM17393k1 = surfaceTexture != null ? new Surface(surfaceTexture) : null;
                        }
                    }
                    if (surfaceM17393k1 != null) {
                        playerMainFragment.m17403u1(surfaceM17393k1);
                    }
                } else {
                    EnumC11784m enumC11784m = PlayerActivity.f42427p1;
                    Objects.toString(componentCallbacksC9028oM12157D);
                    new ClassCastException().fillInStackTrace();
                }
                Intent intent = new Intent(playerActivity, (Class<?>) FullScreenVideoActivity.class);
                intent.putExtra("startEnterTransition", R.anim.activity_fade_in);
                intent.putExtra("startExitTransition", R.anim.activity_fade_out);
                int i10 = FullScreenVideoActivity.f48494n0;
                playerActivity.startActivityForResult(intent, R.id.full_screen_video_activity_request_code);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onEvents(InterfaceC25705F interfaceC25705F, InterfaceC25705F.b bVar) {
            if (bVar.f88380a.m32148a(4, 5, 1)) {
                boolean z10 = interfaceC25705F.mo4100c() != null;
                int playbackState = interfaceC25705F.getPlaybackState();
                PlayerActivity playerActivity = PlayerActivity.this;
                if (z10) {
                    if (playerActivity.f42435Z0 != null && !playerActivity.f42442g1) {
                        playerActivity.f42436a1.mo3796c(EnumC11784m.SHOW_MINI_PLAYER);
                    }
                } else if (playerActivity.f42435Z0 != null) {
                    playerActivity.f42436a1.mo3796c(EnumC11784m.HIDE_PLAYER);
                }
                if (z10) {
                    this.f42476a = (interfaceC25705F.mo4084O().f88618a == 0 || interfaceC25705F.mo4084O().f88619b == 0) ? false : true;
                    m15997i();
                } else {
                    this.f42476a = false;
                }
                playerActivity.f42448m1.setAttributeValue(40, Integer.valueOf(C13658f1.m17309b(playbackState, interfaceC25705F.getPlayWhenReady())));
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onMediaMetadataChanged(C25746y c25746y) {
            EnumC11784m enumC11784m = PlayerActivity.f42427p1;
            PlayerActivity playerActivity = PlayerActivity.this;
            boolean z10 = playerActivity.f42447l1;
            m15997i();
            Bundle bundle = c25746y.f89108J;
            if (bundle != null) {
                bundle.getString(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_ID);
                playerActivity.getClass();
                Bundle bundle2 = c25746y.f89108J;
                String string = bundle2.getString(MediaSessionConstants.METADATA_KEY_MEDIA_ID);
                long j10 = bundle2.getLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID);
                playerActivity.f42448m1.setAttributeValue(41, string);
                playerActivity.f42448m1.setAttributeValue(39, Long.valueOf(j10));
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPlayerError(C25703D c25703d) {
            if (c25703d.getMessage().equals(MediaSessionConstants.EVENT_PLAYBACK_ERROR)) {
                try {
                    MediaPlayerException mediaPlayerException = (MediaPlayerException) c25703d.getCause();
                    if (mediaPlayerException != null) {
                        PlayerActivity.this.m15993f1(mediaPlayerException);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(C15483B0.m19289t(mediaPlayerException));
                        if (mediaPlayerException.getCause() != null) {
                            arrayList.add(C15483B0.m19288s(mediaPlayerException.getCause()));
                            arrayList.add(mediaPlayerException.getCause().getClass().getCanonicalName());
                        }
                        EnumC11784m enumC11784m = PlayerActivity.f42427p1;
                        C19465u0.m25831m(arrayList);
                    }
                } catch (Exception unused) {
                    EnumC11784m enumC11784m2 = PlayerActivity.f42427p1;
                }
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onVideoSizeChanged(C25721W c25721w) {
            C2806x mediaBrowser = PlayerActivity.this.getMediaBrowser();
            if (mediaBrowser == null || mediaBrowser.mo4100c() == null) {
                return;
            }
            this.f42476a = (c25721w.f88618a == 0 || c25721w.f88619b == 0) ? false : true;
            m15997i();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.common.activity.PlayerActivity$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC11784m {
        private static final /* synthetic */ EnumC11784m[] $VALUES;
        public static final EnumC11784m COLLAPSE_PLAYER;
        public static final EnumC11784m EXPAND_PLAYER;
        public static final EnumC11784m HIDE_PLAYER;
        public static final EnumC11784m SHOW_MINI_PLAYER;

        static {
            EnumC11784m enumC11784m = new EnumC11784m("SHOW_MINI_PLAYER", 0);
            SHOW_MINI_PLAYER = enumC11784m;
            EnumC11784m enumC11784m2 = new EnumC11784m("HIDE_PLAYER", 1);
            HIDE_PLAYER = enumC11784m2;
            EnumC11784m enumC11784m3 = new EnumC11784m("EXPAND_PLAYER", 2);
            EXPAND_PLAYER = enumC11784m3;
            EnumC11784m enumC11784m4 = new EnumC11784m("COLLAPSE_PLAYER", 3);
            COLLAPSE_PLAYER = enumC11784m4;
            $VALUES = new EnumC11784m[]{enumC11784m, enumC11784m2, enumC11784m3, enumC11784m4};
        }

        public EnumC11784m() {
            throw null;
        }

        public static EnumC11784m valueOf(String str) {
            return (EnumC11784m) Enum.valueOf(EnumC11784m.class, str);
        }

        public static EnumC11784m[] values() {
            return (EnumC11784m[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX INFO: renamed from: Y0 */
    public static void m15986Y0(PlayerActivity playerActivity, Intent intent) {
        CollectionItemView collectionItemView;
        if (intent == null) {
            intent = playerActivity.getIntent();
        }
        playerActivity.getClass();
        if (intent != null) {
            String str = C15495G.f52487f;
            if (intent.hasExtra(str)) {
                collectionItemView = (CollectionItemView) intent.getExtras().getSerializable(str);
            } else {
                collectionItemView = null;
            }
        } else {
            collectionItemView = null;
        }
        if (collectionItemView != null) {
            intent.removeExtra(C15495G.f52487f);
            if ("*/lyrics/*".equals(intent.getStringExtra("page_type"))) {
                String stringExtra = intent.getStringExtra(C15495G.f52504w);
                C2806x mediaBrowser = playerActivity.getMediaBrowser();
                C19981l.m26525g(mediaBrowser, "mediaBrowser");
                collectionItemView.getId();
                collectionItemView.getTitle();
                C4101g.m6221c(C0911a.m1575g(playerActivity), null, null, new C15578o0(playerActivity, stringExtra, mediaBrowser, collectionItemView, null), 3).mo6129G(new C2109f1(3));
            }
        }
    }

    /* JADX INFO: renamed from: b1 */
    public static int m15987b1(int i10) {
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
    /* JADX INFO: renamed from: E0 */
    public void mo15810E0() {
        if (mo15807y0() != null) {
            View viewMo15807y0 = mo15807y0();
            C2605N0 c2605n0 = new C2605N0(this, 7);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.d.m30944m(viewMo15807y0, c2605n0);
        }
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.app_bar_layout);
        if (appBarLayout == null || !(appBarLayout.getLayoutParams() instanceof CoordinatorLayout.C8847f)) {
            return;
        }
        ((CoordinatorLayout.C8847f) appBarLayout.getLayoutParams()).m11628b(new C11778g());
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: L0 */
    public void mo15811L0() {
        super.mo15811L0();
        C9167f0 viewModelStore = getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(PlayerActivityViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f42448m1 = (PlayerActivityViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: W0 */
    public final boolean mo15976W0(boolean z10) {
        boolean zMo15976W0 = super.mo15976W0(z10);
        if (zMo15976W0) {
            ComponentCallbacksC9028o componentCallbacksC9028oM12157D = m12337M().m12157D(R.id.player_sheet_container);
            if (componentCallbacksC9028oM12157D instanceof PlayerMainFragment) {
                PlayerMainFragment playerMainFragment = (PlayerMainFragment) componentCallbacksC9028oM12157D;
                if (playerMainFragment.isAdded()) {
                    ComponentCallbacksC9028o componentCallbacksC9028oM17395m1 = playerMainFragment.m17395m1();
                    if (componentCallbacksC9028oM17395m1 instanceof AbstractC13790m) {
                        ((AbstractC13790m) componentCallbacksC9028oM17395m1).m17440I1(ChromecastHelper.isChromecastEnabled());
                        return zMo15976W0;
                    }
                }
            } else {
                Objects.toString(componentCallbacksC9028oM12157D);
                new ClassCastException().fillInStackTrace();
            }
        }
        return zMo15976W0;
    }

    /* JADX INFO: renamed from: Z0 */
    public final PlayerMainFragment m15988Z0() {
        if (!isFinishing() || !m12337M().m12166Q()) {
            C8990H c8990hM12337M = m12337M();
            if (!c8990hM12337M.f31331I) {
                PlayerMainFragment playerMainFragment = (PlayerMainFragment) c8990hM12337M.m12157D(R.id.player_sheet_container);
                if (playerMainFragment == null) {
                    String str = PlayerMainFragment.f47900g0;
                    Bundle bundle = new Bundle();
                    PlayerMainFragment playerMainFragment2 = new PlayerMainFragment();
                    playerMainFragment2.setArguments(bundle);
                    playerMainFragment = playerMainFragment2;
                }
                if (!playerMainFragment.isAdded()) {
                    C9008a c9008a = new C9008a(c8990hM12337M);
                    c9008a.m12269e(R.id.player_sheet_container, playerMainFragment, null);
                    c9008a.m12297h(true);
                    c8990hM12337M.m12155B();
                }
                return playerMainFragment;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a1 */
    public final boolean m15989a1(boolean... zArr) {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f42435Z0;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.m22237K(false);
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior2 = this.f42435Z0;
            int i10 = bottomSheetBehavior2.f55859n0;
            if ((zArr.length > 0 && zArr[0]) || i10 == 3) {
                bottomSheetBehavior2.m22239M(4);
                return true;
            }
            m15994g1();
        }
        return false;
    }

    /* JADX INFO: renamed from: c1 */
    public final void m15990c1(boolean... zArr) {
        this.f42442g1 = false;
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f42435Z0;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.m22237K(false);
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior2 = this.f42435Z0;
            int i10 = bottomSheetBehavior2.f55859n0;
            if ((zArr.length > 0 && zArr[0]) || i10 == 4 || i10 == 2) {
                bottomSheetBehavior2.m22239M(3);
            }
            m15994g1();
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final C3933e m15991d1() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior;
        ComponentCallbacksC9028o componentCallbacksC9028oM17395m1;
        PlayerMainFragment playerMainFragment = (PlayerMainFragment) m12337M().m12157D(R.id.player_sheet_container);
        if (playerMainFragment == null || (bottomSheetBehavior = this.f42435Z0) == null || bottomSheetBehavior.f55859n0 != 3 || (componentCallbacksC9028oM17395m1 = playerMainFragment.m17395m1()) == null || !(componentCallbacksC9028oM17395m1 instanceof AbstractC13790m)) {
            return null;
        }
        return ((AbstractC13790m) componentCallbacksC9028oM17395m1).mo17347q1();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: e0 */
    public boolean mo15640e0() {
        toString();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f42435Z0;
        if ((bottomSheetBehavior == null || bottomSheetBehavior.f55859n0 != 5) ? m15989a1(new boolean[0]) : false) {
            return true;
        }
        super.mo15640e0();
        return false;
    }

    /* JADX INFO: renamed from: e1 */
    public final FrameLayout m15992e1() {
        if (this.f42439d1 == null) {
            this.f42439d1 = (FrameLayout) findViewById(R.id.player_sheet_container);
        }
        return this.f42439d1;
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: f0 */
    public final void mo15641f0() {
        m15649o0(false);
    }

    /* JADX INFO: renamed from: f1 */
    public final void m15993f1(MediaPlayerException mediaPlayerException) {
        RadioPlaybackQueueException radioPlaybackQueueException;
        int errorCode;
        RadioStation radioStation;
        mediaPlayerException.getType();
        Objects.toString(mediaPlayerException.getCause());
        int type = mediaPlayerException.getType();
        if (type == 1) {
            C18715d.m24829d().getClass();
            if (!C18715d.m24831f(this)) {
                C18715d.m24835j(this, mediaPlayerException.getType(), null);
            }
            if (C18715d.m24830e(this) && !C19465u0.m25819a()) {
                C18715d.m24836k(this);
            }
            if (mediaPlayerException.getCause() instanceof FailedActionException) {
                C11378b.c cVar = new C11378b.c();
                cVar.f41406a = getString(R.string.radio_error_dialog_title);
                cVar.f41407b = getString(R.string.radio_error_dialog_message);
                mo15647l0(cVar);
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
                    C11378b.c cVar2 = new C11378b.c();
                    cVar2.f41406a = null;
                    cVar2.f41407b = getString(R.string.subscription_drm_expiration_error);
                    mo15647l0(cVar2);
                    return;
                }
                if (componentErrorCode != -42017) {
                    C11378b.c cVar3 = new C11378b.c();
                    cVar3.f41406a = getString(R.string.subscription_drm_error_title);
                    cVar3.f41407b = getString(R.string.subscription_drm_error_body, Integer.valueOf(m15987b1(componentErrorCode)));
                    mo15647l0(cVar3);
                    return;
                }
                long itemPersistentId = drmException.getItemPersistentId();
                C11763I c11763i = new C11763I(this);
                C3651d c3651dM2311h = C1369o.m2311h(1, itemPersistentId);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null) {
                    this.f42438c1.mo316c(((C10503a) mediaLibraryM15114d0).mo15063C(c3651dM2311h, null).m32296l(C7482a.f25399c).m32294i(C25431a.m31570a()).m32295j(new C2663Z(c11763i, 4), C1434a.f4452e));
                }
                C11378b.c cVar4 = new C11378b.c();
                cVar4.f41406a = getString(R.string.subscription_drm_error_title);
                cVar4.f41407b = getString(R.string.subscription_drm_error_body, Integer.valueOf(m15987b1(componentErrorCode)));
                mo15647l0(cVar4);
                return;
            }
            return;
        }
        if (type != 3) {
            if (type == 5) {
                CastRemoteErrorException castRemoteErrorException = (CastRemoteErrorException) mediaPlayerException.getCause();
                String message = castRemoteErrorException.getMessage();
                C11378b.c cVarM3638d = C2282P.m3638d(new ArrayList(1), new C11378b.d(getString(R.string.ok), null));
                cVarM3638d.f41406a = getString(R.string.chromecast_error_title);
                cVarM3638d.f41407b = message;
                mo15647l0(cVarM3638d);
                C18088c.m24076c(castRemoteErrorException);
                C19465u0.m25831m(null);
                return;
            }
            if (type == 6) {
                if (((C20602b) InterfaceC20601a.m27159f()).mo27165h(this)) {
                    HashMap<String, String> mapM3848b = mediaPlayerException.getExtraParams() != null ? C2446B.m3848b("adamId", mediaPlayerException.getExtraParams().get(PlayerConstants.KEY_ITEMID)) : null;
                    C15504K0 c15504k0 = new C15504K0("korAgeVerificationUrl");
                    c15504k0.f52523c = "";
                    c15504k0.f52522b = "";
                    c15504k0.f52524d = mapM3848b;
                    mo15651q0(c15504k0);
                } else {
                    C11378b.c cVar5 = new C11378b.c();
                    cVar5.f41406a = getString(R.string.dialog_title_verify_age_offline);
                    cVar5.f41407b = getString(R.string.dialog_message_verify_age_offline);
                    mo15647l0(cVar5);
                }
                C19465u0.m25831m(null);
                return;
            }
            if (type == 8) {
                C11378b.c cVar6 = new C11378b.c();
                cVar6.f41406a = getString(R.string.dialog_title_playback_size_limit);
                cVar6.f41407b = getString(R.string.dialog_message_playback_size_limit);
                mo15647l0(cVar6);
                return;
            }
            if (type == 14 && (mediaPlayerException.getCause() instanceof FailedActionException)) {
                C11378b.c cVar7 = new C11378b.c();
                cVar7.f41406a = getString(R.string.radio_error_dialog_title);
                cVar7.f41407b = getString(R.string.radio_error_dialog_message);
                mo15647l0(cVar7);
                C19465u0.m25831m(null);
                m15989a1(new boolean[0]);
                return;
            }
            return;
        }
        if ((mediaPlayerException.getCause() instanceof EmptyPlaybackQueueException) && !C19388L0.m25697d()) {
            C15564i c15564i = C15564i.f52666a;
            C15564i.b bVar = C15564i.b.PLAY;
            C15564i.f52666a.getClass();
            C15564i.m19415D(this, bVar);
            C19465u0.m25831m(null);
            return;
        }
        if (mediaPlayerException.getCause() instanceof NetworkConnectionDeniedException) {
            C18715d.m24829d().getClass();
            C18715d.m24830e(this);
            C19465u0.m25819a();
            if (!C18715d.m24831f(this)) {
                C18715d.m24835j(this, mediaPlayerException.getType(), null);
            }
            if (!C18715d.m24830e(this) || C19465u0.m25819a()) {
                return;
            }
            C18715d.m24836k(this);
            return;
        }
        if (mediaPlayerException.getCause() instanceof CastPlaybackNotSupportedException) {
            if (((CastPlaybackNotSupportedException) mediaPlayerException.getCause()).getReason() == 1) {
                C7422d.m9867f(mo15807y0(), C7422d.c.CHROMECAST_ON_CANT_PLAY_MUSIC_VIDEOS, new ViewOnClickListenerC11765K(this));
            } else if (((CastPlaybackNotSupportedException) mediaPlayerException.getCause()).getReason() == 2) {
                C7422d.m9867f(mo15807y0(), C7422d.c.CHROMECAST_ON_CANT_PLAY_LIVE_RADIO, new ViewOnClickListenerC11765K(this));
            } else {
                C7422d.m9867f(mo15807y0(), C7422d.c.CHROMECAST_ON_CANT_PLAY_GENERAL, new ViewOnClickListenerC11765K(this));
            }
            C19465u0.m25831m(null);
            return;
        }
        if ((mediaPlayerException.getCause() instanceof HTTPErrorException) && ((HTTPErrorException) mediaPlayerException.getCause()).getHttpStatus() == 401) {
            m15650p0(null);
            return;
        }
        if (mediaPlayerException.getCause() != null && (mediaPlayerException.getCause() instanceof ErrorConditionException)) {
            mediaPlayerException.getCause();
            C11378b.c cVar8 = new C11378b.c();
            cVar8.f41406a = getString(R.string.radio_error_dialog_title);
            cVar8.f41407b = getString(R.string.radio_error_dialog_message);
            mo15647l0(cVar8);
            C19465u0.m25831m(null);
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
            if (!C0001b.m7g() || errorCode == 140) {
                if (C0001b.m7g()) {
                    C4777a.f15977a.getClass();
                    if (!C4777a.m7056j()) {
                        C20390b.m26863b().m26867f(new UpsellEvent(radioStation));
                    }
                } else {
                    m15650p0(null);
                    if (!isDestroyed() || !isFinishing()) {
                        m15650p0(null);
                    }
                }
            } else if (errorCode == 125) {
                if (!C19388L0.m25697d()) {
                    C15564i c15564i2 = C15564i.f52666a;
                    C15564i.b bVar2 = C15564i.b.PLAY;
                    C15564i.f52666a.getClass();
                    C15564i.m19415D(this, bVar2);
                }
            } else if (errorCode == 141) {
                C11378b.c cVar9 = new C11378b.c();
                cVar9.f41406a = getString(R.string.radio_error_not_available_region);
                cVar9.f41407b = null;
                mo15647l0(cVar9);
            } else {
                C11378b.c cVar10 = new C11378b.c();
                cVar10.f41406a = getString(R.string.radio_error_dialog_title);
                cVar10.f41407b = getString(R.string.radio_error_dialog_message);
                mo15647l0(cVar10);
            }
        }
        C19465u0.m25831m(null);
    }

    /* JADX INFO: renamed from: g1 */
    public final void m15994g1() {
        if (this.f42356p0 != null) {
            View viewFindViewById = findViewById(R.id.bottom_navigation_root_stacked);
            if (viewFindViewById == null) {
                viewFindViewById = findViewById(R.id.bottom_navigation_root_flat);
            }
            DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
            AbstractC22040K0 abstractC22040K0 = (AbstractC22040K0) ViewDataBinding.m11676o(viewFindViewById);
            if (abstractC22040K0 != null) {
                abstractC22040K0.mo28662o0(true);
            }
        }
        Boolean bool = Boolean.TRUE;
        MutableLiveData<Boolean> mutableLiveData = this.f42434Y0;
        if (bool.equals(mutableLiveData.getValue())) {
            return;
        }
        mutableLiveData.setValue(bool);
    }

    /* JADX INFO: renamed from: h1 */
    public final void m15995h1() {
        C11378b.e eVar = C11378b.e.HORIZONTAL;
        String string = getString(R.string.fuse_eviction_alert_title);
        String string2 = getString(R.string.fuse_eviction_alert_desc);
        ArrayList<C11378b.d> arrayList = new ArrayList<>(1);
        C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(getString(R.string.OK), new ViewOnClickListenerC11772a()));
        cVarM3638d.f41406a = string;
        cVarM3638d.f41407b = string2;
        cVarM3638d.f41408c = arrayList;
        cVarM3638d.f41409d = true;
        if (eVar != null) {
            cVarM3638d.f41411f = eVar;
        }
        mo15647l0(cVarM3638d);
    }

    /* JADX INFO: renamed from: i1 */
    public final void m15996i1(EnumC11784m enumC11784m) {
        int i10 = C11773b.f42464a[enumC11784m.ordinal()];
        boolean z10 = true;
        boolean z11 = false;
        if (i10 == 1) {
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f42435Z0;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.m22237K(false);
                BottomSheetBehavior<FrameLayout> bottomSheetBehavior2 = this.f42435Z0;
                int i11 = bottomSheetBehavior2.f55859n0;
                if ((bottomSheetBehavior2.f55845f ? -1 : bottomSheetBehavior2.f55843e) == 0 || i11 == 5) {
                    bottomSheetBehavior2.m22239M(4);
                } else {
                    z10 = false;
                }
                m15994g1();
                z11 = z10;
            }
            if (!z11 && this.f42428S0 != EnumC11784m.HIDE_PLAYER) {
                return;
            }
        } else if (i10 == 2) {
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior3 = this.f42435Z0;
            if (bottomSheetBehavior3 != null) {
                int i12 = bottomSheetBehavior3.f55859n0;
                bottomSheetBehavior3.m22237K(true);
                BottomSheetBehavior<FrameLayout> bottomSheetBehavior4 = this.f42435Z0;
                if ((bottomSheetBehavior4.f55845f ? -1 : bottomSheetBehavior4.f55843e) > 0 && (i12 == 4 || i12 == 2)) {
                    bottomSheetBehavior4.m22239M(5);
                }
                if (this.f42356p0 != null) {
                    View viewFindViewById = findViewById(R.id.bottom_navigation_root_stacked);
                    if (viewFindViewById == null) {
                        viewFindViewById = findViewById(R.id.bottom_navigation_root_flat);
                    }
                    DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
                    AbstractC22040K0 abstractC22040K0 = (AbstractC22040K0) ViewDataBinding.m11676o(viewFindViewById);
                    if (abstractC22040K0 != null) {
                        abstractC22040K0.mo28662o0(false);
                    }
                }
                Boolean bool = Boolean.FALSE;
                MutableLiveData<Boolean> mutableLiveData = this.f42434Y0;
                if (!bool.equals(mutableLiveData.getValue())) {
                    mutableLiveData.setValue(bool);
                }
            }
        } else if (i10 == 3) {
            m15990c1(new boolean[0]);
        } else if (i10 == 4) {
            m15989a1(new boolean[0]);
        }
        this.f42428S0 = enumC11784m;
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: l0 */
    public final void mo15647l0(C11378b.c cVar) {
        C19465u0.m25831m(null);
        super.mo15647l0(cVar);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == R.id.full_screen_video_activity_request_code) {
            this.f42443h1.removeCallbacks(this.f42444i1);
            if (i11 == R.id.full_screen_video_activity_fuse_slot_eviction) {
                this.f63366a.mo12769a(new C11781j());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    @Override // p692ia.C19132a.a
    public final void onBrowserConnected(C2806x c2806x) {
        CollectionItemView collectionItemView;
        C13653e c13653e = C13653e.f47630a;
        c2806x.mo4120m(c13653e);
        c2806x.mo4094Y(c13653e);
        C13653e.m17282E(this.f42440e1);
        C13653e.m17283F(this.f42441f1);
        if (m15992e1() != null) {
            PlayerMainFragment playerMainFragmentM15988Z0 = m15988Z0();
            if (playerMainFragmentM15988Z0 != null) {
                playerMainFragmentM15988Z0.m17400r1();
            }
            this.f42440e1.onMediaMetadataChanged(c2806x.mo4113i0());
            this.f42440e1.onEvents(c2806x, C13658f1.m17310c(4));
        } else if (this.f42435Z0 != null) {
            this.f42436a1.mo3796c(EnumC11784m.HIDE_PLAYER);
        }
        C20390b.m26863b().m26867f(new MediaControllerReadyEvent());
        Intent intent = getIntent();
        if (intent == null) {
            intent = getIntent();
        }
        if (intent != null) {
            String str = C15495G.f52487f;
            if (intent.hasExtra(str)) {
                collectionItemView = (CollectionItemView) intent.getExtras().getSerializable(str);
            } else {
                collectionItemView = null;
            }
        } else {
            collectionItemView = null;
        }
        if (collectionItemView != null) {
            this.f42448m1.notifyPlayActionAvailable(new RunnableC11779h());
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p722k.ActivityC19609d, android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
        super.onContentChanged();
        FrameLayout frameLayoutM15992e1 = m15992e1();
        if (frameLayoutM15992e1 != null) {
            m15988Z0();
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorM22228D = BottomSheetBehavior.m22228D(frameLayoutM15992e1);
            this.f42435Z0 = bottomSheetBehaviorM22228D;
            bottomSheetBehaviorM22228D.f55824H = true;
            getResources().getDimensionPixelSize(R.dimen.miniplayer_height);
            this.f42435Z0.m22237K(true);
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.ActivityC11278p, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f42428S0 = (EnumC11784m) bundle.getSerializable("PLAYER_STATE");
        }
        this.f42437b1 = new C3321b(new C11776e()).m32275e(1L, TimeUnit.SECONDS).m32278i(C25431a.m31570a()).m32279j(new C11777f(), new C2084W(7));
        this.f42443h1 = new Handler(getMainLooper());
        this.f42440e1 = new C11783l();
        this.f42441f1 = new C11782k();
        C19132a.m25372a(this);
        C2806x c2806x = C19132a.f61314f;
        if (c2806x == null || !c2806x.f8087c.mo4184k()) {
            C19132a.m25373b();
        } else {
            onBrowserConnected(getMediaBrowser());
        }
        PlayerActivityViewModel playerActivityViewModel = this.f42448m1;
        Intent intent = getIntent();
        playerActivityViewModel.setAttributeValue(30, Boolean.valueOf((intent == null || !intent.hasExtra("intent_key_automatic_play")) ? false : intent.getExtras().getBoolean("intent_key_automatic_play")));
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onDestroy() {
        C19132a.m25377f(this);
        C1976i c1976i = this.f42437b1;
        if (c1976i != null && !c1976i.mo318e()) {
            C1976i c1976i2 = this.f42437b1;
            c1976i2.getClass();
            EnumC1101b.m1809a(c1976i2);
        }
        this.f42438c1.dispose();
        this.f42450o1 = null;
        C13653e.release();
        super.onDestroy();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(FuseEvictionAlertCustomMessageEvent fuseEvictionAlertCustomMessageEvent) {
        Payload payload = fuseEvictionAlertCustomMessageEvent.f44293a;
        if (payload == null) {
            m15995h1();
            return;
        }
        String title = payload.getTitle();
        String text = payload.getText();
        C11378b.e eVar = C11378b.e.HORIZONTAL;
        ArrayList<C11378b.d> arrayList = new ArrayList<>();
        if (payload.getButtons() != null) {
            for (Button button : payload.getButtons()) {
                arrayList.add(new C11378b.d(button.getTitle(), new ViewOnClickListenerC11766L(this, button, button.getClientActionDeepLink())));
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

    @Override // com.apple.android.music.common.activity.BaseActivity, p609e.ActivityC18198i, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent.getExtras() != null) {
            if (intent.getExtras().containsKey("com.apple.android.music.intent.showfullplayer")) {
                this.f42429T0 = intent.getExtras().getBoolean("com.apple.android.music.intent.showfullplayer", false);
            }
            if (intent.getExtras().containsKey("com.apple.android.music.intent.fullscreenvideo")) {
                this.f42447l1 = intent.getExtras().getBoolean("com.apple.android.music.intent.fullscreenvideo", false);
            }
        }
        if (getMediaBrowser() != null) {
            String str = C15495G.f52487f;
            if ((intent.hasExtra(str) ? (CollectionItemView) intent.getExtras().getSerializable(str) : null) != null) {
                this.f42448m1.notifyPlayActionAvailable(new RunnableC11780i(intent));
            }
        }
        if (this.f42429T0) {
            return;
        }
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f42435Z0;
        if (bottomSheetBehavior == null || bottomSheetBehavior.f55859n0 != 5) {
            m15989a1(new boolean[0]);
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onPause() {
        super.onPause();
        f42427p1 = this.f42428S0;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onResume() {
        C11783l c11783l;
        super.onResume();
        Intent intent = getIntent();
        if (intent != null && intent.getExtras() != null) {
            if (intent.getExtras().containsKey("com.apple.android.music.intent.showfullplayer")) {
                this.f42429T0 = intent.getExtras().getBoolean("com.apple.android.music.intent.showfullplayer", false);
            }
            if (intent.getExtras().containsKey("com.apple.android.music.intent.fullscreenvideo")) {
                this.f42447l1 = intent.getExtras().getBoolean("com.apple.android.music.intent.fullscreenvideo", false);
            }
        }
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null && (c11783l = this.f42440e1) != null) {
            c11783l.onMediaMetadataChanged(mediaBrowser.mo4113i0());
            this.f42440e1.onEvents(mediaBrowser, C13658f1.m17310c(4));
            C20390b.m26863b().m26867f(new MediaControllerReadyEvent());
        }
        if (this.f42429T0) {
            m15990c1(new boolean[0]);
            this.f42429T0 = false;
        }
    }

    @Override // p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable("PLAYER_STATE", this.f42428S0);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onStart() {
        ArrayList arrayList;
        PlayerMainFragment playerMainFragmentM15988Z0;
        int i10;
        super.onStart();
        EnumC11784m enumC11784m = f42427p1;
        if (enumC11784m != null) {
            EnumC11784m enumC11784m2 = EnumC11784m.SHOW_MINI_PLAYER;
            EnumC11784m enumC11784m3 = EnumC11784m.EXPAND_PLAYER;
            if (enumC11784m == enumC11784m3 && this.f42428S0 == null) {
                enumC11784m = EnumC11784m.COLLAPSE_PLAYER;
            } else if ((enumC11784m == EnumC11784m.COLLAPSE_PLAYER && this.f42428S0 == EnumC11784m.HIDE_PLAYER) || (enumC11784m2 = this.f42428S0) != null) {
                enumC11784m = enumC11784m2;
            }
            m15996i1(enumC11784m);
            if (enumC11784m == enumC11784m3) {
                i10 = 3;
            } else if (enumC11784m == EnumC11784m.COLLAPSE_PLAYER) {
                i10 = 4;
            } else {
                i10 = enumC11784m == EnumC11784m.HIDE_PLAYER ? 5 : -1;
            }
            FrameLayout frameLayoutM15992e1 = m15992e1();
            if (frameLayoutM15992e1 != null) {
                PlayerBottomSheetBehavior playerBottomSheetBehavior = (PlayerBottomSheetBehavior) BottomSheetBehavior.m22228D(frameLayoutM15992e1);
                if (i10 != -1) {
                    playerBottomSheetBehavior.m22239M(i10);
                }
            }
        }
        C2806x mediaBrowser = getMediaBrowser();
        Objects.toString(mediaBrowser);
        if (mediaBrowser != null) {
            C13653e c13653e = C13653e.f47630a;
            c13653e.onMediaMetadataChanged(mediaBrowser.mo4113i0());
            mediaBrowser.mo4120m(c13653e);
            mediaBrowser.mo4094Y(c13653e);
            C13653e.m17282E(this.f42440e1);
            C13653e.m17283F(this.f42441f1);
            this.f42440e1.onMediaMetadataChanged(mediaBrowser.mo4113i0());
            if (m15992e1() != null && (playerMainFragmentM15988Z0 = m15988Z0()) != null) {
                playerMainFragmentM15988Z0.m17400r1();
                View view = playerMainFragmentM15988Z0.getView();
                if (view != null) {
                    view.findViewById(R.id.player_fragments_host).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC11767M(view));
                }
            }
        }
        View viewFindViewById = findViewById(R.id.bottom_navigation_root_flat);
        if (viewFindViewById != null) {
            viewFindViewById.setOnTouchListener(new ViewOnTouchListenerC11764J(this));
        }
        try {
            if (C19465u0.f62568v) {
                arrayList = new ArrayList();
            } else {
                String strM25685b = C19382I0.m25685b(C19465u0.f62554h);
                ArrayList arrayList2 = new ArrayList();
                if (strM25685b != null && strM25685b.length() != 0) {
                    try {
                        JSONArray jSONArray = new JSONArray(strM25685b);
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
            m15993f1(new MediaPlayerException(C15483B0.m19276g((String) arrayList.get(0)).getType(), arrayList.size() > 1 ? C15483B0.m19278i((String) arrayList.get(1), (String) arrayList.get(2)) : null));
        } catch (Exception unused2) {
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onStop() {
        super.onStop();
        C13653e.m17284G(this.f42440e1);
        C13653e.m17285H(this.f42441f1);
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p609e.ActivityC18198i, android.app.Activity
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
            this.f42442g1 = true;
            if (this.f42428S0 != EnumC11784m.HIDE_PLAYER) {
                this.f42443h1.postDelayed(this.f42444i1, 1000L);
            }
        }
        super.startActivityForResult(intent, i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        if ((p712ja.C19367B.m25673a() || !r7.f42450o1.contains(java.lang.Integer.valueOf(r0))) != false) goto L46;
     */
    @Override // com.apple.android.music.player.mediarouter.cast.CastSender
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean tryConnectToCast() {
        Bundle bundle;
        C4777a.f15977a.getClass();
        if (!C4777a.m7056j()) {
            C20390b.m26863b().m26867f(new UpsellEvent());
            return false;
        }
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null && !this.f42364x0 && (bundle = mediaBrowser.mo4113i0().f89108J) != null) {
            String string = bundle.getString(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_ID);
            boolean z10 = bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_LIVE_RADIO_STATION);
            boolean z11 = bundle.getInt(MediaSessionConstants.METADATA_KEY_STREAM_TYPE) == PlayerRadioMediaItem.StreamType.HLS.ordinal();
            boolean z12 = z10 && LiveRadioConstants.isAppleMusicLiveRadio(string);
            boolean z13 = (z10 || z11) ? false : true;
            int i10 = bundle.getInt(MediaSessionConstants.METADATA_KEY_MEDIA_ITEM_TYPE);
            if (z12 || z13) {
            }
            if (i10 == 2) {
                View viewMo15807y0 = mo15807y0();
                C7422d.c cVar = C7422d.c.CHROMECAST_CANT_PLAY_MUSIC_VIDEOS;
                C7422d.m9868g(viewMo15807y0, cVar.m9871g(0, null), cVar, null, 0);
                return false;
            }
            if (z10) {
                View viewMo15807y1 = mo15807y0();
                C7422d.c cVar2 = C7422d.c.CHROMECAST_CANT_PLAY_LIVE_RADIO;
                C7422d.m9868g(viewMo15807y1, cVar2.m9871g(0, null), cVar2, null, 0);
                return false;
            }
            View viewMo15807y2 = mo15807y0();
            C7422d.c cVar3 = C7422d.c.CHROMECAST_CANT_PLAY_GENERAL;
            C7422d.m9868g(viewMo15807y2, cVar3.m9871g(0, null), cVar3, null, 0);
            return false;
        }
        return true;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(FuseEvictionAlertEvent fuseEvictionAlertEvent) {
        m15995h1();
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.PlayerActivity$a */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC11772a implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }
}
