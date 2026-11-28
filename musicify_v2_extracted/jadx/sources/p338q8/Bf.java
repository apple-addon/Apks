package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.AutosizeTextView;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Bf extends AbstractC5816b0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f69677b0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final LinearLayout f69678Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f69679a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69677b0 = sparseIntArray;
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
    public Bf(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 11, null, f69677b0);
        AppBarLayout appBarLayout = (AppBarLayout) objArrC[0];
        AutosizeTextView autosizeTextView = (AutosizeTextView) objArrC[1];
        super(fVar, view, appBarLayout, autosizeTextView);
        this.f69679a0 = -1L;
        ((AppBarLayout) this.f71882X).setTag(null);
        ((AutosizeTextView) this.f71883Y).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrC[2];
        this.f69678Z = linearLayout;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f69679a0;
            this.f69679a0 = 0L;
        }
        if ((j10 & 1) != 0) {
            AutosizeTextView autosizeTextView = (AutosizeTextView) this.f71883Y;
            G0.z(autosizeTextView, autosizeTextView.getResources().getDimension(R.dimen.endMargin));
            AutosizeTextView autosizeTextView2 = (AutosizeTextView) this.f71883Y;
            G0.y(autosizeTextView2, autosizeTextView2.getResources().getDimension(R.dimen.endMargin));
            LinearLayout linearLayout = this.f69678Z;
            G0.z(linearLayout, linearLayout.getResources().getDimension(R.dimen.endMargin));
            LinearLayout linearLayout2 = this.f69678Z;
            G0.y(linearLayout2, linearLayout2.getResources().getDimension(R.dimen.endMargin));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69679a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69679a0 = 1L;
        }
        b0();
    }
}
