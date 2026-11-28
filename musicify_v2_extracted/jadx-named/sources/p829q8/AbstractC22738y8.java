package p829q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.y8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22738y8 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public InterfaceC11571R0 f75645X;

    /* JADX INFO: renamed from: Y */
    public int f75646Y;

    /* JADX INFO: renamed from: Z */
    public final View f75647Z;

    /* JADX INFO: renamed from: a0 */
    public final View f75648a0;

    /* JADX INFO: renamed from: b0 */
    public final View f75649b0;

    /* JADX INFO: renamed from: c0 */
    public final View f75650c0;

    /* JADX INFO: renamed from: d0 */
    public final View f75651d0;

    /* JADX INFO: renamed from: e0 */
    public CollectionItemView f75652e0;

    public /* synthetic */ AbstractC22738y8(InterfaceC8877f interfaceC8877f, View view, View view2, View view3, View view4, View view5, View view6) {
        super(interfaceC8877f, view, 1);
        this.f75647Z = view2;
        this.f75648a0 = view3;
        this.f75649b0 = view4;
        this.f75650c0 = view5;
        this.f75651d0 = view6;
    }

    public AbstractC22738y8(View view, ImageView imageView, InterfaceC8877f interfaceC8877f, CustomImageView customImageView, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3) {
        super(interfaceC8877f, view, 1);
        this.f75648a0 = customTextView;
        this.f75647Z = customTextView2;
        this.f75649b0 = customTextView3;
        this.f75650c0 = imageView;
        this.f75651d0 = customImageView;
    }
}
