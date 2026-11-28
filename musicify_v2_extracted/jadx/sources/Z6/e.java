package Z6;

import android.content.Context;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ConnectPost;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.C3882a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p338q8.InterfaceC6171w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends a<CollectionItemView> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Object f28224p = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C3882a f28225o;

    public e(Context context, C3568x c3568x) {
        super(context, c3568x, p119f8.c.f58006a);
        this.f28225o = C3882a.f46318g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int i10) {
        return this.f28191f.d(i10, w(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void m(RecyclerView.D d10, int i10, List list) {
        a.b bVar = (a.b) d10;
        CollectionItemView collectionItemViewW = w(i10);
        if (collectionItemViewW != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (it.next() != f28224p) {
                }
            }
            bVar.f28200u.j0(240, Boolean.valueOf(this.f28225o.d(collectionItemViewW)));
            bVar.f28200u.n();
            return;
        }
        l(bVar, i10);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0065  */
    @Override // androidx.recyclerview.widget.RecyclerView.f
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final void l(a.b bVar, int i10) {
        ViewDataBinding viewDataBinding = bVar.f28200u;
        Boolean bool = Boolean.FALSE;
        viewDataBinding.j0(13, bool);
        ViewDataBinding viewDataBinding2 = bVar.f28200u;
        viewDataBinding2.j0(219, bool);
        CollectionItemView collectionItemViewW = w(i10);
        if (collectionItemViewW != null) {
            viewDataBinding2.j0(240, Boolean.valueOf(this.f28225o.d(collectionItemViewW)));
            R0 r10 = this.f28192g;
            if (r10 == null) {
                throw new RuntimeException("Dont let the view controller be null!");
            }
            InterfaceC6171w0 interfaceC6171w0 = this.f28193h;
            int i11 = this.f28194i;
            viewDataBinding2.j0(92, collectionItemViewW);
            boolean zIsGroupedCollection = collectionItemViewW.isGroupedCollection();
            ArrayList arrayList = bVar.f28201v;
            if (zIsGroupedCollection && (collectionItemViewW instanceof PageModule)) {
                PageModule pageModule = (PageModule) collectionItemViewW;
                if (pageModule.getContentItems() != null) {
                    Iterator<CollectionItemView> it = pageModule.getContentItems().iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getId());
                    }
                } else {
                    arrayList.add(collectionItemViewW.getId());
                }
            } else {
                arrayList.add(collectionItemViewW.getId());
            }
            viewDataBinding2.j0(95, r10);
            viewDataBinding2.j0(336, Integer.valueOf(bVar.c()));
            viewDataBinding2.j0(BR.hideSeparatorItemAtPosition, -1);
            viewDataBinding2.j0(45, interfaceC6171w0);
            viewDataBinding2.j0(BR.moduleFcKind, Integer.valueOf(i11));
            viewDataBinding2.j0(BR.structureController, null);
            viewDataBinding2.j0(BR.recyclerViewPool, null);
            viewDataBinding2.n();
            x(i10, collectionItemViewW);
        }
        if (collectionItemViewW != null) {
            View view = bVar.f33215a;
            if (view.getLayoutParams() instanceof StaggeredGridLayoutManager.c) {
                StaggeredGridLayoutManager.c cVar = (StaggeredGridLayoutManager.c) view.getLayoutParams();
                if (collectionItemViewW instanceof ConnectPost) {
                    return;
                }
                cVar.f33349f = true;
            }
        }
    }
}
