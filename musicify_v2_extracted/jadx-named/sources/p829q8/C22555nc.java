package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.nc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22555nc extends AbstractC22329b0 {

    /* JADX INFO: renamed from: b0 */
    public static final SparseIntArray f74777b0;

    /* JADX INFO: renamed from: Z */
    public final ConstraintLayout f74778Z;

    /* JADX INFO: renamed from: a0 */
    public long f74779a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74777b0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 1);
        sparseIntArray.put(R.id.space_top, 2);
        sparseIntArray.put(R.id.space_bottom, 3);
        sparseIntArray.put(R.id.list_favorite_icon_status, 4);
        sparseIntArray.put(R.id.list_profile_icon, 5);
        sparseIntArray.put(R.id.image, 6);
        sparseIntArray.put(R.id.dancing_bar, 7);
        sparseIntArray.put(R.id.monogram, 8);
        sparseIntArray.put(R.id.buttons_start_guidelines, 9);
        sparseIntArray.put(R.id.buttons_end_guideline, 10);
        sparseIntArray.put(R.id.buttons_gone, 11);
        sparseIntArray.put(R.id.buttons_start_guideline, 12);
        sparseIntArray.put(R.id.eyebrow, 13);
        sparseIntArray.put(R.id.title, 14);
        sparseIntArray.put(R.id.subtitle, 15);
        sparseIntArray.put(R.id.secondary_subtitle, 16);
        sparseIntArray.put(R.id.track_action_button, 17);
        sparseIntArray.put(R.id.download_progress, 18);
        sparseIntArray.put(R.id.menu_action_button, 19);
        sparseIntArray.put(R.id.edit_mode_item_check, 20);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22555nc(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 21, null, f74777b0);
        View view2 = (View) objArrM11671C[11];
        View view3 = (View) objArrM11671C[1];
        super(interfaceC8877f, view, view2, view3);
        this.f74779a0 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[0];
        this.f74778Z = constraintLayout;
        constraintLayout.setTag(null);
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
            j10 = this.f74779a0;
            this.f74779a0 = 0L;
        }
        if ((j10 & 1) != 0) {
            ConstraintLayout constraintLayout = this.f74778Z;
            C22014I8.m28656z(constraintLayout, constraintLayout.getResources().getDimension(R.dimen.endMargin) - this.f74778Z.getResources().getDimension(R.dimen.favorite_icon_width_16));
            ConstraintLayout constraintLayout2 = this.f74778Z;
            C22014I8.m28655y(constraintLayout2, constraintLayout2.getResources().getDimension(R.dimen.endMargin) - this.f74778Z.getResources().getDimension(R.dimen.favorite_icon_width_16));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74779a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74779a0 = 1L;
        }
        m11684b0();
    }
}
