package p338q8;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6022n3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ConstraintLayout f73030X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f73031Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ImageView f73032Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public String f73033a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Boolean f73034b0;

    public AbstractC6022n3(View view, ImageView imageView, ConstraintLayout constraintLayout, f fVar, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f73030X = constraintLayout;
        this.f73031Y = customTextView;
        this.f73032Z = imageView;
    }

    public abstract void o0(String str);

    public abstract void p0(Boolean bool);
}
