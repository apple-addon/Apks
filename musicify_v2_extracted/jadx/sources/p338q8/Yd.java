package p338q8;

import Bj.a;
import I2.e;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Yd extends Xd {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final ViewDataBinding.f f71653i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final SparseIntArray f71654j0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71655h0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(11);
        f71653i0 = fVar;
        fVar.a(0, new String[]{"button_b"}, new int[]{4}, new int[]{R.layout.button_b});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71654j0 = sparseIntArray;
        sparseIntArray.put(R.id.cover_art_top, 5);
        sparseIntArray.put(R.id.cover_art_begin, 6);
        sparseIntArray.put(R.id.cover_art_end, 7);
        sparseIntArray.put(R.id.image_view_shadow_container, 8);
        sparseIntArray.put(R.id.text_begin, 9);
        sparseIntArray.put(R.id.text_end, 10);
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
            this.f71655h0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (190 == i10) {
            this.f71581c0 = (String) obj;
            synchronized (this) {
                this.f71655h0 |= 2;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f71585g0 = (String) obj;
            synchronized (this) {
                this.f71655h0 |= 4;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f71583e0 = (Integer) obj;
            synchronized (this) {
                this.f71655h0 |= 8;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f71582d0 = (String) obj;
            synchronized (this) {
                this.f71655h0 |= 16;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f71584f0 = (String) obj;
        synchronized (this) {
            this.f71655h0 |= 32;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        String str;
        int i11;
        synchronized (this) {
            j10 = this.f71655h0;
            this.f71655h0 = 0L;
        }
        String str2 = this.f71581c0;
        String str3 = this.f71585g0;
        Integer num = this.f71583e0;
        String str4 = this.f71582d0;
        String str5 = this.f71584f0;
        long j11 = j10 & 68;
        if (j11 != 0) {
            i10 = 1;
            boolean z10 = str3 == null;
            if (j11 != 0) {
                j10 |= z10 ? 256L : 128L;
            }
            if (z10) {
                i10 = 2;
            }
        } else {
            i10 = 0;
        }
        long j12 = 96 & j10;
        if ((80 & j10) != 0) {
            this.f71576X.setBackgroundColor(str4);
        }
        if ((64 & j10) != 0) {
            this.f71576X.setDefaultBackgroundVisible(false);
            this.f71580b0.p0(a.f(this.f30564d.getContext(), R.drawable.button_icon_play));
            this.f71580b0.t0(Boolean.FALSE);
            this.f71580b0.q0(String.valueOf(this.f30564d.getResources().getString(R.string.play_button)));
            this.f71580b0.getClass();
        }
        if ((74 & j10) != 0) {
            i11 = i10;
            str = str5;
            G0.m((InterfaceC6171w0) this.f30570k, this.f71576X, str2, null, p199j7.a.BOUNDED_BOX, EnumC3607i0.SQUARE, null, num, null, 0.0f, null);
        } else {
            str = str5;
            i11 = i10;
        }
        if (j12 != 0) {
            e.a(this.f71578Z, str);
        }
        if ((j10 & 68) != 0) {
            e.a(this.f71579a0, str3);
            if (ViewDataBinding.f30553L >= 16) {
                this.f71579a0.setImportantForAccessibility(i11);
            }
        }
        this.f71580b0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71655h0 != 0) {
                    return true;
                }
                return this.f71580b0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71655h0 = 64L;
        }
        this.f71580b0.x();
        b0();
    }
}
