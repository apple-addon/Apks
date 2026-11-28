package p338q8;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.wb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6182wb extends AbstractC6165vb {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final ViewDataBinding.f f73792g0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f73793f0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(2);
        f73792g0 = fVar;
        fVar.a(0, new String[]{"epoxy_layout_collection_page_footer"}, new int[]{1}, new int[]{R.layout.epoxy_layout_collection_page_footer});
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
            this.f73793f0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (211 == i10) {
            this.f73708a0 = (Boolean) obj;
            synchronized (this) {
                this.f73793f0 |= 2;
            }
            notifyPropertyChanged(BR.isDarkArtwork);
            b0();
            return true;
        }
        if (358 == i10) {
            this.f73711d0 = (String) obj;
            synchronized (this) {
                this.f73793f0 |= 4;
            }
            notifyPropertyChanged(BR.releaseDate);
            b0();
            return true;
        }
        if (96 == i10) {
            this.f73712e0 = (String) obj;
            synchronized (this) {
                this.f73793f0 |= 8;
            }
            notifyPropertyChanged(96);
            b0();
            return true;
        }
        if (216 == i10) {
            this.f73707Z = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73793f0 |= 16;
            }
            notifyPropertyChanged(BR.isDigitalMaster);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f73709b0 = (Integer) obj;
            synchronized (this) {
                this.f73793f0 |= 32;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (119 != i10) {
            return false;
        }
        this.f73710c0 = (String) obj;
        synchronized (this) {
            this.f73793f0 |= 64;
        }
        notifyPropertyChanged(BR.duration);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73793f0;
            this.f73793f0 = 0L;
        }
        Boolean bool = this.f73708a0;
        String str = this.f73711d0;
        String str2 = this.f73712e0;
        boolean z10 = this.f73707Z;
        Integer num = this.f73709b0;
        String str3 = this.f73710c0;
        long j11 = 130 & j10;
        long j12 = 132 & j10;
        long j13 = 136 & j10;
        long j14 = 144 & j10;
        long j15 = 160 & j10;
        long j16 = j10 & 192;
        if (j14 != 0) {
            this.f73705X.r0(z10);
        }
        if (j11 != 0) {
            this.f73705X.q0(bool);
        }
        if (j15 != 0) {
            this.f73705X.o0(num);
        }
        if (j16 != 0) {
            this.f73705X.p0(str3);
        }
        if (j12 != 0) {
            this.f73705X.s0(str);
        }
        if (j13 != 0) {
            this.f73705X.setCopyright(str2);
        }
        this.f73705X.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73793f0 != 0) {
                    return true;
                }
                return this.f73705X.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73793f0 = 128L;
        }
        this.f73705X.x();
        b0();
    }
}
