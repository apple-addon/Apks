package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2178f;

/* JADX INFO: renamed from: q8.D1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21922D1 extends AbstractC21905C1 {

    /* JADX INFO: renamed from: k0 */
    public static final SparseIntArray f71458k0;

    /* JADX INFO: renamed from: h0 */
    public final NestedScrollView f71459h0;

    /* JADX INFO: renamed from: i0 */
    public final LinearLayout f71460i0;

    /* JADX INFO: renamed from: j0 */
    public long f71461j0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71458k0 = sparseIntArray;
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
    public C21922D1(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 11, null, f71458k0);
        super(interfaceC8877f, view, (ImageView) objArrM11671C[3], (CustomTextView) objArrM11671C[5], (CustomTextView) objArrM11671C[2], (CustomTextButton) objArrM11671C[10], (ImageView) objArrM11671C[7], (ImageView) objArrM11671C[6], (ImageView) objArrM11671C[8], (CustomTextView) objArrM11671C[4], (SeekBar) objArrM11671C[9]);
        this.f71461j0 = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArrM11671C[0];
        this.f71459h0 = nestedScrollView;
        nestedScrollView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[1];
        this.f71460i0 = linearLayout;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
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
            this.f71461j0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (297 != i10) {
            return false;
        }
        mo28582o0((AbstractC9138H) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int iM11674e0;
        synchronized (this) {
            j10 = this.f71461j0;
            this.f71461j0 = 0L;
        }
        AbstractC9138H<Integer> abstractC9138H = this.f71402g0;
        long j11 = 3 & j10;
        if (j11 != 0) {
            iM11674e0 = ViewDataBinding.m11674e0(abstractC9138H != null ? abstractC9138H.getValue() : null);
        } else {
            iM11674e0 = 0;
        }
        if ((j10 & 2) != 0 && ViewDataBinding.f31006L >= 21) {
            this.f71459h0.setClipToOutline(true);
        }
        if (j11 != 0) {
            C2178f.m3551c(this.f71460i0, iM11674e0);
        }
    }

    @Override // p829q8.AbstractC21905C1
    /* JADX INFO: renamed from: o0 */
    public final void mo28582o0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(0, abstractC9138H);
        this.f71402g0 = abstractC9138H;
        synchronized (this) {
            this.f71461j0 |= 1;
        }
        notifyPropertyChanged(C13449BR.navBarHeight);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71461j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71461j0 = 2L;
        }
        m11684b0();
    }
}
