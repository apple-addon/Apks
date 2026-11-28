package p829q8;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.player.C13655e1;
import p987z3.C25744w;

/* JADX INFO: renamed from: q8.Bd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21900Bd extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomImageView f71371X;

    /* JADX INFO: renamed from: Y */
    public final ImageView f71372Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f71373Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f71374a0;

    /* JADX INFO: renamed from: b0 */
    public final ConstraintLayout f71375b0;

    /* JADX INFO: renamed from: c0 */
    public C25744w f71376c0;

    /* JADX INFO: renamed from: d0 */
    public C13655e1 f71377d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f71378e0;

    /* JADX INFO: renamed from: f0 */
    public String f71379f0;

    /* JADX INFO: renamed from: g0 */
    public String f71380g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f71381h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f71382i0;

    public AbstractC21900Bd(InterfaceC8877f interfaceC8877f, View view, CustomImageView customImageView, ImageView imageView, CustomTextView customTextView, CustomTextView customTextView2, ConstraintLayout constraintLayout) {
        super(interfaceC8877f, view, 0);
        this.f71371X = customImageView;
        this.f71372Y = imageView;
        this.f71373Z = customTextView;
        this.f71374a0 = customTextView2;
        this.f71375b0 = constraintLayout;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28579o0(C13655e1 c13655e1);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28580p0(boolean z10);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28581q0(C25744w c25744w);

    public abstract void setArtworkBGColor(String str);

    public abstract void setArtworkUrl(String str);

    public abstract void setEditable(boolean z10);
}
