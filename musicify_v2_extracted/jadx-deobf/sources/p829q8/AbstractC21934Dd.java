package p829q8;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.player.C13655e1;
import p987z3.C25744w;

/* JADX INFO: renamed from: q8.Dd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21934Dd extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomImageView f71508X;

    /* JADX INFO: renamed from: Y */
    public final ImageView f71509Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f71510Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f71511a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomImageView f71512b0;

    /* JADX INFO: renamed from: c0 */
    public final Monogram f71513c0;

    /* JADX INFO: renamed from: d0 */
    public final ConstraintLayout f71514d0;

    /* JADX INFO: renamed from: e0 */
    public C25744w f71515e0;

    /* JADX INFO: renamed from: f0 */
    public C13655e1 f71516f0;

    /* JADX INFO: renamed from: g0 */
    public boolean f71517g0;

    /* JADX INFO: renamed from: h0 */
    public String f71518h0;

    /* JADX INFO: renamed from: i0 */
    public String f71519i0;

    /* JADX INFO: renamed from: j0 */
    public String f71520j0;

    /* JADX INFO: renamed from: k0 */
    public boolean f71521k0;

    /* JADX INFO: renamed from: l0 */
    public String f71522l0;

    /* JADX INFO: renamed from: m0 */
    public boolean f71523m0;

    public AbstractC21934Dd(InterfaceC8877f interfaceC8877f, View view, CustomImageView customImageView, ImageView imageView, CustomTextView customTextView, CustomTextView customTextView2, CustomImageView customImageView2, Monogram monogram, ConstraintLayout constraintLayout) {
        super(interfaceC8877f, view, 0);
        this.f71508X = customImageView;
        this.f71509Y = imageView;
        this.f71510Z = customTextView;
        this.f71511a0 = customTextView2;
        this.f71512b0 = customImageView2;
        this.f71513c0 = monogram;
        this.f71514d0 = constraintLayout;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28590o0(String str);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28591p0(C13655e1 c13655e1);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28592q0(boolean z10);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28593r0(String str);

    /* JADX INFO: renamed from: s0 */
    public abstract void mo28594s0(C25744w c25744w);

    public abstract void setArtworkBGColor(String str);

    public abstract void setArtworkUrl(String str);

    public abstract void setEditable(boolean z10);
}
