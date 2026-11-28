package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.c9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5842c9 extends ViewDataBinding {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ int f72004c0 = 0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f72005X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f72006Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ConstraintLayout f72007Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public CharSequence f72008a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CharSequence f72009b0;

    public AbstractC5842c9(View view, ConstraintLayout constraintLayout, f fVar, CustomTextView customTextView, CustomTextView customTextView2) {
        super(fVar, view, 0);
        this.f72005X = customTextView;
        this.f72006Y = customTextView2;
        this.f72007Z = constraintLayout;
    }
}
