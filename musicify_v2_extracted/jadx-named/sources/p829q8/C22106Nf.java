package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.Nf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22106Nf extends AbstractC22089Mf implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: g0 */
    public static final SparseIntArray f72384g0;

    /* JADX INFO: renamed from: d0 */
    public final ViewOnClickListenerC6669b f72385d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewOnClickListenerC6669b f72386e0;

    /* JADX INFO: renamed from: f0 */
    public long f72387f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72384g0 = sparseIntArray;
        sparseIntArray.put(R.id.buffering_loader, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22106Nf(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, f72384g0);
        super(interfaceC8877f, view, (LinearLayout) objArrM11671C[1], (ImageView) objArrM11671C[3], (CustomTextView) objArrM11671C[2], (CustomTextView) objArrM11671C[4]);
        this.f72387f0 = -1L;
        this.f72312X.setTag(null);
        ((RelativeLayout) objArrM11671C[0]).setTag(null);
        ((ImageView) this.f72314Z).setTag(null);
        ((CustomTextView) this.f72315a0).setTag(null);
        ((CustomTextView) this.f72316b0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72385d0 = new ViewOnClickListenerC6669b(this, 2);
        this.f72386e0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f72387f0 |= 1;
            }
            return true;
        }
        if (i11 == 195) {
            synchronized (this) {
                this.f72387f0 |= 4;
            }
            return true;
        }
        if (i11 == 117) {
            synchronized (this) {
                this.f72387f0 |= 8;
            }
            return true;
        }
        if (i11 != 343) {
            return false;
        }
        synchronized (this) {
            this.f72387f0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f72313Y;
            CollectionItemView collectionItemView = this.f72317c0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo15847t(view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f72313Y;
        CollectionItemView collectionItemView2 = this.f72317c0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo15847t(view, collectionItemView2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f72317c0 = collectionItemView;
            synchronized (this) {
                this.f72387f0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f72313Y = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f72387f0 |= 2;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        int i10;
        boolean z10;
        int i11;
        int i12;
        boolean zIsDownloaded;
        boolean zIsInLibrary;
        boolean z11;
        int i13;
        int i14;
        boolean z12;
        synchronized (this) {
            j10 = this.f72387f0;
            this.f72387f0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72317c0;
        float progress = 0.0f;
        if ((j10 & 61) != 0) {
            long j13 = j10 & 41;
            if (j13 != 0) {
                zIsDownloaded = collectionItemView != null ? collectionItemView.isDownloaded() : false;
                if (j13 != 0) {
                    j10 = zIsDownloaded ? j10 | 128 : j10 | 64;
                }
                i12 = zIsDownloaded ? 0 : 8;
            } else {
                i12 = 0;
                zIsDownloaded = false;
            }
            long j14 = j10 & 49;
            if (j14 != 0) {
                progress = collectionItemView != null ? collectionItemView.getProgress() : 0.0f;
                z12 = progress == -1.0f;
                if (j14 != 0) {
                    j10 = z12 ? j10 | 32768 : j10 | 16384;
                }
                i14 = z12 ? 8 : 0;
            } else {
                i14 = 0;
                z12 = false;
            }
            zIsInLibrary = collectionItemView != null ? collectionItemView.isInLibrary() : false;
            if ((j10 & 61) != 0) {
                j10 = zIsInLibrary ? j10 | 8192 : j10 | 4096;
            }
            long j15 = j10 & 37;
            if (j15 != 0) {
                if (j15 != 0) {
                    j10 |= !zIsInLibrary ? 2048L : 1024L;
                }
                i11 = !zIsInLibrary ? 0 : 8;
                j12 = 61;
            } else {
                j12 = 61;
                i11 = 0;
            }
            i10 = i14;
            z10 = z12;
            j11 = 0;
        } else {
            j11 = 0;
            j12 = 61;
            i10 = 0;
            z10 = false;
            i11 = 0;
            i12 = 0;
            zIsDownloaded = false;
            zIsInLibrary = false;
        }
        if ((8192 & j10) != j11) {
            if (collectionItemView != null) {
                zIsDownloaded = collectionItemView.isDownloaded();
            }
            if ((j10 & 41) != j11) {
                j10 = zIsDownloaded ? j10 | 128 : j10 | 64;
            }
            z11 = !zIsDownloaded;
        } else {
            z11 = false;
        }
        long j16 = j10 & j12;
        if (j16 != j11) {
            if (!zIsInLibrary) {
                z11 = false;
            }
            if (j16 != j11) {
                j10 = z11 ? j10 | 512 : j10 | 256;
            }
        } else {
            z11 = false;
        }
        if ((j10 & 512) != j11) {
            if (collectionItemView != null) {
                progress = collectionItemView.getProgress();
            }
            boolean z13 = progress == -1.0f;
            if ((j10 & 49) != j11) {
                j10 = z13 ? j10 | 32768 : j10 | 16384;
            }
            z10 = z13;
        }
        long j17 = j10 & j12;
        if (j17 != j11) {
            if (!z11) {
                z10 = false;
            }
            if (j17 != j11) {
                j10 |= z10 ? 131072L : 65536L;
            }
            i13 = z10 ? 0 : 8;
        } else {
            i13 = 0;
        }
        if ((32 & j10) != j11) {
            this.f72312X.setOnClickListener(this.f72386e0);
            ((ImageView) this.f72314Z).setOnClickListener(this.f72385d0);
        }
        if ((37 & j10) != j11) {
            this.f72312X.setVisibility(i11);
        }
        if ((j10 & j12) != j11) {
            ((ImageView) this.f72314Z).setVisibility(i13);
        }
        if ((j10 & 41) != j11) {
            ((CustomTextView) this.f72315a0).setVisibility(i12);
        }
        if ((j10 & 49) != j11) {
            ((CustomTextView) this.f72316b0).setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72387f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72387f0 = 32L;
        }
        m11684b0();
    }
}
