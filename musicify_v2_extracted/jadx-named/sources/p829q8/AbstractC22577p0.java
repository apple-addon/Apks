package p829q8;

import android.view.View;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.library.FastScroller;

/* JADX INFO: renamed from: q8.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22577p0 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ConstraintLayout f74871X;

    /* JADX INFO: renamed from: Y */
    public final FastScroller f74872Y;

    /* JADX INFO: renamed from: Z */
    public final ComposeView f74873Z;

    /* JADX INFO: renamed from: a0 */
    public final AbstractC22241Vf f74874a0;

    /* JADX INFO: renamed from: b0 */
    public final AbstractC22192T0 f74875b0;

    /* JADX INFO: renamed from: c0 */
    public final ExclusiveViewPoolEpoxyRecyclerView f74876c0;

    /* JADX INFO: renamed from: d0 */
    public int f74877d0;

    public AbstractC22577p0(InterfaceC8877f interfaceC8877f, View view, ConstraintLayout constraintLayout, FastScroller fastScroller, ComposeView composeView, AbstractC22241Vf abstractC22241Vf, AbstractC22192T0 abstractC22192T0, ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView) {
        super(interfaceC8877f, view, 2);
        this.f74871X = constraintLayout;
        this.f74872Y = fastScroller;
        this.f74873Z = composeView;
        this.f74874a0 = abstractC22241Vf;
        this.f74875b0 = abstractC22192T0;
        this.f74876c0 = exclusiveViewPoolEpoxyRecyclerView;
    }
}
