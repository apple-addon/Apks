package p338q8;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.MaskingView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eg extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final MaterialCardView f72270X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ConstraintLayout f72271Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ImageView f72272Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final MaskingView f72273a0;

    public eg(f fVar, View view, MaterialCardView materialCardView, ConstraintLayout constraintLayout, ImageView imageView, MaskingView maskingView) {
        super(fVar, view, 0);
        this.f72270X = materialCardView;
        this.f72271Y = constraintLayout;
        this.f72272Z = imageView;
        this.f72273a0 = maskingView;
    }
}
