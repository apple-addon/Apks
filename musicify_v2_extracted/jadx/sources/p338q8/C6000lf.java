package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.download.views.DownloadProgressButton;

/* JADX INFO: renamed from: q8.lf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6000lf extends E1 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final DownloadProgressButton f72927c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72928d0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6000lf(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, null);
        super(fVar, view, (LinearLayout) objArrC[2], (LinearLayout) objArrC[1], (TintableImageView) objArrC[3], (DownloadProgressButton) objArrC[4]);
        this.f72928d0 = -1L;
        ((LinearLayout) this.f69834a0).setTag(null);
        ((LinearLayout) this.f69831X).setTag(null);
        ((FrameLayout) objArrC[0]).setTag(null);
        DownloadProgressButton downloadProgressButton = (DownloadProgressButton) objArrC[5];
        this.f72927c0 = downloadProgressButton;
        downloadProgressButton.setTag(null);
        ((TintableImageView) this.f69835b0).setTag(null);
        ((DownloadProgressButton) this.f69832Y).setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (56 != i10) {
            return false;
        }
        this.f69833Z = ((Integer) obj).intValue();
        synchronized (this) {
            this.f72928d0 |= 1;
        }
        notifyPropertyChanged(56);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        int i11;
        boolean z10;
        int i12;
        int i13;
        boolean z11;
        synchronized (this) {
            j10 = this.f72928d0;
            this.f72928d0 = 0L;
        }
        int i14 = this.f69833Z;
        long j11 = j10 & 3;
        int i15 = 0;
        if (j11 != 0) {
            boolean z12 = i14 == 3;
            boolean z13 = i14 == 1;
            boolean z14 = i14 == 0;
            z11 = i14 == 4;
            z10 = i14 == 2;
            if (j11 != 0) {
                j10 |= z12 ? 128L : 64L;
            }
            if ((j10 & 3) != 0) {
                j10 |= z13 ? 32L : 16L;
            }
            if ((j10 & 3) != 0) {
                j10 |= z14 ? 2048L : 1024L;
            }
            if ((j10 & 3) != 0) {
                j10 |= z11 ? 512L : 256L;
            }
            if ((j10 & 3) != 0) {
                j10 |= z10 ? 8L : 4L;
            }
            int i16 = z12 ? 0 : 8;
            i11 = z13 ? 0 : 8;
            i12 = z14 ? 0 : 8;
            i13 = z11 ? 0 : 8;
            i10 = z10 ? 0 : 8;
            i15 = i16;
        } else {
            i10 = 0;
            i11 = 0;
            z10 = false;
            i12 = 0;
            i13 = 0;
            z11 = false;
        }
        if ((j10 & 3) != 0) {
            ((LinearLayout) this.f69834a0).setVisibility(i15);
            ((LinearLayout) this.f69831X).setVisibility(i12);
            this.f72927c0.setVisibility(i13);
            this.f72927c0.setLoading(z11);
            ((TintableImageView) this.f69835b0).setVisibility(i11);
            ((DownloadProgressButton) this.f69832Y).setVisibility(i10);
            ((DownloadProgressButton) this.f69832Y).setLoading(z10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72928d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72928d0 = 2L;
        }
        b0();
    }
}
