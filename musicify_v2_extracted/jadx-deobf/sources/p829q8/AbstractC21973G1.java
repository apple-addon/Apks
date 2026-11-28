package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SwitchCompat;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.G1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21973G1 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f71688X;

    /* JADX INFO: renamed from: Y */
    public final View f71689Y;

    /* JADX INFO: renamed from: Z */
    public CollectionItemView f71690Z;

    /* JADX INFO: renamed from: a0 */
    public InterfaceC11571R0 f71691a0;

    /* JADX INFO: renamed from: b0 */
    public int f71692b0;

    /* JADX INFO: renamed from: c0 */
    public final View f71693c0;

    /* JADX INFO: renamed from: d0 */
    public final View f71694d0;

    public AbstractC21973G1(InterfaceC8877f interfaceC8877f, View view, View view2, CustomTextView customTextView, SwitchCompat switchCompat, CustomTextView customTextView2) {
        super(interfaceC8877f, view, 1);
        this.f71689Y = view2;
        this.f71688X = customTextView;
        this.f71693c0 = switchCompat;
        this.f71694d0 = customTextView2;
    }

    public AbstractC21973G1(InterfaceC8877f interfaceC8877f, View view, View view2, LinearLayout linearLayout, TintableImageView tintableImageView, CustomTextView customTextView) {
        super(interfaceC8877f, view, 1);
        this.f71689Y = view2;
        this.f71693c0 = linearLayout;
        this.f71694d0 = tintableImageView;
        this.f71688X = customTextView;
    }

    public AbstractC21973G1(InterfaceC8877f interfaceC8877f, View view, CustomTextView customTextView, View view2, CustomImageView customImageView, CustomTextView customTextView2) {
        super(interfaceC8877f, view, 1);
        this.f71688X = customTextView;
        this.f71689Y = view2;
        this.f71693c0 = customImageView;
        this.f71694d0 = customTextView2;
    }
}
