package p829q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.K2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22042K2 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f72026X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f72027Y;

    /* JADX INFO: renamed from: Z */
    public final CustomImageView f72028Z;

    /* JADX INFO: renamed from: a0 */
    public final ImageView f72029a0;

    /* JADX INFO: renamed from: b0 */
    public final ConstraintLayout f72030b0;

    /* JADX INFO: renamed from: c0 */
    public final View f72031c0;

    /* JADX INFO: renamed from: d0 */
    public String f72032d0;

    /* JADX INFO: renamed from: e0 */
    public Drawable f72033e0;

    /* JADX INFO: renamed from: f0 */
    public Integer f72034f0;

    /* JADX INFO: renamed from: g0 */
    public String f72035g0;

    /* JADX INFO: renamed from: h0 */
    public String f72036h0;

    /* JADX INFO: renamed from: i0 */
    public Integer f72037i0;

    /* JADX INFO: renamed from: j0 */
    public EnumC12444i0 f72038j0;

    /* JADX INFO: renamed from: k0 */
    public boolean f72039k0;

    public AbstractC22042K2(InterfaceC8877f interfaceC8877f, View view, CustomTextView customTextView, CustomTextView customTextView2, CustomImageView customImageView, ImageView imageView, ConstraintLayout constraintLayout, View view2) {
        super(interfaceC8877f, view, 0);
        this.f72026X = customTextView;
        this.f72027Y = customTextView2;
        this.f72028Z = customImageView;
        this.f72029a0 = imageView;
        this.f72030b0 = constraintLayout;
        this.f72031c0 = view2;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28663o0(EnumC12444i0 enumC12444i0);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28664p0(boolean z10);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28665q0(Integer num);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28666r0(Integer num);

    public abstract void setCaption(String str);

    public abstract void setImageUrl(String str);

    public abstract void setTitle(String str);
}
