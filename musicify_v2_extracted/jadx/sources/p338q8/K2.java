package p338q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class K2 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f70318X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f70319Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomImageView f70320Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ImageView f70321a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ConstraintLayout f70322b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final View f70323c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f70324d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Drawable f70325e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Integer f70326f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public String f70327g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public String f70328h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Integer f70329i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public EnumC3607i0 f70330j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f70331k0;

    public K2(f fVar, View view, CustomTextView customTextView, CustomTextView customTextView2, CustomImageView customImageView, ImageView imageView, ConstraintLayout constraintLayout, View view2) {
        super(fVar, view, 0);
        this.f70318X = customTextView;
        this.f70319Y = customTextView2;
        this.f70320Z = customImageView;
        this.f70321a0 = imageView;
        this.f70322b0 = constraintLayout;
        this.f70323c0 = view2;
    }

    public abstract void o0(EnumC3607i0 enumC3607i0);

    public abstract void p0(boolean z10);

    public abstract void q0(Integer num);

    public abstract void r0(Integer num);

    public abstract void setCaption(String str);

    public abstract void setImageUrl(String str);

    public abstract void setTitle(String str);
}
