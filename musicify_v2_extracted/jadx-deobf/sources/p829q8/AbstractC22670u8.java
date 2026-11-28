package p829q8;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomSearchView;

/* JADX INFO: renamed from: q8.u8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22670u8 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ConstraintLayout f75336X;

    /* JADX INFO: renamed from: Y */
    public final CustomSearchView f75337Y;

    /* JADX INFO: renamed from: Z */
    public final RelativeLayout f75338Z;

    /* JADX INFO: renamed from: a0 */
    public Float f75339a0;

    public AbstractC22670u8(InterfaceC8877f interfaceC8877f, View view, ConstraintLayout constraintLayout, CustomSearchView customSearchView, RelativeLayout relativeLayout) {
        super(interfaceC8877f, view, 0);
        this.f75336X = constraintLayout;
        this.f75337Y = customSearchView;
        this.f75338Z = relativeLayout;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo29063o0(Float f10);
}
