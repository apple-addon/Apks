package p338q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B2 extends A2 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final ViewDataBinding.f f69592g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final SparseIntArray f69593h0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f69594f0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(8);
        f69592g0 = fVar;
        fVar.a(1, new String[]{"library_artist_details_with_no_content"}, new int[]{3}, new int[]{R.layout.library_artist_details_with_no_content});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69593h0 = sparseIntArray;
        sparseIntArray.put(R.id.error_layout, 2);
        sparseIntArray.put(R.id.library_refresh_layout, 4);
        sparseIntArray.put(R.id.library_details_list, 5);
        sparseIntArray.put(R.id.fastscroller, 6);
        sparseIntArray.put(R.id.progress_loader, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f69594f0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (310 != i10) {
            return false;
        }
        o0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f69594f0;
            this.f69594f0 = 0L;
        }
        boolean z10 = this.f69535e0;
        if ((j10 & 6) != 0) {
            this.f69528X.o0(z10);
        }
        this.f69528X.m();
    }

    @Override // p338q8.A2
    public final void o0(boolean z10) {
        this.f69535e0 = z10;
        synchronized (this) {
            this.f69594f0 |= 2;
        }
        notifyPropertyChanged(BR.offline);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f69594f0 != 0) {
                    return true;
                }
                return this.f69528X.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69594f0 = 4L;
        }
        this.f69528X.x();
        b0();
    }
}
