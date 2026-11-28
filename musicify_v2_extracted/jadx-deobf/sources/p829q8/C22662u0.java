package p829q8;

import android.text.SpannableStringBuilder;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22662u0 extends AbstractC22645t0 {

    /* JADX INFO: renamed from: b0 */
    public long f75300b0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (441 == i10) {
            mo29045q0((SpannableStringBuilder) obj);
            return true;
        }
        if (211 == i10) {
            mo29044p0((Boolean) obj);
            return true;
        }
        if (26 != i10) {
            return false;
        }
        mo29043o0((Integer) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f75300b0;
            this.f75300b0 = 0L;
        }
        SpannableStringBuilder spannableStringBuilder = this.f75206Y;
        Boolean bool = this.f75207Z;
        Integer num = this.f75208a0;
        long j11 = 9 & j10;
        long j12 = j10 & 14;
        if (j11 != 0) {
            C2177e.m3548a(this.f75205X, spannableStringBuilder);
        }
        if (j12 != 0) {
            C22193T1.m28773k(this.f75205X, bool, num);
            C22193T1.m28770h(this.f75205X, bool, num);
        }
    }

    @Override // p829q8.AbstractC22645t0
    /* JADX INFO: renamed from: o0 */
    public final void mo29043o0(Integer num) {
        this.f75208a0 = num;
        synchronized (this) {
            this.f75300b0 |= 4;
        }
        notifyPropertyChanged(26);
        m11684b0();
    }

    @Override // p829q8.AbstractC22645t0
    /* JADX INFO: renamed from: p0 */
    public final void mo29044p0(Boolean bool) {
        this.f75207Z = bool;
        synchronized (this) {
            this.f75300b0 |= 2;
        }
        notifyPropertyChanged(C13449BR.isDarkArtwork);
        m11684b0();
    }

    @Override // p829q8.AbstractC22645t0
    /* JADX INFO: renamed from: q0 */
    public final void mo29045q0(SpannableStringBuilder spannableStringBuilder) {
        this.f75206Y = spannableStringBuilder;
        synchronized (this) {
            this.f75300b0 |= 1;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75300b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75300b0 = 8L;
        }
        m11684b0();
    }
}
