package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.common.views.DialogFrameLayout;

/* JADX INFO: renamed from: q8.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22225V extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final AbstractC22745yf f72994X;

    /* JADX INFO: renamed from: Y */
    public final ComposeView f72995Y;

    /* JADX INFO: renamed from: Z */
    public final CoordinatorLayout f72996Z;

    /* JADX INFO: renamed from: a0 */
    public final DialogFrameLayout f72997a0;

    /* JADX INFO: renamed from: b0 */
    public final FrameLayout f72998b0;

    /* JADX INFO: renamed from: c0 */
    public AbstractC9138H<Integer> f72999c0;

    /* JADX INFO: renamed from: d0 */
    public AbstractC9138H<Integer> f73000d0;

    /* JADX INFO: renamed from: e0 */
    public String f73001e0;

    public AbstractC22225V(InterfaceC8877f interfaceC8877f, View view, AbstractC22745yf abstractC22745yf, ComposeView composeView, CoordinatorLayout coordinatorLayout, DialogFrameLayout dialogFrameLayout, FrameLayout frameLayout) {
        super(interfaceC8877f, view, 3);
        this.f72994X = abstractC22745yf;
        this.f72995Y = composeView;
        this.f72996Z = coordinatorLayout;
        this.f72997a0 = dialogFrameLayout;
        this.f72998b0 = frameLayout;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28794o0(AbstractC9138H<Integer> abstractC9138H);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28795p0(AbstractC9138H<Integer> abstractC9138H);
}
