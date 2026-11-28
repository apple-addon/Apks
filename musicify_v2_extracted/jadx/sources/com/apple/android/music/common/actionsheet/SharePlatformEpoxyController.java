package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.TypedEpoxyController;
import com.apple.android.music.C3251a1;
import com.apple.android.music.C3593g1;
import com.apple.android.music.C3611j1;
import com.apple.android.music.J1;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import kotlin.Metadata;
import p338q8.Zc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00132\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "Lcom/apple/android/music/common/actionsheet/V;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/common/R0;", "mViewCtrl", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/common/R0;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "data", "buildModels", "(Lcom/apple/android/music/common/actionsheet/V;)V", "Landroid/content/Context;", "Lcom/apple/android/music/common/R0;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharePlatformEpoxyController extends TypedEpoxyController<V> {
    public static final int $stable = 8;
    public static final float DEFAULT_NUM_DESTINATIONS_ON_SCREEN = 4.5f;
    private static final String DIVIDER_ID = "divider";
    private static final String SHARE_DESTINATIONS_CAROUSEL_ID = "share destinations carousel";
    private final Context mCtx;
    private final R0 mViewCtrl;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.airbnb.epoxy.b0<C3593g1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CollectionItemView f40871b;

        public b(CollectionItemView collectionItemView) {
            this.f40871b = collectionItemView;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Zc zc2 = viewDataBinding instanceof Zc ? (Zc) viewDataBinding : null;
            if (zc2 != null) {
                final SharePlatformEpoxyController sharePlatformEpoxyController = SharePlatformEpoxyController.this;
                final CollectionItemView collectionItemView = this.f40871b;
                zc2.f71765X.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.X
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        sharePlatformEpoxyController.mViewCtrl.z(i10, view, collectionItemView);
                    }
                });
            }
        }
    }

    public SharePlatformEpoxyController(Context mCtx, R0 mViewCtrl) {
        kotlin.jvm.internal.l.g(mCtx, "mCtx");
        kotlin.jvm.internal.l.g(mViewCtrl, "mViewCtrl");
        this.mCtx = mCtx;
        this.mViewCtrl = mViewCtrl;
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33095b0 = true;
        }
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public void buildModels(V data) {
        if (data != null) {
            ArrayList<CollectionItemView> arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = data.f40897a.size();
            for (int i10 = 0; i10 < size; i10++) {
                CollectionItemView itemAtIndex = data.getItemAtIndex(i10);
                if (kotlin.jvm.internal.l.c(itemAtIndex.getId(), com.apple.android.music.utils.G.f51105b)) {
                    C3251a1 c3251a1 = new C3251a1();
                    c3251a1.p(itemAtIndex.getId());
                    String title = itemAtIndex.getTitle();
                    c3251a1.t();
                    c3251a1.f38290k = title;
                    add(c3251a1);
                } else if (itemAtIndex.getContentType() == 17) {
                    arrayList.add(itemAtIndex);
                } else {
                    arrayList2.add(itemAtIndex);
                }
            }
            if (!arrayList2.isEmpty()) {
                AbstractC3245w<?> v9 = new com.apple.android.music.V();
                v9.q(SHARE_DESTINATIONS_CAROUSEL_ID, DIVIDER_ID, "top");
                add(v9);
                p054c8.a aVar = new p054c8.a();
                aVar.p(SHARE_DESTINATIONS_CAROUSEL_ID);
                aVar.G(4.5f);
                int dimensionPixelSize = this.mCtx.getResources().getDimensionPixelSize(R.dimen.app_grid_end_spacing);
                int dimensionPixelSize2 = this.mCtx.getResources().getDimensionPixelSize(R.dimen.smaller_margin_8);
                aVar.K(new Carousel.b(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, !arrayList.isEmpty() ? 0 : dimensionPixelSize2, dimensionPixelSize2));
                Object[] array = arrayList2.toArray(new CollectionItemView[0]);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : array) {
                    CollectionItemView collectionItemView = (CollectionItemView) obj;
                    C3593g1 c3593g1 = new C3593g1();
                    c3593g1.p(collectionItemView.getId());
                    Drawable iconDrawable = collectionItemView.getIconDrawable();
                    c3593g1.t();
                    c3593g1.l = iconDrawable;
                    String title2 = collectionItemView.getTitle();
                    c3593g1.t();
                    c3593g1.f43134x = title2;
                    b bVar = new b(collectionItemView);
                    c3593g1.t();
                    c3593g1.f43133k = bVar;
                    arrayList3.add(c3593g1);
                }
                aVar.F(arrayList3);
                add(aVar);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            AbstractC3245w<?> j10 = new J1();
            j10.q(SHARE_DESTINATIONS_CAROUSEL_ID, DIVIDER_ID, "bottom");
            add(j10);
            for (CollectionItemView collectionItemView2 : arrayList) {
                C3611j1 c3611j1 = new C3611j1();
                c3611j1.p(collectionItemView2.getId());
                c3611j1.t();
                c3611j1.f43593k = collectionItemView2;
                R0 r10 = this.mViewCtrl;
                c3611j1.t();
                c3611j1.l = r10;
                int itemPosition = data.getItemPosition(collectionItemView2);
                c3611j1.t();
                c3611j1.f43594x = itemPosition;
                add(c3611j1);
            }
        }
    }
}
