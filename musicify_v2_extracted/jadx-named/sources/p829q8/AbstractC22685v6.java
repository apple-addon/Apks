package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.model.BaseShow;

/* JADX INFO: renamed from: q8.v6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22685v6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f75390X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f75391Y;

    /* JADX INFO: renamed from: Z */
    public final FrameLayout f75392Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f75393a0;

    /* JADX INFO: renamed from: b0 */
    public final View f75394b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomImageView f75395c0;

    /* JADX INFO: renamed from: d0 */
    public final ImageView f75396d0;

    /* JADX INFO: renamed from: e0 */
    public final ExpandCollapseTextView f75397e0;

    /* JADX INFO: renamed from: f0 */
    public InterfaceC11571R0 f75398f0;

    /* JADX INFO: renamed from: g0 */
    public BaseShow f75399g0;

    public AbstractC22685v6(InterfaceC8877f interfaceC8877f, View view, CustomTextView customTextView, CustomTextView customTextView2, FrameLayout frameLayout, CustomTextView customTextView3, View view2, CustomImageView customImageView, ImageView imageView, ExpandCollapseTextView expandCollapseTextView) {
        super(interfaceC8877f, view, 2);
        this.f75390X = customTextView;
        this.f75391Y = customTextView2;
        this.f75392Z = frameLayout;
        this.f75393a0 = customTextView3;
        this.f75394b0 = view2;
        this.f75395c0 = customImageView;
        this.f75396d0 = imageView;
        this.f75397e0 = expandCollapseTextView;
    }
}
