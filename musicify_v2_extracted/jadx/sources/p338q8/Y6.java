package p338q8;

import I2.e;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y6 extends W6 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f71624c0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71624c0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f71624c0 |= 12;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f71434b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71624c0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f71433a0 = collectionItemView;
        synchronized (this) {
            this.f71624c0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String title;
        String string;
        synchronized (this) {
            j10 = this.f71624c0;
            this.f71624c0 = 0L;
        }
        int i10 = this.f71434b0;
        CollectionItemView collectionItemView = this.f71433a0;
        long j11 = 18 & j10;
        if ((29 & j10) != 0) {
            if ((j10 & 21) != 0) {
                string = this.f71431Y.getResources().getString(R.string.ax_section_title_heading, collectionItemView != null ? collectionItemView.getTitle() : null);
            } else {
                string = null;
            }
            title = ((j10 & 25) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
        } else {
            title = null;
            string = null;
        }
        if ((21 & j10) != 0 && ViewDataBinding.f30553L >= 4) {
            this.f71431Y.setContentDescription(string);
        }
        if ((j10 & 25) != 0) {
            e.a(this.f71431Y, title);
        }
        if (j11 != 0) {
            this.f30570k.p().a(i10, this.f71432Z, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71624c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71624c0 = 16L;
        }
        b0();
    }
}
