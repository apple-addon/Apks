package p524Z6;

import android.content.Context;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ConnectPost;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13641a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p637f8.C18417c;
import p829q8.InterfaceC22696w0;

/* JADX INFO: renamed from: Z6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8238e extends AbstractC8234a<CollectionItemView> {

    /* JADX INFO: renamed from: p */
    public static final Object f28626p = new Object();

    /* JADX INFO: renamed from: o */
    public C13641a f28627o;

    public C8238e(Context context, C12175x c12175x) {
        super(context, c12175x, C18417c.f59549a);
        this.f28627o = C13641a.f47589g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: f */
    public final int mo10768f(int i10) {
        return this.f28589f.mo5658d(i10, m8628w(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: m */
    public final void mo10765m(RecyclerView.AbstractC9399D abstractC9399D, int i10, List list) {
        AbstractC8234a.b bVar = (AbstractC8234a.b) abstractC9399D;
        CollectionItemView collectionItemViewM8628w = m8628w(i10);
        if (collectionItemViewM8628w != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (it.next() != f28626p) {
                }
            }
            bVar.f28599u.mo11688j0(240, Boolean.valueOf(this.f28627o.m17280d(collectionItemViewM8628w)));
            bVar.f28599u.m11694n();
            return;
        }
        mo196l(bVar, i10);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0065  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final void mo196l(AbstractC8234a.b bVar, int i10) {
        ViewDataBinding viewDataBinding = bVar.f28599u;
        Boolean bool = Boolean.FALSE;
        viewDataBinding.mo11688j0(13, bool);
        ViewDataBinding viewDataBinding2 = bVar.f28599u;
        viewDataBinding2.mo11688j0(219, bool);
        CollectionItemView collectionItemViewM8628w = m8628w(i10);
        if (collectionItemViewM8628w != null) {
            viewDataBinding2.mo11688j0(240, Boolean.valueOf(this.f28627o.m17280d(collectionItemViewM8628w)));
            InterfaceC11571R0 interfaceC11571R0 = this.f28590g;
            if (interfaceC11571R0 == null) {
                throw new RuntimeException("Dont let the view controller be null!");
            }
            InterfaceC22696w0 interfaceC22696w0 = this.f28591h;
            int i11 = this.f28592i;
            viewDataBinding2.mo11688j0(92, collectionItemViewM8628w);
            boolean zIsGroupedCollection = collectionItemViewM8628w.isGroupedCollection();
            ArrayList arrayList = bVar.f28600v;
            if (zIsGroupedCollection && (collectionItemViewM8628w instanceof PageModule)) {
                PageModule pageModule = (PageModule) collectionItemViewM8628w;
                if (pageModule.getContentItems() != null) {
                    Iterator<CollectionItemView> it = pageModule.getContentItems().iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getId());
                    }
                } else {
                    arrayList.add(collectionItemViewM8628w.getId());
                }
            } else {
                arrayList.add(collectionItemViewM8628w.getId());
            }
            viewDataBinding2.mo11688j0(95, interfaceC11571R0);
            viewDataBinding2.mo11688j0(336, Integer.valueOf(bVar.m13514c()));
            viewDataBinding2.mo11688j0(C13449BR.hideSeparatorItemAtPosition, -1);
            viewDataBinding2.mo11688j0(45, interfaceC22696w0);
            viewDataBinding2.mo11688j0(C13449BR.moduleFcKind, Integer.valueOf(i11));
            viewDataBinding2.mo11688j0(C13449BR.structureController, null);
            viewDataBinding2.mo11688j0(C13449BR.recyclerViewPool, null);
            viewDataBinding2.m11694n();
            m10764x(i10, collectionItemViewM8628w);
        }
        if (collectionItemViewM8628w != null) {
            View view = bVar.f33718a;
            if (view.getLayoutParams() instanceof StaggeredGridLayoutManager.C9428c) {
                StaggeredGridLayoutManager.C9428c c9428c = (StaggeredGridLayoutManager.C9428c) view.getLayoutParams();
                if (collectionItemViewM8628w instanceof ConnectPost) {
                    return;
                }
                c9428c.f33855f = true;
            }
        }
    }
}
