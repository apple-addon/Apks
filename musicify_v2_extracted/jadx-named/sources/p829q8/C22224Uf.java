package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.Uf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22224Uf extends AbstractC22207Tf {

    /* JADX INFO: renamed from: i0 */
    public static final SparseIntArray f72992i0;

    /* JADX INFO: renamed from: h0 */
    public long f72993h0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72992i0 = sparseIntArray;
        sparseIntArray.put(R.id.vertical_mid_guideline, 5);
        sparseIntArray.put(R.id.amf_discover_image_card, 6);
        sparseIntArray.put(R.id.dismiss, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (190 == i10) {
            this.f72915c0 = (String) obj;
            synchronized (this) {
                this.f72993h0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f72917e0 = (String) obj;
            synchronized (this) {
                this.f72993h0 |= 2;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (9 == i10) {
            this.f72918f0 = (String) obj;
            synchronized (this) {
                this.f72993h0 |= 4;
            }
            notifyPropertyChanged(9);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f72919g0 = (Integer) obj;
            synchronized (this) {
                this.f72993h0 |= 8;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f72916d0 = (String) obj;
        synchronized (this) {
            this.f72993h0 |= 16;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String str;
        int i10;
        synchronized (this) {
            j10 = this.f72993h0;
            this.f72993h0 = 0L;
        }
        String str2 = this.f72915c0;
        String str3 = this.f72917e0;
        String str4 = this.f72918f0;
        Integer num = this.f72919g0;
        String str5 = this.f72916d0;
        int iM11674e0 = (j10 & 41) != 0 ? ViewDataBinding.m11674e0(num) : 0;
        long j11 = j10 & 32;
        if (j11 != 0) {
            boolean z10 = this.f72913a0.getResources().getBoolean(R.bool.listen_now_show_friends_upsell_subtitle);
            if (j11 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
        }
        long j12 = 34 & j10;
        long j13 = 48 & j10;
        if ((36 & j10) != 0) {
            C2177e.m3548a(this.f72910X, str4);
        }
        if ((j10 & 41) != 0) {
            InterfaceC22696w0 interfaceC22696w0 = (InterfaceC22696w0) this.f31023k;
            CustomImageView customImageView = this.f72911Y;
            EnumC19326a enumC19326a = EnumC19326a.SPECIFIC_RECTANGLE;
            EnumC12444i0 enumC12444i0 = EnumC12444i0.SQUARE;
            i10 = R.bool.listen_now_show_friends_upsell_subtitle;
            str = str5;
            C21972G0.m28623n(interfaceC22696w0, customImageView, str2, null, null, false, enumC19326a, enumC12444i0, null, iM11674e0, false);
        } else {
            str = str5;
            i10 = R.bool.listen_now_show_friends_upsell_subtitle;
        }
        if (j12 != 0) {
            C2177e.m3548a(this.f72913a0, str3);
        }
        if ((j10 & 32) != 0) {
            CustomTextView customTextView = this.f72913a0;
            customTextView.setVisibility(customTextView.getResources().getBoolean(i10) ? 0 : 8);
        }
        if (j13 != 0) {
            C2177e.m3548a(this.f72914b0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72993h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72993h0 = 32L;
        }
        m11684b0();
    }
}
