package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.U7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22216U7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final View f72951X;

    /* JADX INFO: renamed from: Y */
    public final CustomImageView f72952Y;

    /* JADX INFO: renamed from: Z */
    public CollectionItemView f72953Z;

    /* JADX INFO: renamed from: a0 */
    public InterfaceC11571R0 f72954a0;

    /* JADX INFO: renamed from: b0 */
    public int f72955b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f72956c0;

    public AbstractC22216U7(View view, View view2, InterfaceC8877f interfaceC8877f, CustomImageView customImageView) {
        super(interfaceC8877f, view, 1);
        this.f72951X = view2;
        this.f72952Y = customImageView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28788o0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28789p0(InterfaceC11571R0 interfaceC11571R0);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28790q0(boolean z10);

    public abstract void setPosition(int i10);
}
