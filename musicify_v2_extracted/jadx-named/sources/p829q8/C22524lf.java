package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.download.views.DownloadProgressButton;

/* JADX INFO: renamed from: q8.lf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22524lf extends AbstractC21939E1 {

    /* JADX INFO: renamed from: c0 */
    public final DownloadProgressButton f74635c0;

    /* JADX INFO: renamed from: d0 */
    public long f74636d0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22524lf(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, null);
        super(interfaceC8877f, view, (LinearLayout) objArrM11671C[2], (LinearLayout) objArrM11671C[1], (TintableImageView) objArrM11671C[3], (DownloadProgressButton) objArrM11671C[4]);
        this.f74636d0 = -1L;
        ((LinearLayout) this.f71542a0).setTag(null);
        ((LinearLayout) this.f71539X).setTag(null);
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        DownloadProgressButton downloadProgressButton = (DownloadProgressButton) objArrM11671C[5];
        this.f74635c0 = downloadProgressButton;
        downloadProgressButton.setTag(null);
        ((TintableImageView) this.f71543b0).setTag(null);
        ((DownloadProgressButton) this.f71540Y).setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (56 != i10) {
            return false;
        }
        this.f71541Z = ((Integer) obj).intValue();
        synchronized (this) {
            this.f74636d0 |= 1;
        }
        notifyPropertyChanged(56);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        boolean z10;
        int i12;
        int i13;
        boolean z11;
        synchronized (this) {
            j10 = this.f74636d0;
            this.f74636d0 = 0L;
        }
        int i14 = this.f71541Z;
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
            ((LinearLayout) this.f71542a0).setVisibility(i15);
            ((LinearLayout) this.f71539X).setVisibility(i12);
            this.f74635c0.setVisibility(i13);
            this.f74635c0.setLoading(z11);
            ((TintableImageView) this.f71543b0).setVisibility(i11);
            ((DownloadProgressButton) this.f71540Y).setVisibility(i10);
            ((DownloadProgressButton) this.f71540Y).setLoading(z10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74636d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74636d0 = 2L;
        }
        m11684b0();
    }
}
