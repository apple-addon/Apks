package p338q8;

import I2.e;
import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.le, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5999le extends AbstractC6109s6 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final SparseIntArray f72925g0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f72926f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72925g0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 4);
        sparseIntArray.put(R.id.icon, 5);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (65 == i10) {
            this.f73432e0 = (String) obj;
            synchronized (this) {
                this.f72926f0 |= 1;
            }
            notifyPropertyChanged(65);
            b0();
            return true;
        }
        if (422 == i10) {
            this.f73431d0 = (String) obj;
            synchronized (this) {
                this.f72926f0 |= 2;
            }
            notifyPropertyChanged(BR.subText);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f73430c0 = (String) obj;
        synchronized (this) {
            this.f72926f0 |= 4;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72926f0;
            this.f72926f0 = 0L;
        }
        String str = (String) this.f73432e0;
        String str2 = (String) this.f73431d0;
        String str3 = (String) this.f73430c0;
        long j11 = j10 & 10;
        int i10 = 0;
        if (j11 != 0) {
            boolean z10 = str2 == null;
            if (j11 != 0) {
                j10 |= z10 ? 32L : 16L;
            }
            if (z10) {
                i10 = 8;
            }
        }
        long j12 = 12 & j10;
        if ((9 & j10) != 0) {
            e.a((CustomTextButton) this.f73426Y, str);
        }
        if ((j10 & 10) != 0) {
            e.a(this.f73425X, str2);
            this.f73425X.setVisibility(i10);
        }
        if (j12 != 0) {
            e.a((CustomTextView) this.f73429b0, str3);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72926f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72926f0 = 8L;
        }
        b0();
    }
}
