package p829q8;

import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.fb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22412fb extends AbstractC22394eb {

    /* JADX INFO: renamed from: c0 */
    public long f74054c0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f74054c0 |= 1;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f74054c0 |= 64;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (272 == i10) {
            mo28890p0(((Float) obj).floatValue());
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
            this.f73954a0 = (InterfaceC11571R0) obj;
            return true;
        }
        if (174 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        mo28889o0((CollectionItemView) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74054c0;
            this.f74054c0 = 0L;
        }
        float dimension = this.f73955b0;
        CollectionItemView collectionItemView = this.f73953Z;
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
                dimension = this.f73952Y.getResources().getDimension(R.dimen.smaller_margin_10);
            }
            f10 = dimension;
        }
        if (j12 != 0) {
            C2177e.m3548a(this.f73951X, description);
        }
        if (j13 != 0) {
            CustomTextView customTextView = this.f73952Y;
            customTextView.setLineSpacing(f10, customTextView.getLineSpacingMultiplier());
        }
        if ((j10 & 129) != 0) {
            this.f31023k.mo11711p().mo17204c(this.f73952Y, collectionItemView);
        }
    }

    @Override // p829q8.AbstractC22394eb
    /* JADX INFO: renamed from: o0 */
    public final void mo28889o0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f73953Z = collectionItemView;
        synchronized (this) {
            this.f74054c0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22394eb
    /* JADX INFO: renamed from: p0 */
    public final void mo28890p0(float f10) {
        this.f73955b0 = f10;
        synchronized (this) {
            this.f74054c0 |= 2;
        }
        notifyPropertyChanged(C13449BR.lineSpacing);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74054c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74054c0 = 128L;
        }
        m11684b0();
    }
}
