package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.CustomTextButton;

/* JADX INFO: renamed from: q8.H5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21994H5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ImageView f71795X;

    /* JADX INFO: renamed from: Y */
    public final View f71796Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextButton f71797Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomEditText f71798a0;

    /* JADX INFO: renamed from: b0 */
    public final ConstraintLayout f71799b0;

    /* JADX INFO: renamed from: c0 */
    public final FrameLayout f71800c0;

    public AbstractC21994H5(InterfaceC8877f interfaceC8877f, View view, ImageView imageView, View view2, CustomTextButton customTextButton, CustomEditText customEditText, ConstraintLayout constraintLayout, FrameLayout frameLayout) {
        super(interfaceC8877f, view, 0);
        this.f71795X = imageView;
        this.f71796Y = view2;
        this.f71797Z = customTextButton;
        this.f71798a0 = customEditText;
        this.f71799b0 = constraintLayout;
        this.f71800c0 = frameLayout;
    }
}
