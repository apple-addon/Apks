package p829q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.player.C13655e1;

/* JADX INFO: renamed from: q8.F6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21961F6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f71628X;

    /* JADX INFO: renamed from: Y */
    public final ConstraintLayout f71629Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f71630Z;

    /* JADX INFO: renamed from: a0 */
    public C13655e1 f71631a0;

    public AbstractC21961F6(View view, ConstraintLayout constraintLayout, InterfaceC8877f interfaceC8877f, CustomTextView customTextView, CustomTextView customTextView2) {
        super(interfaceC8877f, view, 0);
        this.f71628X = customTextView;
        this.f71629Y = constraintLayout;
        this.f71630Z = customTextView2;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28600o0(C13655e1 c13655e1);
}
