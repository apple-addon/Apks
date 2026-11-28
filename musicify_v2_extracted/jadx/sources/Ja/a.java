package Ja;

import Z6.d;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import java.util.HashSet;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class a extends d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public HashSet<Integer> f9296s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public W2 f9297t;

    @Override // Z6.d, androidx.recyclerview.widget.RecyclerView.f
    /* JADX INFO: renamed from: y */
    public final void l(d.b bVar, int i10) {
        bVar.f28219u.j0(219, Boolean.valueOf(this.f28206g));
        CollectionItemView itemAtIndex = this.f28203d.getItemAtIndex(i10);
        ViewDataBinding viewDataBinding = bVar.f28219u;
        if (itemAtIndex != null && this.f28206g) {
            if (this.f9296s.contains(Integer.valueOf(i10))) {
                viewDataBinding.j0(BR.isItemSelected, Boolean.TRUE);
            } else {
                viewDataBinding.j0(BR.isItemSelected, Boolean.FALSE);
            }
        }
        if (itemAtIndex != null) {
            bVar.s(itemAtIndex, w(viewDataBinding.f30564d.getContext()), this.f9297t, null);
        }
    }
}
