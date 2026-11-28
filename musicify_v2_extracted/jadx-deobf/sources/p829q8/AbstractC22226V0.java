package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22226V0 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextButton f73002X;

    /* JADX INFO: renamed from: Y */
    public CollectionItemView f73003Y;

    /* JADX INFO: renamed from: Z */
    public InterfaceC11571R0 f73004Z;

    /* JADX INFO: renamed from: a0 */
    public int f73005a0;

    /* JADX INFO: renamed from: b0 */
    public float f73006b0;

    /* JADX INFO: renamed from: c0 */
    public float f73007c0;

    /* JADX INFO: renamed from: d0 */
    public String f73008d0;

    public AbstractC22226V0(InterfaceC8877f interfaceC8877f, View view, CustomTextButton customTextButton) {
        super(interfaceC8877f, view, 1);
        this.f73002X = customTextButton;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28796o0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28797p0(InterfaceC11571R0 interfaceC11571R0);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28798q0(float f10);

    public abstract void setLabel(String str);

    public abstract void setPosition(int i10);
}
