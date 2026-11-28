package p338q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class W1 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final MaterialCardView f71405X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f71406Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f71407Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f71408a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f71409b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f71410c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f71411d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public String f71412e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public String f71413f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public View.OnClickListener f71414g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public View.OnClickListener f71415h0;

    public W1(f fVar, View view, MaterialCardView materialCardView, ImageView imageView, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3) {
        super(fVar, view, 0);
        this.f71405X = materialCardView;
        this.f71406Y = imageView;
        this.f71407Z = customTextView;
        this.f71408a0 = customTextView2;
        this.f71409b0 = customTextView3;
    }

    public abstract void o0(View.OnClickListener onClickListener);

    public abstract void p0(String str);

    public abstract void q0(View.OnClickListener onClickListener);

    public abstract void r0(float f10);

    public abstract void setDescription(String str);

    public abstract void setTitle(String str);
}
