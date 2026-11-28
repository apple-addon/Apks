package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;

/* JADX INFO: renamed from: q8.ig */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22471ig extends AbstractC22329b0 {

    /* JADX INFO: renamed from: a0 */
    public static final SparseIntArray f74371a0;

    /* JADX INFO: renamed from: Z */
    public long f74372Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74371a0 = sparseIntArray;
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
            j10 = this.f74372Z;
            this.f74372Z = 0L;
        }
        if ((j10 & 1) != 0) {
            ((CustomImageView) this.f73590X).setDefaultBackgroundVisible(false);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74372Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74372Z = 1L;
        }
        m11684b0();
    }
}
