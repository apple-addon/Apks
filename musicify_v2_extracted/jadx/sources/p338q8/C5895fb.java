package p338q8;

import I2.e;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.fb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5895fb extends AbstractC5878eb {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f72346c0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72346c0 |= 1;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f72346c0 |= 64;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (272 == i10) {
            p0(((Float) obj).floatValue());
            return true;
        }
        if (170 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 == i10) {
            this.f72246a0 = (R0) obj;
            return true;
        }
        if (174 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        o0((CollectionItemView) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72346c0;
            this.f72346c0 = 0L;
        }
        float dimension = this.f72247b0;
        CollectionItemView collectionItemView = this.f72245Z;
        long j11 = j10 & 130;
        boolean z10 = false;
        float f10 = 0.0f;
        if (j11 != 0) {
            z10 = dimension == 0.0f;
            if (j11 != 0) {
                j10 |= z10 ? 512L : 256L;
            }
        }
        long j12 = 193 & j10;
        String description = (j12 == 0 || collectionItemView == null) ? null : collectionItemView.getDescription();
        long j13 = 130 & j10;
        if (j13 != 0) {
            if (z10) {
                dimension = this.f72244Y.getResources().getDimension(R.dimen.smaller_margin_10);
            }
            f10 = dimension;
        }
        if (j12 != 0) {
            e.a(this.f72243X, description);
        }
        if (j13 != 0) {
            CustomTextView customTextView = this.f72244Y;
            customTextView.setLineSpacing(f10, customTextView.getLineSpacingMultiplier());
        }
        if ((j10 & 129) != 0) {
            this.f30570k.p().c(this.f72244Y, collectionItemView);
        }
    }

    @Override // p338q8.AbstractC5878eb
    public final void o0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f72245Z = collectionItemView;
        synchronized (this) {
            this.f72346c0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.AbstractC5878eb
    public final void p0(float f10) {
        this.f72247b0 = f10;
        synchronized (this) {
            this.f72346c0 |= 2;
        }
        notifyPropertyChanged(BR.lineSpacing);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72346c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72346c0 = 128L;
        }
        b0();
    }
}
