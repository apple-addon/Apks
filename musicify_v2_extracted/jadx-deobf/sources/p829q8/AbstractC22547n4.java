package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import eightbitlab.com.blurview.BlurTarget;

/* JADX INFO: renamed from: q8.n4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22547n4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final FrameLayout f74743X;

    /* JADX INFO: renamed from: Y */
    public final BlurTarget f74744Y;

    /* JADX INFO: renamed from: Z */
    public final ComposeView f74745Z;

    /* JADX INFO: renamed from: a0 */
    public final ExclusiveViewPoolEpoxyRecyclerView f74746a0;

    public AbstractC22547n4(InterfaceC8877f interfaceC8877f, View view, FrameLayout frameLayout, BlurTarget blurTarget, ComposeView composeView, ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView) {
        super(interfaceC8877f, view, 0);
        this.f74743X = frameLayout;
        this.f74744Y = blurTarget;
        this.f74745Z = composeView;
        this.f74746a0 = exclusiveViewPoolEpoxyRecyclerView;
    }
}
