package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.SocialProfile;

/* JADX INFO: renamed from: q8.Gb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21983Gb extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final Monogram f71725X;

    /* JADX INFO: renamed from: Y */
    public final CustomImageView f71726Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextToggleButton f71727Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomImageView f71728a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomTextView f71729b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f71730c0;

    /* JADX INFO: renamed from: d0 */
    public SocialProfile f71731d0;

    /* JADX INFO: renamed from: e0 */
    public InterfaceC11571R0 f71732e0;

    /* JADX INFO: renamed from: f0 */
    public int f71733f0;

    /* JADX INFO: renamed from: g0 */
    public float f71734g0;

    public AbstractC21983Gb(InterfaceC8877f interfaceC8877f, View view, Monogram monogram, CustomImageView customImageView, CustomTextToggleButton customTextToggleButton, CustomImageView customImageView2, CustomTextView customTextView, CustomTextView customTextView2) {
        super(interfaceC8877f, view, 1);
        this.f71725X = monogram;
        this.f71726Y = customImageView;
        this.f71727Z = customTextToggleButton;
        this.f71728a0 = customImageView2;
        this.f71729b0 = customTextView;
        this.f71730c0 = customTextView2;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28636o0(SocialProfile socialProfile);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28637p0(InterfaceC11571R0 interfaceC11571R0);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28638q0(float f10);

    public abstract void setPosition(int i10);
}
