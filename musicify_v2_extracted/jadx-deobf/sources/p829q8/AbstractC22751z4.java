package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import eightbitlab.com.blurview.BlurTarget;

/* JADX INFO: renamed from: q8.z4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22751z4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final BlurTarget f75732X;

    /* JADX INFO: renamed from: Y */
    public final ComposeView f75733Y;

    /* JADX INFO: renamed from: Z */
    public final FrameLayout f75734Z;

    /* JADX INFO: renamed from: a0 */
    public final ScrollInterceptingEpoxyRecyclerView f75735a0;

    /* JADX INFO: renamed from: b0 */
    public final AbstractC22241Vf f75736b0;

    public AbstractC22751z4(InterfaceC8877f interfaceC8877f, View view, BlurTarget blurTarget, ComposeView composeView, FrameLayout frameLayout, ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView, AbstractC22241Vf abstractC22241Vf) {
        super(interfaceC8877f, view, 1);
        this.f75732X = blurTarget;
        this.f75733Y = composeView;
        this.f75734Z = frameLayout;
        this.f75735a0 = scrollInterceptingEpoxyRecyclerView;
        this.f75736b0 = abstractC22241Vf;
    }
}
