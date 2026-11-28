package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.CustomTextButton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class H5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f70087X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final View f70088Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextButton f70089Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomEditText f70090a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ConstraintLayout f70091b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final FrameLayout f70092c0;

    public H5(f fVar, View view, ImageView imageView, View view2, CustomTextButton customTextButton, CustomEditText customEditText, ConstraintLayout constraintLayout, FrameLayout frameLayout) {
        super(fVar, view, 0);
        this.f70087X = imageView;
        this.f70088Y = view2;
        this.f70089Z = customTextButton;
        this.f70090a0 = customEditText;
        this.f70091b0 = constraintLayout;
        this.f70092c0 = frameLayout;
    }
}
