package p829q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.u7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22669u7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomCheckBox f75328X;

    /* JADX INFO: renamed from: Y */
    public CollectionItemView f75329Y;

    /* JADX INFO: renamed from: Z */
    public boolean f75330Z;

    /* JADX INFO: renamed from: a0 */
    public InterfaceC11571R0 f75331a0;

    /* JADX INFO: renamed from: b0 */
    public int f75332b0;

    /* JADX INFO: renamed from: c0 */
    public final View f75333c0;

    /* JADX INFO: renamed from: d0 */
    public final View f75334d0;

    /* JADX INFO: renamed from: e0 */
    public Object f75335e0;

    public AbstractC22669u7(InterfaceC8877f interfaceC8877f, View view, ImageView imageView, CustomTextView customTextView, CustomCheckBox customCheckBox, ImageView imageView2) {
        super(interfaceC8877f, view, 1);
        this.f75333c0 = imageView;
        this.f75334d0 = customTextView;
        this.f75328X = customCheckBox;
        this.f75335e0 = imageView2;
    }

    public AbstractC22669u7(InterfaceC8877f interfaceC8877f, View view, View view2, CustomCheckBox customCheckBox, CustomImageView customImageView) {
        super(interfaceC8877f, view, 1);
        this.f75333c0 = view2;
        this.f75328X = customCheckBox;
        this.f75334d0 = customImageView;
    }
}
