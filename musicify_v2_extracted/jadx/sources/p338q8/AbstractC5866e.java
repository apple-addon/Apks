package p338q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5866e extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f72190X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final MaterialCardView f72191Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ImageView f72192Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f72193a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ImageView f72194b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f72195c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final View f72196d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f72197e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f72198f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f72199g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Drawable f72200h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Integer f72201i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public String f72202j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public String f72203k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public String f72204l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public View.OnClickListener f72205m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public View.OnClickListener f72206n0;

    public AbstractC5866e(f fVar, View view, CustomTextView customTextView, MaterialCardView materialCardView, ImageView imageView, CustomTextView customTextView2, ImageView imageView2, CustomTextView customTextView3, View view2) {
        super(fVar, view, 0);
        this.f72190X = customTextView;
        this.f72191Y = materialCardView;
        this.f72192Z = imageView;
        this.f72193a0 = customTextView2;
        this.f72194b0 = imageView2;
        this.f72195c0 = customTextView3;
        this.f72196d0 = view2;
    }

    public abstract void o0(View.OnClickListener onClickListener);

    public abstract void p0(String str);

    public abstract void q0(View.OnClickListener onClickListener);

    public abstract void r0(float f10);

    public abstract void s0(float f10);

    public abstract void setDescription(String str);

    public abstract void setTitle(String str);

    public abstract void t0(Drawable drawable);

    public abstract void u0(Integer num);

    public abstract void v0(float f10);
}
