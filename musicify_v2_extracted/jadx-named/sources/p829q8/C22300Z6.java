package p829q8;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Z6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22300Z6 extends AbstractC22249W6 {

    /* JADX INFO: renamed from: c0 */
    public long f73415c0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73415c0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f73415c0 |= 12;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f73142b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73415c0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f73141a0 = collectionItemView;
        synchronized (this) {
            this.f73415c0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String title;
        String string;
        synchronized (this) {
            j10 = this.f73415c0;
            this.f73415c0 = 0L;
        }
        int i10 = this.f73142b0;
        CollectionItemView collectionItemView = this.f73141a0;
        long j11 = 18 & j10;
        if ((29 & j10) != 0) {
            if ((j10 & 21) != 0) {
                string = this.f73139Y.getResources().getString(R.string.ax_section_title_heading, collectionItemView != null ? collectionItemView.getTitle() : null);
            } else {
                string = null;
            }
            title = ((j10 & 25) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
        } else {
            title = null;
            string = null;
        }
        if ((21 & j10) != 0 && ViewDataBinding.f31006L >= 4) {
            this.f73139Y.setContentDescription(string);
        }
        if ((j10 & 25) != 0) {
            C2177e.m3548a(this.f73139Y, title);
        }
        if (j11 != 0) {
            this.f31023k.mo11711p().mo16523a(i10, this.f73140Z, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73415c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73415c0 = 16L;
        }
        m11684b0();
    }
}
