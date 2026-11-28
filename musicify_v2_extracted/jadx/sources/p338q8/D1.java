package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D1 extends C1 {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final SparseIntArray f69750k0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final NestedScrollView f69751h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final LinearLayout f69752i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f69753j0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69750k0 = sparseIntArray;
        sparseIntArray.put(R.id.cast_controller_title, 2);
        sparseIntArray.put(R.id.cast_album_art, 3);
        sparseIntArray.put(R.id.cast_title, 4);
        sparseIntArray.put(R.id.cast_artist, 5);
        sparseIntArray.put(R.id.cast_skip_back, 6);
        sparseIntArray.put(R.id.cast_play_pause, 7);
        sparseIntArray.put(R.id.cast_skip_forward, 8);
        sparseIntArray.put(R.id.cast_volume_seekbar, 9);
        sparseIntArray.put(R.id.cast_disconnect_button, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public D1(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 11, null, f69750k0);
        super(fVar, view, (ImageView) objArrC[3], (CustomTextView) objArrC[5], (CustomTextView) objArrC[2], (CustomTextButton) objArrC[10], (ImageView) objArrC[7], (ImageView) objArrC[6], (ImageView) objArrC[8], (CustomTextView) objArrC[4], (SeekBar) objArrC[9]);
        this.f69753j0 = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArrC[0];
        this.f69751h0 = nestedScrollView;
        nestedScrollView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrC[1];
        this.f69752i0 = linearLayout;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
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
            this.f69753j0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (297 != i10) {
            return false;
        }
        o0((H) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int iE0;
        synchronized (this) {
            j10 = this.f69753j0;
            this.f69753j0 = 0L;
        }
        H<Integer> h3 = this.f69694g0;
        long j11 = 3 & j10;
        if (j11 != 0) {
            iE0 = ViewDataBinding.e0(h3 != null ? h3.getValue() : null);
        } else {
            iE0 = 0;
        }
        if ((j10 & 2) != 0 && ViewDataBinding.f30553L >= 21) {
            this.f69751h0.setClipToOutline(true);
        }
        if (j11 != 0) {
            I2.f.c(this.f69752i0, iE0);
        }
    }

    @Override // p338q8.C1
    public final void o0(H<Integer> h3) {
        m0(0, h3);
        this.f69694g0 = h3;
        synchronized (this) {
            this.f69753j0 |= 1;
        }
        notifyPropertyChanged(BR.navBarHeight);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69753j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69753j0 = 2L;
        }
        b0();
    }
}
