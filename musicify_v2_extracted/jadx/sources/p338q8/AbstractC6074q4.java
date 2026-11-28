package p338q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.q4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6074q4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ConstraintLayout f73244X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f73245Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ImageView f73246Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f73247a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ConstraintLayout f73248b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ImageView f73249c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ImageView f73250d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CustomTextView f73251e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Drawable f73252f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Drawable f73253g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public H<String> f73254h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f73255i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Drawable f73256j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public H<String> f73257k0;

    public AbstractC6074q4(f fVar, View view, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, CustomTextView customTextView, ConstraintLayout constraintLayout2, ImageView imageView3, ImageView imageView4, CustomTextView customTextView2) {
        super(fVar, view, 2);
        this.f73244X = constraintLayout;
        this.f73245Y = imageView;
        this.f73246Z = imageView2;
        this.f73247a0 = customTextView;
        this.f73248b0 = constraintLayout2;
        this.f73249c0 = imageView3;
        this.f73250d0 = imageView4;
        this.f73251e0 = customTextView2;
    }

    public abstract void o0(Drawable drawable);

    public abstract void p0(H<String> h3);

    public abstract void q0(boolean z10);

    public abstract void r0(Drawable drawable);

    public abstract void s0(Drawable drawable);

    public abstract void t0(H<String> h3);
}
