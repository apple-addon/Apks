package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.download.views.DownloadProgressButton;

/* JADX INFO: renamed from: q8.E1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21939E1 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final View f71539X;

    /* JADX INFO: renamed from: Y */
    public Object f71540Y;

    /* JADX INFO: renamed from: Z */
    public int f71541Z;

    /* JADX INFO: renamed from: a0 */
    public final View f71542a0;

    /* JADX INFO: renamed from: b0 */
    public Object f71543b0;

    public /* synthetic */ AbstractC21939E1(InterfaceC8877f interfaceC8877f, View view, View view2, View view3) {
        super(interfaceC8877f, view, 1);
        this.f71539X = view2;
        this.f71542a0 = view3;
    }

    public /* synthetic */ AbstractC21939E1(InterfaceC8877f interfaceC8877f, View view, View view2, CustomTextView customTextView) {
        super(interfaceC8877f, view, 1);
        this.f71542a0 = view2;
        this.f71539X = customTextView;
    }

    public AbstractC21939E1(InterfaceC8877f interfaceC8877f, View view, LinearLayout linearLayout, LinearLayout linearLayout2, TintableImageView tintableImageView, DownloadProgressButton downloadProgressButton) {
        super(interfaceC8877f, view, 0);
        this.f71542a0 = linearLayout;
        this.f71539X = linearLayout2;
        this.f71543b0 = tintableImageView;
        this.f71540Y = downloadProgressButton;
    }
}
