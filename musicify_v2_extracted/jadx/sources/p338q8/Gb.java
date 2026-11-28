package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.SocialProfile;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Gb extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final Monogram f70017X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomImageView f70018Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextToggleButton f70019Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomImageView f70020a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f70021b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f70022c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public SocialProfile f70023d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public R0 f70024e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f70025f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f70026g0;

    public Gb(f fVar, View view, Monogram monogram, CustomImageView customImageView, CustomTextToggleButton customTextToggleButton, CustomImageView customImageView2, CustomTextView customTextView, CustomTextView customTextView2) {
        super(fVar, view, 1);
        this.f70017X = monogram;
        this.f70018Y = customImageView;
        this.f70019Z = customTextToggleButton;
        this.f70020a0 = customImageView2;
        this.f70021b0 = customTextView;
        this.f70022c0 = customTextView2;
    }

    public abstract void o0(SocialProfile socialProfile);

    public abstract void p0(R0 r10);

    public abstract void q0(float f10);

    public abstract void setPosition(int i10);
}
