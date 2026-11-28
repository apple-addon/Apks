package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2173a;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22560o0 extends AbstractC22543n0 {

    /* JADX INFO: renamed from: n0 */
    public static final SparseIntArray f74804n0;

    /* JADX INFO: renamed from: m0 */
    public long f74805m0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74804n0 = sparseIntArray;
        sparseIntArray.put(R.id.texts_container, 6);
        sparseIntArray.put(R.id.divider, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f74805m0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (205 == i10) {
            return true;
        }
        if (424 == i10) {
            this.f74724i0 = (String) obj;
            synchronized (this) {
                this.f74805m0 |= 4;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f74722g0 = (Integer) obj;
            synchronized (this) {
                this.f74805m0 |= 8;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (252 == i10) {
            this.f74725j0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74805m0 |= 16;
            }
            notifyPropertyChanged(C13449BR.isSelectAllChecked);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f74721f0 = (Integer) obj;
            synchronized (this) {
                this.f74805m0 |= 32;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (309 == i10) {
            this.f74726k0 = (String) obj;
            synchronized (this) {
                this.f74805m0 |= 64;
            }
            notifyPropertyChanged(C13449BR.numberSongs);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f74723h0 = (String) obj;
            synchronized (this) {
                this.f74805m0 |= 128;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (245 == i10) {
            this.f74727l0 = (Boolean) obj;
            synchronized (this) {
                this.f74805m0 |= 256;
            }
            notifyPropertyChanged(C13449BR.isPlaylist);
            m11684b0();
            return true;
        }
        if (191 != i10) {
            return false;
        }
        AbstractC9138H<String[]> abstractC9138H = (AbstractC9138H) obj;
        m11693m0(0, abstractC9138H);
        this.f74720e0 = abstractC9138H;
        synchronized (this) {
            this.f74805m0 |= 1;
        }
        notifyPropertyChanged(C13449BR.imageUrls);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        String[] value;
        boolean z10;
        boolean z11;
        int iM11677p;
        boolean z12;
        String str;
        synchronized (this) {
            j10 = this.f74805m0;
            this.f74805m0 = 0L;
        }
        String str2 = this.f74724i0;
        Integer num = this.f74722g0;
        boolean z13 = this.f74725j0;
        Integer num2 = this.f74721f0;
        String str3 = this.f74726k0;
        String str4 = this.f74723h0;
        Boolean bool = this.f74727l0;
        AbstractC9138H<String[]> abstractC9138H = this.f74720e0;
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
            value = abstractC9138H != null ? abstractC9138H.getValue() : null;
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
        int iM11674e0 = (j10 & 544) != 0 ? ViewDataBinding.m11674e0(num2) : 0;
        long j13 = j10 & 768;
        if (j13 != 0) {
            boolean zM11675f0 = ViewDataBinding.m11675f0(bool);
            if (j13 != 0) {
                j10 |= zM11675f0 ? 8192L : 4096L;
            }
            iM11677p = ViewDataBinding.m11677p(this.f74713X, zM11675f0 ? R.color.secondary_label_color : R.color.color_primary);
        } else {
            iM11677p = 0;
        }
        long j14 = j10 & 521;
        String[] strArr = (j14 == 0 || !z11) ? null : value;
        String str6 = ((j10 & 131072) == 0 || value == null) ? null : (String) ViewDataBinding.m11678r(value);
        if (j14 != 0 && z10) {
            str5 = str6;
        }
        if ((516 & j10) != 0) {
            if (ViewDataBinding.f31006L >= 16) {
                this.f74713X.setImportantForAccessibility(i10);
            }
            C2177e.m3548a(this.f74713X, str2);
        }
        if ((j10 & 768) != 0) {
            this.f74713X.setTextColor(iM11677p);
        }
        if ((j10 & 544) != 0) {
            this.f74714Y.setBackgroundColor(iM11674e0);
        }
        if (j14 != 0) {
            z12 = z13;
            str = str4;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74714Y, str5, null, null, EnumC12444i0.SQUARE, strArr, num, null, 0.0f, null);
        } else {
            z12 = z13;
            str = str4;
        }
        if ((640 & j10) != 0) {
            C2177e.m3548a(this.f74715Z, str);
        }
        if ((528 & j10) != 0) {
            C2173a.m3547a(this.f74718c0, z12);
        }
        if ((j10 & 576) != 0) {
            C2177e.m3548a(this.f74719d0, str3);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74805m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74805m0 = 512L;
        }
        m11684b0();
    }
}
