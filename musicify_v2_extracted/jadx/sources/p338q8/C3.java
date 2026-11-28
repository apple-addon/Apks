package p338q8;

import B2.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import p430v2.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3 extends B3 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f69699a0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (230 != i10) {
            return false;
        }
        o0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f69699a0;
            this.f69699a0 = 0L;
        }
        boolean z10 = this.f69597Z;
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
            this.f69595X.setVisibility(i10);
        }
        if ((j10 & 2) != 0) {
            CustomTextView customTextView = this.f69596Y;
            customTextView.setTextFuture(b.a(customTextView.getResources().getString(R.string.empty_queue_title), f.a(this.f69596Y)));
        }
    }

    @Override // p338q8.B3
    public final void o0(boolean z10) {
        this.f69597Z = z10;
        synchronized (this) {
            this.f69699a0 |= 1;
        }
        notifyPropertyChanged(BR.isHidden);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69699a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69699a0 = 2L;
        }
        b0();
    }
}
