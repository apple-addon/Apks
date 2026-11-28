package p829q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.ExpandCollapseTextView;

/* JADX INFO: renamed from: q8.Ra */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22168Ra extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ExpandCollapseTextView f72725X;

    /* JADX INFO: renamed from: Y */
    public final ConstraintLayout f72726Y;

    /* JADX INFO: renamed from: Z */
    public String f72727Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f72728a0;

    /* JADX INFO: renamed from: b0 */
    public Boolean f72729b0;

    /* JADX INFO: renamed from: c0 */
    public View.OnClickListener f72730c0;

    public AbstractC22168Ra(InterfaceC8877f interfaceC8877f, View view, ExpandCollapseTextView expandCollapseTextView, ConstraintLayout constraintLayout) {
        super(interfaceC8877f, view, 0);
        this.f72725X = expandCollapseTextView;
        this.f72726Y = constraintLayout;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28731o0(View.OnClickListener onClickListener);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28732p0(boolean z10);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28733q0(Boolean bool);

    public abstract void setText(String str);
}
