package p829q8;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.CustomTextButton;

/* JADX INFO: renamed from: q8.h4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22441h4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ImageView f74222X;

    /* JADX INFO: renamed from: Y */
    public final View f74223Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextButton f74224Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomEditText f74225a0;

    /* JADX INFO: renamed from: b0 */
    public final ConstraintLayout f74226b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f74227c0;

    /* JADX INFO: renamed from: d0 */
    public boolean f74228d0;

    public AbstractC22441h4(InterfaceC8877f interfaceC8877f, View view, ImageView imageView, View view2, CustomTextButton customTextButton, CustomEditText customEditText, ConstraintLayout constraintLayout) {
        super(interfaceC8877f, view, 0);
        this.f74222X = imageView;
        this.f74223Y = view2;
        this.f74224Z = customTextButton;
        this.f74225a0 = customEditText;
        this.f74226b0 = constraintLayout;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28926o0(boolean z10);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28927p0(boolean z10);
}
