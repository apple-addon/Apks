package p829q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.B3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21890B3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ConstraintLayout f71303X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f71304Y;

    /* JADX INFO: renamed from: Z */
    public boolean f71305Z;

    public AbstractC21890B3(View view, ConstraintLayout constraintLayout, InterfaceC8877f interfaceC8877f, CustomTextView customTextView) {
        super(interfaceC8877f, view, 0);
        this.f71303X = constraintLayout;
        this.f71304Y = customTextView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28576o0(boolean z10);
}
