package com.apple.android.music.library3;

import C3.C0984b;
import F7.C1124c;
import F7.C1131j;
import J3.C1366x;
import Nj.C1699g;
import Nj.C1732x;
import Nj.InterfaceC1721r0;
import O4.C1813x;
import Qj.C1846v;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2074k;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.C2104z0;
import S.w1;
import S.y1;
import Sa.C2141o;
import Sa.C2142p;
import Sa.C2145t;
import Sa.C2150y;
import Sb.A2;
import Sb.C2250o;
import Sb.C2287t2;
import Sb.C2298v;
import Sb.F5;
import U5.C2449x;
import V.C2517h;
import V.InterfaceC2511b;
import V.InterfaceC2523n;
import V.InterfaceC2530v;
import V0.C2558y;
import W.C2660t;
import X.C2680g;
import X8.C2735t;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C2926y;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C3282g;
import com.apple.android.music.collection.mediaapi.fragment.C3294k;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.commerce.fragments.C3370d;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.EnumC3570z;
import com.apple.android.music.common.NavTabsViewModel;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library2.C3643a;
import com.apple.android.music.library2.C3655m;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.LibraryComposeContentFragment.C3668d;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.google.android.gms.internal.measurement.C4625j2;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p031b7.C3063a;
import p252m1.C5460n0;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.InterfaceC5563g;
import p446w0.C6522w3;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006+²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\f\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0015\u001a\u0004\u0018\u00010\u00148\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0017\u001a\u0004\u0018\u00010\u00168\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0019\u001a\u0004\u0018\u00010\u00188\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\nX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\u001d\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010 \u001a\u00020\u001f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010!\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\nX\u008a\u0084\u0002²\u0006\u000e\u0010#\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010$\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010%\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00118\nX\u008a\u0084\u0002²\u0006\u0012\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010*\u001a\u00020)8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/library3/LibraryComposeContentFragment;", "LYb/i;", "Lcom/apple/android/music/library2/J;", "<init>", "()V", "Lcom/apple/android/music/common/ActivityViewModel;", "activityViewModel", "", "isSubscriberEnabled", "Lcom/apple/android/music/library3/H;", "libraryLoadingError", "Lcom/apple/android/music/library3/G;", "showLibraryLoader", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "pinItems", "recentItemsList", "", "Lcom/apple/android/music/library/model/LibrarySections;", "headerSectionsList", "Lcom/apple/android/music/library2/a;", "bannerProgress", "LQ7/e;", "actionBanner", "Lcom/apple/android/music/library2/I;", "titles", "Lcom/apple/android/music/library/model/LibraryState;", "libraryState", "isEditPinsMode", "isLibraryPinsTooltipAlreadyDismissed", "isRefreshing", "", "pinItemMovePositionOffset", "isRefreshingWorkaround", "showBottomMenu", "isLibraryCreated", "isLibraryReady", "isOverlapWithNavTabs", "LBa/C$d;", "builder", "libraryPins", "Lcom/apple/android/music/common/BaseViewModel;", "baseViewModel", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class LibraryComposeContentFragment extends Yb.i implements com.apple.android.music.library2.J {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ int f44381U = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final com.apple.android.music.common.B f44382H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Nj.J0 f44383L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C3492t0 f44384M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Nj.J0 f44385Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public h9.a f44386T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC1721r0 f44387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC1721r0 f44388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC1721r0 f44389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public UpdateLibraryEvent f44390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f44391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.d0 f44392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.lifecycle.d0 f44393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.lifecycle.d0 f44394h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C3688h f44395j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.lifecycle.K<Unit> f44396k;
    public C3696l l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Nj.J0 f44397x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Nj.J0 f44398y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class A extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public A() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return LibraryComposeContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public B() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return LibraryComposeContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class C extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public C() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = LibraryComposeContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class D extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public D() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return LibraryComposeContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class E extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public E() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return LibraryComposeContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class F extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public F() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = LibraryComposeContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class G extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public G() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return LibraryComposeContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class H extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public H() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return LibraryComposeContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class I extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public I() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = LibraryComposeContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$AppBarButtons$1$1", f = "LibraryComposeContentFragment.kt", l = {1306}, m = "invokeSuspend")
    public static final class C3665a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44408a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f44410c;

        /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$AppBarButtons$1$1$1", f = "LibraryComposeContentFragment.kt", l = {}, m = "invokeSuspend")
        public static final class C0531a extends p150gi.i implements p308oi.q<InterfaceC1833h<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Throwable f44411a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ InterfaceC7000t0<Boolean> f44412b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0531a(InterfaceC7000t0<Boolean> interfaceC7000t0, Continuation<? super C0531a> continuation) {
                super(3, continuation);
                this.f44412b = interfaceC7000t0;
            }

            @Override // p308oi.q
            public final Object invoke(InterfaceC1833h<? super Boolean> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
                C0531a c0531a = new C0531a(this.f44412b, continuation);
                c0531a.f44411a = th2;
                return c0531a.invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                if (this.f44411a == null) {
                    boolean z10 = com.apple.android.medialibrary.library.a.d0() != null;
                    int i10 = LibraryComposeContentFragment.f44381U;
                    this.f44412b.setValue(Boolean.valueOf(z10));
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3665a(InterfaceC7000t0<Boolean> interfaceC7000t0, Continuation<? super C3665a> continuation) {
            super(2, continuation);
            this.f44410c = interfaceC7000t0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryComposeContentFragment.this.new C3665a(this.f44410c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((C3665a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44408a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C1846v c1846v = new C1846v(LibraryComposeContentFragment.this.getLibraryViewModel().getMediaLibraryCreationFlow(), new C0531a(this.f44410c, null));
                this.f44408a = 1;
                if (Q0.j(c1846v, this) == aVar) {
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

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$AppBarButtons$2$1", f = "LibraryComposeContentFragment.kt", l = {1318}, m = "invokeSuspend")
    public static final class C3666b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44413a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f44415c;

        /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$AppBarButtons$2$1$1", f = "LibraryComposeContentFragment.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.q<InterfaceC1833h<? super MediaLibrary.MediaLibraryState>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Throwable f44416a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ LibraryComposeContentFragment f44417b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ InterfaceC7000t0<Boolean> f44418c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LibraryComposeContentFragment libraryComposeContentFragment, InterfaceC7000t0<Boolean> interfaceC7000t0, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f44417b = libraryComposeContentFragment;
                this.f44418c = interfaceC7000t0;
            }

            @Override // p308oi.q
            public final Object invoke(InterfaceC1833h<? super MediaLibrary.MediaLibraryState> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
                a aVar = new a(this.f44417b, this.f44418c, continuation);
                aVar.f44416a = th2;
                return aVar.invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                Throwable th2 = this.f44416a;
                if (th2 == null) {
                    MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                    boolean z10 = false;
                    if (mediaLibraryD0 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
                        z10 = true;
                    }
                    int i10 = LibraryComposeContentFragment.f44381U;
                    this.f44418c.setValue(Boolean.valueOf(z10));
                } else {
                    Nj.K.c(Log.w(this.f44417b.b0(), "AppBarButtons(): canceled before MediaLibrary was successfully initialized!", th2));
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3666b(InterfaceC7000t0<Boolean> interfaceC7000t0, Continuation<? super C3666b> continuation) {
            super(2, continuation);
            this.f44415c = interfaceC7000t0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryComposeContentFragment.this.new C3666b(this.f44415c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((C3666b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44413a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                LibraryComposeContentFragment libraryComposeContentFragment = LibraryComposeContentFragment.this;
                C1846v c1846v = new C1846v(libraryComposeContentFragment.getLibraryViewModel().getMediaLibraryInitializedFlow(), new a(libraryComposeContentFragment, this.f44415c, null));
                this.f44413a = 1;
                if (Q0.j(c1846v, this) == aVar) {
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

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$LibraryContent$3$1", f = "LibraryComposeContentFragment.kt", l = {828}, m = "invokeSuspend")
    public static final class C3667c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1832g<Unit> f44420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ V.Z f44421c;

        /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ V.Z f44422a;

            public a(V.Z z10) {
                this.f44422a = z10;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                L0.u uVar = V.Z.w;
                V.Z z10 = this.f44422a;
                Object objA = z10.a(K.O0.Default, new V.U(z10, null), continuation);
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                if (objA != aVar) {
                    objA = Unit.f62964a;
                }
                return objA == aVar ? objA : Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3667c(InterfaceC1832g<Unit> interfaceC1832g, V.Z z10, Continuation<? super C3667c> continuation) {
            super(2, continuation);
            this.f44420b = interfaceC1832g;
            this.f44421c = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3667c(this.f44420b, this.f44421c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((C3667c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44419a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                a aVar2 = new a(this.f44421c);
                this.f44419a = 1;
                if (this.f44420b.collect(aVar2, this) == aVar) {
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

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3668d implements p308oi.q<InterfaceC2530v, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C5525w f44424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f44425c;

        public C3668d(C5525w c5525w, InterfaceC7000t0 interfaceC7000t0) {
            this.f44424b = c5525w;
            this.f44425c = interfaceC7000t0;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2530v interfaceC2530v, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2530v item = interfaceC2530v;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                LibraryComposeContentFragment libraryComposeContentFragment = LibraryComposeContentFragment.this;
                libraryComposeContentFragment.x1(libraryComposeContentFragment.T(false, false), (List) this.f44425c.getValue(), this.f44424b, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3669e implements p308oi.q<InterfaceC2530v, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f44426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ LibraryComposeContentFragment f44427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f44428c;

        public C3669e(LibraryComposeContentFragment libraryComposeContentFragment, InterfaceC7000t0 interfaceC7000t0, boolean z10) {
            this.f44426a = z10;
            this.f44427b = libraryComposeContentFragment;
            this.f44428c = interfaceC7000t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.q
        public final Unit invoke(InterfaceC2530v interfaceC2530v, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2530v item = interfaceC2530v;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = LibraryComposeContentFragment.f44381U;
                C2287t2.a((LibraryState) this.f44428c.getValue(), this.f44426a, this.f44427b, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3670f implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f44429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f44430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ V.Z f44431c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ LibraryComposeContentFragment f44432d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f44433e;

        public C3670f(boolean z10, boolean z11, V.Z z12, LibraryComposeContentFragment libraryComposeContentFragment, InterfaceC7000t0 interfaceC7000t0) {
            this.f44429a = z10;
            this.f44430b = z11;
            this.f44431c = z12;
            this.f44432d = libraryComposeContentFragment;
            this.f44433e = interfaceC7000t0;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else if (this.f44429a) {
                interfaceC6988n2.P(81064833);
                Ba.C.f988a.a(null, null, null, null, interfaceC6988n2, 24576, 15);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(80554418);
                InterfaceC7000t0 interfaceC7000t0 = this.f44433e;
                boolean z10 = this.f44430b;
                LibraryComposeContentFragment libraryComposeContentFragment = this.f44432d;
                if (z10) {
                    interfaceC6988n2.P(80583930);
                    Ba.C.f988a.i(H0.i.c(1515543294, true, new C3698m(libraryComposeContentFragment, interfaceC7000t0), interfaceC6988n2), interfaceC6988n2, 54, 0);
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(80755670);
                    Ba.C.f988a.k(this.f44431c, H0.i.c(-1710120026, true, new C3700n(libraryComposeContentFragment, interfaceC7000t0), interfaceC6988n2), interfaceC6988n2, BR.textColorOverride);
                    interfaceC6988n2.J();
                }
                interfaceC6988n2.J();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$LibraryContent$librarySectionsGridState$1$1", f = "LibraryComposeContentFragment.kt", l = {}, m = "invokeSuspend")
    public static final class C3673i extends p150gi.i implements p308oi.r<Nj.G, InterfaceC2523n, InterfaceC2523n, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ InterfaceC2523n f44434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC2523n f44435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f44436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6996r0 f44437d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ LibraryComposeContentFragment f44438e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3673i(InterfaceC7000t0 interfaceC7000t0, InterfaceC6996r0 interfaceC6996r0, LibraryComposeContentFragment libraryComposeContentFragment, Continuation continuation) {
            super(4, continuation);
            this.f44436c = interfaceC7000t0;
            this.f44437d = interfaceC6996r0;
            this.f44438e = libraryComposeContentFragment;
        }

        @Override // p308oi.r
        public final Object invoke(Nj.G g10, InterfaceC2523n interfaceC2523n, InterfaceC2523n interfaceC2523n2, Continuation<? super Unit> continuation) {
            C3673i c3673i = new C3673i(this.f44436c, this.f44437d, this.f44438e, continuation);
            c3673i.f44434a = interfaceC2523n;
            c3673i.f44435b = interfaceC2523n2;
            return c3673i.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            InterfaceC2523n interfaceC2523n = this.f44434a;
            InterfaceC2523n interfaceC2523n2 = this.f44435b;
            int i10 = LibraryComposeContentFragment.f44381U;
            List list = (List) this.f44436c.getValue();
            if (list != null) {
                ArrayList arrayListO0 = p042bi.v.O0(list);
                int index = interfaceC2523n2.getIndex();
                InterfaceC6996r0 interfaceC6996r0 = this.f44437d;
                ExtensionsKt.s(arrayListO0, interfaceC2523n.getIndex() - interfaceC6996r0.p(), index - interfaceC6996r0.p());
                this.f44438e.getLibraryViewModel().notifyHeadersChanged(arrayListO0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$LibraryContent$reorderableLazyGridStateForPinItems$1$1", f = "LibraryComposeContentFragment.kt", l = {}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.r<Nj.G, InterfaceC2523n, InterfaceC2523n, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ InterfaceC2523n f44439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC2523n f44440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f44441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6996r0 f44442d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ LibraryComposeContentFragment f44443e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC7000t0 interfaceC7000t0, InterfaceC6996r0 interfaceC6996r0, LibraryComposeContentFragment libraryComposeContentFragment, Continuation continuation) {
            super(4, continuation);
            this.f44441c = interfaceC7000t0;
            this.f44442d = interfaceC6996r0;
            this.f44443e = libraryComposeContentFragment;
        }

        @Override // p308oi.r
        public final Object invoke(Nj.G g10, InterfaceC2523n interfaceC2523n, InterfaceC2523n interfaceC2523n2, Continuation<? super Unit> continuation) {
            j jVar = new j(this.f44441c, this.f44442d, this.f44443e, continuation);
            jVar.f44439a = interfaceC2523n;
            jVar.f44440b = interfaceC2523n2;
            return jVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            InterfaceC2523n interfaceC2523n = this.f44439a;
            InterfaceC2523n interfaceC2523n2 = this.f44440b;
            int i10 = LibraryComposeContentFragment.f44381U;
            ArrayList arrayListO0 = p042bi.v.O0((List) this.f44441c.getValue());
            int index = interfaceC2523n.getIndex();
            InterfaceC6996r0 interfaceC6996r0 = this.f44442d;
            ExtensionsKt.s(arrayListO0, index - interfaceC6996r0.p(), interfaceC2523n2.getIndex() - interfaceC6996r0.p());
            this.f44443e.getLibraryViewModel().notifyPinItemsChanged(arrayListO0);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<LibrarySections> f44445b;

        /* JADX WARN: Multi-variable type inference failed */
        public k(List<? extends LibrarySections> list) {
            this.f44445b = list;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = LibraryComposeContentFragment.f44381U;
                LibraryComposeContentFragment.this.v1(this.f44445b, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f44447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f44448c;

        static {
            int[] iArr = new int[LibraryState.values().length];
            try {
                iArr[LibraryState.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LibraryState.LIBRARY_EDIT_PINS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LibraryState.LIBRARY_EDIT_CATEGORIES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LibraryState.ADD_MUSIC_TO_PLAYLIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LibraryState.DOWNLOADED_MUSIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f44446a = iArr;
            int[] iArr2 = new int[LibrarySections.values().length];
            try {
                iArr2[LibrarySections.DOWNLOADED.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[LibrarySections.SHOWS.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[LibrarySections.CURRENTLY_DOWNLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            f44447b = iArr2;
            int[] iArr3 = new int[Q7.e.a.values().length];
            try {
                iArr3[Q7.e.a.MLI_INITIATE_IMPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[Q7.e.a.MLI_PROGRESS_INDICATOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[Q7.e.a.MLI_CONNECTIVITY.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[Q7.e.a.MLI_COMPLETION.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            f44448c = iArr3;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends C3655m {

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public final /* synthetic */ boolean f44449c0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(boolean z10, Context context, androidx.lifecycle.C c10, LibraryViewModel libraryViewModel) {
            super(context, c10, libraryViewModel);
            this.f44449c0 = z10;
            kotlin.jvm.internal.l.d(context);
            kotlin.jvm.internal.l.d(c10);
        }

        @Override // com.apple.android.music.common.C3492t0, com.apple.android.music.common.r
        public final boolean p0() {
            return this.f44449c0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements Zb.g {
        @Override // Zb.g
        public final void a(O0.i modifier, int i10, List<? extends MediaEntity> entities, W8.d gridType, boolean z10, String str, p308oi.q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, p308oi.p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC6988n interfaceC6988n, int i11) {
            kotlin.jvm.internal.l.g(modifier, "modifier");
            kotlin.jvm.internal.l.g(entities, "entities");
            kotlin.jvm.internal.l.g(gridType, "gridType");
            kotlin.jvm.internal.l.g(onClicked, "onClicked");
            kotlin.jvm.internal.l.g(onLongClicked, "onLongClicked");
            interfaceC6988n.P(-779422410);
            interfaceC6988n.J();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends CommonHeaderCollectionItem {
        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
        public final int getContentType() {
            return 56;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public p() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return LibraryComposeContentFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p f44451a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(p pVar) {
            super(0);
            this.f44451a = pVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f44451a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f44452a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(p020ai.k kVar) {
            super(0);
            this.f44452a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f44452a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f44453a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(p020ai.k kVar) {
            super(0);
            this.f44453a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f44453a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f44455b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(p020ai.k kVar) {
            super(0);
            this.f44455b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory;
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f44455b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = LibraryComposeContentFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class u extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ActivityC2871t f44456a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(ActivityC2871t activityC2871t) {
            super(0);
            this.f44456a = activityC2871t;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            return this.f44456a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class v extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ActivityC2871t f44457a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(ActivityC2871t activityC2871t) {
            super(0);
            this.f44457a = activityC2871t;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return this.f44457a.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ActivityC2871t f44458a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(ActivityC2871t activityC2871t) {
            super(0);
            this.f44458a = activityC2871t;
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return this.f44458a.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$onViewCreated$1", f = "LibraryComposeContentFragment.kt", l = {BR.spotlightTitle}, m = "invokeSuspend")
    public static final class x extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44459a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$onViewCreated$1$2", f = "LibraryComposeContentFragment.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Boolean, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f44461a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ LibraryComposeContentFragment f44462b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LibraryComposeContentFragment libraryComposeContentFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f44462b = libraryComposeContentFragment;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f44462b, continuation);
                aVar.f44461a = ((Boolean) obj).booleanValue();
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((a) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                List<LibrarySections> currentSectionHeaders;
                List<LibrarySections> currentSectionHeaders2;
                boolean z10 = true;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                boolean z11 = this.f44461a;
                LibrarySections librarySections = LibrarySections.CURRENTLY_DOWNLOADING;
                librarySections.setHidden(!z11);
                int i10 = LibraryComposeContentFragment.f44381U;
                LibraryComposeContentFragment libraryComposeContentFragment = this.f44462b;
                LibraryState currentLibraryState = libraryComposeContentFragment.getCurrentLibraryState();
                LibraryState libraryState = LibraryState.DOWNLOADED_MUSIC;
                boolean z12 = currentLibraryState == libraryState && z11 && ((currentSectionHeaders2 = libraryComposeContentFragment.getLibraryViewModel().getCurrentSectionHeaders()) == null || !currentSectionHeaders2.contains(librarySections));
                boolean z13 = libraryComposeContentFragment.getCurrentLibraryState() == libraryState && !z11 && (currentSectionHeaders = libraryComposeContentFragment.getLibraryViewModel().getCurrentSectionHeaders()) != null && currentSectionHeaders.contains(librarySections);
                if (!z12 && !z13) {
                    z10 = false;
                }
                if (z10) {
                    libraryComposeContentFragment.l(false);
                }
                return Unit.f62964a;
            }
        }

        public x(Continuation<? super x> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryComposeContentFragment.this.new x(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((x) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44459a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                LibraryComposeContentFragment libraryComposeContentFragment = LibraryComposeContentFragment.this;
                Qj.m0 m0VarL = C4.f.l(new Ba.O(libraryComposeContentFragment, 3));
                a aVar2 = new a(libraryComposeContentFragment, null);
                this.f44459a = 1;
                if (Q0.k(m0VarL, aVar2, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$onViewCreated$2", f = "LibraryComposeContentFragment.kt", l = {BR.tileBG}, m = "invokeSuspend")
    public static final class y extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44463a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ LibraryComposeContentFragment f44465a;

            /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$y$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0532a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f44466a;

                static {
                    int[] iArr = new int[com.apple.android.music.viewmodel.g.values().length];
                    try {
                        iArr[com.apple.android.music.viewmodel.g.LIBRARY_EDIT_PINS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[com.apple.android.music.viewmodel.g.LIBRARY_EDIT_CATEGORIES.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[com.apple.android.music.viewmodel.g.LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[com.apple.android.music.viewmodel.g.LIBRARY_PINS_FORCE_NEW_QUERY.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f44466a = iArr;
                }
            }

            public a(LibraryComposeContentFragment libraryComposeContentFragment) {
                this.f44465a = libraryComposeContentFragment;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                P9.e eVar = (P9.e) obj;
                int i10 = LibraryComposeContentFragment.f44381U;
                Objects.toString(eVar.f15332a);
                int i11 = C0532a.f44466a[eVar.f15332a.ordinal()];
                LibraryComposeContentFragment libraryComposeContentFragment = this.f44465a;
                if (i11 == 1) {
                    libraryComposeContentFragment.getLibraryViewModel().notifyModeChanged(false, false, false, true);
                } else if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            throw new p020ai.n();
                        }
                        libraryComposeContentFragment.getLibraryViewModel().forceNextLibraryRecentsRequery();
                        libraryComposeContentFragment.l(false);
                    } else if (libraryComposeContentFragment.getLibraryViewModel().getLibraryPins().getValue().isEmpty()) {
                        libraryComposeContentFragment.A1();
                    } else {
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                        com.apple.android.music.library3.C c10 = new com.apple.android.music.library3.C(AppleMusicApplication.a.a().getString(R.string.menu_new_playlist));
                        C3492t0 c3492t0 = libraryComposeContentFragment.f44384M;
                        if (c3492t0 != null) {
                            c3492t0.s(0, null, c10);
                        }
                    }
                } else if (libraryComposeContentFragment.getLibraryViewModel().getTitlesLiveResult().getValue() != null) {
                    libraryComposeContentFragment.A1();
                }
                return Unit.f62964a;
            }
        }

        public y(Continuation<? super y> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryComposeContentFragment.this.new y(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((y) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44463a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                P9.f.f15333a.getClass();
                Qj.k0 k0Var = P9.f.f15341i;
                a aVar2 = new a(LibraryComposeContentFragment.this);
                this.f44463a = 1;
                if (k0Var.f16132a.collect(aVar2, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$showLibraryLoadingError$2", f = "LibraryComposeContentFragment.kt", l = {2488}, m = "invokeSuspend")
    public static final class z extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44467a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f44469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f44470d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f44471e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f44472f;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p308oi.a<Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ LibraryComposeContentFragment f44473a;

            public a(LibraryComposeContentFragment libraryComposeContentFragment) {
                this.f44473a = libraryComposeContentFragment;
            }

            @Override // p308oi.a
            public final Unit invoke() {
                int i10 = LibraryComposeContentFragment.f44381U;
                LibraryComposeContentFragment libraryComposeContentFragment = this.f44473a;
                libraryComposeContentFragment.getClass();
                if (D1.v.e().a().isLoggedIn()) {
                    Qb.a.f15781a.getClass();
                    if (Qb.a.j()) {
                        libraryComposeContentFragment.removeErrorPage();
                        libraryComposeContentFragment.B0();
                    }
                }
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements p308oi.a<Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f44474a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f44475b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ LibraryComposeContentFragment f44476c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ String f44477d;

            public b(String str, String str2, String str3, LibraryComposeContentFragment libraryComposeContentFragment, String str4) {
                this.f44474a = str;
                this.f44475b = str3;
                this.f44476c = libraryComposeContentFragment;
                this.f44477d = str4;
            }

            @Override // p308oi.a
            public final Unit invoke() {
                int i10 = LibraryComposeContentFragment.f44381U;
                LibraryComposeContentFragment libraryComposeContentFragment = this.f44476c;
                libraryComposeContentFragment.getLibraryViewModel().notifyLibraryLoadingErrorChanged(new com.apple.android.music.library3.H(this.f44474a, this.f44477d, false, this.f44475b, new a(libraryComposeContentFragment)));
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(String str, String str2, String str3, String str4, Continuation<? super z> continuation) {
            super(2, continuation);
            this.f44469c = str;
            this.f44470d = str2;
            this.f44471e = str3;
            this.f44472f = str4;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryComposeContentFragment.this.new z(this.f44469c, this.f44470d, this.f44471e, this.f44472f, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((z) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0070  */
        /* JADX WARN: Code duplicated, block: B:19:0x0081 A[RETURN] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            b bVar;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44467a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                AbstractC2922u lifecycle = LibraryComposeContentFragment.this.getViewLifecycleOwner().getLifecycle();
                AbstractC2922u.b bVar2 = AbstractC2922u.b.STARTED;
                Xj.c cVar = Nj.Y.f13596a;
                Oj.e eVarZ0 = Uj.q.f22955a.z0();
                boolean zO0 = eVarZ0.o0(getContext());
                String str = this.f44472f;
                String str2 = this.f44469c;
                String str3 = this.f44471e;
                LibraryComposeContentFragment libraryComposeContentFragment = LibraryComposeContentFragment.this;
                if (zO0) {
                    bVar = new b(str2, this.f44470d, str3, libraryComposeContentFragment, str);
                    this.f44467a = 1;
                    if (androidx.lifecycle.k0.a(lifecycle, bVar2, zO0, eVarZ0, bVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (lifecycle.b() == AbstractC2922u.b.DESTROYED) {
                        throw new C2926y(null);
                    }
                    if (lifecycle.b().compareTo(bVar2) >= 0) {
                        int i11 = LibraryComposeContentFragment.f44381U;
                        libraryComposeContentFragment.getLibraryViewModel().notifyLibraryLoadingErrorChanged(new com.apple.android.music.library3.H(str2, str, false, str3, new a(libraryComposeContentFragment)));
                        Unit unit = Unit.f62964a;
                    } else {
                        bVar = new b(str2, this.f44470d, str3, libraryComposeContentFragment, str);
                        this.f44467a = 1;
                        if (androidx.lifecycle.k0.a(lifecycle, bVar2, zO0, eVarZ0, bVar, this) == aVar) {
                            return aVar;
                        }
                    }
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

    public LibraryComposeContentFragment() {
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f44392f = androidx.fragment.app.a0.a(this, h3.b(ActivityViewModel.class), new A(), new B(), new C());
        this.f44393g = androidx.fragment.app.a0.a(this, h3.b(ActionBannerViewModel.class), new D(), new E(), new F());
        this.f44394h = androidx.fragment.app.a0.a(this, h3.b(MLIViewModel.class), new G(), new H(), new I());
        this.f44382H = new com.apple.android.music.common.B();
    }

    public static boolean t1(LibraryComposeContentFragment libraryComposeContentFragment, MenuItem menuItem) {
        kotlin.jvm.internal.l.g(menuItem, "menuItem");
        return super.onOptionsItemSelected(menuItem);
    }

    public static boolean u1(LibraryComposeContentFragment libraryComposeContentFragment) {
        return super.onBackPressed();
    }

    public final void A1() {
        if (getLibraryViewModel().getTitlesLiveResult().getValue() != null) {
            LibraryViewModel.notifyModeChanged$default(getLibraryViewModel(), true, false, false, false, 8, null);
        }
    }

    public String B1() {
        String string = getString(R.string.recently_added);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return string;
    }

    public boolean C1(Q7.e eVar) {
        Q7.e.a aVar = eVar != null ? eVar.f15698a : null;
        int i10 = aVar == null ? -1 : l.f44448c[aVar.ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4;
    }

    public final void D1() {
        ActivityC2871t activity = getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity != null) {
            C3368b.c cVar = new C3368b.c();
            cVar.f40223a = baseActivity.getString(R.string.library_pins_collection_no_content_dialog_title);
            cVar.f40224b = baseActivity.getString(R.string.library_pins_collection_no_content_dialog_msg);
            baseActivity.l0(cVar);
        }
    }

    public final void E1() {
        if (isFragmentFinishing()) {
            return;
        }
        i0();
        Nj.J0 j10 = this.f44398y;
        if (j10 != null) {
            j10.Q(new CancellationException("Refreshing Library content; cancel the previous wait task"));
        }
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        Nj.J0 j0C = C1699g.c(E.a.g(viewLifecycleOwner), null, null, new com.apple.android.music.library3.D(2, null), 3);
        j0C.G(new S.M0(this, 10));
        this.f44398y = j0C;
    }

    @Override // com.apple.android.music.library2.J
    public final void F() {
        InterfaceC1721r0 interfaceC1721r0 = this.f44388b;
        if (interfaceC1721r0 != null) {
            J3.I.a(interfaceC1721r0, "Showing MediaLibrary content now. No longer need to observe initial library state for progress bars.");
        }
        setToolbarCollapseViewVisible(false);
        removeErrorPage();
        if (this.f44397x == null) {
            showLoader(true);
            Nj.J0 j10 = this.f44397x;
            if (j10 != null) {
                j10.Q(new CancellationException("Reloading Library content; cancel the previous wait task"));
            }
            androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            Nj.J0 j0C = C1699g.c(E.a.g(viewLifecycleOwner), null, null, new C3717w(2, null), 3);
            j0C.G(new Ck.W(this, 2));
            this.f44397x = j0C;
            if (A.b.g()) {
                Qb.a.f15781a.getClass();
                if (Qb.a.h()) {
                    l(false);
                    C3688h c3688h = this.f44395j;
                    if (c3688h != null) {
                        try {
                            getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), c3688h);
                        } catch (IllegalArgumentException unused) {
                            getLibraryViewModel().getLibraryStateLiveResult().removeObserver(c3688h);
                            getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), c3688h);
                        }
                    }
                    androidx.lifecycle.K<Unit> k10 = this.f44396k;
                    if (k10 != null) {
                        try {
                            getLibraryViewModel().getShowLibraryBottomSheetEditMenuLiveResult().observe(getViewLifecycleOwner(), k10);
                        } catch (IllegalArgumentException unused2) {
                            getLibraryViewModel().getShowLibraryBottomSheetEditMenuLiveResult().removeObserver(k10);
                            getLibraryViewModel().getShowLibraryBottomSheetEditMenuLiveResult().observe(getViewLifecycleOwner(), k10);
                        }
                    }
                }
            }
        }
        invalidateOptionsMenu();
    }

    @Override // com.apple.android.music.library2.J
    /* JADX INFO: renamed from: H0, reason: from getter */
    public final InterfaceC1721r0 getF44119j() {
        return this.f44389c;
    }

    @Override // com.apple.android.music.library2.J
    /* JADX INFO: renamed from: I, reason: from getter */
    public final UpdateLibraryEvent getF44120k() {
        return this.f44390d;
    }

    @Override // com.apple.android.music.library2.J
    public final void K0(int i10, String str, boolean z10) {
        getLibraryViewModel().notifyLibraryLoaderDataChanged(new com.apple.android.music.library3.G(i10, str, true, z10));
    }

    @Override // com.apple.android.music.library2.J
    public final void P0(InterfaceC1721r0 interfaceC1721r0) {
        this.f44388b = interfaceC1721r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(978453513);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(getLibraryViewModel().isSubscriberEnabled(), interfaceC6988n);
        interfaceC6988n.P(1079458409);
        if (!((Boolean) interfaceC7000t0C.getValue()).booleanValue()) {
            C5525w c5525wM = Gj.f.m(interfaceC6988n);
            interfaceC6988n.P(1079463968);
            boolean zC = interfaceC6988n.C(this);
            Object objA = interfaceC6988n.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new C3063a(this, 2);
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            i1.a(c5525wM, (p308oi.a) objA, interfaceC6988n, 0);
            if (Rb.I.a(interfaceC6988n)) {
                p506z0.F.a(Rb.n.f17007b.b(c5525wM), C3674a.f44549a, interfaceC6988n, 56);
            }
            interfaceC6988n.J();
            interfaceC6988n.J();
            return;
        }
        interfaceC6988n.J();
        com.apple.android.music.library3.H h3 = (com.apple.android.music.library3.H) p333q3.b.c(getLibraryViewModel().getLibraryLoadingErrorState(), interfaceC6988n).getValue();
        interfaceC6988n.P(1079479585);
        if (h3 != null) {
            C3716v0.g(h3, interfaceC6988n, 0);
            interfaceC6988n.J();
            interfaceC6988n.J();
            return;
        }
        interfaceC6988n.J();
        InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(getLibraryViewModel().getLibraryLoaderState(), interfaceC6988n);
        interfaceC6988n.P(1079490166);
        com.apple.android.music.library3.G g10 = (com.apple.android.music.library3.G) interfaceC7000t0C2.getValue();
        if (g10 == null || !g10.f44336a) {
            interfaceC6988n.J();
            w1(interfaceC6988n, i10 & 14);
            interfaceC6988n.J();
        } else {
            com.apple.android.music.library3.G g11 = (com.apple.android.music.library3.G) interfaceC7000t0C2.getValue();
            kotlin.jvm.internal.l.d(g11);
            y1(g11, interfaceC6988n, (i10 << 3) & 112);
            interfaceC6988n.J();
            interfaceC6988n.J();
        }
    }

    @Override // com.apple.android.music.library2.J
    public final void Q(InterfaceC1721r0 interfaceC1721r0) {
        this.f44387a = interfaceC1721r0;
    }

    @Override // com.apple.android.music.library2.J
    public final void Q0() {
        this.f44391e = true;
    }

    @Override // com.apple.android.music.library2.J
    public final void R0(Nj.J0 j10) {
        this.f44383L = j10;
    }

    @Override // com.apple.android.music.library2.J
    public final void S(UpdateLibraryEvent updateLibraryEvent) {
        this.f44390d = updateLibraryEvent;
    }

    @Override // com.apple.android.music.library2.J
    public final boolean V() {
        return getLibraryViewModel().getHeadersLiveResult().hasActiveObservers();
    }

    @Override // com.apple.android.music.library2.J
    public final void W(InterfaceC1721r0 interfaceC1721r0) {
        this.f44389c = interfaceC1721r0;
    }

    @Override // com.apple.android.music.library2.J
    public String b0() {
        return "LibraryComposeContentFragment";
    }

    @Override // com.apple.android.music.library2.J
    public final Loader e0() {
        return null;
    }

    @Override // com.apple.android.music.library2.J
    public final void g0() {
        getLibraryViewModel().notifyLibraryLoaderDataChanged(new com.apple.android.music.library3.G(false, 14));
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
        return new n();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return "Library";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        Qb.a.f15781a.getClass();
        if (!Qb.a.j()) {
            return p042bi.H.r(new Pair("name", "upsell"));
        }
        if (((ActionBannerViewModel) this.f44393g.getValue()).getActionBannerLiveResult().getValue() != null) {
            return p042bi.H.r(new Pair("referralStatus", ((MLIViewModel) this.f44394h.getValue()).getProgressStatus().a()));
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return "LibraryMenuSelection";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Library";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.app_bar_main;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getRefUrl() {
        return ((MLIViewModel) this.f44394h.getValue()).getMetricsRefUrl();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0041  */
    @Override // com.apple.android.music.library2.J
    public final void k(String str, String str2, String str3, boolean z10) {
        boolean z11;
        String str4;
        String str5;
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.j()) {
                boolean zIsEmpty = getLibraryViewModel().getLibraryPins().getValue().isEmpty();
                List<MediaEntity> value = getLibraryViewModel().getRecentItemsLiveResult().getValue();
                boolean z12 = false;
                if (value != null) {
                    z11 = value.isEmpty() ^ true;
                }
                if ((!zIsEmpty || z11) && getLibraryViewModel().getLibraryRefreshingState().getValue().booleanValue()) {
                    getLibraryViewModel().updatePullToRefreshState(false);
                    return;
                }
                Context context = getContext();
                if (context == null) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    context = AppleMusicApplication.a.a();
                }
                if (str == null) {
                    str = u0();
                }
                String str6 = str;
                if (str2 == null) {
                    String string = context.getString(R.string.empty_library_empty_desc);
                    kotlin.jvm.internal.l.f(string, "getString(...)");
                    str4 = string;
                } else {
                    str4 = str2;
                }
                if (z10) {
                    if (str3 == null) {
                        str3 = context.getString(R.string.library_not_initialized_button);
                        kotlin.jvm.internal.l.f(str3, "getString(...)");
                    }
                    str5 = str3;
                } else {
                    str5 = null;
                }
                getLibraryViewModel().notifyLibraryLoaderDataChanged(new com.apple.android.music.library3.G(z12, 14));
                setDisplayOfflineBanner(false);
                if (getViewLifecycleOwner().getLifecycle().b().a(AbstractC2922u.b.STARTED)) {
                    getLibraryViewModel().notifyLibraryLoadingErrorChanged(new com.apple.android.music.library3.H(str6, str4, false, str5, new C1131j(this, 4)));
                    return;
                }
                androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C1699g.c(E.a.g(viewLifecycleOwner), null, null, new z(str6, str2, str5, str4, null), 3);
            }
        }
    }

    @Override // com.apple.android.music.library2.J
    /* JADX INFO: renamed from: m, reason: from getter */
    public final InterfaceC1721r0 getF44118h() {
        return this.f44388b;
    }

    @Override // com.apple.android.music.library2.J
    public final void n(UpdateLibraryEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        B(event);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        com.apple.android.music.viewmodel.d dVar = this.observeChangesFromActivity;
        if (dVar == null || dVar == null) {
            return;
        }
        dVar.observeEvent(63, new BasePropertiesChangeViewModelObserver<DownloadServiceProgressAvailableEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library3.LibraryComposeContentFragment.observeChangesForNavigationFragment.1
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(DownloadServiceProgressAvailableEvent event) {
                LibraryComposeContentFragment.this.onDownloadServiceProgressAvailableEvent(event);
            }
        });
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
        return o0(new C2141o(this, 6));
    }

    @Override // p398t8.c
    public final void onCollectionsDownloadedRefresh() {
        onSetOfflineAvailableSuccessMLEvent(new SetOfflineAvailableSuccessMLEvent(0, -1L, null));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LibraryViewModel libraryViewModel = getLibraryViewModel();
        androidx.lifecycle.d0 d0Var = this.f44392f;
        libraryViewModel.init((ActivityViewModel) d0Var.getValue(), (ActivityViewModel) d0Var.getValue());
        this.f44396k = new C3370d(this, 1);
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        setPlayActivityFeatureName("library");
        kotlin.jvm.internal.l.f(getParentFragmentManager(), "getParentFragmentManager(...)");
        this.f44384M = z1(false);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        this.f44386T = new h9.a(contextRequireContext, null, getPlaylistSession(), null);
        if (getLibraryViewModel().getTitlesLiveResult().getValue() == null) {
            LibraryViewModel libraryViewModel = getLibraryViewModel();
            LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(getLibraryViewModel().getCurrentLibraryState());
            kotlin.jvm.internal.l.f(stateGenerateState, "generateState(...)");
            libraryViewModel.notifyModeChanged(stateGenerateState);
        }
        this.f44395j = new C3688h(this, 0);
        this.f44396k = new C3294k(this, 1);
        C3696l c3696l = new C3696l(this, 0);
        this.l = c3696l;
        MutableLiveData mutableLiveData = StoreListener.f51179i;
        if (mutableLiveData != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), c3696l);
        }
        this.f44382H.b(new F7.r(this, 8));
        if (com.apple.android.medialibrary.library.a.d0() == null) {
            b1(new O4.A(this, 3));
            return viewOnCreateView;
        }
        if (F9.o.t()) {
            F();
        } else {
            Z0();
        }
        u();
        return viewOnCreateView;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        if (getLibraryViewModel().getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            LibraryViewModel.commitChangesToLibrarySections$default(getLibraryViewModel(), null, 1, null);
        }
        C3688h c3688h = this.f44395j;
        if (c3688h != null) {
            getLibraryViewModel().getLibraryStateLiveResult().removeObserver(c3688h);
            this.f44395j = null;
        }
        androidx.lifecycle.K<Unit> k10 = this.f44396k;
        if (k10 != null) {
            getLibraryViewModel().getShowLibraryBottomSheetEditMenuLiveResult().removeObserver(k10);
            this.f44396k = null;
        }
        C3696l c3696l = this.l;
        if (c3696l != null) {
            MutableLiveData mutableLiveData = StoreListener.f51179i;
            if (mutableLiveData != null) {
                mutableLiveData.removeObserver(c3696l);
            }
            this.l = null;
        }
        InterfaceC1721r0 interfaceC1721r0 = this.f44387a;
        if (interfaceC1721r0 != null) {
            J3.I.a(interfaceC1721r0, "fragment view destroyed");
        }
        this.f44387a = null;
        InterfaceC1721r0 interfaceC1721r1 = this.f44388b;
        if (interfaceC1721r1 != null) {
            J3.I.a(interfaceC1721r1, "fragment view destroyed");
        }
        this.f44388b = null;
        InterfaceC1721r0 interfaceC1721r2 = this.f44389c;
        if (interfaceC1721r2 != null) {
            J3.I.a(interfaceC1721r2, "fragment view destroyed");
        }
        this.f44389c = null;
        Nj.J0 j10 = this.f44383L;
        if (j10 != null) {
            j10.Q(new CancellationException("fragment view destroyed"));
        }
        this.f44383L = null;
        Nj.J0 j11 = this.f44385Q;
        if (j11 != null) {
            j11.Q(new CancellationException("fragment view destroyed"));
        }
        this.f44385Q = null;
        this.f44384M = null;
        this.f44386T = null;
        this.f44382H.a();
    }

    @Override // com.apple.android.music.common.fragment.C3464a, p398t8.c
    public final void onDownloadStateChanged(p398t8.b bVar, p398t8.d dVar) {
        List<LibrarySections> currentSectionHeaders;
        super.onDownloadStateChanged(bVar, dVar);
        if (bVar == null || bVar.f76163c == 0 || dVar != p398t8.d.COMPLETE) {
            return;
        }
        if ((getCurrentLibraryState() != LibraryState.NORMAL || (currentSectionHeaders = getLibraryViewModel().getCurrentSectionHeaders()) == null || currentSectionHeaders.contains(LibrarySections.DOWNLOADED)) ? false : true) {
            l(false);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean z10) {
        super.onFragmentChange(z10);
        if (z10) {
            reload();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (z10) {
            return;
        }
        kotlin.jvm.internal.l.f(getParentFragmentManager(), "getParentFragmentManager(...)");
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onNetworkConnectionStateChangeEvent() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new q(new p()));
        ((BaseViewModel) androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(BaseViewModel.class), new r(kVarA), new s(kVarA), new t(kVarA)).getValue()).updateNetworkConnectionStatus();
        getLibraryViewModel().getLibraryLoadingErrorState().getValue();
        com.apple.android.music.library3.H value = getLibraryViewModel().getLibraryLoadingErrorState().getValue();
        if (value == null || !value.f44343c) {
            refreshViews();
        } else {
            removeErrorPage();
            reload();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        return n0(item, new Sa.L(this, 5));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(Menu menu) {
        boolean z10;
        MediaLibrary mediaLibraryD0;
        kotlin.jvm.internal.l.g(menu, "menu");
        MenuItem menuItemFindItem = menu.findItem(R.id.new_playlist);
        Qb.a.f15781a.getClass();
        if (Qb.a.h() && (mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0()) != null) {
            z10 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady();
        }
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(z10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        boolean z10;
        List<LibrarySections> currentSectionHeaders;
        kotlin.jvm.internal.l.g(e10, "e");
        if (getCurrentLibraryState() == LibraryState.NORMAL && (currentSectionHeaders = getLibraryViewModel().getCurrentSectionHeaders()) != null) {
            z10 = currentSectionHeaders.contains(LibrarySections.DOWNLOADED);
        }
        if (z10) {
            l(false);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        List<LibrarySections> currentSectionHeaders;
        kotlin.jvm.internal.l.g(e10, "e");
        if ((getCurrentLibraryState() != LibraryState.NORMAL || (currentSectionHeaders = getLibraryViewModel().getCurrentSectionHeaders()) == null || currentSectionHeaders.contains(LibrarySections.DOWNLOADED)) ? false : true) {
            l(false);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        S(null);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        if (e10.c() && e10.a()) {
            reload();
        } else if (e10.d() || !e10.a()) {
            reload();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        ExtensionsKt.x(getMainViewModel().getLibraryTabName(), EnumC3570z.LIBRARY.p());
        if (getClass() == LibraryComposeContentFragment.class) {
            ActivityC2871t activityC2871tRequireActivity = requireActivity();
            kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
            new u(activityC2871tRequireActivity);
            p445vi.d dVarB = kotlin.jvm.internal.G.f62970a.b(ActivityViewModel.class);
            new v(activityC2871tRequireActivity);
            new w(activityC2871tRequireActivity);
            androidx.lifecycle.f0 viewModelStore = activityC2871tRequireActivity.getViewModelStore();
            androidx.lifecycle.e0.c factory = activityC2871tRequireActivity.getDefaultViewModelProviderFactory();
            p374s3.a defaultViewModelCreationExtras = activityC2871tRequireActivity.getDefaultViewModelCreationExtras();
            kotlin.jvm.internal.l.g(factory, "factory");
            p413u3.d dVar = new p413u3.d(viewModelStore, factory, defaultViewModelCreationExtras);
            String strH = dVarB.h();
            if (strH == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            ((ActivityViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarB)).notifyEvent(70, Boolean.FALSE);
        }
        reload();
        if (D1.v.e().a().isLoggedIn()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.h()) {
                onPageContentReady(this.pageUrl);
            }
        }
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new x(null), 3);
        androidx.lifecycle.C viewLifecycleOwner2 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        this.f44385Q = C1699g.c(E.a.g(viewLifecycleOwner2), null, null, new y(null), 3);
    }

    @Override // com.apple.android.music.library2.J
    /* JADX INFO: renamed from: p0, reason: from getter */
    public final InterfaceC1721r0 getF44117g() {
        return this.f44387a;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
        if (this.f44391e) {
            removeErrorPage();
            this.f44391e = false;
            p080dc.c.d("LF_NetworkEvent", "recoverLibraryFromStateError: ", true);
            B0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        boolean z10;
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.h()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        getLibraryViewModel().setSubscriberEnabled(z10);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return;
        }
        com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
        MediaLibrary.MediaLibraryState mediaLibraryState = aVar.f37779h;
        kotlin.jvm.internal.l.f(mediaLibraryState, "state(...)");
        boolean zI0 = I0(mediaLibraryState);
        Objects.toString(aVar.f37779h);
        if (z10 && !zI0 && F9.o.t()) {
            F();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        E1();
        getLibraryViewModel().forceNextLibraryRecentsRequery();
        l(false);
    }

    @Override // com.apple.android.music.common.fragment.C3464a, com.apple.android.music.library2.J
    public final void removeErrorPage() {
        getLibraryViewModel().notifyLibraryLoadingErrorChanged(null);
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final boolean shouldListenToDownloadState() {
        return true;
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showLoader(boolean z10) {
        if (z10) {
            List<MediaEntity> value = getLibraryViewModel().getRecentItemsLiveResult().getValue();
            if (value != null && (!value.isEmpty())) {
                return;
            }
        } else {
            Nj.J0 j10 = this.f44397x;
            if (j10 != null) {
                j10.Q(new CancellationException("Loader is explicitly dismissed; cancel the Library page content wait task."));
            }
        }
        super.showLoader(z10);
        getLibraryViewModel().notifyLibraryLoaderDataChanged(new com.apple.android.music.library3.G(z10, 14));
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showNetworkErrorPage() {
        removeErrorPage();
        int i10 = 16;
        if (!MediaPlaybackPreferences.getInstance().getUseCellularData(getContext())) {
            p144gc.d dVarD = p144gc.d.d();
            Context contextRequireContext = requireContext();
            dVarD.getClass();
            if (p144gc.d.e(contextRequireContext)) {
                getLibraryViewModel().notifyLibraryLoadingErrorChanged(new com.apple.android.music.library3.H(getString(R.string.celullar_data_turned_off_warning_title), getString(R.string.celullar_data_turned_off_warning_message), i10));
                return;
            }
        }
        getLibraryViewModel().notifyLibraryLoadingErrorChanged(new com.apple.android.music.library3.H(getString(R.string.connection_loss_title), getString(R.string.connection_loss_description), i10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v1(List<? extends LibrarySections> list, InterfaceC6988n interfaceC6988n, int i10) {
        InterfaceC7000t0 interfaceC7000t0;
        List<Ba.C.d> list2;
        C6994q c6994qI = interfaceC6988n.i(-1589554718);
        if ((((c6994qI.C(list) ? 4 : 2) | i10 | (c6994qI.C(this) ? 32 : 16)) & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            InterfaceC7000t0 interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(getLibraryViewModel().getLibraryStateLiveResult(), c6994qI);
            c6994qI.P(13754108);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA;
            Object objD = J3.C.d(13756828, c6994qI, false);
            if (objD == c0912a) {
                objD = C4.f.h(Boolean.FALSE);
                c6994qI.t(objD);
            }
            InterfaceC7000t0 interfaceC7000t2 = (InterfaceC7000t0) objD;
            c6994qI.Y(false);
            Unit unit = Unit.f62964a;
            c6994qI.P(13759792);
            boolean zC = c6994qI.C(this);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new C3665a(interfaceC7000t1, null);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            p506z0.V.g(unit, (p308oi.p) objA2, c6994qI);
            Boolean bool = (Boolean) interfaceC7000t1.getValue();
            bool.getClass();
            c6994qI.P(13770880);
            boolean zC2 = c6994qI.C(this);
            Object objA3 = c6994qI.A();
            if (zC2 || objA3 == c0912a) {
                objA3 = new C3666b(interfaceC7000t2, null);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            p506z0.V.g(bool, (p308oi.p) objA3, c6994qI);
            c6994qI.P(13786844);
            Object objA4 = c6994qI.A();
            if (objA4 == c0912a) {
                objA4 = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA4);
            }
            InterfaceC7000t0 interfaceC7000t3 = (InterfaceC7000t0) objA4;
            c6994qI.Y(false);
            c6994qI.P(-351148074);
            ComponentCallbacks2 componentCallbacks2 = (Activity) c6994qI.y(p110f.g.f57458a);
            if (!(componentCallbacks2 instanceof p089e.i)) {
                throw new ActivityNotFoundException(F9.j.c("Activity (", componentCallbacks2 != null ? C0984b.f(componentCallbacks2) : null, ") is not a ViewModelStoreOwner"));
            }
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) componentCallbacks2;
            androidx.lifecycle.b0 b0VarA = p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(NavTabsViewModel.class), g0Var, g0Var instanceof InterfaceC2919q ? ((InterfaceC2919q) g0Var).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            c6994qI.Y(false);
            p252m1.A topNavTabsCoordinates = ((NavTabsViewModel) b0VarA).getTopNavTabsCoordinates();
            LibraryState libraryState = (LibraryState) interfaceC7000t0G.getValue();
            int i11 = libraryState == null ? -1 : l.f44446a[libraryState.ordinal()];
            O0.i.a aVar = O0.i.a.f14365a;
            if (i11 == 1) {
                c6994qI.P(427797274);
                Qb.a.f15781a.getClass();
                boolean z10 = Qb.a.h() && ((Boolean) interfaceC7000t2.getValue()).booleanValue();
                c6994qI.P(13801186);
                if (!z10 || ((Boolean) interfaceC7000t3.getValue()).booleanValue()) {
                    interfaceC7000t0 = interfaceC7000t3;
                    list2 = null;
                } else {
                    Ba.C c10 = Ba.C.f988a;
                    S.T0 t0B = S.O0.b(0.0f, 0.0f, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35835u, 0.0f, 11);
                    O0.i iVarN = C2062f1.n(aVar, E1.M.f(c6994qI, R.dimen.profile_foryou));
                    c6994qI.P(13813675);
                    boolean zC3 = c6994qI.C(topNavTabsCoordinates);
                    Object objA5 = c6994qI.A();
                    if (zC3 || objA5 == c0912a) {
                        objA5 = new C2660t(topNavTabsCoordinates, 1, interfaceC7000t3);
                        c6994qI.t(objA5);
                    }
                    c6994qI.Y(false);
                    O0.i iVarA = C5460n0.a(iVarN, (p308oi.l) objA5);
                    String strS = O1.q.s(c6994qI, R.string.new_playlist_button);
                    p025b1.d dVarB = p411u1.f.b(R.drawable.toolbar_new_playlist, c6994qI, 54);
                    c6994qI.P(13848948);
                    boolean zC4 = c6994qI.C(this);
                    Object objA6 = c6994qI.A();
                    if (zC4 || objA6 == c0912a) {
                        objA6 = new C2735t(this, 2);
                        c6994qI.t(objA6);
                    }
                    c6994qI.Y(false);
                    interfaceC7000t0 = interfaceC7000t3;
                    list2 = null;
                    c10.f(iVarA, t0B, strS, dVarB, null, (p308oi.a) objA6, c6994qI, 1572864, 16);
                }
                Object objD2 = J3.C.d(13855149, c6994qI, false);
                if (objD2 == c0912a) {
                    objD2 = new Rb.j(6);
                    c6994qI.t(objD2);
                }
                c6994qI.Y(false);
                p020ai.t tVarB = p020ai.l.b((p308oi.a) objD2);
                c6994qI.P(13859992);
                if (z10 && ((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                    List list3 = (List) tVarB.getValue();
                    String strS2 = O1.q.s(c6994qI, R.string.new_playlist_button);
                    c6994qI.P(13871644);
                    boolean zC5 = c6994qI.C(this);
                    Object objA7 = c6994qI.A();
                    if (zC5 || objA7 == c0912a) {
                        objA7 = new N5.P(this, 5);
                        c6994qI.t(objA7);
                    }
                    c6994qI.Y(false);
                    list3.add(new Ba.C.d(strS2, R.drawable.toolbar_new_playlist, null, null, (p308oi.a) objA7, 12));
                }
                c6994qI.Y(false);
                c6994qI.P(13879648);
                if (((Boolean) interfaceC7000t2.getValue()).booleanValue()) {
                    InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(getLibraryViewModel().getLibraryPins(), c6994qI);
                    c6994qI.P(13883482);
                    if (!((List) interfaceC7000t0C.getValue()).isEmpty()) {
                        List list4 = (List) tVarB.getValue();
                        String strS3 = O1.q.s(c6994qI, R.string.library_edit_bottom_sheet_edit_pins_item);
                        c6994qI.P(13895432);
                        boolean zC6 = c6994qI.C(this);
                        Object objA8 = c6994qI.A();
                        if (zC6 || objA8 == c0912a) {
                            objA8 = new N5.Q(this, 3);
                            c6994qI.t(objA8);
                        }
                        c6994qI.Y(false);
                        list4.add(new Ba.C.d(strS3, R.drawable.actionsheet_pin, null, null, (p308oi.a) objA8, 12));
                    }
                    c6994qI.Y(false);
                    List list5 = (List) tVarB.getValue();
                    String strS4 = O1.q.s(c6994qI, R.string.library_edit_bottom_sheet_edit_categories);
                    c6994qI.P(13926237);
                    boolean zC7 = c6994qI.C(this);
                    Object objA9 = c6994qI.A();
                    if (zC7 || objA9 == c0912a) {
                        objA9 = new N5.S(this, 3);
                        c6994qI.t(objA9);
                    }
                    c6994qI.Y(false);
                    list5.add(new Ba.C.d(strS4, R.drawable.actionsheet_line4horizontal, null, null, (p308oi.a) objA9, 12));
                }
                c6994qI.Y(false);
                Ba.C.f988a.o(null, S.O0.b(((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35835u, 0.0f, 0.0f, 0.0f, 14), tVarB.isInitialized() ? (List) tVarB.getValue() : list2, c6994qI, 3072, 1);
                c6994qI.Y(false);
            } else if (i11 == 2) {
                c6994qI.P(432999942);
                Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
                Ba.C c11 = Ba.C.f988a;
                O0.i iVarN2 = C2062f1.n(aVar, E1.M.f(c6994qI, R.dimen.profile_foryou));
                String strS5 = O1.q.s(c6994qI, R.string.library_edit_done);
                p025b1.d dVarB2 = p411u1.f.b(R.drawable.ic_checkmark_circle_fill, c6994qI, 54);
                C2558y c2558y = new C2558y(C2558y.f23311i);
                c6994qI.P(13982247);
                boolean zC8 = c6994qI.C(this) | c6994qI.C(context);
                Object objA10 = c6994qI.A();
                if (zC8 || objA10 == c0912a) {
                    objA10 = new Ck.z0(this, 3, context);
                    c6994qI.t(objA10);
                }
                c6994qI.Y(false);
                c11.f(iVarN2, null, strS5, dVarB2, c2558y, (p308oi.a) objA10, c6994qI, 1597440, 2);
                c6994qI.Y(false);
            } else if (i11 != 3) {
                c6994qI.P(434274197);
                c6994qI.Y(false);
            } else {
                c6994qI.P(432330559);
                Ba.C c12 = Ba.C.f988a;
                O0.i iVarN3 = C2062f1.n(aVar, E1.M.f(c6994qI, R.dimen.profile_foryou));
                String strS6 = O1.q.s(c6994qI, R.string.library_edit_done);
                p025b1.d dVarB3 = p411u1.f.b(R.drawable.ic_checkmark_circle_fill, c6994qI, 54);
                C2558y c2558y2 = new C2558y(C2558y.f23311i);
                c6994qI.P(13959073);
                boolean zC9 = c6994qI.C(this) | c6994qI.C(list);
                Object objA11 = c6994qI.A();
                if (zC9 || objA11 == c0912a) {
                    objA11 = new p024b0.Q(this, 1, list);
                    c6994qI.t(objA11);
                }
                c6994qI.Y(false);
                c12.f(iVarN3, null, strS6, dVarB3, c2558y2, (p308oi.a) objA11, c6994qI, 1597440, 2);
                c6994qI.Y(false);
            }
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new S.r(this, list, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:97:0x0337  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void w1(InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        MediaLibrary.MediaLibraryState mediaLibraryState;
        boolean z10;
        boolean z11;
        boolean z12;
        C6994q c6994q;
        List list;
        MediaLibrary mediaLibraryD0;
        final LibraryComposeContentFragment libraryComposeContentFragment = this;
        int i12 = 0;
        int i13 = 3;
        C6994q c6994qI = interfaceC6988n.i(1697171481);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c6994qI.C(libraryComposeContentFragment) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            Bundle arguments = libraryComposeContentFragment.getArguments();
            c6994qI.P(-93143415);
            boolean zC = c6994qI.C(libraryComposeContentFragment);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new C3682e(libraryComposeContentFragment, i12);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            p506z0.V.c(arguments, (p308oi.l) objA, c6994qI);
            final InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(libraryComposeContentFragment.getLibraryViewModel().getLibraryPins(), c6994qI);
            final InterfaceC7000t0 interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(libraryComposeContentFragment.getLibraryViewModel().getRecentItemsLiveResult(), c6994qI);
            final InterfaceC7000t0 interfaceC7000t0G2 = com.apple.android.music.library3.librarypin.j.g(libraryComposeContentFragment.getLibraryViewModel().getHeadersLiveResult(), c6994qI);
            final InterfaceC7000t0 interfaceC7000t0G3 = com.apple.android.music.library3.librarypin.j.g(libraryComposeContentFragment.getLibraryViewModel().getBannerProgressLiveResult(), c6994qI);
            final InterfaceC7000t0 interfaceC7000t0G4 = com.apple.android.music.library3.librarypin.j.g(((ActionBannerViewModel) libraryComposeContentFragment.f44393g.getValue()).getActionBannerLiveResult(), c6994qI);
            final InterfaceC7000t0 interfaceC7000t0G5 = com.apple.android.music.library3.librarypin.j.g(libraryComposeContentFragment.getLibraryViewModel().getTitlesLiveResult(), c6994qI);
            final InterfaceC7000t0 interfaceC7000t0G6 = com.apple.android.music.library3.librarypin.j.g(libraryComposeContentFragment.getLibraryViewModel().getLibraryStateLiveResult(), c6994qI);
            c6994qI.P(-93063723);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = C4.f.f(new C2145t(interfaceC7000t0G6, i13));
                c6994qI.t(objA2);
            }
            final D1 d10 = (D1) objA2;
            Object objD = J3.C.d(-93041428, c6994qI, false);
            if (objD == c0912a) {
                p202ja.Y.f60604a.getClass();
                objD = p202ja.Y.j().c(p202ja.Y.f60610g, Boolean.FALSE);
                c6994qI.t(objD);
            }
            c6994qI.Y(false);
            InterfaceC7000t0 interfaceC7000t0B = p333q3.b.b((InterfaceC1832g) objD, Boolean.TRUE, c6994qI, 48);
            List list2 = (List) interfaceC7000t0G.getValue();
            if (list2 != null) {
                list2.size();
            }
            ((List) interfaceC7000t0C.getValue()).size();
            List list3 = (List) interfaceC7000t0G2.getValue();
            if (list3 != null) {
                list3.size();
            }
            InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(libraryComposeContentFragment.getLibraryViewModel().getLibraryRefreshingState(), c6994qI);
            ((Boolean) interfaceC7000t0C2.getValue()).getClass();
            c6994qI.P(-93000152);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new p506z0.A0(0);
                c6994qI.t(objA3);
            }
            final InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) objA3;
            c6994qI.Y(false);
            V.Z zA = V.c0.a(c6994qI);
            c6994qI.P(-92992008);
            boolean zO = c6994qI.O(interfaceC7000t0G2) | c6994qI.C(libraryComposeContentFragment);
            Object objA4 = c6994qI.A();
            if (zO || objA4 == c0912a) {
                objA4 = new C3673i(interfaceC7000t0G2, interfaceC6996r0, libraryComposeContentFragment, null);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            final Ck.c0 c0VarB = Ck.Y.b(zA, (p308oi.r) objA4, c6994qI);
            c6994qI.P(-92973532);
            boolean zO2 = c6994qI.O(interfaceC7000t0C) | c6994qI.C(libraryComposeContentFragment);
            Object objA5 = c6994qI.A();
            if (zO2 || objA5 == c0912a) {
                objA5 = new j(interfaceC7000t0C, interfaceC6996r0, libraryComposeContentFragment, null);
                c6994qI.t(objA5);
            }
            c6994qI.Y(false);
            final Ck.c0 c0VarB2 = Ck.Y.b(zA, (p308oi.r) objA5, c6994qI);
            c6994qI.P(-92955793);
            boolean zO3 = c6994qI.O(interfaceC7000t0C) | c6994qI.C(libraryComposeContentFragment);
            Object objA6 = c6994qI.A();
            if (zO3 || objA6 == c0912a) {
                objA6 = new L1.i(libraryComposeContentFragment, 2, interfaceC7000t0C);
                c6994qI.t(objA6);
            }
            final p308oi.a aVar = (p308oi.a) objA6;
            Object objD2 = J3.C.d(-92937264, c6994qI, false);
            if (objD2 == c0912a) {
                Boolean bool = (Boolean) interfaceC7000t0C2.getValue();
                bool.getClass();
                objD2 = C4.f.h(bool);
                c6994qI.t(objD2);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objD2;
            c6994qI.Y(false);
            Boolean bool2 = (Boolean) interfaceC7000t0C2.getValue();
            bool2.getClass();
            c6994qI.P(-92934402);
            boolean zO4 = c6994qI.O(interfaceC7000t0C2);
            Object objA7 = c6994qI.A();
            if (zO4 || objA7 == c0912a) {
                objA7 = new K.H(interfaceC7000t0C2, 5, interfaceC7000t0);
                c6994qI.t(objA7);
            }
            c6994qI.Y(false);
            p506z0.V.c(bool2, (p308oi.l) objA7, c6994qI);
            boolean zBooleanValue = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
            c6994qI.P(-92929138);
            boolean zC2 = c6994qI.C(libraryComposeContentFragment);
            Object objA8 = c6994qI.A();
            if (zC2 || objA8 == c0912a) {
                objA8 = new Ck.e0(libraryComposeContentFragment, 5);
                c6994qI.t(objA8);
            }
            c6994qI.Y(false);
            p410u0.m mVarI = Ei.k0.i(zBooleanValue, (p308oi.a) objA8, c6994qI);
            InterfaceC1832g interfaceC1832g = (InterfaceC1832g) c6994qI.y(Rb.n.f17017m);
            Unit unit = Unit.f62964a;
            c6994qI.P(-92920910);
            boolean zC3 = c6994qI.C(interfaceC1832g) | c6994qI.O(zA);
            Object objA9 = c6994qI.A();
            if (zC3 || objA9 == c0912a) {
                mediaLibraryState = null;
                objA9 = new C3667c(interfaceC1832g, zA, null);
                c6994qI.t(objA9);
            } else {
                mediaLibraryState = null;
            }
            c6994qI.Y(false);
            p506z0.V.g(unit, (p308oi.p) objA9, c6994qI);
            ((List) interfaceC7000t0C.getValue()).isEmpty();
            Objects.toString((LibraryState) interfaceC7000t0G6.getValue());
            ((Boolean) interfaceC7000t0B.getValue()).getClass();
            if (D1.v.e().a().isLoggedIn()) {
                Qb.a.f15781a.getClass();
                Qb.a.j();
            }
            List list4 = (List) interfaceC7000t0G.getValue();
            if (list4 != null) {
                list4.isEmpty();
            }
            MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD1 != null) {
                ((com.apple.android.medialibrary.library.a) mediaLibraryD1).isReady();
            }
            if (((List) interfaceC7000t0C.getValue()).isEmpty() && ((LibraryState) interfaceC7000t0G6.getValue()) == LibraryState.NORMAL && !((Boolean) interfaceC7000t0B.getValue()).booleanValue() && A.b.g()) {
                Qb.a.f15781a.getClass();
                if (Qb.a.j() && (list = (List) interfaceC7000t0G.getValue()) != null && (!list.isEmpty()) && (mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0()) != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            C3643a c3643a = (C3643a) interfaceC7000t0G3.getValue();
            MediaLibrary mediaLibraryD2 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD2 != null) {
                mediaLibraryState = ((com.apple.android.medialibrary.library.a) mediaLibraryD2).f37779h;
            }
            Objects.toString(c3643a);
            Objects.toString(mediaLibraryState);
            final C5525w c5525wM = Gj.f.m(c6994qI);
            boolean z13 = !((Boolean) interfaceC7000t0C2.getValue()).booleanValue() && ((LibraryState) interfaceC7000t0G6.getValue()) == LibraryState.NORMAL;
            final boolean zA2 = Rb.I.a(c6994qI);
            c6994qI.P(-1529486548);
            E1 e10 = Rb.n.f17008c;
            final int i14 = (int) ((p036bc.l) c6994qI.y(e10)).f35816a.invoke(W8.c.f24807b, c6994qI, Integer.valueOf((int) r5)).f24803c;
            c6994qI.Y(false);
            c6994qI.P(-494547876);
            final int i15 = (int) ((p036bc.l) c6994qI.y(e10)).f35816a.invoke(W8.c.lsm6, c6994qI, Integer.valueOf((int) r5)).f24803c;
            c6994qI.Y(false);
            boolean z14 = libraryComposeContentFragment.isDownloadedMusicMode() && (libraryComposeContentFragment instanceof LibraryDownloadsComposeContentFragment);
            O0.i.a aVar2 = O0.i.a.f14365a;
            O0.i iVarG = C4625j2.g(mVarI, z13);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarG, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            final boolean z15 = z10;
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            C2298v.f20504a.getClass();
            S.T0 t0E = C2298v.e(zA2, 0.0f, c6994qI, BR.showDescription, 2);
            InterfaceC2511b.a aVar4 = new InterfaceC2511b.a(12);
            C2057e.k kVar = C2057e.f18731a;
            C2057e.j jVarG = C2057e.g(((p036bc.l) c6994qI.y(e10)).f35818c);
            O0.i iVarK = Gj.f.k(S.O0.h(aVar2, ((p036bc.l) c6994qI.y(e10)).f35817b, 0.0f, 2), c5525wM, 0.0f, 6);
            c6994qI.P(911493628);
            boolean zO5 = c6994qI.O(interfaceC7000t0G6) | c6994qI.c(zA2) | c6994qI.C(libraryComposeContentFragment) | c6994qI.O(interfaceC7000t0G2) | c6994qI.O(c5525wM) | c6994qI.c(z14) | c6994qI.O(interfaceC7000t0G3) | c6994qI.O(interfaceC7000t0G5) | c6994qI.O(interfaceC7000t0G4) | c6994qI.c(z15) | c6994qI.O(interfaceC7000t0C) | c6994qI.e(i15) | c6994qI.O(c0VarB2) | c6994qI.O(aVar) | c6994qI.O(c0VarB) | c6994qI.O(interfaceC7000t0G) | c6994qI.e(i14);
            Object objA10 = c6994qI.A();
            if (zO5 || objA10 == c0912a) {
                final boolean z16 = z14;
                objA10 = new p308oi.l() { // from class: com.apple.android.music.library3.f
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        LibraryComposeContentFragment libraryComposeContentFragment2;
                        int i16;
                        int i17 = 2;
                        V.M LazyVerticalGrid = (V.M) obj;
                        int i18 = LibraryComposeContentFragment.f44381U;
                        kotlin.jvm.internal.l.g(LazyVerticalGrid, "$this$LazyVerticalGrid");
                        InterfaceC6996r0 interfaceC6996r1 = interfaceC6996r0;
                        interfaceC6996r1.f(0);
                        InterfaceC7000t0 interfaceC7000t1 = interfaceC7000t0G6;
                        LibraryState libraryState = (LibraryState) interfaceC7000t1.getValue();
                        LibraryState libraryState2 = LibraryState.DOWNLOADED_MUSIC;
                        InterfaceC7000t0 interfaceC7000t2 = interfaceC7000t0G2;
                        boolean z17 = zA2;
                        LibraryComposeContentFragment libraryComposeContentFragment3 = libraryComposeContentFragment;
                        if (libraryState != libraryState2 && !z17) {
                            interfaceC6996r1.f(interfaceC6996r1.p() + 1);
                            V.M.c(LazyVerticalGrid, "library_title_key", new Fj.o(6), new H0.h(-1817780112, libraryComposeContentFragment3.new C3668d(c5525wM, interfaceC7000t2), true), 4);
                        } else if (z16 && !z17) {
                            interfaceC6996r1.f(interfaceC6996r1.p() + 1);
                            V.M.c(LazyVerticalGrid, "library_title_key", new Sa.C(i17), C3674a.f44550b, 4);
                        }
                        InterfaceC7000t0 interfaceC7000t3 = interfaceC7000t0G3;
                        C3643a c3643a2 = (C3643a) interfaceC7000t3.getValue();
                        C1124c c1124c = new C1124c(libraryComposeContentFragment3, 4);
                        I.A0 a10 = new I.A0(libraryComposeContentFragment3, 9);
                        Method enclosingMethod = Q0.class.getEnclosingMethod();
                        if (enclosingMethod != null) {
                            enclosingMethod.getName();
                        }
                        if (c3643a2 != null) {
                            interfaceC6996r1.f(interfaceC6996r1.p() + 1);
                            V.M.c(LazyVerticalGrid, "library_import_banner_progress_key", new Q9.k(5), new H0.h(-795177701, new P0(c1124c, a10, c3643a2), true), 4);
                        }
                        C3643a c3643a3 = (C3643a) interfaceC7000t3.getValue();
                        com.apple.android.music.library2.I i19 = (com.apple.android.music.library2.I) interfaceC7000t0G5.getValue();
                        InterfaceC7000t0 interfaceC7000t4 = interfaceC7000t0G4;
                        Q7.e eVar = (Q7.e) interfaceC7000t4.getValue();
                        C2449x c2449x = new C2449x(libraryComposeContentFragment3, 1, interfaceC7000t4);
                        com.apple.android.music.collection.mediaapi.fragment.U0 u9 = new com.apple.android.music.collection.mediaapi.fragment.U0(libraryComposeContentFragment3, 2, interfaceC7000t4);
                        C2680g c2680g = new C2680g(libraryComposeContentFragment3, 2, interfaceC7000t4);
                        libraryComposeContentFragment3.getClass();
                        if (c3643a3 == null && ((i19 == null || !i19.f44062b) && libraryComposeContentFragment3.C1(eVar))) {
                            V.M.c(LazyVerticalGrid, "library_banner_action_banner_key", new C2074k(3), new H0.h(552551196, new O0(eVar, c2449x, u9, c2680g), true), 4);
                            interfaceC6996r1.f(interfaceC6996r1.p() + 1);
                        }
                        interfaceC6996r1.f(interfaceC6996r1.p() + 1);
                        V.M.c(LazyVerticalGrid, "library_tooltip", new U5.D(i17), new H0.h(-899970453, new LibraryComposeContentFragment.C3669e(libraryComposeContentFragment3, interfaceC7000t1, z15), true), 4);
                        LibraryState libraryState3 = (LibraryState) interfaceC7000t1.getValue();
                        LibraryState libraryState4 = LibraryState.LIBRARY_EDIT_CATEGORIES;
                        InterfaceC7000t0 interfaceC7000t5 = interfaceC7000t0C;
                        if (libraryState3 != libraryState4 && !((List) interfaceC7000t5.getValue()).isEmpty()) {
                            interfaceC6996r1.f(interfaceC6996r1.p() + 1);
                        }
                        List list5 = (List) interfaceC7000t5.getValue();
                        LibraryState libraryState5 = (LibraryState) interfaceC7000t1.getValue();
                        if (libraryState5 == null) {
                            libraryState5 = LibraryState.NORMAL;
                        }
                        boolean zBooleanValue2 = ((Boolean) d10.getValue()).booleanValue();
                        F5 f10 = new F5(libraryComposeContentFragment3, 8);
                        if (libraryState5 == libraryState4 || list5.isEmpty()) {
                            libraryComposeContentFragment2 = libraryComposeContentFragment3;
                            i16 = -1942245546;
                        } else {
                            V.M.c(LazyVerticalGrid, null, new Cc.a(7), C3674a.f44551c, 5);
                            C1732x c1732x = new C1732x(2);
                            C3692j c3692j = new C3692j(i15);
                            int size = list5.size();
                            C3702o c3702o = new C3702o(c1732x, list5);
                            C3704p c3704p = new C3704p(c3692j, list5);
                            C3706q c3706q = new C3706q(list5, 0);
                            r rVar = new r(list5, c0VarB2, libraryComposeContentFragment3, f10, aVar, zBooleanValue2, list5);
                            libraryComposeContentFragment2 = libraryComposeContentFragment3;
                            i16 = -1942245546;
                            LazyVerticalGrid.h(size, c3702o, c3704p, c3706q, new H0.h(-1942245546, rVar, true));
                            if (!list5.isEmpty()) {
                                V.M.c(LazyVerticalGrid, null, new C1813x(6), C3674a.f44552d, 5);
                            }
                        }
                        List list6 = (List) interfaceC7000t2.getValue();
                        if (list6 != null) {
                            list6.size();
                        }
                        List list7 = (List) interfaceC7000t2.getValue();
                        List list8 = p042bi.x.f36258a;
                        if (list7 == null) {
                            list7 = list8;
                        }
                        LibraryState libraryState6 = (LibraryState) interfaceC7000t1.getValue();
                        C3282g c3282g = new C3282g(libraryComposeContentFragment2, 1);
                        Ck.c0 reorderableLazyGridState = c0VarB;
                        kotlin.jvm.internal.l.g(reorderableLazyGridState, "reorderableLazyGridState");
                        Method enclosingMethod2 = X0.class.getEnclosingMethod();
                        if (enclosingMethod2 != null) {
                            enclosingMethod2.getName();
                        }
                        list7.size();
                        LazyVerticalGrid.h(list7.size(), new R0(new X2.y(1), list7), new S0(new V(0), 0, list7), new T0(list7, 0), new H0.h(i16, new U0(list7, reorderableLazyGridState, libraryState6, c3282g), true));
                        List list9 = (List) interfaceC7000t0G.getValue();
                        if (list9 != null) {
                            list8 = list9;
                        }
                        String strB1 = libraryComposeContentFragment2.B1();
                        LibraryState libraryState7 = (LibraryState) interfaceC7000t1.getValue();
                        LibraryViewModel libraryViewModel = libraryComposeContentFragment2.getLibraryViewModel();
                        C3690i c3690i = new C3690i(libraryComposeContentFragment2, interfaceC7000t1);
                        C2250o c2250o = new C2250o(libraryComposeContentFragment2);
                        kotlin.jvm.internal.l.g(libraryViewModel, "libraryViewModel");
                        if (libraryState7 != libraryState4) {
                            V.M.c(LazyVerticalGrid, "library_section_bottom_margin_key", new C2150y(1), C3676b.f44565a, 4);
                            if (!list8.isEmpty()) {
                                V.M.c(LazyVerticalGrid, "recently_added_title_key", new Pb.c(2), new H0.h(-323354077, new b1(strB1), true), 4);
                                LazyVerticalGrid.h(list8.size(), new Y0(new T(0), list8), new Z0(new U(i14), list8), new Hi.L(list8, 3), new H0.h(i16, new a1(list8, libraryViewModel, c3690i, c2250o), true));
                            }
                        }
                        return Unit.f62964a;
                    }
                };
                z11 = zA2;
                z12 = z16;
                c6994q = c6994qI;
                c6994q.t(objA10);
            } else {
                c6994q = c6994qI;
                z12 = z14;
                z11 = zA2;
            }
            c6994q.Y(false);
            C2517h.a(aVar4, iVarK, zA, t0E, null, jVarG, null, false, null, (p308oi.l) objA10, c6994q, 0, 944);
            p506z0.P0 p0B = Rb.n.f17007b.b(c5525wM);
            C3670f c3670f = new C3670f(z12, z11, zA, this, interfaceC7000t0G2);
            libraryComposeContentFragment = this;
            p506z0.F.a(p0B, H0.i.c(-755712161, true, c3670f, c6994q), c6994q, 56);
            O0.i iVarA = c2086q.a(aVar2, O0.c.a.f14340b);
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            p410u0.h.b(((Boolean) interfaceC7000t0.getValue()).booleanValue(), mVarI, y1.c(iVarA, new C2104z0(w1.a.c(c6994q).l, 16)), 0L, 0L, c6994q, 64);
            c6994q.Y(true);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.library3.g
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i16 = LibraryComposeContentFragment.f44381U;
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    this.f44624a.w1((InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final void x1(final String str, final List<? extends LibrarySections> list, final C5525w c5525w, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(402930778);
        int i11 = i10 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.C(list) ? 32 : 16) | (c6994qI.O(c5525w) ? 256 : 128) | (c6994qI.C(this) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(aVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            E1.M.c(C2062f1.f(aVar, E1.M.f(c6994qI, R.dimen.top_level_page_title_top_margin)), c6994qI);
            C2047a1 c2047a1A = S.Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(aVar, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            p507z1.X xD = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35699b.d(c6994qI);
            long j10 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z;
            O0.i iVarB = ExtensionsKt.b(aVar, "library_header", c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            S5.b(str, iVarB.d1(new C2100x0(1.0f, true)), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, i11 & 14, 0, 131064);
            c6994q = c6994qI;
            p506z0.F.a(Rb.n.f17007b.b(c5525w), H0.i.c(-1238371584, true, new k(list), c6994q), c6994q, 56);
            c6994q.Y(true);
            E1.M.c(C2062f1.f(aVar, E1.M.f(c6994q, R.dimen.top_level_page_title_bottom_margin)), c6994q);
            c6994q.Y(true);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(str, list, c5525w, i10) { // from class: com.apple.android.music.library3.k

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f44648b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ List f44649c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ C5525w f44650d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    ((Integer) obj2).getClass();
                    int i12 = LibraryComposeContentFragment.f44381U;
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    this.f44647a.x1(this.f44648b, this.f44649c, this.f44650d, interfaceC6988n2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    @Override // com.apple.android.music.library2.J
    public final InterfaceC1721r0 y() {
        return this.f44383L;
    }

    public final void y1(final com.apple.android.music.library3.G g10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        boolean z10;
        C6994q c6994qI = interfaceC6988n.i(787050451);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(g10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarD = C2062f1.d(aVar, 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18735e, O0.c.a.f14351n, c6994qI, 54);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            if (g10.f44337b) {
                c6994qI.P(-1046802710);
                C6522w3.d(Kf.f.f(C2062f1.e(S.O0.g(aVar, 80, E1.M.f(c6994qI, R.dimen.smaller_margin_8)), 1.0f), ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35680e), p411u1.a.a(c6994qI, R.color.label_color), p411u1.a.a(c6994qI, R.color.primary_fill_color), 0, 0, c6994qI, 24576, 8);
                c6994qI = c6994qI;
                c6994qI.Y(false);
                z10 = false;
            } else {
                c6994qI.P(-1046196412);
                O0.i iVarF = Kf.f.f(C2062f1.e(S.O0.g(aVar, 80, E1.M.f(c6994qI, R.dimen.smaller_margin_8)), 1.0f), ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35680e);
                long jA = p411u1.a.a(c6994qI, R.color.label_color);
                long jA2 = p411u1.a.a(c6994qI, R.color.primary_fill_color);
                float f10 = 0;
                c6994qI.P(1490287353);
                boolean z11 = (i11 & 14) == 4;
                Object objA = c6994qI.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (z11 || objA == c0912a) {
                    objA = new C2142p(g10, 3);
                    c6994qI.t(objA);
                }
                p308oi.a aVar3 = (p308oi.a) objA;
                Object objD = J3.C.d(1490293890, c6994qI, false);
                if (objD == c0912a) {
                    objD = new A2(4);
                    c6994qI.t(objD);
                }
                p308oi.l lVar = (p308oi.l) objD;
                c6994qI.Y(false);
                z10 = false;
                C6522w3.c(aVar3, iVarF, jA, jA2, 0, f10, lVar, c6994qI, 1769472);
                c6994qI.Y(false);
            }
            E1.M.c(C2062f1.f(aVar, E1.M.f(c6994qI, R.dimen.default_padding)), c6994qI);
            c6994qI.P(1490299836);
            String str = g10.f44338c;
            if (str != null) {
                C6994q c6994q = c6994qI;
                S5.b(str, null, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35691D.d(c6994qI), c6994q, 0, 0, 130042);
                c6994qI = c6994q;
            }
            c6994qI.Y(z10);
            c6994qI.Y(true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.library3.d
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i12 = LibraryComposeContentFragment.f44381U;
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    this.f44581a.y1(g10, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public C3492t0 z1(boolean z10) {
        return new m(z10, requireContext(), getViewLifecycleOwner(), getLibraryViewModel());
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3671g implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3672h implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }
}
