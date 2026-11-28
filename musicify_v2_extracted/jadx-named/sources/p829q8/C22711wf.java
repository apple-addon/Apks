package p829q8;

import android.widget.LinearLayout;
import com.apple.android.music.R;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.TextBlockDItem;
import java.text.DateFormat;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.wf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22711wf extends AbstractC22455i0 {

    /* JADX INFO: renamed from: a0 */
    public long f75518a0;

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
            this.f75518a0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        TextBlockDItem textBlockDItem = (TextBlockDItem) obj;
        m11695n0(0, textBlockDItem);
        this.f74284Z = textBlockDItem;
        synchronized (this) {
            this.f75518a0 |= 1;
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
        String subTitle;
        synchronized (this) {
            j10 = this.f75518a0;
            this.f75518a0 = 0L;
        }
        TextBlockDItem textBlockDItem = (TextBlockDItem) this.f74284Z;
        long j11 = j10 & 3;
        if (j11 == 0 || textBlockDItem == null) {
            title = null;
            subTitle = null;
        } else {
            title = textBlockDItem.getTitle();
            subTitle = textBlockDItem.getSubTitle();
        }
        if (j11 != 0) {
            C2177e.m3548a((AutosizeTextView) this.f74282X, title);
            AutosizeTextView autosizeTextView = (AutosizeTextView) this.f74282X;
            DateFormat dateFormat = C21972G0.f71679a;
            if (textBlockDItem != null && textBlockDItem.isAccessibilityItem()) {
                int dimensionPixelSize = autosizeTextView.getResources().getDimensionPixelSize(R.dimen.badge_sides);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(0, 15, 0, 0);
                autosizeTextView.setLayoutParams(layoutParams);
                autosizeTextView.setBackgroundResource(R.drawable.badge_background_rectangle);
                autosizeTextView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
                autosizeTextView.setMaxTextSize(autosizeTextView.getResources().getDimensionPixelSize(R.dimen.accessibility_badge));
            }
            C2177e.m3548a((CustomTextView) this.f74283Y, subTitle);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75518a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75518a0 = 2L;
        }
        m11684b0();
    }
}
