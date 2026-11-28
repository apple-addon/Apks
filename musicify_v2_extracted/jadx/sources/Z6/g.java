package Z6;

import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import java.util.Iterator;
import java.util.List;
import p338q8.InterfaceC6171w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends a<List<CollectionItemView>> {
    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int i10) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(RecyclerView.D d10, int i10) {
        a.b bVar = (a.b) d10;
        ViewDataBinding viewDataBinding = bVar.f28200u;
        Boolean bool = Boolean.FALSE;
        viewDataBinding.j0(13, bool);
        ViewDataBinding viewDataBinding2 = bVar.f28200u;
        viewDataBinding2.j0(219, bool);
        List<CollectionItemView> listW = w(i10);
        Iterator<CollectionItemView> it = listW.iterator();
        while (it.hasNext()) {
            x(i10, it.next());
        }
        R0 r10 = this.f28192g;
        if (r10 == null) {
            throw new RuntimeException("Dont let the view controller be null!");
        }
        InterfaceC6171w0 interfaceC6171w0 = this.f28193h;
        int i11 = this.f28194i;
        viewDataBinding2.j0(85, listW);
        Iterator<CollectionItemView> it2 = listW.iterator();
        while (it2.hasNext()) {
            bVar.f28201v.add(it2.next().getId());
        }
        viewDataBinding2.j0(95, r10);
        viewDataBinding2.j0(336, Integer.valueOf(bVar.c()));
        viewDataBinding2.j0(45, interfaceC6171w0);
        viewDataBinding2.j0(BR.moduleFcKind, Integer.valueOf(i11));
        viewDataBinding2.j0(BR.structureController, null);
        viewDataBinding2.n();
    }
}
