package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.Ld */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22070Ld extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final LinearLayout f72156X;

    /* JADX INFO: renamed from: Y */
    public final TintableImageView f72157Y;

    /* JADX INFO: renamed from: Z */
    public final AutosizeTextView f72158Z;

    /* JADX INFO: renamed from: a0 */
    public CollectionItemView f72159a0;

    /* JADX INFO: renamed from: b0 */
    public InterfaceC11571R0 f72160b0;

    /* JADX INFO: renamed from: c0 */
    public int f72161c0;

    public AbstractC22070Ld(InterfaceC8877f interfaceC8877f, View view, LinearLayout linearLayout, TintableImageView tintableImageView, AutosizeTextView autosizeTextView) {
        super(interfaceC8877f, view, 1);
        this.f72156X = linearLayout;
        this.f72157Y = tintableImageView;
        this.f72158Z = autosizeTextView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28671o0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28672p0(InterfaceC11571R0 interfaceC11571R0);

    public abstract void setPosition(int i10);
}
