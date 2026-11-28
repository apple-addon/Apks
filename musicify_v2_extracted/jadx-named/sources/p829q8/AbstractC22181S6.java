package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.S6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22181S6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final AutosizeTextView f72784X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f72785Y;

    /* JADX INFO: renamed from: Z */
    public final LinearLayout f72786Z;

    /* JADX INFO: renamed from: a0 */
    public CollectionItemView f72787a0;

    /* JADX INFO: renamed from: b0 */
    public InterfaceC11571R0 f72788b0;

    /* JADX INFO: renamed from: c0 */
    public float f72789c0;

    /* JADX INFO: renamed from: d0 */
    public int f72790d0;

    public AbstractC22181S6(InterfaceC8877f interfaceC8877f, View view, AutosizeTextView autosizeTextView, CustomTextView customTextView, LinearLayout linearLayout) {
        super(interfaceC8877f, view, 1);
        this.f72784X = autosizeTextView;
        this.f72785Y = customTextView;
        this.f72786Z = linearLayout;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28744o0(int i10);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28745p0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28746q0(InterfaceC11571R0 interfaceC11571R0);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28747r0(float f10);
}
