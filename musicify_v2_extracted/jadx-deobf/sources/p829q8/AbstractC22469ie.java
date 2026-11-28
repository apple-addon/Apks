package p829q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.ie */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22469ie extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ImageView f74360X;

    /* JADX INFO: renamed from: Y */
    public final ImageView f74361Y;

    /* JADX INFO: renamed from: Z */
    public final ImageView f74362Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f74363a0;

    /* JADX INFO: renamed from: b0 */
    public final ConstraintLayout f74364b0;

    /* JADX INFO: renamed from: c0 */
    public String f74365c0;

    /* JADX INFO: renamed from: d0 */
    public int f74366d0;

    /* JADX INFO: renamed from: e0 */
    public Drawable f74367e0;

    /* JADX INFO: renamed from: f0 */
    public Drawable f74368f0;

    public AbstractC22469ie(View view, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout, InterfaceC8877f interfaceC8877f, CustomTextView customTextView) {
        super(interfaceC8877f, view, 0);
        this.f74360X = imageView;
        this.f74361Y = imageView2;
        this.f74362Z = imageView3;
        this.f74363a0 = customTextView;
        this.f74364b0 = constraintLayout;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28932o0(Drawable drawable);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28933p0(Drawable drawable);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28934q0(String str);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28935r0(int i10);
}
