package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.I5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22011I5 extends AbstractC21994H5 {

    /* JADX INFO: renamed from: e0 */
    public static final SparseIntArray f71858e0;

    /* JADX INFO: renamed from: d0 */
    public long f71859d0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71858e0 = sparseIntArray;
        sparseIntArray.put(R.id.center_guide, 1);
        sparseIntArray.put(R.id.cancel_button, 2);
        sparseIntArray.put(R.id.amplify_code_loading_apple_logo, 3);
        sparseIntArray.put(R.id.amplify_code_loading_title_container, 4);
        sparseIntArray.put(R.id.amplify_code_loading_title, 5);
        sparseIntArray.put(R.id.amplify_code_loading_description, 6);
        sparseIntArray.put(R.id.editRedeemCode, 7);
        sparseIntArray.put(R.id.continue_button, 8);
        sparseIntArray.put(R.id.loader_container, 9);
        sparseIntArray.put(R.id.progress_loader, 10);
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
            this.f71859d0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71859d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71859d0 = 1L;
        }
        m11684b0();
    }
}
