package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Vb extends Ub {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f71379c0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f71380b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71379c0 = sparseIntArray;
        sparseIntArray.put(R.id.action_sheet_outside, 1);
        sparseIntArray.put(R.id.action_sheet_list, 2);
        sparseIntArray.put(R.id.replay_webview_container, 3);
        sparseIntArray.put(R.id.bottom_sheet_handler_container, 4);
        sparseIntArray.put(R.id.bottom_sheet_grapple, 5);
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
            this.f71380b0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71380b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71380b0 = 1L;
        }
        b0();
    }
}
