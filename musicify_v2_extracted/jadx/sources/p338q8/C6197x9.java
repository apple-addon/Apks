package p338q8;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.x9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6197x9 extends AbstractC6180w9 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73850c0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (249 == i10) {
            p0(((Boolean) obj).booleanValue());
            return true;
        }
        if (238 != i10) {
            return false;
        }
        o0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.view.View, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, android.widget.LinearLayout] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73850c0;
            this.f73850c0 = 0L;
        }
        boolean z10 = this.f73780b0;
        boolean z11 = this.f73779a0;
        long j11 = j10 & 5;
        ?? r10 = z10;
        if (j11 == 0) {
            r10 = 0;
        } else if (j11 != 0) {
            j10 |= z10 ? 16L : 8L;
            r10 = z10;
        }
        long j12 = j10 & 6;
        ?? r11 = z11;
        if (j12 == 0) {
            r11 = 0;
        } else if (j12 != 0) {
            j10 |= z11 ? 64L : 32L;
            r11 = z11;
        }
        if ((j10 & 6) != 0 && ViewDataBinding.f30553L >= 17) {
            this.f73777Y.setLayoutDirection(r11);
        }
        if ((j10 & 5) == 0 || ViewDataBinding.f30553L < 17) {
            return;
        }
        this.f73778Z.setLayoutDirection(r10);
    }

    @Override // p338q8.AbstractC6180w9
    public final void o0(boolean z10) {
        this.f73779a0 = z10;
        synchronized (this) {
            this.f73850c0 |= 2;
        }
        notifyPropertyChanged(BR.isLyricRtl);
        b0();
    }

    @Override // p338q8.AbstractC6180w9
    public final void p0(boolean z10) {
        this.f73780b0 = z10;
        synchronized (this) {
            this.f73850c0 |= 1;
        }
        notifyPropertyChanged(BR.isPronunciationRtl);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73850c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73850c0 = 4L;
        }
        b0();
    }
}
