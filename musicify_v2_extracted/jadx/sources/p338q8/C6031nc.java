package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.nc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6031nc extends AbstractC5816b0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f73069b0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ConstraintLayout f73070Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73071a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73069b0 = sparseIntArray;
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
    public C6031nc(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 21, null, f73069b0);
        View view2 = (View) objArrC[11];
        View view3 = (View) objArrC[1];
        super(fVar, view, view2, view3);
        this.f73071a0 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        this.f73070Z = constraintLayout;
        constraintLayout.setTag(null);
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
            j10 = this.f73071a0;
            this.f73071a0 = 0L;
        }
        if ((j10 & 1) != 0) {
            ConstraintLayout constraintLayout = this.f73070Z;
            I8.z(constraintLayout, constraintLayout.getResources().getDimension(R.dimen.endMargin) - this.f73070Z.getResources().getDimension(R.dimen.favorite_icon_width_16));
            ConstraintLayout constraintLayout2 = this.f73070Z;
            I8.y(constraintLayout2, constraintLayout2.getResources().getDimension(R.dimen.endMargin) - this.f73070Z.getResources().getDimension(R.dimen.favorite_icon_width_16));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73071a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73071a0 = 1L;
        }
        b0();
    }
}
