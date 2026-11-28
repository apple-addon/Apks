package p338q8;

import I2.e;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Uf extends Tf {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final SparseIntArray f71284i0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71285h0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71284i0 = sparseIntArray;
        sparseIntArray.put(R.id.vertical_mid_guideline, 5);
        sparseIntArray.put(R.id.amf_discover_image_card, 6);
        sparseIntArray.put(R.id.dismiss, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (190 == i10) {
            this.f71207c0 = (String) obj;
            synchronized (this) {
                this.f71285h0 |= 1;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f71209e0 = (String) obj;
            synchronized (this) {
                this.f71285h0 |= 2;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (9 == i10) {
            this.f71210f0 = (String) obj;
            synchronized (this) {
                this.f71285h0 |= 4;
            }
            notifyPropertyChanged(9);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f71211g0 = (Integer) obj;
            synchronized (this) {
                this.f71285h0 |= 8;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f71208d0 = (String) obj;
        synchronized (this) {
            this.f71285h0 |= 16;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String str;
        int i10;
        synchronized (this) {
            j10 = this.f71285h0;
            this.f71285h0 = 0L;
        }
        String str2 = this.f71207c0;
        String str3 = this.f71209e0;
        String str4 = this.f71210f0;
        Integer num = this.f71211g0;
        String str5 = this.f71208d0;
        int iE0 = (j10 & 41) != 0 ? ViewDataBinding.e0(num) : 0;
        long j11 = j10 & 32;
        if (j11 != 0) {
            boolean z10 = this.f71205a0.getResources().getBoolean(R.bool.listen_now_show_friends_upsell_subtitle);
            if (j11 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
        }
        long j12 = 34 & j10;
        long j13 = 48 & j10;
        if ((36 & j10) != 0) {
            e.a(this.f71202X, str4);
        }
        if ((j10 & 41) != 0) {
            InterfaceC6171w0 interfaceC6171w0 = (InterfaceC6171w0) this.f30570k;
            CustomImageView customImageView = this.f71203Y;
            a aVar = a.SPECIFIC_RECTANGLE;
            EnumC3607i0 enumC3607i0 = EnumC3607i0.SQUARE;
            i10 = R.bool.listen_now_show_friends_upsell_subtitle;
            str = str5;
            G0.n(interfaceC6171w0, customImageView, str2, null, null, false, aVar, enumC3607i0, null, iE0, false);
        } else {
            str = str5;
            i10 = R.bool.listen_now_show_friends_upsell_subtitle;
        }
        if (j12 != 0) {
            e.a(this.f71205a0, str3);
        }
        if ((j10 & 32) != 0) {
            CustomTextView customTextView = this.f71205a0;
            customTextView.setVisibility(customTextView.getResources().getBoolean(i10) ? 0 : 8);
        }
        if (j13 != 0) {
            e.a(this.f71206b0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71285h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71285h0 = 32L;
        }
        b0();
    }
}
