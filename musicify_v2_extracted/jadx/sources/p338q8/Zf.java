package p338q8;

import F9.o;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.PageHeaderActionButton;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.download.views.DownloadProgressButton;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.Playlist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Zf extends Mf {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final DownloadProgressButton f71776d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f71777e0;

    /* JADX WARN: Illegal instructions before constructor call */
    public Zf(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, null);
        super(fVar, view, (LinearLayout) objArrC[2], (LinearLayout) objArrC[1], (TintableImageView) objArrC[3], (DownloadProgressButton) objArrC[4]);
        this.f71777e0 = -1L;
        k(InterfaceC6171w0.class);
        this.f70604X.setTag(null);
        ((LinearLayout) this.f70606Z).setTag(null);
        ((FrameLayout) objArrC[0]).setTag(null);
        DownloadProgressButton downloadProgressButton = (DownloadProgressButton) objArrC[5];
        this.f71776d0 = downloadProgressButton;
        downloadProgressButton.setTag(null);
        ((TintableImageView) this.f70607a0).setTag(null);
        ((DownloadProgressButton) this.f70608b0).setTag(null);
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
                this.f71777e0 |= 1;
            }
            return true;
        }
        if (i11 != 277) {
            return false;
        }
        synchronized (this) {
            this.f71777e0 |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f70605Y = (R0) obj;
            return true;
        }
        if (92 != i10) {
            return false;
        }
        BaseContentItem baseContentItem = (BaseContentItem) obj;
        n0(0, baseContentItem);
        this.f70609c0 = baseContentItem;
        synchronized (this) {
            this.f71777e0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        int i10;
        int i11;
        int i12;
        boolean zIsLoading;
        boolean z10;
        int i13;
        long j12;
        long j13;
        long j14;
        synchronized (this) {
            j10 = this.f71777e0;
            this.f71777e0 = 0L;
        }
        BaseContentItem baseContentItem = (BaseContentItem) this.f70609c0;
        int i14 = 0;
        if ((j10 & 13) != 0) {
            long j15 = j10 & 9;
            if (j15 != 0) {
                int i15 = PageHeaderActionButton.f40611y;
                boolean z11 = true;
                z10 = baseContentItem != null && baseContentItem.isDownloading() && !baseContentItem.isLoading() && baseContentItem.isInLibrary();
                boolean z12 = (baseContentItem == null || baseContentItem.isInLibrary() || baseContentItem.isLoading() || !o.r(baseContentItem.getContentType())) ? false : true;
                if (baseContentItem == null || !baseContentItem.isInLibrary() || baseContentItem.isDownloaded() || baseContentItem.isDownloading() || baseContentItem.isLoading()) {
                    j11 = 0;
                } else {
                    j11 = 0;
                    if ((baseContentItem instanceof Playlist) && ((Playlist) baseContentItem).getLibraryTrackCount() <= 0 && baseContentItem.getTrackCount() <= 0) {
                    }
                    if (j15 != 0) {
                        if (z10) {
                            j14 = 512;
                        } else {
                            j14 = 256;
                        }
                        j10 |= j14;
                    }
                    if ((j10 & 9) != j11) {
                        if (z12) {
                            j13 = 128;
                        } else {
                            j13 = 64;
                        }
                        j10 |= j13;
                    }
                    if ((j10 & 9) != j11) {
                        if (z11) {
                            j12 = 2048;
                        } else {
                            j12 = 1024;
                        }
                        j10 |= j12;
                    }
                    if (z10) {
                        i10 = 0;
                    } else {
                        i10 = 8;
                    }
                    if (z12) {
                        i13 = 0;
                    } else {
                        i13 = 8;
                    }
                    if (z11) {
                        i12 = 0;
                    } else {
                        i12 = 8;
                    }
                }
                z11 = false;
                if (j15 != 0) {
                    if (z10) {
                        j14 = 512;
                    } else {
                        j14 = 256;
                    }
                    j10 |= j14;
                }
                if ((j10 & 9) != j11) {
                    if (z12) {
                        j13 = 128;
                    } else {
                        j13 = 64;
                    }
                    j10 |= j13;
                }
                if ((j10 & 9) != j11) {
                    if (z11) {
                        j12 = 2048;
                    } else {
                        j12 = 1024;
                    }
                    j10 |= j12;
                }
                if (z10) {
                    i10 = 0;
                } else {
                    i10 = 8;
                }
                if (z12) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                if (z11) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
            } else {
                j11 = 0;
                i10 = 0;
                i13 = 0;
                i12 = 0;
                z10 = false;
            }
            zIsLoading = baseContentItem != null ? baseContentItem.isLoading() : false;
            if ((j10 & 13) != j11) {
                j10 |= zIsLoading ? 32L : 16L;
            }
            i14 = i13;
            i11 = zIsLoading ? 0 : 8;
        } else {
            j11 = 0;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            zIsLoading = false;
            z10 = false;
        }
        if ((9 & j10) != j11) {
            this.f30570k.p().a(-1, this.f70604X, baseContentItem);
            ((LinearLayout) this.f70606Z).setVisibility(i14);
            ((TintableImageView) this.f70607a0).setVisibility(i12);
            ((DownloadProgressButton) this.f70608b0).setVisibility(i10);
            ((DownloadProgressButton) this.f70608b0).setLoading(z10);
        }
        if ((j10 & 13) != j11) {
            this.f71776d0.setVisibility(i11);
            this.f71776d0.setLoading(zIsLoading);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71777e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71777e0 = 8L;
        }
        b0();
    }
}
