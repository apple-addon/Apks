package p202Ja;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import java.util.HashSet;
import p524Z6.C8237d;
import p829q8.C22245W2;

/* JADX INFO: renamed from: Ja.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class C2855a extends C8237d {

    /* JADX INFO: renamed from: s */
    public HashSet<Integer> f9408s;

    /* JADX INFO: renamed from: t */
    public C22245W2 f9409t;

    @Override // p524Z6.C8237d, androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: y */
    public final void mo196l(C8237d.b bVar, int i10) {
        bVar.f28620u.mo11688j0(219, Boolean.valueOf(this.f28606g));
        CollectionItemView itemAtIndex = this.f28603d.getItemAtIndex(i10);
        ViewDataBinding viewDataBinding = bVar.f28620u;
        if (itemAtIndex != null && this.f28606g) {
            if (this.f9408s.contains(Integer.valueOf(i10))) {
                viewDataBinding.mo11688j0(C13449BR.isItemSelected, Boolean.TRUE);
            } else {
                viewDataBinding.mo11688j0(C13449BR.isItemSelected, Boolean.FALSE);
            }
        }
        if (itemAtIndex != null) {
            bVar.m10774s(itemAtIndex, m10769w(viewDataBinding.f31017d.getContext()), this.f9409t, null);
        }
    }
}
