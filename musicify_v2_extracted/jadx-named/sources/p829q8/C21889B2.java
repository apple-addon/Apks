package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.B2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21889B2 extends AbstractC21872A2 {

    /* JADX INFO: renamed from: g0 */
    public static final ViewDataBinding.C8869f f71300g0;

    /* JADX INFO: renamed from: h0 */
    public static final SparseIntArray f71301h0;

    /* JADX INFO: renamed from: f0 */
    public long f71302f0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(8);
        f71300g0 = c8869f;
        c8869f.m11700a(1, new String[]{"library_artist_details_with_no_content"}, new int[]{3}, new int[]{R.layout.library_artist_details_with_no_content});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71301h0 = sparseIntArray;
        sparseIntArray.put(R.id.error_layout, 2);
        sparseIntArray.put(R.id.library_refresh_layout, 4);
        sparseIntArray.put(R.id.library_details_list, 5);
        sparseIntArray.put(R.id.fastscroller, 6);
        sparseIntArray.put(R.id.progress_loader, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f71302f0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (310 != i10) {
            return false;
        }
        mo28562o0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71302f0;
            this.f71302f0 = 0L;
        }
        boolean z10 = this.f71243e0;
        if ((j10 & 6) != 0) {
            this.f71236X.mo28971o0(z10);
        }
        this.f71236X.m11692m();
    }

    @Override // p829q8.AbstractC21872A2
    /* JADX INFO: renamed from: o0 */
    public final void mo28562o0(boolean z10) {
        this.f71243e0 = z10;
        synchronized (this) {
            this.f71302f0 |= 2;
        }
        notifyPropertyChanged(C13449BR.offline);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f71302f0 != 0) {
                    return true;
                }
                return this.f71236X.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71302f0 = 4L;
        }
        this.f71236X.mo11697x();
        m11684b0();
    }
}
