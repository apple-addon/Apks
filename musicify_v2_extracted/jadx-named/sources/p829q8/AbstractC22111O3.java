package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.O3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22111O3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final View f72414X;

    /* JADX INFO: renamed from: Y */
    public final ImageView f72415Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f72416Z;

    /* JADX INFO: renamed from: a0 */
    public final FrameLayout f72417a0;

    /* JADX INFO: renamed from: b0 */
    public CollectionItemView f72418b0;

    /* JADX INFO: renamed from: c0 */
    public InterfaceC11571R0 f72419c0;

    /* JADX INFO: renamed from: d0 */
    public int f72420d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f72421e0;

    /* JADX INFO: renamed from: f0 */
    public Boolean f72422f0;

    public AbstractC22111O3(InterfaceC8877f interfaceC8877f, View view, View view2, ImageView imageView, CustomTextView customTextView, FrameLayout frameLayout) {
        super(interfaceC8877f, view, 1);
        this.f72414X = view2;
        this.f72415Y = imageView;
        this.f72416Z = customTextView;
        this.f72417a0 = frameLayout;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28692o0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28693p0(InterfaceC11571R0 interfaceC11571R0);
}
