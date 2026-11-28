package com.apple.android.music.common.fragment;

import ai.C8531h;
import ai.C8541r;
import ai.InterfaceC8534k;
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
import androidx.compose.p555ui.platform.ComposeView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.C8878g;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.C9037x;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9191y;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.lifecycle.MutableLiveData;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10076o;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.C11191a;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C12177y;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.NavTabsViewModel;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.C12079G;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.model.MediaPlayerException;
import com.apple.android.music.playback.model.NetworkConnectionDeniedException;
import com.apple.android.music.playback.model.PlaybackQueueReplaceException;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.UtilsKt;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.player.C13653e;
import com.apple.android.music.player.C13658f1;
import com.apple.android.music.player.InterfaceC13590D0;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.radio3.RadioViewModel;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15566i1;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.PlayerActivityViewModel;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import eightbitlab.com.blurview.BlurView;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p000A.C0002c;
import p010Aa.C0100f;
import p025B3.C0236h;
import p032Ba.C0326l0;
import p035Bd.C0354c;
import p046C2.C0475a;
import p047C3.C0514b;
import p075D9.ViewOnClickListenerC0825b;
import p087E.C0911a;
import p116F7.C1333p;
import p118F9.C1357c;
import p118F9.C1363i;
import p118F9.C1364j;
import p134G4.C1509E;
import p145Gf.ViewOnClickListenerC1685m;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2044B0;
import p170I.C2085W0;
import p174I3.C2248v;
import p196J4.C2544B;
import p196J4.C2775r4;
import p196J4.C2799v4;
import p196J4.C2806x;
import p196J4.RunnableC2664Z0;
import p262M9.AbstractC3660e;
import p262M9.C3671p;
import p292Nj.C4059J0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4125s;
import p292Nj.InterfaceC4052G;
import p295O1.C4303q;
import p298O4.C4350G;
import p298O4.C4351H;
import p298O4.C4362T;
import p298O4.C4384q;
import p298O4.C4388u;
import p298O4.C4389v;
import p298O4.C4390w;
import p313Oj.AbstractC4538e;
import p355Qj.C4853a0;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4879n0;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5562V;
import p377S.InterfaceC5577b1;
import p388Sa.C5768E;
import p389Sb.C6075j1;
import p389Sb.C6089l1;
import p436Uj.C6890q;
import p438V0.C6997i0;
import p438V0.C7017y;
import p465W7.C7422d;
import p496Xj.C7858c;
import p533Zf.InterfaceFutureC8297q;
import p559b1.AbstractC9746g;
import p559b1.C9743d;
import p559b1.C9744e;
import p559b1.C9751l;
import p567b9.C9888i;
import p568bc.C9916a;
import p568bc.C9920e;
import p568bc.C9922g;
import p568bc.C9927l;
import p609e.AbstractC18209t;
import p609e.ActivityC18198i;
import p609e.C18214y;
import p628f.C18348g;
import p656g8.C18688a;
import p658gc.C18715d;
import p661h.AbstractC18834c;
import p671ha.InterfaceC18895e;
import p679hi.InterfaceC18961a;
import p681i.C19026f;
import p692ia.C19132a;
import p712ja.C19465u0;
import p725k2.C19644d;
import p771n2.C20727a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.InterfaceC21454i1;
import p829q8.AbstractC22146Q4;
import p837qi.C22829a;
import p855rf.C22957A;
import p855rf.C22972l;
import p862s0.C23010f;
import p865s3.AbstractC23015a;
import p876t3.C23265b;
import p900uf.AbstractC23524j;
import p920w0.C23957N1;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p943x2.C24878W;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;
import p987z3.C25703D;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0003\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0013²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0012\u001a\u0004\u0018\u00010\u00118\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/common/fragment/MusicContentFragment;", "Lcom/apple/android/music/common/fragment/a;", "Lha/e;", "Lcom/apple/android/music/player/D0;", "<init>", "()V", "e", "c", "d", "Lcom/apple/android/music/common/BaseActivityFragmentViewModel;", "eventNotifier", "LBa/l0;", "kotlin.jvm.PlatformType", "colorScheme", "", "Lcom/apple/android/music/common/y;", "navTabList", "", "libraryTabName", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MusicContentFragment extends C11883a implements InterfaceC18895e, InterfaceC13590D0 {

    /* JADX INFO: renamed from: U */
    public static final /* synthetic */ int f42628U = 0;

    /* JADX INFO: renamed from: H */
    public final C9163d0 f42629H;

    /* JADX INFO: renamed from: L */
    public final C9163d0 f42630L;

    /* JADX INFO: renamed from: M */
    public C11893k f42631M;

    /* JADX INFO: renamed from: Q */
    public final C11856f f42632Q;

    /* JADX INFO: renamed from: T */
    public final AbstractC18834c<Intent> f42633T;

    /* JADX INFO: renamed from: a */
    public AbstractC22146Q4 f42634a;

    /* JADX INFO: renamed from: b */
    public LayerDrawable f42635b;

    /* JADX INFO: renamed from: c */
    public BottomSheetBehavior<View> f42636c;

    /* JADX INFO: renamed from: d */
    public C11859i f42637d;

    /* JADX INFO: renamed from: e */
    public C11898p f42638e;

    /* JADX INFO: renamed from: g */
    public Boolean f42640g;

    /* JADX INFO: renamed from: h */
    public Boolean f42641h;

    /* JADX INFO: renamed from: x */
    public final C9163d0 f42645x;

    /* JADX INFO: renamed from: y */
    public final C9163d0 f42646y;

    /* JADX INFO: renamed from: f */
    public final ArrayList f42639f = new ArrayList();

    /* JADX INFO: renamed from: j */
    public C4125s f42642j = new C4125s();

    /* JADX INFO: renamed from: k */
    public final C11853c f42643k = new C11853c();

    /* JADX INFO: renamed from: l */
    public final C11854d f42644l = new C11854d();

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$A */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11847A extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11847A() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return MusicContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$B */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11848B extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11848B() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return MusicContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$C */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11849C extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11849C() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = MusicContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$D */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.MusicContentFragment$videoResultLauncher$1$1", m24904f = "MusicContentFragment.kt", m24905l = {C13449BR.isInUberHeader, 1924}, m24906m = "invokeSuspend")
    public static final class C11850D extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42650a;

        /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$D$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC21222a<Unit> {
            @Override // p803oi.InterfaceC21222a
            public final Unit invoke() {
                PushNotificationsHandler.showPendingDialogs();
                return Unit.f64582a;
            }
        }

        public C11850D(Continuation<? super C11850D> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MusicContentFragment.this.new C11850D(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11850D) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0063  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
        
            if (androidx.lifecycle.C9177k0.m12817a(r3, r4, r5, r6, r7, r9) == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42650a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f42650a = 1;
                obj = C12079G.m16149i(MusicContentFragment.this, this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
            AbstractC9187u lifecycle = ((InterfaceC9131C) obj).getLifecycle();
            AbstractC9187u.b bVar = AbstractC9187u.b.RESUMED;
            C7858c c7858c = C4087Y.f13770a;
            AbstractC4538e abstractC4538eMo6852z0 = C6890q.f23247a.mo6852z0();
            boolean zMo6126o0 = abstractC4538eMo6852z0.mo6126o0(getContext());
            if (zMo6126o0) {
                a aVar = new a();
                this.f42650a = 2;
            } else {
                if (lifecycle.mo12770b() == AbstractC9187u.b.DESTROYED) {
                    throw new C9191y(null);
                }
                if (lifecycle.mo12770b().compareTo(bVar) >= 0) {
                    PushNotificationsHandler.showPendingDialogs();
                    Unit unit = Unit.f64582a;
                } else {
                    a aVar2 = new a();
                    this.f42650a = 2;
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11851a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f42652a;

        public C11851a(boolean z10) {
            this.f42652a = z10;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            long j10;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C9743d c9743dM14050b = C23010f.f76897a;
                if (c9743dM14050b == null) {
                    C9743d.a aVar = new C9743d.a("Filled.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i10 = C9751l.f35502a;
                    C6997i0 c6997i0 = new C6997i0(C7017y.f23605b);
                    C9744e c9744e = new C9744e();
                    c9744e.m14056f(15.5f, 14.0f);
                    c9744e.m14053c(-0.79f);
                    c9744e.m14055e(-0.28f, -0.27f);
                    ArrayList<AbstractC9746g> arrayList = c9744e.f35392a;
                    arrayList.add(new AbstractC9746g.c(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f));
                    arrayList.add(new AbstractC9746g.c(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f));
                    c9744e.m14057g(3.0f, 5.91f, 3.0f, 9.5f);
                    c9744e.m14057g(5.91f, 16.0f, 9.5f, 16.0f);
                    c9744e.m14052b(1.61f, 0.0f, 3.09f, -0.59f, 4.23f, -1.57f);
                    c9744e.m14055e(0.27f, 0.28f);
                    c9744e.m14059i(0.79f);
                    c9744e.m14055e(5.0f, 4.99f);
                    c9744e.m14054d(20.49f, 19.0f);
                    c9744e.m14055e(-4.99f, -5.0f);
                    c9744e.m14051a();
                    c9744e.m14056f(9.5f, 14.0f);
                    arrayList.add(new AbstractC9746g.c(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f));
                    c9744e.m14057g(7.01f, 5.0f, 9.5f, 5.0f);
                    c9744e.m14057g(14.0f, 7.01f, 14.0f, 9.5f);
                    c9744e.m14057g(11.99f, 14.0f, 9.5f, 14.0f);
                    c9744e.m14051a();
                    C9743d.a.m14049a(aVar, arrayList, c6997i0);
                    c9743dM14050b = aVar.m14050b();
                    C23010f.f76897a = c9743dM14050b;
                }
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.show_navigation_drawer);
                if (this.f42652a) {
                    interfaceC25604n2.mo31810P(134884066);
                    j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36170J;
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(134973253);
                    j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z;
                    interfaceC25604n2.mo31804J();
                }
                C23984R1.m30322c(c9743dM14050b, strM6520s, null, j10, interfaceC25604n2, 0, 4);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11852b implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C12177y f42654b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f42655c;

        public C11852b(C12177y c12177y, boolean z10) {
            this.f42654b = c12177y;
            this.f42655c = z10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
            long j10;
            InterfaceC5577b1 FilledTonalToggleButton = interfaceC5577b1;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(FilledTonalToggleButton, "$this$FilledTonalToggleButton");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC25623t0 interfaceC25623t0M16722g = C13012j.m16722g(MusicContentFragment.this.m16030r1().getLibraryTabName(), interfaceC25604n2);
                C12177y c12177y = this.f42654b;
                String str = c12177y.f43902a == EnumC12179z.LIBRARY ? (String) interfaceC25623t0M16722g.getValue() : null;
                if (str == null) {
                    EnumC12179z enumC12179z = c12177y.f43902a;
                    String strM16209p = enumC12179z != null ? enumC12179z.m16209p() : null;
                    str = strM16209p == null ? "null" : strM16209p;
                }
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36267u.m24823d(interfaceC25604n2);
                if (this.f42655c) {
                    interfaceC25604n2.mo31810P(135968322);
                    j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36170J;
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(136057509);
                    j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z;
                    interfaceC25604n2.mo31804J();
                }
                C23995S5.m30325b(str, null, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 0, 0, 131066);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class C11853c implements InterfaceC25705F.c {

        /* JADX INFO: renamed from: a */
        public boolean f42656a;

        /* JADX INFO: renamed from: b */
        public C4059J0 f42657b;

        /* JADX INFO: renamed from: c */
        public C4059J0 f42658c;

        public C11853c() {
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0045  */
        /* JADX INFO: renamed from: i */
        public static final void m16032i(C11853c c11853c) {
            Surface surfaceM17393k1;
            c11853c.getClass();
            C3671p.f12510a.getClass();
            if (C3671p.f12514e && c11853c.f42656a) {
                C3671p.f12514e = false;
                MusicContentFragment musicContentFragment = MusicContentFragment.this;
                PlayerMainFragment playerMainFragmentM16029q1 = musicContentFragment.m16029q1();
                if (playerMainFragmentM16029q1 != null) {
                    if (playerMainFragmentM16029q1.m17396n1()) {
                        surfaceM17393k1 = playerMainFragmentM16029q1.m17393k1();
                    } else {
                        BottomSheetBehavior<View> bottomSheetBehavior = playerMainFragmentM16029q1.f47920c;
                        if ((bottomSheetBehavior != null ? bottomSheetBehavior.f55859n0 : -1) == 1) {
                            surfaceM17393k1 = playerMainFragmentM16029q1.m17393k1();
                        } else {
                            SurfaceTexture surfaceTexture = playerMainFragmentM16029q1.f47922d.f73398a0.f73075k0.getVideoDisplay().getSurfaceTexture();
                            surfaceM17393k1 = surfaceTexture != null ? new Surface(surfaceTexture) : null;
                        }
                    }
                    if (surfaceM17393k1 != null) {
                        playerMainFragmentM16029q1.m17403u1(surfaceM17393k1);
                    }
                } else {
                    new IllegalStateException();
                }
                ActivityC9033t activity = musicContentFragment.getActivity();
                if (activity != null) {
                    musicContentFragment.f42633T.mo12333a(new Intent(activity, (Class<?>) FullScreenVideoActivity.class), new C19644d.a(ActivityOptions.makeCustomAnimation(activity, R.anim.activity_fade_in, R.anim.activity_fade_out)));
                }
            }
        }

        /* JADX INFO: renamed from: j */
        public final void m16033j(C25746y mediaMetadata) {
            C19981l.m26525g(mediaMetadata, "mediaMetadata");
            Bundle bundle = mediaMetadata.f89108J;
            if (bundle == null) {
                return;
            }
            C9163d0 c9163d0 = MusicContentFragment.this.f42630L;
            ((PlayerActivityViewModel) c9163d0.getValue()).setAttributeValue(41, bundle.getString(MediaSessionConstants.METADATA_KEY_MEDIA_ID));
            ((PlayerActivityViewModel) c9163d0.getValue()).setAttributeValue(39, Long.valueOf(bundle.getLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID)));
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onEvents(InterfaceC25705F player, InterfaceC25705F.b bVar) {
            C19981l.m26525g(player, "player");
            if (bVar.f88380a.m32148a(4, 5)) {
                boolean z10 = false;
                boolean z11 = player.mo4100c() != null;
                C4059J0 c4059j0 = this.f42657b;
                if (c4059j0 != null) {
                    c4059j0.mo6132a(null);
                }
                MusicContentFragment musicContentFragment = MusicContentFragment.this;
                this.f42657b = C4101g.m6221c(C0911a.m1575g(musicContentFragment), null, null, new C11894l(musicContentFragment, z11, null), 3);
                if (z11) {
                    if (player.mo4084O().f88618a != 0 && player.mo4084O().f88619b != 0) {
                        z10 = true;
                    }
                    this.f42656a = z10;
                    if (player.getPlayWhenReady()) {
                        C4059J0 c4059j1 = this.f42658c;
                        if (c4059j1 != null) {
                            c4059j1.mo6132a(null);
                        }
                        this.f42658c = C4101g.m6221c(C0911a.m1575g(musicContentFragment), null, null, new C11895m(musicContentFragment, this, null), 3);
                    }
                } else {
                    this.f42656a = false;
                }
                ((PlayerActivityViewModel) musicContentFragment.f42630L.getValue()).setAttributeValue(40, Integer.valueOf(C13658f1.m17309b(player.getPlaybackState(), player.getPlayWhenReady())));
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onMediaMetadataChanged(C25746y mediaMetadata) {
            C19981l.m26525g(mediaMetadata, "mediaMetadata");
            m16033j(mediaMetadata);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPlayerError(C25703D error) {
            ActivityC9033t activity;
            C19981l.m26525g(error, "error");
            Throwable cause = error.getCause();
            MediaPlayerException mediaPlayerException = cause instanceof MediaPlayerException ? (MediaPlayerException) cause : null;
            if (mediaPlayerException == null) {
                return;
            }
            mediaPlayerException.getType();
            Objects.toString(mediaPlayerException.getCause());
            if ((mediaPlayerException.getType() != 14 && !(mediaPlayerException.getCause() instanceof NetworkConnectionDeniedException)) || (activity = MusicContentFragment.this.getActivity()) == null || activity.m12337M().m12166Q()) {
                return;
            }
            C18715d.m24829d().getClass();
            boolean zM24831f = C18715d.m24831f(activity);
            boolean z10 = C18715d.m24830e(activity) && !C19465u0.m25819a();
            if (!zM24831f) {
                C18715d.m24835j(activity, mediaPlayerException.getType(), null);
            } else if (z10) {
                C18715d.m24836k(activity);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class C11854d implements C2806x.a {
        public C11854d() {
        }

        @Override // p196J4.C2544B.a
        /* JADX INFO: renamed from: i */
        public final InterfaceFutureC8297q<C2799v4> mo4140i(C2544B mediaController, C2775r4 c2775r4, Bundle args) {
            BaseActivity baseActivity;
            int i10 = 1;
            int i11 = 6;
            C19981l.m26525g(mediaController, "mediaController");
            C19981l.m26525g(args, "args");
            String str = c2775r4.f9098b;
            int iHashCode = str.hashCode();
            MusicContentFragment musicContentFragment = MusicContentFragment.this;
            if (iHashCode != 1146745843) {
                if (iHashCode != 1407071861) {
                    if (iHashCode == 1538136545 && str.equals(MediaSessionConstants.EVENT_OVERWRITE_CAST_REMOTE_QUEUE)) {
                        ActivityC9033t activity = musicContentFragment.getActivity();
                        baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                        if (baseActivity != null) {
                            baseActivity.m15963H0(new C0475a(mediaController, i11));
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
                            AbstractC22146Q4 abstractC22146Q4 = musicContentFragment.f42634a;
                            if (abstractC22146Q4 == null) {
                                C19981l.m26531m("binding");
                                throw null;
                            }
                            C7422d.m9866e(abstractC22146Q4.f31017d, iConvertTypesForQueueItemsAdded, C7422d.c.PLAY_NEXT, new ViewOnClickListenerC0825b(musicContentFragment, i10));
                        } else if (i12 == 10) {
                            AbstractC22146Q4 abstractC22146Q5 = musicContentFragment.f42634a;
                            if (abstractC22146Q5 == null) {
                                C19981l.m26531m("binding");
                                throw null;
                            }
                            C7422d.m9866e(abstractC22146Q5.f31017d, iConvertTypesForQueueItemsAdded, C7422d.c.ADDED_TO_QUEUE, new ViewOnClickListenerC1685m(musicContentFragment, i10));
                        }
                    }
                }
            } else if (str.equals(MediaSessionConstants.EVENT_QUEUE_REPLACE_EXCEPTION)) {
                ActivityC9033t activity2 = musicContentFragment.getActivity();
                baseActivity = activity2 instanceof BaseActivity ? (BaseActivity) activity2 : null;
                if (baseActivity != null) {
                    PlaybackQueueItemProvider playbackQueueItemProvider = (PlaybackQueueItemProvider) ExtensionsKt.m19304j(args, MediaSessionConstants.ACTION_ARGUMENT_PROVIDER, PlaybackQueueItemProvider.class);
                    if (playbackQueueItemProvider != null) {
                        C13606L0.m17224S(baseActivity, new PlaybackQueueReplaceException(playbackQueueItemProvider, args.getInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_REPLACE_REMAINING_COUNT)));
                    }
                } else {
                    Objects.toString(musicContentFragment.getActivity());
                }
            }
            return C1363i.m2294e(0);
        }

        @Override // p196J4.C2544B.a
        /* JADX INFO: renamed from: l */
        public final void mo4142l(C2544B controller) {
            C19981l.m26525g(controller, "controller");
            controller.mo4120m(C13653e.f47630a);
        }

        @Override // p196J4.C2544B.a
        /* JADX INFO: renamed from: u */
        public final void mo4143u(C2544B controller, Bundle extras) {
            C19981l.m26525g(controller, "controller");
            C19981l.m26525g(extras, "extras");
            if (extras.containsKey(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED)) {
                boolean z10 = extras.getBoolean(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED);
                MusicContentFragment musicContentFragment = MusicContentFragment.this;
                ActivityC9033t activity = musicContentFragment.getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                if (baseActivity != null) {
                    baseActivity.m15967M0(new C0100f(musicContentFragment, 6), z10);
                } else {
                    Objects.toString(musicContentFragment.getActivity());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class C11855e extends AbstractC3660e {
        public C11855e() {
            this.f12482a = MusicContentFragment.this.f42636c;
        }

        @Override // p262M9.AbstractC3660e
        /* JADX INFO: renamed from: a */
        public final boolean mo5661a() {
            return false;
        }

        @Override // p262M9.AbstractC3660e
        /* JADX INFO: renamed from: b */
        public final void mo5662b(float f10) {
            MusicContentFragment musicContentFragment = MusicContentFragment.this;
            if (musicContentFragment.f42634a == null) {
                return;
            }
            float fMax = Math.max(0.0f, f10);
            float f11 = this.f12483b * fMax;
            if (this.f12482a != null) {
                AbstractC22146Q4 abstractC22146Q4 = musicContentFragment.f42634a;
                if (abstractC22146Q4 == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                if (abstractC22146Q4 == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
            }
            int iM27293i = C20727a.m27293i(-16777216, C22829a.m29134b(f11 * 255));
            AbstractC22146Q4 abstractC22146Q5 = musicContentFragment.f42634a;
            if (abstractC22146Q5 == null) {
                C19981l.m26531m("binding");
                throw null;
            }
            abstractC22146Q5.f72578c0.setBackgroundColor(iM27293i);
            float fExp = 1 - ((float) Math.exp((-20) * fMax));
            Integer value = musicContentFragment.m16030r1().getLiveNavBarHeight().getValue();
            int iIntValue = value != null ? value.intValue() : 0;
            AbstractC22146Q4 abstractC22146Q6 = musicContentFragment.f42634a;
            if (abstractC22146Q6 == null) {
                C19981l.m26531m("binding");
                throw null;
            }
            BottomNavigationView bottomNavigationView = abstractC22146Q6.f72575Z;
            if (bottomNavigationView != null) {
                bottomNavigationView.setTranslationY((bottomNavigationView.getHeight() + iIntValue) * fExp);
                Unit unit = Unit.f64582a;
            }
            AbstractC22146Q4 abstractC22146Q7 = musicContentFragment.f42634a;
            if (abstractC22146Q7 == null) {
                C19981l.m26531m("binding");
                throw null;
            }
            BlurView blurView = abstractC22146Q7.f72574Y;
            if (blurView != null) {
                blurView.setTranslationY(fExp * (blurView.getHeight() + iIntValue));
                Unit unit2 = Unit.f64582a;
            }
        }

        @Override // p262M9.AbstractC3660e
        /* JADX INFO: renamed from: c */
        public final void mo5663c(int i10) {
            C18214y c18214yMo12349m0;
            MusicContentFragment musicContentFragment = MusicContentFragment.this;
            ActivityC9033t activity = musicContentFragment.getActivity();
            if (activity == null) {
                return;
            }
            C24878W c24878w = new C24878W(activity.getWindow(), activity.getWindow().getDecorView());
            C11856f c11856f = musicContentFragment.f42632Q;
            if (i10 != 3) {
                if (i10 != 4) {
                    return;
                }
                c11856f.m24229e();
                Boolean bool = musicContentFragment.f42640g;
                if (bool != null) {
                    c24878w.m31023b(bool.booleanValue());
                }
                Boolean bool2 = musicContentFragment.f42641h;
                if (bool2 != null) {
                    c24878w.m31022a(bool2.booleanValue());
                }
                musicContentFragment.f42640g = null;
                musicContentFragment.f42641h = null;
                return;
            }
            ActivityC9033t activity2 = musicContentFragment.getActivity();
            if (activity2 != null && (c18214yMo12349m0 = activity2.mo12349m0()) != null) {
                InterfaceC9131C viewLifecycleOwner = musicContentFragment.getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                c18214yMo12349m0.m24231a(viewLifecycleOwner, c11856f);
            }
            if (musicContentFragment.f42640g == null) {
                C24878W.a aVar = c24878w.f84683a;
                musicContentFragment.f42640g = Boolean.valueOf(aVar.mo31025b());
                musicContentFragment.f42641h = Boolean.valueOf(aVar.mo31024a());
            }
            c24878w.m31023b(false);
            c24878w.m31022a(false);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11856f extends AbstractC18209t {
        public C11856f() {
            super(true);
        }

        @Override // p609e.AbstractC18209t
        /* JADX INFO: renamed from: b */
        public final void mo6725b() {
            MusicContentFragment musicContentFragment = MusicContentFragment.this;
            BottomSheetBehavior<View> bottomSheetBehavior = musicContentFragment.f42636c;
            if (bottomSheetBehavior == null || bottomSheetBehavior.f55859n0 != 3) {
                m24230f(false);
            } else {
                MusicContentFragment.m16015i1(musicContentFragment);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.MusicContentFragment$expandPlayerBottomSheetAndShowLyrics$1", m24904f = "MusicContentFragment.kt", m24905l = {1602}, m24906m = "invokeSuspend")
    public static final class C11857g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42663a;

        public C11857g(Continuation<? super C11857g> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MusicContentFragment.this.new C11857g(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11857g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42663a;
            MusicContentFragment musicContentFragment = MusicContentFragment.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f42663a = 1;
                if (C12079G.m16144d(musicContentFragment, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            PlayerMainFragment playerMainFragmentM16029q1 = musicContentFragment.m16029q1();
            if (playerMainFragmentM16029q1 != null) {
                playerMainFragmentM16029q1.m17401s1(PlayerMainFragment.EnumC13745l.LYRICS, null);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.MusicContentFragment$expandPlayerBottomSheetAndShowPlayerQueue$1", m24904f = "MusicContentFragment.kt", m24905l = {1582}, m24906m = "invokeSuspend")
    public static final class C11858h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42665a;

        public C11858h(Continuation<? super C11858h> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MusicContentFragment.this.new C11858h(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11858h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42665a;
            MusicContentFragment musicContentFragment = MusicContentFragment.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f42665a = 1;
                if (C12079G.m16144d(musicContentFragment, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            PlayerMainFragment playerMainFragmentM16029q1 = musicContentFragment.m16029q1();
            if (playerMainFragmentM16029q1 != null) {
                playerMainFragmentM16029q1.m17401s1(PlayerMainFragment.EnumC13745l.QUEUE, null);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11859i implements AbstractC8989G.p {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ WeakReference<Menu> f42667a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MusicContentFragment f42668b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f42669c;

        public C11859i(WeakReference<Menu> weakReference, MusicContentFragment musicContentFragment, boolean z10) {
            this.f42667a = weakReference;
            this.f42668b = musicContentFragment;
            this.f42669c = z10;
        }

        @Override // androidx.fragment.app.AbstractC8989G.p
        /* JADX INFO: renamed from: c */
        public final void mo5665c() {
            String tag;
            Menu menu = this.f42667a.get();
            MusicContentFragment musicContentFragment = this.f42668b;
            if (menu == null) {
                ArrayList<AbstractC8989G.p> arrayList = musicContentFragment.getChildFragmentManager().f31350m;
                if (arrayList != null) {
                    arrayList.remove(this);
                    return;
                }
                return;
            }
            ComponentCallbacksC9028o componentCallbacksC9028o = musicContentFragment.getChildFragmentManager().f31362y;
            Objects.toString(componentCallbacksC9028o);
            if (componentCallbacksC9028o instanceof DialogFragment) {
                return;
            }
            if (componentCallbacksC9028o != null && (tag = componentCallbacksC9028o.getTag()) != null) {
                musicContentFragment.m16031s1().setSelectedTab(EnumC12179z.valueOf(tag));
            }
            m16034d(menu, componentCallbacksC9028o);
        }

        /* JADX INFO: renamed from: d */
        public final void m16034d(Menu menu, ComponentCallbacksC9028o componentCallbacksC9028o) {
            NavigationView navigationViewM15795g1;
            int size = menu.size();
            for (int i10 = 0; i10 < size; i10++) {
                MenuItem item = menu.getItem(i10);
                if (item.hasSubMenu()) {
                    SubMenu subMenu = item.getSubMenu();
                    if (subMenu != null) {
                        m16034d(subMenu, componentCallbacksC9028o);
                    }
                } else {
                    Intent intent = item.getIntent();
                    if (C19981l.m26521c(intent != null ? intent.getAction() : null, componentCallbacksC9028o != null ? componentCallbacksC9028o.getTag() : null)) {
                        if (this.f42669c) {
                            ActivityC9033t activity = this.f42668b.getActivity();
                            MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
                            if (mainActivity != null && (navigationViewM15795g1 = mainActivity.m15795g1()) != null) {
                                navigationViewM15795g1.setCheckedItem(item.getItemId());
                            }
                        } else {
                            item.setChecked(true);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11861j extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ BaseActivityFragment f42676a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11861j(BaseActivityFragment baseActivityFragment) {
            super(0);
            this.f42676a = baseActivityFragment;
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return this.f42676a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11862k extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11861j f42677a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11862k(C11861j c11861j) {
            super(0);
            this.f42677a = c11861j;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f42677a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11863l extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f42678a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11863l(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42678a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f42678a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11864m extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f42679a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11864m(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42679a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f42679a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11865n extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ BaseActivityFragment f42680a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f42681b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11865n(BaseActivityFragment baseActivityFragment, InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42680a = baseActivityFragment;
            this.f42681b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f42681b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = this.f42680a.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC11866o implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC11866o() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            ExtensionsKt.m19318x(MusicContentFragment.this.m16030r1().getLiveNavTabsHeight(), Integer.valueOf(view.getHeight()));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$p */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.MusicContentFragment$onViewCreated$1", m24904f = "MusicContentFragment.kt", m24905l = {494}, m24906m = "invokeSuspend")
    public static final class C11867p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42683a;

        /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$p$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.MusicContentFragment$onViewCreated$1$1", m24904f = "MusicContentFragment.kt", m24905l = {497}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f42685a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ MusicContentFragment f42686b;

            /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$p$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26163a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ MusicContentFragment f42687a;

                public C26163a(MusicContentFragment musicContentFragment) {
                    this.f42687a = musicContentFragment;
                }

                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    CollectionItemView collectionItemView = ((MediaEntity) obj).toCollectionItemView(null);
                    Context contextRequireContext = this.f42687a.requireContext();
                    C19981l.m26524f(contextRequireContext, "requireContext(...)");
                    C13606L0.m17212G(contextRequireContext, collectionItemView, true);
                    return Unit.f64582a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MusicContentFragment musicContentFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f42686b = musicContentFragment;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f42686b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f42685a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    MusicContentFragment musicContentFragment = this.f42686b;
                    InterfaceC4879n0<MediaEntity> personalGenreStationResult = ((RadioViewModel) musicContentFragment.f42629H.getValue()).getPersonalGenreStationResult();
                    C26163a c26163a = new C26163a(musicContentFragment);
                    this.f42685a = 1;
                    Object objCollect = personalGenreStationResult.collect(new C4853a0.a(c26163a), this);
                    if (objCollect != obj2) {
                        objCollect = Unit.f64582a;
                    }
                    if (objCollect == obj2) {
                        return obj2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
        }

        public C11867p(Continuation<? super C11867p> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MusicContentFragment.this.new C11867p(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11867p) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42683a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                MusicContentFragment musicContentFragment = MusicContentFragment.this;
                InterfaceC9131C viewLifecycleOwner = musicContentFragment.getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
                a aVar = new a(musicContentFragment, null);
                this.f42683a = 1;
                if (C9146P.m12787b(viewLifecycleOwner, bVar, aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$q */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.MusicContentFragment$onViewCreated$2", m24904f = "MusicContentFragment.kt", m24905l = {504}, m24906m = "invokeSuspend")
    public static final class C11868q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42688a;

        /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$q$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MusicContentFragment f42690a;

            public a(MusicContentFragment musicContentFragment) {
                this.f42690a = musicContentFragment;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MainActivityViewModel.EnumC11538b enumC11538b = (MainActivityViewModel.EnumC11538b) obj;
                MainActivityViewModel.EnumC11538b enumC11538b2 = MainActivityViewModel.EnumC11538b.COLLAPSE;
                MusicContentFragment musicContentFragment = this.f42690a;
                if (enumC11538b == enumC11538b2) {
                    MusicContentFragment.m16015i1(musicContentFragment);
                } else {
                    musicContentFragment.m16026n1();
                }
                return Unit.f64582a;
            }
        }

        public C11868q(Continuation<? super C11868q> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MusicContentFragment.this.new C11868q(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11868q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42688a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                MusicContentFragment musicContentFragment = MusicContentFragment.this;
                InterfaceC4879n0<MainActivityViewModel.EnumC11538b> playerSheetSignalChannel = musicContentFragment.m16030r1().getPlayerSheetSignalChannel();
                a aVar = new a(musicContentFragment);
                this.f42688a = 1;
                if (playerSheetSignalChannel.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            throw new C8531h();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11869r extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11869r() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return MusicContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11870s extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11870s() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return MusicContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$t */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11871t extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11871t() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = MusicContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$u */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11872u extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11872u() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return MusicContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$v */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11873v extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11873v() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return MusicContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$w */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11874w extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11874w() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = MusicContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$x */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11875x extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11875x() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return MusicContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$y */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11876y extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11876y() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return MusicContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$z */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11877z extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11877z() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = MusicContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public MusicContentFragment() {
        C19966H c19966h = C19965G.f64588a;
        this.f42645x = C9009a0.m12306a(this, c19966h.mo26494b(MainActivityViewModel.class), new C11872u(), new C11873v(), new C11874w());
        this.f42646y = C9009a0.m12306a(this, c19966h.mo26494b(NavTabsViewModel.class), new C11875x(), new C11876y(), new C11877z());
        this.f42629H = C9009a0.m12306a(this, c19966h.mo26494b(RadioViewModel.class), new C11847A(), new C11848B(), new C11849C());
        this.f42630L = C9009a0.m12306a(this, c19966h.mo26494b(PlayerActivityViewModel.class), new C11869r(), new C11870s(), new C11871t());
        this.f42632Q = new C11856f();
        AbstractC18834c<Intent> abstractC18834cRegisterForActivityResult = registerForActivityResult(new C19026f(), new C2248v(this, 6));
        C19981l.m26524f(abstractC18834cRegisterForActivityResult, "registerForActivityResult(...)");
        this.f42633T = abstractC18834cRegisterForActivityResult;
    }

    /* JADX INFO: renamed from: i1 */
    public static final void m16015i1(MusicContentFragment musicContentFragment) {
        BottomSheetBehavior<View> bottomSheetBehavior = musicContentFragment.f42636c;
        if (bottomSheetBehavior == null || bottomSheetBehavior.f55859n0 != 4) {
            if ((bottomSheetBehavior == null || bottomSheetBehavior.f55859n0 != 5) && bottomSheetBehavior != null) {
                bottomSheetBehavior.m22239M(4);
            }
        }
    }

    /* JADX INFO: renamed from: j1 */
    public static final void m16016j1(MusicContentFragment musicContentFragment, boolean z10) {
        AbstractC22146Q4 abstractC22146Q4 = musicContentFragment.f42634a;
        if (abstractC22146Q4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        BlurView miniPlayerBlur = abstractC22146Q4.f72577b0;
        C19981l.m26524f(miniPlayerBlur, "miniPlayerBlur");
        miniPlayerBlur.setVisibility(z10 ? 0 : 8);
        AbstractC22146Q4 abstractC22146Q5 = musicContentFragment.f42634a;
        if (abstractC22146Q5 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        float f10 = z10 ? 1.0f : 0.0f;
        CoordinatorLayout coordinatorLayout = abstractC22146Q5.f72578c0;
        coordinatorLayout.setAlpha(f10);
        if (!coordinatorLayout.isLaidOut() || coordinatorLayout.isLayoutRequested()) {
            coordinatorLayout.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC11905w(z10));
        } else {
            coordinatorLayout.setTranslationY(z10 ? 0.0f : coordinatorLayout.getHeight());
        }
        ExtensionsKt.m19318x(musicContentFragment.m16030r1().getLiveMiniPlayerHeight(), Integer.valueOf(z10 ? musicContentFragment.getResources().getDimensionPixelSize(R.dimen.miniplayer_to_navtabs_spacing) + musicContentFragment.getResources().getDimensionPixelSize(R.dimen.miniplayer_height) : 0));
    }

    /* JADX INFO: renamed from: k1 */
    public static final void m16017k1(MusicContentFragment musicContentFragment, EnumC12179z enumC12179z) {
        C11893k c11893k;
        NavigationView navigationViewM15795g1;
        NavigationView navigationViewM15795g2;
        MenuItem checkedItem = null;
        if (!musicContentFragment.getResources().getBoolean(R.bool.useNavigationDrawer)) {
            AbstractC22146Q4 abstractC22146Q4 = musicContentFragment.f42634a;
            if (abstractC22146Q4 == null) {
                C19981l.m26531m("binding");
                throw null;
            }
            BottomNavigationView bottomNavigationView = abstractC22146Q4.f72575Z;
            if (bottomNavigationView != null) {
                bottomNavigationView.setSelectedItemId(enumC12179z.m16207n());
                return;
            }
            return;
        }
        ActivityC9033t activity = musicContentFragment.getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
        if (mainActivity != null && (navigationViewM15795g2 = mainActivity.m15795g1()) != null) {
            navigationViewM15795g2.setCheckedItem(enumC12179z.m16207n());
        }
        if (mainActivity != null && (navigationViewM15795g1 = mainActivity.m15795g1()) != null) {
            checkedItem = navigationViewM15795g1.getCheckedItem();
        }
        if (checkedItem == null || (c11893k = musicContentFragment.f42631M) == null) {
            return;
        }
        c11893k.m16046a(checkedItem);
    }

    @Override // p671ha.InterfaceC18895e
    /* JADX INFO: renamed from: D0 */
    public final List<View> mo16018D0() {
        AbstractC22146Q4 abstractC22146Q4 = this.f42634a;
        if (abstractC22146Q4 != null) {
            return C0354c.m568l(abstractC22146Q4.f72577b0);
        }
        C19981l.m26531m("binding");
        throw null;
    }

    @Override // p671ha.InterfaceC18895e
    /* JADX INFO: renamed from: O */
    public final Map<View, String> mo16019O(PlayerMainFragment.EnumC13745l enumC13745l) {
        return C10086y.f36820a;
    }

    /* JADX INFO: renamed from: f1 */
    public final void m16020f1(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1627628292);
        if ((((c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(526939210);
            boolean zMo31797C = c25613qMo31819i.mo31797C(this);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C4388u(this, 2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C23957N1.m30300b((InterfaceC21222a) objMo31795A, null, false, null, null, C11884b.f42729c, c25613qMo31819i, 1572864, 62);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10) { // from class: com.apple.android.music.common.fragment.g
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    this.f42745a.m16020f1((InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: g1 */
    public final void m16021g1(final C12177y c12177y, final long j10, final InterfaceC21233l<? super C12177y, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2061103877);
        int i11 = i10 | (c25613qMo31819i.mo31809O(c12177y) ? 4 : 2) | (c25613qMo31819i.mo31816f(j10) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 256 : 128) | (c25613qMo31819i.mo31797C(this) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            boolean z10 = c12177y.f43902a == m16031s1().getSelectedTab();
            EnumC12179z enumC12179z = EnumC12179z.SEARCH;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (c12177y.f43902a == enumC12179z) {
                c25613qMo31819i.mo31810P(1788678945);
                c25613qMo31819i.mo31810P(334798628);
                boolean z11 = ((i11 & 896) == 256) | ((i11 & 14) == 4);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (z11 || objMo31795A == c26305a) {
                    objMo31795A = new C11887e(interfaceC21233l, c12177y, 0);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                C6075j1.m8425a(z10, j10, (InterfaceC21222a) objMo31795A, null, false, C1853i.m3073c(-80072929, true, new C11851a(z10), c25613qMo31819i), c25613qMo31819i, (i11 & 112) | 196608);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1789352854);
                C5559T0 c5559t0M8143a = C5550O0.m8143a(((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36371c, 2);
                c25613qMo31819i.mo31810P(334824260);
                boolean z12 = ((i11 & 14) == 4) | ((i11 & 896) == 256);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z12 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C9888i(interfaceC21233l, 2, c12177y);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                C6089l1.m8427a(z10, j10, (InterfaceC21222a) objMo31795A2, null, false, c5559t0M8143a, C1853i.m3073c(-1565632550, true, new C11852b(c12177y, z10), c25613qMo31819i), c25613qMo31819i, (i11 & 112) | 100663296);
                c25613qMo31819i = c25613qMo31819i;
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c12177y, j10, interfaceC21233l, i10) { // from class: com.apple.android.music.common.fragment.f

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C12177y f42742b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ long f42743c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21233l f42744d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    long j11 = this.f42743c;
                    InterfaceC21233l<? super C12177y, Unit> interfaceC21233l2 = this.f42744d;
                    this.f42741a.m16021g1(this.f42742b, j11, interfaceC21233l2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h1 */
    public final void m16022h1(C4351H c4351h, C1333p c1333p, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1708350711);
        if ((((c25613qMo31819i.mo31797C(c4351h) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(c1333p) ? 32 : 16) | (c25613qMo31819i.mo31797C(this) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(-351148074);
            ComponentCallbacks2 componentCallbacks2 = (Activity) c25613qMo31819i.mo31835y(C18348g.f58979a);
            if (!(componentCallbacks2 instanceof ActivityC18198i)) {
                throw new ActivityNotFoundException(C1364j.m2297c("Activity (", componentCallbacks2 != null ? C0514b.m948f(componentCallbacks2) : null, ") is not a ViewModelStoreOwner"));
            }
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) componentCallbacks2;
            AbstractC9159b0 abstractC9159b0M29556a = C23265b.m29556a(C19965G.f64588a.mo26494b(NavTabsViewModel.class), interfaceC9169g0, interfaceC9169g0 instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            c25613qMo31819i.m31917Y(false);
            NavTabsViewModel navTabsViewModel = (NavTabsViewModel) abstractC9159b0M29556a;
            MutableLiveData<C0326l0> floatingElementColorScheme = m16030r1().getFloatingElementColorScheme();
            C0326l0 c0326l0 = C0326l0.f1142c;
            InterfaceC25623t0 interfaceC25623t0M16721f = C13012j.m16721f(floatingElementColorScheme, c0326l0, c25613qMo31819i, 48);
            c25613qMo31819i.mo31810P(-963072522);
            boolean zM492m = C19981l.m26521c((C0326l0) interfaceC25623t0M16721f.getValue(), c0326l0) ? C0236h.m492m(c25613qMo31819i) : ((C0326l0) interfaceC25623t0M16721f.getValue()).f1143a;
            c25613qMo31819i.m31917Y(false);
            C9920e.m14195b(zM492m, C1853i.m3073c(420752165, true, new C11897o(navTabsViewModel, this, interfaceC25623t0M16721f, c4351h, c1333p), c25613qMo31819i), c25613qMo31819i, 48, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C11191a(this, c4351h, c1333p, i10, 1);
        }
    }

    @Override // com.apple.android.music.player.InterfaceC13590D0
    /* JADX INFO: renamed from: i */
    public final void mo16023i(C2806x browser) {
        C19981l.m26525g(browser, "browser");
        C11853c c11853c = this.f42643k;
        c11853c.getClass();
        ((PlayerActivityViewModel) MusicContentFragment.this.f42630L.getValue()).setAttributeValue(40, Integer.valueOf(C13658f1.m17309b(browser.getPlaybackState(), browser.getPlayWhenReady())));
        C25746y c25746yMo4113i0 = browser.mo4113i0();
        C19981l.m26524f(c25746yMo4113i0, "getMediaMetadata(...)");
        c11853c.m16033j(c25746yMo4113i0);
        getViewLifecycleOwnerLiveData().observe(this, new MusicContentFragment$initializePlayerUI$1(this, browser));
    }

    /* JADX INFO: renamed from: l1 */
    public final C9008a m16024l1(MenuItem menuItem, C4351H c4351h, AbstractC8989G abstractC8989G) {
        EnumC12179z.a aVar = EnumC12179z.Companion;
        Integer numValueOf = Integer.valueOf(menuItem.getItemId());
        aVar.getClass();
        EnumC12179z enumC12179zM16210a = EnumC12179z.a.m16210a(numValueOf);
        if (enumC12179zM16210a != null) {
            return m16025m1(enumC12179zM16210a, c4351h, abstractC8989G);
        }
        throw new IllegalArgumentException(C0001b.m5e("Unrecognized navigation destination id: ", getResources().getResourceName(menuItem.getItemId())));
    }

    /* JADX INFO: renamed from: m1 */
    public final C9008a m16025m1(EnumC12179z enumC12179z, C4351H c4351h, AbstractC8989G abstractC8989G) {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        C3671p.f12510a.getClass();
        bundle2.putSerializable(C3671p.f12513d, enumC12179z);
        bundle2.putString(C3671p.f12512c, enumC12179z.m16209p());
        String strName = enumC12179z.name();
        int i10 = R.id.navigation_container;
        C4384q c4384qM6664f = c4351h.m6664f(R.id.navigation_container);
        if (c4384qM6664f != null) {
            Bundle bundle3 = c4384qM6664f.f14903c;
            int i11 = c4384qM6664f.f14901a;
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
        C4350G c4350gM6673y = c4351h.m6673y(i10);
        FragmentNavigator.C9267a c9267a = c4350gM6673y instanceof FragmentNavigator.C9267a ? (FragmentNavigator.C9267a) c4350gM6673y : null;
        if (c9267a == null) {
            throw new IllegalStateException(("destination is not an instance of FragmentNavigator.Destination! " + c4350gM6673y).toString());
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundleM6662d = c9267a.m6662d(bundle);
        if (bundleM6662d != null) {
            bundleM6662d.putAll(bundle2);
        }
        String strM13111u = c9267a.m13111u();
        if (strM13111u.charAt(0) == '.') {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            strM13111u = C0002c.m10d(AppleMusicApplication.C10541a.m15195c().getPackageName(), strM13111u);
        }
        C9008a c9008a = new C9008a(abstractC8989G);
        c9008a.f31440b = R.animator.nav_default_enter_anim;
        c9008a.f31441c = R.animator.nav_default_exit_anim;
        c9008a.f31442d = R.animator.nav_default_pop_enter_anim;
        c9008a.f31443e = R.animator.nav_default_pop_exit_anim;
        ComponentCallbacksC9028o componentCallbacksC9028o = abstractC8989G.f31362y;
        if (componentCallbacksC9028o != null) {
            c9008a.m12301l(componentCallbacksC9028o);
        }
        ComponentCallbacksC9028o componentCallbacksC9028oM12158E = abstractC8989G.m12158E(strName);
        if (componentCallbacksC9028oM12158E != null) {
            c9008a.m12305p(componentCallbacksC9028oM12158E);
        } else {
            C9037x c9037xM12163K = abstractC8989G.m12163K();
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15193a().getClassLoader();
            componentCallbacksC9028oM12158E = c9037xM12163K.mo12219a(strM13111u);
            c9008a.mo12268d(R.id.tab_navigation_host, componentCallbacksC9028oM12158E, strName, 1);
        }
        componentCallbacksC9028oM12158E.setArguments(bundleM6662d);
        c9008a.m12304o(componentCallbacksC9028oM12158E);
        c9008a.f31454p = true;
        if (!C19981l.m26521c(strName, m16031s1().getLastSeenBottomTabIdentifier())) {
            C18715d c18715dM24829d = C18715d.m24829d();
            Context contextRequireContext = requireContext();
            c18715dM24829d.getClass();
            if (C18715d.m24831f(contextRequireContext)) {
                InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C11903u(this, strName, null), 3);
                m16031s1().setLastSeenBottomTabIdentifier(strName);
            }
        }
        return c9008a;
    }

    /* JADX INFO: renamed from: n1 */
    public final boolean m16026n1() {
        BottomSheetBehavior<View> bottomSheetBehavior = this.f42636c;
        if (bottomSheetBehavior != null && bottomSheetBehavior.f55859n0 == 3) {
            return false;
        }
        if (bottomSheetBehavior != null && bottomSheetBehavior.f55859n0 == 5) {
            return false;
        }
        if (bottomSheetBehavior == null) {
            return true;
        }
        bottomSheetBehavior.m22239M(3);
        return true;
    }

    /* JADX INFO: renamed from: o1 */
    public final void m16027o1() {
        MutableLiveData<PlayerMainFragment.EnumC13745l> mutableLiveData;
        boolean zM16026n1 = m16026n1();
        PlayerMainFragment playerMainFragmentM16029q1 = m16029q1();
        PlayerMainFragment.EnumC13745l value = (playerMainFragmentM16029q1 == null || (mutableLiveData = playerMainFragmentM16029q1.f47913X) == null) ? null : mutableLiveData.getValue();
        PlayerMainFragment.EnumC13745l enumC13745l = PlayerMainFragment.EnumC13745l.LYRICS;
        if (value != enumC13745l) {
            if (zM16026n1) {
                InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C11857g(null), 3);
            } else {
                PlayerMainFragment playerMainFragmentM16029q2 = m16029q1();
                if (playerMainFragmentM16029q2 != null) {
                    playerMainFragmentM16029q2.m17401s1(enumC13745l, null);
                }
            }
        }
        C7422d.m9862a();
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C19132a.m25377f(this);
        C19132a.m25372a(this);
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser == null || !mediaBrowser.f8087c.mo4184k()) {
            C19132a.m25373b();
        } else {
            onBrowserConnected(mediaBrowser);
        }
        C13653e.m17282E(this.f42643k);
        C13653e.m17283F(this.f42644l);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d0  */
    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, final Bundle bundle) {
        NavigationView navigationViewM15795g1;
        final Menu menu;
        NavigationView navigationViewM15795g2;
        DrawerLayout drawerLayoutM15794f1;
        Drawable background;
        C19981l.m26525g(inflater, "inflater");
        this.f42642j = new C4125s();
        AbstractC22146Q4 abstractC22146Q4 = (AbstractC22146Q4) C8878g.m11715d(getLayoutInflater(), R.layout.fragment_music_content, viewGroup, false, C8878g.f31039b);
        abstractC22146Q4.mo11685g0(getViewLifecycleOwner());
        abstractC22146Q4.mo28713r0(m16030r1().getLiveStatusBarHeight());
        abstractC22146Q4.mo28711p0(m16030r1().getLiveNavBarHeight());
        abstractC22146Q4.mo28712q0(m16030r1().getLiveNavTabsHeight());
        BottomSheetBehavior<View> bottomSheetBehaviorM22228D = BottomSheetBehavior.m22228D(abstractC22146Q4.f72579d0);
        this.f42636c = bottomSheetBehaviorM22228D;
        if (bottomSheetBehaviorM22228D != null) {
            bottomSheetBehaviorM22228D.f55824H = true;
        }
        BottomNavigationView bottomNavigationView = abstractC22146Q4.f72575Z;
        Drawable drawableMutate = (bottomNavigationView == null || (background = bottomNavigationView.getBackground()) == null) ? null : background.mutate();
        this.f42635b = drawableMutate instanceof LayerDrawable ? (LayerDrawable) drawableMutate : null;
        if (bottomNavigationView == null) {
            ExtensionsKt.m19318x(m16030r1().getLiveNavTabsHeight(), 0);
        } else if (!bottomNavigationView.isLaidOut() || bottomNavigationView.isLayoutRequested()) {
            bottomNavigationView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC11866o());
        } else {
            ExtensionsKt.m19318x(m16030r1().getLiveNavTabsHeight(), Integer.valueOf(bottomNavigationView.getHeight()));
        }
        this.f42634a = abstractC22146Q4;
        final boolean z10 = getResources().getBoolean(R.bool.useNavigationDrawer);
        ActivityC9033t activity = getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
        if (!z10) {
            AbstractC22146Q4 abstractC22146Q5 = this.f42634a;
            if (abstractC22146Q5 == null) {
                C19981l.m26531m("binding");
                throw null;
            }
            BottomNavigationView bottomNavigationView2 = abstractC22146Q5.f72575Z;
            if (bottomNavigationView2 != null) {
                menu = bottomNavigationView2.getMenu();
            } else {
                menu = null;
            }
        } else if (mainActivity == null || (navigationViewM15795g1 = mainActivity.m15795g1()) == null) {
            menu = null;
        } else {
            menu = navigationViewM15795g1.getMenu();
        }
        m16031s1().getGetBottomTabsLiveData().observe(getViewLifecycleOwner(), new MusicContentFragment$sam$androidx_lifecycle_Observer$0(new InterfaceC21233l() { // from class: com.apple.android.music.common.fragment.i
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                Pair pair;
                NavigationView navigationViewM15795g3;
                DrawerLayout drawerLayoutM15794f2;
                NavigationView navigationViewM15795g4;
                boolean z11;
                Iterator it;
                NavigationView navigationViewM15795g5;
                boolean z12 = true;
                int i10 = 2;
                List<C12177y> list = (List) obj;
                MusicContentFragment musicContentFragment = this.f42749a;
                List<C12177y> previousTopLevelNavDestinations = musicContentFragment.m16031s1().getPreviousTopLevelNavDestinations();
                boolean zM26521c = C19981l.m26521c(list, previousTopLevelNavDestinations);
                Menu menu2 = menu;
                if (menu2 != null) {
                    menu2.size();
                }
                C19981l.m26522d(list);
                List<C12177y> list2 = list;
                C10083v.m14454j0(list2, null, null, null, new C2085W0(3), 31);
                if (previousTopLevelNavDestinations != null) {
                    C10083v.m14454j0(previousTopLevelNavDestinations, null, null, null, new C5768E(i10), 31);
                }
                if ((!zM26521c && !list.isEmpty()) || menu2 == null || menu2.size() == 0) {
                    if (previousTopLevelNavDestinations != null && !zM26521c) {
                        if (musicContentFragment.getChildFragmentManager().m12160H() > 0) {
                            AbstractC8989G childFragmentManager = musicContentFragment.getChildFragmentManager();
                            int id2 = musicContentFragment.getChildFragmentManager().f31341d.get(0).getId();
                            if (id2 < 0) {
                                childFragmentManager.getClass();
                                throw new IllegalArgumentException(C1357c.m2282a(id2, "Bad id: "));
                            }
                            if (childFragmentManager.m12171V(id2, 1)) {
                                musicContentFragment.getChildFragmentManager().m12160H();
                            }
                        }
                        InterfaceC18961a<EnumC12179z> interfaceC18961aM16204a = EnumC12179z.m16204a();
                        ArrayList<ComponentCallbacksC9028o> arrayList = new ArrayList();
                        Iterator<EnumC12179z> it2 = interfaceC18961aM16204a.iterator();
                        while (it2.hasNext()) {
                            ComponentCallbacksC9028o componentCallbacksC9028oM12158E = musicContentFragment.getChildFragmentManager().m12158E(it2.next().name());
                            if (componentCallbacksC9028oM12158E != null) {
                                arrayList.add(componentCallbacksC9028oM12158E);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            AbstractC8989G childFragmentManager2 = musicContentFragment.getChildFragmentManager();
                            childFragmentManager2.getClass();
                            C9008a c9008a = new C9008a(childFragmentManager2);
                            for (ComponentCallbacksC9028o componentCallbacksC9028o : arrayList) {
                                Objects.toString(componentCallbacksC9028o);
                                c9008a.m12302m(componentCallbacksC9028o);
                            }
                            c9008a.m12297h(false);
                            musicContentFragment.getChildFragmentManager().m12155B();
                        }
                        ActivityC9033t activity2 = musicContentFragment.getActivity();
                        MainActivity mainActivity2 = activity2 instanceof MainActivity ? (MainActivity) activity2 : null;
                        if (mainActivity2 != null) {
                            mainActivity2.m15801l1();
                        }
                    }
                    boolean z13 = musicContentFragment.getResources().getBoolean(R.bool.useNavigationDrawer);
                    ActivityC9033t activity3 = musicContentFragment.getActivity();
                    MainActivity mainActivity3 = activity3 instanceof MainActivity ? (MainActivity) activity3 : null;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (z13) {
                        pair = new Pair((mainActivity3 == null || (navigationViewM15795g3 = mainActivity3.m15795g1()) == null) ? null : navigationViewM15795g3.getMenu(), Integer.valueOf(Log.LOG_LEVEL_OFF));
                    } else {
                        AbstractC22146Q4 abstractC22146Q6 = musicContentFragment.f42634a;
                        if (abstractC22146Q6 == null) {
                            C19981l.m26531m("binding");
                            throw null;
                        }
                        BottomNavigationView bottomNavigationView3 = abstractC22146Q6.f72575Z;
                        Menu menu3 = bottomNavigationView3 != null ? bottomNavigationView3.getMenu() : null;
                        AbstractC22146Q4 abstractC22146Q7 = musicContentFragment.f42634a;
                        if (abstractC22146Q7 == null) {
                            C19981l.m26531m("binding");
                            throw null;
                        }
                        BottomNavigationView bottomNavigationView4 = abstractC22146Q7.f72575Z;
                        pair = new Pair(menu3, bottomNavigationView4 != null ? Integer.valueOf(bottomNavigationView4.getMaxItemCount()) : null);
                    }
                    Menu menu4 = (Menu) pair.component1();
                    Integer num = (Integer) pair.component2();
                    if (menu4 != null && num != null) {
                        menu4.clear();
                        if (mainActivity3 == null || (navigationViewM15795g5 = mainActivity3.m15795g1()) == null) {
                            z11 = true;
                        } else {
                            int i11 = 0;
                            for (int headerCount = navigationViewM15795g5.getHeaderCount(); i11 < headerCount; headerCount = headerCount) {
                                boolean z14 = z12;
                                C22972l c22972l = navigationViewM15795g5.f56382j;
                                c22972l.f76790b.removeView(c22972l.f76790b.getChildAt(i11));
                                if (c22972l.f76790b.getChildCount() <= 0) {
                                    NavigationMenuView navigationMenuView = c22972l.f76788a;
                                    navigationMenuView.setPadding(0, c22972l.f76791b0, 0, navigationMenuView.getPaddingBottom());
                                }
                                i11++;
                                z12 = z14;
                            }
                            z11 = z12;
                        }
                        C11886d c11886d = new C11886d(musicContentFragment, linkedHashMap);
                        C5562V c5562v = new C5562V(mainActivity3, 2, musicContentFragment);
                        Iterator it3 = list2.iterator();
                        int i12 = 0;
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                C10076o.m14396z();
                                throw r10;
                            }
                            C12177y c12177y = (C12177y) next;
                            if (i12 < num.intValue()) {
                                EnumC12179z enumC12179z = c12177y.f43902a;
                                int iM16207n = enumC12179z != null ? enumC12179z.m16207n() : 0;
                                EnumC12179z enumC12179z2 = c12177y.f43902a;
                                it = it3;
                                MenuItem menuItemAdd = menu4.add(R.id.music_nav_menu_group_top, iM16207n, 0, enumC12179z2 != null ? enumC12179z2.m16209p() : "null");
                                C19981l.m26522d(menuItemAdd);
                                c11886d.invoke(menuItemAdd, c12177y);
                            } else {
                                it = it3;
                                EnumC12179z enumC12179z3 = c12177y.f43902a;
                                if (enumC12179z3 != null) {
                                    enumC12179z3.m16209p();
                                }
                            }
                            i12 = i13;
                            it3 = it;
                        }
                        boolean z15 = z11;
                        menu4.setGroupCheckable(R.id.music_nav_menu_group_top, z15, z15);
                        if (z13) {
                            c5562v.invoke(null);
                        }
                    }
                    Context contextRequireContext = musicContentFragment.requireContext();
                    C19981l.m26524f(contextRequireContext, "requireContext(...)");
                    C4390w c4390w = new C4390w(contextRequireContext);
                    C4362T c4362t = c4390w.f14923b.f17121s;
                    Context contextRequireContext2 = musicContentFragment.requireContext();
                    C19981l.m26524f(contextRequireContext2, "requireContext(...)");
                    AbstractC8989G childFragmentManager3 = musicContentFragment.getChildFragmentManager();
                    C19981l.m26524f(childFragmentManager3, "getChildFragmentManager(...)");
                    c4362t.m6696a(new FragmentNavigator(contextRequireContext2, childFragmentManager3, R.id.tab_navigation_host));
                    C4351H c4351hM6677b = c4390w.m6718c().m6677b(R.navigation.tab_navigation);
                    String lastSeenBottomTabIdentifier = musicContentFragment.m16031s1().getLastSeenBottomTabIdentifier();
                    EnumC12179z enumC12179zValueOf = lastSeenBottomTabIdentifier != null ? EnumC12179z.valueOf(lastSeenBottomTabIdentifier) : null;
                    String strM16208o = enumC12179zValueOf != null ? enumC12179zValueOf.m16208o() : null;
                    NavTabsViewModel.INSTANCE.getClass();
                    String strM16208o2 = NavTabsViewModel.DEFAULT_START_TAB.m16208o();
                    C12177y c12177y2 = linkedHashMap.containsKey(strM16208o) ? (C12177y) linkedHashMap.get(strM16208o) : linkedHashMap.containsKey(strM16208o2) ? (C12177y) linkedHashMap.get(strM16208o2) : (C12177y) C10083v.m14447c0(linkedHashMap.values());
                    EnumC12179z enumC12179z4 = c12177y2 != null ? c12177y2.f43902a : null;
                    ComponentCallbacksC9028o componentCallbacksC9028oM12158E2 = musicContentFragment.getChildFragmentManager().m12158E(enumC12179z4 != null ? enumC12179z4.name() : null);
                    if (bundle == null && componentCallbacksC9028oM12158E2 == null && enumC12179z4 != null) {
                        AbstractC8989G childFragmentManager4 = musicContentFragment.getChildFragmentManager();
                        C19981l.m26524f(childFragmentManager4, "getChildFragmentManager(...)");
                        C9008a c9008aM16025m1 = musicContentFragment.m16025m1(enumC12179z4, c4351hM6677b, childFragmentManager4);
                        c9008aM16025m1.m12270f(new RunnableC2664Z0(musicContentFragment, 3));
                        c9008aM16025m1.m12297h(false);
                        musicContentFragment.getChildFragmentManager().m12155B();
                    }
                    musicContentFragment.m16031s1().setPreviousTopLevelNavDestinations(list);
                    if (!z10) {
                        boolean z16 = musicContentFragment.getResources().getBoolean(R.bool.skip_letter_spacing_nav_tabs);
                        for (String str : musicContentFragment.f42639f) {
                            ArrayList<View> arrayList2 = new ArrayList<>();
                            AbstractC22146Q4 abstractC22146Q8 = musicContentFragment.f42634a;
                            if (abstractC22146Q8 == null) {
                                C19981l.m26531m("binding");
                                throw null;
                            }
                            BottomNavigationView bottomNavigationView5 = abstractC22146Q8.f72575Z;
                            if (bottomNavigationView5 != null) {
                                bottomNavigationView5.findViewsWithText(arrayList2, str, 1);
                            }
                            Iterator<View> it4 = arrayList2.iterator();
                            C19981l.m26524f(it4, "iterator(...)");
                            while (it4.hasNext()) {
                                View next2 = it4.next();
                                C19981l.m26524f(next2, "next(...)");
                                View view = next2;
                                if (view instanceof TextView) {
                                    TextView textView = (TextView) view;
                                    Pair pair2 = R.id.navigation_bar_item_small_label_view == textView.getId() ? new Pair(Boolean.TRUE, Integer.valueOf(R.id.navigation_bar_item_large_label_view)) : new Pair(Boolean.FALSE, Integer.valueOf(R.id.navigation_bar_item_small_label_view));
                                    boolean zBooleanValue = ((Boolean) pair2.component1()).booleanValue();
                                    int iIntValue = ((Number) pair2.component2()).intValue();
                                    boolean z17 = !z16;
                                    C15566i1.m19449q(textView, null, new C18688a(C4303q.m6517p(4294967296L, C15557f1.m19399c(textView.getTextSize(), textView.getContext())), !zBooleanValue ? R.font.bold : R.font.medium, 28, 0L), z17, 2);
                                    ViewParent parent = textView.getParent();
                                    ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                                    View viewFindViewById = viewGroup2 != null ? viewGroup2.findViewById(iIntValue) : null;
                                    if (!(viewFindViewById instanceof TextView)) {
                                        break;
                                    }
                                    TextView textView2 = (TextView) viewFindViewById;
                                    C15566i1.m19449q(textView2, null, new C18688a(C4303q.m6517p(4294967296L, C15557f1.m19399c(textView2.getTextSize(), textView2.getContext())), zBooleanValue ? R.font.bold : R.font.medium, 28, 0L), z17, 2);
                                    break;
                                }
                            }
                        }
                    } else {
                        ActivityC9033t activity4 = musicContentFragment.getActivity();
                        MainActivity mainActivity4 = activity4 instanceof MainActivity ? (MainActivity) activity4 : null;
                        if (mainActivity4 != null && (navigationViewM15795g4 = mainActivity4.m15795g1()) != null && navigationViewM15795g4.getChildCount() != 0) {
                            View childAt = navigationViewM15795g4.getChildAt(0);
                            if ((childAt instanceof RecyclerView) && musicContentFragment.f42638e == null) {
                                C11898p c11898p = new C11898p((RecyclerView) childAt);
                                RecyclerView.AbstractC9405f adapter = ((RecyclerView) childAt).getAdapter();
                                if (adapter != null) {
                                    adapter.m13538t(c11898p);
                                }
                                musicContentFragment.f42638e = c11898p;
                            }
                        }
                        ActivityC9033t activity5 = musicContentFragment.getActivity();
                        MainActivity mainActivity5 = activity5 instanceof MainActivity ? (MainActivity) activity5 : null;
                        if (mainActivity5 != null && (drawerLayoutM15794f2 = mainActivity5.m15794f1()) != null) {
                            drawerLayoutM15794f2.setDrawerLockMode(3);
                        }
                    }
                    MusicContentFragment.C11859i c11859i = musicContentFragment.f42637d;
                    if (c11859i != null) {
                        c11859i.mo5665c();
                    }
                }
                C4125s c4125s = musicContentFragment.f42642j;
                Unit unit = Unit.f64582a;
                c4125s.m6292m0(unit);
                return unit;
            }
        }));
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        C4390w c4390w = new C4390w(contextRequireContext);
        C4362T c4362t = c4390w.f14923b.f17121s;
        Context contextRequireContext2 = requireContext();
        C19981l.m26524f(contextRequireContext2, "requireContext(...)");
        AbstractC8989G childFragmentManager = getChildFragmentManager();
        C19981l.m26524f(childFragmentManager, "getChildFragmentManager(...)");
        c4362t.m6696a(new FragmentNavigator(contextRequireContext2, childFragmentManager, R.id.tab_navigation_host));
        final C4351H c4351hM6677b = c4390w.m6718c().m6677b(R.navigation.tab_navigation);
        C1333p c1333p = new C1333p(this, 3);
        if (z10) {
            AbstractC22146Q4 abstractC22146Q6 = this.f42634a;
            if (abstractC22146Q6 == null) {
                C19981l.m26531m("binding");
                throw null;
            }
            ComposeView composeView = abstractC22146Q6.f72582g0;
            if (composeView != null) {
                composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
                composeView.setContent(new C1852h(712600207, new C11901s(this, c4351hM6677b, c1333p), true));
            }
            ActivityC9033t activity2 = getActivity();
            MainActivity mainActivity2 = activity2 instanceof MainActivity ? (MainActivity) activity2 : null;
            if (mainActivity2 != null && (drawerLayoutM15794f1 = mainActivity2.m15794f1()) != null) {
                drawerLayoutM15794f1.m12094a(new C11902t(composeView, abstractC22146Q6.f72581f0));
            }
            if (this.f42631M == null) {
                this.f42631M = new C11893k(this, c4351hM6677b, c1333p, mainActivity);
            }
            if (mainActivity != null && (navigationViewM15795g2 = mainActivity.m15795g1()) != null) {
                navigationViewM15795g2.setNavigationItemSelectedListener(this.f42631M);
            }
        } else {
            AbstractC22146Q4 abstractC22146Q7 = this.f42634a;
            if (abstractC22146Q7 == null) {
                C19981l.m26531m("binding");
                throw null;
            }
            BottomNavigationView bottomNavigationView3 = abstractC22146Q7.f72575Z;
            if (bottomNavigationView3 != null) {
                bottomNavigationView3.setOnItemSelectedListener(new AbstractC23524j.b() { // from class: com.apple.android.music.common.fragment.j
                    @Override // p900uf.AbstractC23524j.b
                    /* JADX INFO: renamed from: a */
                    public final boolean mo5664a(MenuItem item) {
                        C19981l.m26525g(item, "item");
                        MusicContentFragment musicContentFragment = this.f42753a;
                        AbstractC8989G childFragmentManager2 = musicContentFragment.getChildFragmentManager();
                        C19981l.m26524f(childFragmentManager2, "getChildFragmentManager(...)");
                        C9008a c9008aM16024l1 = musicContentFragment.m16024l1(item, c4351hM6677b, childFragmentManager2);
                        c9008aM16024l1.m12267c(null);
                        c9008aM16024l1.m12297h(false);
                        musicContentFragment.getChildFragmentManager().m12155B();
                        return true;
                    }
                });
            }
            AbstractC22146Q4 abstractC22146Q8 = this.f42634a;
            if (abstractC22146Q8 == null) {
                C19981l.m26531m("binding");
                throw null;
            }
            BottomNavigationView bottomNavigationView4 = abstractC22146Q8.f72575Z;
            if (bottomNavigationView4 != null) {
                bottomNavigationView4.setOnItemReselectedListener(new C1509E(c1333p, 4));
            }
            m16031s1().setTopNavTabsCoordinates(null);
        }
        C11859i c11859i = new C11859i(new WeakReference(menu), this, z10);
        c11859i.mo5665c();
        getChildFragmentManager().m12178b(c11859i);
        this.f42637d = c11859i;
        AbstractC22146Q4 abstractC22146Q9 = this.f42634a;
        if (abstractC22146Q9 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        BottomNavigationView bottomNavigationView5 = abstractC22146Q9.f72575Z;
        if (bottomNavigationView5 != null) {
            C22957A.m29276b(bottomNavigationView5, new C2044B0());
        }
        AbstractC22146Q4 abstractC22146Q10 = this.f42634a;
        if (abstractC22146Q10 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        View view = abstractC22146Q10.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        super.onDestroy();
        C13653e.m17284G(this.f42643k);
        C13653e.m17285H(this.f42644l);
        C19132a.m25377f(this);
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.mo4120m(C13653e.f47630a);
        }
        C13653e.release();
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        C11898p c11898p;
        RecyclerView.AbstractC9405f adapter;
        Unit unit;
        super.onDestroyView();
        ExtensionsKt.m19318x(m16030r1().getLiveMiniPlayerHeight(), 0);
        ExtensionsKt.m19318x(m16030r1().getLiveNavTabsHeight(), 0);
        m16031s1().setTopNavTabsCoordinates(null);
        ActivityC9033t activity = getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
        if (mainActivity != null) {
            DrawerLayout drawerLayoutM15794f1 = mainActivity.m15794f1();
            if (drawerLayoutM15794f1 != null) {
                drawerLayoutM15794f1.setDrawerLockMode(1);
            }
            NavigationView navigationViewM15795g1 = mainActivity.m15795g1();
            if (navigationViewM15795g1 != null) {
                int headerCount = navigationViewM15795g1.getHeaderCount();
                for (int i10 = 0; i10 < headerCount; i10++) {
                    C22972l c22972l = navigationViewM15795g1.f56382j;
                    c22972l.f76790b.removeView(c22972l.f76790b.getChildAt(i10));
                    if (c22972l.f76790b.getChildCount() <= 0) {
                        NavigationMenuView navigationMenuView = c22972l.f76788a;
                        navigationMenuView.setPadding(0, c22972l.f76791b0, 0, navigationMenuView.getPaddingBottom());
                    }
                }
                Menu menu = navigationViewM15795g1.getMenu();
                C19981l.m26524f(menu, "getMenu(...)");
                for (int size = menu.size() - 1; -1 < size; size--) {
                    Menu menu2 = navigationViewM15795g1.getMenu();
                    C19981l.m26524f(menu2, "getMenu(...)");
                    MenuItem item = menu2.getItem(size);
                    if (item != null) {
                        menu2.removeItem(item.getItemId());
                        unit = Unit.f64582a;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        throw new IndexOutOfBoundsException();
                    }
                }
                if (navigationViewM15795g1.getChildCount() != 0) {
                    View childAt = navigationViewM15795g1.getChildAt(0);
                    if ((childAt instanceof RecyclerView) && (c11898p = this.f42638e) != null && (adapter = ((RecyclerView) childAt).getAdapter()) != null) {
                        adapter.m13540v(c11898p);
                    }
                }
            }
        }
        this.f42639f.clear();
        this.f42638e = null;
        this.f42631M = null;
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        PlayerMainFragment playerMainFragmentM16029q1 = m16029q1();
        if (playerMainFragmentM16029q1 != null) {
            playerMainFragmentM16029q1.m17400r1();
        } else {
            new IllegalStateException();
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        AbstractC22146Q4 abstractC22146Q4 = this.f42634a;
        if (abstractC22146Q4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        InterfaceC21454i1.c cVar = InterfaceC21454i1.c.f69620a;
        ComposeView composeView = abstractC22146Q4.f72580e0;
        composeView.setViewCompositionStrategy(cVar);
        composeView.setContent(C11884b.f42728b);
        AbstractC22146Q4 abstractC22146Q5 = this.f42634a;
        if (abstractC22146Q5 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        View decorView = requireActivity().getWindow().getDecorView();
        C19981l.m26524f(decorView, "getDecorView(...)");
        C11890h c11890h = new C11890h(abstractC22146Q5, 0, decorView);
        BlurView blurView = abstractC22146Q5.f72574Y;
        if (blurView != null) {
            c11890h.invoke(blurView);
        }
        BlurView blurView2 = abstractC22146Q5.f72581f0;
        if (blurView2 != null) {
            c11890h.invoke(blurView2);
        }
        BlurView miniPlayerBlur = abstractC22146Q5.f72577b0;
        C19981l.m26524f(miniPlayerBlur, "miniPlayerBlur");
        c11890h.invoke(miniPlayerBlur);
        m16030r1().getFloatingElementColorScheme().observe(getViewLifecycleOwner(), new MusicContentFragment$sam$androidx_lifecycle_Observer$0(new C4389v(this, 1, view)));
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C11904v(this, view, null), 3);
        InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner2), null, null, new C11867p(null), 3);
        InterfaceC9131C viewLifecycleOwner3 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner3), null, null, new C11868q(null), 3);
    }

    /* JADX INFO: renamed from: p1 */
    public final void m16028p1() {
        MutableLiveData<PlayerMainFragment.EnumC13745l> mutableLiveData;
        boolean zM16026n1 = m16026n1();
        PlayerMainFragment playerMainFragmentM16029q1 = m16029q1();
        PlayerMainFragment.EnumC13745l value = (playerMainFragmentM16029q1 == null || (mutableLiveData = playerMainFragmentM16029q1.f47913X) == null) ? null : mutableLiveData.getValue();
        PlayerMainFragment.EnumC13745l enumC13745l = PlayerMainFragment.EnumC13745l.QUEUE;
        if (value != enumC13745l) {
            if (zM16026n1) {
                InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C11858h(null), 3);
            } else {
                PlayerMainFragment playerMainFragmentM16029q2 = m16029q1();
                if (playerMainFragmentM16029q2 != null) {
                    playerMainFragmentM16029q2.m17401s1(enumC13745l, null);
                }
            }
        }
        C7422d.m9862a();
    }

    /* JADX INFO: renamed from: q1 */
    public final PlayerMainFragment m16029q1() {
        ComponentCallbacksC9028o componentCallbacksC9028oM12157D = getChildFragmentManager().m12157D(R.id.player_sheet_container);
        if (componentCallbacksC9028oM12157D instanceof PlayerMainFragment) {
            return (PlayerMainFragment) componentCallbacksC9028oM12157D;
        }
        return null;
    }

    /* JADX INFO: renamed from: r1 */
    public final MainActivityViewModel m16030r1() {
        return (MainActivityViewModel) this.f42645x.getValue();
    }

    /* JADX INFO: renamed from: s1 */
    public final NavTabsViewModel m16031s1() {
        return (NavTabsViewModel) this.f42646y.getValue();
    }
}
