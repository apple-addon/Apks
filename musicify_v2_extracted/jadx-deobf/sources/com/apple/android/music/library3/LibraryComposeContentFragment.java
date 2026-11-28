package com.apple.android.music.library3;

import ai.C8531h;
import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.C8543t;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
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
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9177k0;
import androidx.lifecycle.C9191y;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10056H;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10938U0;
import com.apple.android.music.collection.mediaapi.fragment.C10979g;
import com.apple.android.music.collection.mediaapi.fragment.C10995k;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.commerce.fragments.C11382d;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.common.C11422B;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.common.NavTabsViewModel;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library2.C12783I;
import com.apple.android.music.library2.C12851a;
import com.apple.android.music.library2.C12863m;
import com.apple.android.music.library2.InterfaceC12784J;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.LibraryComposeContentFragment.C12913d;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.EnumC15620g;
import com.apple.android.music.viewmodel.InterfaceC15617d;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C17183j2;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p000A.C0001b;
import p032Ba.C0280C;
import p032Ba.C0292O;
import p047C3.C0514b;
import p048C4.C0558f;
import p056Cc.C0620a;
import p064Ck.C0674W;
import p064Ck.C0676Y;
import p064Ck.C0683c0;
import p064Ck.C0687e0;
import p064Ck.C0729z0;
import p067D1.C0767v;
import p087E.C0911a;
import p089E1.C0953M;
import p106Ei.C1151k0;
import p116F7.C1320c;
import p116F7.C1327j;
import p116F7.C1335r;
import p118F9.C1364j;
import p118F9.C1369o;
import p128Fj.C1466o;
import p149Gj.C1715f;
import p151H0.C1852h;
import p151H0.C1853i;
import p168Hi.C1988L;
import p170I.C2042A0;
import p178I7.C2315b;
import p195J3.C2448C;
import p195J3.C2460I;
import p195J3.C2533x;
import p212K.C2955H;
import p212K.EnumC2970O0;
import p214K1.C3076h;
import p228Kf.C3300f;
import p234L0.C3428u;
import p235L1.C3439i;
import p279N5.C3861P;
import p279N5.C3862Q;
import p279N5.C3863S;
import p292Nj.C4059J0;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4135x;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p298O4.C4344A;
import p298O4.C4391x;
import p313Oj.AbstractC4538e;
import p324P9.C4593e;
import p324P9.C4594f;
import p326Pb.C4601c;
import p343Q7.C4746e;
import p345Q9.C4767k;
import p347Qb.C4777a;
import p355Qj.C4873k0;
import p355Qj.C4877m0;
import p355Qj.C4894v;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p368Rb.C5054I;
import p368Rb.C5064j;
import p368Rb.C5068n;
import p377S.C5546M0;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5602k;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5623r;
import p377S.C5640w1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5646y1;
import p377S.C5647z;
import p377S.C5648z0;
import p388Sa.C5766C;
import p388Sa.C5775L;
import p388Sa.C5810o;
import p388Sa.C5811p;
import p388Sa.C5815t;
import p388Sa.C5820y;
import p389Sb.C5825A2;
import p389Sb.C5863F5;
import p389Sb.C6108o;
import p389Sb.C6146t2;
import p389Sb.C6157v;
import p397T.C6218a;
import p424U5.C6620D;
import p424U5.C6663x;
import p436Uj.C6890q;
import p437V.C6919U;
import p437V.C6924Z;
import p437V.C6930c0;
import p437V.C6936h;
import p437V.InterfaceC6912M;
import p437V.InterfaceC6927b;
import p437V.InterfaceC6942n;
import p437V.InterfaceC6950v;
import p438V0.C7017y;
import p457W.C7352t;
import p466W8.EnumC7426c;
import p466W8.EnumC7427d;
import p477X.C7544g;
import p480X2.C7622y;
import p485X8.C7744t;
import p496Xj.C7858c;
import p508Yb.AbstractC7975i;
import p529Zb.InterfaceC8260g;
import p558b0.C9629Q;
import p559b1.C9743d;
import p565b7.C9820a;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p568bc.C9927l;
import p603dc.C18088c;
import p609e.ActivityC18198i;
import p628f.C18348g;
import p658gc.C18715d;
import p670h9.C18886a;
import p712ja.C19412Y;
import p757m1.C20534n0;
import p757m1.InterfaceC20458A;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p876t3.C23265b;
import p881t8.C23301b;
import p881t8.EnumC23303d;
import p887u0.C23389h;
import p887u0.C23394m;
import p888u1.C23396a;
import p888u1.C23401f;
import p890u3.C23411d;
import p920w0.C23995S5;
import p920w0.C24218w3;
import p984z0.C25506A0;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25545P0;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006+²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\f\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0015\u001a\u0004\u0018\u00010\u00148\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0017\u001a\u0004\u0018\u00010\u00168\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0019\u001a\u0004\u0018\u00010\u00188\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\nX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\u001d\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010 \u001a\u00020\u001f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010!\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\nX\u008a\u0084\u0002²\u0006\u000e\u0010#\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010$\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010%\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00118\nX\u008a\u0084\u0002²\u0006\u0012\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010*\u001a\u00020)8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/library3/LibraryComposeContentFragment;", "LYb/i;", "Lcom/apple/android/music/library2/J;", "<init>", "()V", "Lcom/apple/android/music/common/ActivityViewModel;", "activityViewModel", "", "isSubscriberEnabled", "Lcom/apple/android/music/library3/H;", "libraryLoadingError", "Lcom/apple/android/music/library3/G;", "showLibraryLoader", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "pinItems", "recentItemsList", "", "Lcom/apple/android/music/library/model/LibrarySections;", "headerSectionsList", "Lcom/apple/android/music/library2/a;", "bannerProgress", "LQ7/e;", "actionBanner", "Lcom/apple/android/music/library2/I;", "titles", "Lcom/apple/android/music/library/model/LibraryState;", "libraryState", "isEditPinsMode", "isLibraryPinsTooltipAlreadyDismissed", "isRefreshing", "", "pinItemMovePositionOffset", "isRefreshingWorkaround", "showBottomMenu", "isLibraryCreated", "isLibraryReady", "isOverlapWithNavTabs", "LBa/C$d;", "builder", "libraryPins", "Lcom/apple/android/music/common/BaseViewModel;", "baseViewModel", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class LibraryComposeContentFragment extends AbstractC7975i implements InterfaceC12784J {

    /* JADX INFO: renamed from: U */
    public static final /* synthetic */ int f45610U = 0;

    /* JADX INFO: renamed from: H */
    public final C11422B f45611H;

    /* JADX INFO: renamed from: L */
    public C4059J0 f45612L;

    /* JADX INFO: renamed from: M */
    public C11950t0 f45613M;

    /* JADX INFO: renamed from: Q */
    public C4059J0 f45614Q;

    /* JADX INFO: renamed from: T */
    public C18886a f45615T;

    /* JADX INFO: renamed from: a */
    public InterfaceC4124r0 f45616a;

    /* JADX INFO: renamed from: b */
    public InterfaceC4124r0 f45617b;

    /* JADX INFO: renamed from: c */
    public InterfaceC4124r0 f45618c;

    /* JADX INFO: renamed from: d */
    public UpdateLibraryEvent f45619d;

    /* JADX INFO: renamed from: e */
    public boolean f45620e;

    /* JADX INFO: renamed from: f */
    public final C9163d0 f45621f;

    /* JADX INFO: renamed from: g */
    public final C9163d0 f45622g;

    /* JADX INFO: renamed from: h */
    public final C9163d0 f45623h;

    /* JADX INFO: renamed from: j */
    public C12986h f45624j;

    /* JADX INFO: renamed from: k */
    public InterfaceC9141K<Unit> f45625k;

    /* JADX INFO: renamed from: l */
    public C12996l f45626l;

    /* JADX INFO: renamed from: x */
    public C4059J0 f45627x;

    /* JADX INFO: renamed from: y */
    public C4059J0 f45628y;

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$A */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12901A extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C12901A() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return LibraryComposeContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$B */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12902B extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C12902B() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return LibraryComposeContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$C */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12903C extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C12903C() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = LibraryComposeContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$D */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12904D extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C12904D() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return LibraryComposeContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$E */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12905E extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C12905E() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return LibraryComposeContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$F */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12906F extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C12906F() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = LibraryComposeContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$G */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12907G extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C12907G() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return LibraryComposeContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$H */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12908H extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C12908H() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return LibraryComposeContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$I */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12909I extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C12909I() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = LibraryComposeContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library3.LibraryComposeContentFragment$AppBarButtons$1$1", m24904f = "LibraryComposeContentFragment.kt", m24905l = {1306}, m24906m = "invokeSuspend")
    public static final class C12910a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f45638a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f45640c;

        /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$a$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.library3.LibraryComposeContentFragment$AppBarButtons$1$1$1", m24904f = "LibraryComposeContentFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Throwable f45641a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC25623t0<Boolean> f45642b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC25623t0<Boolean> interfaceC25623t0, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f45642b = interfaceC25623t0;
            }

            @Override // p803oi.InterfaceC21238q
            public final Object invoke(InterfaceC4866h<? super Boolean> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
                a aVar = new a(this.f45642b, continuation);
                aVar.f45641a = th2;
                return aVar.invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                if (this.f45641a == null) {
                    boolean z10 = C10503a.m15114d0() != null;
                    int i10 = LibraryComposeContentFragment.f45610U;
                    this.f45642b.setValue(Boolean.valueOf(z10));
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12910a(InterfaceC25623t0<Boolean> interfaceC25623t0, Continuation<? super C12910a> continuation) {
            super(2, continuation);
            this.f45640c = interfaceC25623t0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryComposeContentFragment.this.new C12910a(this.f45640c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12910a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f45638a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4894v c4894v = new C4894v(LibraryComposeContentFragment.this.getLibraryViewModel().getMediaLibraryCreationFlow(), new a(this.f45640c, null));
                this.f45638a = 1;
                if (C12947Q0.m16680j(c4894v, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library3.LibraryComposeContentFragment$AppBarButtons$2$1", m24904f = "LibraryComposeContentFragment.kt", m24905l = {1318}, m24906m = "invokeSuspend")
    public static final class C12911b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f45643a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f45645c;

        /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.library3.LibraryComposeContentFragment$AppBarButtons$2$1$1", m24904f = "LibraryComposeContentFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super MediaLibrary.MediaLibraryState>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Throwable f45646a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ LibraryComposeContentFragment f45647b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC25623t0<Boolean> f45648c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LibraryComposeContentFragment libraryComposeContentFragment, InterfaceC25623t0<Boolean> interfaceC25623t0, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f45647b = libraryComposeContentFragment;
                this.f45648c = interfaceC25623t0;
            }

            @Override // p803oi.InterfaceC21238q
            public final Object invoke(InterfaceC4866h<? super MediaLibrary.MediaLibraryState> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
                a aVar = new a(this.f45647b, this.f45648c, continuation);
                aVar.f45646a = th2;
                return aVar.invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                Throwable th2 = this.f45646a;
                if (th2 == null) {
                    MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                    boolean z10 = false;
                    if (mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).isReady()) {
                        z10 = true;
                    }
                    int i10 = LibraryComposeContentFragment.f45610U;
                    this.f45648c.setValue(Boolean.valueOf(z10));
                } else {
                    C4060K.m6151c(Log.w(this.f45647b.mo16572b0(), "AppBarButtons(): canceled before MediaLibrary was successfully initialized!", th2));
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12911b(InterfaceC25623t0<Boolean> interfaceC25623t0, Continuation<? super C12911b> continuation) {
            super(2, continuation);
            this.f45645c = interfaceC25623t0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryComposeContentFragment.this.new C12911b(this.f45645c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12911b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f45643a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                LibraryComposeContentFragment libraryComposeContentFragment = LibraryComposeContentFragment.this;
                C4894v c4894v = new C4894v(libraryComposeContentFragment.getLibraryViewModel().getMediaLibraryInitializedFlow(), new a(libraryComposeContentFragment, this.f45645c, null));
                this.f45643a = 1;
                if (C12947Q0.m16680j(c4894v, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library3.LibraryComposeContentFragment$LibraryContent$3$1", m24904f = "LibraryComposeContentFragment.kt", m24905l = {828}, m24906m = "invokeSuspend")
    public static final class C12912c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f45649a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4864g<Unit> f45650b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C6924Z f45651c;

        /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C6924Z f45652a;

            public a(C6924Z c6924z) {
                this.f45652a = c6924z;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C3428u c3428u = C6924Z.f23375w;
                C6924Z c6924z = this.f45652a;
                Object objMo4863a = c6924z.mo4863a(EnumC2970O0.Default, new C6919U(c6924z, null), continuation);
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                if (objMo4863a != enumC18475a) {
                    objMo4863a = Unit.f64582a;
                }
                return objMo4863a == enumC18475a ? objMo4863a : Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12912c(InterfaceC4864g<Unit> interfaceC4864g, C6924Z c6924z, Continuation<? super C12912c> continuation) {
            super(2, continuation);
            this.f45650b = interfaceC4864g;
            this.f45651c = c6924z;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12912c(this.f45650b, this.f45651c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12912c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f45649a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                a aVar = new a(this.f45651c);
                this.f45649a = 1;
                if (this.f45650b.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12913d implements InterfaceC21238q<InterfaceC6950v, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20704w f45654b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0 f45655c;

        public C12913d(C20704w c20704w, InterfaceC25623t0 interfaceC25623t0) {
            this.f45654b = c20704w;
            this.f45655c = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6950v interfaceC6950v, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6950v item = interfaceC6950v;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                LibraryComposeContentFragment libraryComposeContentFragment = LibraryComposeContentFragment.this;
                libraryComposeContentFragment.m16653x1(libraryComposeContentFragment.m16560T(false, false), (List) this.f45655c.getValue(), this.f45654b, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12914e implements InterfaceC21238q<InterfaceC6950v, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f45656a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ LibraryComposeContentFragment f45657b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0 f45658c;

        public C12914e(LibraryComposeContentFragment libraryComposeContentFragment, InterfaceC25623t0 interfaceC25623t0, boolean z10) {
            this.f45656a = z10;
            this.f45657b = libraryComposeContentFragment;
            this.f45658c = interfaceC25623t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6950v interfaceC6950v, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6950v item = interfaceC6950v;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = LibraryComposeContentFragment.f45610U;
                C6146t2.m8440a((LibraryState) this.f45658c.getValue(), this.f45656a, this.f45657b, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12915f implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f45659a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f45660b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C6924Z f45661c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LibraryComposeContentFragment f45662d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC25623t0 f45663e;

        public C12915f(boolean z10, boolean z11, C6924Z c6924z, LibraryComposeContentFragment libraryComposeContentFragment, InterfaceC25623t0 interfaceC25623t0) {
            this.f45659a = z10;
            this.f45660b = z11;
            this.f45661c = c6924z;
            this.f45662d = libraryComposeContentFragment;
            this.f45663e = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else if (this.f45659a) {
                interfaceC25604n2.mo31810P(81064833);
                C0280C.f970a.m527a(null, null, null, null, interfaceC25604n2, 24576, 15);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(80554418);
                InterfaceC25623t0 interfaceC25623t0 = this.f45663e;
                boolean z10 = this.f45660b;
                LibraryComposeContentFragment libraryComposeContentFragment = this.f45662d;
                if (z10) {
                    interfaceC25604n2.mo31810P(80583930);
                    C0280C.f970a.m535i(C1853i.m3073c(1515543294, true, new C13020m(libraryComposeContentFragment, interfaceC25623t0), interfaceC25604n2), interfaceC25604n2, 54, 0);
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(80755670);
                    C0280C.f970a.m537k(this.f45661c, C1853i.m3073c(-1710120026, true, new C13022n(libraryComposeContentFragment, interfaceC25623t0), interfaceC25604n2), interfaceC25604n2, C13449BR.textColorOverride);
                    interfaceC25604n2.mo31804J();
                }
                interfaceC25604n2.mo31804J();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library3.LibraryComposeContentFragment$LibraryContent$librarySectionsGridState$1$1", m24904f = "LibraryComposeContentFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12918i extends AbstractC18781i implements InterfaceC21239r<InterfaceC4052G, InterfaceC6942n, InterfaceC6942n, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC6942n f45664a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC6942n f45665b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0 f45666c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25617r0 f45667d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LibraryComposeContentFragment f45668e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12918i(InterfaceC25623t0 interfaceC25623t0, InterfaceC25617r0 interfaceC25617r0, LibraryComposeContentFragment libraryComposeContentFragment, Continuation continuation) {
            super(4, continuation);
            this.f45666c = interfaceC25623t0;
            this.f45667d = interfaceC25617r0;
            this.f45668e = libraryComposeContentFragment;
        }

        @Override // p803oi.InterfaceC21239r
        public final Object invoke(InterfaceC4052G interfaceC4052G, InterfaceC6942n interfaceC6942n, InterfaceC6942n interfaceC6942n2, Continuation<? super Unit> continuation) {
            C12918i c12918i = new C12918i(this.f45666c, this.f45667d, this.f45668e, continuation);
            c12918i.f45664a = interfaceC6942n;
            c12918i.f45665b = interfaceC6942n2;
            return c12918i.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC6942n interfaceC6942n = this.f45664a;
            InterfaceC6942n interfaceC6942n2 = this.f45665b;
            int i10 = LibraryComposeContentFragment.f45610U;
            List list = (List) this.f45666c.getValue();
            if (list != null) {
                ArrayList arrayListM14428O0 = C10083v.m14428O0(list);
                int index = interfaceC6942n2.getIndex();
                InterfaceC25617r0 interfaceC25617r0 = this.f45667d;
                ExtensionsKt.m19313s(arrayListM14428O0, interfaceC6942n.getIndex() - interfaceC25617r0.mo31950p(), index - interfaceC25617r0.mo31950p());
                this.f45668e.getLibraryViewModel().notifyHeadersChanged(arrayListM14428O0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library3.LibraryComposeContentFragment$LibraryContent$reorderableLazyGridStateForPinItems$1$1", m24904f = "LibraryComposeContentFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12919j extends AbstractC18781i implements InterfaceC21239r<InterfaceC4052G, InterfaceC6942n, InterfaceC6942n, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC6942n f45669a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC6942n f45670b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0 f45671c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25617r0 f45672d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LibraryComposeContentFragment f45673e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12919j(InterfaceC25623t0 interfaceC25623t0, InterfaceC25617r0 interfaceC25617r0, LibraryComposeContentFragment libraryComposeContentFragment, Continuation continuation) {
            super(4, continuation);
            this.f45671c = interfaceC25623t0;
            this.f45672d = interfaceC25617r0;
            this.f45673e = libraryComposeContentFragment;
        }

        @Override // p803oi.InterfaceC21239r
        public final Object invoke(InterfaceC4052G interfaceC4052G, InterfaceC6942n interfaceC6942n, InterfaceC6942n interfaceC6942n2, Continuation<? super Unit> continuation) {
            C12919j c12919j = new C12919j(this.f45671c, this.f45672d, this.f45673e, continuation);
            c12919j.f45669a = interfaceC6942n;
            c12919j.f45670b = interfaceC6942n2;
            return c12919j.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC6942n interfaceC6942n = this.f45669a;
            InterfaceC6942n interfaceC6942n2 = this.f45670b;
            int i10 = LibraryComposeContentFragment.f45610U;
            ArrayList arrayListM14428O0 = C10083v.m14428O0((List) this.f45671c.getValue());
            int index = interfaceC6942n.getIndex();
            InterfaceC25617r0 interfaceC25617r0 = this.f45672d;
            ExtensionsKt.m19313s(arrayListM14428O0, index - interfaceC25617r0.mo31950p(), interfaceC6942n2.getIndex() - interfaceC25617r0.mo31950p());
            this.f45673e.getLibraryViewModel().notifyPinItemsChanged(arrayListM14428O0);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12920k implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List<LibrarySections> f45675b;

        /* JADX WARN: Multi-variable type inference failed */
        public C12920k(List<? extends LibrarySections> list) {
            this.f45675b = list;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = LibraryComposeContentFragment.f45610U;
                LibraryComposeContentFragment.this.m16651v1(this.f45675b, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12921l {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f45676a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f45677b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f45678c;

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
            f45676a = iArr;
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
            f45677b = iArr2;
            int[] iArr3 = new int[C4746e.a.values().length];
            try {
                iArr3[C4746e.a.MLI_INITIATE_IMPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[C4746e.a.MLI_PROGRESS_INDICATOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[C4746e.a.MLI_CONNECTIVITY.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[C4746e.a.MLI_COMPLETION.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            f45678c = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12922m extends C12863m {

        /* JADX INFO: renamed from: c0 */
        public final /* synthetic */ boolean f45679c0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12922m(boolean z10, Context context, InterfaceC9131C interfaceC9131C, LibraryViewModel libraryViewModel) {
            super(context, interfaceC9131C, libraryViewModel);
            this.f45679c0 = z10;
            C19981l.m26522d(context);
            C19981l.m26522d(interfaceC9131C);
        }

        @Override // com.apple.android.music.common.C11950t0, com.apple.android.music.common.C11931r
        /* JADX INFO: renamed from: p0 */
        public final boolean mo2720p0() {
            return this.f45679c0;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12923n implements InterfaceC8260g {
        @Override // p529Zb.InterfaceC8260g
        /* JADX INFO: renamed from: a */
        public final void mo6746a(InterfaceC4280i modifier, int i10, List<? extends MediaEntity> entities, EnumC7427d gridType, boolean z10, String str, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC25604n interfaceC25604n, int i11) {
            C19981l.m26525g(modifier, "modifier");
            C19981l.m26525g(entities, "entities");
            C19981l.m26525g(gridType, "gridType");
            C19981l.m26525g(onClicked, "onClicked");
            C19981l.m26525g(onLongClicked, "onLongClicked");
            interfaceC25604n.mo31810P(-779422410);
            interfaceC25604n.mo31804J();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12924o extends CommonHeaderCollectionItem {
        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
        public final int getContentType() {
            return 56;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12926p extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C12926p() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return LibraryComposeContentFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12927q extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12926p f45681a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12927q(C12926p c12926p) {
            super(0);
            this.f45681a = c12926p;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f45681a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12928r extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f45682a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12928r(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f45682a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f45682a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12929s extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f45683a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12929s(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f45683a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f45683a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$t */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12930t extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f45685b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12930t(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f45685b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f45685b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = LibraryComposeContentFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$u */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12931u extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC9033t f45686a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12931u(ActivityC9033t activityC9033t) {
            super(0);
            this.f45686a = activityC9033t;
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return this.f45686a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$v */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12932v extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC9033t f45687a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12932v(ActivityC9033t activityC9033t) {
            super(0);
            this.f45687a = activityC9033t;
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return this.f45687a.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$w */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12933w extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC9033t f45688a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12933w(ActivityC9033t activityC9033t) {
            super(0);
            this.f45688a = activityC9033t;
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return this.f45688a.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$x */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library3.LibraryComposeContentFragment$onViewCreated$1", m24904f = "LibraryComposeContentFragment.kt", m24905l = {C13449BR.spotlightTitle}, m24906m = "invokeSuspend")
    public static final class C12934x extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f45689a;

        /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$x$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.library3.LibraryComposeContentFragment$onViewCreated$1$2", m24904f = "LibraryComposeContentFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ boolean f45691a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ LibraryComposeContentFragment f45692b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LibraryComposeContentFragment libraryComposeContentFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f45692b = libraryComposeContentFragment;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f45692b, continuation);
                aVar.f45691a = ((Boolean) obj).booleanValue();
                return aVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((a) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                List<LibrarySections> currentSectionHeaders;
                List<LibrarySections> currentSectionHeaders2;
                boolean z10 = true;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                boolean z11 = this.f45691a;
                LibrarySections librarySections = LibrarySections.CURRENTLY_DOWNLOADING;
                librarySections.setHidden(!z11);
                int i10 = LibraryComposeContentFragment.f45610U;
                LibraryComposeContentFragment libraryComposeContentFragment = this.f45692b;
                LibraryState currentLibraryState = libraryComposeContentFragment.getCurrentLibraryState();
                LibraryState libraryState = LibraryState.DOWNLOADED_MUSIC;
                boolean z12 = currentLibraryState == libraryState && z11 && ((currentSectionHeaders2 = libraryComposeContentFragment.getLibraryViewModel().getCurrentSectionHeaders()) == null || !currentSectionHeaders2.contains(librarySections));
                boolean z13 = libraryComposeContentFragment.getCurrentLibraryState() == libraryState && !z11 && (currentSectionHeaders = libraryComposeContentFragment.getLibraryViewModel().getCurrentSectionHeaders()) != null && currentSectionHeaders.contains(librarySections);
                if (!z12 && !z13) {
                    z10 = false;
                }
                if (z10) {
                    libraryComposeContentFragment.m16583l(false);
                }
                return Unit.f64582a;
            }
        }

        public C12934x(Continuation<? super C12934x> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryComposeContentFragment.this.new C12934x(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12934x) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f45689a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                LibraryComposeContentFragment libraryComposeContentFragment = LibraryComposeContentFragment.this;
                C4877m0 c4877m0M1097l = C0558f.m1097l(new C0292O(libraryComposeContentFragment, 3));
                a aVar = new a(libraryComposeContentFragment, null);
                this.f45689a = 1;
                if (C12947Q0.m16681k(c4877m0M1097l, aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$y */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library3.LibraryComposeContentFragment$onViewCreated$2", m24904f = "LibraryComposeContentFragment.kt", m24905l = {C13449BR.tileBG}, m24906m = "invokeSuspend")
    public static final class C12935y extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f45693a;

        /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$y$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ LibraryComposeContentFragment f45695a;

            /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$y$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C26171a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f45696a;

                static {
                    int[] iArr = new int[EnumC15620g.values().length];
                    try {
                        iArr[EnumC15620g.LIBRARY_EDIT_PINS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC15620g.LIBRARY_EDIT_CATEGORIES.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC15620g.LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[EnumC15620g.LIBRARY_PINS_FORCE_NEW_QUERY.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f45696a = iArr;
                }
            }

            public a(LibraryComposeContentFragment libraryComposeContentFragment) {
                this.f45695a = libraryComposeContentFragment;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C4593e c4593e = (C4593e) obj;
                int i10 = LibraryComposeContentFragment.f45610U;
                Objects.toString(c4593e.f15521a);
                int i11 = C26171a.f45696a[c4593e.f15521a.ordinal()];
                LibraryComposeContentFragment libraryComposeContentFragment = this.f45695a;
                if (i11 == 1) {
                    libraryComposeContentFragment.getLibraryViewModel().notifyModeChanged(false, false, false, true);
                } else if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            throw new C8537n();
                        }
                        libraryComposeContentFragment.getLibraryViewModel().forceNextLibraryRecentsRequery();
                        libraryComposeContentFragment.m16583l(false);
                    } else if (libraryComposeContentFragment.getLibraryViewModel().getLibraryPins().getValue().isEmpty()) {
                        libraryComposeContentFragment.m16646A1();
                    } else {
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        C12881C c12881c = new C12881C(AppleMusicApplication.C10541a.m15193a().getString(R.string.menu_new_playlist));
                        C11950t0 c11950t0 = libraryComposeContentFragment.f45613M;
                        if (c11950t0 != null) {
                            c11950t0.mo15846s(0, null, c12881c);
                        }
                    }
                } else if (libraryComposeContentFragment.getLibraryViewModel().getTitlesLiveResult().getValue() != null) {
                    libraryComposeContentFragment.m16646A1();
                }
                return Unit.f64582a;
            }
        }

        public C12935y(Continuation<? super C12935y> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryComposeContentFragment.this.new C12935y(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12935y) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f45693a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4594f.f15522a.getClass();
                C4873k0 c4873k0 = C4594f.f15530i;
                a aVar = new a(LibraryComposeContentFragment.this);
                this.f45693a = 1;
                if (c4873k0.f16331a.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$z */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library3.LibraryComposeContentFragment$showLibraryLoadingError$2", m24904f = "LibraryComposeContentFragment.kt", m24905l = {2488}, m24906m = "invokeSuspend")
    public static final class C12936z extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f45697a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f45699c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f45700d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f45701e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f45702f;

        /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$z$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC21222a<Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ LibraryComposeContentFragment f45703a;

            public a(LibraryComposeContentFragment libraryComposeContentFragment) {
                this.f45703a = libraryComposeContentFragment;
            }

            @Override // p803oi.InterfaceC21222a
            public final Unit invoke() {
                int i10 = LibraryComposeContentFragment.f45610U;
                LibraryComposeContentFragment libraryComposeContentFragment = this.f45703a;
                libraryComposeContentFragment.getClass();
                if (C0767v.m1394e().m26791a().isLoggedIn()) {
                    C4777a.f15977a.getClass();
                    if (C4777a.m7056j()) {
                        libraryComposeContentFragment.removeErrorPage();
                        libraryComposeContentFragment.m16540B0();
                    }
                }
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$z$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC21222a<Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String f45704a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f45705b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ LibraryComposeContentFragment f45706c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ String f45707d;

            public b(String str, String str2, String str3, LibraryComposeContentFragment libraryComposeContentFragment, String str4) {
                this.f45704a = str;
                this.f45705b = str3;
                this.f45706c = libraryComposeContentFragment;
                this.f45707d = str4;
            }

            @Override // p803oi.InterfaceC21222a
            public final Unit invoke() {
                int i10 = LibraryComposeContentFragment.f45610U;
                LibraryComposeContentFragment libraryComposeContentFragment = this.f45706c;
                libraryComposeContentFragment.getLibraryViewModel().notifyLibraryLoadingErrorChanged(new C12891H(this.f45704a, this.f45707d, false, this.f45705b, new a(libraryComposeContentFragment)));
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12936z(String str, String str2, String str3, String str4, Continuation<? super C12936z> continuation) {
            super(2, continuation);
            this.f45699c = str;
            this.f45700d = str2;
            this.f45701e = str3;
            this.f45702f = str4;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryComposeContentFragment.this.new C12936z(this.f45699c, this.f45700d, this.f45701e, this.f45702f, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12936z) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0070  */
        /* JADX WARN: Code duplicated, block: B:19:0x0081 A[RETURN] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            b bVar;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f45697a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AbstractC9187u lifecycle = LibraryComposeContentFragment.this.getViewLifecycleOwner().getLifecycle();
                AbstractC9187u.b bVar2 = AbstractC9187u.b.STARTED;
                C7858c c7858c = C4087Y.f13770a;
                AbstractC4538e abstractC4538eMo6852z0 = C6890q.f23247a.mo6852z0();
                boolean zMo6126o0 = abstractC4538eMo6852z0.mo6126o0(getContext());
                String str = this.f45702f;
                String str2 = this.f45699c;
                String str3 = this.f45701e;
                LibraryComposeContentFragment libraryComposeContentFragment = LibraryComposeContentFragment.this;
                if (zMo6126o0) {
                    bVar = new b(str2, this.f45700d, str3, libraryComposeContentFragment, str);
                    this.f45697a = 1;
                    if (C9177k0.m12817a(lifecycle, bVar2, zMo6126o0, abstractC4538eMo6852z0, bVar, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (lifecycle.mo12770b() == AbstractC9187u.b.DESTROYED) {
                        throw new C9191y(null);
                    }
                    if (lifecycle.mo12770b().compareTo(bVar2) >= 0) {
                        int i11 = LibraryComposeContentFragment.f45610U;
                        libraryComposeContentFragment.getLibraryViewModel().notifyLibraryLoadingErrorChanged(new C12891H(str2, str, false, str3, new a(libraryComposeContentFragment)));
                        Unit unit = Unit.f64582a;
                    } else {
                        bVar = new b(str2, this.f45700d, str3, libraryComposeContentFragment, str);
                        this.f45697a = 1;
                        if (C9177k0.m12817a(lifecycle, bVar2, zMo6126o0, abstractC4538eMo6852z0, bVar, this) == enumC18475a) {
                            return enumC18475a;
                        }
                    }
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

    public LibraryComposeContentFragment() {
        C19966H c19966h = C19965G.f64588a;
        this.f45621f = C9009a0.m12306a(this, c19966h.mo26494b(ActivityViewModel.class), new C12901A(), new C12902B(), new C12903C());
        this.f45622g = C9009a0.m12306a(this, c19966h.mo26494b(ActionBannerViewModel.class), new C12904D(), new C12905E(), new C12906F());
        this.f45623h = C9009a0.m12306a(this, c19966h.mo26494b(MLIViewModel.class), new C12907G(), new C12908H(), new C12909I());
        this.f45611H = new C11422B();
    }

    /* JADX INFO: renamed from: t1 */
    public static boolean m16644t1(LibraryComposeContentFragment libraryComposeContentFragment, MenuItem menuItem) {
        C19981l.m26525g(menuItem, "menuItem");
        return super.onOptionsItemSelected(menuItem);
    }

    /* JADX INFO: renamed from: u1 */
    public static boolean m16645u1(LibraryComposeContentFragment libraryComposeContentFragment) {
        return super.onBackPressed();
    }

    /* JADX INFO: renamed from: A1 */
    public final void m16646A1() {
        if (getLibraryViewModel().getTitlesLiveResult().getValue() != null) {
            LibraryViewModel.notifyModeChanged$default(getLibraryViewModel(), true, false, false, false, 8, null);
        }
    }

    /* JADX INFO: renamed from: B1 */
    public String mo16647B1() {
        String string = getString(R.string.recently_added);
        C19981l.m26524f(string, "getString(...)");
        return string;
    }

    /* JADX INFO: renamed from: C1 */
    public boolean mo16648C1(C4746e c4746e) {
        C4746e.a aVar = c4746e != null ? c4746e.f15894a : null;
        int i10 = aVar == null ? -1 : C12921l.f45678c[aVar.ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4;
    }

    /* JADX INFO: renamed from: D1 */
    public final void m16649D1() {
        ActivityC9033t activity = getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity != null) {
            C11378b.c cVar = new C11378b.c();
            cVar.f41406a = baseActivity.getString(R.string.library_pins_collection_no_content_dialog_title);
            cVar.f41407b = baseActivity.getString(R.string.library_pins_collection_no_content_dialog_msg);
            baseActivity.mo15647l0(cVar);
        }
    }

    /* JADX INFO: renamed from: E1 */
    public final void m16650E1() {
        if (isFragmentFinishing()) {
            return;
        }
        m16580i0();
        C4059J0 c4059j0 = this.f45628y;
        if (c4059j0 != null) {
            c4059j0.mo6280Q(new CancellationException("Refreshing Library content; cancel the previous wait task"));
        }
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4059J0 c4059j0M6221c = C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C12883D(2, null), 3);
        c4059j0M6221c.mo6129G(new C5546M0(this, 10));
        this.f45628y = c4059j0M6221c;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: F */
    public final void mo16542F() {
        InterfaceC4124r0 interfaceC4124r0 = this.f45617b;
        if (interfaceC4124r0 != null) {
            C2460I.m3873a(interfaceC4124r0, "Showing MediaLibrary content now. No longer need to observe initial library state for progress bars.");
        }
        setToolbarCollapseViewVisible(false);
        removeErrorPage();
        if (this.f45627x == null) {
            showLoader(true);
            C4059J0 c4059j0 = this.f45627x;
            if (c4059j0 != null) {
                c4059j0.mo6280Q(new CancellationException("Reloading Library content; cancel the previous wait task"));
            }
            InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C4059J0 c4059j0M6221c = C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C13040w(2, null), 3);
            c4059j0M6221c.mo6129G(new C0674W(this, 2));
            this.f45627x = c4059j0M6221c;
            if (C0001b.m7g()) {
                C4777a.f15977a.getClass();
                if (C4777a.m7054h()) {
                    m16583l(false);
                    C12986h c12986h = this.f45624j;
                    if (c12986h != null) {
                        try {
                            getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), c12986h);
                        } catch (IllegalArgumentException unused) {
                            getLibraryViewModel().getLibraryStateLiveResult().removeObserver(c12986h);
                            getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), c12986h);
                        }
                    }
                    InterfaceC9141K<Unit> interfaceC9141K = this.f45625k;
                    if (interfaceC9141K != null) {
                        try {
                            getLibraryViewModel().getShowLibraryBottomSheetEditMenuLiveResult().observe(getViewLifecycleOwner(), interfaceC9141K);
                        } catch (IllegalArgumentException unused2) {
                            getLibraryViewModel().getShowLibraryBottomSheetEditMenuLiveResult().removeObserver(interfaceC9141K);
                            getLibraryViewModel().getShowLibraryBottomSheetEditMenuLiveResult().observe(getViewLifecycleOwner(), interfaceC9141K);
                        }
                    }
                }
            }
        }
        invalidateOptionsMenu();
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: H0, reason: from getter */
    public final InterfaceC4124r0 getF45346j() {
        return this.f45618c;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: I, reason: from getter */
    public final UpdateLibraryEvent getF45347k() {
        return this.f45619d;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: K0 */
    public final void mo16549K0(int i10, String str, boolean z10) {
        getLibraryViewModel().notifyLibraryLoaderDataChanged(new C12889G(i10, str, true, z10));
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: P0 */
    public final void mo16554P0(InterfaceC4124r0 interfaceC4124r0) {
        this.f45617b = interfaceC4124r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(978453513);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(getLibraryViewModel().isSubscriberEnabled(), interfaceC25604n);
        interfaceC25604n.mo31810P(1079458409);
        if (!((Boolean) interfaceC25623t0M28510c.getValue()).booleanValue()) {
            C20704w c20704wM2927m = C1715f.m2927m(interfaceC25604n);
            interfaceC25604n.mo31810P(1079463968);
            boolean zMo31797C = interfaceC25604n.mo31797C(this);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C9820a(this, 2);
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            C12991i1.m16710a(c20704wM2927m, (InterfaceC21222a) objMo31795A, interfaceC25604n, 0);
            if (C5054I.m7345a(interfaceC25604n)) {
                C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C12965a.f45779a, interfaceC25604n, 56);
            }
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31804J();
            return;
        }
        interfaceC25604n.mo31804J();
        C12891H c12891h = (C12891H) C21844b.m28510c(getLibraryViewModel().getLibraryLoadingErrorState(), interfaceC25604n).getValue();
        interfaceC25604n.mo31810P(1079479585);
        if (c12891h != null) {
            C13039v0.m16778g(c12891h, interfaceC25604n, 0);
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31804J();
            return;
        }
        interfaceC25604n.mo31804J();
        InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(getLibraryViewModel().getLibraryLoaderState(), interfaceC25604n);
        interfaceC25604n.mo31810P(1079490166);
        C12889G c12889g = (C12889G) interfaceC25623t0M28510c2.getValue();
        if (c12889g == null || !c12889g.f45565a) {
            interfaceC25604n.mo31804J();
            m16652w1(interfaceC25604n, i10 & 14);
            interfaceC25604n.mo31804J();
        } else {
            C12889G c12889g2 = (C12889G) interfaceC25623t0M28510c2.getValue();
            C19981l.m26522d(c12889g2);
            m16654y1(c12889g2, interfaceC25604n, (i10 << 3) & 112);
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31804J();
        }
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: Q */
    public final void mo16555Q(InterfaceC4124r0 interfaceC4124r0) {
        this.f45616a = interfaceC4124r0;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: Q0 */
    public final void mo16556Q0() {
        this.f45620e = true;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: R0 */
    public final void mo16557R0(C4059J0 c4059j0) {
        this.f45612L = c4059j0;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: S */
    public final void mo16558S(UpdateLibraryEvent updateLibraryEvent) {
        this.f45619d = updateLibraryEvent;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: V */
    public final boolean mo16563V() {
        return getLibraryViewModel().getHeadersLiveResult().hasActiveObservers();
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: W */
    public final void mo16565W(InterfaceC4124r0 interfaceC4124r0) {
        this.f45618c = interfaceC4124r0;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: b0 */
    public String mo16572b0() {
        return "LibraryComposeContentFragment";
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: e0 */
    public final Loader mo16576e0() {
        return null;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: g0 */
    public final void mo16579g0() {
        getLibraryViewModel().notifyLibraryLoaderDataChanged(new C12889G(false, 14));
    }

    @Override // p508Yb.AbstractC7975i
    public final InterfaceC8260g getLockupFactory() {
        return new C12923n();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Library";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        C4777a.f15977a.getClass();
        if (!C4777a.m7056j()) {
            return C10056H.m14323r(new Pair("name", "upsell"));
        }
        if (((ActionBannerViewModel) this.f45622g.getValue()).getActionBannerLiveResult().getValue() != null) {
            return C10056H.m14323r(new Pair("referralStatus", ((MLIViewModel) this.f45623h.getValue()).getProgressStatus().m16965a()));
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return "LibraryMenuSelection";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Library";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.app_bar_main;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getRefUrl() {
        return ((MLIViewModel) this.f45623h.getValue()).getMetricsRefUrl();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0041  */
    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: k */
    public final void mo16582k(String str, String str2, String str3, boolean z10) {
        boolean z11;
        String str4;
        String str5;
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7056j()) {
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
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    context = AppleMusicApplication.C10541a.m15193a();
                }
                if (str == null) {
                    str = m16594u0();
                }
                String str6 = str;
                if (str2 == null) {
                    String string = context.getString(R.string.empty_library_empty_desc);
                    C19981l.m26524f(string, "getString(...)");
                    str4 = string;
                } else {
                    str4 = str2;
                }
                if (z10) {
                    if (str3 == null) {
                        str3 = context.getString(R.string.library_not_initialized_button);
                        C19981l.m26524f(str3, "getString(...)");
                    }
                    str5 = str3;
                } else {
                    str5 = null;
                }
                getLibraryViewModel().notifyLibraryLoaderDataChanged(new C12889G(z12, 14));
                setDisplayOfflineBanner(false);
                if (getViewLifecycleOwner().getLifecycle().mo12770b().m12827a(AbstractC9187u.b.STARTED)) {
                    getLibraryViewModel().notifyLibraryLoadingErrorChanged(new C12891H(str6, str4, false, str5, new C1327j(this, 4)));
                    return;
                }
                InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C12936z(str6, str2, str5, str4, null), 3);
            }
        }
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: m, reason: from getter */
    public final InterfaceC4124r0 getF45345h() {
        return this.f45617b;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: n */
    public final void mo16585n(UpdateLibraryEvent event) {
        C19981l.m26525g(event, "event");
        m16539B(event);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        InterfaceC15617d interfaceC15617d = this.observeChangesFromActivity;
        if (interfaceC15617d == null || interfaceC15617d == null) {
            return;
        }
        interfaceC15617d.observeEvent(63, new BasePropertiesChangeViewModelObserver<DownloadServiceProgressAvailableEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library3.LibraryComposeContentFragment.observeChangesForNavigationFragment.1
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(DownloadServiceProgressAvailableEvent event) {
                LibraryComposeContentFragment.this.onDownloadServiceProgressAvailableEvent(event);
            }
        });
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent event) {
        C19981l.m26525g(event, "event");
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final boolean onBackPressed() {
        return m16587o0(new C5810o(this, 6));
    }

    @Override // p881t8.InterfaceC23302c
    public final void onCollectionsDownloadedRefresh() {
        onSetOfflineAvailableSuccessMLEvent(new SetOfflineAvailableSuccessMLEvent(0, -1L, null));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LibraryViewModel libraryViewModel = getLibraryViewModel();
        C9163d0 c9163d0 = this.f45621f;
        libraryViewModel.init((ActivityViewModel) c9163d0.getValue(), (ActivityViewModel) c9163d0.getValue());
        this.f45625k = new C11382d(this, 1);
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        setPlayActivityFeatureName("library");
        C19981l.m26524f(getParentFragmentManager(), "getParentFragmentManager(...)");
        this.f45613M = mo16655z1(false);
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        this.f45615T = new C18886a(contextRequireContext, null, getPlaylistSession(), null);
        if (getLibraryViewModel().getTitlesLiveResult().getValue() == null) {
            LibraryViewModel libraryViewModel = getLibraryViewModel();
            LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(getLibraryViewModel().getCurrentLibraryState());
            C19981l.m26524f(stateGenerateState, "generateState(...)");
            libraryViewModel.notifyModeChanged(stateGenerateState);
        }
        this.f45624j = new C12986h(this, 0);
        this.f45625k = new C10995k(this, 1);
        C12996l c12996l = new C12996l(this, 0);
        this.f45626l = c12996l;
        MutableLiveData mutableLiveData = StoreListener.f52559i;
        if (mutableLiveData != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), c12996l);
        }
        this.f45611H.m15741b(new C1335r(this, 8));
        if (C10503a.m15114d0() == null) {
            m16573b1(new C4344A(this, 3));
            return viewOnCreateView;
        }
        if (C1369o.m2323t()) {
            mo16542F();
        } else {
            m16570Z0();
        }
        m16593u();
        return viewOnCreateView;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        if (getLibraryViewModel().getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            LibraryViewModel.commitChangesToLibrarySections$default(getLibraryViewModel(), null, 1, null);
        }
        C12986h c12986h = this.f45624j;
        if (c12986h != null) {
            getLibraryViewModel().getLibraryStateLiveResult().removeObserver(c12986h);
            this.f45624j = null;
        }
        InterfaceC9141K<Unit> interfaceC9141K = this.f45625k;
        if (interfaceC9141K != null) {
            getLibraryViewModel().getShowLibraryBottomSheetEditMenuLiveResult().removeObserver(interfaceC9141K);
            this.f45625k = null;
        }
        C12996l c12996l = this.f45626l;
        if (c12996l != null) {
            MutableLiveData mutableLiveData = StoreListener.f52559i;
            if (mutableLiveData != null) {
                mutableLiveData.removeObserver(c12996l);
            }
            this.f45626l = null;
        }
        InterfaceC4124r0 interfaceC4124r0 = this.f45616a;
        if (interfaceC4124r0 != null) {
            C2460I.m3873a(interfaceC4124r0, "fragment view destroyed");
        }
        this.f45616a = null;
        InterfaceC4124r0 interfaceC4124r1 = this.f45617b;
        if (interfaceC4124r1 != null) {
            C2460I.m3873a(interfaceC4124r1, "fragment view destroyed");
        }
        this.f45617b = null;
        InterfaceC4124r0 interfaceC4124r2 = this.f45618c;
        if (interfaceC4124r2 != null) {
            C2460I.m3873a(interfaceC4124r2, "fragment view destroyed");
        }
        this.f45618c = null;
        C4059J0 c4059j0 = this.f45612L;
        if (c4059j0 != null) {
            c4059j0.mo6280Q(new CancellationException("fragment view destroyed"));
        }
        this.f45612L = null;
        C4059J0 c4059j1 = this.f45614Q;
        if (c4059j1 != null) {
            c4059j1.mo6280Q(new CancellationException("fragment view destroyed"));
        }
        this.f45614Q = null;
        this.f45613M = null;
        this.f45615T = null;
        this.f45611H.m15740a();
    }

    @Override // com.apple.android.music.common.fragment.C11883a, p881t8.InterfaceC23302c
    public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d enumC23303d) {
        List<LibrarySections> currentSectionHeaders;
        super.onDownloadStateChanged(c23301b, enumC23303d);
        if (c23301b == null || c23301b.f77908c == 0 || enumC23303d != EnumC23303d.COMPLETE) {
            return;
        }
        if ((getCurrentLibraryState() != LibraryState.NORMAL || (currentSectionHeaders = getLibraryViewModel().getCurrentSectionHeaders()) == null || currentSectionHeaders.contains(LibrarySections.DOWNLOADED)) ? false : true) {
            m16583l(false);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean z10) {
        super.onFragmentChange(z10);
        if (z10) {
            reload();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (z10) {
            return;
        }
        C19981l.m26524f(getParentFragmentManager(), "getParentFragmentManager(...)");
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onNetworkConnectionStateChangeEvent() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C12927q(new C12926p()));
        ((BaseViewModel) C9009a0.m12306a(this, C19965G.f64588a.mo26494b(BaseViewModel.class), new C12928r(interfaceC8534kM11030a), new C12929s(interfaceC8534kM11030a), new C12930t(interfaceC8534kM11030a)).getValue()).updateNetworkConnectionStatus();
        getLibraryViewModel().getLibraryLoadingErrorState().getValue();
        C12891H value = getLibraryViewModel().getLibraryLoadingErrorState().getValue();
        if (value == null || !value.f45572c) {
            refreshViews();
        } else {
            removeErrorPage();
            reload();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        return m16586n0(item, new C5775L(this, 5));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPrepareOptionsMenu(Menu menu) {
        boolean z10;
        MediaLibrary mediaLibraryM15114d0;
        C19981l.m26525g(menu, "menu");
        MenuItem menuItemFindItem = menu.findItem(R.id.new_playlist);
        C4777a.f15977a.getClass();
        if (C4777a.m7054h() && (mediaLibraryM15114d0 = C10503a.m15114d0()) != null) {
            z10 = ((C10503a) mediaLibraryM15114d0).isReady();
        }
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(z10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent event) {
        C19981l.m26525g(event, "event");
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        boolean z10;
        List<LibrarySections> currentSectionHeaders;
        C19981l.m26525g(e10, "e");
        if (getCurrentLibraryState() == LibraryState.NORMAL && (currentSectionHeaders = getLibraryViewModel().getCurrentSectionHeaders()) != null) {
            z10 = currentSectionHeaders.contains(LibrarySections.DOWNLOADED);
        }
        if (z10) {
            m16583l(false);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        List<LibrarySections> currentSectionHeaders;
        C19981l.m26525g(e10, "e");
        if ((getCurrentLibraryState() != LibraryState.NORMAL || (currentSectionHeaders = getLibraryViewModel().getCurrentSectionHeaders()) == null || currentSectionHeaders.contains(LibrarySections.DOWNLOADED)) ? false : true) {
            m16583l(false);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        mo16558S(null);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(C2315b e10) {
        C19981l.m26525g(e10, "e");
        if (e10.m3646c() && e10.m3644a()) {
            reload();
        } else if (e10.m3647d() || !e10.m3644a()) {
            reload();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        ExtensionsKt.m19318x(getMainViewModel().getLibraryTabName(), EnumC12179z.LIBRARY.m16209p());
        if (getClass() == LibraryComposeContentFragment.class) {
            ActivityC9033t activityC9033tRequireActivity = requireActivity();
            C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
            new C12931u(activityC9033tRequireActivity);
            InterfaceC23815d interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(ActivityViewModel.class);
            new C12932v(activityC9033tRequireActivity);
            new C12933w(activityC9033tRequireActivity);
            C9167f0 viewModelStore = activityC9033tRequireActivity.getViewModelStore();
            C9165e0.c factory = activityC9033tRequireActivity.getDefaultViewModelProviderFactory();
            AbstractC23015a defaultViewModelCreationExtras = activityC9033tRequireActivity.getDefaultViewModelCreationExtras();
            C19981l.m26525g(factory, "factory");
            C23411d c23411d = new C23411d(viewModelStore, factory, defaultViewModelCreationExtras);
            String strMo26514h = interfaceC23815dMo26494b.mo26514h();
            if (strMo26514h == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            ((ActivityViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dMo26494b)).notifyEvent(70, Boolean.FALSE);
        }
        reload();
        if (C0767v.m1394e().m26791a().isLoggedIn()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7054h()) {
                onPageContentReady(this.pageUrl);
            }
        }
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C12934x(null), 3);
        InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        this.f45614Q = C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner2), null, null, new C12935y(null), 3);
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: p0, reason: from getter */
    public final InterfaceC4124r0 getF45344g() {
        return this.f45616a;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
        if (this.f45620e) {
            removeErrorPage();
            this.f45620e = false;
            C18088c.m24077d("LF_NetworkEvent", "recoverLibraryFromStateError: ", true);
            m16540B0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        boolean z10;
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7054h()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        getLibraryViewModel().setSubscriberEnabled(z10);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return;
        }
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        MediaLibrary.MediaLibraryState mediaLibraryState = c10503a.f38372h;
        C19981l.m26524f(mediaLibraryState, "state(...)");
        boolean zM16547I0 = m16547I0(mediaLibraryState);
        Objects.toString(c10503a.f38372h);
        if (z10 && !zM16547I0 && C1369o.m2323t()) {
            mo16542F();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        m16650E1();
        getLibraryViewModel().forceNextLibraryRecentsRequery();
        m16583l(false);
    }

    @Override // com.apple.android.music.common.fragment.C11883a, com.apple.android.music.library2.InterfaceC12784J
    public final void removeErrorPage() {
        getLibraryViewModel().notifyLibraryLoadingErrorChanged(null);
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final boolean shouldListenToDownloadState() {
        return true;
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void showLoader(boolean z10) {
        if (z10) {
            List<MediaEntity> value = getLibraryViewModel().getRecentItemsLiveResult().getValue();
            if (value != null && (!value.isEmpty())) {
                return;
            }
        } else {
            C4059J0 c4059j0 = this.f45627x;
            if (c4059j0 != null) {
                c4059j0.mo6280Q(new CancellationException("Loader is explicitly dismissed; cancel the Library page content wait task."));
            }
        }
        super.showLoader(z10);
        getLibraryViewModel().notifyLibraryLoaderDataChanged(new C12889G(z10, 14));
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void showNetworkErrorPage() {
        removeErrorPage();
        int i10 = 16;
        if (!MediaPlaybackPreferences.getInstance().getUseCellularData(getContext())) {
            C18715d c18715dM24829d = C18715d.m24829d();
            Context contextRequireContext = requireContext();
            c18715dM24829d.getClass();
            if (C18715d.m24830e(contextRequireContext)) {
                getLibraryViewModel().notifyLibraryLoadingErrorChanged(new C12891H(getString(R.string.celullar_data_turned_off_warning_title), getString(R.string.celullar_data_turned_off_warning_message), i10));
                return;
            }
        }
        getLibraryViewModel().notifyLibraryLoadingErrorChanged(new C12891H(getString(R.string.connection_loss_title), getString(R.string.connection_loss_description), i10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v1 */
    public final void m16651v1(List<? extends LibrarySections> list, InterfaceC25604n interfaceC25604n, int i10) {
        InterfaceC25623t0 interfaceC25623t0;
        List<C0280C.d> list2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1589554718);
        if ((((c25613qMo31819i.mo31797C(list) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(this) ? 32 : 16)) & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC25623t0 interfaceC25623t0M16722g = C13012j.m16722g(getLibraryViewModel().getLibraryStateLiveResult(), c25613qMo31819i);
            c25613qMo31819i.mo31810P(13754108);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A;
            Object objM3855d = C2448C.m3855d(13756828, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            InterfaceC25623t0 interfaceC25623t2 = (InterfaceC25623t0) objM3855d;
            c25613qMo31819i.m31917Y(false);
            Unit unit = Unit.f64582a;
            c25613qMo31819i.mo31810P(13759792);
            boolean zMo31797C = c25613qMo31819i.mo31797C(this);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C12910a(interfaceC25623t1, null);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            Boolean bool = (Boolean) interfaceC25623t1.getValue();
            bool.getClass();
            c25613qMo31819i.mo31810P(13770880);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(this);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C12911b(interfaceC25623t2, null);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(bool, (InterfaceC21237p) objMo31795A3, c25613qMo31819i);
            c25613qMo31819i.mo31810P(13786844);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            InterfaceC25623t0 interfaceC25623t3 = (InterfaceC25623t0) objMo31795A4;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-351148074);
            ComponentCallbacks2 componentCallbacks2 = (Activity) c25613qMo31819i.mo31835y(C18348g.f58979a);
            if (!(componentCallbacks2 instanceof ActivityC18198i)) {
                throw new ActivityNotFoundException(C1364j.m2297c("Activity (", componentCallbacks2 != null ? C0514b.m948f(componentCallbacks2) : null, ") is not a ViewModelStoreOwner"));
            }
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) componentCallbacks2;
            AbstractC9159b0 abstractC9159b0M29556a = C23265b.m29556a(C19965G.f64588a.mo26494b(NavTabsViewModel.class), interfaceC9169g0, interfaceC9169g0 instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            c25613qMo31819i.m31917Y(false);
            InterfaceC20458A topNavTabsCoordinates = ((NavTabsViewModel) abstractC9159b0M29556a).getTopNavTabsCoordinates();
            LibraryState libraryState = (LibraryState) interfaceC25623t0M16722g.getValue();
            int i11 = libraryState == null ? -1 : C12921l.f45676a[libraryState.ordinal()];
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (i11 == 1) {
                c25613qMo31819i.mo31810P(427797274);
                C4777a.f15977a.getClass();
                boolean z10 = C4777a.m7054h() && ((Boolean) interfaceC25623t2.getValue()).booleanValue();
                c25613qMo31819i.mo31810P(13801186);
                if (!z10 || ((Boolean) interfaceC25623t3.getValue()).booleanValue()) {
                    interfaceC25623t0 = interfaceC25623t3;
                    list2 = null;
                } else {
                    C0280C c0280c = C0280C.f970a;
                    C5559T0 c5559t0M8144b = C5550O0.m8144b(0.0f, 0.0f, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36389u, 0.0f, 11);
                    InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.profile_foryou));
                    c25613qMo31819i.mo31810P(13813675);
                    boolean zMo31797C3 = c25613qMo31819i.mo31797C(topNavTabsCoordinates);
                    Object objMo31795A5 = c25613qMo31819i.mo31795A();
                    if (zMo31797C3 || objMo31795A5 == c26305a) {
                        objMo31795A5 = new C7352t(topNavTabsCoordinates, 1, interfaceC25623t3);
                        c25613qMo31819i.mo31830t(objMo31795A5);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM27074a = C20534n0.m27074a(interfaceC4280iM8203n, (InterfaceC21233l) objMo31795A5);
                    String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.new_playlist_button);
                    C9743d c9743dM29694b = C23401f.m29694b(R.drawable.toolbar_new_playlist, c25613qMo31819i, 54);
                    c25613qMo31819i.mo31810P(13848948);
                    boolean zMo31797C4 = c25613qMo31819i.mo31797C(this);
                    Object objMo31795A6 = c25613qMo31819i.mo31795A();
                    if (zMo31797C4 || objMo31795A6 == c26305a) {
                        objMo31795A6 = new C7744t(this, 2);
                        c25613qMo31819i.mo31830t(objMo31795A6);
                    }
                    c25613qMo31819i.m31917Y(false);
                    interfaceC25623t0 = interfaceC25623t3;
                    list2 = null;
                    c0280c.m532f(interfaceC4280iM27074a, c5559t0M8144b, strM6520s, c9743dM29694b, null, (InterfaceC21222a) objMo31795A6, c25613qMo31819i, 1572864, 16);
                }
                Object objM3855d2 = C2448C.m3855d(13855149, c25613qMo31819i, false);
                if (objM3855d2 == c26305a) {
                    objM3855d2 = new C5064j(6);
                    c25613qMo31819i.mo31830t(objM3855d2);
                }
                c25613qMo31819i.m31917Y(false);
                C8543t c8543tM11031b = C8535l.m11031b((InterfaceC21222a) objM3855d2);
                c25613qMo31819i.mo31810P(13859992);
                if (z10 && ((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                    List list3 = (List) c8543tM11031b.getValue();
                    String strM6520s2 = C4303q.m6520s(c25613qMo31819i, R.string.new_playlist_button);
                    c25613qMo31819i.mo31810P(13871644);
                    boolean zMo31797C5 = c25613qMo31819i.mo31797C(this);
                    Object objMo31795A7 = c25613qMo31819i.mo31795A();
                    if (zMo31797C5 || objMo31795A7 == c26305a) {
                        objMo31795A7 = new C3861P(this, 5);
                        c25613qMo31819i.mo31830t(objMo31795A7);
                    }
                    c25613qMo31819i.m31917Y(false);
                    list3.add(new C0280C.d(strM6520s2, R.drawable.toolbar_new_playlist, null, null, (InterfaceC21222a) objMo31795A7, 12));
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(13879648);
                if (((Boolean) interfaceC25623t2.getValue()).booleanValue()) {
                    InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(getLibraryViewModel().getLibraryPins(), c25613qMo31819i);
                    c25613qMo31819i.mo31810P(13883482);
                    if (!((List) interfaceC25623t0M28510c.getValue()).isEmpty()) {
                        List list4 = (List) c8543tM11031b.getValue();
                        String strM6520s3 = C4303q.m6520s(c25613qMo31819i, R.string.library_edit_bottom_sheet_edit_pins_item);
                        c25613qMo31819i.mo31810P(13895432);
                        boolean zMo31797C6 = c25613qMo31819i.mo31797C(this);
                        Object objMo31795A8 = c25613qMo31819i.mo31795A();
                        if (zMo31797C6 || objMo31795A8 == c26305a) {
                            objMo31795A8 = new C3862Q(this, 3);
                            c25613qMo31819i.mo31830t(objMo31795A8);
                        }
                        c25613qMo31819i.m31917Y(false);
                        list4.add(new C0280C.d(strM6520s3, R.drawable.actionsheet_pin, null, null, (InterfaceC21222a) objMo31795A8, 12));
                    }
                    c25613qMo31819i.m31917Y(false);
                    List list5 = (List) c8543tM11031b.getValue();
                    String strM6520s4 = C4303q.m6520s(c25613qMo31819i, R.string.library_edit_bottom_sheet_edit_categories);
                    c25613qMo31819i.mo31810P(13926237);
                    boolean zMo31797C7 = c25613qMo31819i.mo31797C(this);
                    Object objMo31795A9 = c25613qMo31819i.mo31795A();
                    if (zMo31797C7 || objMo31795A9 == c26305a) {
                        objMo31795A9 = new C3863S(this, 3);
                        c25613qMo31819i.mo31830t(objMo31795A9);
                    }
                    c25613qMo31819i.m31917Y(false);
                    list5.add(new C0280C.d(strM6520s4, R.drawable.actionsheet_line4horizontal, null, null, (InterfaceC21222a) objMo31795A9, 12));
                }
                c25613qMo31819i.m31917Y(false);
                C0280C.f970a.m541o(null, C5550O0.m8144b(((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36389u, 0.0f, 0.0f, 0.0f, 14), c8543tM11031b.isInitialized() ? (List) c8543tM11031b.getValue() : list2, c25613qMo31819i, 3072, 1);
                c25613qMo31819i.m31917Y(false);
            } else if (i11 == 2) {
                c25613qMo31819i.mo31810P(432999942);
                Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
                C0280C c0280c2 = C0280C.f970a;
                InterfaceC4280i interfaceC4280iM8203n2 = C5589f1.m8203n(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.profile_foryou));
                String strM6520s5 = C4303q.m6520s(c25613qMo31819i, R.string.library_edit_done);
                C9743d c9743dM29694b2 = C23401f.m29694b(R.drawable.ic_checkmark_circle_fill, c25613qMo31819i, 54);
                C7017y c7017y = new C7017y(C7017y.f23612i);
                c25613qMo31819i.mo31810P(13982247);
                boolean zMo31797C8 = c25613qMo31819i.mo31797C(this) | c25613qMo31819i.mo31797C(context);
                Object objMo31795A10 = c25613qMo31819i.mo31795A();
                if (zMo31797C8 || objMo31795A10 == c26305a) {
                    objMo31795A10 = new C0729z0(this, 3, context);
                    c25613qMo31819i.mo31830t(objMo31795A10);
                }
                c25613qMo31819i.m31917Y(false);
                c0280c2.m532f(interfaceC4280iM8203n2, null, strM6520s5, c9743dM29694b2, c7017y, (InterfaceC21222a) objMo31795A10, c25613qMo31819i, 1597440, 2);
                c25613qMo31819i.m31917Y(false);
            } else if (i11 != 3) {
                c25613qMo31819i.mo31810P(434274197);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(432330559);
                C0280C c0280c3 = C0280C.f970a;
                InterfaceC4280i interfaceC4280iM8203n3 = C5589f1.m8203n(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.profile_foryou));
                String strM6520s6 = C4303q.m6520s(c25613qMo31819i, R.string.library_edit_done);
                C9743d c9743dM29694b3 = C23401f.m29694b(R.drawable.ic_checkmark_circle_fill, c25613qMo31819i, 54);
                C7017y c7017y2 = new C7017y(C7017y.f23612i);
                c25613qMo31819i.mo31810P(13959073);
                boolean zMo31797C9 = c25613qMo31819i.mo31797C(this) | c25613qMo31819i.mo31797C(list);
                Object objMo31795A11 = c25613qMo31819i.mo31795A();
                if (zMo31797C9 || objMo31795A11 == c26305a) {
                    objMo31795A11 = new C9629Q(this, 1, list);
                    c25613qMo31819i.mo31830t(objMo31795A11);
                }
                c25613qMo31819i.m31917Y(false);
                c0280c3.m532f(interfaceC4280iM8203n3, null, strM6520s6, c9743dM29694b3, c7017y2, (InterfaceC21222a) objMo31795A11, c25613qMo31819i, 1597440, 2);
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5623r(this, list, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:97:0x0337  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w1 */
    public final void m16652w1(InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        MediaLibrary.MediaLibraryState mediaLibraryState;
        boolean z10;
        boolean z11;
        boolean z12;
        C25613q c25613q;
        List list;
        MediaLibrary mediaLibraryM15114d0;
        final LibraryComposeContentFragment libraryComposeContentFragment = this;
        int i12 = 0;
        int i13 = 3;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1697171481);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c25613qMo31819i.mo31797C(libraryComposeContentFragment) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            Bundle arguments = libraryComposeContentFragment.getArguments();
            c25613qMo31819i.mo31810P(-93143415);
            boolean zMo31797C = c25613qMo31819i.mo31797C(libraryComposeContentFragment);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C12977e(libraryComposeContentFragment, i12);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31750c(arguments, (InterfaceC21233l) objMo31795A, c25613qMo31819i);
            final InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(libraryComposeContentFragment.getLibraryViewModel().getLibraryPins(), c25613qMo31819i);
            final InterfaceC25623t0 interfaceC25623t0M16722g = C13012j.m16722g(libraryComposeContentFragment.getLibraryViewModel().getRecentItemsLiveResult(), c25613qMo31819i);
            final InterfaceC25623t0 interfaceC25623t0M16722g2 = C13012j.m16722g(libraryComposeContentFragment.getLibraryViewModel().getHeadersLiveResult(), c25613qMo31819i);
            final InterfaceC25623t0 interfaceC25623t0M16722g3 = C13012j.m16722g(libraryComposeContentFragment.getLibraryViewModel().getBannerProgressLiveResult(), c25613qMo31819i);
            final InterfaceC25623t0 interfaceC25623t0M16722g4 = C13012j.m16722g(((ActionBannerViewModel) libraryComposeContentFragment.f45622g.getValue()).getActionBannerLiveResult(), c25613qMo31819i);
            final InterfaceC25623t0 interfaceC25623t0M16722g5 = C13012j.m16722g(libraryComposeContentFragment.getLibraryViewModel().getTitlesLiveResult(), c25613qMo31819i);
            final InterfaceC25623t0 interfaceC25623t0M16722g6 = C13012j.m16722g(libraryComposeContentFragment.getLibraryViewModel().getLibraryStateLiveResult(), c25613qMo31819i);
            c25613qMo31819i.mo31810P(-93063723);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = C0558f.m1091f(new C5815t(interfaceC25623t0M16722g6, i13));
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            final InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A2;
            Object objM3855d = C2448C.m3855d(-93041428, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                C19412Y.f62180a.getClass();
                objM3855d = C19412Y.m25741j().m25678c(C19412Y.f62186g, Boolean.FALSE);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t0M28509b = C21844b.m28509b((InterfaceC4864g) objM3855d, Boolean.TRUE, c25613qMo31819i, 48);
            List list2 = (List) interfaceC25623t0M16722g.getValue();
            if (list2 != null) {
                list2.size();
            }
            ((List) interfaceC25623t0M28510c.getValue()).size();
            List list3 = (List) interfaceC25623t0M16722g2.getValue();
            if (list3 != null) {
                list3.size();
            }
            InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(libraryComposeContentFragment.getLibraryViewModel().getLibraryRefreshingState(), c25613qMo31819i);
            ((Boolean) interfaceC25623t0M28510c2.getValue()).getClass();
            c25613qMo31819i.mo31810P(-93000152);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C25506A0(0);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            final InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            C6924Z c6924zM9323a = C6930c0.m9323a(c25613qMo31819i);
            c25613qMo31819i.mo31810P(-92992008);
            boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC25623t0M16722g2) | c25613qMo31819i.mo31797C(libraryComposeContentFragment);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A4 == c26305a) {
                objMo31795A4 = new C12918i(interfaceC25623t0M16722g2, interfaceC25617r0, libraryComposeContentFragment, null);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            final C0683c0 c0683c0M1263b = C0676Y.m1263b(c6924zM9323a, (InterfaceC21239r) objMo31795A4, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-92973532);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC25623t0M28510c) | c25613qMo31819i.mo31797C(libraryComposeContentFragment);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A5 == c26305a) {
                objMo31795A5 = new C12919j(interfaceC25623t0M28510c, interfaceC25617r0, libraryComposeContentFragment, null);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            c25613qMo31819i.m31917Y(false);
            final C0683c0 c0683c0M1263b2 = C0676Y.m1263b(c6924zM9323a, (InterfaceC21239r) objMo31795A5, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-92955793);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(interfaceC25623t0M28510c) | c25613qMo31819i.mo31797C(libraryComposeContentFragment);
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (zMo31809O3 || objMo31795A6 == c26305a) {
                objMo31795A6 = new C3439i(libraryComposeContentFragment, 2, interfaceC25623t0M28510c);
                c25613qMo31819i.mo31830t(objMo31795A6);
            }
            final InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A6;
            Object objM3855d2 = C2448C.m3855d(-92937264, c25613qMo31819i, false);
            if (objM3855d2 == c26305a) {
                Boolean bool = (Boolean) interfaceC25623t0M28510c2.getValue();
                bool.getClass();
                objM3855d2 = C0558f.m1093h(bool);
                c25613qMo31819i.mo31830t(objM3855d2);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objM3855d2;
            c25613qMo31819i.m31917Y(false);
            Boolean bool2 = (Boolean) interfaceC25623t0M28510c2.getValue();
            bool2.getClass();
            c25613qMo31819i.mo31810P(-92934402);
            boolean zMo31809O4 = c25613qMo31819i.mo31809O(interfaceC25623t0M28510c2);
            Object objMo31795A7 = c25613qMo31819i.mo31795A();
            if (zMo31809O4 || objMo31795A7 == c26305a) {
                objMo31795A7 = new C2955H(interfaceC25623t0M28510c2, 5, interfaceC25623t0);
                c25613qMo31819i.mo31830t(objMo31795A7);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31750c(bool2, (InterfaceC21233l) objMo31795A7, c25613qMo31819i);
            boolean zBooleanValue = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
            c25613qMo31819i.mo31810P(-92929138);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(libraryComposeContentFragment);
            Object objMo31795A8 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A8 == c26305a) {
                objMo31795A8 = new C0687e0(libraryComposeContentFragment, 5);
                c25613qMo31819i.mo31830t(objMo31795A8);
            }
            c25613qMo31819i.m31917Y(false);
            C23394m c23394mM1886i = C1151k0.m1886i(zBooleanValue, (InterfaceC21222a) objMo31795A8, c25613qMo31819i);
            InterfaceC4864g interfaceC4864g = (InterfaceC4864g) c25613qMo31819i.mo31835y(C5068n.f17234m);
            Unit unit = Unit.f64582a;
            c25613qMo31819i.mo31810P(-92920910);
            boolean zMo31797C3 = c25613qMo31819i.mo31797C(interfaceC4864g) | c25613qMo31819i.mo31809O(c6924zM9323a);
            Object objMo31795A9 = c25613qMo31819i.mo31795A();
            if (zMo31797C3 || objMo31795A9 == c26305a) {
                mediaLibraryState = null;
                objMo31795A9 = new C12912c(interfaceC4864g, c6924zM9323a, null);
                c25613qMo31819i.mo31830t(objMo31795A9);
            } else {
                mediaLibraryState = null;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A9, c25613qMo31819i);
            ((List) interfaceC25623t0M28510c.getValue()).isEmpty();
            Objects.toString((LibraryState) interfaceC25623t0M16722g6.getValue());
            ((Boolean) interfaceC25623t0M28509b.getValue()).getClass();
            if (C0767v.m1394e().m26791a().isLoggedIn()) {
                C4777a.f15977a.getClass();
                C4777a.m7056j();
            }
            List list4 = (List) interfaceC25623t0M16722g.getValue();
            if (list4 != null) {
                list4.isEmpty();
            }
            MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
            if (mediaLibraryM15114d1 != null) {
                ((C10503a) mediaLibraryM15114d1).isReady();
            }
            if (((List) interfaceC25623t0M28510c.getValue()).isEmpty() && ((LibraryState) interfaceC25623t0M16722g6.getValue()) == LibraryState.NORMAL && !((Boolean) interfaceC25623t0M28509b.getValue()).booleanValue() && C0001b.m7g()) {
                C4777a.f15977a.getClass();
                if (C4777a.m7056j() && (list = (List) interfaceC25623t0M16722g.getValue()) != null && (!list.isEmpty()) && (mediaLibraryM15114d0 = C10503a.m15114d0()) != null && ((C10503a) mediaLibraryM15114d0).isReady()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            C12851a c12851a = (C12851a) interfaceC25623t0M16722g3.getValue();
            MediaLibrary mediaLibraryM15114d2 = C10503a.m15114d0();
            if (mediaLibraryM15114d2 != null) {
                mediaLibraryState = ((C10503a) mediaLibraryM15114d2).f38372h;
            }
            Objects.toString(c12851a);
            Objects.toString(mediaLibraryState);
            final C20704w c20704wM2927m = C1715f.m2927m(c25613qMo31819i);
            boolean z13 = !((Boolean) interfaceC25623t0M28510c2.getValue()).booleanValue() && ((LibraryState) interfaceC25623t0M16722g6.getValue()) == LibraryState.NORMAL;
            final boolean zM7345a = C5054I.m7345a(c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1529486548);
            C25519E1 c25519e1 = C5068n.f17224c;
            final int i14 = (int) ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36369a.invoke(EnumC7426c.f25137b, c25613qMo31819i, Integer.valueOf((int) r5)).f25133c;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-494547876);
            final int i15 = (int) ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36369a.invoke(EnumC7426c.lsm6, c25613qMo31819i, Integer.valueOf((int) r5)).f25133c;
            c25613qMo31819i.m31917Y(false);
            boolean z14 = libraryComposeContentFragment.isDownloadedMusicMode() && (libraryComposeContentFragment instanceof LibraryDownloadsComposeContentFragment);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM21556g = C17183j2.m21556g(c23394mM1886i, z13);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM21556g, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            final boolean z15 = z10;
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            C6157v.f20766a.getClass();
            C5559T0 c5559t0M8445e = C6157v.m8445e(zM7345a, 0.0f, c25613qMo31819i, C13449BR.showDescription, 2);
            InterfaceC6927b.a aVar3 = new InterfaceC6927b.a(12);
            C5584e.k kVar = C5584e.f18972a;
            C5584e.j jVarM8186g = C5584e.m8186g(((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36371c);
            InterfaceC4280i interfaceC4280iM2925k = C1715f.m2925k(C5550O0.m8150h(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, 0.0f, 2), c20704wM2927m, 0.0f, 6);
            c25613qMo31819i.mo31810P(911493628);
            boolean zMo31809O5 = c25613qMo31819i.mo31809O(interfaceC25623t0M16722g6) | c25613qMo31819i.mo31813c(zM7345a) | c25613qMo31819i.mo31797C(libraryComposeContentFragment) | c25613qMo31819i.mo31809O(interfaceC25623t0M16722g2) | c25613qMo31819i.mo31809O(c20704wM2927m) | c25613qMo31819i.mo31813c(z14) | c25613qMo31819i.mo31809O(interfaceC25623t0M16722g3) | c25613qMo31819i.mo31809O(interfaceC25623t0M16722g5) | c25613qMo31819i.mo31809O(interfaceC25623t0M16722g4) | c25613qMo31819i.mo31813c(z15) | c25613qMo31819i.mo31809O(interfaceC25623t0M28510c) | c25613qMo31819i.mo31815e(i15) | c25613qMo31819i.mo31809O(c0683c0M1263b2) | c25613qMo31819i.mo31809O(interfaceC21222a) | c25613qMo31819i.mo31809O(c0683c0M1263b) | c25613qMo31819i.mo31809O(interfaceC25623t0M16722g) | c25613qMo31819i.mo31815e(i14);
            Object objMo31795A10 = c25613qMo31819i.mo31795A();
            if (zMo31809O5 || objMo31795A10 == c26305a) {
                final boolean z16 = z14;
                objMo31795A10 = new InterfaceC21233l() { // from class: com.apple.android.music.library3.f
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        LibraryComposeContentFragment libraryComposeContentFragment2;
                        int i16;
                        int i17 = 2;
                        InterfaceC6912M LazyVerticalGrid = (InterfaceC6912M) obj;
                        int i18 = LibraryComposeContentFragment.f45610U;
                        C19981l.m26525g(LazyVerticalGrid, "$this$LazyVerticalGrid");
                        InterfaceC25617r0 interfaceC25617r1 = interfaceC25617r0;
                        interfaceC25617r1.mo31949f(0);
                        InterfaceC25623t0 interfaceC25623t1 = interfaceC25623t0M16722g6;
                        LibraryState libraryState = (LibraryState) interfaceC25623t1.getValue();
                        LibraryState libraryState2 = LibraryState.DOWNLOADED_MUSIC;
                        InterfaceC25623t0 interfaceC25623t2 = interfaceC25623t0M16722g2;
                        boolean z17 = zM7345a;
                        LibraryComposeContentFragment libraryComposeContentFragment3 = libraryComposeContentFragment;
                        if (libraryState != libraryState2 && !z17) {
                            interfaceC25617r1.mo31949f(interfaceC25617r1.mo31950p() + 1);
                            InterfaceC6912M.m9301c(LazyVerticalGrid, "library_title_key", new C1466o(6), new C1852h(-1817780112, libraryComposeContentFragment3.new C12913d(c20704wM2927m, interfaceC25623t2), true), 4);
                        } else if (z16 && !z17) {
                            interfaceC25617r1.mo31949f(interfaceC25617r1.mo31950p() + 1);
                            InterfaceC6912M.m9301c(LazyVerticalGrid, "library_title_key", new C5766C(i17), C12965a.f45780b, 4);
                        }
                        InterfaceC25623t0 interfaceC25623t3 = interfaceC25623t0M16722g3;
                        C12851a c12851a2 = (C12851a) interfaceC25623t3.getValue();
                        C1320c c1320c = new C1320c(libraryComposeContentFragment3, 4);
                        C2042A0 c2042a0 = new C2042A0(libraryComposeContentFragment3, 9);
                        Method enclosingMethod = C12947Q0.class.getEnclosingMethod();
                        if (enclosingMethod != null) {
                            enclosingMethod.getName();
                        }
                        if (c12851a2 != null) {
                            interfaceC25617r1.mo31949f(interfaceC25617r1.mo31950p() + 1);
                            InterfaceC6912M.m9301c(LazyVerticalGrid, "library_import_banner_progress_key", new C4767k(5), new C1852h(-795177701, new C12945P0(c1320c, c2042a0, c12851a2), true), 4);
                        }
                        C12851a c12851a3 = (C12851a) interfaceC25623t3.getValue();
                        C12783I c12783i = (C12783I) interfaceC25623t0M16722g5.getValue();
                        InterfaceC25623t0 interfaceC25623t4 = interfaceC25623t0M16722g4;
                        C4746e c4746e = (C4746e) interfaceC25623t4.getValue();
                        C6663x c6663x = new C6663x(libraryComposeContentFragment3, 1, interfaceC25623t4);
                        C10938U0 c10938u0 = new C10938U0(libraryComposeContentFragment3, 2, interfaceC25623t4);
                        C7544g c7544g = new C7544g(libraryComposeContentFragment3, 2, interfaceC25623t4);
                        libraryComposeContentFragment3.getClass();
                        if (c12851a3 == null && ((c12783i == null || !c12783i.f45289b) && libraryComposeContentFragment3.mo16648C1(c4746e))) {
                            InterfaceC6912M.m9301c(LazyVerticalGrid, "library_banner_action_banner_key", new C5602k(3), new C1852h(552551196, new C12943O0(c4746e, c6663x, c10938u0, c7544g), true), 4);
                            interfaceC25617r1.mo31949f(interfaceC25617r1.mo31950p() + 1);
                        }
                        interfaceC25617r1.mo31949f(interfaceC25617r1.mo31950p() + 1);
                        InterfaceC6912M.m9301c(LazyVerticalGrid, "library_tooltip", new C6620D(i17), new C1852h(-899970453, new LibraryComposeContentFragment.C12914e(libraryComposeContentFragment3, interfaceC25623t1, z15), true), 4);
                        LibraryState libraryState3 = (LibraryState) interfaceC25623t1.getValue();
                        LibraryState libraryState4 = LibraryState.LIBRARY_EDIT_CATEGORIES;
                        InterfaceC25623t0 interfaceC25623t5 = interfaceC25623t0M28510c;
                        if (libraryState3 != libraryState4 && !((List) interfaceC25623t5.getValue()).isEmpty()) {
                            interfaceC25617r1.mo31949f(interfaceC25617r1.mo31950p() + 1);
                        }
                        List list5 = (List) interfaceC25623t5.getValue();
                        LibraryState libraryState5 = (LibraryState) interfaceC25623t1.getValue();
                        if (libraryState5 == null) {
                            libraryState5 = LibraryState.NORMAL;
                        }
                        boolean zBooleanValue2 = ((Boolean) interfaceC25516D1.getValue()).booleanValue();
                        C5863F5 c5863f5 = new C5863F5(libraryComposeContentFragment3, 8);
                        if (libraryState5 == libraryState4 || list5.isEmpty()) {
                            libraryComposeContentFragment2 = libraryComposeContentFragment3;
                            i16 = -1942245546;
                        } else {
                            InterfaceC6912M.m9301c(LazyVerticalGrid, null, new C0620a(7), C12965a.f45781c, 5);
                            C4135x c4135x = new C4135x(2);
                            C12992j c12992j = new C12992j(i15);
                            int size = list5.size();
                            C13024o c13024o = new C13024o(c4135x, list5);
                            C13026p c13026p = new C13026p(c12992j, list5);
                            C13028q c13028q = new C13028q(list5, 0);
                            C13030r c13030r = new C13030r(list5, c0683c0M1263b2, libraryComposeContentFragment3, c5863f5, interfaceC21222a, zBooleanValue2, list5);
                            libraryComposeContentFragment2 = libraryComposeContentFragment3;
                            i16 = -1942245546;
                            LazyVerticalGrid.mo9303h(size, c13024o, c13026p, c13028q, new C1852h(-1942245546, c13030r, true));
                            if (!list5.isEmpty()) {
                                InterfaceC6912M.m9301c(LazyVerticalGrid, null, new C4391x(6), C12965a.f45782d, 5);
                            }
                        }
                        List list6 = (List) interfaceC25623t2.getValue();
                        if (list6 != null) {
                            list6.size();
                        }
                        List list7 = (List) interfaceC25623t2.getValue();
                        List list8 = C10085x.f36819a;
                        if (list7 == null) {
                            list7 = list8;
                        }
                        LibraryState libraryState6 = (LibraryState) interfaceC25623t1.getValue();
                        C10979g c10979g = new C10979g(libraryComposeContentFragment2, 1);
                        C0683c0 reorderableLazyGridState = c0683c0M1263b;
                        C19981l.m26525g(reorderableLazyGridState, "reorderableLazyGridState");
                        Method enclosingMethod2 = C12960X0.class.getEnclosingMethod();
                        if (enclosingMethod2 != null) {
                            enclosingMethod2.getName();
                        }
                        list7.size();
                        LazyVerticalGrid.mo9303h(list7.size(), new C12948R0(new C7622y(1), list7), new C12950S0(new C12955V(0), 0, list7), new C12952T0(list7, 0), new C1852h(i16, new C12954U0(list7, reorderableLazyGridState, libraryState6, c10979g), true));
                        List list9 = (List) interfaceC25623t0M16722g.getValue();
                        if (list9 != null) {
                            list8 = list9;
                        }
                        String strMo16647B1 = libraryComposeContentFragment2.mo16647B1();
                        LibraryState libraryState7 = (LibraryState) interfaceC25623t1.getValue();
                        LibraryViewModel libraryViewModel = libraryComposeContentFragment2.getLibraryViewModel();
                        C12989i c12989i = new C12989i(libraryComposeContentFragment2, interfaceC25623t1);
                        C6108o c6108o = new C6108o(libraryComposeContentFragment2);
                        C19981l.m26525g(libraryViewModel, "libraryViewModel");
                        if (libraryState7 != libraryState4) {
                            InterfaceC6912M.m9301c(LazyVerticalGrid, "library_section_bottom_margin_key", new C5820y(1), C12968b.f45795a, 4);
                            if (!list8.isEmpty()) {
                                InterfaceC6912M.m9301c(LazyVerticalGrid, "recently_added_title_key", new C4601c(2), new C1852h(-323354077, new C12970b1(strMo16647B1), true), 4);
                                LazyVerticalGrid.mo9303h(list8.size(), new C12962Y0(new C12951T(0), list8), new C12964Z0(new C12953U(i14), list8), new C1988L(list8, 3), new C1852h(i16, new C12967a1(list8, libraryViewModel, c12989i, c6108o), true));
                            }
                        }
                        return Unit.f64582a;
                    }
                };
                z11 = zM7345a;
                z12 = z16;
                c25613q = c25613qMo31819i;
                c25613q.mo31830t(objMo31795A10);
            } else {
                c25613q = c25613qMo31819i;
                z12 = z14;
                z11 = zM7345a;
            }
            c25613q.m31917Y(false);
            C6936h.m9324a(aVar3, interfaceC4280iM2925k, c6924zM9323a, c5559t0M8445e, null, jVarM8186g, null, false, null, (InterfaceC21233l) objMo31795A10, c25613q, 0, 944);
            C25545P0 c25545p0Mo31680b = C5068n.f17223b.mo31680b(c20704wM2927m);
            C12915f c12915f = new C12915f(z12, z11, c6924zM9323a, this, interfaceC25623t0M16722g2);
            libraryComposeContentFragment = this;
            C25520F.m31681a(c25545p0Mo31680b, C1853i.m3073c(-755712161, true, c12915f, c25613q), c25613q, 56);
            InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14521b);
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            C23389h.m29686b(((Boolean) interfaceC25623t0.getValue()).booleanValue(), c23394mM1886i, C5646y1.m8249c(interfaceC4280iMo8226a, new C5648z0(C5640w1.a.m8242c(c25613q).f19119l, 16)), 0L, 0L, c25613q, 64);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.library3.g
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i16 = LibraryComposeContentFragment.f45610U;
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    this.f45855a.m16652w1((InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: x1 */
    public final void m16653x1(final String str, final List<? extends LibrarySections> list, final C20704w c20704w, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(402930778);
        int i11 = i10 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31797C(list) ? 32 : 16) | (c25613qMo31819i.mo31809O(c20704w) ? 256 : 128) | (c25613qMo31819i.mo31797C(this) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            C0953M.m1662c(C5589f1.m8195f(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.top_level_page_title_top_margin)), c25613qMo31819i);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(aVar, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i);
            long j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z;
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(aVar, "library_header", c25613qMo31819i);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C23995S5.m30325b(str, interfaceC4280iM19296b.mo6436d1(new C5642x0(1.0f, true)), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, i11 & 14, 0, 131064);
            c25613q = c25613qMo31819i;
            C25520F.m31681a(C5068n.f17223b.mo31680b(c20704w), C1853i.m3073c(-1238371584, true, new C12920k(list), c25613q), c25613q, 56);
            c25613q.m31917Y(true);
            C0953M.m1662c(C5589f1.m8195f(aVar, C0953M.m1665f(c25613q, R.dimen.top_level_page_title_bottom_margin)), c25613q);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, list, c20704w, i10) { // from class: com.apple.android.music.library3.k

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f45879b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ List f45880c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C20704w f45881d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    ((Integer) obj2).getClass();
                    int i12 = LibraryComposeContentFragment.f45610U;
                    int iM16738m = C13017o.m16738m(1);
                    this.f45878a.m16653x1(this.f45879b, this.f45880c, this.f45881d, interfaceC25604n2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: y */
    public final InterfaceC4124r0 mo16596y() {
        return this.f45612L;
    }

    /* JADX INFO: renamed from: y1 */
    public final void m16654y1(final C12889G c12889g, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        boolean z10;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(787050451);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c12889g) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14533n, c25613qMo31819i, 54);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            if (c12889g.f45566b) {
                c25613qMo31819i.mo31810P(-1046802710);
                C24218w3.m30445d(C3300f.m5179f(C5589f1.m8194e(C5550O0.m8149g(aVar, 80, C0953M.m1665f(c25613qMo31819i, R.dimen.smaller_margin_8)), 1.0f), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36229e), C23396a.m29690a(c25613qMo31819i, R.color.label_color), C23396a.m29690a(c25613qMo31819i, R.color.primary_fill_color), 0, 0, c25613qMo31819i, 24576, 8);
                c25613qMo31819i = c25613qMo31819i;
                c25613qMo31819i.m31917Y(false);
                z10 = false;
            } else {
                c25613qMo31819i.mo31810P(-1046196412);
                InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C5589f1.m8194e(C5550O0.m8149g(aVar, 80, C0953M.m1665f(c25613qMo31819i, R.dimen.smaller_margin_8)), 1.0f), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36229e);
                long jM29690a = C23396a.m29690a(c25613qMo31819i, R.color.label_color);
                long jM29690a2 = C23396a.m29690a(c25613qMo31819i, R.color.primary_fill_color);
                float f10 = 0;
                c25613qMo31819i.mo31810P(1490287353);
                boolean z11 = (i11 & 14) == 4;
                Object objMo31795A = c25613qMo31819i.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (z11 || objMo31795A == c26305a) {
                    objMo31795A = new C5811p(c12889g, 3);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
                Object objM3855d = C2448C.m3855d(1490293890, c25613qMo31819i, false);
                if (objM3855d == c26305a) {
                    objM3855d = new C5825A2(4);
                    c25613qMo31819i.mo31830t(objM3855d);
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objM3855d;
                c25613qMo31819i.m31917Y(false);
                z10 = false;
                C24218w3.m30444c(interfaceC21222a, interfaceC4280iM5179f, jM29690a, jM29690a2, 0, f10, interfaceC21233l, c25613qMo31819i, 1769472);
                c25613qMo31819i.m31917Y(false);
            }
            C0953M.m1662c(C5589f1.m8195f(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding)), c25613qMo31819i);
            c25613qMo31819i.mo31810P(1490299836);
            String str = c12889g.f45567c;
            if (str != null) {
                C25613q c25613q = c25613qMo31819i;
                C23995S5.m30325b(str, null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36240D.m24823d(c25613qMo31819i), c25613q, 0, 0, 130042);
                c25613qMo31819i = c25613q;
            }
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.library3.d
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i12 = LibraryComposeContentFragment.f45610U;
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    this.f45811a.m16654y1(c12889g, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: z1 */
    public C11950t0 mo16655z1(boolean z10) {
        return new C12922m(z10, requireContext(), getViewLifecycleOwner(), getLibraryViewModel());
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12916g implements InterfaceC25546Q {
        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12917h implements InterfaceC25546Q {
        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
        }
    }
}
