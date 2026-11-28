package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: q8.B5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21892B5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final RecyclerView f71317X;

    /* JADX INFO: renamed from: Y */
    public final FrameLayout f71318Y;

    public AbstractC21892B5(View view, FrameLayout frameLayout, InterfaceC8877f interfaceC8877f, RecyclerView recyclerView) {
        super(interfaceC8877f, view, 0);
        this.f71317X = recyclerView;
        this.f71318Y = frameLayout;
    }
}
