package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.SwitchCompat;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: renamed from: q8.yf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6220yf extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final View f73998X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final View f73999Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final AppBarLayout f74000Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final FrameLayout f74001a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f74002b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CollapsingToolbarLayout f74003c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final RelativeLayout f74004d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final AutosizeTextView f74005e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final SwitchCompat f74006f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final AutosizeTextView f74007g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final View f74008h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public H<Integer> f74009i0;

    public AbstractC6220yf(f fVar, View view, View view2, View view3, AppBarLayout appBarLayout, FrameLayout frameLayout, CustomTextView customTextView, CollapsingToolbarLayout collapsingToolbarLayout, RelativeLayout relativeLayout, AutosizeTextView autosizeTextView, SwitchCompat switchCompat, AutosizeTextView autosizeTextView2, View view4) {
        super(fVar, view, 1);
        this.f73998X = view2;
        this.f73999Y = view3;
        this.f74000Z = appBarLayout;
        this.f74001a0 = frameLayout;
        this.f74002b0 = customTextView;
        this.f74003c0 = collapsingToolbarLayout;
        this.f74004d0 = relativeLayout;
        this.f74005e0 = autosizeTextView;
        this.f74006f0 = switchCompat;
        this.f74007g0 = autosizeTextView2;
        this.f74008h0 = view4;
    }

    public abstract void o0(H<Integer> h3);
}
