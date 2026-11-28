package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.TypedEpoxyController;
import com.apple.android.music.C10609a1;
import com.apple.android.music.C12387g1;
import com.apple.android.music.C12442h1;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15495G;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22306Zc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00162\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "Lcom/apple/android/music/common/actionsheet/V;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/common/R0;", "mViewCtrl", "", "mSpreadItems", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/common/R0;Z)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "data", "buildModels", "(Lcom/apple/android/music/common/actionsheet/V;)V", "Landroid/content/Context;", "Lcom/apple/android/music/common/R0;", "Z", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SimpleShareDestinationEpoxyController extends TypedEpoxyController<C11650V> {
    public static final int $stable = 8;
    private static final String LAST_ID = "last";
    private static final String SPACER_ID = "spacer";
    private final Context mCtx;
    private final boolean mSpreadItems;
    private final InterfaceC11571R0 mViewCtrl;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.SimpleShareDestinationEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11646b implements InterfaceC10411b0<C12387g1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CollectionItemView f42066b;

        public C11646b(CollectionItemView collectionItemView) {
            this.f42066b = collectionItemView;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22306Zc abstractC22306Zc = viewDataBinding instanceof AbstractC22306Zc ? (AbstractC22306Zc) viewDataBinding : null;
            if (abstractC22306Zc != null) {
                final SimpleShareDestinationEpoxyController simpleShareDestinationEpoxyController = SimpleShareDestinationEpoxyController.this;
                final CollectionItemView collectionItemView = this.f42066b;
                abstractC22306Zc.f73473X.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.Y
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        simpleShareDestinationEpoxyController.mViewCtrl.mo2737z(i10, view, collectionItemView);
                    }
                });
            }
        }
    }

    public SimpleShareDestinationEpoxyController(Context mCtx, InterfaceC11571R0 mViewCtrl, boolean z10) {
        C19981l.m26525g(mCtx, "mCtx");
        C19981l.m26525g(mViewCtrl, "mViewCtrl");
        this.mCtx = mCtx;
        this.mViewCtrl = mViewCtrl;
        this.mSpreadItems = z10;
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
            ArrayList arrayList = new ArrayList();
            ArrayList<CollectionItemView> arrayList2 = new ArrayList();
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
            for (CollectionItemView collectionItemView : arrayList2) {
                if (this.mSpreadItems) {
                    AbstractC10469w<?> c12442h1 = new C12442h1();
                    c12442h1.m14989q(collectionItemView.getId(), SPACER_ID);
                    add(c12442h1);
                }
                C12387g1 c12387g1 = new C12387g1();
                c12387g1.m14988p(collectionItemView.getId());
                Drawable iconDrawable = collectionItemView.getIconDrawable();
                c12387g1.m14991t();
                c12387g1.f44349l = iconDrawable;
                String title2 = collectionItemView.getTitle();
                c12387g1.m14991t();
                c12387g1.f44350x = title2;
                C11646b c11646b = new C11646b(collectionItemView);
                c12387g1.m14991t();
                c12387g1.f44348k = c11646b;
                add(c12387g1);
            }
            if (this.mSpreadItems) {
                AbstractC10469w<?> c12442h2 = new C12442h1();
                c12442h2.m14989q(LAST_ID, SPACER_ID);
                add(c12442h2);
            }
        }
    }
}
