package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.M7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22081M7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomImageView f72234X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f72235Y;

    /* JADX INFO: renamed from: Z */
    public CollectionItemView f72236Z;

    /* JADX INFO: renamed from: a0 */
    public InterfaceC11571R0 f72237a0;

    /* JADX INFO: renamed from: b0 */
    public int f72238b0;

    /* JADX INFO: renamed from: c0 */
    public final View f72239c0;

    /* JADX INFO: renamed from: d0 */
    public final View f72240d0;

    /* JADX INFO: renamed from: e0 */
    public final View f72241e0;

    /* JADX INFO: renamed from: f0 */
    public final View f72242f0;

    public AbstractC22081M7(InterfaceC8877f interfaceC8877f, View view, ImageView imageView, FrameLayout frameLayout, CustomImageView customImageView, FrameLayout frameLayout2, CustomImageView customImageView2, CustomTextView customTextView) {
        super(interfaceC8877f, view, 1);
        this.f72239c0 = imageView;
        this.f72240d0 = frameLayout;
        this.f72234X = customImageView;
        this.f72241e0 = frameLayout2;
        this.f72242f0 = customImageView2;
        this.f72235Y = customTextView;
    }

    public AbstractC22081M7(View view, View view2, InterfaceC8877f interfaceC8877f, CustomImageView customImageView, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3, CustomTextView customTextView4) {
        super(interfaceC8877f, view, 1);
        this.f72235Y = customTextView;
        this.f72239c0 = customTextView2;
        this.f72242f0 = view2;
        this.f72234X = customImageView;
        this.f72240d0 = customTextView3;
        this.f72241e0 = customTextView4;
    }
}
