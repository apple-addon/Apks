package p338q8;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.CustomTextButton;

/* JADX INFO: renamed from: q8.h4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5922h4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f72514X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final View f72515Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextButton f72516Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomEditText f72517a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ConstraintLayout f72518b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f72519c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f72520d0;

    public AbstractC5922h4(f fVar, View view, ImageView imageView, View view2, CustomTextButton customTextButton, CustomEditText customEditText, ConstraintLayout constraintLayout) {
        super(fVar, view, 0);
        this.f72514X = imageView;
        this.f72515Y = view2;
        this.f72516Z = customTextButton;
        this.f72517a0 = customEditText;
        this.f72518b0 = constraintLayout;
    }

    public abstract void o0(boolean z10);

    public abstract void p0(boolean z10);
}
