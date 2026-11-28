package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.AutosizeTextView;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: renamed from: q8.Bf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21902Bf extends AbstractC22329b0 {

    /* JADX INFO: renamed from: b0 */
    public static final SparseIntArray f71385b0;

    /* JADX INFO: renamed from: Z */
    public final LinearLayout f71386Z;

    /* JADX INFO: renamed from: a0 */
    public long f71387a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71385b0 = sparseIntArray;
        sparseIntArray.put(R.id.toolbar_actionbar, 3);
        sparseIntArray.put(R.id.main_title, 4);
        sparseIntArray.put(R.id.center_text_view, 5);
        sparseIntArray.put(R.id.right_text_view, 6);
        sparseIntArray.put(R.id.app_bar_view_container, 7);
        sparseIntArray.put(R.id.browse_upsell_recyclerview, 8);
        sparseIntArray.put(R.id.header_page_subtitle, 9);
        sparseIntArray.put(R.id.header_page_switch, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21902Bf(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 11, null, f71385b0);
        AppBarLayout appBarLayout = (AppBarLayout) objArrM11671C[0];
        AutosizeTextView autosizeTextView = (AutosizeTextView) objArrM11671C[1];
        super(interfaceC8877f, view, appBarLayout, autosizeTextView);
        this.f71387a0 = -1L;
        ((AppBarLayout) this.f73590X).setTag(null);
        ((AutosizeTextView) this.f73591Y).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[2];
        this.f71386Z = linearLayout;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71387a0;
            this.f71387a0 = 0L;
        }
        if ((j10 & 1) != 0) {
            AutosizeTextView autosizeTextView = (AutosizeTextView) this.f73591Y;
            C21972G0.m28635z(autosizeTextView, autosizeTextView.getResources().getDimension(R.dimen.endMargin));
            AutosizeTextView autosizeTextView2 = (AutosizeTextView) this.f73591Y;
            C21972G0.m28634y(autosizeTextView2, autosizeTextView2.getResources().getDimension(R.dimen.endMargin));
            LinearLayout linearLayout = this.f71386Z;
            C21972G0.m28635z(linearLayout, linearLayout.getResources().getDimension(R.dimen.endMargin));
            LinearLayout linearLayout2 = this.f71386Z;
            C21972G0.m28634y(linearLayout2, linearLayout2.getResources().getDimension(R.dimen.endMargin));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71387a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71387a0 = 1L;
        }
        m11684b0();
    }
}
