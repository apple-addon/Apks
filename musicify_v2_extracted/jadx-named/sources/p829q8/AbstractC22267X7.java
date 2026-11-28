package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.BaseShow;

/* JADX INFO: renamed from: q8.X7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22267X7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomImageView f73239X;

    /* JADX INFO: renamed from: Y */
    public final ImageView f73240Y;

    /* JADX INFO: renamed from: Z */
    public final TintableImageView f73241Z;

    /* JADX INFO: renamed from: a0 */
    public final FrameLayout f73242a0;

    /* JADX INFO: renamed from: b0 */
    public final TrackActionButton f73243b0;

    /* JADX INFO: renamed from: c0 */
    public BaseShow f73244c0;

    /* JADX INFO: renamed from: d0 */
    public InterfaceC11571R0 f73245d0;

    /* JADX INFO: renamed from: e0 */
    public int f73246e0;

    /* JADX INFO: renamed from: f0 */
    public boolean f73247f0;

    public AbstractC22267X7(InterfaceC8877f interfaceC8877f, View view, CustomImageView customImageView, ImageView imageView, TintableImageView tintableImageView, FrameLayout frameLayout, TrackActionButton trackActionButton) {
        super(interfaceC8877f, view, 1);
        this.f73239X = customImageView;
        this.f73240Y = imageView;
        this.f73241Z = tintableImageView;
        this.f73242a0 = frameLayout;
        this.f73243b0 = trackActionButton;
    }
}
