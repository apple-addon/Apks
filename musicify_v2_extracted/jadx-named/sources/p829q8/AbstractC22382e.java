package p829q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22382e extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f73898X;

    /* JADX INFO: renamed from: Y */
    public final MaterialCardView f73899Y;

    /* JADX INFO: renamed from: Z */
    public final ImageView f73900Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f73901a0;

    /* JADX INFO: renamed from: b0 */
    public final ImageView f73902b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f73903c0;

    /* JADX INFO: renamed from: d0 */
    public final View f73904d0;

    /* JADX INFO: renamed from: e0 */
    public float f73905e0;

    /* JADX INFO: renamed from: f0 */
    public float f73906f0;

    /* JADX INFO: renamed from: g0 */
    public float f73907g0;

    /* JADX INFO: renamed from: h0 */
    public Drawable f73908h0;

    /* JADX INFO: renamed from: i0 */
    public Integer f73909i0;

    /* JADX INFO: renamed from: j0 */
    public String f73910j0;

    /* JADX INFO: renamed from: k0 */
    public String f73911k0;

    /* JADX INFO: renamed from: l0 */
    public String f73912l0;

    /* JADX INFO: renamed from: m0 */
    public View.OnClickListener f73913m0;

    /* JADX INFO: renamed from: n0 */
    public View.OnClickListener f73914n0;

    public AbstractC22382e(InterfaceC8877f interfaceC8877f, View view, CustomTextView customTextView, MaterialCardView materialCardView, ImageView imageView, CustomTextView customTextView2, ImageView imageView2, CustomTextView customTextView3, View view2) {
        super(interfaceC8877f, view, 0);
        this.f73898X = customTextView;
        this.f73899Y = materialCardView;
        this.f73900Z = imageView;
        this.f73901a0 = customTextView2;
        this.f73902b0 = imageView2;
        this.f73903c0 = customTextView3;
        this.f73904d0 = view2;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28879o0(View.OnClickListener onClickListener);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28880p0(String str);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28881q0(View.OnClickListener onClickListener);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28882r0(float f10);

    /* JADX INFO: renamed from: s0 */
    public abstract void mo28883s0(float f10);

    public abstract void setDescription(String str);

    public abstract void setTitle(String str);

    /* JADX INFO: renamed from: t0 */
    public abstract void mo28884t0(Drawable drawable);

    /* JADX INFO: renamed from: u0 */
    public abstract void mo28885u0(Integer num);

    /* JADX INFO: renamed from: v0 */
    public abstract void mo28886v0(float f10);
}
