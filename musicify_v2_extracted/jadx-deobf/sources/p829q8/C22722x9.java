package p829q8;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.x9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22722x9 extends AbstractC22705w9 {

    /* JADX INFO: renamed from: c0 */
    public long f75558c0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (249 == i10) {
            mo29076p0(((Boolean) obj).booleanValue());
            return true;
        }
        if (238 != i10) {
            return false;
        }
        mo29075o0(((Boolean) obj).booleanValue());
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
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f75558c0;
            this.f75558c0 = 0L;
        }
        boolean z10 = this.f75488b0;
        boolean z11 = this.f75487a0;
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
        if ((j10 & 6) != 0 && ViewDataBinding.f31006L >= 17) {
            this.f75485Y.setLayoutDirection(r11);
        }
        if ((j10 & 5) == 0 || ViewDataBinding.f31006L < 17) {
            return;
        }
        this.f75486Z.setLayoutDirection(r10);
    }

    @Override // p829q8.AbstractC22705w9
    /* JADX INFO: renamed from: o0 */
    public final void mo29075o0(boolean z10) {
        this.f75487a0 = z10;
        synchronized (this) {
            this.f75558c0 |= 2;
        }
        notifyPropertyChanged(C13449BR.isLyricRtl);
        m11684b0();
    }

    @Override // p829q8.AbstractC22705w9
    /* JADX INFO: renamed from: p0 */
    public final void mo29076p0(boolean z10) {
        this.f75488b0 = z10;
        synchronized (this) {
            this.f75558c0 |= 1;
        }
        notifyPropertyChanged(C13449BR.isPronunciationRtl);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75558c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75558c0 = 4L;
        }
        m11684b0();
    }
}
