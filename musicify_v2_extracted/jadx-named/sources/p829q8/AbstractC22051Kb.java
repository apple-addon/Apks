package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.LinearProgressIndicator;

/* JADX INFO: renamed from: q8.Kb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22051Kb extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final MaterialCardView f72058X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f72059Y;

    /* JADX INFO: renamed from: Z */
    public final LinearProgressIndicator f72060Z;

    /* JADX INFO: renamed from: a0 */
    public float f72061a0;

    /* JADX INFO: renamed from: b0 */
    public String f72062b0;

    /* JADX INFO: renamed from: c0 */
    public Float f72063c0;

    /* JADX INFO: renamed from: d0 */
    public int f72064d0;

    public AbstractC22051Kb(InterfaceC8877f interfaceC8877f, View view, MaterialCardView materialCardView, CustomTextView customTextView, LinearProgressIndicator linearProgressIndicator) {
        super(interfaceC8877f, view, 0);
        this.f72058X = materialCardView;
        this.f72059Y = customTextView;
        this.f72060Z = linearProgressIndicator;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28667o0(float f10);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28668p0(int i10);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28669q0(String str);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28670r0(Float f10);
}
