package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.PageHeaderActionButton;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.download.views.DownloadProgressButton;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.Playlist;
import p118F9.C1369o;

/* JADX INFO: renamed from: q8.Zf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22309Zf extends AbstractC22089Mf {

    /* JADX INFO: renamed from: d0 */
    public final DownloadProgressButton f73484d0;

    /* JADX INFO: renamed from: e0 */
    public long f73485e0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22309Zf(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, null);
        super(interfaceC8877f, view, (LinearLayout) objArrM11671C[2], (LinearLayout) objArrM11671C[1], (TintableImageView) objArrM11671C[3], (DownloadProgressButton) objArrM11671C[4]);
        this.f73485e0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f72312X.setTag(null);
        ((LinearLayout) this.f72314Z).setTag(null);
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        DownloadProgressButton downloadProgressButton = (DownloadProgressButton) objArrM11671C[5];
        this.f73484d0 = downloadProgressButton;
        downloadProgressButton.setTag(null);
        ((TintableImageView) this.f72315a0).setTag(null);
        ((DownloadProgressButton) this.f72316b0).setTag(null);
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
                this.f73485e0 |= 1;
            }
            return true;
        }
        if (i11 != 277) {
            return false;
        }
        synchronized (this) {
            this.f73485e0 |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f72313Y = (InterfaceC11571R0) obj;
            return true;
        }
        if (92 != i10) {
            return false;
        }
        BaseContentItem baseContentItem = (BaseContentItem) obj;
        m11695n0(0, baseContentItem);
        this.f72317c0 = baseContentItem;
        synchronized (this) {
            this.f73485e0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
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
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f73485e0;
            this.f73485e0 = 0L;
        }
        BaseContentItem baseContentItem = (BaseContentItem) this.f72317c0;
        int i14 = 0;
        if ((j10 & 13) != 0) {
            long j15 = j10 & 9;
            if (j15 != 0) {
                int i15 = PageHeaderActionButton.f41797y;
                boolean z11 = true;
                z10 = baseContentItem != null && baseContentItem.isDownloading() && !baseContentItem.isLoading() && baseContentItem.isInLibrary();
                boolean z12 = (baseContentItem == null || baseContentItem.isInLibrary() || baseContentItem.isLoading() || !C1369o.m2321r(baseContentItem.getContentType())) ? false : true;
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
            this.f31023k.mo11711p().mo16523a(-1, this.f72312X, baseContentItem);
            ((LinearLayout) this.f72314Z).setVisibility(i14);
            ((TintableImageView) this.f72315a0).setVisibility(i12);
            ((DownloadProgressButton) this.f72316b0).setVisibility(i10);
            ((DownloadProgressButton) this.f72316b0).setLoading(z10);
        }
        if ((j10 & 13) != j11) {
            this.f73484d0.setVisibility(i11);
            this.f73484d0.setLoading(zIsLoading);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73485e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73485e0 = 8L;
        }
        m11684b0();
    }
}
