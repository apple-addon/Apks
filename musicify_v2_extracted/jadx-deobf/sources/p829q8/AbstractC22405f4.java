package p829q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.f4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22405f4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f74014X;

    /* JADX INFO: renamed from: Y */
    public final ConstraintLayout f74015Y;

    /* JADX INFO: renamed from: Z */
    public boolean f74016Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f74017a0;

    public AbstractC22405f4(View view, ConstraintLayout constraintLayout, InterfaceC8877f interfaceC8877f, CustomTextView customTextView) {
        super(interfaceC8877f, view, 0);
        this.f74014X = customTextView;
        this.f74015Y = constraintLayout;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28897o0(boolean z10);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28898p0(boolean z10);
}
