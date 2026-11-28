package p338q8;

import I2.e;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.p;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.v4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6158v4 extends I2 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final SparseIntArray f73678d0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73679c0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73678d0 = sparseIntArray;
        sparseIntArray.put(R.id.action_sheet_list, 3);
        sparseIntArray.put(R.id.close_button, 4);
        sparseIntArray.put(R.id.insert_dynamic_interactive_view, 5);
        sparseIntArray.put(R.id.connecting_loader, 6);
        sparseIntArray.put(R.id.loader_progress, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (318 == i10) {
            return true;
        }
        if (445 == i10) {
            return true;
        }
        if (276 == i10) {
            this.f70144b0 = (String) obj;
            synchronized (this) {
                this.f73679c0 |= 4;
            }
            notifyPropertyChanged(BR.loaderMessage);
            b0();
            return true;
        }
        if (317 == i10) {
            return true;
        }
        if (62 != i10) {
            return false;
        }
        this.f70141Y = (String) obj;
        synchronized (this) {
            this.f73679c0 |= 16;
        }
        notifyPropertyChanged(62);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73679c0;
            this.f73679c0 = 0L;
        }
        String str = (String) this.f70144b0;
        String str2 = (String) this.f70141Y;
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
            ((CustomTextButton) this.f70142Z).setVisibility(i10);
            e.a((CustomTextButton) this.f70142Z, str2);
        }
        if ((j10 & 36) != 0) {
            e.a((CustomTextView) this.f70140X, str);
        }
        ViewDataBinding viewDataBinding = ((p) this.f70143a0).f30595b;
        if (viewDataBinding != null) {
            viewDataBinding.m();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73679c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73679c0 = 32L;
        }
        b0();
    }
}
