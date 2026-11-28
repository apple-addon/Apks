package com.apple.android.music.common;

import J4.C1420k0;
import Nj.C1699g;
import O4.C1808s;
import O4.C1812w;
import S.C2064g0;
import Sb.K1;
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
import androidx.appcompat.widget.Toolbar;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.navigation.fragment.NavHostFragment;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel;
import com.apple.android.music.commerce.events.StoreFrontUpdateEvent;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.download.controller.DownloadService;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.navigation.deeplink.C3833b;
import com.apple.android.music.navigation.deeplink.C3836e;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.i1;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;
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
import p202ja.C5107c;
import p252m1.C5461o;
import p338q8.AbstractC5870e3;
import p338q8.AbstractC5904g3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/common/MainActivity;", "Lcom/apple/android/music/common/activity/TopNavigationActivity;", "Lcom/apple/android/music/mli/MLIViewModel$a;", "<init>", "()V", "Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;", "event", "", "onEventMainThread", "(Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MainActivity extends TopNavigationActivity implements MLIViewModel.a {

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public static final /* synthetic */ int f40503n1 = 0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public boolean f40504b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public p338q8.S f40505c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public T f40506d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40507e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40508f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40509g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40510h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40511i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public ConnectivityManager f40512j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public Nj.J0 f40513k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public Nj.J0 f40514l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public final p020ai.t f40515m1;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40516a;

        static {
            int[] iArr = new int[p398t8.d.values().length];
            try {
                iArr[p398t8.d.SERVICE_DOWNLOAD_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p398t8.d.SERVICE_DOWNLOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p398t8.d.SERVICE_COMPLETE_ALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p398t8.d.SERVICE_CANCEL_ALL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p398t8.d.SERVICE_OUT_OF_STORAGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f40516a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.MainActivity$onCreate$2", f = "MainActivity.kt", l = {BR.imageWidth}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40517a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivity.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40517a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f40517a = 1;
                if (Nj.S.b(10000L, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            MainActivity.this.f40504b1 = true;
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ NavigationMenuView f40519a;

        public c(NavigationMenuView navigationMenuView) {
            this.f40519a = navigationMenuView;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            NavigationMenuView navigationMenuView = this.f40519a;
            ViewGroup.LayoutParams layoutParams = navigationMenuView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = view.getHeight();
            navigationMenuView.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.MainActivity$setupNavDrawerFooter$3", f = "MainActivity.kt", l = {861}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Nj.O f40521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MainActivity f40522c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Account f40523d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Nj.O o10, MainActivity mainActivity, Account account, Continuation continuation) {
            super(2, continuation);
            this.f40521b = o10;
            this.f40522c = mainActivity;
            this.f40523d = account;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f40521b, this.f40522c, this.f40523d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Drawable drawable;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40520a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f40520a = 1;
                obj = this.f40521b.O(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            Object obj2 = ((p020ai.q) obj).f29111a;
            boolean z10 = obj2 instanceof ai.q.a;
            if (z10) {
                int i11 = MainActivity.f40503n1;
                p020ai.q.a(obj2);
                drawable = null;
            } else {
                if (z10) {
                    obj2 = null;
                }
                drawable = (Drawable) obj2;
            }
            if (drawable != null) {
                MainActivity mainActivity = this.f40522c;
                p338q8.S s10 = mainActivity.f40505c1;
                if (s10 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                ConstraintLayout constraintLayout = s10.f71050a0;
                if (constraintLayout != null) {
                    constraintLayout.removeAllViews();
                }
                LayoutInflater layoutInflater = mainActivity.getLayoutInflater();
                p338q8.S s11 = mainActivity.f40505c1;
                if (s11 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                AbstractC5904g3 abstractC5904g3 = (AbstractC5904g3) androidx.databinding.g.d(layoutInflater, R.layout.drawer_nav_footer_active_account_profile_image, s11.f71050a0, true, androidx.databinding.g.f30585b);
                abstractC5904g3.p0(drawable);
                Account account = this.f40523d;
                abstractC5904g3.o0(Gj.A.k0(account.getFirstName() + " " + account.getLastName()).toString());
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.MainActivity$setupNavDrawerFooter$profileImageDeferred$1", f = "MainActivity.kt", l = {851, 851}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super p020ai.q<? extends Drawable>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f40525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f40526c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Account f40527d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ MainActivity f40528e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f40529f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Account account, MainActivity mainActivity, int i10, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f40527d = account;
            this.f40528e = mainActivity;
            this.f40529f = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f40527d, this.f40528e, this.f40529f, continuation);
            eVar.f40526c = obj;
            return eVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super p020ai.q<? extends Drawable>> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x005f A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:6:0x000c, B:27:0x006a, B:11:0x001e, B:21:0x0057, B:24:0x005f, B:14:0x002b, B:17:0x0041), top: B:33:0x0006 }] */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
        
            if (r9 == r0) goto L26;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f40525b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L6d
                goto L6a
            L10:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L18:
                int r1 = r8.f40524a
                java.lang.Object r3 = r8.f40526c
                com.apple.android.music.common.MainActivity r3 = (com.apple.android.music.common.MainActivity) r3
                p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L6d
                goto L57
            L22:
                p020ai.r.b(r9)
                java.lang.Object r9 = r8.f40526c
                Nj.G r9 = (Nj.G) r9
                com.apple.android.music.storeapi.model.Account r9 = r8.f40527d
                lb.b r1 = D1.v.e()     // Catch: java.lang.Throwable -> L6d
                com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r1 = r1.i()     // Catch: java.lang.Throwable -> L6d
                long r4 = r9.getDsid()     // Catch: java.lang.Throwable -> L6d
                com.apple.android.music.storeapi.model.UserProfile r1 = r1.userProfile(r4)     // Catch: java.lang.Throwable -> L6d
                com.apple.android.music.common.MainActivity r4 = r8.f40528e
                int r5 = r8.f40529f
                if (r1 != 0) goto L5c
                D1.v.e()     // Catch: java.lang.Throwable -> L6d
                long r6 = r9.getDsid()     // Catch: java.lang.Throwable -> L6d
                r8.f40526c = r4     // Catch: java.lang.Throwable -> L6d
                r8.f40524a = r5     // Catch: java.lang.Throwable -> L6d
                r8.f40525b = r3     // Catch: java.lang.Throwable -> L6d
                java.lang.Object r9 = p516zb.q.a(r6, r8)     // Catch: java.lang.Throwable -> L6d
                if (r9 != r0) goto L55
                goto L69
            L55:
                r3 = r4
                r1 = r5
            L57:
                com.apple.android.music.storeapi.model.UserProfile r9 = (com.apple.android.music.storeapi.model.UserProfile) r9     // Catch: java.lang.Throwable -> L6d
                r5 = r1
                r4 = r3
                r1 = r9
            L5c:
                r9 = 0
                if (r1 == 0) goto L72
                r8.f40526c = r9     // Catch: java.lang.Throwable -> L6d
                r8.f40525b = r2     // Catch: java.lang.Throwable -> L6d
                java.lang.Object r9 = com.apple.android.music.utils.ExtensionsKt.i(r1, r4, r5, r5, r8)     // Catch: java.lang.Throwable -> L6d
                if (r9 != r0) goto L6a
            L69:
                return r0
            L6a:
                android.graphics.drawable.Drawable r9 = (android.graphics.drawable.Drawable) r9     // Catch: java.lang.Throwable -> L6d
                goto L72
            L6d:
                r8 = move-exception
                ai.q$a r9 = p020ai.r.a(r8)
            L72:
                ai.q r8 = new ai.q
                r8.<init>(r9)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.MainActivity.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            return MainActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return MainActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return MainActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            return MainActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public j() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return MainActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public k() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return MainActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public l() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            return MainActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public m() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return MainActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public n() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return MainActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public o() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            return MainActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public p() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return MainActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public q() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return MainActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public r() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            return MainActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public s() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return MainActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public t() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return MainActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    public MainActivity() {
        l lVar = new l();
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f40507e1 = new androidx.lifecycle.d0(h3.b(MainActivityViewModel.class), new m(), lVar, new n());
        this.f40508f1 = new androidx.lifecycle.d0(h3.b(NavTabsViewModel.class), new p(), new o(), new q());
        this.f40509g1 = new androidx.lifecycle.d0(h3.b(ActionBannerViewModel.class), new s(), new r(), new t());
        this.f40510h1 = new androidx.lifecycle.d0(h3.b(MLIViewModel.class), new g(), new f(), new h());
        this.f40511i1 = new androidx.lifecycle.d0(h3.b(GoogleBillingViewModel.class), new j(), new i(), new k());
        this.f40515m1 = p020ai.l.b(new F7.n(this, 4));
    }

    public static final Object e1(MainActivity mainActivity, C3453c0 c3453c0) throws Throwable {
        boolean zG = A.b.g();
        boolean zIsAnyOffersPageVisible = mainActivity.V().isAnyOffersPageVisible();
        boolean zIsAnyStorePageVisible = mainActivity.V().isAnyStorePageVisible();
        boolean zIsAnyDialogVisible = mainActivity.U().isAnyDialogVisible();
        boolean zQ = mainActivity.M().Q();
        if (!zG) {
            return Unit.f62964a;
        }
        if (zIsAnyOffersPageVisible || zIsAnyStorePageVisible || zIsAnyDialogVisible) {
            return Unit.f62964a;
        }
        if (zQ) {
            return Unit.f62964a;
        }
        Object objM1 = mainActivity.m1(c3453c0);
        return objM1 == p129fi.a.COROUTINE_SUSPENDED ? objM1 : Unit.f62964a;
    }

    public static void j1(Intent intent) {
        if (intent.getBooleanExtra("intent_key_show_downloads", false)) {
            intent.removeExtra("intent_key_show_downloads");
            Bundle bundle = new Bundle();
            DialogHostFragmentKt.b(bundle);
            M9.p.f12363f.e(new C3833b(R.id.downloading_fragment, bundle, null, null, true, 12));
        }
    }

    @Override // com.apple.android.music.mli.MLIViewModel.a
    public final void C(String str) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException unused) {
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p212k.d
    public final boolean R() {
        C1812w c1812wI = com.apple.android.music.library3.librarypin.q.i(this);
        p338q8.S s10 = this.f40505c1;
        if (s10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        R4.m mVar = c1812wI.f14735b;
        O4.H hG = mVar.g();
        HashSet hashSet = new HashSet();
        int i10 = O4.H.f14643h;
        hashSet.add(Integer.valueOf(O4.H.a.a(hG).f14633b.f16919e));
        O4.G gF = mVar.f();
        DrawerLayout drawerLayout = s10.f71051b0;
        if (drawerLayout != null && gF != null) {
            int i11 = O4.G.f14631f;
            for (O4.G g10 : O4.G.a.b(gF)) {
                if (hashSet.contains(Integer.valueOf(g10.f14633b.f16919e))) {
                    if (g10 instanceof O4.H) {
                        int i12 = gF.f14633b.f16919e;
                        int i13 = O4.H.f14643h;
                        if (i12 == O4.H.a.a((O4.H) g10).f14633b.f16919e) {
                        }
                    }
                    drawerLayout.n();
                    return true;
                }
            }
        }
        return c1812wI.f() || super.R();
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity
    public final BaseActivityFragment Y0() {
        ComponentCallbacksC2867o componentCallbacksC2867oZ0;
        NavHostFragment navHostFragmentG = M9.p.g(this);
        if (navHostFragmentG != null && navHostFragmentG.isAdded()) {
            try {
                O4.T t9 = navHostFragmentG.d1().f14735b.f16906s;
                t9.getClass();
                androidx.navigation.fragment.b bVar = (androidx.navigation.fragment.b) t9.b(O4.T.a.a(androidx.navigation.fragment.b.class));
                C5461o c5461o = ExtensionsKt.f51081a;
                C1808s c1808s = (C1808s) p042bi.v.m0((List) bVar.b().f14702e.f16135a.getValue());
                String str = c1808s != null ? c1808s.f14725f : null;
                ComponentCallbacksC2867o componentCallbacksC2867oE = str != null ? navHostFragmentG.getChildFragmentManager().E(str) : null;
                if (componentCallbacksC2867oE instanceof DialogHostFragment) {
                    DialogHostFragment dialogHostFragment = (DialogHostFragment) componentCallbacksC2867oE;
                    componentCallbacksC2867oZ0 = dialogHostFragment.getChildFragmentManager().E(dialogHostFragment.f38415a);
                } else {
                    componentCallbacksC2867oZ0 = Z0();
                }
                if (componentCallbacksC2867oZ0 instanceof BaseActivityFragment) {
                    return (BaseActivityFragment) componentCallbacksC2867oZ0;
                }
                Objects.toString(componentCallbacksC2867oZ0);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity
    public final BaseActivityFragment Z0() {
        NavHostFragment navHostFragmentG = M9.p.g(this);
        BaseActivityFragment baseActivityFragment = null;
        if (navHostFragmentG != null && navHostFragmentG.isAdded()) {
            try {
                ComponentCallbacksC2867o componentCallbacksC2867o = navHostFragmentG.getChildFragmentManager().f30903y;
                if (componentCallbacksC2867o instanceof BaseActivityFragment) {
                    baseActivityFragment = (BaseActivityFragment) componentCallbacksC2867o;
                } else {
                    Objects.toString(componentCallbacksC2867o);
                }
            } catch (IllegalStateException unused) {
            }
        }
        return baseActivityFragment;
    }

    public final DrawerLayout f1() {
        p338q8.S s10 = this.f40505c1;
        if (s10 != null) {
            return s10.f71051b0;
        }
        kotlin.jvm.internal.l.m("binding");
        throw null;
    }

    public final NavigationView g1() {
        p338q8.S s10 = this.f40505c1;
        if (s10 != null) {
            return s10.f71052c0;
        }
        kotlin.jvm.internal.l.m("binding");
        throw null;
    }

    public final MLIViewModel h1() {
        return (MLIViewModel) this.f40510h1.getValue();
    }

    public final MainActivityViewModel i1() {
        return (MainActivityViewModel) this.f40507e1.getValue();
    }

    @Override // com.apple.android.music.mli.MLIViewModel.a
    public final void j() {
        if (p202ja.Y.k().length() > 0) {
            Bundle bundle = new Bundle();
            bundle.putString("mliPageType", "mliPageTypeReview");
            M9.p.d(this, R.id.mli_fragment, bundle, 4);
        }
    }

    public final void k1(Intent intent) {
        Ea.a.f3290a.getClass();
        if ("android.media.action.MEDIA_PLAY_FROM_SEARCH".equals(intent.getAction()) || "android.intent.action.MEDIA_SEARCH".equals(intent.getAction())) {
            a0(this, new S.V(intent, 1, this));
        }
    }

    @Override // com.apple.android.music.mli.MLIViewModel.a
    public final void l() {
        ((ActionBannerViewModel) this.f40509g1.getValue()).notifySortBubbleTipVisible(true);
    }

    @SuppressLint({"RestrictedApi"})
    public final void l1() {
        p338q8.S s10 = this.f40505c1;
        if (s10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        NavigationView navigationView = s10.f71052c0;
        if (navigationView == null || navigationView.getChildCount() == 0) {
            return;
        }
        View childAt = navigationView.getChildAt(0);
        NavigationMenuView navigationMenuView = childAt instanceof NavigationMenuView ? (NavigationMenuView) childAt : null;
        if (navigationMenuView == null) {
            Objects.toString(navigationView.getChildAt(0));
            return;
        }
        p338q8.S s11 = this.f40505c1;
        if (s11 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        ConstraintLayout constraintLayout = s11.f71050a0;
        if (constraintLayout != null) {
            if (!constraintLayout.isLaidOut() || constraintLayout.isLayoutRequested()) {
                constraintLayout.addOnLayoutChangeListener(new c(navigationMenuView));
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
        p338q8.S s12 = this.f40505c1;
        if (s12 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        ConstraintLayout constraintLayout2 = s12.f71050a0;
        if (constraintLayout2 != null) {
            constraintLayout2.removeAllViews();
        }
        p338q8.S s13 = this.f40505c1;
        if (s13 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        s13.s0(null);
        p144gc.d.d().getClass();
        if (p144gc.d.f(this)) {
            Account accountActiveAccount = D1.v.e().a().activeAccount();
            if (accountActiveAccount != null) {
                LayoutInflater layoutInflater = getLayoutInflater();
                p338q8.S s14 = this.f40505c1;
                if (s14 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                AbstractC5870e3 abstractC5870e3 = (AbstractC5870e3) androidx.databinding.g.d(layoutInflater, R.layout.drawer_nav_footer_active_account_monogram, s14.f71050a0, true, androidx.databinding.g.f30585b);
                Object objO0 = Gj.B.o0(accountActiveAccount.getFirstName());
                if (objO0 == null) {
                    objO0 = "";
                }
                Character chO0 = Gj.B.o0(accountActiveAccount.getLastName());
                Object obj = chO0 != null ? chO0 : "";
                StringBuilder sb2 = new StringBuilder();
                sb2.append(objO0);
                sb2.append(obj);
                String upperCase = sb2.toString().toUpperCase(Locale.ROOT);
                kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
                abstractC5870e3.p0(upperCase);
                abstractC5870e3.o0(Gj.A.k0(accountActiveAccount.getFirstName() + " " + accountActiveAccount.getLastName()).toString());
                Nj.O oA = C1699g.a(E.a.g(this), null, null, new e(accountActiveAccount, this, getResources().getDimensionPixelSize(R.dimen.drawer_navigation_account_avatar_size), null), 3);
                Nj.J0 j10 = this.f40514l1;
                if (j10 != null) {
                    j10.a(null);
                }
                this.f40514l1 = C1699g.c(E.a.g(this), null, null, new d(oA, this, accountActiveAccount, null), 3);
            } else {
                LayoutInflater layoutInflater2 = getLayoutInflater();
                p338q8.S s15 = this.f40505c1;
                if (s15 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                androidx.databinding.g.d(layoutInflater2, R.layout.drawer_nav_footer_sign_in, s15.f71050a0, true, androidx.databinding.g.f30585b);
            }
            p338q8.S s16 = this.f40505c1;
            if (s16 != null) {
                s16.s0(new K1(this, 5));
            } else {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
        }
    }

    @Override // com.apple.android.music.mli.MLIViewModel.a
    public final void m() {
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(this);
        AlertController.b bVar = aVar.f29340a;
        bVar.f29315d = bVar.f29312a.getText(R.string.mli_feature_not_available_title);
        aVar.a(R.string.mli_feature_not_available_message);
        aVar.setPositiveButton(R.string.mli_reviews_alert_positive_button, new P()).d();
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
    public final Object m1(p150gi.c cVar) throws Throwable {
        Z z10;
        MainActivity mainActivity;
        ?? r10;
        MainActivity mainActivity2;
        ?? r11;
        boolean zBooleanValue;
        boolean z11;
        if (cVar instanceof Z) {
            z10 = (Z) cVar;
            int i10 = z10.f40722e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                z10.f40722e = i10 - Integer.MIN_VALUE;
            } else {
                z10 = new Z(this, cVar);
            }
        } else {
            z10 = new Z(this, cVar);
        }
        Object objF = z10.f40720c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = z10.f40722e;
        try {
            if (i11 == 0) {
                p020ai.r.b(objF);
                Xj.c cVar2 = Nj.Y.f13596a;
                Xj.b bVar = Xj.b.f26480b;
                C3408a0 c3408a0 = new C3408a0(2, null);
                z10.f40718a = this;
                z10.f40722e = 1;
                objF = C1699g.f(bVar, c3408a0, z10);
                if (objF == aVar) {
                }
                return aVar;
            }
            if (i11 == 1) {
                this = z10.f40718a;
                p020ai.r.b(objF);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i12 = z10.f40719b;
                mainActivity2 = z10.f40718a;
                p020ai.r.b(objF);
                r11 = i12;
            }
            zBooleanValue = ((Boolean) objF).booleanValue();
            if (r11 != 0 && zBooleanValue) {
                return Unit.f62964a;
            }
            if (r11 != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            M9.p.d(mainActivity2, R.id.whatsnew_and_gdpr, p352r2.c.a(new Pair("needs_privacy_acceptance", Boolean.valueOf(z11)), new Pair("show_whats_new", Boolean.valueOf(!zBooleanValue))), 4);
            return Unit.f62964a;
            boolean zBooleanValue2 = ((Boolean) objF).booleanValue();
            mainActivity = this;
            r10 = zBooleanValue2;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            mainActivity = this;
            r10 = 1;
        }
        Xj.c cVar3 = Nj.Y.f13596a;
        Xj.b bVar2 = Xj.b.f26480b;
        C3451b0 c3451b0 = new C3451b0(2, null);
        z10.f40718a = mainActivity;
        z10.f40719b = r10;
        z10.f40722e = 2;
        Object objF2 = C1699g.f(bVar2, c3451b0, z10);
        if (objF2 != aVar) {
            mainActivity2 = mainActivity;
            objF = objF2;
            r11 = r10;
            zBooleanValue = ((Boolean) objF).booleanValue();
            if (r11 != 0) {
            }
            if (r11 != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            M9.p.d(mainActivity2, R.id.whatsnew_and_gdpr, p352r2.c.a(new Pair("needs_privacy_acceptance", Boolean.valueOf(z11)), new Pair("show_whats_new", Boolean.valueOf(!zBooleanValue))), 4);
            return Unit.f62964a;
        }
        return aVar;
    }

    public final void n1() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            h1().startFlow(this);
            return;
        }
        MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
        MediaLibrary.MediaLibraryState mediaLibraryState = mediaLibraryD1 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD1).f37779h : null;
        int i10 = (mediaLibraryState == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS) ? R.string.library_updating_error_msg : R.string.library_loading_error_msg;
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(this);
        AlertController.b bVar = aVar.f29340a;
        bVar.f29315d = bVar.f29312a.getText(R.string.mli_deeplink_error_title);
        aVar.a(i10);
        aVar.setPositiveButton(R.string.mli_reviews_alert_positive_button, new Q()).d();
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0366  */
    /* JADX WARN: Code duplicated, block: B:142:0x036e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        DrawerLayout drawerLayout;
        Context context;
        Uri data;
        BlurTarget blurTarget;
        int i10 = 2;
        a0(this, new Z.k(this, 6));
        i1().addInitializationCondition(((NavTabsViewModel) this.f40508f1.getValue()).getLiveIsLastSeenBottomTabRetrieved());
        i1().addInitializationCondition(i1().getLiveIsConsumptionOnlyResolved());
        p412u2.e dVar = Build.VERSION.SDK_INT >= 31 ? new p412u2.d(this) : new p412u2.e(this);
        dVar.a();
        if (bundle == null) {
            this.f40504b1 = false;
            C1699g.c(E.a.g(this), null, null, new b(null), 3);
        }
        Object systemService = getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        this.f40512j1 = connectivityManager;
        Oa.e.f14891a.getClass();
        Oa.e.f14895e = connectivityManager;
        ConnectivityManager connectivityManager2 = Oa.e.f14895e;
        Network activeNetwork = connectivityManager2 != null ? connectivityManager2.getActiveNetwork() : null;
        NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
        if (networkCapabilities != null) {
            p144gc.d.d().getClass();
            networkCapabilities.hasCapability(16);
            networkCapabilities.hasCapability(12);
            networkCapabilities.hasCapability(19);
            if (networkCapabilities.hasCapability(16) && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(19)) {
                Set<Network> availableNetworks = Oa.e.f14892b;
                kotlin.jvm.internal.l.f(availableNetworks, "availableNetworks");
                synchronized (availableNetworks) {
                    if (activeNetwork != null) {
                        try {
                            availableNetworks.add(activeNetwork);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    Oa.g gVarA = Oa.e.a();
                    Qj.y0 y0Var = Oa.e.f14893c;
                    Oa.f.a aVar = new Oa.f.a(gVarA);
                    y0Var.getClass();
                    y0Var.j(null, aVar);
                    Unit unit = Unit.f62964a;
                }
            } else {
                Oa.e.f14893c.setValue(Oa.f.b.f14902a);
                P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.NETWORK_AVAILABILITY_CHANGE, null));
            }
        } else {
            Oa.e.f14893c.setValue(Oa.f.b.f14902a);
            P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.NETWORK_AVAILABILITY_CHANGE, null));
        }
        i1.f51301b.getClass();
        com.apple.android.music.utils.K kX = i1.x();
        if (kX == com.apple.android.music.utils.K.FOLDABLE) {
            Integer numY = i1.y();
            kX = (numY == null || numY.intValue() >= 600) ? com.apple.android.music.utils.K.TABLET : com.apple.android.music.utils.K.PHONE;
        }
        boolean z10 = kX == com.apple.android.music.utils.K.TABLET;
        Objects.toString(kX);
        setRequestedOrientation(z10 ? -1 : 7);
        Resources resources = getResources();
        kotlin.jvm.internal.l.f(resources, "getResources(...)");
        if (ExtensionsKt.p(resources)) {
            p089e.n.b(this, new p089e.G(0, 0, 2, p089e.E.f56982a));
        } else {
            p089e.n.b(this, new p089e.G(0, 0, 1, p089e.F.f56983a));
        }
        p468x2.T.a(getWindow(), false);
        super.onCreate(bundle);
        if (isFinishing()) {
            return;
        }
        dVar.b(new C1420k0(this, i10));
        p338q8.S s10 = (p338q8.S) androidx.databinding.g.e(this, R.layout.activity_main);
        DrawerLayout drawerLayout2 = s10.f71051b0;
        if (drawerLayout2 != null) {
            drawerLayout2.setStatusBarBackground((Drawable) null);
        }
        C4153i.f51285a.getClass();
        float width = 0.0f;
        if ((Gj.w.y(Build.MANUFACTURER, "google", true) || Gj.w.y(Build.BRAND, "google", true)) && (drawerLayout = s10.f71051b0) != null) {
            drawerLayout.setDrawerElevation(0.0f);
        }
        if (s10.f71049Z != null && (blurTarget = s10.f71047X) != null) {
            View decorView = getWindow().getDecorView();
            kotlin.jvm.internal.l.f(decorView, "getDecorView(...)");
            s10.f71049Z.b(blurTarget).c().d(decorView.getBackground());
        }
        ComposeView dialogsHost = s10.f71048Y;
        kotlin.jvm.internal.l.f(dialogsHost, "dialogsHost");
        com.apple.android.music.commerce.activities.p.T(dialogsHost);
        s10.g0(this);
        s10.u0(i1().getLiveStatusBarHeight());
        s10.t0(i1().getLiveNavBarHeight());
        s10.r0(i1().getActionBarTitleTranslationY());
        s10.q0(i1().getActionBarTitleColor());
        s10.p0(i1().getActionBarTitle());
        s10.o0(i1().getActionBarMainTitleTextSize());
        this.f40505c1 = s10;
        if (this.f40506d1 == null) {
            this.f40506d1 = new T(this);
        }
        O4.J jD1 = ((NavHostFragment) s10.f71056g0.getFragment()).d1();
        T t9 = this.f40506d1;
        if (t9 != null) {
            jD1.h(t9);
            jD1.a(t9);
        }
        p338q8.S s11 = this.f40505c1;
        if (s11 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        p1.i1.a aVar2 = p1.i1.a.f67930a;
        ComposeView composeView = s11.f71057h0;
        composeView.setViewCompositionStrategy(aVar2);
        composeView.setContent(D.f40432b);
        l1();
        p338q8.S s12 = this.f40505c1;
        if (s12 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        Toolbar toolbar = s12.f71055f0;
        p212k.h hVar = (p212k.h) O();
        Object obj = hVar.f61600k;
        if (obj instanceof Activity) {
            hVar.G();
            p212k.a aVar3 = hVar.f61580L;
            if (aVar3 instanceof p212k.y) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            hVar.f61581M = null;
            if (aVar3 != null) {
                aVar3.h();
            }
            hVar.f61580L = null;
            if (toolbar != null) {
                p212k.v vVar = new p212k.v(toolbar, obj != null ? ((Activity) obj).getTitle() : hVar.f61582Q, hVar.f61616y);
                hVar.f61580L = vVar;
                hVar.f61616y.f61625b = vVar.f61675c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                hVar.f61616y.f61625b = null;
            }
            hVar.h();
        }
        p212k.a aVarP = P();
        if (aVarP != null) {
            aVarP.o(false);
        }
        ComponentCallbacksC2867o componentCallbacksC2867oD = M().D(R.id.nav_host_fragment_activity_main);
        C1812w c1812wG = componentCallbacksC2867oD != null ? E1.M.g(componentCallbacksC2867oD) : null;
        if (c1812wG == null) {
            throw new IllegalStateException("Could not obtain a NavController from the NavHostFragment at R.id.nav_host_fragment_activity_main. Something is very wrong.");
        }
        p338q8.S s13 = this.f40505c1;
        if (s13 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        O4.H hG = c1812wG.f14735b.g();
        HashSet hashSet = new HashSet();
        int i11 = O4.H.f14643h;
        hashSet.add(Integer.valueOf(O4.H.a.a(hG).f14633b.f16919e));
        c1812wG.a(new M9.d(this, new S4.a(hashSet, s13.f71051b0, new U())));
        p338q8.S s14 = this.f40505c1;
        if (s14 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        s14.f71055f0.setOverflowIcon(getDrawable(R.drawable.ic_navbar_platter_more));
        p338q8.S s15 = this.f40505c1;
        if (s15 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        A6.j jVar = new A6.j(this);
        WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
        x2.E.d.m(s15.f30564d, jVar);
        i1().getSystemBarAppearance().observe(this, new MainActivity$sam$androidx_lifecycle_Observer$0(new C9.k(this, 8)));
        p338q8.S s16 = this.f40505c1;
        if (s16 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        ((NavHostFragment) s16.f71056g0.getFragment()).getChildFragmentManager().Y(this.f41299Y0, true);
        C1699g.c(E.a.g(this), null, null, new X(this, null), 3);
        NavigationView navigationViewG1 = g1();
        if (navigationViewG1 != null) {
            if (!navigationViewG1.isLaidOut() || navigationViewG1.isLayoutRequested()) {
                navigationViewG1.addOnLayoutChangeListener(new W(this));
            } else {
                boolean z11 = getResources().getBoolean(R.bool.isrtl);
                p338q8.S s17 = this.f40505c1;
                if (s17 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                BlurView blurView = s17.f71049Z;
                if (blurView != null) {
                    DrawerLayout drawerLayoutF1 = f1();
                    if (drawerLayoutF1 == null) {
                        width = navigationViewG1.getWidth() * (z11 ? 1 : -1);
                    } else {
                        View viewE = drawerLayoutF1.e(8388611);
                        if (!(viewE != null ? DrawerLayout.l(viewE) : false)) {
                            width = navigationViewG1.getWidth() * (z11 ? 1 : -1);
                        }
                    }
                    blurView.setTranslationX(width);
                }
                p338q8.S s18 = this.f40505c1;
                if (s18 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                BlurView blurView2 = s18.f71049Z;
                if (blurView2 != null) {
                    ViewGroup.LayoutParams layoutParams = blurView2.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.width = navigationViewG1.getWidth();
                    layoutParams.height = navigationViewG1.getHeight();
                    blurView2.setLayoutParams(layoutParams);
                }
            }
        }
        DrawerLayout drawerLayoutF2 = f1();
        if (drawerLayoutF2 != null) {
            drawerLayoutF2.a(new Y(this));
        }
        ((NavTabsViewModel) this.f40508f1.getValue()).getTabs();
        h1().setBannerHandler(new C2064g0(this, i10));
        com.apple.android.music.mli.o oVarEvaluateStartupAction = h1().evaluateStartupAction();
        if (!kotlin.jvm.internal.l.c(oVarEvaluateStartupAction, com.apple.android.music.mli.o.a.f45519a)) {
            if (kotlin.jvm.internal.l.c(oVarEvaluateStartupAction, com.apple.android.music.mli.o.b.f45520a)) {
                h1().postInitialTransferBanner(this);
            } else {
                if (!(oVarEvaluateStartupAction instanceof com.apple.android.music.mli.o.c)) {
                    throw new p020ai.n();
                }
                h1().startProgressBanner(((com.apple.android.music.mli.o.c) oVarEvaluateStartupAction).f45521a, this);
            }
        }
        if (bundle == null) {
            Intent intent = getIntent();
            if (intent != null) {
                k1(intent);
            }
            Intent intent2 = getIntent();
            if (intent2 != null) {
                j1(intent2);
            }
            Intent intent3 = getIntent();
            if (intent3 != null && intent3.getBooleanExtra("com.apple.android.music.intent.showfullplayer", false)) {
                intent3.removeExtra("com.apple.android.music.intent.showfullplayer");
                i1().requestPlayerSheetExpand();
            }
            Intent intent4 = getIntent();
            if (intent4 != null && (data = intent4.getData()) != null) {
                M9.p.f12364g.e(data);
            }
            com.apple.android.music.navigation.deeplink.z zVar = (com.apple.android.music.navigation.deeplink.z) this.f40515m1.getValue();
            U5.G g10 = new U5.G(this, i10);
            zVar.getClass();
            C5107c.f60731a.getClass();
            if (((Boolean) C5107c.f().d(C5107c.f60737d, Boolean.FALSE)).booleanValue() || (context = zVar.f45642a.get()) == null) {
                return;
            }
            p396t6.a aVar4 = new p396t6.a(context);
            try {
                aVar4.i1(new Ei.S(aVar4, g10, zVar, 4));
            } catch (Exception unused) {
                C5107c.f60731a.getClass();
                C5107c.f().h(C5107c.f60737d, Boolean.TRUE);
                g10.invoke(null);
            }
        }
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onDestroy() {
        Oa.e eVar = Oa.e.f14891a;
        eVar.getClass();
        if (Oa.e.f14895e == this.f40512j1) {
            eVar.getClass();
            Oa.e.f14895e = null;
        }
        this.f40512j1 = null;
        super.onDestroy();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p398t8.c
    public final void onDownloadStateChanged(p398t8.b bVar, p398t8.d dVar) {
        DownloadService downloadService;
        DownloadService downloadService2;
        super.onDownloadStateChanged(bVar, dVar);
        boolean z10 = false;
        switch (a.f40516a[dVar.ordinal()]) {
            case 1:
            case 2:
                this.f41163o0.setServiceDownloading(true);
                break;
            case 3:
                com.apple.android.music.download.controller.a.f43025a.getClass();
                DownloadService.d dVar2 = com.apple.android.music.download.controller.a.f43027c;
                int iB = (dVar2 == null || (downloadService = dVar2.f43022f.get()) == null) ? 0 : downloadService.f43006a.b();
                LibraryViewModel libraryViewModel = this.f41163o0;
                if (com.apple.android.music.download.controller.a.l() && iB > 0) {
                    z10 = true;
                }
                libraryViewModel.setServiceDownloading(z10);
                this.f41163o0.setRemainingDownloadsCount(iB);
                break;
            case 4:
            case 5:
            case 6:
                this.f41163o0.setServiceDownloading(false);
                this.f41163o0.setRemainingDownloadsCount(0);
                break;
            default:
                return;
        }
        com.apple.android.music.download.controller.a.f43025a.getClass();
        DownloadService.d dVar3 = com.apple.android.music.download.controller.a.f43027c;
        if (dVar3 != null && (downloadService2 = dVar3.f43022f.get()) != null) {
            downloadService2.f43006a.b();
        }
        com.apple.android.music.download.controller.a.l();
        com.apple.android.music.download.controller.a.m();
        dVar.toString();
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity
    public void onEventMainThread(StoreFrontUpdateEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        super.onEventMainThread(event);
        ((NavTabsViewModel) this.f40508f1.getValue()).getTabs();
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity, p089e.i, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Bundle extras;
        kotlin.jvm.internal.l.g(intent, "intent");
        super.onNewIntent(intent);
        k1(intent);
        Uri data = intent.getData();
        if (data != null && (extras = intent.getExtras()) != null && extras.containsKey("medialibrary_pid")) {
            intent.setData(null);
            C3836e.c(data, this, extras, 4);
        }
        j1(intent);
        if (intent.getBooleanExtra("com.apple.android.music.intent.showfullplayer", false)) {
            intent.removeExtra("com.apple.android.music.intent.showfullplayer");
            i1().requestPlayerSheetExpand();
        }
        Uri data2 = intent.getData();
        if (data2 != null) {
            M9.p.f12364g.e(data2);
        }
        if (intent.getBooleanExtra("intent_key_start_mli", false)) {
            n1();
            intent.removeExtra("intent_key_start_mli");
        }
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        M9.p.f12358a.getClass();
        Uri uri = (Uri) Pj.l.b(M9.p.f12364g.B());
        if (uri != null) {
            try {
                C3836e.c(uri, this, null, 12);
                Unit unit = Unit.f62964a;
            } catch (Exception unused) {
                uri.toString();
            }
        }
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (getIntent().getBooleanExtra("intent_key_start_mli", false)) {
            n1();
            getIntent().removeExtra("intent_key_start_mli");
        }
        com.apple.android.music.mli.o oVarEvaluateResumeAction = h1().evaluateResumeAction();
        if (oVarEvaluateResumeAction instanceof com.apple.android.music.mli.o.c) {
            h1().startProgressBanner(((com.apple.android.music.mli.o.c) oVarEvaluateResumeAction).f45521a, this);
        }
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStart() {
        super.onStart();
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(16).build();
        try {
            ConnectivityManager connectivityManager = this.f40512j1;
            if (connectivityManager != null) {
                connectivityManager.registerNetworkCallback(networkRequestBuild, Oa.e.f14891a);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStop() {
        try {
            ConnectivityManager connectivityManager = this.f40512j1;
            if (connectivityManager != null) {
                connectivityManager.unregisterNetworkCallback(Oa.e.f14891a);
            }
        } catch (IllegalArgumentException unused) {
        }
        super.onStop();
    }

    @Override // com.apple.android.music.mli.MLIViewModel.a
    public final void t() {
        Bundle bundle = new Bundle();
        bundle.putString("mliPageType", "mliPageTypeStart");
        M9.p.d(this, R.id.mli_fragment, bundle, 4);
    }

    @Override // com.apple.android.music.mli.MLIViewModel.a
    public final void x(final String str, final String str2) {
        final String string = getString(R.string.mli_reviews_alert_positive_button);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        final String string2 = getString(R.string.mli_reviews_alert_negative_button);
        kotlin.jvm.internal.l.f(string2, "getString(...)");
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.apple.android.music.common.S
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                int i11 = MainActivity.f40503n1;
                String str3 = i10 == -1 ? string : string2;
                String str4 = i10 == -1 ? "ok" : "dismiss";
                MainActivity mainActivity = this;
                if (i10 == -1) {
                    ((ActionBannerViewModel) mainActivity.f40509g1.getValue()).dismissBanner();
                    p202ja.Y.t(true);
                    if (dialogInterface != null) {
                        dialogInterface.dismiss();
                    }
                } else if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                com.apple.android.music.metrics.b.y(mainActivity, "UnmatchedConfirmation", "OkCancel", str, str2, new String[]{"OK", "Cancel"}, str3, null, str4, null);
            }
        };
        androidx.appcompat.app.d.a title = new androidx.appcompat.app.d.a(this).setTitle(str);
        title.f29340a.f29317f = str2;
        title.c(string, onClickListener);
        title.b(string2, onClickListener);
        title.d();
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity
    public final View y0() {
        p338q8.S s10 = this.f40505c1;
        if (s10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        View mainContainer = s10.f71053d0;
        kotlin.jvm.internal.l.f(mainContainer, "mainContainer");
        return mainContainer;
    }
}
