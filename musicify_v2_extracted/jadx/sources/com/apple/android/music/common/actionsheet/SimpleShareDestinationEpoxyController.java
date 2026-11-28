package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.TypedEpoxyController;
import com.apple.android.music.C3251a1;
import com.apple.android.music.C3593g1;
import com.apple.android.music.C3605h1;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import kotlin.Metadata;
import p338q8.Zc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00162\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "Lcom/apple/android/music/common/actionsheet/V;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/common/R0;", "mViewCtrl", "", "mSpreadItems", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/common/R0;Z)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "data", "buildModels", "(Lcom/apple/android/music/common/actionsheet/V;)V", "Landroid/content/Context;", "Lcom/apple/android/music/common/R0;", "Z", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SimpleShareDestinationEpoxyController extends TypedEpoxyController<V> {
    public static final int $stable = 8;
    private static final String LAST_ID = "last";
    private static final String SPACER_ID = "spacer";
    private final Context mCtx;
    private final boolean mSpreadItems;
    private final R0 mViewCtrl;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.airbnb.epoxy.b0<C3593g1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CollectionItemView f40875b;

        public b(CollectionItemView collectionItemView) {
            this.f40875b = collectionItemView;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Zc zc2 = viewDataBinding instanceof Zc ? (Zc) viewDataBinding : null;
            if (zc2 != null) {
                final SimpleShareDestinationEpoxyController simpleShareDestinationEpoxyController = SimpleShareDestinationEpoxyController.this;
                final CollectionItemView collectionItemView = this.f40875b;
                zc2.f71765X.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.Y
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        simpleShareDestinationEpoxyController.mViewCtrl.z(i10, view, collectionItemView);
                    }
                });
            }
        }
    }

    public SimpleShareDestinationEpoxyController(Context mCtx, R0 mViewCtrl, boolean z10) {
        kotlin.jvm.internal.l.g(mCtx, "mCtx");
        kotlin.jvm.internal.l.g(mViewCtrl, "mViewCtrl");
        this.mCtx = mCtx;
        this.mViewCtrl = mViewCtrl;
        this.mSpreadItems = z10;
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
            ArrayList arrayList = new ArrayList();
            ArrayList<CollectionItemView> arrayList2 = new ArrayList();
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
            for (CollectionItemView collectionItemView : arrayList2) {
                if (this.mSpreadItems) {
                    AbstractC3245w<?> c3605h1 = new C3605h1();
                    c3605h1.q(collectionItemView.getId(), SPACER_ID);
                    add(c3605h1);
                }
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
                add(c3593g1);
            }
            if (this.mSpreadItems) {
                AbstractC3245w<?> c3605h2 = new C3605h1();
                c3605h2.q(LAST_ID, SPACER_ID);
                add(c3605h2);
            }
        }
    }
}
