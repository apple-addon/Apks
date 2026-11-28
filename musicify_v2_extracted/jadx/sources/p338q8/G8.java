package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class G8 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ConstraintLayout f70011X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f70012Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public String f70013Z;

    public G8(View view, ConstraintLayout constraintLayout, f fVar, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f70011X = constraintLayout;
        this.f70012Y = customTextView;
    }
}
