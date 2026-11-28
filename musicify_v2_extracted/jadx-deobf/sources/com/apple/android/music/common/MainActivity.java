package com.apple.android.music.common;

import ai.C8535l;
import ai.C8537n;
import ai.C8540q;
import ai.C8541r;
import ai.C8543t;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.DialogInterfaceC8598d;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.C8878g;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.navigation.fragment.C9270b;
import androidx.navigation.fragment.NavHostFragment;
import bi.C10083v;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.commerce.activities.ActivityC11278p;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel;
import com.apple.android.music.commerce.events.StoreFrontUpdateEvent;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.download.controller.DownloadService;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.librarypin.C13019q;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.mli.InterfaceC13366o;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.navigation.deeplink.C13394b;
import com.apple.android.music.navigation.deeplink.C13397e;
import com.apple.android.music.navigation.deeplink.C13418z;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15566i1;
import com.apple.android.music.utils.EnumC15503K;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.EnumC15618e;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p006A6.C0084j;
import p053C9.C0595k;
import p067D1.C0767v;
import p087E.C0911a;
import p089E1.C0953M;
import p098Ea.C1042a;
import p106Ei.C1122S;
import p116F7.C1331n;
import p149Gj.C1708A;
import p149Gj.C1709B;
import p149Gj.C1732w;
import p196J4.C2729k0;
import p262M9.C3659d;
import p262M9.C3671p;
import p292Nj.C4059J0;
import p292Nj.C4068O;
import p292Nj.C4075S;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p298O4.C4350G;
import p298O4.C4351H;
import p298O4.C4353J;
import p298O4.C4362T;
import p298O4.C4386s;
import p298O4.C4390w;
import p304Oa.AbstractC4429f;
import p304Oa.C4428e;
import p304Oa.EnumC4430g;
import p324P9.C4589a;
import p324P9.C4594f;
import p334Pj.C4686l;
import p355Qj.C4901y0;
import p361R4.C5016m;
import p377S.C5562V;
import p377S.C5591g0;
import p382S4.C5732a;
import p389Sb.C5894K1;
import p424U5.C6623G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p517Z.C8037k;
import p609e.C18187E;
import p609e.C18188F;
import p609e.C18189G;
import p609e.C18203n;
import p658gc.C18715d;
import p712ja.C19412Y;
import p712ja.C19422c;
import p722k.AbstractC19606a;
import p722k.C19627v;
import p722k.C19630y;
import p722k.LayoutInflaterFactory2C19613h;
import p757m1.C20535o;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21454i1;
import p829q8.AbstractC22174S;
import p829q8.AbstractC22386e3;
import p829q8.AbstractC22422g3;
import p843r2.C22902c;
import p865s3.AbstractC23015a;
import p879t6.C23289a;
import p881t8.C23301b;
import p881t8.EnumC23303d;
import p889u2.C23405d;
import p889u2.C23406e;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24875T;
import p994zb.C25789q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/common/MainActivity;", "Lcom/apple/android/music/common/activity/TopNavigationActivity;", "Lcom/apple/android/music/mli/MLIViewModel$a;", "<init>", "()V", "Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;", "event", "", "onEventMainThread", "(Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MainActivity extends TopNavigationActivity implements MLIViewModel.InterfaceC13342a {

    /* JADX INFO: renamed from: n1 */
    public static final /* synthetic */ int f41689n1 = 0;

    /* JADX INFO: renamed from: b1 */
    public boolean f41690b1;

    /* JADX INFO: renamed from: c1 */
    public AbstractC22174S f41691c1;

    /* JADX INFO: renamed from: d1 */
    public C11589T f41692d1;

    /* JADX INFO: renamed from: e1 */
    public final C9163d0 f41693e1;

    /* JADX INFO: renamed from: f1 */
    public final C9163d0 f41694f1;

    /* JADX INFO: renamed from: g1 */
    public final C9163d0 f41695g1;

    /* JADX INFO: renamed from: h1 */
    public final C9163d0 f41696h1;

    /* JADX INFO: renamed from: i1 */
    public final C9163d0 f41697i1;

    /* JADX INFO: renamed from: j1 */
    public ConnectivityManager f41698j1;

    /* JADX INFO: renamed from: k1 */
    public C4059J0 f41699k1;

    /* JADX INFO: renamed from: l1 */
    public C4059J0 f41700l1;

    /* JADX INFO: renamed from: m1 */
    public final C8543t f41701m1;

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C11517a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41702a;

        static {
            int[] iArr = new int[EnumC23303d.values().length];
            try {
                iArr[EnumC23303d.SERVICE_DOWNLOAD_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23303d.SERVICE_DOWNLOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23303d.SERVICE_DOWNLOAD_NUMBER_UPDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC23303d.SERVICE_COMPLETE_ALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC23303d.SERVICE_CANCEL_ALL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC23303d.SERVICE_OUT_OF_STORAGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f41702a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.MainActivity$onCreate$2", m24904f = "MainActivity.kt", m24905l = {C13449BR.imageWidth}, m24906m = "invokeSuspend")
    public static final class C11518b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41703a;

        public C11518b(Continuation<? super C11518b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivity.this.new C11518b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11518b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41703a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f41703a = 1;
                if (C4075S.m6178b(10000L, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MainActivity.this.f41690b1 = true;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC11519c implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ NavigationMenuView f41705a;

        public ViewOnLayoutChangeListenerC11519c(NavigationMenuView navigationMenuView) {
            this.f41705a = navigationMenuView;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            NavigationMenuView navigationMenuView = this.f41705a;
            ViewGroup.LayoutParams layoutParams = navigationMenuView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = view.getHeight();
            navigationMenuView.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.MainActivity$setupNavDrawerFooter$3", m24904f = "MainActivity.kt", m24905l = {861}, m24906m = "invokeSuspend")
    public static final class C11520d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41706a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4068O f41707b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MainActivity f41708c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Account f41709d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11520d(C4068O c4068o, MainActivity mainActivity, Account account, Continuation continuation) {
            super(2, continuation);
            this.f41707b = c4068o;
            this.f41708c = mainActivity;
            this.f41709d = account;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11520d(this.f41707b, this.f41708c, this.f41709d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11520d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Drawable drawable;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41706a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f41706a = 1;
                obj = this.f41707b.m6278O(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Object obj2 = ((C8540q) obj).f29525a;
            boolean z10 = obj2 instanceof C8540q.a;
            if (z10) {
                int i11 = MainActivity.f41689n1;
                C8540q.m11032a(obj2);
                drawable = null;
            } else {
                if (z10) {
                    obj2 = null;
                }
                drawable = (Drawable) obj2;
            }
            if (drawable != null) {
                MainActivity mainActivity = this.f41708c;
                AbstractC22174S abstractC22174S = mainActivity.f41691c1;
                if (abstractC22174S == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                ConstraintLayout constraintLayout = abstractC22174S.f72758a0;
                if (constraintLayout != null) {
                    constraintLayout.removeAllViews();
                }
                LayoutInflater layoutInflater = mainActivity.getLayoutInflater();
                AbstractC22174S abstractC22174S2 = mainActivity.f41691c1;
                if (abstractC22174S2 == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                AbstractC22422g3 abstractC22422g3 = (AbstractC22422g3) C8878g.m11715d(layoutInflater, R.layout.drawer_nav_footer_active_account_profile_image, abstractC22174S2.f72758a0, true, C8878g.f31039b);
                abstractC22422g3.mo28915p0(drawable);
                Account account = this.f41709d;
                abstractC22422g3.mo28914o0(C1708A.m2880k0(account.getFirstName() + " " + account.getLastName()).toString());
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.MainActivity$setupNavDrawerFooter$profileImageDeferred$1", m24904f = "MainActivity.kt", m24905l = {851, 851}, m24906m = "invokeSuspend")
    public static final class C11521e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C8540q<? extends Drawable>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41710a;

        /* JADX INFO: renamed from: b */
        public int f41711b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f41712c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Account f41713d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ MainActivity f41714e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f41715f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11521e(Account account, MainActivity mainActivity, int i10, Continuation<? super C11521e> continuation) {
            super(2, continuation);
            this.f41713d = account;
            this.f41714e = mainActivity;
            this.f41715f = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11521e c11521e = new C11521e(this.f41713d, this.f41714e, this.f41715f, continuation);
            c11521e.f41712c = obj;
            return c11521e;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C8540q<? extends Drawable>> continuation) {
            return ((C11521e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x005f A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:6:0x000c, B:27:0x006a, B:11:0x001e, B:21:0x0057, B:24:0x005f, B:14:0x002b, B:17:0x0041), top: B:33:0x0006 }] */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
        
            if (r9 == r0) goto L26;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM11033a;
            UserProfile userProfile;
            MainActivity mainActivity;
            int i10;
            MainActivity mainActivity2;
            int i11;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i12 = this.f41711b;
            try {
                if (i12 != 0) {
                    if (i12 == 1) {
                        i11 = this.f41710a;
                        mainActivity2 = (MainActivity) this.f41712c;
                        C8541r.m11034b(obj);
                    } else {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    objM11033a = (Drawable) obj;
                    return new C8540q(objM11033a);
                }
                C8541r.m11034b(obj);
                Account account = this.f41713d;
                userProfile = C0767v.m1394e().m26797i().userProfile(account.getDsid());
                mainActivity = this.f41714e;
                i10 = this.f41715f;
                if (userProfile != null) {
                    objM11033a = null;
                    if (userProfile != null) {
                        this.f41712c = null;
                        this.f41711b = 2;
                        obj = ExtensionsKt.m19303i(userProfile, mainActivity, i10, i10, this);
                    }
                    return new C8540q(objM11033a);
                }
                C0767v.m1394e();
                long dsid = account.getDsid();
                this.f41712c = mainActivity;
                this.f41710a = i10;
                this.f41711b = 1;
                obj = C25789q.m32202a(dsid, this);
                if (obj != enumC18475a) {
                    mainActivity2 = mainActivity;
                    i11 = i10;
                }
                return enumC18475a;
                i10 = i11;
                mainActivity = mainActivity2;
                userProfile = (UserProfile) obj;
                objM11033a = null;
                if (userProfile != null) {
                    this.f41712c = null;
                    this.f41711b = 2;
                    obj = ExtensionsKt.m19303i(userProfile, mainActivity, i10, i10, this);
                }
            } catch (Throwable th2) {
                objM11033a = C8541r.m11033a(th2);
            }
            return new C8540q(objM11033a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11522f extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11522f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return MainActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11523g extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11523g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return MainActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11524h extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11524h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return MainActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11525i extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11525i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return MainActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11526j extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11526j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return MainActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11527k extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11527k() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return MainActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11528l extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11528l() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return MainActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11529m extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11529m() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return MainActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11530n extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11530n() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return MainActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11531o extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11531o() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return MainActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11532p extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11532p() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return MainActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11533q extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11533q() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return MainActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11534r extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11534r() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return MainActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11535s extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11535s() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return MainActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivity$t */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11536t extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11536t() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return MainActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    public MainActivity() {
        C11528l c11528l = new C11528l();
        C19966H c19966h = C19965G.f64588a;
        this.f41693e1 = new C9163d0(c19966h.mo26494b(MainActivityViewModel.class), new C11529m(), c11528l, new C11530n());
        this.f41694f1 = new C9163d0(c19966h.mo26494b(NavTabsViewModel.class), new C11532p(), new C11531o(), new C11533q());
        this.f41695g1 = new C9163d0(c19966h.mo26494b(ActionBannerViewModel.class), new C11535s(), new C11534r(), new C11536t());
        this.f41696h1 = new C9163d0(c19966h.mo26494b(MLIViewModel.class), new C11523g(), new C11522f(), new C11524h());
        this.f41697i1 = new C9163d0(c19966h.mo26494b(GoogleBillingViewModel.class), new C11526j(), new C11525i(), new C11527k());
        this.f41701m1 = C8535l.m11031b(new C1331n(this, 4));
    }

    /* JADX INFO: renamed from: e1 */
    public static final Object m15788e1(MainActivity mainActivity, C11822c0 c11822c0) throws Throwable {
        boolean zM7g = C0001b.m7g();
        boolean zIsAnyOffersPageVisible = mainActivity.m15657V().isAnyOffersPageVisible();
        boolean zIsAnyStorePageVisible = mainActivity.m15657V().isAnyStorePageVisible();
        boolean zIsAnyDialogVisible = mainActivity.m15656U().isAnyDialogVisible();
        boolean zM12166Q = mainActivity.m12337M().m12166Q();
        if (!zM7g) {
            return Unit.f64582a;
        }
        if (zIsAnyOffersPageVisible || zIsAnyStorePageVisible || zIsAnyDialogVisible) {
            return Unit.f64582a;
        }
        if (zM12166Q) {
            return Unit.f64582a;
        }
        Object objM15803m1 = mainActivity.m15803m1(c11822c0);
        return objM15803m1 == EnumC18475a.COROUTINE_SUSPENDED ? objM15803m1 : Unit.f64582a;
    }

    /* JADX INFO: renamed from: j1 */
    public static void m15789j1(Intent intent) {
        if (intent.getBooleanExtra("intent_key_show_downloads", false)) {
            intent.removeExtra("intent_key_show_downloads");
            Bundle bundle = new Bundle();
            DialogHostFragmentKt.m15259b(bundle);
            C3671p.f12515f.mo6950e(new C13394b(R.id.downloading_fragment, bundle, null, null, true, 12));
        }
    }

    @Override // com.apple.android.music.mli.MLIViewModel.InterfaceC13342a
    /* JADX INFO: renamed from: C */
    public final void mo15790C(String str) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException unused) {
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p722k.ActivityC19609d
    /* JADX INFO: renamed from: R */
    public final boolean mo15791R() {
        C4390w c4390wM16761i = C13019q.m16761i(this);
        AbstractC22174S abstractC22174S = this.f41691c1;
        if (abstractC22174S == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        C5016m c5016m = c4390wM16761i.f14923b;
        C4351H c4351hM7308g = c5016m.m7308g();
        HashSet hashSet = new HashSet();
        int i10 = C4351H.f14830h;
        hashSet.add(Integer.valueOf(C4351H.a.m6674a(c4351hM7308g).f14820b.f17135e));
        C4350G c4350gM7307f = c5016m.m7307f();
        DrawerLayout drawerLayout = abstractC22174S.f72759b0;
        if (drawerLayout != null && c4350gM7307f != null) {
            int i11 = C4350G.f14818f;
            for (C4350G c4350g : C4350G.a.m6669b(c4350gM7307f)) {
                if (hashSet.contains(Integer.valueOf(c4350g.f14820b.f17135e))) {
                    if (c4350g instanceof C4351H) {
                        int i12 = c4350gM7307f.f14820b.f17135e;
                        int i13 = C4351H.f14830h;
                        if (i12 == C4351H.a.m6674a((C4351H) c4350g).f14820b.f17135e) {
                        }
                    }
                    drawerLayout.m12103n();
                    return true;
                }
            }
        }
        return c4390wM16761i.m6721f() || super.mo15791R();
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity
    /* JADX INFO: renamed from: Y0 */
    public final BaseActivityFragment mo15792Y0() {
        ComponentCallbacksC9028o componentCallbacksC9028oMo15793Z0;
        NavHostFragment navHostFragmentM5690g = C3671p.m5690g(this);
        if (navHostFragmentM5690g != null && navHostFragmentM5690g.isAdded()) {
            try {
                C4362T c4362t = navHostFragmentM5690g.m13112d1().f14923b.f17121s;
                c4362t.getClass();
                C9270b c9270b = (C9270b) c4362t.m6697b(C4362T.a.m6698a(C9270b.class));
                C20535o c20535o = ExtensionsKt.f52459a;
                C4386s c4386s = (C4386s) C10083v.m14457m0((List) c9270b.m6691b().f14890e.f16334a.getValue());
                String str = c4386s != null ? c4386s.f14913f : null;
                ComponentCallbacksC9028o componentCallbacksC9028oM12158E = str != null ? navHostFragmentM5690g.getChildFragmentManager().m12158E(str) : null;
                if (componentCallbacksC9028oM12158E instanceof DialogHostFragment) {
                    DialogHostFragment dialogHostFragment = (DialogHostFragment) componentCallbacksC9028oM12158E;
                    componentCallbacksC9028oMo15793Z0 = dialogHostFragment.getChildFragmentManager().m12158E(dialogHostFragment.f39584a);
                } else {
                    componentCallbacksC9028oMo15793Z0 = mo15793Z0();
                }
                if (componentCallbacksC9028oMo15793Z0 instanceof BaseActivityFragment) {
                    return (BaseActivityFragment) componentCallbacksC9028oMo15793Z0;
                }
                Objects.toString(componentCallbacksC9028oMo15793Z0);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity
    /* JADX INFO: renamed from: Z0 */
    public final BaseActivityFragment mo15793Z0() {
        NavHostFragment navHostFragmentM5690g = C3671p.m5690g(this);
        BaseActivityFragment baseActivityFragment = null;
        if (navHostFragmentM5690g != null && navHostFragmentM5690g.isAdded()) {
            try {
                ComponentCallbacksC9028o componentCallbacksC9028o = navHostFragmentM5690g.getChildFragmentManager().f31362y;
                if (componentCallbacksC9028o instanceof BaseActivityFragment) {
                    baseActivityFragment = (BaseActivityFragment) componentCallbacksC9028o;
                } else {
                    Objects.toString(componentCallbacksC9028o);
                }
            } catch (IllegalStateException unused) {
            }
        }
        return baseActivityFragment;
    }

    /* JADX INFO: renamed from: f1 */
    public final DrawerLayout m15794f1() {
        AbstractC22174S abstractC22174S = this.f41691c1;
        if (abstractC22174S != null) {
            return abstractC22174S.f72759b0;
        }
        C19981l.m26531m("binding");
        throw null;
    }

    /* JADX INFO: renamed from: g1 */
    public final NavigationView m15795g1() {
        AbstractC22174S abstractC22174S = this.f41691c1;
        if (abstractC22174S != null) {
            return abstractC22174S.f72760c0;
        }
        C19981l.m26531m("binding");
        throw null;
    }

    /* JADX INFO: renamed from: h1 */
    public final MLIViewModel m15796h1() {
        return (MLIViewModel) this.f41696h1.getValue();
    }

    /* JADX INFO: renamed from: i1 */
    public final MainActivityViewModel m15797i1() {
        return (MainActivityViewModel) this.f41693e1.getValue();
    }

    @Override // com.apple.android.music.mli.MLIViewModel.InterfaceC13342a
    /* JADX INFO: renamed from: j */
    public final void mo15798j() {
        if (C19412Y.m25742k().length() > 0) {
            Bundle bundle = new Bundle();
            bundle.putString("mliPageType", "mliPageTypeReview");
            C3671p.m5687d(this, R.id.mli_fragment, bundle, 4);
        }
    }

    /* JADX INFO: renamed from: k1 */
    public final void m15799k1(Intent intent) {
        C1042a.f3296a.getClass();
        if ("android.media.action.MEDIA_PLAY_FROM_SEARCH".equals(intent.getAction()) || "android.intent.action.MEDIA_SEARCH".equals(intent.getAction())) {
            m15636a0(this, new C5562V(intent, 1, this));
        }
    }

    @Override // com.apple.android.music.mli.MLIViewModel.InterfaceC13342a
    /* JADX INFO: renamed from: l */
    public final void mo15800l() {
        ((ActionBannerViewModel) this.f41695g1.getValue()).notifySortBubbleTipVisible(true);
    }

    @SuppressLint({"RestrictedApi"})
    /* JADX INFO: renamed from: l1 */
    public final void m15801l1() {
        AbstractC22174S abstractC22174S = this.f41691c1;
        if (abstractC22174S == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        NavigationView navigationView = abstractC22174S.f72760c0;
        if (navigationView == null || navigationView.getChildCount() == 0) {
            return;
        }
        View childAt = navigationView.getChildAt(0);
        NavigationMenuView navigationMenuView = childAt instanceof NavigationMenuView ? (NavigationMenuView) childAt : null;
        if (navigationMenuView == null) {
            Objects.toString(navigationView.getChildAt(0));
            return;
        }
        AbstractC22174S abstractC22174S2 = this.f41691c1;
        if (abstractC22174S2 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        ConstraintLayout constraintLayout = abstractC22174S2.f72758a0;
        if (constraintLayout != null) {
            if (!constraintLayout.isLaidOut() || constraintLayout.isLayoutRequested()) {
                constraintLayout.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC11519c(navigationMenuView));
            } else {
                ViewGroup.LayoutParams layoutParams = navigationMenuView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = constraintLayout.getHeight();
                navigationMenuView.setLayoutParams(marginLayoutParams);
            }
        }
        AbstractC22174S abstractC22174S3 = this.f41691c1;
        if (abstractC22174S3 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        ConstraintLayout constraintLayout2 = abstractC22174S3.f72758a0;
        if (constraintLayout2 != null) {
            constraintLayout2.removeAllViews();
        }
        AbstractC22174S abstractC22174S4 = this.f41691c1;
        if (abstractC22174S4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC22174S4.mo28741s0(null);
        C18715d.m24829d().getClass();
        if (C18715d.m24831f(this)) {
            Account accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
            if (accountActiveAccount != null) {
                LayoutInflater layoutInflater = getLayoutInflater();
                AbstractC22174S abstractC22174S5 = this.f41691c1;
                if (abstractC22174S5 == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                AbstractC22386e3 abstractC22386e3 = (AbstractC22386e3) C8878g.m11715d(layoutInflater, R.layout.drawer_nav_footer_active_account_monogram, abstractC22174S5.f72758a0, true, C8878g.f31039b);
                Object objM2884o0 = C1709B.m2884o0(accountActiveAccount.getFirstName());
                if (objM2884o0 == null) {
                    objM2884o0 = "";
                }
                Character chM2884o0 = C1709B.m2884o0(accountActiveAccount.getLastName());
                Object obj = chM2884o0 != null ? chM2884o0 : "";
                StringBuilder sb2 = new StringBuilder();
                sb2.append(objM2884o0);
                sb2.append(obj);
                String upperCase = sb2.toString().toUpperCase(Locale.ROOT);
                C19981l.m26524f(upperCase, "toUpperCase(...)");
                abstractC22386e3.mo28888p0(upperCase);
                abstractC22386e3.mo28887o0(C1708A.m2880k0(accountActiveAccount.getFirstName() + " " + accountActiveAccount.getLastName()).toString());
                C4068O c4068oM6219a = C4101g.m6219a(C0911a.m1575g(this), null, null, new C11521e(accountActiveAccount, this, getResources().getDimensionPixelSize(R.dimen.drawer_navigation_account_avatar_size), null), 3);
                C4059J0 c4059j0 = this.f41700l1;
                if (c4059j0 != null) {
                    c4059j0.mo6132a(null);
                }
                this.f41700l1 = C4101g.m6221c(C0911a.m1575g(this), null, null, new C11520d(c4068oM6219a, this, accountActiveAccount, null), 3);
            } else {
                LayoutInflater layoutInflater2 = getLayoutInflater();
                AbstractC22174S abstractC22174S6 = this.f41691c1;
                if (abstractC22174S6 == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                C8878g.m11715d(layoutInflater2, R.layout.drawer_nav_footer_sign_in, abstractC22174S6.f72758a0, true, C8878g.f31039b);
            }
            AbstractC22174S abstractC22174S7 = this.f41691c1;
            if (abstractC22174S7 != null) {
                abstractC22174S7.mo28741s0(new C5894K1(this, 5));
            } else {
                C19981l.m26531m("binding");
                throw null;
            }
        }
    }

    @Override // com.apple.android.music.mli.MLIViewModel.InterfaceC13342a
    /* JADX INFO: renamed from: m */
    public final void mo15802m() {
        DialogInterfaceC8598d.a aVar = new DialogInterfaceC8598d.a(this);
        AlertController.C8592b c8592b = aVar.f29760a;
        c8592b.f29734d = c8592b.f29731a.getText(R.string.mli_feature_not_available_title);
        aVar.m11192a(R.string.mli_feature_not_available_message);
        aVar.setPositiveButton(R.string.mli_reviews_alert_positive_button, new DialogInterfaceOnClickListenerC11559P()).m11195d();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v4, types: [int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX INFO: renamed from: m1 */
    public final Object m15803m1(AbstractC18775c abstractC18775c) throws Throwable {
        C11597Z c11597z;
        MainActivity mainActivity;
        ?? r10;
        MainActivity mainActivity2;
        ?? r11;
        boolean zBooleanValue;
        boolean z10;
        if (abstractC18775c instanceof C11597Z) {
            c11597z = (C11597Z) abstractC18775c;
            int i10 = c11597z.f41911e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11597z.f41911e = i10 - Integer.MIN_VALUE;
            } else {
                c11597z = new C11597Z(this, abstractC18775c);
            }
        } else {
            c11597z = new C11597Z(this, abstractC18775c);
        }
        Object objM6224f = c11597z.f41909c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11597z.f41911e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6224f);
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                C11599a0 c11599a0 = new C11599a0(2, null);
                c11597z.f41907a = this;
                c11597z.f41911e = 1;
                objM6224f = C4101g.m6224f(executorC7857b, c11599a0, c11597z);
                if (objM6224f == enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                this = c11597z.f41907a;
                C8541r.m11034b(objM6224f);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i12 = c11597z.f41908b;
                mainActivity2 = c11597z.f41907a;
                C8541r.m11034b(objM6224f);
                r11 = i12;
            }
            zBooleanValue = ((Boolean) objM6224f).booleanValue();
            if (r11 != 0 && zBooleanValue) {
                return Unit.f64582a;
            }
            if (r11 != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            C3671p.m5687d(mainActivity2, R.id.whatsnew_and_gdpr, C22902c.m29230a(new Pair("needs_privacy_acceptance", Boolean.valueOf(z10)), new Pair("show_whats_new", Boolean.valueOf(!zBooleanValue))), 4);
            return Unit.f64582a;
            boolean zBooleanValue2 = ((Boolean) objM6224f).booleanValue();
            mainActivity = this;
            r10 = zBooleanValue2;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            mainActivity = this;
            r10 = 1;
        }
        C7858c c7858c2 = C4087Y.f13770a;
        ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
        C11820b0 c11820b0 = new C11820b0(2, null);
        c11597z.f41907a = mainActivity;
        c11597z.f41908b = r10;
        c11597z.f41911e = 2;
        Object objM6224f2 = C4101g.m6224f(executorC7857b2, c11820b0, c11597z);
        if (objM6224f2 != enumC18475a) {
            mainActivity2 = mainActivity;
            objM6224f = objM6224f2;
            r11 = r10;
            zBooleanValue = ((Boolean) objM6224f).booleanValue();
            if (r11 != 0) {
            }
            if (r11 != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            C3671p.m5687d(mainActivity2, R.id.whatsnew_and_gdpr, C22902c.m29230a(new Pair("needs_privacy_acceptance", Boolean.valueOf(z10)), new Pair("show_whats_new", Boolean.valueOf(!zBooleanValue))), 4);
            return Unit.f64582a;
        }
        return enumC18475a;
    }

    /* JADX INFO: renamed from: n1 */
    public final void m15804n1() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).isReady()) {
            m15796h1().startFlow(this);
            return;
        }
        MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
        MediaLibrary.MediaLibraryState mediaLibraryState = mediaLibraryM15114d1 != null ? ((C10503a) mediaLibraryM15114d1).f38372h : null;
        int i10 = (mediaLibraryState == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS) ? R.string.library_updating_error_msg : R.string.library_loading_error_msg;
        DialogInterfaceC8598d.a aVar = new DialogInterfaceC8598d.a(this);
        AlertController.C8592b c8592b = aVar.f29760a;
        c8592b.f29734d = c8592b.f29731a.getText(R.string.mli_deeplink_error_title);
        aVar.m11192a(i10);
        aVar.setPositiveButton(R.string.mli_reviews_alert_positive_button, new DialogInterfaceOnClickListenerC11561Q()).m11195d();
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0366  */
    /* JADX WARN: Code duplicated, block: B:142:0x036e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.ActivityC11278p, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        DrawerLayout drawerLayout;
        Context context;
        Uri data;
        BlurTarget blurTarget;
        int i10 = 2;
        m15636a0(this, new C8037k(this, 6));
        m15797i1().addInitializationCondition(((NavTabsViewModel) this.f41694f1.getValue()).getLiveIsLastSeenBottomTabRetrieved());
        m15797i1().addInitializationCondition(m15797i1().getLiveIsConsumptionOnlyResolved());
        C23406e c23405d = Build.VERSION.SDK_INT >= 31 ? new C23405d(this) : new C23406e(this);
        c23405d.mo29695a();
        if (bundle == null) {
            this.f41690b1 = false;
            C4101g.m6221c(C0911a.m1575g(this), null, null, new C11518b(null), 3);
        }
        Object systemService = getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        this.f41698j1 = connectivityManager;
        C4428e.f15080a.getClass();
        C4428e.f15084e = connectivityManager;
        ConnectivityManager connectivityManager2 = C4428e.f15084e;
        Network activeNetwork = connectivityManager2 != null ? connectivityManager2.getActiveNetwork() : null;
        NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
        if (networkCapabilities != null) {
            C18715d.m24829d().getClass();
            networkCapabilities.hasCapability(16);
            networkCapabilities.hasCapability(12);
            networkCapabilities.hasCapability(19);
            if (networkCapabilities.hasCapability(16) && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(19)) {
                Set<Network> availableNetworks = C4428e.f15081b;
                C19981l.m26524f(availableNetworks, "availableNetworks");
                synchronized (availableNetworks) {
                    if (activeNetwork != null) {
                        try {
                            availableNetworks.add(activeNetwork);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    EnumC4430g enumC4430gM6748a = C4428e.m6748a();
                    C4901y0 c4901y0 = C4428e.f15082c;
                    AbstractC4429f.a aVar = new AbstractC4429f.a(enumC4430gM6748a);
                    c4901y0.getClass();
                    c4901y0.m7131j(null, aVar);
                    Unit unit = Unit.f64582a;
                }
            } else {
                C4428e.f15082c.setValue(AbstractC4429f.b.f15091a);
                C4594f.m6896a(new C4589a(EnumC15618e.NETWORK_AVAILABILITY_CHANGE, null));
            }
        } else {
            C4428e.f15082c.setValue(AbstractC4429f.b.f15091a);
            C4594f.m6896a(new C4589a(EnumC15618e.NETWORK_AVAILABILITY_CHANGE, null));
        }
        C15566i1.f52682b.getClass();
        EnumC15503K enumC15503KM19456x = C15566i1.m19456x();
        if (enumC15503KM19456x == EnumC15503K.FOLDABLE) {
            Integer numM19457y = C15566i1.m19457y();
            enumC15503KM19456x = (numM19457y == null || numM19457y.intValue() >= 600) ? EnumC15503K.TABLET : EnumC15503K.PHONE;
        }
        boolean z10 = enumC15503KM19456x == EnumC15503K.TABLET;
        Objects.toString(enumC15503KM19456x);
        setRequestedOrientation(z10 ? -1 : 7);
        Resources resources = getResources();
        C19981l.m26524f(resources, "getResources(...)");
        if (ExtensionsKt.m19310p(resources)) {
            C18203n.m24222b(this, new C18189G(0, 0, 2, C18187E.f58494a));
        } else {
            C18203n.m24222b(this, new C18189G(0, 0, 1, C18188F.f58495a));
        }
        C24875T.m30975a(getWindow(), false);
        super.onCreate(bundle);
        if (isFinishing()) {
            return;
        }
        c23405d.mo29696b(new C2729k0(this, i10));
        AbstractC22174S abstractC22174S = (AbstractC22174S) C8878g.m11716e(this, R.layout.activity_main);
        DrawerLayout drawerLayout2 = abstractC22174S.f72759b0;
        if (drawerLayout2 != null) {
            drawerLayout2.setStatusBarBackground((Drawable) null);
        }
        C15564i.f52666a.getClass();
        float width = 0.0f;
        if ((C1732w.m2980y(Build.MANUFACTURER, "google", true) || C1732w.m2980y(Build.BRAND, "google", true)) && (drawerLayout = abstractC22174S.f72759b0) != null) {
            drawerLayout.setDrawerElevation(0.0f);
        }
        if (abstractC22174S.f72757Z != null && (blurTarget = abstractC22174S.f72755X) != null) {
            View decorView = getWindow().getDecorView();
            C19981l.m26524f(decorView, "getDecorView(...)");
            abstractC22174S.f72757Z.m24335b(blurTarget).mo3102c().mo3103d(decorView.getBackground());
        }
        ComposeView dialogsHost = abstractC22174S.f72756Y;
        C19981l.m26524f(dialogsHost, "dialogsHost");
        ActivityC11278p.m15654T(dialogsHost);
        abstractC22174S.mo11685g0(this);
        abstractC22174S.mo28743u0(m15797i1().getLiveStatusBarHeight());
        abstractC22174S.mo28742t0(m15797i1().getLiveNavBarHeight());
        abstractC22174S.mo28740r0(m15797i1().getActionBarTitleTranslationY());
        abstractC22174S.mo28739q0(m15797i1().getActionBarTitleColor());
        abstractC22174S.mo28738p0(m15797i1().getActionBarTitle());
        abstractC22174S.mo28737o0(m15797i1().getActionBarMainTitleTextSize());
        this.f41691c1 = abstractC22174S;
        if (this.f41692d1 == null) {
            this.f41692d1 = new C11589T(this);
        }
        C4353J c4353jM13112d1 = ((NavHostFragment) abstractC22174S.f72764g0.getFragment()).m13112d1();
        C11589T c11589t = this.f41692d1;
        if (c11589t != null) {
            c4353jM13112d1.m6723h(c11589t);
            c4353jM13112d1.m6716a(c11589t);
        }
        AbstractC22174S abstractC22174S2 = this.f41691c1;
        if (abstractC22174S2 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        InterfaceC21454i1.a aVar2 = InterfaceC21454i1.a.f69615a;
        ComposeView composeView = abstractC22174S2.f72765h0;
        composeView.setViewCompositionStrategy(aVar2);
        composeView.setContent(C11496D.f41617b);
        m15801l1();
        AbstractC22174S abstractC22174S3 = this.f41691c1;
        if (abstractC22174S3 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        Toolbar toolbar = abstractC22174S3.f72763f0;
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
            if (toolbar != null) {
                C19627v c19627v = new C19627v(toolbar, obj != null ? ((Activity) obj).getTitle() : layoutInflaterFactory2C19613h.f63180Q, layoutInflaterFactory2C19613h.f63215y);
                layoutInflaterFactory2C19613h.f63178L = c19627v;
                layoutInflaterFactory2C19613h.f63215y.f63224b = c19627v.f63275c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                layoutInflaterFactory2C19613h.f63215y.f63224b = null;
            }
            layoutInflaterFactory2C19613h.mo26111h();
        }
        AbstractC19606a abstractC19606aM26102P = m26102P();
        if (abstractC19606aM26102P != null) {
            abstractC19606aM26102P.mo26085o(false);
        }
        ComponentCallbacksC9028o componentCallbacksC9028oM12157D = m12337M().m12157D(R.id.nav_host_fragment_activity_main);
        C4390w c4390wM1666g = componentCallbacksC9028oM12157D != null ? C0953M.m1666g(componentCallbacksC9028oM12157D) : null;
        if (c4390wM1666g == null) {
            throw new IllegalStateException("Could not obtain a NavController from the NavHostFragment at R.id.nav_host_fragment_activity_main. Something is very wrong.");
        }
        AbstractC22174S abstractC22174S4 = this.f41691c1;
        if (abstractC22174S4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        C4351H c4351hM7308g = c4390wM1666g.f14923b.m7308g();
        HashSet hashSet = new HashSet();
        int i11 = C4351H.f14830h;
        hashSet.add(Integer.valueOf(C4351H.a.m6674a(c4351hM7308g).f14820b.f17135e));
        c4390wM1666g.m6716a(new C3659d(this, new C5732a(hashSet, abstractC22174S4.f72759b0, new C11591U())));
        AbstractC22174S abstractC22174S5 = this.f41691c1;
        if (abstractC22174S5 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC22174S5.f72763f0.setOverflowIcon(getDrawable(R.drawable.ic_navbar_platter_more));
        AbstractC22174S abstractC22174S6 = this.f41691c1;
        if (abstractC22174S6 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        C0084j c0084j = new C0084j(this);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.d.m30944m(abstractC22174S6.f31017d, c0084j);
        m15797i1().getSystemBarAppearance().observe(this, new MainActivity$sam$androidx_lifecycle_Observer$0(new C0595k(this, 8)));
        AbstractC22174S abstractC22174S7 = this.f41691c1;
        if (abstractC22174S7 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        ((NavHostFragment) abstractC22174S7.f72764g0.getFragment()).getChildFragmentManager().m12174Y(this.f42491Y0, true);
        C4101g.m6221c(C0911a.m1575g(this), null, null, new C11595X(this, null), 3);
        NavigationView navigationViewM15795g1 = m15795g1();
        if (navigationViewM15795g1 != null) {
            if (!navigationViewM15795g1.isLaidOut() || navigationViewM15795g1.isLayoutRequested()) {
                navigationViewM15795g1.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC11594W(this));
            } else {
                boolean z11 = getResources().getBoolean(R.bool.isrtl);
                AbstractC22174S abstractC22174S8 = this.f41691c1;
                if (abstractC22174S8 == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                BlurView blurView = abstractC22174S8.f72757Z;
                if (blurView != null) {
                    DrawerLayout drawerLayoutM15794f1 = m15794f1();
                    if (drawerLayoutM15794f1 == null) {
                        width = navigationViewM15795g1.getWidth() * (z11 ? 1 : -1);
                    } else {
                        View viewM12098e = drawerLayoutM15794f1.m12098e(8388611);
                        if (!(viewM12098e != null ? DrawerLayout.m12092l(viewM12098e) : false)) {
                            width = navigationViewM15795g1.getWidth() * (z11 ? 1 : -1);
                        }
                    }
                    blurView.setTranslationX(width);
                }
                AbstractC22174S abstractC22174S9 = this.f41691c1;
                if (abstractC22174S9 == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                BlurView blurView2 = abstractC22174S9.f72757Z;
                if (blurView2 != null) {
                    ViewGroup.LayoutParams layoutParams = blurView2.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.width = navigationViewM15795g1.getWidth();
                    layoutParams.height = navigationViewM15795g1.getHeight();
                    blurView2.setLayoutParams(layoutParams);
                }
            }
        }
        DrawerLayout drawerLayoutM15794f2 = m15794f1();
        if (drawerLayoutM15794f2 != null) {
            drawerLayoutM15794f2.m12094a(new C11596Y(this));
        }
        ((NavTabsViewModel) this.f41694f1.getValue()).getTabs();
        m15796h1().setBannerHandler(new C5591g0(this, i10));
        InterfaceC13366o interfaceC13366oEvaluateStartupAction = m15796h1().evaluateStartupAction();
        if (!C19981l.m26521c(interfaceC13366oEvaluateStartupAction, InterfaceC13366o.a.f46762a)) {
            if (C19981l.m26521c(interfaceC13366oEvaluateStartupAction, InterfaceC13366o.b.f46763a)) {
                m15796h1().postInitialTransferBanner(this);
            } else {
                if (!(interfaceC13366oEvaluateStartupAction instanceof InterfaceC13366o.c)) {
                    throw new C8537n();
                }
                m15796h1().startProgressBanner(((InterfaceC13366o.c) interfaceC13366oEvaluateStartupAction).f46764a, this);
            }
        }
        if (bundle == null) {
            Intent intent = getIntent();
            if (intent != null) {
                m15799k1(intent);
            }
            Intent intent2 = getIntent();
            if (intent2 != null) {
                m15789j1(intent2);
            }
            Intent intent3 = getIntent();
            if (intent3 != null && intent3.getBooleanExtra("com.apple.android.music.intent.showfullplayer", false)) {
                intent3.removeExtra("com.apple.android.music.intent.showfullplayer");
                m15797i1().requestPlayerSheetExpand();
            }
            Intent intent4 = getIntent();
            if (intent4 != null && (data = intent4.getData()) != null) {
                C3671p.f12516g.mo6950e(data);
            }
            C13418z c13418z = (C13418z) this.f41701m1.getValue();
            C6623G c6623g = new C6623G(this, i10);
            c13418z.getClass();
            C19422c.f62311a.getClass();
            if (((Boolean) C19422c.m25780f().m25679d(C19422c.f62317d, Boolean.FALSE)).booleanValue() || (context = c13418z.f46891a.get()) == null) {
                return;
            }
            C23289a c23289a = new C23289a(context);
            try {
                c23289a.m29602i1(new C1122S(c23289a, c6623g, c13418z, 4));
            } catch (Exception unused) {
                C19422c.f62311a.getClass();
                C19422c.m25780f().m25683h(C19422c.f62317d, Boolean.TRUE);
                c6623g.invoke(null);
            }
        }
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onDestroy() {
        C4428e c4428e = C4428e.f15080a;
        c4428e.getClass();
        if (C4428e.f15084e == this.f41698j1) {
            c4428e.getClass();
            C4428e.f15084e = null;
        }
        this.f41698j1 = null;
        super.onDestroy();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p881t8.InterfaceC23302c
    public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d enumC23303d) {
        DownloadService downloadService;
        DownloadService downloadService2;
        super.onDownloadStateChanged(c23301b, enumC23303d);
        boolean z10 = false;
        switch (C11517a.f41702a[enumC23303d.ordinal()]) {
            case 1:
            case 2:
                this.f42355o0.setServiceDownloading(true);
                break;
            case 3:
                C12357a.f44236a.getClass();
                DownloadService.BinderC12354d binderC12354d = C12357a.f44238c;
                int iM29413b = (binderC12354d == null || (downloadService = binderC12354d.f44233f.get()) == null) ? 0 : downloadService.f44216a.m29413b();
                LibraryViewModel libraryViewModel = this.f42355o0;
                if (C12357a.m16316l() && iM29413b > 0) {
                    z10 = true;
                }
                libraryViewModel.setServiceDownloading(z10);
                this.f42355o0.setRemainingDownloadsCount(iM29413b);
                break;
            case 4:
            case 5:
            case 6:
                this.f42355o0.setServiceDownloading(false);
                this.f42355o0.setRemainingDownloadsCount(0);
                break;
            default:
                return;
        }
        C12357a.f44236a.getClass();
        DownloadService.BinderC12354d binderC12354d2 = C12357a.f44238c;
        if (binderC12354d2 != null && (downloadService2 = binderC12354d2.f44233f.get()) != null) {
            downloadService2.f44216a.m29413b();
        }
        C12357a.m16316l();
        C12357a.m16317m();
        enumC23303d.toString();
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity
    public void onEventMainThread(StoreFrontUpdateEvent event) {
        C19981l.m26525g(event, "event");
        super.onEventMainThread(event);
        ((NavTabsViewModel) this.f41694f1.getValue()).getTabs();
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity, p609e.ActivityC18198i, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Bundle extras;
        C19981l.m26525g(intent, "intent");
        super.onNewIntent(intent);
        m15799k1(intent);
        Uri data = intent.getData();
        if (data != null && (extras = intent.getExtras()) != null && extras.containsKey("medialibrary_pid")) {
            intent.setData(null);
            C13397e.m16992c(data, this, extras, 4);
        }
        m15789j1(intent);
        if (intent.getBooleanExtra("com.apple.android.music.intent.showfullplayer", false)) {
            intent.removeExtra("com.apple.android.music.intent.showfullplayer");
            m15797i1().requestPlayerSheetExpand();
        }
        Uri data2 = intent.getData();
        if (data2 != null) {
            C3671p.f12516g.mo6950e(data2);
        }
        if (intent.getBooleanExtra("intent_key_start_mli", false)) {
            m15804n1();
            intent.removeExtra("intent_key_start_mli");
        }
    }

    @Override // p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        C3671p.f12510a.getClass();
        Uri uri = (Uri) C4686l.m6973b(C3671p.f12516g.mo6936B());
        if (uri != null) {
            try {
                C13397e.m16992c(uri, this, null, 12);
                Unit unit = Unit.f64582a;
            } catch (Exception unused) {
                uri.toString();
            }
        }
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (getIntent().getBooleanExtra("intent_key_start_mli", false)) {
            m15804n1();
            getIntent().removeExtra("intent_key_start_mli");
        }
        InterfaceC13366o interfaceC13366oEvaluateResumeAction = m15796h1().evaluateResumeAction();
        if (interfaceC13366oEvaluateResumeAction instanceof InterfaceC13366o.c) {
            m15796h1().startProgressBanner(((InterfaceC13366o.c) interfaceC13366oEvaluateResumeAction).f46764a, this);
        }
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onStart() {
        super.onStart();
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(16).build();
        try {
            ConnectivityManager connectivityManager = this.f41698j1;
            if (connectivityManager != null) {
                connectivityManager.registerNetworkCallback(networkRequestBuild, C4428e.f15080a);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onStop() {
        try {
            ConnectivityManager connectivityManager = this.f41698j1;
            if (connectivityManager != null) {
                connectivityManager.unregisterNetworkCallback(C4428e.f15080a);
            }
        } catch (IllegalArgumentException unused) {
        }
        super.onStop();
    }

    @Override // com.apple.android.music.mli.MLIViewModel.InterfaceC13342a
    /* JADX INFO: renamed from: t */
    public final void mo15805t() {
        Bundle bundle = new Bundle();
        bundle.putString("mliPageType", "mliPageTypeStart");
        C3671p.m5687d(this, R.id.mli_fragment, bundle, 4);
    }

    @Override // com.apple.android.music.mli.MLIViewModel.InterfaceC13342a
    /* JADX INFO: renamed from: x */
    public final void mo15806x(final String str, final String str2) {
        final String string = getString(R.string.mli_reviews_alert_positive_button);
        C19981l.m26524f(string, "getString(...)");
        final String string2 = getString(R.string.mli_reviews_alert_negative_button);
        C19981l.m26524f(string2, "getString(...)");
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.apple.android.music.common.S
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                int i11 = MainActivity.f41689n1;
                String str3 = i10 == -1 ? string : string2;
                String str4 = i10 == -1 ? "ok" : "dismiss";
                MainActivity mainActivity = this;
                if (i10 == -1) {
                    ((ActionBannerViewModel) mainActivity.f41695g1.getValue()).dismissBanner();
                    C19412Y.m25750t(true);
                    if (dialogInterface != null) {
                        dialogInterface.dismiss();
                    }
                } else if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                EnumC13331b.m16926y(mainActivity, "UnmatchedConfirmation", "OkCancel", str, str2, new String[]{"OK", "Cancel"}, str3, null, str4, null);
            }
        };
        DialogInterfaceC8598d.a title = new DialogInterfaceC8598d.a(this).setTitle(str);
        title.f29760a.f29736f = str2;
        title.m11194c(string, onClickListener);
        title.m11193b(string2, onClickListener);
        title.m11195d();
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: y0 */
    public final View mo15807y0() {
        AbstractC22174S abstractC22174S = this.f41691c1;
        if (abstractC22174S == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        View mainContainer = abstractC22174S.f72761d0;
        C19981l.m26524f(mainContainer, "mainContainer");
        return mainContainer;
    }
}
