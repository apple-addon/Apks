package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.nd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6032nd extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f73072X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final TintableImageView f73073Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final TintableImageView f73074Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final TrackActionButton f73075a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CollectionItemView f73076b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public R0 f73077c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f73078d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f73079e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f73080f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f73081g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public InterfaceC6171w0 f73082h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f73083i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f73084j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f73085k0;

    public AbstractC6032nd(f fVar, View view, CustomTextView customTextView, TintableImageView tintableImageView, TintableImageView tintableImageView2, TrackActionButton trackActionButton) {
        super(fVar, view, 1);
        this.f73072X = customTextView;
        this.f73073Y = tintableImageView;
        this.f73074Z = tintableImageView2;
        this.f73075a0 = trackActionButton;
    }

    public abstract void o0(boolean z10);

    public abstract void p0(InterfaceC6171w0 interfaceC6171w0);

    public abstract void q0(CollectionItemView collectionItemView);

    public abstract void r0(R0 r10);

    public abstract void s0(boolean z10);

    public abstract void setPosition(int i10);

    public abstract void t0(boolean z10);

    public abstract void u0(boolean z10);

    public abstract void v0(boolean z10);
}
