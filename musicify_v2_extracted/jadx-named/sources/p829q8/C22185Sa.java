package p829q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Sa */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22185Sa extends AbstractC22168Ra {

    /* JADX INFO: renamed from: d0 */
    public long f72819d0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (221 == i10) {
            mo28733q0((Boolean) obj);
            return true;
        }
        if (170 == i10) {
            mo28732p0(((Boolean) obj).booleanValue());
            return true;
        }
        if (134 == i10) {
            mo28731o0((View.OnClickListener) obj);
            return true;
        }
        if (430 != i10) {
            return false;
        }
        setText((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f72819d0;
            this.f72819d0 = 0L;
        }
        Boolean bool = this.f72729b0;
        boolean z10 = this.f72728a0;
        View.OnClickListener onClickListener = this.f72730c0;
        String str = this.f72727Z;
        long j11 = 17 & j10;
        boolean zM11675f0 = j11 != 0 ? ViewDataBinding.m11675f0(bool) : false;
        long j12 = 18 & j10;
        boolean z11 = j12 != 0 ? !z10 : false;
        long j13 = 20 & j10;
        if ((j10 & 24) != 0) {
            C2177e.m3548a(this.f72725X, str);
        }
        if (j12 != 0) {
            this.f72725X.setEllipsizeEnabled(z11);
        }
        if (j11 != 0) {
            this.f72725X.setExpanded(zM11675f0);
        }
        if (j13 != 0) {
            this.f72725X.setExternalListener(onClickListener);
        }
    }

    @Override // p829q8.AbstractC22168Ra
    /* JADX INFO: renamed from: o0 */
    public final void mo28731o0(View.OnClickListener onClickListener) {
        this.f72730c0 = onClickListener;
        synchronized (this) {
            this.f72819d0 |= 4;
        }
        notifyPropertyChanged(134);
        m11684b0();
    }

    @Override // p829q8.AbstractC22168Ra
    /* JADX INFO: renamed from: p0 */
    public final void mo28732p0(boolean z10) {
        this.f72728a0 = z10;
        synchronized (this) {
            this.f72819d0 |= 2;
        }
        notifyPropertyChanged(C13449BR.hideEllipse);
        m11684b0();
    }

    @Override // p829q8.AbstractC22168Ra
    /* JADX INFO: renamed from: q0 */
    public final void mo28733q0(Boolean bool) {
        this.f72729b0 = bool;
        synchronized (this) {
            this.f72819d0 |= 1;
        }
        notifyPropertyChanged(C13449BR.isExpanded);
        m11684b0();
    }

    @Override // p829q8.AbstractC22168Ra
    public final void setText(String str) {
        this.f72727Z = str;
        synchronized (this) {
            this.f72819d0 |= 8;
        }
        notifyPropertyChanged(C13449BR.text);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72819d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72819d0 = 16L;
        }
        m11684b0();
    }
}
