package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.TypedEpoxyController;
import com.apple.android.music.C10573J1;
import com.apple.android.music.C10597V;
import com.apple.android.music.C10609a1;
import com.apple.android.music.C12387g1;
import com.apple.android.music.C12562j1;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15495G;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p579c8.C10150a;
import p829q8.AbstractC22306Zc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00132\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "Lcom/apple/android/music/common/actionsheet/V;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/common/R0;", "mViewCtrl", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/common/R0;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "data", "buildModels", "(Lcom/apple/android/music/common/actionsheet/V;)V", "Landroid/content/Context;", "Lcom/apple/android/music/common/R0;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SharePlatformEpoxyController extends TypedEpoxyController<C11650V> {
    public static final int $stable = 8;
    public static final float DEFAULT_NUM_DESTINATIONS_ON_SCREEN = 4.5f;
    private static final String DIVIDER_ID = "divider";
    private static final String SHARE_DESTINATIONS_CAROUSEL_ID = "share destinations carousel";
    private final Context mCtx;
    private final InterfaceC11571R0 mViewCtrl;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.SharePlatformEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11641b implements InterfaceC10411b0<C12387g1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CollectionItemView f42062b;

        public C11641b(CollectionItemView collectionItemView) {
            this.f42062b = collectionItemView;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22306Zc abstractC22306Zc = viewDataBinding instanceof AbstractC22306Zc ? (AbstractC22306Zc) viewDataBinding : null;
            if (abstractC22306Zc != null) {
                final SharePlatformEpoxyController sharePlatformEpoxyController = SharePlatformEpoxyController.this;
                final CollectionItemView collectionItemView = this.f42062b;
                abstractC22306Zc.f73473X.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.X
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        sharePlatformEpoxyController.mViewCtrl.mo2737z(i10, view, collectionItemView);
                    }
                });
            }
        }
    }

    public SharePlatformEpoxyController(Context mCtx, InterfaceC11571R0 mViewCtrl) {
        C19981l.m26525g(mCtx, "mCtx");
        C19981l.m26525g(mViewCtrl, "mViewCtrl");
        this.mCtx = mCtx;
        this.mViewCtrl = mViewCtrl;
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33596b0 = true;
        }
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public void buildModels(C11650V data) {
        if (data != null) {
            ArrayList<CollectionItemView> arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = data.f42088a.size();
            for (int i10 = 0; i10 < size; i10++) {
                CollectionItemView itemAtIndex = data.getItemAtIndex(i10);
                if (C19981l.m26521c(itemAtIndex.getId(), C15495G.f52483b)) {
                    C10609a1 c10609a1 = new C10609a1();
                    c10609a1.m14988p(itemAtIndex.getId());
                    String title = itemAtIndex.getTitle();
                    c10609a1.m14991t();
                    c10609a1.f39454k = title;
                    add(c10609a1);
                } else if (itemAtIndex.getContentType() == 17) {
                    arrayList.add(itemAtIndex);
                } else {
                    arrayList2.add(itemAtIndex);
                }
            }
            if (!arrayList2.isEmpty()) {
                AbstractC10469w<?> c10597v = new C10597V();
                c10597v.m14989q(SHARE_DESTINATIONS_CAROUSEL_ID, DIVIDER_ID, "top");
                add(c10597v);
                C10150a c10150a = new C10150a();
                c10150a.m14988p(SHARE_DESTINATIONS_CAROUSEL_ID);
                c10150a.m14685G(4.5f);
                int dimensionPixelSize = this.mCtx.getResources().getDimensionPixelSize(R.dimen.app_grid_end_spacing);
                int dimensionPixelSize2 = this.mCtx.getResources().getDimensionPixelSize(R.dimen.smaller_margin_8);
                c10150a.m14689K(new Carousel.C10380b(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, !arrayList.isEmpty() ? 0 : dimensionPixelSize2, dimensionPixelSize2));
                Object[] array = arrayList2.toArray(new CollectionItemView[0]);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : array) {
                    CollectionItemView collectionItemView = (CollectionItemView) obj;
                    C12387g1 c12387g1 = new C12387g1();
                    c12387g1.m14988p(collectionItemView.getId());
                    Drawable iconDrawable = collectionItemView.getIconDrawable();
                    c12387g1.m14991t();
                    c12387g1.f44349l = iconDrawable;
                    String title2 = collectionItemView.getTitle();
                    c12387g1.m14991t();
                    c12387g1.f44350x = title2;
                    C11641b c11641b = new C11641b(collectionItemView);
                    c12387g1.m14991t();
                    c12387g1.f44348k = c11641b;
                    arrayList3.add(c12387g1);
                }
                c10150a.m14684F(arrayList3);
                add(c10150a);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            AbstractC10469w<?> c10573j1 = new C10573J1();
            c10573j1.m14989q(SHARE_DESTINATIONS_CAROUSEL_ID, DIVIDER_ID, "bottom");
            add(c10573j1);
            for (CollectionItemView collectionItemView2 : arrayList) {
                C12562j1 c12562j1 = new C12562j1();
                c12562j1.m14988p(collectionItemView2.getId());
                c12562j1.m14991t();
                c12562j1.f44812k = collectionItemView2;
                InterfaceC11571R0 interfaceC11571R0 = this.mViewCtrl;
                c12562j1.m14991t();
                c12562j1.f44813l = interfaceC11571R0;
                int itemPosition = data.getItemPosition(collectionItemView2);
                c12562j1.m14991t();
                c12562j1.f44814x = itemPosition;
                add(c12562j1);
            }
        }
    }
}
