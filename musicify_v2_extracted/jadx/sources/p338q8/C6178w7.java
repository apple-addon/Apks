package p338q8;

import I2.e;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.w7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6178w7 extends I2 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f73772c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f73773d0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6178w7(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        super(fVar, view, (CustomImageView) objArrC[1], (CustomTextView) objArrC[2]);
        this.f73773d0 = -1L;
        ((ConstraintLayout) objArrC[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[3];
        this.f73772c0 = customTextView;
        customTextView.setTag(null);
        ((CustomImageView) this.f70142Z).setTag(null);
        ((CustomTextView) this.f70140X).setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (185 == i10) {
            this.f70144b0 = (Drawable) obj;
            synchronized (this) {
                this.f73773d0 |= 1;
            }
            notifyPropertyChanged(BR.iconDrawable);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f70141Y = (String) obj;
            synchronized (this) {
                this.f73773d0 |= 2;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (424 != i10) {
            return false;
        }
        this.f70143a0 = (String) obj;
        synchronized (this) {
            this.f73773d0 |= 4;
        }
        notifyPropertyChanged(BR.subtitle);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037 A[PHI: r2
      0x0037: PHI (r2v1 long) = (r2v0 long), (r2v7 long) binds: [B:7:0x0020, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f73773d0;
            this.f73773d0 = 0L;
        }
        Drawable drawable = (Drawable) this.f70144b0;
        String str = (String) this.f70141Y;
        String str2 = (String) this.f70143a0;
        long j11 = j10 & 9;
        int i11 = 0;
        if (j11 == 0) {
            i10 = 0;
        } else {
            boolean z10 = drawable != null;
            if (j11 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        long j12 = j10 & 12;
        if (j12 != 0) {
            boolean z11 = str2 == null;
            if (j12 != 0) {
                j10 |= z11 ? 32L : 16L;
            }
            i11 = z11 ? 8 : 0;
        }
        if ((j10 & 12) != 0) {
            e.a(this.f73772c0, str2);
            this.f73772c0.setVisibility(i11);
        }
        if ((j10 & 9) != 0) {
            ((CustomImageView) this.f70142Z).setVisibility(i10);
            ((CustomImageView) this.f70142Z).setImageDrawable(drawable);
        }
        if ((j10 & 10) != 0) {
            e.a((CustomTextView) this.f70140X, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73773d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73773d0 = 8L;
        }
        b0();
    }
}
