package com.apple.android.music.library2;

import ai.C8535l;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.util.LruCache;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.app.DialogInterfaceC8598d;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.C9447p;
import bi.C10076o;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10392J;
import com.airbnb.epoxy.C10441p0;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C10560F0;
import com.apple.android.music.C10572J0;
import com.apple.android.music.C10580M;
import com.apple.android.music.C10585O0;
import com.apple.android.music.C10597V;
import com.apple.android.music.C12375f0;
import com.apple.android.music.C12564k0;
import com.apple.android.music.C13379n;
import com.apple.android.music.C14177q0;
import com.apple.android.music.C15624w1;
import com.apple.android.music.InterfaceC12371e0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.common.activity.ViewOnClickListenerC11797e;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.common.recyclerview.Typed5EpoxyController;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p118F9.C1369o;
import p138G8.C1588i;
import p170I.C2084W;
import p174I3.C2212d;
import p195J3.C2495e;
import p195J3.C2497f;
import p195J3.C2505j;
import p195J3.C2507k;
import p195J3.C2521r;
import p196J4.C2585J0;
import p196J4.C2589K;
import p196J4.C2628S;
import p196J4.C2638U;
import p196J4.C2657X3;
import p196J4.C2742m1;
import p196J4.C2802w1;
import p196J4.C2809x2;
import p262M9.C3671p;
import p282N8.InterfaceC3945q;
import p286Nd.C3980j;
import p293O.C4227l;
import p298O4.C4360Q;
import p343Q7.C4746e;
import p609e.ActivityC18198i;
import p712ja.C19412Y;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22122Oe;
import p829q8.AbstractC22566o6;
import p829q8.AbstractC22754z7;
import p829q8.C22245W2;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 l26\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001:\u0001mB7\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013JM\u0010\u001a\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0014¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b&\u0010'J\u001f\u0010,\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J'\u00101\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020%H\u0002¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u00020\u00192\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b3\u00104J?\u0010<\u001a\u00020\u00192\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u0002072\b\u00109\u001a\u0004\u0018\u00010\u001e2\b\u0010:\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b<\u0010=R\u001a\u0010\t\u001a\u00020\b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\t\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\u000b\u001a\u00020\n8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000b\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010\r\u001a\u00020\f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\r\u0010D\u001a\u0004\bE\u0010FR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010GR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010HR$\u0010J\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR*\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001b\u0010d\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010#R\u0016\u0010e\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010RR,\u0010j\u001a\u001a\u0012\u0004\u0012\u00020g\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0i0h0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010k¨\u0006p²\u0006\f\u0010o\u001a\u00020n8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;", "Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController;", "Lcom/apple/android/music/library2/I;", "", "Lcom/apple/android/music/library/model/LibrarySections;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/music/library2/a;", "LQ7/e;", "Le/i;", "context", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "Lcom/apple/android/music/library2/LibraryViewModel;", "viewModel", "Lcom/apple/android/music/common/banner/ActionBannerViewModel;", "actionBannerViewModel", "LN8/q;", "metricsProvider", "<init>", "(Le/i;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/common/banner/ActionBannerViewModel;LN8/q;)V", "titles", "displayHeaders", "recentItems", "bannerProgress", "actionBanner", "", "buildModels", "(Lcom/apple/android/music/library2/I;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/library2/a;LQ7/e;)V", "buildPageTitleModel", "(Lcom/apple/android/music/library2/I;)V", "", "getRecentsSectionTitle", "()Ljava/lang/String;", "Lcom/apple/android/music/common/t0;", "createViewController", "()Lcom/apple/android/music/common/t0;", "banner", "", "shouldShowActionBanner", "(LQ7/e;)Z", "Lcom/apple/android/music/k0;", "model", "Landroid/view/View;", "clickedView", "onLinkClicked", "(Lcom/apple/android/music/k0;Landroid/view/View;)V", "Landroid/widget/CompoundButton;", "checkedView", "isChecked", "onLinkChecked", "(Lcom/apple/android/music/k0;Landroid/widget/CompoundButton;Z)V", "buildBannerModel", "(LQ7/e;)V", "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;", "targetType", "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;", "actionType", "targetId", "actionContext", SearchEvent.SEARCH_URL, "logMetricsClickEvent", "(Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Le/i;", "getContext", "()Le/i;", "Landroidx/lifecycle/C;", "getViewLifecycleOwner", "()Landroidx/lifecycle/C;", "Lcom/apple/android/music/library2/LibraryViewModel;", "getViewModel", "()Lcom/apple/android/music/library2/LibraryViewModel;", "Lcom/apple/android/music/common/banner/ActionBannerViewModel;", "LN8/q;", "Landroidx/recyclerview/widget/p;", "itemTouchHelper", "Landroidx/recyclerview/widget/p;", "getItemTouchHelper", "()Landroidx/recyclerview/widget/p;", "setItemTouchHelper", "(Landroidx/recyclerview/widget/p;)V", "", "numModelsBeforeLibrarySections", "I", "getNumModelsBeforeLibrarySections", "()I", "setNumModelsBeforeLibrarySections", "(I)V", "Lkotlin/Function0;", "retryLibraryLoad", "Loi/a;", "getRetryLibraryLoad", "()Loi/a;", "setRetryLibraryLoad", "(Loi/a;)V", "Lq8/W2;", "bindingComp", "Lq8/W2;", "viewCtrl$delegate", "Lai/k;", "getViewCtrl", "viewCtrl", "numChecked", "Landroid/util/LruCache;", "", "Landroidx/lifecycle/MutableLiveData;", "", "liveImageUrlsMap", "Landroid/util/LruCache;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "Lcom/apple/android/music/common/ActivityViewModel;", "activityViewModel", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class LibraryMainContentEpoxyController extends Typed5EpoxyController<C12783I, List<? extends LibrarySections>, List<? extends MediaEntity>, C12851a, C4746e> {
    public static final int $stable = 8;
    private static final String TAG = "LibraryMainContentEpoxyController";
    private final ActionBannerViewModel actionBannerViewModel;
    private final C22245W2 bindingComp;
    private final ActivityC18198i context;
    private C9447p itemTouchHelper;
    private final LruCache<Long, MutableLiveData<String[]>> liveImageUrlsMap;
    private final InterfaceC3945q metricsProvider;
    private int numChecked;
    private int numModelsBeforeLibrarySections;
    private InterfaceC21222a<Unit> retryLibraryLoad;

    /* JADX INFO: renamed from: viewCtrl$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k viewCtrl;
    private final InterfaceC9131C viewLifecycleOwner;
    private final LibraryViewModel viewModel;

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryMainContentEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12790b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f45323a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f45324b;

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
            f45323a = iArr;
            int[] iArr2 = new int[C4746e.a.values().length];
            try {
                iArr2[C4746e.a.MLI_INITIATE_IMPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[C4746e.a.MLI_PROGRESS_INDICATOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[C4746e.a.MLI_CONNECTIVITY.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[C4746e.a.MLI_COMPLETION.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f45324b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryMainContentEpoxyController$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12791c extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f45325a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12791c(ActivityC18198i activityC18198i) {
            super(0);
            this.f45325a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return this.f45325a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryMainContentEpoxyController$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12792d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f45326a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12792d(ActivityC18198i activityC18198i) {
            super(0);
            this.f45326a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return this.f45326a.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryMainContentEpoxyController$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12793e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f45327a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12793e(ActivityC18198i activityC18198i) {
            super(0);
            this.f45327a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return this.f45327a.getDefaultViewModelCreationExtras();
        }
    }

    public /* synthetic */ LibraryMainContentEpoxyController(ActivityC18198i activityC18198i, InterfaceC9131C interfaceC9131C, LibraryViewModel libraryViewModel, ActionBannerViewModel actionBannerViewModel, InterfaceC3945q interfaceC3945q, int i10, C19976g c19976g) {
        this(activityC18198i, interfaceC9131C, libraryViewModel, (i10 & 8) != 0 ? null : actionBannerViewModel, (i10 & 16) != 0 ? null : interfaceC3945q);
    }

    private final void buildBannerModel(C4746e banner) {
        C4746e.a aVar = banner != null ? banner.f15894a : null;
        int i10 = aVar == null ? -1 : C12790b.f45324b[aVar.ordinal()];
        if (i10 == 1) {
            C13379n c13379n = new C13379n();
            c13379n.m14990r(Integer.valueOf(R.id.mli_pre_transfer_banner));
            float dimension = this.context.getResources().getDimension(R.dimen.endMargin);
            c13379n.m14991t();
            c13379n.f46796k = dimension;
            float dimension2 = this.context.getResources().getDimension(R.dimen.tooltip_symbol_height);
            c13379n.m14991t();
            c13379n.f46797l = dimension2;
            float dimension3 = this.context.getResources().getDimension(R.dimen.tooltip_symbol_height);
            c13379n.m14991t();
            c13379n.f46798x = dimension3;
            Drawable drawable = this.context.getDrawable(banner.f15896c);
            c13379n.m14991t();
            c13379n.f46799y = drawable;
            Integer numValueOf = Integer.valueOf(this.context.getColor(R.color.color_primary));
            c13379n.m14991t();
            c13379n.f46790H = numValueOf;
            c13379n.m14991t();
            c13379n.f46791L = banner.f15895b;
            c13379n.m14991t();
            c13379n.f46792M = banner.f15897d;
            c13379n.m14991t();
            c13379n.f46793Q = banner.f15898e;
            C2809x2 c2809x2 = new C2809x2(banner, this);
            c13379n.m14991t();
            c13379n.f46794T = new ViewOnClickListenerC10448q0(c2809x2);
            C3980j c3980j = new C3980j(this, banner);
            c13379n.m14991t();
            c13379n.f46795U = new ViewOnClickListenerC10448q0(c3980j);
            c13379n.f38188h = new C0004e(5);
            add(c13379n);
            return;
        }
        int i11 = R.color.transfer_progress_bar;
        if (i10 == 2) {
            C10585O0 c10585o0 = new C10585O0();
            c10585o0.m14990r(Integer.valueOf(R.id.mli_progress_indicator));
            float dimension4 = this.context.getResources().getDimension(R.dimen.endMargin);
            c10585o0.m14991t();
            c10585o0.f38758k = dimension4;
            String str = banner.f15895b;
            c10585o0.m14991t();
            c10585o0.f38759l = str;
            c10585o0.m14991t();
            Float f10 = banner.f15899f;
            c10585o0.f38760x = f10;
            if (f10 != null) {
                if (f10.floatValue() > 0.0f) {
                    i11 = R.color.label_color;
                }
                c10585o0.m14991t();
                c10585o0.f38761y = i11;
            }
            c10585o0.f38188h = new C2495e();
            add(c10585o0);
            return;
        }
        if (i10 == 3) {
            C10572J0 c10572j0 = new C10572J0();
            c10572j0.m14990r(Integer.valueOf(R.id.mli_offline_indicator));
            float dimension5 = this.context.getResources().getDimension(R.dimen.endMargin);
            c10572j0.m14991t();
            c10572j0.f38639k = dimension5;
            String str2 = banner.f15895b;
            c10572j0.m14991t();
            c10572j0.f38640l = str2;
            c10572j0.m14991t();
            c10572j0.f38641x = banner.f15897d;
            c10572j0.m14991t();
            c10572j0.f38642y = R.color.transfer_progress_bar;
            c10572j0.f38188h = new C2497f();
            add(c10572j0);
            return;
        }
        if (i10 != 4) {
            Objects.toString(banner != null ? banner.f15894a : null);
            return;
        }
        C10580M c10580m = new C10580M();
        c10580m.m14990r(Integer.valueOf(R.id.mli_completion_banner));
        float dimension6 = this.context.getResources().getDimension(R.dimen.endMargin);
        c10580m.m14991t();
        c10580m.f38699k = dimension6;
        String str3 = banner.f15895b;
        c10580m.m14991t();
        c10580m.f38700l = str3;
        c10580m.m14991t();
        c10580m.f38701x = banner.f15897d;
        c10580m.m14991t();
        c10580m.f38702y = banner.f15898e;
        C2657X3 c2657x3 = new C2657X3(banner, this);
        c10580m.m14991t();
        c10580m.f38697H = new ViewOnClickListenerC10448q0(c2657x3);
        C2585J0 c2585j0 = new C2585J0(banner, this);
        c10580m.m14991t();
        c10580m.f38698L = new ViewOnClickListenerC10448q0(c2585j0);
        c10580m.f38188h = new C2505j();
        add(c10580m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildBannerModel$lambda$36$lambda$33(C4746e c4746e, LibraryMainContentEpoxyController libraryMainContentEpoxyController, C13379n c13379n, AbstractC10432l.a aVar, View view, int i10) {
        InterfaceC21222a<Unit> interfaceC21222a = c4746e.f15900g;
        if (interfaceC21222a != null) {
            interfaceC21222a.invoke();
        }
        libraryMainContentEpoxyController.logMetricsClickEvent(ClickEvent.ClickTargetType.banner, ClickEvent.ClickActionType.NAVIGATE, "GetStarted", "mli_start", c4746e.f15903j);
        ActionBannerViewModel actionBannerViewModel = libraryMainContentEpoxyController.actionBannerViewModel;
        if (actionBannerViewModel != null) {
            actionBannerViewModel.dismissBanner();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildBannerModel$lambda$36$lambda$34(LibraryMainContentEpoxyController libraryMainContentEpoxyController, C4746e c4746e, C13379n c13379n, AbstractC10432l.a aVar, View view, int i10) {
        logMetricsClickEvent$default(libraryMainContentEpoxyController, ClickEvent.ClickTargetType.banner, ClickEvent.ClickActionType.DISMISS, "Close", "mli_start", null, 16, null);
        InterfaceC21222a<Unit> interfaceC21222a = c4746e.f15901h;
        if (interfaceC21222a != null) {
            interfaceC21222a.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildBannerModel$lambda$45$lambda$42(C4746e c4746e, LibraryMainContentEpoxyController libraryMainContentEpoxyController, C10580M c10580m, AbstractC10432l.a aVar, View view, int i10) {
        InterfaceC21222a<Unit> interfaceC21222a = c4746e.f15900g;
        if (interfaceC21222a != null) {
            interfaceC21222a.invoke();
        }
        logMetricsClickEvent$default(libraryMainContentEpoxyController, ClickEvent.ClickTargetType.banner, ClickEvent.ClickActionType.DISMISS, c4746e.f15902i, c4746e.f15904k, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildBannerModel$lambda$45$lambda$43(C4746e c4746e, LibraryMainContentEpoxyController libraryMainContentEpoxyController, C10580M c10580m, AbstractC10432l.a aVar, View view, int i10) {
        InterfaceC21222a<Unit> interfaceC21222a = c4746e.f15901h;
        if (interfaceC21222a != null) {
            interfaceC21222a.invoke();
        }
        logMetricsClickEvent$default(libraryMainContentEpoxyController, ClickEvent.ClickTargetType.banner, ClickEvent.ClickActionType.DISMISS, "Close", c4746e.f15904k, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$14$lambda$13$lambda$11(final LibraryMainContentEpoxyController libraryMainContentEpoxyController, final C12564k0 c12564k0, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22754z7 abstractC22754z7 = viewDataBinding instanceof AbstractC22754z7 ? (AbstractC22754z7) viewDataBinding : null;
        if (abstractC22754z7 != null) {
            abstractC22754z7.f75744Y.setOnTouchListener(new View.OnTouchListener() { // from class: com.apple.android.music.library2.i
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return LibraryMainContentEpoxyController.buildModels$lambda$14$lambda$13$lambda$11$lambda$10$lambda$9(this.f45486a, c12564k0, view, motionEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildModels$lambda$14$lambda$13$lambda$11$lambda$10$lambda$9(LibraryMainContentEpoxyController libraryMainContentEpoxyController, C12564k0 c12564k0, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return true;
        }
        C10392J c10392jM2125b = libraryMainContentEpoxyController.getAdapter().f38075f.f38079a.m2125b(c12564k0.f38181a);
        if (c10392jM2125b == null) {
            Objects.toString(c12564k0.f44820l);
            return true;
        }
        C9447p c9447p = libraryMainContentEpoxyController.itemTouchHelper;
        if (c9447p == null) {
            return true;
        }
        c9447p.m13762t(c10392jM2125b);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$14$lambda$13$lambda$7(LibraryMainContentEpoxyController libraryMainContentEpoxyController, C12564k0 c12564k0, AbstractC10432l.a aVar, View view, int i10) {
        C19981l.m26522d(c12564k0);
        C19981l.m26522d(view);
        libraryMainContentEpoxyController.onLinkClicked(c12564k0, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$14$lambda$13$lambda$8(LibraryMainContentEpoxyController libraryMainContentEpoxyController, C12564k0 c12564k0, AbstractC10432l.a aVar, CompoundButton compoundButton, boolean z10, int i10) {
        C19981l.m26522d(c12564k0);
        C19981l.m26522d(compoundButton);
        libraryMainContentEpoxyController.onLinkChecked(c12564k0, compoundButton, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$24$lambda$23$lambda$22(final MediaEntity mediaEntity, final LibraryMainContentEpoxyController libraryMainContentEpoxyController, MutableLiveData mutableLiveData, C15624w1 c15624w1, AbstractC10432l.a aVar, final int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22122Oe abstractC22122Oe = viewDataBinding instanceof AbstractC22122Oe ? (AbstractC22122Oe) viewDataBinding : null;
        if (abstractC22122Oe != null) {
            if (mediaEntity.getPersistentId() != null) {
                abstractC22122Oe.mo11685g0(libraryMainContentEpoxyController.viewLifecycleOwner);
                CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, false);
                if (collectionItemView != null) {
                    EnumC11551N.INSTANCE.m15830w(new DelegatingCollectionItemView(collectionItemView, mutableLiveData, false, 4, null));
                }
            }
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.library2.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LibraryMainContentEpoxyController.buildModels$lambda$24$lambda$23$lambda$22$lambda$21$lambda$19(this.f45480a, mediaEntity, i10, view);
                }
            };
            ConstraintLayout constraintLayout = abstractC22122Oe.f72477a0;
            constraintLayout.setOnClickListener(onClickListener);
            constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.library2.h
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return LibraryMainContentEpoxyController.buildModels$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20(this.f45483a, mediaEntity, i10, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$24$lambda$23$lambda$22$lambda$21$lambda$19(LibraryMainContentEpoxyController libraryMainContentEpoxyController, MediaEntity mediaEntity, int i10, View view) {
        C11950t0 viewCtrl = libraryMainContentEpoxyController.getViewCtrl();
        C19981l.m26522d(view);
        viewCtrl.mo2719j(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildModels$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20(LibraryMainContentEpoxyController libraryMainContentEpoxyController, MediaEntity mediaEntity, int i10, View view) {
        if (LibraryStateInterpretor.generateState(libraryMainContentEpoxyController.viewModel.getCurrentLibraryState()).isAddMusicMode()) {
            return false;
        }
        C11950t0 viewCtrl = libraryMainContentEpoxyController.getViewCtrl();
        C19981l.m26522d(view);
        return viewCtrl.mo2721q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$4$lambda$1(LibraryMainContentEpoxyController libraryMainContentEpoxyController, C14177q0 c14177q0, AbstractC10432l.a aVar, View view, int i10) {
        InterfaceC21222a<Unit> interfaceC21222a = libraryMainContentEpoxyController.retryLibraryLoad;
        if (interfaceC21222a != null) {
            interfaceC21222a.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$4$lambda$2(LibraryMainContentEpoxyController libraryMainContentEpoxyController, C14177q0 c14177q0, AbstractC10432l.a aVar, View view, int i10) {
        libraryMainContentEpoxyController.viewModel.setIgnoreAllLibraryImportUpdates(true);
        libraryMainContentEpoxyController.viewModel.notifyProgressBannerChanged(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildPageTitleModel$lambda$31$lambda$30(LibraryMainContentEpoxyController libraryMainContentEpoxyController, InterfaceC12371e0 interfaceC12371e0, C12375f0 c12375f0, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22566o6 abstractC22566o6 = viewDataBinding instanceof AbstractC22566o6 ? (AbstractC22566o6) viewDataBinding : null;
        if (abstractC22566o6 != null) {
            abstractC22566o6.f74825a0.setOnClickListener(new ViewOnClickListenerC11797e(libraryMainContentEpoxyController, 1, interfaceC12371e0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildPageTitleModel$lambda$31$lambda$30$lambda$29$lambda$28(LibraryMainContentEpoxyController libraryMainContentEpoxyController, InterfaceC12371e0 interfaceC12371e0, View view) {
        C12783I value = libraryMainContentEpoxyController.viewModel.getTitlesLiveResult().getValue();
        if (value != null) {
            boolean z10 = value.f45289b;
            if (z10) {
                LibraryViewModel.commitChangesToLibrarySections$default(libraryMainContentEpoxyController.viewModel, null, 1, null);
            }
            LibraryViewModel.notifyModeChanged$default(libraryMainContentEpoxyController.viewModel, !z10, false, false, false, 8, null);
            return;
        }
        LibraryViewModel libraryViewModel = libraryMainContentEpoxyController.viewModel;
        LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(LibraryState.NORMAL);
        C19981l.m26524f(stateGenerateState, "generateState(...)");
        libraryViewModel.notifyModeChanged(stateGenerateState);
    }

    private final C11950t0 getViewCtrl() {
        return (C11950t0) this.viewCtrl.getValue();
    }

    private final void logMetricsClickEvent(ClickEvent.ClickTargetType targetType, ClickEvent.ClickActionType actionType, String targetId, String actionContext, String actionUrl) {
        InterfaceC3945q interfaceC3945q = this.metricsProvider;
        if (interfaceC3945q != null) {
            C13332c.m16937h(interfaceC3945q, targetType, actionType, targetId, actionUrl, null, null, null, actionContext, null, 512);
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

    private final void onLinkChecked(C12564k0 model, CompoundButton checkedView, boolean isChecked) {
        Context context;
        if (this.numChecked > 1 || isChecked) {
            model.f44820l.setEnabled(isChecked);
            this.viewModel.refreshHeaders();
            if (model.f44820l == LibrarySections.DOWNLOADED) {
                C19412Y.m25749s();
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
        DialogInterfaceC8598d.a aVar = new DialogInterfaceC8598d.a(context);
        aVar.m11192a(R.string.library_sections_none_selected_error_msg);
        aVar.setPositiveButton(R.string.ok, null).m11195d();
    }

    private final void onLinkClicked(C12564k0 model, View clickedView) {
        LibraryState currentLibraryState = this.viewModel.getCurrentLibraryState();
        if (currentLibraryState == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            if (this.numChecked <= 1 && model.f44820l.isEnabled()) {
                DialogInterfaceC8598d.a aVar = new DialogInterfaceC8598d.a(clickedView.getContext());
                aVar.m11192a(R.string.library_sections_none_selected_error_msg);
                aVar.setPositiveButton(R.string.ok, null).m11195d();
                return;
            } else {
                LibrarySections librarySections = model.f44820l;
                librarySections.setEnabled(!librarySections.isEnabled());
                this.viewModel.refreshHeaders();
                if (model.f44820l == LibrarySections.DOWNLOADED) {
                    C19412Y.m25749s();
                    return;
                }
                return;
            }
        }
        Bundle bundle = new Bundle();
        LibrarySections librarySections2 = model.f44820l;
        int i10 = librarySections2 == null ? -1 : C12790b.f45323a[librarySections2.ordinal()];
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
                ActivityC18198i activityC18198i = this.context;
                onLinkClicked$lambda$32(new C9163d0(C19965G.f64588a.mo26494b(ActivityViewModel.class), new C12792d(activityC18198i), new C12791c(activityC18198i), new C12793e(activityC18198i))).notifyEvent(70, Boolean.TRUE);
            }
        }
        bundle.putString("intent_key_library_detail_title", clickedView.getContext().getString(model.f44820l.getTitleResourceId()));
        bundle.putInt("intent_key_library_detail_pagetype_position", model.f44820l.getPosition());
        if (currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST || currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
            bundle.putBoolean("intent_key_library_add_music", true);
            bundle.putInt("intent_key_playlist_track_count", getViewCtrl().f42889c);
        } else {
            EnumC13331b.m16896C(clickedView.getContext(), new CommonHeaderCollectionItem(clickedView.getContext().getString(model.f44820l.getTitleResourceId())));
        }
        C3671p.m5699p(C4360Q.m6690a(clickedView), bundle.getInt("intent_destination_id", R.id.destination_none), bundle, null, null, 12);
    }

    private static final ActivityViewModel onLinkClicked$lambda$32(InterfaceC8534k<? extends ActivityViewModel> interfaceC8534k) {
        return interfaceC8534k.getValue();
    }

    public void buildPageTitleModel(C12783I titles) {
        C12375f0 c12375f0 = new C12375f0();
        c12375f0.m14988p("header");
        String string = null;
        String str = titles != null ? titles.f45288a : null;
        c12375f0.m14991t();
        c12375f0.f44309x = str;
        if (titles != null && C1369o.m2323t()) {
            if (titles.f45291d || titles.f45289b) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                string = AppleMusicApplication.C10541a.m15193a().getString(R.string.library_edit_done);
            } else if (!titles.f45290c) {
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                string = AppleMusicApplication.C10541a.m15193a().getString(R.string.headers_edit);
            }
        }
        c12375f0.m14991t();
        c12375f0.f44310y = string;
        c12375f0.f38188h = new C2507k();
        C12860j c12860j = new C12860j(this, c12375f0);
        c12375f0.m14991t();
        c12375f0.f44307k = c12860j;
        add(c12375f0);
    }

    public C11950t0 createViewController() {
        return new C12863m(this.context, this.viewLifecycleOwner, this.viewModel);
    }

    public final ActivityC18198i getContext() {
        return this.context;
    }

    public final C9447p getItemTouchHelper() {
        return this.itemTouchHelper;
    }

    public final int getNumModelsBeforeLibrarySections() {
        return this.numModelsBeforeLibrarySections;
    }

    public String getRecentsSectionTitle() {
        String string = this.context.getString(R.string.recently_added);
        C19981l.m26524f(string, "getString(...)");
        return string;
    }

    public final InterfaceC21222a<Unit> getRetryLibraryLoad() {
        return this.retryLibraryLoad;
    }

    public final InterfaceC9131C getViewLifecycleOwner() {
        return this.viewLifecycleOwner;
    }

    public final LibraryViewModel getViewModel() {
        return this.viewModel;
    }

    public final void setItemTouchHelper(C9447p c9447p) {
        this.itemTouchHelper = c9447p;
    }

    public final void setNumModelsBeforeLibrarySections(int i10) {
        this.numModelsBeforeLibrarySections = i10;
    }

    public final void setRetryLibraryLoad(InterfaceC21222a<Unit> interfaceC21222a) {
        this.retryLibraryLoad = interfaceC21222a;
    }

    public boolean shouldShowActionBanner(C4746e banner) {
        C4746e.a aVar = banner != null ? banner.f15894a : null;
        int i10 = aVar == null ? -1 : C12790b.f45324b[aVar.ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LibraryMainContentEpoxyController(ActivityC18198i context, InterfaceC9131C viewLifecycleOwner, LibraryViewModel viewModel, ActionBannerViewModel actionBannerViewModel, InterfaceC3945q interfaceC3945q) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        C19981l.m26525g(viewModel, "viewModel");
        this.context = context;
        this.viewLifecycleOwner = viewLifecycleOwner;
        this.viewModel = viewModel;
        this.actionBannerViewModel = actionBannerViewModel;
        this.metricsProvider = interfaceC3945q;
        this.bindingComp = new C22245W2();
        this.viewCtrl = C8535l.m11031b(new C4227l(this, 4));
        this.liveImageUrlsMap = new LruCache<>(66);
    }

    @Override // com.apple.android.music.common.recyclerview.Typed5EpoxyController
    public void buildModels(C12783I titles, List<? extends LibrarySections> displayHeaders, List<? extends MediaEntity> recentItems, C12851a bannerProgress, C4746e actionBanner) {
        int i10 = 8;
        int i11 = 2;
        buildPageTitleModel(titles);
        if (bannerProgress != null) {
            C14177q0 c14177q0 = new C14177q0();
            c14177q0.m14988p("library-update-banner");
            String str = bannerProgress.f45463a;
            c14177q0.m14991t();
            c14177q0.f49272k = str;
            c14177q0.m14991t();
            c14177q0.f49273l = bannerProgress.f45464b;
            c14177q0.m14991t();
            c14177q0.f49274x = bannerProgress.f45465c;
            C2742m1 c2742m1 = new C2742m1(this, i11);
            c14177q0.m14991t();
            c14177q0.f49275y = new ViewOnClickListenerC10448q0(c2742m1);
            C2589K c2589k = new C2589K(this, i11);
            c14177q0.m14991t();
            c14177q0.f49271H = new ViewOnClickListenerC10448q0(c2589k);
            c14177q0.f38188h = new C2802w1();
            add(c14177q0);
        }
        if (bannerProgress != null || ((titles != null && titles.f45289b) || !shouldShowActionBanner(actionBanner))) {
            C10597V c10597v = new C10597V();
            c10597v.m14988p("header-divider");
            float dimension = this.context.getResources().getDimension(R.dimen.endMargin);
            c10597v.m15216O(dimension);
            c10597v.m15215N(dimension);
            c10597v.f38188h = new C2212d();
            add(c10597v);
        } else {
            buildBannerModel(actionBanner);
        }
        this.numChecked = 0;
        if (displayHeaders != null) {
            int i12 = 0;
            for (Object obj : displayHeaders) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                LibrarySections librarySections = (LibrarySections) obj;
                if (i12 == 0) {
                    this.numModelsBeforeLibrarySections = getModelCountBuiltSoFar();
                }
                if (librarySections.isEnabled()) {
                    this.numChecked++;
                }
                C12564k0 c12564k0 = new C12564k0();
                c12564k0.m14988p(librarySections.getPosition() + "-" + librarySections.name());
                c12564k0.m14991t();
                c12564k0.f44820l = librarySections;
                boolean z10 = i12 == C10076o.m14389s(displayHeaders);
                c12564k0.m14991t();
                c12564k0.f44821x = z10;
                boolean z11 = titles != null && titles.f45289b;
                c12564k0.m14991t();
                c12564k0.f44822y = z11;
                boolean zIsEnabled = librarySections.isEnabled();
                c12564k0.m14991t();
                c12564k0.f44815H = zIsEnabled;
                C2628S c2628s = new C2628S(this, i10);
                c12564k0.m14991t();
                c12564k0.f44817M = new ViewOnClickListenerC10448q0(c2628s);
                C1588i c1588i = new C1588i(this, 4);
                c12564k0.m14991t();
                c12564k0.f44818Q = new C10441p0(c1588i);
                C2638U c2638u = new C2638U(this);
                c12564k0.m14991t();
                c12564k0.f44819k = c2638u;
                c12564k0.f38188h = new C2521r();
                add(c12564k0);
                i12 = i13;
            }
        }
        if (titles == null || titles.f45289b) {
            return;
        }
        List<? extends MediaEntity> list = recentItems;
        if (list != null && !list.isEmpty()) {
            C10560F0 c10560f0 = new C10560F0();
            c10560f0.m14988p("librarySection:RECENTLY_ADDED:title");
            c10560f0.m15212O(new SpannableString(getRecentsSectionTitle()));
            c10560f0.f38188h = new C2084W(i10);
            add(c10560f0);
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
                C15624w1 c15624w1 = new C15624w1();
                c15624w1.m14988p("type:" + mediaEntity.getContentType() + ":pid:" + mediaEntity.getPersistentId());
                String artworkBGColor = mediaEntity.getArtworkBGColor();
                c15624w1.m14991t();
                c15624w1.f52946M = artworkBGColor;
                Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
                c15624w1.m14991t();
                c15624w1.f52951W = numValueOf;
                c15624w1.m14991t();
                c15624w1.f52959y = mutableLiveData;
                boolean zM15436g = C10746b.c.m15436g(mediaEntity);
                c15624w1.m14991t();
                c15624w1.f52953Y = zM15436g;
                boolean zIsExplicit = mediaEntity.isExplicit();
                c15624w1.m14991t();
                c15624w1.f52954Z = zIsExplicit;
                float imageAspectRatio = mediaEntity.getImageAspectRatio();
                c15624w1.m14991t();
                c15624w1.f52952X = imageAspectRatio;
                Integer numValueOf2 = Integer.valueOf(this.bindingComp.mo16509b(mediaEntity.toCollectionItemView(null, false)));
                c15624w1.m14991t();
                c15624w1.f52947Q = numValueOf2;
                String strM15592a = UtilsKt.m15592a(mediaEntity);
                c15624w1.m14991t();
                c15624w1.f52944H = strM15592a;
                boolean z12 = mediaEntity.getUniversalCloudLibraryId() != null;
                c15624w1.m14991t();
                c15624w1.f52945L = z12;
                String title = mediaEntity.getTitle();
                c15624w1.m14991t();
                c15624w1.f52949U = title;
                String subtitle = mediaEntity.getSubtitle();
                c15624w1.m14991t();
                c15624w1.f52950V = subtitle;
                InterfaceC10411b0<C15624w1, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: com.apple.android.music.library2.k
                    @Override // com.airbnb.epoxy.InterfaceC10411b0
                    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj2, int i14) {
                        LibraryMainContentEpoxyController.buildModels$lambda$24$lambda$23$lambda$22(mediaEntity, this, mutableLiveData, (C15624w1) abstractC10469w, (AbstractC10432l.a) obj2, i14);
                    }
                };
                c15624w1.m14991t();
                c15624w1.f52956k = interfaceC10411b0;
                add(c15624w1);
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
