package p829q8;

import android.text.SpannableStringBuilder;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.Credits;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.xf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22728xf extends AbstractC22008I2 {

    /* JADX INFO: renamed from: c0 */
    public long f75598c0;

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
            this.f75598c0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f71852b0 = (InterfaceC11571R0) obj;
            return true;
        }
        if (92 != i10) {
            return false;
        }
        Credits credits = (Credits) obj;
        m11695n0(0, credits);
        this.f71849Y = credits;
        synchronized (this) {
            this.f75598c0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String title;
        SpannableStringBuilder leftCrew;
        SpannableStringBuilder rightCrew;
        synchronized (this) {
            j10 = this.f75598c0;
            this.f75598c0 = 0L;
        }
        Credits credits = (Credits) this.f71849Y;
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
            C2177e.m3548a((CustomTextView) this.f71848X, title);
            C2177e.m3548a((CustomTextView) this.f71850Z, leftCrew);
            C2177e.m3548a((CustomTextView) this.f71851a0, rightCrew);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75598c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75598c0 = 4L;
        }
        m11684b0();
    }
}
