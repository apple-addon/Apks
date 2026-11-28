package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.player.e1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class D6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f69763X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ConstraintLayout f69764Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f69765Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public e1 f69766a0;

    public D6(View view, ConstraintLayout constraintLayout, f fVar, CustomTextView customTextView, CustomTextView customTextView2) {
        super(fVar, view, 0);
        this.f69763X = customTextView;
        this.f69764Y = constraintLayout;
        this.f69765Z = customTextView2;
    }

    public abstract void o0(e1 e1Var);
}
