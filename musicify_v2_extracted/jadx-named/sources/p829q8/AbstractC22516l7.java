package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.l7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22516l7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f74570X;

    /* JADX INFO: renamed from: Y */
    public final CustomImageView f74571Y;

    /* JADX INFO: renamed from: Z */
    public final View f74572Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f74573a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomTextView f74574b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f74575c0;

    /* JADX INFO: renamed from: d0 */
    public CollectionItemView f74576d0;

    /* JADX INFO: renamed from: e0 */
    public CharSequence f74577e0;

    /* JADX INFO: renamed from: f0 */
    public boolean f74578f0;

    public AbstractC22516l7(View view, View view2, InterfaceC8877f interfaceC8877f, CustomImageView customImageView, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3, CustomTextView customTextView4) {
        super(interfaceC8877f, view, 1);
        this.f74570X = customTextView;
        this.f74571Y = customImageView;
        this.f74572Z = view2;
        this.f74573a0 = customTextView2;
        this.f74574b0 = customTextView3;
        this.f74575c0 = customTextView4;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28969o0(CharSequence charSequence);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28970p0(boolean z10);
}
