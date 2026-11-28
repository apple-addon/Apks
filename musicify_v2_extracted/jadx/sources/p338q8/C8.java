package p338q8;

import I2.e;
import U8.b;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.model.BaseCollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8 extends AbstractC6213y8 implements b.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f69715f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f69716g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f69717h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C8(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, null);
        super(fVar, view, (FrameLayout) objArrC[3], (ImageView) objArrC[1], (AutosizeTextView) objArrC[4], (ProgressBar) objArrC[5], (AutosizeTextView) objArrC[2]);
        this.f69717h0 = -1L;
        ((FrameLayout) this.f73939Z).setTag(null);
        ((ImageView) this.f73940a0).setTag(null);
        ((AutosizeTextView) this.f73941b0).setTag(null);
        ((ProgressBar) this.f73942c0).setTag(null);
        ((ConstraintLayout) objArrC[0]).setTag(null);
        ((AutosizeTextView) this.f73943d0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f69715f0 = new b(this, 2);
        this.f69716g0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f69717h0 |= 1;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f73937X;
            int i11 = this.f73938Y;
            BaseCollectionItemView baseCollectionItemView = (BaseCollectionItemView) this.f73944e0;
            if (r10 != null) {
                r10.n(i11, view, baseCollectionItemView);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        R0 r11 = this.f73937X;
        BaseCollectionItemView baseCollectionItemView2 = (BaseCollectionItemView) this.f73944e0;
        if (r11 != null) {
            r11.t(view, baseCollectionItemView2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f73938Y = ((Integer) obj).intValue();
            synchronized (this) {
                this.f69717h0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            BaseCollectionItemView baseCollectionItemView = (BaseCollectionItemView) obj;
            n0(0, baseCollectionItemView);
            this.f73944e0 = baseCollectionItemView;
            synchronized (this) {
                this.f69717h0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f73937X = (R0) obj;
        synchronized (this) {
            this.f69717h0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        String title;
        String description;
        int iRound;
        int i10;
        int i11;
        boolean zIsDownloaded;
        boolean z10;
        boolean zIsAvailable;
        float progress;
        synchronized (this) {
            j10 = this.f69717h0;
            this.f69717h0 = 0L;
        }
        BaseCollectionItemView baseCollectionItemView = (BaseCollectionItemView) this.f73944e0;
        long j12 = j10 & 9;
        int i12 = 0;
        if (j12 != 0) {
            if (baseCollectionItemView != null) {
                zIsDownloaded = baseCollectionItemView.isDownloaded();
                title = baseCollectionItemView.getTitle();
                description = baseCollectionItemView.getDescription();
                zIsAvailable = baseCollectionItemView.isAvailable();
                progress = baseCollectionItemView.getProgress();
            } else {
                title = null;
                description = null;
                zIsDownloaded = false;
                zIsAvailable = false;
                progress = 0.0f;
            }
            if (j12 != 0) {
                j10 |= zIsDownloaded ? 2080L : 1040L;
            }
            if ((j10 & 9) != 0) {
                j10 |= zIsAvailable ? 128L : 64L;
            }
            i11 = zIsDownloaded ? 0 : 8;
            int i13 = zIsAvailable ? 0 : 8;
            z10 = progress <= 0.0f;
            iRound = Math.round(progress);
            i10 = i13;
            j11 = 0;
        } else {
            j11 = 0;
            title = null;
            description = null;
            iRound = 0;
            i10 = 0;
            i11 = 0;
            zIsDownloaded = false;
            z10 = false;
            zIsAvailable = false;
        }
        long j13 = j10 & 9;
        if (j13 != j11) {
            boolean z11 = zIsDownloaded ? true : zIsAvailable;
            if (j13 != j11) {
                j10 |= z11 ? 512L : 256L;
            }
            i12 = z11 ? 0 : 8;
        }
        if ((j10 & 9) != j11) {
            ((FrameLayout) this.f73939Z).setVisibility(i12);
            e.a((AutosizeTextView) this.f73941b0, description);
            ((AutosizeTextView) this.f73941b0).setVisibility(i10);
            ((ProgressBar) this.f73942c0).setIndeterminate(z10);
            ((ProgressBar) this.f73942c0).setProgress(iRound);
            ((ProgressBar) this.f73942c0).setVisibility(i11);
            e.a((AutosizeTextView) this.f73943d0, title);
        }
        if ((j10 & 8) != j11) {
            ((ImageView) this.f73940a0).setOnClickListener(this.f69716g0);
            ((AutosizeTextView) this.f73941b0).setOnClickListener(this.f69715f0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69717h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69717h0 = 8L;
        }
        b0();
    }
}
