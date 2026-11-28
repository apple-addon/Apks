package p027B5;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: B5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0243d implements RecyclerView.InterfaceC9415p {
    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9415p
    /* JADX INFO: renamed from: d */
    public final void mo507d(View view) {
        RecyclerView.C9414o c9414o = (RecyclerView.C9414o) view.getLayoutParams();
        if (((ViewGroup.MarginLayoutParams) c9414o).width != -1 || ((ViewGroup.MarginLayoutParams) c9414o).height != -1) {
            throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9415p
    /* JADX INFO: renamed from: b */
    public final void mo506b(View view) {
    }
}
