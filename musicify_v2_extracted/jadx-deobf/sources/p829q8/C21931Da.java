package p829q8;

import android.text.TextUtils;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Da */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21931Da extends AbstractC21914Ca {

    /* JADX INFO: renamed from: Z */
    public long f71484Z;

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
            this.f71484Z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (213 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        mo28584o0((AbstractC9138H) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71484Z;
            this.f71484Z = 0L;
        }
        AbstractC9138H<String> abstractC9138H = this.f71428Y;
        long j11 = j10 & 5;
        int i10 = 0;
        String value = null;
        if (j11 != 0) {
            value = abstractC9138H != null ? abstractC9138H.getValue() : null;
            boolean zIsEmpty = TextUtils.isEmpty(value);
            if (j11 != 0) {
                j10 |= zIsEmpty ? 16L : 8L;
            }
            if (zIsEmpty) {
                i10 = 8;
            }
        }
        if ((j10 & 5) != 0) {
            C2177e.m3548a(this.f71427X, value);
            this.f71427X.setVisibility(i10);
        }
    }

    @Override // p829q8.AbstractC21914Ca
    /* JADX INFO: renamed from: o0 */
    public final void mo28584o0(AbstractC9138H<String> abstractC9138H) {
        m11693m0(0, abstractC9138H);
        this.f71428Y = abstractC9138H;
        synchronized (this) {
            this.f71484Z |= 1;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71484Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71484Z = 4L;
        }
        m11684b0();
    }
}
