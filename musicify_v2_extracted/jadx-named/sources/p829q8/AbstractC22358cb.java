package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import java.io.Serializable;

/* JADX INFO: renamed from: q8.cb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22358cb extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final View f73720X;

    /* JADX INFO: renamed from: Y */
    public final ExpandCollapseTextView f73721Y;

    /* JADX INFO: renamed from: Z */
    public boolean f73722Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f73723a0;

    /* JADX INFO: renamed from: b0 */
    public final View f73724b0;

    /* JADX INFO: renamed from: c0 */
    public Object f73725c0;

    /* JADX INFO: renamed from: d0 */
    public Serializable f73726d0;

    public AbstractC22358cb(InterfaceC8877f interfaceC8877f, View view, View view2, ExpandCollapseTextView expandCollapseTextView, ExpandCollapseTextView expandCollapseTextView2) {
        super(interfaceC8877f, view, 0);
        this.f73720X = view2;
        this.f73721Y = expandCollapseTextView;
        this.f73724b0 = expandCollapseTextView2;
    }

    public AbstractC22358cb(InterfaceC8877f interfaceC8877f, View view, View view2, FrameLayout frameLayout, ExpandCollapseTextView expandCollapseTextView) {
        super(interfaceC8877f, view, 1);
        this.f73720X = view2;
        this.f73724b0 = frameLayout;
        this.f73721Y = expandCollapseTextView;
    }
}
