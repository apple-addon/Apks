package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.LinearProgressIndicator;

/* JADX INFO: renamed from: q8.Ia */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22016Ia extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final MaterialCardView f71869X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f71870Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f71871Z;

    /* JADX INFO: renamed from: a0 */
    public final LinearProgressIndicator f71872a0;

    /* JADX INFO: renamed from: b0 */
    public float f71873b0;

    /* JADX INFO: renamed from: c0 */
    public String f71874c0;

    /* JADX INFO: renamed from: d0 */
    public String f71875d0;

    /* JADX INFO: renamed from: e0 */
    public int f71876e0;

    public AbstractC22016Ia(InterfaceC8877f interfaceC8877f, View view, MaterialCardView materialCardView, CustomTextView customTextView, CustomTextView customTextView2, LinearProgressIndicator linearProgressIndicator) {
        super(interfaceC8877f, view, 0);
        this.f71869X = materialCardView;
        this.f71870Y = customTextView;
        this.f71871Z = customTextView2;
        this.f71872a0 = linearProgressIndicator;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28657o0(float f10);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28658p0(int i10);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28659q0(String str);

    public abstract void setTitle(String str);
}
