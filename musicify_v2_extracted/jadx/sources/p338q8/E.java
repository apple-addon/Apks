package p338q8;

import I2.e;
import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E extends AbstractC6035o {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f69823c0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f69824b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69823c0 = sparseIntArray;
        sparseIntArray.put(R.id.invite_layout, 2);
        sparseIntArray.put(R.id.btn_decline, 3);
        sparseIntArray.put(R.id.btn_accept, 4);
        sparseIntArray.put(R.id.invite_loader, 5);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (201 == i10) {
            this.f73095a0 = (String) obj;
            synchronized (this) {
                this.f69824b0 |= 1;
            }
            notifyPropertyChanged(BR.inviter_email_id);
            b0();
            return true;
        }
        if (200 == i10) {
            this.f73094Z = (String) obj;
            synchronized (this) {
                this.f69824b0 |= 2;
            }
            notifyPropertyChanged(200);
            b0();
            return true;
        }
        if (199 != i10) {
            return false;
        }
        this.f73093Y = (String) obj;
        synchronized (this) {
            this.f69824b0 |= 4;
        }
        notifyPropertyChanged(BR.invitee_first_name);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.f69824b0;
            this.f69824b0 = 0L;
        }
        String str = (String) this.f73095a0;
        String str2 = (String) this.f73094Z;
        String str3 = (String) this.f73093Y;
        long j11 = j10 & 15;
        boolean z11 = false;
        if (j11 != 0) {
            z10 = str3 != null;
            if (j11 != 0) {
                j10 = z10 ? j10 | 32 : j10 | 16;
            }
        } else {
            z10 = false;
        }
        boolean z12 = ((j10 & 32) == 0 || str2 == null) ? false : true;
        long j12 = j10 & 15;
        if (j12 != 0) {
            if (!z10) {
                z12 = false;
            }
            if (j12 != 0) {
                j10 = z12 ? j10 | 512 : j10 | 256;
            }
        } else {
            z12 = false;
        }
        boolean z13 = ((j10 & 512) == 0 || str == null) ? false : true;
        long j13 = j10 & 15;
        if (j13 != 0) {
            z11 = z12 ? z13 : false;
            if (j13 != 0) {
                j10 = z11 ? j10 | 128 : j10 | 64;
            }
        }
        String str4 = null;
        String string = (j10 & 128) != 0 ? ((CustomTextView) this.f73092X).getResources().getString(R.string.text_familyinvite_info, str3, str2, str) : null;
        long j14 = j10 & 15;
        if (j14 != 0) {
            if (!z11) {
                string = ((CustomTextView) this.f73092X).getResources().getString(R.string.text_familyinvite_info_noname);
            }
            str4 = string;
        }
        if (j14 != 0) {
            e.a((CustomTextView) this.f73092X, str4);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69824b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69824b0 = 8L;
        }
        b0();
    }
}
