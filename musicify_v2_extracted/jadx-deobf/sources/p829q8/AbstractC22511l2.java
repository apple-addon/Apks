package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.l2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22511l2 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final View f74544X;

    /* JADX INFO: renamed from: Y */
    public InterfaceC11571R0 f74545Y;

    /* JADX INFO: renamed from: Z */
    public int f74546Z;

    /* JADX INFO: renamed from: a0 */
    public final View f74547a0;

    /* JADX INFO: renamed from: b0 */
    public final View f74548b0;

    /* JADX INFO: renamed from: c0 */
    public CollectionItemView f74549c0;

    public /* synthetic */ AbstractC22511l2(InterfaceC8877f interfaceC8877f, View view, View view2, View view3, View view4) {
        super(interfaceC8877f, view, 1);
        this.f74544X = view2;
        this.f74547a0 = view3;
        this.f74548b0 = view4;
    }

    public AbstractC22511l2(InterfaceC8877f interfaceC8877f, View view, View view2, LinearLayout linearLayout, CustomTextButton customTextButton) {
        super(interfaceC8877f, view, 1);
        this.f74547a0 = view2;
        this.f74548b0 = linearLayout;
        this.f74544X = customTextButton;
    }

    public AbstractC22511l2(InterfaceC8877f interfaceC8877f, View view, CustomTextButton customTextButton, CustomTextToggleButton customTextToggleButton, CustomTextButton customTextButton2) {
        super(interfaceC8877f, view, 1);
        this.f74544X = customTextButton;
        this.f74548b0 = customTextToggleButton;
        this.f74547a0 = customTextButton2;
    }
}
