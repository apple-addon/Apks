package p338q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.common.views.TintableImageView;
import java.io.Serializable;

/* JADX INFO: renamed from: q8.s6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6109s6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f73425X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final View f73426Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f73427Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final View f73428a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Object f73429b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Object f73430c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Object f73431d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Serializable f73432e0;

    public AbstractC6109s6(f fVar, View view, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3, CustomTextView customTextView4) {
        super(fVar, view, 0);
        this.f73425X = customTextView;
        this.f73426Y = customTextView2;
        this.f73427Z = customTextView3;
        this.f73428a0 = customTextView4;
    }

    public AbstractC6109s6(f fVar, View view, CustomTextButton customTextButton, View view2, ConstraintLayout constraintLayout, CustomTextView customTextView, CustomTextView customTextView2) {
        super(fVar, view, 0);
        this.f73426Y = customTextButton;
        this.f73427Z = view2;
        this.f73428a0 = constraintLayout;
        this.f73425X = customTextView;
        this.f73429b0 = customTextView2;
    }

    public AbstractC6109s6(f fVar, View view, TintableImageView tintableImageView, LinearLayout linearLayout, CustomTextView customTextView, ExpandCollapseTextView expandCollapseTextView, CustomImageView customImageView, ImageView imageView) {
        super(fVar, view, 2);
        this.f73426Y = tintableImageView;
        this.f73427Z = linearLayout;
        this.f73425X = customTextView;
        this.f73428a0 = expandCollapseTextView;
        this.f73429b0 = customImageView;
        this.f73430c0 = imageView;
    }
}
