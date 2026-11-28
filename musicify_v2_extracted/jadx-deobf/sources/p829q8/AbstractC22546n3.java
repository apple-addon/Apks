package p829q8;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.n3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22546n3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ConstraintLayout f74738X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f74739Y;

    /* JADX INFO: renamed from: Z */
    public final ImageView f74740Z;

    /* JADX INFO: renamed from: a0 */
    public String f74741a0;

    /* JADX INFO: renamed from: b0 */
    public Boolean f74742b0;

    public AbstractC22546n3(View view, ImageView imageView, ConstraintLayout constraintLayout, InterfaceC8877f interfaceC8877f, CustomTextView customTextView) {
        super(interfaceC8877f, view, 0);
        this.f74738X = constraintLayout;
        this.f74739Y = customTextView;
        this.f74740Z = imageView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28990o0(String str);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28991p0(Boolean bool);
}
