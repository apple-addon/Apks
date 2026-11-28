package p338q8;

import I2.a;
import I2.e;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.H;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6036o0 extends AbstractC6019n0 {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final SparseIntArray f73096n0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f73097m0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73096n0 = sparseIntArray;
        sparseIntArray.put(R.id.texts_container, 6);
        sparseIntArray.put(R.id.divider, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73097m0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (205 == i10) {
            return true;
        }
        if (424 == i10) {
            this.f73016i0 = (String) obj;
            synchronized (this) {
                this.f73097m0 |= 4;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f73014g0 = (Integer) obj;
            synchronized (this) {
                this.f73097m0 |= 8;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (252 == i10) {
            this.f73017j0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73097m0 |= 16;
            }
            notifyPropertyChanged(BR.isSelectAllChecked);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f73013f0 = (Integer) obj;
            synchronized (this) {
                this.f73097m0 |= 32;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (309 == i10) {
            this.f73018k0 = (String) obj;
            synchronized (this) {
                this.f73097m0 |= 64;
            }
            notifyPropertyChanged(BR.numberSongs);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f73015h0 = (String) obj;
            synchronized (this) {
                this.f73097m0 |= 128;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (245 == i10) {
            this.f73019l0 = (Boolean) obj;
            synchronized (this) {
                this.f73097m0 |= 256;
            }
            notifyPropertyChanged(BR.isPlaylist);
            b0();
            return true;
        }
        if (191 != i10) {
            return false;
        }
        H<String[]> h3 = (H) obj;
        m0(0, h3);
        this.f73012e0 = h3;
        synchronized (this) {
            this.f73097m0 |= 1;
        }
        notifyPropertyChanged(BR.imageUrls);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        String[] value;
        boolean z10;
        boolean z11;
        int iP;
        boolean z12;
        String str;
        synchronized (this) {
            j10 = this.f73097m0;
            this.f73097m0 = 0L;
        }
        String str2 = this.f73016i0;
        Integer num = this.f73014g0;
        boolean z13 = this.f73017j0;
        Integer num2 = this.f73013f0;
        String str3 = this.f73018k0;
        String str4 = this.f73015h0;
        Boolean bool = this.f73019l0;
        H<String[]> h3 = this.f73012e0;
        long j11 = j10 & 516;
        if (j11 != 0) {
            boolean z14 = str2 == null;
            if (j11 != 0) {
                j10 |= z14 ? 32768L : 16384L;
            }
            i10 = z14 ? 2 : 1;
        } else {
            i10 = 0;
        }
        long j12 = j10 & 521;
        String str5 = null;
        if (j12 != 0) {
            value = h3 != null ? h3.getValue() : null;
            int length = value != null ? value.length : 0;
            z11 = length > 1;
            z10 = length == 1;
            if (j12 != 0) {
                j10 |= z11 ? 2048L : 1024L;
            }
            if ((j10 & 521) != 0) {
                j10 = z10 ? j10 | 131072 : j10 | 65536;
            }
        } else {
            value = null;
            z10 = false;
            z11 = false;
        }
        int iE0 = (j10 & 544) != 0 ? ViewDataBinding.e0(num2) : 0;
        long j13 = j10 & 768;
        if (j13 != 0) {
            boolean zF0 = ViewDataBinding.f0(bool);
            if (j13 != 0) {
                j10 |= zF0 ? 8192L : 4096L;
            }
            iP = ViewDataBinding.p(this.f73005X, zF0 ? R.color.secondary_label_color : R.color.color_primary);
        } else {
            iP = 0;
        }
        long j14 = j10 & 521;
        String[] strArr = (j14 == 0 || !z11) ? null : value;
        String str6 = ((j10 & 131072) == 0 || value == null) ? null : (String) ViewDataBinding.r(value);
        if (j14 != 0 && z10) {
            str5 = str6;
        }
        if ((516 & j10) != 0) {
            if (ViewDataBinding.f30553L >= 16) {
                this.f73005X.setImportantForAccessibility(i10);
            }
            e.a(this.f73005X, str2);
        }
        if ((j10 & 768) != 0) {
            this.f73005X.setTextColor(iP);
        }
        if ((j10 & 544) != 0) {
            this.f73006Y.setBackgroundColor(iE0);
        }
        if (j14 != 0) {
            z12 = z13;
            str = str4;
            G0.m((InterfaceC6171w0) this.f30570k, this.f73006Y, str5, null, null, EnumC3607i0.SQUARE, strArr, num, null, 0.0f, null);
        } else {
            z12 = z13;
            str = str4;
        }
        if ((640 & j10) != 0) {
            e.a(this.f73007Z, str);
        }
        if ((528 & j10) != 0) {
            a.a(this.f73010c0, z12);
        }
        if ((j10 & 576) != 0) {
            e.a(this.f73011d0, str3);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73097m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73097m0 = 512L;
        }
        b0();
    }
}
