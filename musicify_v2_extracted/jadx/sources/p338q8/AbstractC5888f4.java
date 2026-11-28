package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.f4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5888f4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f72306X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ConstraintLayout f72307Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f72308Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f72309a0;

    public AbstractC5888f4(View view, ConstraintLayout constraintLayout, f fVar, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f72306X = customTextView;
        this.f72307Y = constraintLayout;
    }

    public abstract void o0(boolean z10);

    public abstract void p0(boolean z10);
}
