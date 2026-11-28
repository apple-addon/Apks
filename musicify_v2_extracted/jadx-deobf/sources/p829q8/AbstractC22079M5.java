package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.M5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22079M5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f72223X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f72224Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f72225Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f72226a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomImageView f72227b0;

    /* JADX INFO: renamed from: c0 */
    public CollectionItemView f72228c0;

    /* JADX INFO: renamed from: d0 */
    public InterfaceC11571R0 f72229d0;

    /* JADX INFO: renamed from: e0 */
    public int f72230e0;

    /* JADX INFO: renamed from: f0 */
    public boolean f72231f0;

    public AbstractC22079M5(InterfaceC8877f interfaceC8877f, View view, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3, CustomTextView customTextView4, CustomImageView customImageView) {
        super(interfaceC8877f, view, 1);
        this.f72223X = customTextView;
        this.f72224Y = customTextView2;
        this.f72225Z = customTextView3;
        this.f72226a0 = customTextView4;
        this.f72227b0 = customImageView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28673o0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28674p0(InterfaceC11571R0 interfaceC11571R0);

    public abstract void setPosition(int i10);
}
