package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.C8889p;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.v4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22683v4 extends AbstractC22008I2 {

    /* JADX INFO: renamed from: d0 */
    public static final SparseIntArray f75386d0;

    /* JADX INFO: renamed from: c0 */
    public long f75387c0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75386d0 = sparseIntArray;
        sparseIntArray.put(R.id.action_sheet_list, 3);
        sparseIntArray.put(R.id.close_button, 4);
        sparseIntArray.put(R.id.insert_dynamic_interactive_view, 5);
        sparseIntArray.put(R.id.connecting_loader, 6);
        sparseIntArray.put(R.id.loader_progress, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (318 == i10) {
            return true;
        }
        if (445 == i10) {
            return true;
        }
        if (276 == i10) {
            this.f71852b0 = (String) obj;
            synchronized (this) {
                this.f75387c0 |= 4;
            }
            notifyPropertyChanged(C13449BR.loaderMessage);
            m11684b0();
            return true;
        }
        if (317 == i10) {
            return true;
        }
        if (62 != i10) {
            return false;
        }
        this.f71849Y = (String) obj;
        synchronized (this) {
            this.f75387c0 |= 16;
        }
        notifyPropertyChanged(62);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f75387c0;
            this.f75387c0 = 0L;
        }
        String str = (String) this.f71852b0;
        String str2 = (String) this.f71849Y;
        long j11 = j10 & 48;
        int i10 = 0;
        if (j11 != 0) {
            boolean z10 = str2 == null;
            if (j11 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
            if (z10) {
                i10 = 8;
            }
        }
        if ((48 & j10) != 0) {
            ((CustomTextButton) this.f71850Z).setVisibility(i10);
            C2177e.m3548a((CustomTextButton) this.f71850Z, str2);
        }
        if ((j10 & 36) != 0) {
            C2177e.m3548a((CustomTextView) this.f71848X, str);
        }
        ViewDataBinding viewDataBinding = ((C8889p) this.f71851a0).f31049b;
        if (viewDataBinding != null) {
            viewDataBinding.m11692m();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75387c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75387c0 = 32L;
        }
        m11684b0();
    }
}
