package p829q8;

import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.r3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22614r3 extends AbstractC22559o {

    /* JADX INFO: renamed from: b0 */
    public long f75061b0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (253 == i10) {
            m29033p0((Boolean) obj);
            return true;
        }
        if (126 != i10) {
            return false;
        }
        m29032o0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f75061b0;
            this.f75061b0 = 0L;
        }
        Boolean bool = (Boolean) this.f74803a0;
        String str = (String) this.f74802Z;
        long j11 = j10 & 5;
        int i10 = 0;
        if (j11 != 0) {
            boolean z10 = ViewDataBinding.m11675f0(bool);
            if (j11 != 0) {
                j10 |= z10 ? 16L : 8L;
            }
            if (!z10) {
                i10 = 8;
            }
        }
        if ((6 & j10) != 0) {
            C2177e.m3548a((CustomTextView) this.f74800X, str);
        }
        if ((j10 & 5) != 0) {
            ((ImageView) this.f74801Y).setVisibility(i10);
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m29032o0(String str) {
        this.f74802Z = str;
        synchronized (this) {
            this.f75061b0 |= 2;
        }
        notifyPropertyChanged(126);
        m11684b0();
    }

    /* JADX INFO: renamed from: p0 */
    public final void m29033p0(Boolean bool) {
        this.f74803a0 = bool;
        synchronized (this) {
            this.f75061b0 |= 1;
        }
        notifyPropertyChanged(C13449BR.isSelected);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75061b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75061b0 = 4L;
        }
        m11684b0();
    }
}
