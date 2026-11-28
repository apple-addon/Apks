package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ig extends AbstractC5816b0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final SparseIntArray f72663a0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f72664Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72663a0 = sparseIntArray;
        sparseIntArray.put(R.id.buttons_end_guidelines, 2);
        sparseIntArray.put(R.id.signin, 3);
        sparseIntArray.put(R.id.close_button, 4);
        sparseIntArray.put(R.id.offers_main, 5);
        sparseIntArray.put(R.id.guidelineStart, 6);
        sparseIntArray.put(R.id.guidelineEnd, 7);
        sparseIntArray.put(R.id.logo, 8);
        sparseIntArray.put(R.id.title, 9);
        sparseIntArray.put(R.id.message, 10);
        sparseIntArray.put(R.id.caption, 11);
        sparseIntArray.put(R.id.offer_btn, 12);
        sparseIntArray.put(R.id.activity_loader, 13);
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
            j10 = this.f72664Z;
            this.f72664Z = 0L;
        }
        if ((j10 & 1) != 0) {
            ((CustomImageView) this.f71882X).setDefaultBackgroundVisible(false);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72664Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72664Z = 1L;
        }
        b0();
    }
}
