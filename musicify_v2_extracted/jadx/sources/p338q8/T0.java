package p338q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class T0 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final MaterialCardView f71144X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f71145Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final FrameLayout f71146Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f71147a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ImageView f71148b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f71149c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f71150d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f71151e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f71152f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f71153g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f71154h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f71155i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f71156j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Drawable f71157k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Integer f71158l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f71159m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f71160n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public String f71161o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public String f71162p0;

    public T0(f fVar, View view, MaterialCardView materialCardView, ImageView imageView, FrameLayout frameLayout, CustomTextView customTextView, ImageView imageView2, CustomTextView customTextView2) {
        super(fVar, view, 0);
        this.f71144X = materialCardView;
        this.f71145Y = imageView;
        this.f71146Z = frameLayout;
        this.f71147a0 = customTextView;
        this.f71148b0 = imageView2;
        this.f71149c0 = customTextView2;
    }

    public abstract void A0(boolean z10);

    public abstract void o0(float f10);

    public abstract void p0(float f10);

    public abstract void q0(Drawable drawable);

    public abstract void r0(Integer num);

    public abstract void s0(float f10);

    public abstract void setTitle(String str);

    public abstract void t0(boolean z10);

    public abstract void u0(float f10);

    public abstract void v0(float f10);

    public abstract void w0(String str);

    public abstract void x0(int i10);

    public abstract void y0(int i10);
}
