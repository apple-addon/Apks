package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Cc extends Bc {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final SparseIntArray f69726d0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f69727c0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69726d0 = sparseIntArray;
        sparseIntArray.put(R.id.action_sheet_list, 1);
        sparseIntArray.put(R.id.close_button, 2);
        sparseIntArray.put(R.id.shareplay_icon, 3);
        sparseIntArray.put(R.id.shareplay_manager_title, 4);
        sparseIntArray.put(R.id.shareplay_manager_subtitle, 5);
        sparseIntArray.put(R.id.divider_view_one, 6);
        sparseIntArray.put(R.id.participants_recyclerview, 7);
        sparseIntArray.put(R.id.divider_view_two, 8);
        sparseIntArray.put(R.id.qr_code_container, 9);
        sparseIntArray.put(R.id.qr_code_textview, 10);
        sparseIntArray.put(R.id.qr_code, 11);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (318 == i10) {
            return true;
        }
        if (445 == i10) {
            return true;
        }
        if (317 == i10) {
            return true;
        }
        if (62 == i10) {
            return true;
        }
        if (461 != i10) {
            return false;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f69727c0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69727c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69727c0 = 32L;
        }
        b0();
    }
}
