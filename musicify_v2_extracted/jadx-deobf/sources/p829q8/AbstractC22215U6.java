package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.U6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22215U6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final View f72944X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f72945Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f72946Z;

    /* JADX INFO: renamed from: a0 */
    public final LinearLayout f72947a0;

    /* JADX INFO: renamed from: b0 */
    public CollectionItemView f72948b0;

    /* JADX INFO: renamed from: c0 */
    public InterfaceC11571R0 f72949c0;

    /* JADX INFO: renamed from: d0 */
    public int f72950d0;

    public AbstractC22215U6(InterfaceC8877f interfaceC8877f, View view, View view2, CustomTextView customTextView, CustomTextView customTextView2, LinearLayout linearLayout) {
        super(interfaceC8877f, view, 1);
        this.f72944X = view2;
        this.f72945Y = customTextView;
        this.f72946Z = customTextView2;
        this.f72947a0 = linearLayout;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28786o0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28787p0(InterfaceC11571R0 interfaceC11571R0);
}
