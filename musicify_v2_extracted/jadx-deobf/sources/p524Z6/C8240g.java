package p524Z6;

import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import java.util.Iterator;
import java.util.List;
import p829q8.InterfaceC22696w0;

/* JADX INFO: renamed from: Z6.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8240g extends AbstractC8234a<List<CollectionItemView>> {
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: f */
    public final int mo10768f(int i10) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: l */
    public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        AbstractC8234a.b bVar = (AbstractC8234a.b) abstractC9399D;
        ViewDataBinding viewDataBinding = bVar.f28599u;
        Boolean bool = Boolean.FALSE;
        viewDataBinding.mo11688j0(13, bool);
        ViewDataBinding viewDataBinding2 = bVar.f28599u;
        viewDataBinding2.mo11688j0(219, bool);
        List<CollectionItemView> listM8628w = m8628w(i10);
        Iterator<CollectionItemView> it = listM8628w.iterator();
        while (it.hasNext()) {
            m10764x(i10, it.next());
        }
        InterfaceC11571R0 interfaceC11571R0 = this.f28590g;
        if (interfaceC11571R0 == null) {
            throw new RuntimeException("Dont let the view controller be null!");
        }
        InterfaceC22696w0 interfaceC22696w0 = this.f28591h;
        int i11 = this.f28592i;
        viewDataBinding2.mo11688j0(85, listM8628w);
        Iterator<CollectionItemView> it2 = listM8628w.iterator();
        while (it2.hasNext()) {
            bVar.f28600v.add(it2.next().getId());
        }
        viewDataBinding2.mo11688j0(95, interfaceC11571R0);
        viewDataBinding2.mo11688j0(336, Integer.valueOf(bVar.m13514c()));
        viewDataBinding2.mo11688j0(45, interfaceC22696w0);
        viewDataBinding2.mo11688j0(C13449BR.moduleFcKind, Integer.valueOf(i11));
        viewDataBinding2.mo11688j0(C13449BR.structureController, null);
        viewDataBinding2.m11694n();
    }
}
