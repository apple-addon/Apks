package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.O4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22112O4 extends AbstractC22095N4 {

    /* JADX INFO: renamed from: h0 */
    public static final SparseIntArray f72423h0;

    /* JADX INFO: renamed from: g0 */
    public long f72424g0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72423h0 = sparseIntArray;
        sparseIntArray.put(R.id.blur_target, 3);
        sparseIntArray.put(R.id.btn_close, 4);
        sparseIntArray.put(R.id.recycler_view, 5);
        sparseIntArray.put(R.id.floating_app_bar_container, 6);
        sparseIntArray.put(R.id.fuse_progress_indicator, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (319 != i10) {
            return false;
        }
        mo28680o0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f72424g0;
            this.f72424g0 = 0L;
        }
        String str = this.f72339f0;
        long j11 = j10 & 3;
        int i10 = 0;
        if (j11 != 0) {
            boolean z10 = str == null;
            if (j11 != 0) {
                j10 |= z10 ? 8L : 4L;
            }
            if (z10) {
                i10 = 8;
            }
        }
        if ((j10 & 3) != 0) {
            this.f72333Z.setVisibility(i10);
            C2177e.m3548a(this.f72336c0, str);
        }
    }

    @Override // p829q8.AbstractC22095N4
    /* JADX INFO: renamed from: o0 */
    public final void mo28680o0(String str) {
        this.f72339f0 = str;
        synchronized (this) {
            this.f72424g0 |= 1;
        }
        notifyPropertyChanged(319);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72424g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72424g0 = 2L;
        }
        m11684b0();
    }
}
