package com.apple.android.music.common.fragment;

import Ba.l0;
import C3.C0984b;
import I.B0;
import I.W0;
import I3.C1300v;
import J4.C1483x;
import J4.Z0;
import J4.r4;
import J4.v4;
import Nj.C1699g;
import Nj.C1722s;
import Nj.G;
import Nj.J0;
import O4.C1807q;
import O4.C1810u;
import O4.C1811v;
import O4.C1812w;
import O4.T;
import Qj.C1822a0;
import Qj.InterfaceC1833h;
import Qj.n0;
import S.InterfaceC2050b1;
import S.O0;
import S.T0;
import S.V;
import Sa.E;
import Sb.C2217j1;
import Sb.C2231l1;
import V0.C2558y;
import V0.i0;
import android.app.Activity;
import android.app.ActivityOptions;
import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.C2875x;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.a0;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.P;
import androidx.lifecycle.b0;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.C3349a;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C3569y;
import com.apple.android.music.common.EnumC3570z;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.NavTabsViewModel;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.model.MediaPlayerException;
import com.apple.android.music.playback.model.NetworkConnectionDeniedException;
import com.apple.android.music.playback.model.PlaybackQueueReplaceException;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.UtilsKt;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.player.D0;
import com.apple.android.music.player.L0;
import com.apple.android.music.player.f1;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.radio3.RadioViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.i1;
import com.apple.android.music.viewmodel.PlayerActivityViewModel;
import com.google.android.exoplayer2.util.Log;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import eightbitlab.com.blurview.BlurView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.H;
import p033b9.C3095i;
import p202ja.C5143u0;
import p338q8.Q4;
import p446w0.N1;
import p446w0.R1;
import p446w0.S5;
import p468x2.W;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;
import p507z1.X;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0003\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0013²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0012\u001a\u0004\u0018\u00010\u00118\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/common/fragment/MusicContentFragment;", "Lcom/apple/android/music/common/fragment/a;", "Lha/e;", "Lcom/apple/android/music/player/D0;", "<init>", "()V", "e", "c", "d", "Lcom/apple/android/music/common/BaseActivityFragmentViewModel;", "eventNotifier", "LBa/l0;", "kotlin.jvm.PlatformType", "colorScheme", "", "Lcom/apple/android/music/common/y;", "navTabList", "", "libraryTabName", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusicContentFragment extends C3464a implements p161ha.e, D0 {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ int f41436U = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final d0 f41437H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final d0 f41438L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public com.apple.android.music.common.fragment.k f41439M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final f f41440Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p152h.c<Intent> f41441T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Q4 f41442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LayerDrawable f41443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BottomSheetBehavior<View> f41444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f41445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.common.fragment.p f41446e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f41448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f41449h;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final d0 f41452x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final d0 f41453y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f41447f = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C1722s f41450j = new C1722s();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C3462c f41451k = new C3462c();
    public final C3463d l = new C3463d();

    /* JADX INFO: compiled from: MusicApp */
    public static final class A extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public A() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return MusicContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public B() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return MusicContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class C extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public C() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = MusicContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$videoResultLauncher$1$1", f = "MusicContentFragment.kt", l = {BR.isInUberHeader, 1924}, m = "invokeSuspend")
    public static final class D extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41457a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p308oi.a<Unit> {
            @Override // p308oi.a
            public final Unit invoke() {
                PushNotificationsHandler.showPendingDialogs();
                return Unit.f62964a;
            }
        }

        public D(Continuation<? super D> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MusicContentFragment.this.new D(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((D) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0063  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
        
            if (androidx.lifecycle.k0.a(r3, r4, r5, r6, r7, r9) == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f41457a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r10)
                goto L72
            L10:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L18:
                p020ai.r.b(r10)
                goto L2a
            L1c:
                p020ai.r.b(r10)
                r9.f41457a = r3
                com.apple.android.music.common.fragment.MusicContentFragment r10 = com.apple.android.music.common.fragment.MusicContentFragment.this
                java.lang.Object r10 = com.apple.android.music.common.views.G.i(r10, r9)
                if (r10 != r0) goto L2a
                goto L71
            L2a:
                androidx.lifecycle.C r10 = (androidx.lifecycle.C) r10
                androidx.lifecycle.u r3 = r10.getLifecycle()
                androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.RESUMED
                Xj.c r10 = Nj.Y.f13596a
                Oj.e r10 = Uj.q.f22955a
                Oj.e r6 = r10.z0()
                ei.e r10 = r9.getContext()
                boolean r5 = r6.o0(r10)
                if (r5 != 0) goto L63
                androidx.lifecycle.u$b r10 = r3.b()
                androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
                if (r10 == r1) goto L5c
                androidx.lifecycle.u$b r10 = r3.b()
                int r10 = r10.compareTo(r4)
                if (r10 < 0) goto L63
                com.apple.android.music.pushnotifications.PushNotificationsHandler.showPendingDialogs()
                kotlin.Unit r9 = kotlin.Unit.f62964a
                goto L72
            L5c:
                androidx.lifecycle.y r9 = new androidx.lifecycle.y
                r10 = 0
                r9.<init>(r10)
                throw r9
            L63:
                com.apple.android.music.common.fragment.MusicContentFragment$D$a r7 = new com.apple.android.music.common.fragment.MusicContentFragment$D$a
                r7.<init>()
                r9.f41457a = r2
                r8 = r9
                java.lang.Object r9 = androidx.lifecycle.k0.a(r3, r4, r5, r6, r7, r8)
                if (r9 != r0) goto L72
            L71:
                return r0
            L72:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.fragment.MusicContentFragment.D.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3460a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f41459a;

        public C3460a(boolean z10) {
            this.f41459a = z10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            long j10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p025b1.d dVarB = p371s0.f.f75171a;
                if (dVarB == null) {
                    b1.d.a aVar = new b1.d.a("Filled.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i10 = p025b1.l.f34960a;
                    i0 i0Var = new i0(C2558y.f23304b);
                    p025b1.e eVar = new p025b1.e();
                    eVar.f(15.5f, 14.0f);
                    eVar.c(-0.79f);
                    eVar.e(-0.28f, -0.27f);
                    ArrayList<p025b1.g> arrayList = eVar.f34852a;
                    arrayList.add(new b1.g.c(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f));
                    arrayList.add(new b1.g.c(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f));
                    eVar.g(3.0f, 5.91f, 3.0f, 9.5f);
                    eVar.g(5.91f, 16.0f, 9.5f, 16.0f);
                    eVar.b(1.61f, 0.0f, 3.09f, -0.59f, 4.23f, -1.57f);
                    eVar.e(0.27f, 0.28f);
                    eVar.i(0.79f);
                    eVar.e(5.0f, 4.99f);
                    eVar.d(20.49f, 19.0f);
                    eVar.e(-4.99f, -5.0f);
                    eVar.a();
                    eVar.f(9.5f, 14.0f);
                    arrayList.add(new b1.g.c(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f));
                    eVar.g(7.01f, 5.0f, 9.5f, 5.0f);
                    eVar.g(14.0f, 7.01f, 14.0f, 9.5f);
                    eVar.g(11.99f, 14.0f, 9.5f, 14.0f);
                    eVar.a();
                    b1.d.a.a(aVar, arrayList, i0Var);
                    dVarB = aVar.b();
                    p371s0.f.f75171a = dVarB;
                }
                String strS = O1.q.s(interfaceC6988n2, R.string.show_navigation_drawer);
                if (this.f41459a) {
                    interfaceC6988n2.P(134884066);
                    j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35623J;
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(134973253);
                    j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z;
                    interfaceC6988n2.J();
                }
                R1.c(dVarB, strS, null, j10, interfaceC6988n2, 0, 4);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3461b implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C3569y f41461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f41462c;

        public C3461b(C3569y c3569y, boolean z10) {
            this.f41461b = c3569y;
            this.f41462c = z10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.q
        public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            long j10;
            InterfaceC2050b1 FilledTonalToggleButton = interfaceC2050b1;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(FilledTonalToggleButton, "$this$FilledTonalToggleButton");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                InterfaceC7000t0 interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(MusicContentFragment.this.r1().getLibraryTabName(), interfaceC6988n2);
                C3569y c3569y = this.f41461b;
                String str = c3569y.f42696a == EnumC3570z.LIBRARY ? (String) interfaceC7000t0G.getValue() : null;
                if (str == null) {
                    EnumC3570z enumC3570z = c3569y.f42696a;
                    String strP = enumC3570z != null ? enumC3570z.p() : null;
                    str = strP == null ? "null" : strP;
                }
                X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35717u.d(interfaceC6988n2);
                if (this.f41462c) {
                    interfaceC6988n2.P(135968322);
                    j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35623J;
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(136057509);
                    j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z;
                    interfaceC6988n2.J();
                }
                S5.b(str, null, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 131066);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public final class C3462c implements F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f41463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public J0 f41464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public J0 f41465c;

        public C3462c() {
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0045  */
        public static final void i(C3462c c3462c) {
            Surface surfaceK1;
            c3462c.getClass();
            M9.p.f12358a.getClass();
            if (M9.p.f12362e && c3462c.f41463a) {
                M9.p.f12362e = false;
                MusicContentFragment musicContentFragment = MusicContentFragment.this;
                PlayerMainFragment playerMainFragmentQ1 = musicContentFragment.q1();
                if (playerMainFragmentQ1 != null) {
                    if (playerMainFragmentQ1.n1()) {
                        surfaceK1 = playerMainFragmentQ1.k1();
                    } else {
                        BottomSheetBehavior<View> bottomSheetBehavior = playerMainFragmentQ1.f46649c;
                        if ((bottomSheetBehavior != null ? bottomSheetBehavior.f54409n0 : -1) == 1) {
                            surfaceK1 = playerMainFragmentQ1.k1();
                        } else {
                            SurfaceTexture surfaceTexture = playerMainFragmentQ1.f46651d.f71690a0.f71367k0.getVideoDisplay().getSurfaceTexture();
                            surfaceK1 = surfaceTexture != null ? new Surface(surfaceTexture) : null;
                        }
                    }
                    if (surfaceK1 != null) {
                        playerMainFragmentQ1.u1(surfaceK1);
                    }
                } else {
                    new IllegalStateException();
                }
                ActivityC2871t activity = musicContentFragment.getActivity();
                if (activity != null) {
                    musicContentFragment.f41441T.a(new Intent(activity, (Class<?>) FullScreenVideoActivity.class), new k2.d.a(ActivityOptions.makeCustomAnimation(activity, R.anim.activity_fade_in, R.anim.activity_fade_out)));
                }
            }
        }

        public final void j(p509z3.y mediaMetadata) {
            kotlin.jvm.internal.l.g(mediaMetadata, "mediaMetadata");
            Bundle bundle = mediaMetadata.f87167J;
            if (bundle == null) {
                return;
            }
            d0 d0Var = MusicContentFragment.this.f41438L;
            ((PlayerActivityViewModel) d0Var.getValue()).setAttributeValue(41, bundle.getString(MediaSessionConstants.METADATA_KEY_MEDIA_ID));
            ((PlayerActivityViewModel) d0Var.getValue()).setAttributeValue(39, Long.valueOf(bundle.getLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID)));
        }

        @Override // z3.F.c
        public final void onEvents(F player, F.b bVar) {
            kotlin.jvm.internal.l.g(player, "player");
            if (bVar.f86462a.a(4, 5)) {
                boolean z10 = false;
                boolean z11 = player.c() != null;
                J0 j10 = this.f41464b;
                if (j10 != null) {
                    j10.a(null);
                }
                MusicContentFragment musicContentFragment = MusicContentFragment.this;
                this.f41464b = C1699g.c(E.a.g(musicContentFragment), null, null, new com.apple.android.music.common.fragment.l(musicContentFragment, z11, null), 3);
                if (z11) {
                    if (player.O().f86692a != 0 && player.O().f86693b != 0) {
                        z10 = true;
                    }
                    this.f41463a = z10;
                    if (player.getPlayWhenReady()) {
                        J0 j11 = this.f41465c;
                        if (j11 != null) {
                            j11.a(null);
                        }
                        this.f41465c = C1699g.c(E.a.g(musicContentFragment), null, null, new com.apple.android.music.common.fragment.m(musicContentFragment, this, null), 3);
                    }
                } else {
                    this.f41463a = false;
                }
                ((PlayerActivityViewModel) musicContentFragment.f41438L.getValue()).setAttributeValue(40, Integer.valueOf(f1.b(player.getPlaybackState(), player.getPlayWhenReady())));
            }
        }

        @Override // z3.F.c
        public final void onMediaMetadataChanged(p509z3.y mediaMetadata) {
            kotlin.jvm.internal.l.g(mediaMetadata, "mediaMetadata");
            j(mediaMetadata);
        }

        @Override // z3.F.c
        public final void onPlayerError(p509z3.D error) {
            ActivityC2871t activity;
            kotlin.jvm.internal.l.g(error, "error");
            Throwable cause = error.getCause();
            MediaPlayerException mediaPlayerException = cause instanceof MediaPlayerException ? (MediaPlayerException) cause : null;
            if (mediaPlayerException == null) {
                return;
            }
            mediaPlayerException.getType();
            Objects.toString(mediaPlayerException.getCause());
            if ((mediaPlayerException.getType() != 14 && !(mediaPlayerException.getCause() instanceof NetworkConnectionDeniedException)) || (activity = MusicContentFragment.this.getActivity()) == null || activity.M().Q()) {
                return;
            }
            p144gc.d.d().getClass();
            boolean zF = p144gc.d.f(activity);
            boolean z10 = p144gc.d.e(activity) && !C5143u0.a();
            if (!zF) {
                p144gc.d.j(activity, mediaPlayerException.getType(), null);
            } else if (z10) {
                p144gc.d.k(activity);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public final class C3463d implements C1483x.a {
        public C3463d() {
        }

        @Override // J4.B.a
        public final Zf.q<v4> i(J4.B mediaController, r4 r4Var, Bundle args) {
            BaseActivity baseActivity;
            int i10 = 1;
            int i11 = 6;
            kotlin.jvm.internal.l.g(mediaController, "mediaController");
            kotlin.jvm.internal.l.g(args, "args");
            String str = r4Var.f8990b;
            int iHashCode = str.hashCode();
            MusicContentFragment musicContentFragment = MusicContentFragment.this;
            if (iHashCode != 1146745843) {
                if (iHashCode != 1407071861) {
                    if (iHashCode == 1538136545 && str.equals(MediaSessionConstants.EVENT_OVERWRITE_CAST_REMOTE_QUEUE)) {
                        ActivityC2871t activity = musicContentFragment.getActivity();
                        baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                        if (baseActivity != null) {
                            baseActivity.H0(new C2.a(mediaController, i11));
                        } else {
                            Objects.toString(musicContentFragment.getActivity());
                        }
                    }
                } else if (str.equals(MediaSessionConstants.EVENT_QUEUE_ITEMS_ADDED)) {
                    int i12 = args.getInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_TYPE);
                    int i13 = args.getInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_CONTAINER_TYPE);
                    if (args.getInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_NOTIFICATION_MODE) == 2 && i13 != 6) {
                        int iConvertTypesForQueueItemsAdded = UtilsKt.convertTypesForQueueItemsAdded(i13, args.getInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_ITEM_TYPE));
                        if (i12 == 3) {
                            Q4 q10 = musicContentFragment.f41442a;
                            if (q10 == null) {
                                kotlin.jvm.internal.l.m("binding");
                                throw null;
                            }
                            W7.d.e(q10.f30564d, iConvertTypesForQueueItemsAdded, W7.d.c.PLAY_NEXT, new D9.b(musicContentFragment, i10));
                        } else if (i12 == 10) {
                            Q4 q11 = musicContentFragment.f41442a;
                            if (q11 == null) {
                                kotlin.jvm.internal.l.m("binding");
                                throw null;
                            }
                            W7.d.e(q11.f30564d, iConvertTypesForQueueItemsAdded, W7.d.c.ADDED_TO_QUEUE, new Gf.m(musicContentFragment, i10));
                        }
                    }
                }
            } else if (str.equals(MediaSessionConstants.EVENT_QUEUE_REPLACE_EXCEPTION)) {
                ActivityC2871t activity2 = musicContentFragment.getActivity();
                baseActivity = activity2 instanceof BaseActivity ? (BaseActivity) activity2 : null;
                if (baseActivity != null) {
                    PlaybackQueueItemProvider playbackQueueItemProvider = (PlaybackQueueItemProvider) ExtensionsKt.j(args, MediaSessionConstants.ACTION_ARGUMENT_PROVIDER, PlaybackQueueItemProvider.class);
                    if (playbackQueueItemProvider != null) {
                        L0.S(baseActivity, new PlaybackQueueReplaceException(playbackQueueItemProvider, args.getInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_REPLACE_REMAINING_COUNT)));
                    }
                } else {
                    Objects.toString(musicContentFragment.getActivity());
                }
            }
            return F9.i.e(0);
        }

        @Override // J4.B.a
        public final void l(J4.B controller) {
            kotlin.jvm.internal.l.g(controller, "controller");
            controller.m(C3890e.f46359a);
        }

        @Override // J4.B.a
        public final void u(J4.B controller, Bundle extras) {
            kotlin.jvm.internal.l.g(controller, "controller");
            kotlin.jvm.internal.l.g(extras, "extras");
            if (extras.containsKey(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED)) {
                boolean z10 = extras.getBoolean(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED);
                MusicContentFragment musicContentFragment = MusicContentFragment.this;
                ActivityC2871t activity = musicContentFragment.getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                if (baseActivity != null) {
                    baseActivity.M0(new Aa.f(musicContentFragment, 6), z10);
                } else {
                    Objects.toString(musicContentFragment.getActivity());
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e extends M9.e {
        public e() {
            this.f12330a = MusicContentFragment.this.f41444c;
        }

        @Override // M9.e
        public final boolean a() {
            return false;
        }

        @Override // M9.e
        public final void b(float f10) {
            MusicContentFragment musicContentFragment = MusicContentFragment.this;
            if (musicContentFragment.f41442a == null) {
                return;
            }
            float fMax = Math.max(0.0f, f10);
            float f11 = this.f12331b * fMax;
            if (this.f12330a != null) {
                Q4 q10 = musicContentFragment.f41442a;
                if (q10 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                if (q10 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
            }
            int i10 = p272n2.a.i(-16777216, p347qi.a.b(f11 * 255));
            Q4 q11 = musicContentFragment.f41442a;
            if (q11 == null) {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
            q11.f70870c0.setBackgroundColor(i10);
            float fExp = 1 - ((float) Math.exp((-20) * fMax));
            Integer value = musicContentFragment.r1().getLiveNavBarHeight().getValue();
            int iIntValue = value != null ? value.intValue() : 0;
            Q4 q12 = musicContentFragment.f41442a;
            if (q12 == null) {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
            BottomNavigationView bottomNavigationView = q12.f70867Z;
            if (bottomNavigationView != null) {
                bottomNavigationView.setTranslationY((bottomNavigationView.getHeight() + iIntValue) * fExp);
                Unit unit = Unit.f62964a;
            }
            Q4 q13 = musicContentFragment.f41442a;
            if (q13 == null) {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
            BlurView blurView = q13.f70866Y;
            if (blurView != null) {
                blurView.setTranslationY(fExp * (blurView.getHeight() + iIntValue));
                Unit unit2 = Unit.f62964a;
            }
        }

        @Override // M9.e
        public final void c(int i10) {
            p089e.y yVarM0;
            MusicContentFragment musicContentFragment = MusicContentFragment.this;
            ActivityC2871t activity = musicContentFragment.getActivity();
            if (activity == null) {
                return;
            }
            W w = new W(activity.getWindow(), activity.getWindow().getDecorView());
            f fVar = musicContentFragment.f41440Q;
            if (i10 != 3) {
                if (i10 != 4) {
                    return;
                }
                fVar.e();
                Boolean bool = musicContentFragment.f41448g;
                if (bool != null) {
                    w.b(bool.booleanValue());
                }
                Boolean bool2 = musicContentFragment.f41449h;
                if (bool2 != null) {
                    w.a(bool2.booleanValue());
                }
                musicContentFragment.f41448g = null;
                musicContentFragment.f41449h = null;
                return;
            }
            ActivityC2871t activity2 = musicContentFragment.getActivity();
            if (activity2 != null && (yVarM0 = activity2.m0()) != null) {
                androidx.lifecycle.C viewLifecycleOwner = musicContentFragment.getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                yVarM0.a(viewLifecycleOwner, fVar);
            }
            if (musicContentFragment.f41448g == null) {
                W.a aVar = w.f82834a;
                musicContentFragment.f41448g = Boolean.valueOf(aVar.b());
                musicContentFragment.f41449h = Boolean.valueOf(aVar.a());
            }
            w.b(false);
            w.a(false);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p089e.t {
        public f() {
            super(true);
        }

        @Override // p089e.t
        public final void b() {
            MusicContentFragment musicContentFragment = MusicContentFragment.this;
            BottomSheetBehavior<View> bottomSheetBehavior = musicContentFragment.f41444c;
            if (bottomSheetBehavior == null || bottomSheetBehavior.f54409n0 != 3) {
                f(false);
            } else {
                MusicContentFragment.i1(musicContentFragment);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$expandPlayerBottomSheetAndShowLyrics$1", f = "MusicContentFragment.kt", l = {1602}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41470a;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MusicContentFragment.this.new g(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41470a;
            MusicContentFragment musicContentFragment = MusicContentFragment.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f41470a = 1;
                if (com.apple.android.music.common.views.G.d(musicContentFragment, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            PlayerMainFragment playerMainFragmentQ1 = musicContentFragment.q1();
            if (playerMainFragmentQ1 != null) {
                playerMainFragmentQ1.s1(PlayerMainFragment.l.LYRICS, null);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$expandPlayerBottomSheetAndShowPlayerQueue$1", f = "MusicContentFragment.kt", l = {1582}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41472a;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MusicContentFragment.this.new h(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41472a;
            MusicContentFragment musicContentFragment = MusicContentFragment.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f41472a = 1;
                if (com.apple.android.music.common.views.G.d(musicContentFragment, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            PlayerMainFragment playerMainFragmentQ1 = musicContentFragment.q1();
            if (playerMainFragmentQ1 != null) {
                playerMainFragmentQ1.s1(PlayerMainFragment.l.QUEUE, null);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements androidx.fragment.app.G.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WeakReference<Menu> f41474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MusicContentFragment f41475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f41476c;

        public i(WeakReference<Menu> weakReference, MusicContentFragment musicContentFragment, boolean z10) {
            this.f41474a = weakReference;
            this.f41475b = musicContentFragment;
            this.f41476c = z10;
        }

        @Override // androidx.fragment.app.G.p
        public final void c() {
            String tag;
            Menu menu = this.f41474a.get();
            MusicContentFragment musicContentFragment = this.f41475b;
            if (menu == null) {
                ArrayList<androidx.fragment.app.G.p> arrayList = musicContentFragment.getChildFragmentManager().f30892m;
                if (arrayList != null) {
                    arrayList.remove(this);
                    return;
                }
                return;
            }
            ComponentCallbacksC2867o componentCallbacksC2867o = musicContentFragment.getChildFragmentManager().f30903y;
            Objects.toString(componentCallbacksC2867o);
            if (componentCallbacksC2867o instanceof DialogFragment) {
                return;
            }
            if (componentCallbacksC2867o != null && (tag = componentCallbacksC2867o.getTag()) != null) {
                musicContentFragment.s1().setSelectedTab(EnumC3570z.valueOf(tag));
            }
            d(menu, componentCallbacksC2867o);
        }

        public final void d(Menu menu, ComponentCallbacksC2867o componentCallbacksC2867o) {
            NavigationView navigationViewG1;
            int size = menu.size();
            for (int i10 = 0; i10 < size; i10++) {
                MenuItem item = menu.getItem(i10);
                if (item.hasSubMenu()) {
                    SubMenu subMenu = item.getSubMenu();
                    if (subMenu != null) {
                        d(subMenu, componentCallbacksC2867o);
                    }
                } else {
                    Intent intent = item.getIntent();
                    if (kotlin.jvm.internal.l.c(intent != null ? intent.getAction() : null, componentCallbacksC2867o != null ? componentCallbacksC2867o.getTag() : null)) {
                        if (this.f41476c) {
                            ActivityC2871t activity = this.f41475b.getActivity();
                            MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
                            if (mainActivity != null && (navigationViewG1 = mainActivity.g1()) != null) {
                                navigationViewG1.setCheckedItem(item.getItemId());
                            }
                        } else {
                            item.setChecked(true);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BaseActivityFragment f41483a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(BaseActivityFragment baseActivityFragment) {
            super(0);
            this.f41483a = baseActivityFragment;
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return this.f41483a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f41484a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(j jVar) {
            super(0);
            this.f41484a = jVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f41484a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f41485a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(p020ai.k kVar) {
            super(0);
            this.f41485a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f41485a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f41486a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(p020ai.k kVar) {
            super(0);
            this.f41486a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f41486a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BaseActivityFragment f41487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f41488b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(BaseActivityFragment baseActivityFragment, p020ai.k kVar) {
            super(0);
            this.f41487a = baseActivityFragment;
            this.f41488b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f41488b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = this.f41487a.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements View.OnLayoutChangeListener {
        public o() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            ExtensionsKt.x(MusicContentFragment.this.r1().getLiveNavTabsHeight(), Integer.valueOf(view.getHeight()));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$onViewCreated$1", f = "MusicContentFragment.kt", l = {494}, m = "invokeSuspend")
    public static final class p extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41490a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$onViewCreated$1$1", f = "MusicContentFragment.kt", l = {497}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f41492a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MusicContentFragment f41493b;

            /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$p$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0501a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ MusicContentFragment f41494a;

                public C0501a(MusicContentFragment musicContentFragment) {
                    this.f41494a = musicContentFragment;
                }

                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    CollectionItemView collectionItemView = ((MediaEntity) obj).toCollectionItemView(null);
                    Context contextRequireContext = this.f41494a.requireContext();
                    kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                    L0.G(contextRequireContext, collectionItemView, true);
                    return Unit.f62964a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MusicContentFragment musicContentFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f41493b = musicContentFragment;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f41493b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f41492a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    MusicContentFragment musicContentFragment = this.f41493b;
                    n0<MediaEntity> personalGenreStationResult = ((RadioViewModel) musicContentFragment.f41437H.getValue()).getPersonalGenreStationResult();
                    C0501a c0501a = new C0501a(musicContentFragment);
                    this.f41492a = 1;
                    Object objCollect = personalGenreStationResult.collect(new C1822a0.a(c0501a), this);
                    if (objCollect != obj2) {
                        objCollect = Unit.f62964a;
                    }
                    if (objCollect == obj2) {
                        return obj2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        public p(Continuation<? super p> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MusicContentFragment.this.new p(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((p) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41490a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                MusicContentFragment musicContentFragment = MusicContentFragment.this;
                androidx.lifecycle.C viewLifecycleOwner = musicContentFragment.getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
                a aVar2 = new a(musicContentFragment, null);
                this.f41490a = 1;
                if (P.b(viewLifecycleOwner, bVar, aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$onViewCreated$2", f = "MusicContentFragment.kt", l = {504}, m = "invokeSuspend")
    public static final class q extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41495a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ MusicContentFragment f41497a;

            public a(MusicContentFragment musicContentFragment) {
                this.f41497a = musicContentFragment;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MainActivityViewModel.b bVar = (MainActivityViewModel.b) obj;
                MainActivityViewModel.b bVar2 = MainActivityViewModel.b.COLLAPSE;
                MusicContentFragment musicContentFragment = this.f41497a;
                if (bVar == bVar2) {
                    MusicContentFragment.i1(musicContentFragment);
                } else {
                    musicContentFragment.n1();
                }
                return Unit.f62964a;
            }
        }

        public q(Continuation<? super q> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MusicContentFragment.this.new q(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41495a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                MusicContentFragment musicContentFragment = MusicContentFragment.this;
                n0<MainActivityViewModel.b> playerSheetSignalChannel = musicContentFragment.r1().getPlayerSheetSignalChannel();
                a aVar2 = new a(musicContentFragment);
                this.f41495a = 1;
                if (playerSheetSignalChannel.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            throw new p020ai.h();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public r() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return MusicContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public s() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return MusicContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public t() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = MusicContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class u extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public u() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return MusicContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class v extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public v() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return MusicContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public w() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = MusicContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class x extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public x() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return MusicContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class y extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public y() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return MusicContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class z extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public z() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = MusicContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public MusicContentFragment() {
        H h3 = kotlin.jvm.internal.G.f62970a;
        this.f41452x = a0.a(this, h3.b(MainActivityViewModel.class), new u(), new v(), new w());
        this.f41453y = a0.a(this, h3.b(NavTabsViewModel.class), new x(), new y(), new z());
        this.f41437H = a0.a(this, h3.b(RadioViewModel.class), new A(), new B(), new C());
        this.f41438L = a0.a(this, h3.b(PlayerActivityViewModel.class), new r(), new s(), new t());
        this.f41440Q = new f();
        p152h.c<Intent> cVarRegisterForActivityResult = registerForActivityResult(new p171i.f(), new C1300v(this, 6));
        kotlin.jvm.internal.l.f(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.f41441T = cVarRegisterForActivityResult;
    }

    public static final void i1(MusicContentFragment musicContentFragment) {
        BottomSheetBehavior<View> bottomSheetBehavior = musicContentFragment.f41444c;
        if (bottomSheetBehavior == null || bottomSheetBehavior.f54409n0 != 4) {
            if ((bottomSheetBehavior == null || bottomSheetBehavior.f54409n0 != 5) && bottomSheetBehavior != null) {
                bottomSheetBehavior.M(4);
            }
        }
    }

    public static final void j1(MusicContentFragment musicContentFragment, boolean z10) {
        Q4 q10 = musicContentFragment.f41442a;
        if (q10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        BlurView miniPlayerBlur = q10.f70869b0;
        kotlin.jvm.internal.l.f(miniPlayerBlur, "miniPlayerBlur");
        miniPlayerBlur.setVisibility(z10 ? 0 : 8);
        Q4 q11 = musicContentFragment.f41442a;
        if (q11 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        float f10 = z10 ? 1.0f : 0.0f;
        CoordinatorLayout coordinatorLayout = q11.f70870c0;
        coordinatorLayout.setAlpha(f10);
        if (!coordinatorLayout.isLaidOut() || coordinatorLayout.isLayoutRequested()) {
            coordinatorLayout.addOnLayoutChangeListener(new com.apple.android.music.common.fragment.w(z10));
        } else {
            coordinatorLayout.setTranslationY(z10 ? 0.0f : coordinatorLayout.getHeight());
        }
        ExtensionsKt.x(musicContentFragment.r1().getLiveMiniPlayerHeight(), Integer.valueOf(z10 ? musicContentFragment.getResources().getDimensionPixelSize(R.dimen.miniplayer_to_navtabs_spacing) + musicContentFragment.getResources().getDimensionPixelSize(R.dimen.miniplayer_height) : 0));
    }

    public static final void k1(MusicContentFragment musicContentFragment, EnumC3570z enumC3570z) {
        com.apple.android.music.common.fragment.k kVar;
        NavigationView navigationViewG1;
        NavigationView navigationViewG2;
        MenuItem checkedItem = null;
        if (!musicContentFragment.getResources().getBoolean(R.bool.useNavigationDrawer)) {
            Q4 q10 = musicContentFragment.f41442a;
            if (q10 == null) {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
            BottomNavigationView bottomNavigationView = q10.f70867Z;
            if (bottomNavigationView != null) {
                bottomNavigationView.setSelectedItemId(enumC3570z.n());
                return;
            }
            return;
        }
        ActivityC2871t activity = musicContentFragment.getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
        if (mainActivity != null && (navigationViewG2 = mainActivity.g1()) != null) {
            navigationViewG2.setCheckedItem(enumC3570z.n());
        }
        if (mainActivity != null && (navigationViewG1 = mainActivity.g1()) != null) {
            checkedItem = navigationViewG1.getCheckedItem();
        }
        if (checkedItem == null || (kVar = musicContentFragment.f41439M) == null) {
            return;
        }
        kVar.a(checkedItem);
    }

    @Override // p161ha.e
    public final List<View> D0() {
        Q4 q10 = this.f41442a;
        if (q10 != null) {
            return Bd.c.l(q10.f70869b0);
        }
        kotlin.jvm.internal.l.m("binding");
        throw null;
    }

    @Override // p161ha.e
    public final Map<View, String> O(PlayerMainFragment.l lVar) {
        return p042bi.y.f36259a;
    }

    public final void f1(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(1627628292);
        if ((((c6994qI.C(this) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(526939210);
            boolean zC = c6994qI.C(this);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new C1810u(this, 2);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            N1.b((p308oi.a) objA, null, false, null, null, C3465b.f41536c, c6994qI, 1572864, 62);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(i10) { // from class: com.apple.android.music.common.fragment.g
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    this.f41552a.f1((InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final void g1(final C3569y c3569y, final long j10, final p308oi.l<? super C3569y, Unit> lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(2061103877);
        int i11 = i10 | (c6994qI.O(c3569y) ? 4 : 2) | (c6994qI.f(j10) ? 32 : 16) | (c6994qI.C(lVar) ? 256 : 128) | (c6994qI.C(this) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            boolean z10 = c3569y.f42696a == s1().getSelectedTab();
            EnumC3570z enumC3570z = EnumC3570z.SEARCH;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (c3569y.f42696a == enumC3570z) {
                c6994qI.P(1788678945);
                c6994qI.P(334798628);
                boolean z11 = ((i11 & 896) == 256) | ((i11 & 14) == 4);
                Object objA = c6994qI.A();
                if (z11 || objA == c0912a) {
                    objA = new com.apple.android.music.common.fragment.e(lVar, c3569y, 0);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                C2217j1.a(z10, j10, (p308oi.a) objA, null, false, H0.i.c(-80072929, true, new C3460a(z10), c6994qI), c6994qI, (i11 & 112) | 196608);
                c6994qI.Y(false);
            } else {
                c6994qI.P(1789352854);
                T0 t0A = O0.a(((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35818c, 2);
                c6994qI.P(334824260);
                boolean z12 = ((i11 & 14) == 4) | ((i11 & 896) == 256);
                Object objA2 = c6994qI.A();
                if (z12 || objA2 == c0912a) {
                    objA2 = new C3095i(lVar, 2, c3569y);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                C2231l1.a(z10, j10, (p308oi.a) objA2, null, false, t0A, H0.i.c(-1565632550, true, new C3461b(c3569y, z10), c6994qI), c6994qI, (i11 & 112) | 100663296);
                c6994qI = c6994qI;
                c6994qI.Y(false);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(c3569y, j10, lVar, i10) { // from class: com.apple.android.music.common.fragment.f

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3569y f41549b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f41550c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f41551d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    long j11 = this.f41550c;
                    p308oi.l<? super C3569y, Unit> lVar2 = this.f41551d;
                    this.f41548a.g1(this.f41549b, j11, lVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h1(O4.H h3, F7.p pVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1708350711);
        if ((((c6994qI.C(h3) ? 4 : 2) | i10 | (c6994qI.C(pVar) ? 32 : 16) | (c6994qI.C(this) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(-351148074);
            ComponentCallbacks2 componentCallbacks2 = (Activity) c6994qI.y(p110f.g.f57458a);
            if (!(componentCallbacks2 instanceof p089e.i)) {
                throw new ActivityNotFoundException(F9.j.c("Activity (", componentCallbacks2 != null ? C0984b.f(componentCallbacks2) : null, ") is not a ViewModelStoreOwner"));
            }
            g0 g0Var = (g0) componentCallbacks2;
            b0 b0VarA = p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(NavTabsViewModel.class), g0Var, g0Var instanceof InterfaceC2919q ? ((InterfaceC2919q) g0Var).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            c6994qI.Y(false);
            NavTabsViewModel navTabsViewModel = (NavTabsViewModel) b0VarA;
            MutableLiveData<l0> floatingElementColorScheme = r1().getFloatingElementColorScheme();
            l0 l0Var = l0.f1160c;
            InterfaceC7000t0 interfaceC7000t0F = com.apple.android.music.library3.librarypin.j.f(floatingElementColorScheme, l0Var, c6994qI, 48);
            c6994qI.P(-963072522);
            boolean zM = kotlin.jvm.internal.l.c((l0) interfaceC7000t0F.getValue(), l0Var) ? B3.h.m(c6994qI) : ((l0) interfaceC7000t0F.getValue()).f1161a;
            c6994qI.Y(false);
            p036bc.e.b(zM, H0.i.c(420752165, true, new com.apple.android.music.common.fragment.o(navTabsViewModel, this, interfaceC7000t0F, h3, pVar), c6994qI), c6994qI, 48, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3349a(this, h3, pVar, i10, 1);
        }
    }

    @Override // com.apple.android.music.player.D0
    public final void i(C1483x browser) {
        kotlin.jvm.internal.l.g(browser, "browser");
        C3462c c3462c = this.f41451k;
        c3462c.getClass();
        ((PlayerActivityViewModel) MusicContentFragment.this.f41438L.getValue()).setAttributeValue(40, Integer.valueOf(f1.b(browser.getPlaybackState(), browser.getPlayWhenReady())));
        p509z3.y yVarI0 = browser.i0();
        kotlin.jvm.internal.l.f(yVarI0, "getMediaMetadata(...)");
        c3462c.j(yVarI0);
        getViewLifecycleOwnerLiveData().observe(this, new MusicContentFragment$initializePlayerUI$1(this, browser));
    }

    public final C2853a l1(MenuItem menuItem, O4.H h3, androidx.fragment.app.G g10) {
        EnumC3570z.a aVar = EnumC3570z.Companion;
        Integer numValueOf = Integer.valueOf(menuItem.getItemId());
        aVar.getClass();
        EnumC3570z enumC3570zA = EnumC3570z.a.a(numValueOf);
        if (enumC3570zA != null) {
            return m1(enumC3570zA, h3, g10);
        }
        throw new IllegalArgumentException(A.b.e("Unrecognized navigation destination id: ", getResources().getResourceName(menuItem.getItemId())));
    }

    public final C2853a m1(EnumC3570z enumC3570z, O4.H h3, androidx.fragment.app.G g10) {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        M9.p.f12358a.getClass();
        bundle2.putSerializable(M9.p.f12361d, enumC3570z);
        bundle2.putString(M9.p.f12360c, enumC3570z.p());
        String strName = enumC3570z.name();
        int i10 = R.id.navigation_container;
        C1807q c1807qF = h3.f(R.id.navigation_container);
        if (c1807qF != null) {
            Bundle bundle3 = c1807qF.f14715c;
            int i11 = c1807qF.f14713a;
            if (bundle3 != null) {
                bundle = new Bundle();
                bundle.putAll(bundle3);
                i10 = i11;
            } else {
                i10 = i11;
                bundle = null;
            }
        } else {
            bundle = null;
        }
        O4.G gY = h3.y(i10);
        FragmentNavigator.a aVar = gY instanceof FragmentNavigator.a ? (FragmentNavigator.a) gY : null;
        if (aVar == null) {
            throw new IllegalStateException(("destination is not an instance of FragmentNavigator.Destination! " + gY).toString());
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundleD = aVar.d(bundle);
        if (bundleD != null) {
            bundleD.putAll(bundle2);
        }
        String strU = aVar.u();
        if (strU.charAt(0) == '.') {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            strU = A.c.d(AppleMusicApplication.a.c().getPackageName(), strU);
        }
        C2853a c2853a = new C2853a(g10);
        c2853a.f30980b = R.animator.nav_default_enter_anim;
        c2853a.f30981c = R.animator.nav_default_exit_anim;
        c2853a.f30982d = R.animator.nav_default_pop_enter_anim;
        c2853a.f30983e = R.animator.nav_default_pop_exit_anim;
        ComponentCallbacksC2867o componentCallbacksC2867o = g10.f30903y;
        if (componentCallbacksC2867o != null) {
            c2853a.l(componentCallbacksC2867o);
        }
        ComponentCallbacksC2867o componentCallbacksC2867oE = g10.E(strName);
        if (componentCallbacksC2867oE != null) {
            c2853a.p(componentCallbacksC2867oE);
        } else {
            C2875x c2875xK = g10.K();
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
            AppleMusicApplication.a.a().getClassLoader();
            componentCallbacksC2867oE = c2875xK.a(strU);
            c2853a.d(R.id.tab_navigation_host, componentCallbacksC2867oE, strName, 1);
        }
        componentCallbacksC2867oE.setArguments(bundleD);
        c2853a.o(componentCallbacksC2867oE);
        c2853a.f30993p = true;
        if (!kotlin.jvm.internal.l.c(strName, s1().getLastSeenBottomTabIdentifier())) {
            p144gc.d dVarD = p144gc.d.d();
            Context contextRequireContext = requireContext();
            dVarD.getClass();
            if (p144gc.d.f(contextRequireContext)) {
                androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C1699g.c(E.a.g(viewLifecycleOwner), null, null, new com.apple.android.music.common.fragment.u(this, strName, null), 3);
                s1().setLastSeenBottomTabIdentifier(strName);
            }
        }
        return c2853a;
    }

    public final boolean n1() {
        BottomSheetBehavior<View> bottomSheetBehavior = this.f41444c;
        if (bottomSheetBehavior != null && bottomSheetBehavior.f54409n0 == 3) {
            return false;
        }
        if (bottomSheetBehavior != null && bottomSheetBehavior.f54409n0 == 5) {
            return false;
        }
        if (bottomSheetBehavior == null) {
            return true;
        }
        bottomSheetBehavior.M(3);
        return true;
    }

    public final void o1() {
        MutableLiveData<PlayerMainFragment.l> mutableLiveData;
        boolean zN1 = n1();
        PlayerMainFragment playerMainFragmentQ1 = q1();
        PlayerMainFragment.l value = (playerMainFragmentQ1 == null || (mutableLiveData = playerMainFragmentQ1.f46642X) == null) ? null : mutableLiveData.getValue();
        PlayerMainFragment.l lVar = PlayerMainFragment.l.LYRICS;
        if (value != lVar) {
            if (zN1) {
                androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C1699g.c(E.a.g(viewLifecycleOwner), null, null, new g(null), 3);
            } else {
                PlayerMainFragment playerMainFragmentQ2 = q1();
                if (playerMainFragmentQ2 != null) {
                    playerMainFragmentQ2.s1(lVar, null);
                }
            }
        }
        W7.d.a();
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p182ia.a.f(this);
        p182ia.a.a(this);
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser == null || !mediaBrowser.f7996c.k()) {
            p182ia.a.b();
        } else {
            onBrowserConnected(mediaBrowser);
        }
        C3890e.E(this.f41451k);
        C3890e.F(this.l);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d0  */
    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, final Bundle bundle) {
        NavigationView navigationViewG1;
        final Menu menu;
        NavigationView navigationViewG2;
        DrawerLayout drawerLayoutF1;
        Drawable background;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        this.f41450j = new C1722s();
        Q4 q10 = (Q4) androidx.databinding.g.d(getLayoutInflater(), R.layout.fragment_music_content, viewGroup, false, androidx.databinding.g.f30585b);
        q10.g0(getViewLifecycleOwner());
        q10.r0(r1().getLiveStatusBarHeight());
        q10.p0(r1().getLiveNavBarHeight());
        q10.q0(r1().getLiveNavTabsHeight());
        BottomSheetBehavior<View> bottomSheetBehaviorD = BottomSheetBehavior.D(q10.f70871d0);
        this.f41444c = bottomSheetBehaviorD;
        if (bottomSheetBehaviorD != null) {
            bottomSheetBehaviorD.f54375H = true;
        }
        BottomNavigationView bottomNavigationView = q10.f70867Z;
        Drawable drawableMutate = (bottomNavigationView == null || (background = bottomNavigationView.getBackground()) == null) ? null : background.mutate();
        this.f41443b = drawableMutate instanceof LayerDrawable ? (LayerDrawable) drawableMutate : null;
        if (bottomNavigationView == null) {
            ExtensionsKt.x(r1().getLiveNavTabsHeight(), 0);
        } else if (!bottomNavigationView.isLaidOut() || bottomNavigationView.isLayoutRequested()) {
            bottomNavigationView.addOnLayoutChangeListener(new o());
        } else {
            ExtensionsKt.x(r1().getLiveNavTabsHeight(), Integer.valueOf(bottomNavigationView.getHeight()));
        }
        this.f41442a = q10;
        final boolean z10 = getResources().getBoolean(R.bool.useNavigationDrawer);
        ActivityC2871t activity = getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
        if (!z10) {
            Q4 q11 = this.f41442a;
            if (q11 == null) {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
            BottomNavigationView bottomNavigationView2 = q11.f70867Z;
            if (bottomNavigationView2 != null) {
                menu = bottomNavigationView2.getMenu();
            } else {
                menu = null;
            }
        } else if (mainActivity == null || (navigationViewG1 = mainActivity.g1()) == null) {
            menu = null;
        } else {
            menu = navigationViewG1.getMenu();
        }
        s1().getGetBottomTabsLiveData().observe(getViewLifecycleOwner(), new MusicContentFragment$sam$androidx_lifecycle_Observer$0(new p308oi.l() { // from class: com.apple.android.music.common.fragment.i
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                Pair pair;
                NavigationView navigationViewG3;
                DrawerLayout drawerLayoutF2;
                NavigationView navigationViewG4;
                boolean z11;
                Iterator it;
                NavigationView navigationViewG5;
                boolean z12 = true;
                int i10 = 2;
                List<C3569y> list = (List) obj;
                MusicContentFragment musicContentFragment = this.f41556a;
                List<C3569y> previousTopLevelNavDestinations = musicContentFragment.s1().getPreviousTopLevelNavDestinations();
                boolean zC = kotlin.jvm.internal.l.c(list, previousTopLevelNavDestinations);
                Menu menu2 = menu;
                if (menu2 != null) {
                    menu2.size();
                }
                kotlin.jvm.internal.l.d(list);
                List<C3569y> list2 = list;
                p042bi.v.j0(list2, null, null, null, new W0(3), 31);
                if (previousTopLevelNavDestinations != null) {
                    p042bi.v.j0(previousTopLevelNavDestinations, null, null, null, new E(i10), 31);
                }
                if ((!zC && !list.isEmpty()) || menu2 == null || menu2.size() == 0) {
                    if (previousTopLevelNavDestinations != null && !zC) {
                        if (musicContentFragment.getChildFragmentManager().H() > 0) {
                            androidx.fragment.app.G childFragmentManager = musicContentFragment.getChildFragmentManager();
                            int id2 = musicContentFragment.getChildFragmentManager().f30884d.get(0).getId();
                            if (id2 < 0) {
                                childFragmentManager.getClass();
                                throw new IllegalArgumentException(F9.c.a(id2, "Bad id: "));
                            }
                            if (childFragmentManager.V(id2, 1)) {
                                musicContentFragment.getChildFragmentManager().H();
                            }
                        }
                        p169hi.a<EnumC3570z> aVarA = EnumC3570z.a();
                        ArrayList<ComponentCallbacksC2867o> arrayList = new ArrayList();
                        Iterator<EnumC3570z> it2 = aVarA.iterator();
                        while (it2.hasNext()) {
                            ComponentCallbacksC2867o componentCallbacksC2867oE = musicContentFragment.getChildFragmentManager().E(it2.next().name());
                            if (componentCallbacksC2867oE != null) {
                                arrayList.add(componentCallbacksC2867oE);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            androidx.fragment.app.G childFragmentManager2 = musicContentFragment.getChildFragmentManager();
                            childFragmentManager2.getClass();
                            C2853a c2853a = new C2853a(childFragmentManager2);
                            for (ComponentCallbacksC2867o componentCallbacksC2867o : arrayList) {
                                Objects.toString(componentCallbacksC2867o);
                                c2853a.m(componentCallbacksC2867o);
                            }
                            c2853a.h(false);
                            musicContentFragment.getChildFragmentManager().B();
                        }
                        ActivityC2871t activity2 = musicContentFragment.getActivity();
                        MainActivity mainActivity2 = activity2 instanceof MainActivity ? (MainActivity) activity2 : null;
                        if (mainActivity2 != null) {
                            mainActivity2.l1();
                        }
                    }
                    boolean z13 = musicContentFragment.getResources().getBoolean(R.bool.useNavigationDrawer);
                    ActivityC2871t activity3 = musicContentFragment.getActivity();
                    MainActivity mainActivity3 = activity3 instanceof MainActivity ? (MainActivity) activity3 : null;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (z13) {
                        pair = new Pair((mainActivity3 == null || (navigationViewG3 = mainActivity3.g1()) == null) ? null : navigationViewG3.getMenu(), Integer.valueOf(Log.LOG_LEVEL_OFF));
                    } else {
                        Q4 q12 = musicContentFragment.f41442a;
                        if (q12 == null) {
                            kotlin.jvm.internal.l.m("binding");
                            throw null;
                        }
                        BottomNavigationView bottomNavigationView3 = q12.f70867Z;
                        Menu menu3 = bottomNavigationView3 != null ? bottomNavigationView3.getMenu() : null;
                        Q4 q13 = musicContentFragment.f41442a;
                        if (q13 == null) {
                            kotlin.jvm.internal.l.m("binding");
                            throw null;
                        }
                        BottomNavigationView bottomNavigationView4 = q13.f70867Z;
                        pair = new Pair(menu3, bottomNavigationView4 != null ? Integer.valueOf(bottomNavigationView4.getMaxItemCount()) : null);
                    }
                    Menu menu4 = (Menu) pair.component1();
                    Integer num = (Integer) pair.component2();
                    if (menu4 != null && num != null) {
                        menu4.clear();
                        if (mainActivity3 == null || (navigationViewG5 = mainActivity3.g1()) == null) {
                            z11 = true;
                        } else {
                            int i11 = 0;
                            for (int headerCount = navigationViewG5.getHeaderCount(); i11 < headerCount; headerCount = headerCount) {
                                boolean z14 = z12;
                                p365rf.l lVar = navigationViewG5.f54921j;
                                lVar.f75066b.removeView(lVar.f75066b.getChildAt(i11));
                                if (lVar.f75066b.getChildCount() <= 0) {
                                    NavigationMenuView navigationMenuView = lVar.f75064a;
                                    navigationMenuView.setPadding(0, lVar.f75067b0, 0, navigationMenuView.getPaddingBottom());
                                }
                                i11++;
                                z12 = z14;
                            }
                            z11 = z12;
                        }
                        d dVar = new d(musicContentFragment, linkedHashMap);
                        V v9 = new V(mainActivity3, 2, musicContentFragment);
                        Iterator it3 = list2.iterator();
                        int i12 = 0;
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                p042bi.o.z();
                                throw r10;
                            }
                            C3569y c3569y = (C3569y) next;
                            if (i12 < num.intValue()) {
                                EnumC3570z enumC3570z = c3569y.f42696a;
                                int iN = enumC3570z != null ? enumC3570z.n() : 0;
                                EnumC3570z enumC3570z2 = c3569y.f42696a;
                                it = it3;
                                MenuItem menuItemAdd = menu4.add(R.id.music_nav_menu_group_top, iN, 0, enumC3570z2 != null ? enumC3570z2.p() : "null");
                                kotlin.jvm.internal.l.d(menuItemAdd);
                                dVar.invoke(menuItemAdd, c3569y);
                            } else {
                                it = it3;
                                EnumC3570z enumC3570z3 = c3569y.f42696a;
                                if (enumC3570z3 != null) {
                                    enumC3570z3.p();
                                }
                            }
                            i12 = i13;
                            it3 = it;
                        }
                        boolean z15 = z11;
                        menu4.setGroupCheckable(R.id.music_nav_menu_group_top, z15, z15);
                        if (z13) {
                            v9.invoke(null);
                        }
                    }
                    Context contextRequireContext = musicContentFragment.requireContext();
                    kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                    C1812w c1812w = new C1812w(contextRequireContext);
                    T t9 = c1812w.f14735b.f16906s;
                    Context contextRequireContext2 = musicContentFragment.requireContext();
                    kotlin.jvm.internal.l.f(contextRequireContext2, "requireContext(...)");
                    androidx.fragment.app.G childFragmentManager3 = musicContentFragment.getChildFragmentManager();
                    kotlin.jvm.internal.l.f(childFragmentManager3, "getChildFragmentManager(...)");
                    t9.a(new FragmentNavigator(contextRequireContext2, childFragmentManager3, R.id.tab_navigation_host));
                    O4.H hB = c1812w.c().b(R.navigation.tab_navigation);
                    String lastSeenBottomTabIdentifier = musicContentFragment.s1().getLastSeenBottomTabIdentifier();
                    EnumC3570z enumC3570zValueOf = lastSeenBottomTabIdentifier != null ? EnumC3570z.valueOf(lastSeenBottomTabIdentifier) : null;
                    String strO = enumC3570zValueOf != null ? enumC3570zValueOf.o() : null;
                    NavTabsViewModel.INSTANCE.getClass();
                    String strO2 = NavTabsViewModel.DEFAULT_START_TAB.o();
                    C3569y c3569y2 = linkedHashMap.containsKey(strO) ? (C3569y) linkedHashMap.get(strO) : linkedHashMap.containsKey(strO2) ? (C3569y) linkedHashMap.get(strO2) : (C3569y) p042bi.v.c0(linkedHashMap.values());
                    EnumC3570z enumC3570z4 = c3569y2 != null ? c3569y2.f42696a : null;
                    ComponentCallbacksC2867o componentCallbacksC2867oE2 = musicContentFragment.getChildFragmentManager().E(enumC3570z4 != null ? enumC3570z4.name() : null);
                    if (bundle == null && componentCallbacksC2867oE2 == null && enumC3570z4 != null) {
                        androidx.fragment.app.G childFragmentManager4 = musicContentFragment.getChildFragmentManager();
                        kotlin.jvm.internal.l.f(childFragmentManager4, "getChildFragmentManager(...)");
                        C2853a c2853aM1 = musicContentFragment.m1(enumC3570z4, hB, childFragmentManager4);
                        c2853aM1.f(new Z0(musicContentFragment, 3));
                        c2853aM1.h(false);
                        musicContentFragment.getChildFragmentManager().B();
                    }
                    musicContentFragment.s1().setPreviousTopLevelNavDestinations(list);
                    if (!z10) {
                        boolean z16 = musicContentFragment.getResources().getBoolean(R.bool.skip_letter_spacing_nav_tabs);
                        for (String str : musicContentFragment.f41447f) {
                            ArrayList<View> arrayList2 = new ArrayList<>();
                            Q4 q14 = musicContentFragment.f41442a;
                            if (q14 == null) {
                                kotlin.jvm.internal.l.m("binding");
                                throw null;
                            }
                            BottomNavigationView bottomNavigationView5 = q14.f70867Z;
                            if (bottomNavigationView5 != null) {
                                bottomNavigationView5.findViewsWithText(arrayList2, str, 1);
                            }
                            Iterator<View> it4 = arrayList2.iterator();
                            kotlin.jvm.internal.l.f(it4, "iterator(...)");
                            while (it4.hasNext()) {
                                View next2 = it4.next();
                                kotlin.jvm.internal.l.f(next2, "next(...)");
                                View view = next2;
                                if (view instanceof TextView) {
                                    TextView textView = (TextView) view;
                                    Pair pair2 = R.id.navigation_bar_item_small_label_view == textView.getId() ? new Pair(Boolean.TRUE, Integer.valueOf(R.id.navigation_bar_item_large_label_view)) : new Pair(Boolean.FALSE, Integer.valueOf(R.id.navigation_bar_item_small_label_view));
                                    boolean zBooleanValue = ((Boolean) pair2.component1()).booleanValue();
                                    int iIntValue = ((Number) pair2.component2()).intValue();
                                    boolean z17 = !z16;
                                    i1.q(textView, null, new p140g8.a(O1.q.p(4294967296L, com.apple.android.music.utils.f1.c(textView.getTextSize(), textView.getContext())), !zBooleanValue ? R.font.bold : R.font.medium, 28, 0L), z17, 2);
                                    ViewParent parent = textView.getParent();
                                    ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                                    View viewFindViewById = viewGroup2 != null ? viewGroup2.findViewById(iIntValue) : null;
                                    if (!(viewFindViewById instanceof TextView)) {
                                        break;
                                    }
                                    TextView textView2 = (TextView) viewFindViewById;
                                    i1.q(textView2, null, new p140g8.a(O1.q.p(4294967296L, com.apple.android.music.utils.f1.c(textView2.getTextSize(), textView2.getContext())), zBooleanValue ? R.font.bold : R.font.medium, 28, 0L), z17, 2);
                                    break;
                                }
                            }
                        }
                    } else {
                        ActivityC2871t activity4 = musicContentFragment.getActivity();
                        MainActivity mainActivity4 = activity4 instanceof MainActivity ? (MainActivity) activity4 : null;
                        if (mainActivity4 != null && (navigationViewG4 = mainActivity4.g1()) != null && navigationViewG4.getChildCount() != 0) {
                            View childAt = navigationViewG4.getChildAt(0);
                            if ((childAt instanceof RecyclerView) && musicContentFragment.f41446e == null) {
                                p pVar = new p((RecyclerView) childAt);
                                RecyclerView.f adapter = ((RecyclerView) childAt).getAdapter();
                                if (adapter != null) {
                                    adapter.t(pVar);
                                }
                                musicContentFragment.f41446e = pVar;
                            }
                        }
                        ActivityC2871t activity5 = musicContentFragment.getActivity();
                        MainActivity mainActivity5 = activity5 instanceof MainActivity ? (MainActivity) activity5 : null;
                        if (mainActivity5 != null && (drawerLayoutF2 = mainActivity5.f1()) != null) {
                            drawerLayoutF2.setDrawerLockMode(3);
                        }
                    }
                    MusicContentFragment.i iVar = musicContentFragment.f41445d;
                    if (iVar != null) {
                        iVar.c();
                    }
                }
                C1722s c1722s = musicContentFragment.f41450j;
                Unit unit = Unit.f62964a;
                c1722s.m0(unit);
                return unit;
            }
        }));
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        C1812w c1812w = new C1812w(contextRequireContext);
        T t9 = c1812w.f14735b.f16906s;
        Context contextRequireContext2 = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext2, "requireContext(...)");
        androidx.fragment.app.G childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.l.f(childFragmentManager, "getChildFragmentManager(...)");
        t9.a(new FragmentNavigator(contextRequireContext2, childFragmentManager, R.id.tab_navigation_host));
        final O4.H hB = c1812w.c().b(R.navigation.tab_navigation);
        F7.p pVar = new F7.p(this, 3);
        if (z10) {
            Q4 q12 = this.f41442a;
            if (q12 == null) {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
            ComposeView composeView = q12.f70874g0;
            if (composeView != null) {
                composeView.setViewCompositionStrategy(p1.i1.c.f67935a);
                composeView.setContent(new H0.h(712600207, new com.apple.android.music.common.fragment.s(this, hB, pVar), true));
            }
            ActivityC2871t activity2 = getActivity();
            MainActivity mainActivity2 = activity2 instanceof MainActivity ? (MainActivity) activity2 : null;
            if (mainActivity2 != null && (drawerLayoutF1 = mainActivity2.f1()) != null) {
                drawerLayoutF1.a(new com.apple.android.music.common.fragment.t(composeView, q12.f70873f0));
            }
            if (this.f41439M == null) {
                this.f41439M = new com.apple.android.music.common.fragment.k(this, hB, pVar, mainActivity);
            }
            if (mainActivity != null && (navigationViewG2 = mainActivity.g1()) != null) {
                navigationViewG2.setNavigationItemSelectedListener(this.f41439M);
            }
        } else {
            Q4 q13 = this.f41442a;
            if (q13 == null) {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
            BottomNavigationView bottomNavigationView3 = q13.f70867Z;
            if (bottomNavigationView3 != null) {
                bottomNavigationView3.setOnItemSelectedListener(new uf.j.b() { // from class: com.apple.android.music.common.fragment.j
                    @Override // uf.j.b
                    public final boolean a(MenuItem item) {
                        kotlin.jvm.internal.l.g(item, "item");
                        MusicContentFragment musicContentFragment = this.f41560a;
                        androidx.fragment.app.G childFragmentManager2 = musicContentFragment.getChildFragmentManager();
                        kotlin.jvm.internal.l.f(childFragmentManager2, "getChildFragmentManager(...)");
                        C2853a c2853aL1 = musicContentFragment.l1(item, hB, childFragmentManager2);
                        c2853aL1.c(null);
                        c2853aL1.h(false);
                        musicContentFragment.getChildFragmentManager().B();
                        return true;
                    }
                });
            }
            Q4 q14 = this.f41442a;
            if (q14 == null) {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
            BottomNavigationView bottomNavigationView4 = q14.f70867Z;
            if (bottomNavigationView4 != null) {
                bottomNavigationView4.setOnItemReselectedListener(new G4.E(pVar, 4));
            }
            s1().setTopNavTabsCoordinates(null);
        }
        i iVar = new i(new WeakReference(menu), this, z10);
        iVar.c();
        getChildFragmentManager().b(iVar);
        this.f41445d = iVar;
        Q4 q15 = this.f41442a;
        if (q15 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        BottomNavigationView bottomNavigationView5 = q15.f70867Z;
        if (bottomNavigationView5 != null) {
            p365rf.A.b(bottomNavigationView5, new B0());
        }
        Q4 q16 = this.f41442a;
        if (q16 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        View view = q16.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        super.onDestroy();
        C3890e.G(this.f41451k);
        C3890e.H(this.l);
        p182ia.a.f(this);
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.m(C3890e.f46359a);
        }
        C3890e.release();
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        com.apple.android.music.common.fragment.p pVar;
        RecyclerView.f adapter;
        Unit unit;
        super.onDestroyView();
        ExtensionsKt.x(r1().getLiveMiniPlayerHeight(), 0);
        ExtensionsKt.x(r1().getLiveNavTabsHeight(), 0);
        s1().setTopNavTabsCoordinates(null);
        ActivityC2871t activity = getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
        if (mainActivity != null) {
            DrawerLayout drawerLayoutF1 = mainActivity.f1();
            if (drawerLayoutF1 != null) {
                drawerLayoutF1.setDrawerLockMode(1);
            }
            NavigationView navigationViewG1 = mainActivity.g1();
            if (navigationViewG1 != null) {
                int headerCount = navigationViewG1.getHeaderCount();
                for (int i10 = 0; i10 < headerCount; i10++) {
                    p365rf.l lVar = navigationViewG1.f54921j;
                    lVar.f75066b.removeView(lVar.f75066b.getChildAt(i10));
                    if (lVar.f75066b.getChildCount() <= 0) {
                        NavigationMenuView navigationMenuView = lVar.f75064a;
                        navigationMenuView.setPadding(0, lVar.f75067b0, 0, navigationMenuView.getPaddingBottom());
                    }
                }
                Menu menu = navigationViewG1.getMenu();
                kotlin.jvm.internal.l.f(menu, "getMenu(...)");
                for (int size = menu.size() - 1; -1 < size; size--) {
                    Menu menu2 = navigationViewG1.getMenu();
                    kotlin.jvm.internal.l.f(menu2, "getMenu(...)");
                    MenuItem item = menu2.getItem(size);
                    if (item != null) {
                        menu2.removeItem(item.getItemId());
                        unit = Unit.f62964a;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        throw new IndexOutOfBoundsException();
                    }
                }
                if (navigationViewG1.getChildCount() != 0) {
                    View childAt = navigationViewG1.getChildAt(0);
                    if ((childAt instanceof RecyclerView) && (pVar = this.f41446e) != null && (adapter = ((RecyclerView) childAt).getAdapter()) != null) {
                        adapter.v(pVar);
                    }
                }
            }
        }
        this.f41447f.clear();
        this.f41446e = null;
        this.f41439M = null;
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        PlayerMainFragment playerMainFragmentQ1 = q1();
        if (playerMainFragmentQ1 != null) {
            playerMainFragmentQ1.r1();
        } else {
            new IllegalStateException();
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        Q4 q10 = this.f41442a;
        if (q10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        p1.i1.c cVar = p1.i1.c.f67935a;
        ComposeView composeView = q10.f70872e0;
        composeView.setViewCompositionStrategy(cVar);
        composeView.setContent(C3465b.f41535b);
        Q4 q11 = this.f41442a;
        if (q11 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        View decorView = requireActivity().getWindow().getDecorView();
        kotlin.jvm.internal.l.f(decorView, "getDecorView(...)");
        com.apple.android.music.common.fragment.h hVar = new com.apple.android.music.common.fragment.h(q11, 0, decorView);
        BlurView blurView = q11.f70866Y;
        if (blurView != null) {
            hVar.invoke(blurView);
        }
        BlurView blurView2 = q11.f70873f0;
        if (blurView2 != null) {
            hVar.invoke(blurView2);
        }
        BlurView miniPlayerBlur = q11.f70869b0;
        kotlin.jvm.internal.l.f(miniPlayerBlur, "miniPlayerBlur");
        hVar.invoke(miniPlayerBlur);
        r1().getFloatingElementColorScheme().observe(getViewLifecycleOwner(), new MusicContentFragment$sam$androidx_lifecycle_Observer$0(new C1811v(this, 1, view)));
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new com.apple.android.music.common.fragment.v(this, view, null), 3);
        androidx.lifecycle.C viewLifecycleOwner2 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner2), null, null, new p(null), 3);
        androidx.lifecycle.C viewLifecycleOwner3 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner3), null, null, new q(null), 3);
    }

    public final void p1() {
        MutableLiveData<PlayerMainFragment.l> mutableLiveData;
        boolean zN1 = n1();
        PlayerMainFragment playerMainFragmentQ1 = q1();
        PlayerMainFragment.l value = (playerMainFragmentQ1 == null || (mutableLiveData = playerMainFragmentQ1.f46642X) == null) ? null : mutableLiveData.getValue();
        PlayerMainFragment.l lVar = PlayerMainFragment.l.QUEUE;
        if (value != lVar) {
            if (zN1) {
                androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C1699g.c(E.a.g(viewLifecycleOwner), null, null, new h(null), 3);
            } else {
                PlayerMainFragment playerMainFragmentQ2 = q1();
                if (playerMainFragmentQ2 != null) {
                    playerMainFragmentQ2.s1(lVar, null);
                }
            }
        }
        W7.d.a();
    }

    public final PlayerMainFragment q1() {
        ComponentCallbacksC2867o componentCallbacksC2867oD = getChildFragmentManager().D(R.id.player_sheet_container);
        if (componentCallbacksC2867oD instanceof PlayerMainFragment) {
            return (PlayerMainFragment) componentCallbacksC2867oD;
        }
        return null;
    }

    public final MainActivityViewModel r1() {
        return (MainActivityViewModel) this.f41452x.getValue();
    }

    public final NavTabsViewModel s1() {
        return (NavTabsViewModel) this.f41453y.getValue();
    }
}
