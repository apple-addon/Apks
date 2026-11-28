package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import java.io.Serializable;

/* JADX INFO: renamed from: q8.I2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22008I2 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final View f71848X;

    /* JADX INFO: renamed from: Y */
    public Serializable f71849Y;

    /* JADX INFO: renamed from: Z */
    public final View f71850Z;

    /* JADX INFO: renamed from: a0 */
    public Object f71851a0;

    /* JADX INFO: renamed from: b0 */
    public Object f71852b0;

    public /* synthetic */ AbstractC22008I2(InterfaceC8877f interfaceC8877f, View view, View view2, Object obj, CustomTextView customTextView) {
        super(interfaceC8877f, view, 0);
        this.f71850Z = view2;
        this.f71851a0 = obj;
        this.f71848X = customTextView;
    }

    public AbstractC22008I2(InterfaceC8877f interfaceC8877f, View view, CustomImageView customImageView, CustomTextView customTextView) {
        super(interfaceC8877f, view, 0);
        this.f71850Z = customImageView;
        this.f71848X = customTextView;
    }

    public AbstractC22008I2(InterfaceC8877f interfaceC8877f, View view, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3) {
        super(interfaceC8877f, view, 1);
        this.f71848X = customTextView;
        this.f71850Z = customTextView2;
        this.f71851a0 = customTextView3;
    }

    public AbstractC22008I2(InterfaceC8877f interfaceC8877f, View view, LinearLayout linearLayout, CustomImageView customImageView, CustomImageView customImageView2) {
        super(interfaceC8877f, view, 2);
        this.f71850Z = linearLayout;
        this.f71851a0 = customImageView;
        this.f71848X = customImageView2;
    }
}
