package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.Cc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21916Cc extends AbstractC21899Bc {

    /* JADX INFO: renamed from: d0 */
    public static final SparseIntArray f71434d0;

    /* JADX INFO: renamed from: c0 */
    public long f71435c0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71434d0 = sparseIntArray;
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
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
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
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f71435c0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71435c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71435c0 = 32L;
        }
        m11684b0();
    }
}
