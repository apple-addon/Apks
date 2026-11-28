package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: renamed from: q8.gg */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22435gg extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final TintableImageView f74195X;

    /* JADX INFO: renamed from: Y */
    public BaseContentItem f74196Y;

    /* JADX INFO: renamed from: Z */
    public InterfaceC11571R0 f74197Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f74198a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f74199b0;

    /* JADX INFO: renamed from: c0 */
    public float f74200c0;

    public AbstractC22435gg(InterfaceC8877f interfaceC8877f, View view, TintableImageView tintableImageView) {
        super(interfaceC8877f, view, 1);
        this.f74195X = tintableImageView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28916o0(boolean z10);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28917p0(InterfaceC11571R0 interfaceC11571R0);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28918q0(boolean z10);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28919r0(BaseContentItem baseContentItem);

    public abstract void setProgress(float f10);
}
