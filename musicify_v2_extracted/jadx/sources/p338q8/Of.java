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
public final class Of extends AbstractC5935i0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f70784a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f70785b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f70786c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f70787d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Of(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        this.f70787d0 = -1L;
        ((FrameLayout) objArrC[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[1];
        this.f70784a0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[2];
        this.f70785b0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrC[3];
        this.f70786c0 = customTextView3;
        customTextView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (286 == i10) {
            this.f72574X = (String) obj;
            synchronized (this) {
                this.f70787d0 |= 1;
            }
            notifyPropertyChanged(BR.maxLevelText);
            b0();
            return true;
        }
        if (293 == i10) {
            this.f72576Z = (String) obj;
            synchronized (this) {
                this.f70787d0 |= 2;
            }
            notifyPropertyChanged(BR.minLevelText);
            b0();
            return true;
        }
        if (73 != i10) {
            return false;
        }
        this.f72575Y = (String) obj;
        synchronized (this) {
            this.f70787d0 |= 4;
        }
        notifyPropertyChanged(73);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70787d0;
            this.f70787d0 = 0L;
        }
        String str = (String) this.f72574X;
        String str2 = (String) this.f72576Z;
        String str3 = (String) this.f72575Y;
        long j11 = 9 & j10;
        long j12 = 10 & j10;
        long j13 = j10 & 12;
        if (j11 != 0) {
            e.a(this.f70784a0, str);
        }
        if (j13 != 0) {
            e.a(this.f70785b0, str3);
        }
        if (j12 != 0) {
            e.a(this.f70786c0, str2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70787d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70787d0 = 8L;
        }
        b0();
    }
}
