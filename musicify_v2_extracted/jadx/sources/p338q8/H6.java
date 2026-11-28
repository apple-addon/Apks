package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class H6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f70093X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ConstraintLayout f70094Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public H<String> f70095Z;

    public H6(View view, ConstraintLayout constraintLayout, f fVar, CustomTextView customTextView) {
        super(fVar, view, 1);
        this.f70093X = customTextView;
        this.f70094Y = constraintLayout;
    }

    public abstract void o0(H<String> h3);
}
