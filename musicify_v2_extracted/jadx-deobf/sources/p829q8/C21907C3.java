package p829q8;

import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p024B2.C0226f;
import p907v2.C23636b;

/* JADX INFO: renamed from: q8.C3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21907C3 extends AbstractC21890B3 {

    /* JADX INFO: renamed from: a0 */
    public long f71407a0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (230 != i10) {
            return false;
        }
        mo28576o0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71407a0;
            this.f71407a0 = 0L;
        }
        boolean z10 = this.f71305Z;
        long j11 = j10 & 3;
        int i10 = 0;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= z10 ? 8L : 4L;
            }
            if (z10) {
                i10 = 4;
            }
        }
        if ((j10 & 3) != 0) {
            this.f71303X.setVisibility(i10);
        }
        if ((j10 & 2) != 0) {
            CustomTextView customTextView = this.f71304Y;
            customTextView.setTextFuture(C23636b.m29979a(customTextView.getResources().getString(R.string.empty_queue_title), C0226f.m469a(this.f71304Y)));
        }
    }

    @Override // p829q8.AbstractC21890B3
    /* JADX INFO: renamed from: o0 */
    public final void mo28576o0(boolean z10) {
        this.f71305Z = z10;
        synchronized (this) {
            this.f71407a0 |= 1;
        }
        notifyPropertyChanged(C13449BR.isHidden);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71407a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71407a0 = 2L;
        }
        m11684b0();
    }
}
