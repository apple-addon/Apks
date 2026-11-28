package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I5 extends H5 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final SparseIntArray f70150e0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f70151d0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70150e0 = sparseIntArray;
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
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f70151d0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70151d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70151d0 = 1L;
        }
        b0();
    }
}
