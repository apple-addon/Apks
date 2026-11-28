package p829q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.E2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21940E2 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ImageView f71544X;

    /* JADX INFO: renamed from: Y */
    public final ConstraintLayout f71545Y;

    /* JADX INFO: renamed from: Z */
    public final View f71546Z;

    /* JADX INFO: renamed from: a0 */
    public final CardView f71547a0;

    /* JADX INFO: renamed from: b0 */
    public final ComposeView f71548b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomImageView f71549c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f71550d0;

    /* JADX INFO: renamed from: e0 */
    public String f71551e0;

    /* JADX INFO: renamed from: f0 */
    public Integer f71552f0;

    /* JADX INFO: renamed from: g0 */
    public Drawable f71553g0;

    /* JADX INFO: renamed from: h0 */
    public Drawable f71554h0;

    /* JADX INFO: renamed from: i0 */
    public Integer f71555i0;

    /* JADX INFO: renamed from: j0 */
    public String[] f71556j0;

    public AbstractC21940E2(InterfaceC8877f interfaceC8877f, View view, ImageView imageView, ConstraintLayout constraintLayout, View view2, CardView cardView, ComposeView composeView, CustomImageView customImageView, CustomTextView customTextView) {
        super(interfaceC8877f, view, 0);
        this.f71544X = imageView;
        this.f71545Y = constraintLayout;
        this.f71546Z = view2;
        this.f71547a0 = cardView;
        this.f71548b0 = composeView;
        this.f71549c0 = customImageView;
        this.f71550d0 = customTextView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28595o0(Integer num);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28596p0(Drawable drawable);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28597q0(Drawable drawable);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28598r0(Integer num);

    public abstract void setImageUrls(String[] strArr);

    public abstract void setTitle(String str);
}
