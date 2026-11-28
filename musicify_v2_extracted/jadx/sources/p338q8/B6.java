package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class B6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f69611X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ConstraintLayout f69612Y;

    public B6(View view, ConstraintLayout constraintLayout, f fVar, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f69611X = customTextView;
        this.f69612Y = constraintLayout;
    }
}
