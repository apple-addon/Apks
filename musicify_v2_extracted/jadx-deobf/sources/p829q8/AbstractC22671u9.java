package p829q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.u9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22671u9 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ImageView f75340X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f75341Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f75342Z;

    /* JADX INFO: renamed from: a0 */
    public CharSequence f75343a0;

    /* JADX INFO: renamed from: b0 */
    public CharSequence f75344b0;

    /* JADX INFO: renamed from: c0 */
    public Drawable f75345c0;

    public AbstractC22671u9(InterfaceC8877f interfaceC8877f, View view, ImageView imageView, CustomTextView customTextView, CustomTextView customTextView2) {
        super(interfaceC8877f, view, 0);
        this.f75340X = imageView;
        this.f75341Y = customTextView;
        this.f75342Z = customTextView2;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo29064o0(CharSequence charSequence);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo29065p0(CharSequence charSequence);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo29066q0(Drawable drawable);
}
