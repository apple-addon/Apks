package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.R1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22159R1 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ConstraintLayout f72685X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f72686Y;

    /* JADX INFO: renamed from: Z */
    public final ImageView f72687Z;

    /* JADX INFO: renamed from: a0 */
    public final FrameLayout f72688a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomSearchView f72689b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f72690c0;

    /* JADX INFO: renamed from: d0 */
    public int f72691d0;

    /* JADX INFO: renamed from: e0 */
    public String f72692e0;

    public AbstractC22159R1(InterfaceC8877f interfaceC8877f, View view, ConstraintLayout constraintLayout, CustomTextView customTextView, ImageView imageView, FrameLayout frameLayout, CustomSearchView customSearchView) {
        super(interfaceC8877f, view, 0);
        this.f72685X = constraintLayout;
        this.f72686Y = customTextView;
        this.f72687Z = imageView;
        this.f72688a0 = frameLayout;
        this.f72689b0 = customSearchView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28721o0(boolean z10);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28722p0(int i10);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28723q0(String str);
}
