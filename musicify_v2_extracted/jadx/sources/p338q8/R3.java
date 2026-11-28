package p338q8;

import I2.e;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class R3 extends Q3 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f70986Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f70987a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f70988b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R3(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        this.f70988b0 = -1L;
        ((FrameLayout) objArrC[0]).setTag(null);
        View view2 = (View) objArrC[1];
        this.f70986Z = view2;
        view2.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f70987a0 = customTextView;
        customTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (441 == i10) {
            this.f70864Y = (String) obj;
            synchronized (this) {
                this.f70988b0 |= 1;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (336 != i10) {
            return false;
        }
        this.f70863X = ((Integer) obj).intValue();
        synchronized (this) {
            this.f70988b0 |= 2;
        }
        notifyPropertyChanged(336);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70988b0;
            this.f70988b0 = 0L;
        }
        String str = this.f70864Y;
        int i10 = this.f70863X;
        long j11 = j10 & 6;
        int i11 = 0;
        if (j11 != 0) {
            boolean z10 = i10 == 0;
            if (j11 != 0) {
                j10 |= z10 ? 16L : 8L;
            }
            if (z10) {
                i11 = 8;
            }
        }
        if ((j10 & 6) != 0) {
            this.f70986Z.setVisibility(i11);
        }
        if ((j10 & 5) != 0) {
            e.a(this.f70987a0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70988b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70988b0 = 4L;
        }
        b0();
    }
}
