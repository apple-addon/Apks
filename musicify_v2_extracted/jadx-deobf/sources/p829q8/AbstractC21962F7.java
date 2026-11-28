package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.F7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21962F7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final View f71632X;

    /* JADX INFO: renamed from: Y */
    public final ImageView f71633Y;

    /* JADX INFO: renamed from: Z */
    public CollectionItemView f71634Z;

    /* JADX INFO: renamed from: a0 */
    public InterfaceC11571R0 f71635a0;

    /* JADX INFO: renamed from: b0 */
    public int f71636b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f71637c0;

    /* JADX INFO: renamed from: d0 */
    public int f71638d0;

    /* JADX INFO: renamed from: e0 */
    public final View f71639e0;

    /* JADX INFO: renamed from: f0 */
    public final View f71640f0;

    public AbstractC21962F7(InterfaceC8877f interfaceC8877f, View view, View view2, ImageView imageView, CustomTextView customTextView, FrameLayout frameLayout) {
        super(interfaceC8877f, view, 1);
        this.f71632X = view2;
        this.f71633Y = imageView;
        this.f71639e0 = customTextView;
        this.f71640f0 = frameLayout;
    }

    public AbstractC21962F7(InterfaceC8877f interfaceC8877f, View view, View view2, ImageView imageView, CustomImageView customImageView, View view3) {
        super(interfaceC8877f, view, 1);
        this.f71632X = view2;
        this.f71633Y = imageView;
        this.f71640f0 = customImageView;
        this.f71639e0 = view3;
    }
}
