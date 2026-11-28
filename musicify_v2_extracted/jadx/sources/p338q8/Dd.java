package p338q8;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.player.e1;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Dd extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomImageView f69800X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f69801Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f69802Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f69803a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomImageView f69804b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Monogram f69805c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ConstraintLayout f69806d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public C7059w f69807e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public e1 f69808f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f69809g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public String f69810h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public String f69811i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public String f69812j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f69813k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public String f69814l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f69815m0;

    public Dd(f fVar, View view, CustomImageView customImageView, ImageView imageView, CustomTextView customTextView, CustomTextView customTextView2, CustomImageView customImageView2, Monogram monogram, ConstraintLayout constraintLayout) {
        super(fVar, view, 0);
        this.f69800X = customImageView;
        this.f69801Y = imageView;
        this.f69802Z = customTextView;
        this.f69803a0 = customTextView2;
        this.f69804b0 = customImageView2;
        this.f69805c0 = monogram;
        this.f69806d0 = constraintLayout;
    }

    public abstract void o0(String str);

    public abstract void p0(e1 e1Var);

    public abstract void q0(boolean z10);

    public abstract void r0(String str);

    public abstract void s0(C7059w c7059w);

    public abstract void setArtworkBGColor(String str);

    public abstract void setArtworkUrl(String str);

    public abstract void setEditable(boolean z10);
}
