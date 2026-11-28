package p829q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.W1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22244W1 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final MaterialCardView f73113X;

    /* JADX INFO: renamed from: Y */
    public final ImageView f73114Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f73115Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f73116a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomTextView f73117b0;

    /* JADX INFO: renamed from: c0 */
    public float f73118c0;

    /* JADX INFO: renamed from: d0 */
    public String f73119d0;

    /* JADX INFO: renamed from: e0 */
    public String f73120e0;

    /* JADX INFO: renamed from: f0 */
    public String f73121f0;

    /* JADX INFO: renamed from: g0 */
    public View.OnClickListener f73122g0;

    /* JADX INFO: renamed from: h0 */
    public View.OnClickListener f73123h0;

    public AbstractC22244W1(InterfaceC8877f interfaceC8877f, View view, MaterialCardView materialCardView, ImageView imageView, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3) {
        super(interfaceC8877f, view, 0);
        this.f73113X = materialCardView;
        this.f73114Y = imageView;
        this.f73115Z = customTextView;
        this.f73116a0 = customTextView2;
        this.f73117b0 = customTextView3;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28817o0(View.OnClickListener onClickListener);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28818p0(String str);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28819q0(View.OnClickListener onClickListener);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28820r0(float f10);

    public abstract void setDescription(String str);

    public abstract void setTitle(String str);
}
