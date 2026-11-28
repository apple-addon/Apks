package p338q8;

import I2.e;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V3 extends U3 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final FrameLayout f71302f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71303g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public V3(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, null);
        super(view, (ImageView) objArrC[1], fVar, (CustomTextButton) objArrC[5], (CustomTextView) objArrC[3], (CustomTextView) objArrC[2]);
        this.f71303g0 = -1L;
        this.f71222X.setTag(null);
        this.f71223Y.setTag(null);
        this.f71224Z.setTag(null);
        this.f71225a0.setTag(null);
        ((LinearLayout) objArrC[0]).setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrC[4];
        this.f71302f0 = frameLayout;
        frameLayout.setTag(null);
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
                this.f71303g0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71303g0 |= 16;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f71303g0 |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (388 == i10) {
            this.f71228d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71303g0 |= 2;
            }
            notifyPropertyChanged(388);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f71229e0 = (R0) obj;
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f71226b0 = collectionItemView;
            synchronized (this) {
                this.f71303g0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (381 != i10) {
            return false;
        }
        this.f71227c0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f71303g0 |= 8;
        }
        notifyPropertyChanged(BR.showButton);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b A[PHI: r2
      0x002b: PHI (r2v1 long) = (r2v0 long), (r2v7 long) binds: [B:7:0x0019, B:13:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        String str;
        String label;
        long j11;
        String str2;
        synchronized (this) {
            j10 = this.f71303g0;
            this.f71303g0 = 0L;
        }
        boolean z10 = this.f71228d0;
        CollectionItemView collectionItemView = this.f71226b0;
        boolean z11 = this.f71227c0;
        long j12 = j10 & 66;
        int i11 = 0;
        if (j12 == 0) {
            i10 = 0;
        } else {
            if (j12 != 0) {
                j10 |= z10 ? 256L : 128L;
            }
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        String title = null;
        if ((113 & j10) != 0) {
            label = ((j10 & 65) == 0 || collectionItemView == null) ? null : collectionItemView.getLabel();
            String description = ((j10 & 97) == 0 || collectionItemView == null) ? null : collectionItemView.getDescription();
            if ((j10 & 81) != 0 && collectionItemView != null) {
                title = collectionItemView.getTitle();
            }
            str = description;
            str2 = title;
            j11 = 0;
        } else {
            str = null;
            label = null;
            j11 = 0;
            str2 = null;
        }
        long j13 = j10 & 72;
        if (j13 != j11) {
            if (j13 != j11) {
                j10 |= z11 ? 1024L : 512L;
            }
            i11 = z11 ? 0 : 8;
        }
        if ((j10 & 65) != j11) {
            e.a(this.f71222X, label);
        }
        if ((j10 & 97) != j11) {
            e.a(this.f71223Y, str);
        }
        if ((j10 & 66) != j11) {
            this.f71224Z.setVisibility(i10);
        }
        if ((j10 & 81) != j11) {
            e.a(this.f71225a0, str2);
        }
        if ((j10 & 72) != j11) {
            this.f71302f0.setVisibility(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71303g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71303g0 = 64L;
        }
        b0();
    }
}
