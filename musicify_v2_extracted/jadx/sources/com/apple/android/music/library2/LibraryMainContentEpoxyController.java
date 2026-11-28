package com.apple.android.music.library2;

import I3.C1283d;
import J3.C1334e;
import J3.C1336f;
import J3.C1344j;
import J3.C1346k;
import J4.C1431m1;
import J4.C1480w1;
import J4.C1486x2;
import J4.X3;
import O.C1760l;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.util.LruCache;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.p0;
import com.airbnb.epoxy.q0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C3589f0;
import com.apple.android.music.C3613k0;
import com.apple.android.music.C3830n;
import com.apple.android.music.C4035q0;
import com.apple.android.music.F0;
import com.apple.android.music.InterfaceC3586e0;
import com.apple.android.music.J0;
import com.apple.android.music.O0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.activity.ViewOnClickListenerC3439e;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.common.recyclerview.Typed5EpoxyController;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.w1;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5263g;
import p020ai.InterfaceC2824d;
import p202ja.Y;
import p338q8.AbstractC6042o6;
import p338q8.AbstractC6229z7;
import p338q8.Oe;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 l26\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001:\u0001mB7\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013JM\u0010\u001a\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0014¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b&\u0010'J\u001f\u0010,\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J'\u00101\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020%H\u0002¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u00020\u00192\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b3\u00104J?\u0010<\u001a\u00020\u00192\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u0002072\b\u00109\u001a\u0004\u0018\u00010\u001e2\b\u0010:\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b<\u0010=R\u001a\u0010\t\u001a\u00020\b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\t\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\u000b\u001a\u00020\n8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000b\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010\r\u001a\u00020\f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\r\u0010D\u001a\u0004\bE\u0010FR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010GR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010HR$\u0010J\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR*\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001b\u0010d\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010#R\u0016\u0010e\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010RR,\u0010j\u001a\u001a\u0012\u0004\u0012\u00020g\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0i0h0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010k¨\u0006p²\u0006\f\u0010o\u001a\u00020n8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;", "Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController;", "Lcom/apple/android/music/library2/I;", "", "Lcom/apple/android/music/library/model/LibrarySections;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/music/library2/a;", "LQ7/e;", "Le/i;", "context", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "Lcom/apple/android/music/library2/LibraryViewModel;", "viewModel", "Lcom/apple/android/music/common/banner/ActionBannerViewModel;", "actionBannerViewModel", "LN8/q;", "metricsProvider", "<init>", "(Le/i;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/common/banner/ActionBannerViewModel;LN8/q;)V", "titles", "displayHeaders", "recentItems", "bannerProgress", "actionBanner", "", "buildModels", "(Lcom/apple/android/music/library2/I;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/library2/a;LQ7/e;)V", "buildPageTitleModel", "(Lcom/apple/android/music/library2/I;)V", "", "getRecentsSectionTitle", "()Ljava/lang/String;", "Lcom/apple/android/music/common/t0;", "createViewController", "()Lcom/apple/android/music/common/t0;", "banner", "", "shouldShowActionBanner", "(LQ7/e;)Z", "Lcom/apple/android/music/k0;", "model", "Landroid/view/View;", "clickedView", "onLinkClicked", "(Lcom/apple/android/music/k0;Landroid/view/View;)V", "Landroid/widget/CompoundButton;", "checkedView", "isChecked", "onLinkChecked", "(Lcom/apple/android/music/k0;Landroid/widget/CompoundButton;Z)V", "buildBannerModel", "(LQ7/e;)V", "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;", "targetType", "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;", "actionType", "targetId", "actionContext", SearchEvent.SEARCH_URL, "logMetricsClickEvent", "(Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Le/i;", "getContext", "()Le/i;", "Landroidx/lifecycle/C;", "getViewLifecycleOwner", "()Landroidx/lifecycle/C;", "Lcom/apple/android/music/library2/LibraryViewModel;", "getViewModel", "()Lcom/apple/android/music/library2/LibraryViewModel;", "Lcom/apple/android/music/common/banner/ActionBannerViewModel;", "LN8/q;", "Landroidx/recyclerview/widget/p;", "itemTouchHelper", "Landroidx/recyclerview/widget/p;", "getItemTouchHelper", "()Landroidx/recyclerview/widget/p;", "setItemTouchHelper", "(Landroidx/recyclerview/widget/p;)V", "", "numModelsBeforeLibrarySections", "I", "getNumModelsBeforeLibrarySections", "()I", "setNumModelsBeforeLibrarySections", "(I)V", "Lkotlin/Function0;", "retryLibraryLoad", "Loi/a;", "getRetryLibraryLoad", "()Loi/a;", "setRetryLibraryLoad", "(Loi/a;)V", "Lq8/W2;", "bindingComp", "Lq8/W2;", "viewCtrl$delegate", "Lai/k;", "getViewCtrl", "viewCtrl", "numChecked", "Landroid/util/LruCache;", "", "Landroidx/lifecycle/MutableLiveData;", "", "liveImageUrlsMap", "Landroid/util/LruCache;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "Lcom/apple/android/music/common/ActivityViewModel;", "activityViewModel", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class LibraryMainContentEpoxyController extends Typed5EpoxyController<I, List<? extends LibrarySections>, List<? extends MediaEntity>, C3643a, Q7.e> {
    public static final int $stable = 8;
    private static final String TAG = "LibraryMainContentEpoxyController";
    private final ActionBannerViewModel actionBannerViewModel;
    private final W2 bindingComp;
    private final p089e.i context;
    private androidx.recyclerview.widget.p itemTouchHelper;
    private final LruCache<Long, MutableLiveData<String[]>> liveImageUrlsMap;
    private final N8.q metricsProvider;
    private int numChecked;
    private int numModelsBeforeLibrarySections;
    private p308oi.a<Unit> retryLibraryLoad;

    /* JADX INFO: renamed from: viewCtrl$delegate, reason: from kotlin metadata */
    private final p020ai.k viewCtrl;
    private final androidx.lifecycle.C viewLifecycleOwner;
    private final LibraryViewModel viewModel;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f44097b;

        static {
            int[] iArr = new int[LibrarySections.values().length];
            try {
                iArr[LibrarySections.DOWNLOADED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LibrarySections.SHOWS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f44096a = iArr;
            int[] iArr2 = new int[Q7.e.a.values().length];
            try {
                iArr2[Q7.e.a.MLI_INITIATE_IMPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Q7.e.a.MLI_PROGRESS_INDICATOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Q7.e.a.MLI_CONNECTIVITY.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Q7.e.a.MLI_COMPLETION.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f44097b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f44098a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p089e.i iVar) {
            super(0);
            this.f44098a = iVar;
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            return this.f44098a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f44099a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p089e.i iVar) {
            super(0);
            this.f44099a = iVar;
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return this.f44099a.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f44100a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p089e.i iVar) {
            super(0);
            this.f44100a = iVar;
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return this.f44100a.getDefaultViewModelCreationExtras();
        }
    }

    public /* synthetic */ LibraryMainContentEpoxyController(p089e.i iVar, androidx.lifecycle.C c10, LibraryViewModel libraryViewModel, ActionBannerViewModel actionBannerViewModel, N8.q qVar, int i10, C5263g c5263g) {
        this(iVar, c10, libraryViewModel, (i10 & 8) != 0 ? null : actionBannerViewModel, (i10 & 16) != 0 ? null : qVar);
    }

    private final void buildBannerModel(Q7.e banner) {
        Q7.e.a aVar = banner != null ? banner.f15698a : null;
        int i10 = aVar == null ? -1 : b.f44097b[aVar.ordinal()];
        if (i10 == 1) {
            C3830n c3830n = new C3830n();
            c3830n.r(Integer.valueOf(R.id.mli_pre_transfer_banner));
            float dimension = this.context.getResources().getDimension(R.dimen.endMargin);
            c3830n.t();
            c3830n.f45550k = dimension;
            float dimension2 = this.context.getResources().getDimension(R.dimen.tooltip_symbol_height);
            c3830n.t();
            c3830n.l = dimension2;
            float dimension3 = this.context.getResources().getDimension(R.dimen.tooltip_symbol_height);
            c3830n.t();
            c3830n.f45551x = dimension3;
            Drawable drawable = this.context.getDrawable(banner.f15700c);
            c3830n.t();
            c3830n.f45552y = drawable;
            Integer numValueOf = Integer.valueOf(this.context.getColor(R.color.color_primary));
            c3830n.t();
            c3830n.f45544H = numValueOf;
            c3830n.t();
            c3830n.f45545L = banner.f15699b;
            c3830n.t();
            c3830n.f45546M = banner.f15701d;
            c3830n.t();
            c3830n.f45547Q = banner.f15702e;
            C1486x2 c1486x2 = new C1486x2(banner, this);
            c3830n.t();
            c3830n.f45548T = new q0(c1486x2);
            Nd.j jVar = new Nd.j(this, banner);
            c3830n.t();
            c3830n.f45549U = new q0(jVar);
            c3830n.f37599h = new A.e(5);
            add(c3830n);
            return;
        }
        int i11 = R.color.transfer_progress_bar;
        if (i10 == 2) {
            O0 o10 = new O0();
            o10.r(Integer.valueOf(R.id.mli_progress_indicator));
            float dimension4 = this.context.getResources().getDimension(R.dimen.endMargin);
            o10.t();
            o10.f38134k = dimension4;
            String str = banner.f15699b;
            o10.t();
            o10.l = str;
            o10.t();
            Float f10 = banner.f15703f;
            o10.f38135x = f10;
            if (f10 != null) {
                if (f10.floatValue() > 0.0f) {
                    i11 = R.color.label_color;
                }
                o10.t();
                o10.f38136y = i11;
            }
            o10.f37599h = new C1334e();
            add(o10);
            return;
        }
        if (i10 == 3) {
            J0 j10 = new J0();
            j10.r(Integer.valueOf(R.id.mli_offline_indicator));
            float dimension5 = this.context.getResources().getDimension(R.dimen.endMargin);
            j10.t();
            j10.f38026k = dimension5;
            String str2 = banner.f15699b;
            j10.t();
            j10.l = str2;
            j10.t();
            j10.f38027x = banner.f15701d;
            j10.t();
            j10.f38028y = R.color.transfer_progress_bar;
            j10.f37599h = new C1336f();
            add(j10);
            return;
        }
        if (i10 != 4) {
            Objects.toString(banner != null ? banner.f15698a : null);
            return;
        }
        com.apple.android.music.M m10 = new com.apple.android.music.M();
        m10.r(Integer.valueOf(R.id.mli_completion_banner));
        float dimension6 = this.context.getResources().getDimension(R.dimen.endMargin);
        m10.t();
        m10.f38080k = dimension6;
        String str3 = banner.f15699b;
        m10.t();
        m10.l = str3;
        m10.t();
        m10.f38081x = banner.f15701d;
        m10.t();
        m10.f38082y = banner.f15702e;
        X3 x10 = new X3(banner, this);
        m10.t();
        m10.f38078H = new q0(x10);
        J4.J0 j11 = new J4.J0(banner, this);
        m10.t();
        m10.f38079L = new q0(j11);
        m10.f37599h = new C1344j();
        add(m10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildBannerModel$lambda$36$lambda$33(Q7.e eVar, LibraryMainContentEpoxyController libraryMainContentEpoxyController, C3830n c3830n, AbstractC3235l.a aVar, View view, int i10) {
        p308oi.a<Unit> aVar2 = eVar.f15704g;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        libraryMainContentEpoxyController.logMetricsClickEvent(ClickEvent.ClickTargetType.banner, ClickEvent.ClickActionType.NAVIGATE, "GetStarted", "mli_start", eVar.f15707j);
        ActionBannerViewModel actionBannerViewModel = libraryMainContentEpoxyController.actionBannerViewModel;
        if (actionBannerViewModel != null) {
            actionBannerViewModel.dismissBanner();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildBannerModel$lambda$36$lambda$34(LibraryMainContentEpoxyController libraryMainContentEpoxyController, Q7.e eVar, C3830n c3830n, AbstractC3235l.a aVar, View view, int i10) {
        logMetricsClickEvent$default(libraryMainContentEpoxyController, ClickEvent.ClickTargetType.banner, ClickEvent.ClickActionType.DISMISS, "Close", "mli_start", null, 16, null);
        p308oi.a<Unit> aVar2 = eVar.f15705h;
        if (aVar2 != null) {
            aVar2.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildBannerModel$lambda$45$lambda$42(Q7.e eVar, LibraryMainContentEpoxyController libraryMainContentEpoxyController, com.apple.android.music.M m10, AbstractC3235l.a aVar, View view, int i10) {
        p308oi.a<Unit> aVar2 = eVar.f15704g;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        logMetricsClickEvent$default(libraryMainContentEpoxyController, ClickEvent.ClickTargetType.banner, ClickEvent.ClickActionType.DISMISS, eVar.f15706i, eVar.f15708k, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildBannerModel$lambda$45$lambda$43(Q7.e eVar, LibraryMainContentEpoxyController libraryMainContentEpoxyController, com.apple.android.music.M m10, AbstractC3235l.a aVar, View view, int i10) {
        p308oi.a<Unit> aVar2 = eVar.f15705h;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        logMetricsClickEvent$default(libraryMainContentEpoxyController, ClickEvent.ClickTargetType.banner, ClickEvent.ClickActionType.DISMISS, "Close", eVar.f15708k, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$14$lambda$13$lambda$11(final LibraryMainContentEpoxyController libraryMainContentEpoxyController, final C3613k0 c3613k0, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        AbstractC6229z7 abstractC6229z7 = viewDataBinding instanceof AbstractC6229z7 ? (AbstractC6229z7) viewDataBinding : null;
        if (abstractC6229z7 != null) {
            abstractC6229z7.f74036Y.setOnTouchListener(new View.OnTouchListener() { // from class: com.apple.android.music.library2.i
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return LibraryMainContentEpoxyController.buildModels$lambda$14$lambda$13$lambda$11$lambda$10$lambda$9(this.f44257a, c3613k0, view, motionEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildModels$lambda$14$lambda$13$lambda$11$lambda$10$lambda$9(LibraryMainContentEpoxyController libraryMainContentEpoxyController, C3613k0 c3613k0, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return true;
        }
        com.airbnb.epoxy.J jB = libraryMainContentEpoxyController.getAdapter().f37487f.f37491a.b(c3613k0.f37592a);
        if (jB == null) {
            Objects.toString(c3613k0.l);
            return true;
        }
        androidx.recyclerview.widget.p pVar = libraryMainContentEpoxyController.itemTouchHelper;
        if (pVar == null) {
            return true;
        }
        pVar.t(jB);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$14$lambda$13$lambda$7(LibraryMainContentEpoxyController libraryMainContentEpoxyController, C3613k0 c3613k0, AbstractC3235l.a aVar, View view, int i10) {
        kotlin.jvm.internal.l.d(c3613k0);
        kotlin.jvm.internal.l.d(view);
        libraryMainContentEpoxyController.onLinkClicked(c3613k0, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$14$lambda$13$lambda$8(LibraryMainContentEpoxyController libraryMainContentEpoxyController, C3613k0 c3613k0, AbstractC3235l.a aVar, CompoundButton compoundButton, boolean z10, int i10) {
        kotlin.jvm.internal.l.d(c3613k0);
        kotlin.jvm.internal.l.d(compoundButton);
        libraryMainContentEpoxyController.onLinkChecked(c3613k0, compoundButton, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$24$lambda$23$lambda$22(final MediaEntity mediaEntity, final LibraryMainContentEpoxyController libraryMainContentEpoxyController, MutableLiveData mutableLiveData, w1 w1Var, AbstractC3235l.a aVar, final int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        Oe oe2 = viewDataBinding instanceof Oe ? (Oe) viewDataBinding : null;
        if (oe2 != null) {
            if (mediaEntity.getPersistentId() != null) {
                oe2.g0(libraryMainContentEpoxyController.viewLifecycleOwner);
                CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, false);
                if (collectionItemView != null) {
                    com.apple.android.music.common.N.INSTANCE.w(new DelegatingCollectionItemView(collectionItemView, mutableLiveData, false, 4, null));
                }
            }
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.library2.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LibraryMainContentEpoxyController.buildModels$lambda$24$lambda$23$lambda$22$lambda$21$lambda$19(this.f44251a, mediaEntity, i10, view);
                }
            };
            ConstraintLayout constraintLayout = oe2.f70769a0;
            constraintLayout.setOnClickListener(onClickListener);
            constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.library2.h
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return LibraryMainContentEpoxyController.buildModels$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20(this.f44254a, mediaEntity, i10, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$24$lambda$23$lambda$22$lambda$21$lambda$19(LibraryMainContentEpoxyController libraryMainContentEpoxyController, MediaEntity mediaEntity, int i10, View view) {
        C3492t0 viewCtrl = libraryMainContentEpoxyController.getViewCtrl();
        kotlin.jvm.internal.l.d(view);
        viewCtrl.j(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildModels$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20(LibraryMainContentEpoxyController libraryMainContentEpoxyController, MediaEntity mediaEntity, int i10, View view) {
        if (LibraryStateInterpretor.generateState(libraryMainContentEpoxyController.viewModel.getCurrentLibraryState()).isAddMusicMode()) {
            return false;
        }
        C3492t0 viewCtrl = libraryMainContentEpoxyController.getViewCtrl();
        kotlin.jvm.internal.l.d(view);
        return viewCtrl.q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$4$lambda$1(LibraryMainContentEpoxyController libraryMainContentEpoxyController, C4035q0 c4035q0, AbstractC3235l.a aVar, View view, int i10) {
        p308oi.a<Unit> aVar2 = libraryMainContentEpoxyController.retryLibraryLoad;
        if (aVar2 != null) {
            aVar2.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$4$lambda$2(LibraryMainContentEpoxyController libraryMainContentEpoxyController, C4035q0 c4035q0, AbstractC3235l.a aVar, View view, int i10) {
        libraryMainContentEpoxyController.viewModel.setIgnoreAllLibraryImportUpdates(true);
        libraryMainContentEpoxyController.viewModel.notifyProgressBannerChanged(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildPageTitleModel$lambda$31$lambda$30(LibraryMainContentEpoxyController libraryMainContentEpoxyController, InterfaceC3586e0 interfaceC3586e0, C3589f0 c3589f0, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        AbstractC6042o6 abstractC6042o6 = viewDataBinding instanceof AbstractC6042o6 ? (AbstractC6042o6) viewDataBinding : null;
        if (abstractC6042o6 != null) {
            abstractC6042o6.f73117a0.setOnClickListener(new ViewOnClickListenerC3439e(libraryMainContentEpoxyController, 1, interfaceC3586e0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildPageTitleModel$lambda$31$lambda$30$lambda$29$lambda$28(LibraryMainContentEpoxyController libraryMainContentEpoxyController, InterfaceC3586e0 interfaceC3586e0, View view) {
        I value = libraryMainContentEpoxyController.viewModel.getTitlesLiveResult().getValue();
        if (value != null) {
            boolean z10 = value.f44062b;
            if (z10) {
                LibraryViewModel.commitChangesToLibrarySections$default(libraryMainContentEpoxyController.viewModel, null, 1, null);
            }
            LibraryViewModel.notifyModeChanged$default(libraryMainContentEpoxyController.viewModel, !z10, false, false, false, 8, null);
            return;
        }
        LibraryViewModel libraryViewModel = libraryMainContentEpoxyController.viewModel;
        LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(LibraryState.NORMAL);
        kotlin.jvm.internal.l.f(stateGenerateState, "generateState(...)");
        libraryViewModel.notifyModeChanged(stateGenerateState);
    }

    private final C3492t0 getViewCtrl() {
        return (C3492t0) this.viewCtrl.getValue();
    }

    private final void logMetricsClickEvent(ClickEvent.ClickTargetType targetType, ClickEvent.ClickActionType actionType, String targetId, String actionContext, String actionUrl) {
        N8.q qVar = this.metricsProvider;
        if (qVar != null) {
            com.apple.android.music.metrics.c.h(qVar, targetType, actionType, targetId, actionUrl, null, null, null, actionContext, null, 512);
        }
    }

    public static /* synthetic */ void logMetricsClickEvent$default(LibraryMainContentEpoxyController libraryMainContentEpoxyController, ClickEvent.ClickTargetType clickTargetType, ClickEvent.ClickActionType clickActionType, String str, String str2, String str3, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logMetricsClickEvent");
        }
        if ((i10 & 16) != 0) {
            str3 = null;
        }
        libraryMainContentEpoxyController.logMetricsClickEvent(clickTargetType, clickActionType, str, str2, str3);
    }

    private final void onLinkChecked(C3613k0 model, CompoundButton checkedView, boolean isChecked) {
        Context context;
        if (this.numChecked > 1 || isChecked) {
            model.l.setEnabled(isChecked);
            this.viewModel.refreshHeaders();
            if (model.l == LibrarySections.DOWNLOADED) {
                Y.s();
                return;
            }
            return;
        }
        checkedView.setChecked(true);
        Context context2 = checkedView.getContext();
        ContextThemeWrapper contextThemeWrapper = context2 instanceof ContextThemeWrapper ? (ContextThemeWrapper) context2 : null;
        if (contextThemeWrapper == null || (context = contextThemeWrapper.getBaseContext()) == null) {
            context = checkedView.getContext();
        }
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(context);
        aVar.a(R.string.library_sections_none_selected_error_msg);
        aVar.setPositiveButton(R.string.ok, null).d();
    }

    private final void onLinkClicked(C3613k0 model, View clickedView) {
        LibraryState currentLibraryState = this.viewModel.getCurrentLibraryState();
        if (currentLibraryState == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            if (this.numChecked <= 1 && model.l.isEnabled()) {
                androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(clickedView.getContext());
                aVar.a(R.string.library_sections_none_selected_error_msg);
                aVar.setPositiveButton(R.string.ok, null).d();
                return;
            } else {
                LibrarySections librarySections = model.l;
                librarySections.setEnabled(!librarySections.isEnabled());
                this.viewModel.refreshHeaders();
                if (model.l == LibrarySections.DOWNLOADED) {
                    Y.s();
                    return;
                }
                return;
            }
        }
        Bundle bundle = new Bundle();
        LibrarySections librarySections2 = model.l;
        int i10 = librarySections2 == null ? -1 : b.f44096a[librarySections2.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                bundle.putInt("intent_destination_id", R.id.library_details_fragment);
                bundle.putBoolean("intent_key_library_downloaded_music", currentLibraryState == LibraryState.DOWNLOADED_MUSIC || currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC);
            } else {
                bundle.putInt("intent_destination_id", R.id.library_show_details_fragment);
                bundle.putBoolean("intent_key_library_downloaded_music", currentLibraryState == LibraryState.DOWNLOADED_MUSIC || currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC);
            }
        } else {
            bundle.putInt("intent_destination_id", R.id.action_library_download);
            bundle.putBoolean("intent_key_library_downloaded_music", true);
            if (!this.viewModel.isDownloadedMusicMode()) {
                p089e.i iVar = this.context;
                onLinkClicked$lambda$32(new d0(kotlin.jvm.internal.G.f62970a.b(ActivityViewModel.class), new d(iVar), new c(iVar), new e(iVar))).notifyEvent(70, Boolean.TRUE);
            }
        }
        bundle.putString("intent_key_library_detail_title", clickedView.getContext().getString(model.l.getTitleResourceId()));
        bundle.putInt("intent_key_library_detail_pagetype_position", model.l.getPosition());
        if (currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST || currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
            bundle.putBoolean("intent_key_library_add_music", true);
            bundle.putInt("intent_key_playlist_track_count", getViewCtrl().f41696c);
        } else {
            com.apple.android.music.metrics.b.C(clickedView.getContext(), new CommonHeaderCollectionItem(clickedView.getContext().getString(model.l.getTitleResourceId())));
        }
        M9.p.p(O4.Q.a(clickedView), bundle.getInt("intent_destination_id", R.id.destination_none), bundle, null, null, 12);
    }

    private static final ActivityViewModel onLinkClicked$lambda$32(p020ai.k<? extends ActivityViewModel> kVar) {
        return kVar.getValue();
    }

    public void buildPageTitleModel(I titles) {
        C3589f0 c3589f0 = new C3589f0();
        c3589f0.p("header");
        String string = null;
        String str = titles != null ? titles.f44061a : null;
        c3589f0.t();
        c3589f0.f43096x = str;
        if (titles != null && F9.o.t()) {
            if (titles.f44064d || titles.f44062b) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                string = AppleMusicApplication.a.a().getString(R.string.library_edit_done);
            } else if (!titles.f44063c) {
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                string = AppleMusicApplication.a.a().getString(R.string.headers_edit);
            }
        }
        c3589f0.t();
        c3589f0.f43097y = string;
        c3589f0.f37599h = new C1346k();
        C3652j c3652j = new C3652j(this, c3589f0);
        c3589f0.t();
        c3589f0.f43095k = c3652j;
        add(c3589f0);
    }

    public C3492t0 createViewController() {
        return new C3655m(this.context, this.viewLifecycleOwner, this.viewModel);
    }

    public final p089e.i getContext() {
        return this.context;
    }

    public final androidx.recyclerview.widget.p getItemTouchHelper() {
        return this.itemTouchHelper;
    }

    public final int getNumModelsBeforeLibrarySections() {
        return this.numModelsBeforeLibrarySections;
    }

    public String getRecentsSectionTitle() {
        String string = this.context.getString(R.string.recently_added);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return string;
    }

    public final p308oi.a<Unit> getRetryLibraryLoad() {
        return this.retryLibraryLoad;
    }

    public final androidx.lifecycle.C getViewLifecycleOwner() {
        return this.viewLifecycleOwner;
    }

    public final LibraryViewModel getViewModel() {
        return this.viewModel;
    }

    public final void setItemTouchHelper(androidx.recyclerview.widget.p pVar) {
        this.itemTouchHelper = pVar;
    }

    public final void setNumModelsBeforeLibrarySections(int i10) {
        this.numModelsBeforeLibrarySections = i10;
    }

    public final void setRetryLibraryLoad(p308oi.a<Unit> aVar) {
        this.retryLibraryLoad = aVar;
    }

    public boolean shouldShowActionBanner(Q7.e banner) {
        Q7.e.a aVar = banner != null ? banner.f15698a : null;
        int i10 = aVar == null ? -1 : b.f44097b[aVar.ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LibraryMainContentEpoxyController(p089e.i context, androidx.lifecycle.C viewLifecycleOwner, LibraryViewModel viewModel, ActionBannerViewModel actionBannerViewModel, N8.q qVar) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(viewLifecycleOwner, "viewLifecycleOwner");
        kotlin.jvm.internal.l.g(viewModel, "viewModel");
        this.context = context;
        this.viewLifecycleOwner = viewLifecycleOwner;
        this.viewModel = viewModel;
        this.actionBannerViewModel = actionBannerViewModel;
        this.metricsProvider = qVar;
        this.bindingComp = new W2();
        this.viewCtrl = p020ai.l.b(new C1760l(this, 4));
        this.liveImageUrlsMap = new LruCache<>(66);
    }

    @Override // com.apple.android.music.common.recyclerview.Typed5EpoxyController
    public void buildModels(I titles, List<? extends LibrarySections> displayHeaders, List<? extends MediaEntity> recentItems, C3643a bannerProgress, Q7.e actionBanner) {
        int i10 = 8;
        int i11 = 2;
        buildPageTitleModel(titles);
        if (bannerProgress != null) {
            C4035q0 c4035q0 = new C4035q0();
            c4035q0.p("library-update-banner");
            String str = bannerProgress.f44234a;
            c4035q0.t();
            c4035q0.f47976k = str;
            c4035q0.t();
            c4035q0.l = bannerProgress.f44235b;
            c4035q0.t();
            c4035q0.f47977x = bannerProgress.f44236c;
            C1431m1 c1431m1 = new C1431m1(this, i11);
            c4035q0.t();
            c4035q0.f47978y = new q0(c1431m1);
            J4.K k10 = new J4.K(this, i11);
            c4035q0.t();
            c4035q0.f47975H = new q0(k10);
            c4035q0.f37599h = new C1480w1();
            add(c4035q0);
        }
        if (bannerProgress != null || ((titles != null && titles.f44062b) || !shouldShowActionBanner(actionBanner))) {
            com.apple.android.music.V v9 = new com.apple.android.music.V();
            v9.p("header-divider");
            float dimension = this.context.getResources().getDimension(R.dimen.endMargin);
            v9.O(dimension);
            v9.N(dimension);
            v9.f37599h = new C1283d();
            add(v9);
        } else {
            buildBannerModel(actionBanner);
        }
        this.numChecked = 0;
        if (displayHeaders != null) {
            int i12 = 0;
            for (Object obj : displayHeaders) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                LibrarySections librarySections = (LibrarySections) obj;
                if (i12 == 0) {
                    this.numModelsBeforeLibrarySections = getModelCountBuiltSoFar();
                }
                if (librarySections.isEnabled()) {
                    this.numChecked++;
                }
                C3613k0 c3613k0 = new C3613k0();
                c3613k0.p(librarySections.getPosition() + "-" + librarySections.name());
                c3613k0.t();
                c3613k0.l = librarySections;
                boolean z10 = i12 == p042bi.o.s(displayHeaders);
                c3613k0.t();
                c3613k0.f43600x = z10;
                boolean z11 = titles != null && titles.f44062b;
                c3613k0.t();
                c3613k0.f43601y = z11;
                boolean zIsEnabled = librarySections.isEnabled();
                c3613k0.t();
                c3613k0.f43595H = zIsEnabled;
                J4.S s10 = new J4.S(this, i10);
                c3613k0.t();
                c3613k0.f43597M = new q0(s10);
                G8.i iVar = new G8.i(this, 4);
                c3613k0.t();
                c3613k0.f43598Q = new p0(iVar);
                J4.U u9 = new J4.U(this);
                c3613k0.t();
                c3613k0.f43599k = u9;
                c3613k0.f37599h = new J3.r();
                add(c3613k0);
                i12 = i13;
            }
        }
        if (titles == null || titles.f44062b) {
            return;
        }
        List<? extends MediaEntity> list = recentItems;
        if (list != null && !list.isEmpty()) {
            F0 f10 = new F0();
            f10.p("librarySection:RECENTLY_ADDED:title");
            f10.O(new SpannableString(getRecentsSectionTitle()));
            f10.f37599h = new I.W(i10);
            add(f10);
        }
        if (recentItems != null) {
            recentItems.size();
        }
        if (recentItems != null) {
            for (final MediaEntity mediaEntity : recentItems) {
                Long persistentId = mediaEntity.getPersistentId();
                long jLongValue = persistentId != null ? persistentId.longValue() : -1L;
                final MutableLiveData<String[]> mutableLiveData = this.liveImageUrlsMap.get(Long.valueOf(jLongValue));
                if (mutableLiveData == null) {
                    mutableLiveData = new MutableLiveData<>();
                    this.liveImageUrlsMap.put(Long.valueOf(jLongValue), mutableLiveData);
                }
                String imageUrl = mediaEntity.getImageUrl();
                if (imageUrl != null) {
                    mutableLiveData.setValue(new String[]{imageUrl});
                }
                w1 w1Var = new w1();
                w1Var.p("type:" + mediaEntity.getContentType() + ":pid:" + mediaEntity.getPersistentId());
                String artworkBGColor = mediaEntity.getArtworkBGColor();
                w1Var.t();
                w1Var.f51559M = artworkBGColor;
                Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
                w1Var.t();
                w1Var.f51564W = numValueOf;
                w1Var.t();
                w1Var.f51571y = mutableLiveData;
                boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity);
                w1Var.t();
                w1Var.f51566Y = zG;
                boolean zIsExplicit = mediaEntity.isExplicit();
                w1Var.t();
                w1Var.f51567Z = zIsExplicit;
                float imageAspectRatio = mediaEntity.getImageAspectRatio();
                w1Var.t();
                w1Var.f51565X = imageAspectRatio;
                Integer numValueOf2 = Integer.valueOf(this.bindingComp.b(mediaEntity.toCollectionItemView(null, false)));
                w1Var.t();
                w1Var.f51560Q = numValueOf2;
                String strA = UtilsKt.a(mediaEntity);
                w1Var.t();
                w1Var.f51557H = strA;
                boolean z12 = mediaEntity.getUniversalCloudLibraryId() != null;
                w1Var.t();
                w1Var.f51558L = z12;
                String title = mediaEntity.getTitle();
                w1Var.t();
                w1Var.f51562U = title;
                String subtitle = mediaEntity.getSubtitle();
                w1Var.t();
                w1Var.f51563V = subtitle;
                b0<w1, AbstractC3235l.a> b0Var = new b0() { // from class: com.apple.android.music.library2.k
                    @Override // com.airbnb.epoxy.b0
                    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj2, int i14) {
                        LibraryMainContentEpoxyController.buildModels$lambda$24$lambda$23$lambda$22(mediaEntity, this, mutableLiveData, (w1) abstractC3245w, (AbstractC3235l.a) obj2, i14);
                    }
                };
                w1Var.t();
                w1Var.f51569k = b0Var;
                add(w1Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int buildBannerModel$lambda$36$lambda$35(int i10, int i11, int i12) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int buildBannerModel$lambda$39$lambda$38(int i10, int i11, int i12) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int buildBannerModel$lambda$41$lambda$40(int i10, int i11, int i12) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int buildBannerModel$lambda$45$lambda$44(int i10, int i11, int i12) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int buildModels$lambda$14$lambda$13$lambda$12(int i10, int i11, int i12) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int buildModels$lambda$16$lambda$15(int i10, int i11, int i12) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int buildModels$lambda$4$lambda$3(int i10, int i11, int i12) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int buildModels$lambda$6$lambda$5(int i10, int i11, int i12) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int buildPageTitleModel$lambda$31$lambda$25(int i10, int i11, int i12) {
        return i10;
    }
}
