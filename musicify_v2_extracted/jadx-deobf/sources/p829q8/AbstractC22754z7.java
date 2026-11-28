package p829q8;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.library.model.LibrarySections;

/* JADX INFO: renamed from: q8.z7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22754z7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final View f75743X;

    /* JADX INFO: renamed from: Y */
    public final ImageView f75744Y;

    /* JADX INFO: renamed from: Z */
    public final ImageView f75745Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f75746a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomCheckBox f75747b0;

    /* JADX INFO: renamed from: c0 */
    public final ConstraintLayout f75748c0;

    /* JADX INFO: renamed from: d0 */
    public LibrarySections f75749d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f75750e0;

    /* JADX INFO: renamed from: f0 */
    public boolean f75751f0;

    /* JADX INFO: renamed from: g0 */
    public boolean f75752g0;

    /* JADX INFO: renamed from: h0 */
    public Float f75753h0;

    /* JADX INFO: renamed from: i0 */
    public View.OnClickListener f75754i0;

    /* JADX INFO: renamed from: j0 */
    public CompoundButton.OnCheckedChangeListener f75755j0;

    public AbstractC22754z7(InterfaceC8877f interfaceC8877f, View view, View view2, ImageView imageView, ImageView imageView2, CustomTextView customTextView, CustomCheckBox customCheckBox, ConstraintLayout constraintLayout) {
        super(interfaceC8877f, view, 0);
        this.f75743X = view2;
        this.f75744Y = imageView;
        this.f75745Z = imageView2;
        this.f75746a0 = customTextView;
        this.f75747b0 = customCheckBox;
        this.f75748c0 = constraintLayout;
    }
}
