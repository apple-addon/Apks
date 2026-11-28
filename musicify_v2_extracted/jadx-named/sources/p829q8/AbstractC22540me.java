package p829q8;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.BaseCollectionItemView;

/* JADX INFO: renamed from: q8.me */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22540me extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ImageView f74688X;

    /* JADX INFO: renamed from: Y */
    public final ImageView f74689Y;

    /* JADX INFO: renamed from: Z */
    public final ImageView f74690Z;

    /* JADX INFO: renamed from: a0 */
    public final ConstraintLayout f74691a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomTextView f74692b0;

    /* JADX INFO: renamed from: c0 */
    public BaseCollectionItemView f74693c0;

    /* JADX INFO: renamed from: d0 */
    public String f74694d0;

    /* JADX INFO: renamed from: e0 */
    public Boolean f74695e0;

    public AbstractC22540me(View view, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout, InterfaceC8877f interfaceC8877f, CustomTextView customTextView) {
        super(interfaceC8877f, view, 1);
        this.f74688X = imageView;
        this.f74689Y = imageView2;
        this.f74690Z = imageView3;
        this.f74691a0 = constraintLayout;
        this.f74692b0 = customTextView;
    }
}
