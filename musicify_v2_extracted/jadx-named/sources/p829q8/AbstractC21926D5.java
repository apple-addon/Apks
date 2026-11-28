package p829q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;

/* JADX INFO: renamed from: q8.D5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21926D5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ScrollInterceptingEpoxyRecyclerView f71468X;

    /* JADX INFO: renamed from: Y */
    public final AbstractC22159R1 f71469Y;

    /* JADX INFO: renamed from: Z */
    public final ConstraintLayout f71470Z;

    public AbstractC21926D5(InterfaceC8877f interfaceC8877f, View view, ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView, AbstractC22159R1 abstractC22159R1, ConstraintLayout constraintLayout) {
        super(interfaceC8877f, view, 1);
        this.f71468X = scrollInterceptingEpoxyRecyclerView;
        this.f71469Y = abstractC22159R1;
        this.f71470Z = constraintLayout;
    }
}
