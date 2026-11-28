package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.kg */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22507kg extends AbstractC22489jg {

    /* JADX INFO: renamed from: g0 */
    public static final SparseIntArray f74529g0;

    /* JADX INFO: renamed from: f0 */
    public long f74530f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74529g0 = sparseIntArray;
        sparseIntArray.put(R.id.artwork, 1);
        sparseIntArray.put(R.id.signin, 2);
        sparseIntArray.put(R.id.close_button, 3);
        sparseIntArray.put(R.id.guideline, 4);
        sparseIntArray.put(R.id.title, 5);
        sparseIntArray.put(R.id.message, 6);
        sparseIntArray.put(R.id.caption, 7);
        sparseIntArray.put(R.id.space_between_text_and_footnote, 8);
        sparseIntArray.put(R.id.footnote, 9);
        sparseIntArray.put(R.id.space1, 10);
        sparseIntArray.put(R.id.offer_btn, 11);
        sparseIntArray.put(R.id.base, 12);
        sparseIntArray.put(R.id.secondary_btn, 13);
        sparseIntArray.put(R.id.activity_loader, 14);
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
        synchronized (this) {
            this.f74530f0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74530f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74530f0 = 1L;
        }
        m11684b0();
    }
}
