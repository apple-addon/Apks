package p338q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class E2 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f69836X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ConstraintLayout f69837Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f69838Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CardView f69839a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ComposeView f69840b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomImageView f69841c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomTextView f69842d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public String f69843e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Integer f69844f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Drawable f69845g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Drawable f69846h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Integer f69847i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public String[] f69848j0;

    public E2(f fVar, View view, ImageView imageView, ConstraintLayout constraintLayout, View view2, CardView cardView, ComposeView composeView, CustomImageView customImageView, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f69836X = imageView;
        this.f69837Y = constraintLayout;
        this.f69838Z = view2;
        this.f69839a0 = cardView;
        this.f69840b0 = composeView;
        this.f69841c0 = customImageView;
        this.f69842d0 = customTextView;
    }

    public abstract void o0(Integer num);

    public abstract void p0(Drawable drawable);

    public abstract void q0(Drawable drawable);

    public abstract void r0(Integer num);

    public abstract void setImageUrls(String[] strArr);

    public abstract void setTitle(String str);
}
