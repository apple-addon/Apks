package p338q8;

import I2.e;
import android.widget.LinearLayout;
import com.apple.android.music.R;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.TextBlockDItem;
import java.text.DateFormat;

/* JADX INFO: renamed from: q8.wf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6186wf extends AbstractC5935i0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73810a0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73810a0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        TextBlockDItem textBlockDItem = (TextBlockDItem) obj;
        n0(0, textBlockDItem);
        this.f72576Z = textBlockDItem;
        synchronized (this) {
            this.f73810a0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String title;
        String subTitle;
        synchronized (this) {
            j10 = this.f73810a0;
            this.f73810a0 = 0L;
        }
        TextBlockDItem textBlockDItem = (TextBlockDItem) this.f72576Z;
        long j11 = j10 & 3;
        if (j11 == 0 || textBlockDItem == null) {
            title = null;
            subTitle = null;
        } else {
            title = textBlockDItem.getTitle();
            subTitle = textBlockDItem.getSubTitle();
        }
        if (j11 != 0) {
            e.a((AutosizeTextView) this.f72574X, title);
            AutosizeTextView autosizeTextView = (AutosizeTextView) this.f72574X;
            DateFormat dateFormat = G0.f69971a;
            if (textBlockDItem != null && textBlockDItem.isAccessibilityItem()) {
                int dimensionPixelSize = autosizeTextView.getResources().getDimensionPixelSize(R.dimen.badge_sides);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(0, 15, 0, 0);
                autosizeTextView.setLayoutParams(layoutParams);
                autosizeTextView.setBackgroundResource(R.drawable.badge_background_rectangle);
                autosizeTextView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
                autosizeTextView.setMaxTextSize(autosizeTextView.getResources().getDimensionPixelSize(R.dimen.accessibility_badge));
            }
            e.a((CustomTextView) this.f72575Y, subTitle);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73810a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73810a0 = 2L;
        }
        b0();
    }
}
