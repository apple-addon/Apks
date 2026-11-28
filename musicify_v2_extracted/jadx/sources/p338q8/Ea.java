package p338q8;

import android.text.SpannableString;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Ea extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f69870X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f69871Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ConstraintLayout f69872Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f69873a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public SpannableString f69874b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public String f69875c0;

    public Ea(View view, ConstraintLayout constraintLayout, f fVar, CustomTextView customTextView, CustomTextView customTextView2) {
        super(fVar, view, 0);
        this.f69870X = customTextView;
        this.f69871Y = customTextView2;
        this.f69872Z = constraintLayout;
    }
}
