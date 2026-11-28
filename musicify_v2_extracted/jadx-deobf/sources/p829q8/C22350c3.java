package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.download.views.DownloadProgressButton;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.c3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22350c3 extends AbstractC22332b3 {

    /* JADX INFO: renamed from: c0 */
    public final DownloadProgressButton f73683c0;

    /* JADX INFO: renamed from: d0 */
    public long f73684d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22350c3(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null);
        this.f73684d0 = -1L;
        DownloadProgressButton downloadProgressButton = (DownloadProgressButton) objArrM11671C[0];
        this.f73683c0 = downloadProgressButton;
        downloadProgressButton.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73684d0 |= 1;
            }
            return true;
        }
        if (i11 != 277) {
            return false;
        }
        synchronized (this) {
            this.f73684d0 |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            mo28860q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            mo28858o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (343 == i10) {
            setProgress(((Float) obj).floatValue());
            return true;
        }
        if (95 == i10) {
            this.f73598Y = (InterfaceC11571R0) obj;
            return true;
        }
        if (344 != i10) {
            return false;
        }
        mo28861r0((BaseContentItem) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0057 A[PHI: r2
      0x0057: PHI (r2v3 long) = (r2v0 long), (r2v7 long) binds: [B:14:0x003f, B:21:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        boolean z10;
        boolean z11;
        synchronized (this) {
            j10 = this.f73684d0;
            this.f73684d0 = 0L;
        }
        boolean z12 = this.f73599Z;
        boolean z13 = this.f73600a0;
        float f10 = this.f73601b0;
        BaseContentItem baseContentItem = this.f73597X;
        long j11 = j10 & 79;
        String strM15877i = (j11 == 0 || (j10 & 72) == 0) ? null : TrackActionButton.m15877i(f10, this.f31017d.getContext());
        boolean zIsLoading = false;
        if ((111 & j10) != 0) {
            if (j11 != 0) {
                boolean zM15878j = TrackActionButton.m15878j(baseContentItem, z12, z13, f10);
                if (j11 != 0) {
                    j10 |= zM15878j ? 256L : 128L;
                }
                if (zM15878j) {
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
        if ((j10 & 72) != 0 && ViewDataBinding.f31006L >= 4) {
            this.f73683c0.setContentDescription(strM15877i);
        }
        if ((79 & j10) != 0) {
            this.f73683c0.setVisibility(i10);
        }
        if (j13 != 0) {
            this.f73683c0.setDownloadProgress(f10);
        }
        if ((j10 & 97) != 0) {
            this.f73683c0.setLoading(z10);
        }
    }

    @Override // p829q8.AbstractC22332b3
    /* JADX INFO: renamed from: o0 */
    public final void mo28858o0(boolean z10) {
        this.f73600a0 = z10;
        synchronized (this) {
            this.f73684d0 |= 4;
        }
        notifyPropertyChanged(13);
        m11684b0();
    }

    @Override // p829q8.AbstractC22332b3
    /* JADX INFO: renamed from: p0 */
    public final void mo28859p0(InterfaceC11571R0 interfaceC11571R0) {
        this.f73598Y = interfaceC11571R0;
    }

    @Override // p829q8.AbstractC22332b3
    /* JADX INFO: renamed from: q0 */
    public final void mo28860q0(boolean z10) {
        this.f73599Z = z10;
        synchronized (this) {
            this.f73684d0 |= 2;
        }
        notifyPropertyChanged(219);
        m11684b0();
    }

    @Override // p829q8.AbstractC22332b3
    /* JADX INFO: renamed from: r0 */
    public final void mo28861r0(BaseContentItem baseContentItem) {
        m11695n0(0, baseContentItem);
        this.f73597X = baseContentItem;
        synchronized (this) {
            this.f73684d0 |= 1;
        }
        notifyPropertyChanged(C13449BR.progressContentItem);
        m11684b0();
    }

    @Override // p829q8.AbstractC22332b3
    public final void setProgress(float f10) {
        this.f73601b0 = f10;
        synchronized (this) {
            this.f73684d0 |= 8;
        }
        notifyPropertyChanged(C13449BR.progress);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73684d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73684d0 = 64L;
        }
        m11684b0();
    }
}
