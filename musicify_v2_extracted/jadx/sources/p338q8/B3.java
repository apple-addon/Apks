package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class B3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ConstraintLayout f69595X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f69596Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f69597Z;

    public B3(View view, ConstraintLayout constraintLayout, f fVar, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f69595X = constraintLayout;
        this.f69596Y = customTextView;
    }

    public abstract void o0(boolean z10);
}
