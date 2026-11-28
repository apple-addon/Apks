package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.fd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5897fd extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final LinearLayout f72350X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f72351Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f72352Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final AbstractC6032nd f72353a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final FrameLayout f72354b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomImageView f72355c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomCheckBox f72356d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final ImageView f72357e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final TintableImageView f72358f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final TrackActionButton f72359g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final FrameLayout f72360h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final CustomTextView f72361i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public CollectionItemView f72362j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public R0 f72363k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f72364l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f72365m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f72366n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f72367o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public InterfaceC6171w0 f72368p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f72369q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f72370r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f72371s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f72372t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f72373u0;

    public AbstractC5897fd(f fVar, View view, LinearLayout linearLayout, CustomTextView customTextView, View view2, AbstractC6032nd abstractC6032nd, FrameLayout frameLayout, CustomImageView customImageView, CustomCheckBox customCheckBox, ImageView imageView, TintableImageView tintableImageView, TrackActionButton trackActionButton, FrameLayout frameLayout2, CustomTextView customTextView2) {
        super(fVar, view, 2);
        this.f72350X = linearLayout;
        this.f72351Y = customTextView;
        this.f72352Z = view2;
        this.f72353a0 = abstractC6032nd;
        this.f72354b0 = frameLayout;
        this.f72355c0 = customImageView;
        this.f72356d0 = customCheckBox;
        this.f72357e0 = imageView;
        this.f72358f0 = tintableImageView;
        this.f72359g0 = trackActionButton;
        this.f72360h0 = frameLayout2;
        this.f72361i0 = customTextView2;
    }

    public abstract void o0(boolean z10);

    public abstract void p0(int i10);

    public abstract void q0(InterfaceC6171w0 interfaceC6171w0);

    public abstract void r0(CollectionItemView collectionItemView);

    public abstract void s0(R0 r10);

    public abstract void setPosition(int i10);

    public abstract void t0(float f10);

    public abstract void u0(boolean z10);

    public abstract void v0(boolean z10);

    public abstract void w0(boolean z10);

    public abstract void x0(boolean z10);
}
