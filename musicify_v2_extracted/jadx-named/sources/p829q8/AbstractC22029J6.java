package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.J6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22029J6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final View f71962X;

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f71963Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f71964Z;

    /* JADX INFO: renamed from: a0 */
    public final RelativeLayout f71965a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomTextView f71966b0;

    /* JADX INFO: renamed from: c0 */
    public final LinearLayout f71967c0;

    /* JADX INFO: renamed from: d0 */
    public CollectionItemView f71968d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f71969e0;

    /* JADX INFO: renamed from: f0 */
    public int f71970f0;

    /* JADX INFO: renamed from: g0 */
    public InterfaceC11571R0 f71971g0;

    public AbstractC22029J6(InterfaceC8877f interfaceC8877f, View view, View view2, CustomTextView customTextView, CustomTextView customTextView2, RelativeLayout relativeLayout, CustomTextView customTextView3, LinearLayout linearLayout) {
        super(interfaceC8877f, view, 1);
        this.f71962X = view2;
        this.f71963Y = customTextView;
        this.f71964Z = customTextView2;
        this.f71965a0 = relativeLayout;
        this.f71966b0 = customTextView3;
        this.f71967c0 = linearLayout;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28660o0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28661p0(InterfaceC11571R0 interfaceC11571R0);

    public abstract void setPosition(int i10);
}
