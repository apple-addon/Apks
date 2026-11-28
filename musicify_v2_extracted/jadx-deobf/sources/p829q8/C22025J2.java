package p829q8;

import android.text.TextUtils;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.J2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22025J2 extends AbstractC22008I2 {

    /* JADX INFO: renamed from: c0 */
    public long f71922c0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (98 == i10) {
            this.f71852b0 = (List) obj;
            synchronized (this) {
                this.f71922c0 |= 1;
            }
            notifyPropertyChanged(98);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f71849Y = (String) obj;
        synchronized (this) {
            this.f71922c0 |= 2;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String string;
        synchronized (this) {
            j10 = this.f71922c0;
            this.f71922c0 = 0L;
        }
        List list = (List) this.f71852b0;
        String str = (String) this.f71849Y;
        long j11 = j10 & 6;
        int i10 = 0;
        if (j11 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            string = ((CustomTextView) this.f71848X).getResources().getString(R.string.ax_section_title_heading, str);
            if (j11 != 0) {
                j10 |= zIsEmpty ? 16L : 8L;
            }
            if (zIsEmpty) {
                i10 = 8;
            }
        } else {
            string = null;
        }
        if ((5 & j10) != 0) {
            C22193T1.m28781s((LinearLayout) this.f71851a0, list);
        }
        if ((j10 & 6) != 0) {
            if (ViewDataBinding.f31006L >= 4) {
                ((CustomTextView) this.f71848X).setContentDescription(string);
            }
            C2177e.m3548a((CustomTextView) this.f71848X, str);
            ((CustomTextView) this.f71848X).setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71922c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71922c0 = 4L;
        }
        m11684b0();
    }
}
