package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.download.views.DownloadProgressButton;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5836c3 extends AbstractC5819b3 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final DownloadProgressButton f71975c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f71976d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5836c3(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 1, null, null);
        this.f71976d0 = -1L;
        DownloadProgressButton downloadProgressButton = (DownloadProgressButton) objArrC[0];
        this.f71975c0 = downloadProgressButton;
        downloadProgressButton.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71976d0 |= 1;
            }
            return true;
        }
        if (i11 != 277) {
            return false;
        }
        synchronized (this) {
            this.f71976d0 |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (343 == i10) {
            setProgress(((Float) obj).floatValue());
            return true;
        }
        if (95 == i10) {
            this.f71890Y = (R0) obj;
            return true;
        }
        if (344 != i10) {
            return false;
        }
        r0((BaseContentItem) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0057 A[PHI: r2
      0x0057: PHI (r2v3 long) = (r2v0 long), (r2v7 long) binds: [B:14:0x003f, B:21:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        boolean z10;
        boolean z11;
        synchronized (this) {
            j10 = this.f71976d0;
            this.f71976d0 = 0L;
        }
        boolean z12 = this.f71891Z;
        boolean z13 = this.f71892a0;
        float f10 = this.f71893b0;
        BaseContentItem baseContentItem = this.f71889X;
        long j11 = j10 & 79;
        String strI = (j11 == 0 || (j10 & 72) == 0) ? null : TrackActionButton.i(f10, this.f30564d.getContext());
        boolean zIsLoading = false;
        if ((111 & j10) != 0) {
            if (j11 != 0) {
                boolean zJ = TrackActionButton.j(baseContentItem, z12, z13, f10);
                if (j11 != 0) {
                    j10 |= zJ ? 256L : 128L;
                }
                if (zJ) {
                    i10 = 0;
                } else {
                    i10 = 8;
                }
            } else {
                i10 = 0;
            }
            long j12 = j10 & 73;
            if (j12 != 0) {
                z11 = (baseContentItem != null ? baseContentItem.getProgress() : 0.0f) == -1.0f;
                if (j12 != 0) {
                    j10 |= z11 ? 1024L : 512L;
                }
            } else {
                z11 = false;
            }
            if ((j10 & 97) != 0 && baseContentItem != null) {
                zIsLoading = baseContentItem.isLoading();
            }
            z10 = zIsLoading;
            zIsLoading = z11;
        } else {
            i10 = 0;
            z10 = false;
        }
        long j13 = j10 & 73;
        if (j13 == 0) {
            f10 = 0.0f;
        } else if (zIsLoading) {
            f10 = -1.0f;
        }
        if ((j10 & 72) != 0 && ViewDataBinding.f30553L >= 4) {
            this.f71975c0.setContentDescription(strI);
        }
        if ((79 & j10) != 0) {
            this.f71975c0.setVisibility(i10);
        }
        if (j13 != 0) {
            this.f71975c0.setDownloadProgress(f10);
        }
        if ((j10 & 97) != 0) {
            this.f71975c0.setLoading(z10);
        }
    }

    @Override // p338q8.AbstractC5819b3
    public final void o0(boolean z10) {
        this.f71892a0 = z10;
        synchronized (this) {
            this.f71976d0 |= 4;
        }
        notifyPropertyChanged(13);
        b0();
    }

    @Override // p338q8.AbstractC5819b3
    public final void p0(R0 r10) {
        this.f71890Y = r10;
    }

    @Override // p338q8.AbstractC5819b3
    public final void q0(boolean z10) {
        this.f71891Z = z10;
        synchronized (this) {
            this.f71976d0 |= 2;
        }
        notifyPropertyChanged(219);
        b0();
    }

    @Override // p338q8.AbstractC5819b3
    public final void r0(BaseContentItem baseContentItem) {
        n0(0, baseContentItem);
        this.f71889X = baseContentItem;
        synchronized (this) {
            this.f71976d0 |= 1;
        }
        notifyPropertyChanged(BR.progressContentItem);
        b0();
    }

    @Override // p338q8.AbstractC5819b3
    public final void setProgress(float f10) {
        this.f71893b0 = f10;
        synchronized (this) {
            this.f71976d0 |= 8;
        }
        notifyPropertyChanged(BR.progress);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71976d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71976d0 = 64L;
        }
        b0();
    }
}
