package p829q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.common.views.TintableImageView;
import java.io.Serializable;

/* JADX INFO: renamed from: q8.s6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22634s6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f75133X;

    /* JADX INFO: renamed from: Y */
    public final View f75134Y;

    /* JADX INFO: renamed from: Z */
    public final View f75135Z;

    /* JADX INFO: renamed from: a0 */
    public final View f75136a0;

    /* JADX INFO: renamed from: b0 */
    public Object f75137b0;

    /* JADX INFO: renamed from: c0 */
    public Object f75138c0;

    /* JADX INFO: renamed from: d0 */
    public Object f75139d0;

    /* JADX INFO: renamed from: e0 */
    public Serializable f75140e0;

    public AbstractC22634s6(InterfaceC8877f interfaceC8877f, View view, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3, CustomTextView customTextView4) {
        super(interfaceC8877f, view, 0);
        this.f75133X = customTextView;
        this.f75134Y = customTextView2;
        this.f75135Z = customTextView3;
        this.f75136a0 = customTextView4;
    }

    public AbstractC22634s6(InterfaceC8877f interfaceC8877f, View view, CustomTextButton customTextButton, View view2, ConstraintLayout constraintLayout, CustomTextView customTextView, CustomTextView customTextView2) {
        super(interfaceC8877f, view, 0);
        this.f75134Y = customTextButton;
        this.f75135Z = view2;
        this.f75136a0 = constraintLayout;
        this.f75133X = customTextView;
        this.f75137b0 = customTextView2;
    }

    public AbstractC22634s6(InterfaceC8877f interfaceC8877f, View view, TintableImageView tintableImageView, LinearLayout linearLayout, CustomTextView customTextView, ExpandCollapseTextView expandCollapseTextView, CustomImageView customImageView, ImageView imageView) {
        super(interfaceC8877f, view, 2);
        this.f75134Y = tintableImageView;
        this.f75135Z = linearLayout;
        this.f75133X = customTextView;
        this.f75136a0 = expandCollapseTextView;
        this.f75137b0 = customImageView;
        this.f75138c0 = imageView;
    }
}
