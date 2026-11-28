package p338q8;

import I2.e;
import android.text.SpannableStringBuilder;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.Credits;

/* JADX INFO: renamed from: q8.xf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6203xf extends I2 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73890c0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73890c0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f70144b0 = (R0) obj;
            return true;
        }
        if (92 != i10) {
            return false;
        }
        Credits credits = (Credits) obj;
        n0(0, credits);
        this.f70141Y = credits;
        synchronized (this) {
            this.f73890c0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String title;
        SpannableStringBuilder leftCrew;
        SpannableStringBuilder rightCrew;
        synchronized (this) {
            j10 = this.f73890c0;
            this.f73890c0 = 0L;
        }
        Credits credits = (Credits) this.f70141Y;
        long j11 = j10 & 5;
        if (j11 == 0 || credits == null) {
            title = null;
            leftCrew = null;
            rightCrew = null;
        } else {
            title = credits.getTitle();
            leftCrew = credits.getLeftCrew();
            rightCrew = credits.getRightCrew();
        }
        if (j11 != 0) {
            e.a((CustomTextView) this.f70140X, title);
            e.a((CustomTextView) this.f70142Z, leftCrew);
            e.a((CustomTextView) this.f70143a0, rightCrew);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73890c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73890c0 = 4L;
        }
        b0();
    }
}
