package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21937E extends AbstractC22559o {

    /* JADX INFO: renamed from: c0 */
    public static final SparseIntArray f71531c0;

    /* JADX INFO: renamed from: b0 */
    public long f71532b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71531c0 = sparseIntArray;
        sparseIntArray.put(R.id.invite_layout, 2);
        sparseIntArray.put(R.id.btn_decline, 3);
        sparseIntArray.put(R.id.btn_accept, 4);
        sparseIntArray.put(R.id.invite_loader, 5);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (201 == i10) {
            this.f74803a0 = (String) obj;
            synchronized (this) {
                this.f71532b0 |= 1;
            }
            notifyPropertyChanged(C13449BR.inviter_email_id);
            m11684b0();
            return true;
        }
        if (200 == i10) {
            this.f74802Z = (String) obj;
            synchronized (this) {
                this.f71532b0 |= 2;
            }
            notifyPropertyChanged(200);
            m11684b0();
            return true;
        }
        if (199 != i10) {
            return false;
        }
        this.f74801Y = (String) obj;
        synchronized (this) {
            this.f71532b0 |= 4;
        }
        notifyPropertyChanged(C13449BR.invitee_first_name);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.f71532b0;
            this.f71532b0 = 0L;
        }
        String str = (String) this.f74803a0;
        String str2 = (String) this.f74802Z;
        String str3 = (String) this.f74801Y;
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
        String string = (j10 & 128) != 0 ? ((CustomTextView) this.f74800X).getResources().getString(R.string.text_familyinvite_info, str3, str2, str) : null;
        long j14 = j10 & 15;
        if (j14 != 0) {
            if (!z11) {
                string = ((CustomTextView) this.f74800X).getResources().getString(R.string.text_familyinvite_info_noname);
            }
            str4 = string;
        }
        if (j14 != 0) {
            C2177e.m3548a((CustomTextView) this.f74800X, str4);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71532b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71532b0 = 8L;
        }
        m11684b0();
    }
}
