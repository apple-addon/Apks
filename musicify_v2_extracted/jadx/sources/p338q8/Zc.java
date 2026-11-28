package p338q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Zc extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ConstraintLayout f71765X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f71766Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f71767Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Drawable f71768a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public String f71769b0;

    public Zc(View view, ImageView imageView, ConstraintLayout constraintLayout, f fVar, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f71765X = constraintLayout;
        this.f71766Y = imageView;
        this.f71767Z = customTextView;
    }
}
