package p829q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;

/* JADX INFO: renamed from: q8.f5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22406f5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final Loader f74018X;

    /* JADX INFO: renamed from: Y */
    public final ConstraintLayout f74019Y;

    /* JADX INFO: renamed from: Z */
    public final CustomImageView f74020Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f74021a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomTextView f74022b0;

    /* JADX INFO: renamed from: c0 */
    public String f74023c0;

    /* JADX INFO: renamed from: d0 */
    public String f74024d0;

    public AbstractC22406f5(InterfaceC8877f interfaceC8877f, View view, Loader loader, ConstraintLayout constraintLayout, CustomImageView customImageView, CustomTextView customTextView, CustomTextView customTextView2) {
        super(interfaceC8877f, view, 0);
        this.f74018X = loader;
        this.f74019Y = constraintLayout;
        this.f74020Z = customImageView;
        this.f74021a0 = customTextView;
        this.f74022b0 = customTextView2;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28899o0(String str);

    public abstract void setTitle(String str);
}
