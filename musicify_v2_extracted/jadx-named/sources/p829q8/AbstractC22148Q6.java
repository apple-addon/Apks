package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.Q6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22148Q6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final View f72593X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f72594Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f72595Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f72596a0;

    /* JADX INFO: renamed from: b0 */
    public CollectionItemView f72597b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f72598c0;

    /* JADX INFO: renamed from: d0 */
    public InterfaceC11571R0 f72599d0;

    public AbstractC22148Q6(InterfaceC8877f interfaceC8877f, View view, View view2, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3) {
        super(interfaceC8877f, view, 1);
        this.f72593X = view2;
        this.f72594Y = customTextView;
        this.f72595Z = customTextView2;
        this.f72596a0 = customTextView3;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28714o0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28715p0(InterfaceC11571R0 interfaceC11571R0);
}
