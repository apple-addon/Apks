package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.NestedCoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: renamed from: q8.s8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6111s8 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final AppBarLayout f73437X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomImageView f73438Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final AbstractC6145u8 f73439Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ConstraintLayout f73440a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final NestedCoordinatorLayout f73441b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final LinearLayout f73442c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final A2 f73443d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final LinearLayoutCompat f73444e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final AbstractC6145u8 f73445f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final T0 f73446g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final CollapsingToolbarLayout f73447h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final CustomTextView f73448i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public String f73449j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f73450k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f73451l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f73452m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f73453n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public float f73454o0;

    public AbstractC6111s8(f fVar, View view, AppBarLayout appBarLayout, CustomImageView customImageView, AbstractC6145u8 abstractC6145u8, ConstraintLayout constraintLayout, NestedCoordinatorLayout nestedCoordinatorLayout, LinearLayout linearLayout, A2 a10, LinearLayoutCompat linearLayoutCompat, AbstractC6145u8 abstractC6145u9, T0 t9, CollapsingToolbarLayout collapsingToolbarLayout, CustomTextView customTextView) {
        super(fVar, view, 4);
        this.f73437X = appBarLayout;
        this.f73438Y = customImageView;
        this.f73439Z = abstractC6145u8;
        this.f73440a0 = constraintLayout;
        this.f73441b0 = nestedCoordinatorLayout;
        this.f73442c0 = linearLayout;
        this.f73443d0 = a10;
        this.f73444e0 = linearLayoutCompat;
        this.f73445f0 = abstractC6145u9;
        this.f73446g0 = t9;
        this.f73447h0 = collapsingToolbarLayout;
        this.f73448i0 = customTextView;
    }

    public abstract void o0(int i10);

    public abstract void p0(String str);

    public abstract void q0(int i10);

    public abstract void r0(int i10);

    public abstract void s0(float f10);

    public abstract void t0(boolean z10);
}
