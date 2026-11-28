package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.TintableImageView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Z extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final TintableImageView f71663X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextButton f71664Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextButton f71665Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ConstraintLayout f71666a0;

    public Z(f fVar, View view, TintableImageView tintableImageView, CustomTextButton customTextButton, CustomTextButton customTextButton2, ConstraintLayout constraintLayout) {
        super(fVar, view, 0);
        this.f71663X = tintableImageView;
        this.f71664Y = customTextButton;
        this.f71665Z = customTextButton2;
        this.f71666a0 = constraintLayout;
    }
}
