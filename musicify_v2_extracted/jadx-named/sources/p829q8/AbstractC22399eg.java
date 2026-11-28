package p829q8;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.MaskingView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.eg */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22399eg extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final MaterialCardView f73978X;

    /* JADX INFO: renamed from: Y */
    public final ConstraintLayout f73979Y;

    /* JADX INFO: renamed from: Z */
    public final ImageView f73980Z;

    /* JADX INFO: renamed from: a0 */
    public final MaskingView f73981a0;

    public AbstractC22399eg(InterfaceC8877f interfaceC8877f, View view, MaterialCardView materialCardView, ConstraintLayout constraintLayout, ImageView imageView, MaskingView maskingView) {
        super(interfaceC8877f, view, 0);
        this.f73978X = materialCardView;
        this.f73979Y = constraintLayout;
        this.f73980Z = imageView;
        this.f73981a0 = maskingView;
    }
}
