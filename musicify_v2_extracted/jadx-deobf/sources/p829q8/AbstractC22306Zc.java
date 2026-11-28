package p829q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.Zc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22306Zc extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ConstraintLayout f73473X;

    /* JADX INFO: renamed from: Y */
    public final ImageView f73474Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f73475Z;

    /* JADX INFO: renamed from: a0 */
    public Drawable f73476a0;

    /* JADX INFO: renamed from: b0 */
    public String f73477b0;

    public AbstractC22306Zc(View view, ImageView imageView, ConstraintLayout constraintLayout, InterfaceC8877f interfaceC8877f, CustomTextView customTextView) {
        super(interfaceC8877f, view, 0);
        this.f73473X = constraintLayout;
        this.f73474Y = imageView;
        this.f73475Z = customTextView;
    }
}
