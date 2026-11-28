package p829q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.g3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22422g3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ImageView f74117X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f74118Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f74119Z;

    /* JADX INFO: renamed from: a0 */
    public Drawable f74120a0;

    /* JADX INFO: renamed from: b0 */
    public String f74121b0;

    public AbstractC22422g3(InterfaceC8877f interfaceC8877f, View view, ImageView imageView, CustomTextView customTextView, CustomTextView customTextView2) {
        super(interfaceC8877f, view, 0);
        this.f74117X = imageView;
        this.f74118Y = customTextView;
        this.f74119Z = customTextView2;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28914o0(String str);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28915p0(Drawable drawable);
}
