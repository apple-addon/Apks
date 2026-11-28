package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.eb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22394eb extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CustomTextView f73951X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f73952Y;

    /* JADX INFO: renamed from: Z */
    public CollectionItemView f73953Z;

    /* JADX INFO: renamed from: a0 */
    public InterfaceC11571R0 f73954a0;

    /* JADX INFO: renamed from: b0 */
    public float f73955b0;

    public AbstractC22394eb(InterfaceC8877f interfaceC8877f, View view, CustomTextView customTextView, CustomTextView customTextView2) {
        super(interfaceC8877f, view, 1);
        this.f73951X = customTextView;
        this.f73952Y = customTextView2;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28889o0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28890p0(float f10);
}
