package p829q8;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.wb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22707wb extends AbstractC22690vb {

    /* JADX INFO: renamed from: g0 */
    public static final ViewDataBinding.C8869f f75500g0;

    /* JADX INFO: renamed from: f0 */
    public long f75501f0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(2);
        f75500g0 = c8869f;
        c8869f.m11700a(0, new String[]{"epoxy_layout_collection_page_footer"}, new int[]{1}, new int[]{R.layout.epoxy_layout_collection_page_footer});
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
            this.f75501f0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (211 == i10) {
            this.f75416a0 = (Boolean) obj;
            synchronized (this) {
                this.f75501f0 |= 2;
            }
            notifyPropertyChanged(C13449BR.isDarkArtwork);
            m11684b0();
            return true;
        }
        if (358 == i10) {
            this.f75419d0 = (String) obj;
            synchronized (this) {
                this.f75501f0 |= 4;
            }
            notifyPropertyChanged(C13449BR.releaseDate);
            m11684b0();
            return true;
        }
        if (96 == i10) {
            this.f75420e0 = (String) obj;
            synchronized (this) {
                this.f75501f0 |= 8;
            }
            notifyPropertyChanged(96);
            m11684b0();
            return true;
        }
        if (216 == i10) {
            this.f75415Z = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75501f0 |= 16;
            }
            notifyPropertyChanged(C13449BR.isDigitalMaster);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f75417b0 = (Integer) obj;
            synchronized (this) {
                this.f75501f0 |= 32;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (119 != i10) {
            return false;
        }
        this.f75418c0 = (String) obj;
        synchronized (this) {
            this.f75501f0 |= 64;
        }
        notifyPropertyChanged(C13449BR.duration);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f75501f0;
            this.f75501f0 = 0L;
        }
        Boolean bool = this.f75416a0;
        String str = this.f75419d0;
        String str2 = this.f75420e0;
        boolean z10 = this.f75415Z;
        Integer num = this.f75417b0;
        String str3 = this.f75418c0;
        long j11 = 130 & j10;
        long j12 = 132 & j10;
        long j13 = 136 & j10;
        long j14 = 144 & j10;
        long j15 = 160 & j10;
        long j16 = j10 & 192;
        if (j14 != 0) {
            this.f75413X.mo28642r0(z10);
        }
        if (j11 != 0) {
            this.f75413X.mo28641q0(bool);
        }
        if (j15 != 0) {
            this.f75413X.mo28639o0(num);
        }
        if (j16 != 0) {
            this.f75413X.mo28640p0(str3);
        }
        if (j12 != 0) {
            this.f75413X.mo28643s0(str);
        }
        if (j13 != 0) {
            this.f75413X.setCopyright(str2);
        }
        this.f75413X.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75501f0 != 0) {
                    return true;
                }
                return this.f75413X.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75501f0 = 128L;
        }
        this.f75413X.mo11697x();
        m11684b0();
    }
}
