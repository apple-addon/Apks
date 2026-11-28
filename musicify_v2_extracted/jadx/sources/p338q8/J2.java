package p338q8;

import I2.e;
import android.text.TextUtils;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J2 extends I2 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f70214c0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (98 == i10) {
            this.f70144b0 = (List) obj;
            synchronized (this) {
                this.f70214c0 |= 1;
            }
            notifyPropertyChanged(98);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f70141Y = (String) obj;
        synchronized (this) {
            this.f70214c0 |= 2;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String string;
        synchronized (this) {
            j10 = this.f70214c0;
            this.f70214c0 = 0L;
        }
        List list = (List) this.f70144b0;
        String str = (String) this.f70141Y;
        long j11 = j10 & 6;
        int i10 = 0;
        if (j11 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            string = ((CustomTextView) this.f70140X).getResources().getString(R.string.ax_section_title_heading, str);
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
            T1.s((LinearLayout) this.f70143a0, list);
        }
        if ((j10 & 6) != 0) {
            if (ViewDataBinding.f30553L >= 4) {
                ((CustomTextView) this.f70140X).setContentDescription(string);
            }
            e.a((CustomTextView) this.f70140X, str);
            ((CustomTextView) this.f70140X).setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70214c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70214c0 = 4L;
        }
        b0();
    }
}
