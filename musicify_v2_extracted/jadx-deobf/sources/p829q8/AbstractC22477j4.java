package p829q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.j4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22477j4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f74408X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f74409Y;

    /* JADX INFO: renamed from: Z */
    public final ImageView f74410Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextButton f74411a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f74412b0;

    public AbstractC22477j4(View view, ImageView imageView, InterfaceC8877f interfaceC8877f, CustomTextButton customTextButton, CustomTextView customTextView, CustomTextView customTextView2) {
        super(interfaceC8877f, view, 0);
        this.f74408X = customTextView;
        this.f74409Y = customTextView2;
        this.f74410Z = imageView;
        this.f74411a0 = customTextButton;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28947o0(boolean z10);
}
