package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.model.BaseCollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.C8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21912C8 extends AbstractC22738y8 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f71423f0;

    /* JADX INFO: renamed from: g0 */
    public final ViewOnClickListenerC6669b f71424g0;

    /* JADX INFO: renamed from: h0 */
    public long f71425h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C21912C8(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, null);
        super(interfaceC8877f, view, (FrameLayout) objArrM11671C[3], (ImageView) objArrM11671C[1], (AutosizeTextView) objArrM11671C[4], (ProgressBar) objArrM11671C[5], (AutosizeTextView) objArrM11671C[2]);
        this.f71425h0 = -1L;
        ((FrameLayout) this.f75647Z).setTag(null);
        ((ImageView) this.f75648a0).setTag(null);
        ((AutosizeTextView) this.f75649b0).setTag(null);
        ((ProgressBar) this.f75650c0).setTag(null);
        ((ConstraintLayout) objArrM11671C[0]).setTag(null);
        ((AutosizeTextView) this.f75651d0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71423f0 = new ViewOnClickListenerC6669b(this, 2);
        this.f71424g0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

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
            this.f71425h0 |= 1;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f75645X;
            int i11 = this.f75646Y;
            BaseCollectionItemView baseCollectionItemView = (BaseCollectionItemView) this.f75652e0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo15844n(i11, view, baseCollectionItemView);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f75645X;
        BaseCollectionItemView baseCollectionItemView2 = (BaseCollectionItemView) this.f75652e0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo15847t(view, baseCollectionItemView2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f75646Y = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71425h0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            BaseCollectionItemView baseCollectionItemView = (BaseCollectionItemView) obj;
            m11695n0(0, baseCollectionItemView);
            this.f75652e0 = baseCollectionItemView;
            synchronized (this) {
                this.f71425h0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f75645X = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f71425h0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f71425h0;
            this.f71425h0 = 0L;
        }
        BaseCollectionItemView baseCollectionItemView = (BaseCollectionItemView) this.f75652e0;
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
            ((FrameLayout) this.f75647Z).setVisibility(i12);
            C2177e.m3548a((AutosizeTextView) this.f75649b0, description);
            ((AutosizeTextView) this.f75649b0).setVisibility(i10);
            ((ProgressBar) this.f75650c0).setIndeterminate(z10);
            ((ProgressBar) this.f75650c0).setProgress(iRound);
            ((ProgressBar) this.f75650c0).setVisibility(i11);
            C2177e.m3548a((AutosizeTextView) this.f75651d0, title);
        }
        if ((j10 & 8) != j11) {
            ((ImageView) this.f75648a0).setOnClickListener(this.f71424g0);
            ((AutosizeTextView) this.f75649b0).setOnClickListener(this.f71423f0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71425h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71425h0 = 8L;
        }
        m11684b0();
    }
}
