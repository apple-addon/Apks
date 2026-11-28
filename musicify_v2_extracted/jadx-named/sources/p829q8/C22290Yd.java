package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p041Bj.C0433a;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.Yd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22290Yd extends AbstractC22273Xd {

    /* JADX INFO: renamed from: i0 */
    public static final ViewDataBinding.C8869f f73361i0;

    /* JADX INFO: renamed from: j0 */
    public static final SparseIntArray f73362j0;

    /* JADX INFO: renamed from: h0 */
    public long f73363h0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(11);
        f73361i0 = c8869f;
        c8869f.m11700a(0, new String[]{"button_b"}, new int[]{4}, new int[]{R.layout.button_b});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73362j0 = sparseIntArray;
        sparseIntArray.put(R.id.cover_art_top, 5);
        sparseIntArray.put(R.id.cover_art_begin, 6);
        sparseIntArray.put(R.id.cover_art_end, 7);
        sparseIntArray.put(R.id.image_view_shadow_container, 8);
        sparseIntArray.put(R.id.text_begin, 9);
        sparseIntArray.put(R.id.text_end, 10);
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
            this.f73363h0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (190 == i10) {
            this.f73289c0 = (String) obj;
            synchronized (this) {
                this.f73363h0 |= 2;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f73293g0 = (String) obj;
            synchronized (this) {
                this.f73363h0 |= 4;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f73291e0 = (Integer) obj;
            synchronized (this) {
                this.f73363h0 |= 8;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f73290d0 = (String) obj;
            synchronized (this) {
                this.f73363h0 |= 16;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f73292f0 = (String) obj;
        synchronized (this) {
            this.f73363h0 |= 32;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        String str;
        int i11;
        synchronized (this) {
            j10 = this.f73363h0;
            this.f73363h0 = 0L;
        }
        String str2 = this.f73289c0;
        String str3 = this.f73293g0;
        Integer num = this.f73291e0;
        String str4 = this.f73290d0;
        String str5 = this.f73292f0;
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
            this.f73284X.setBackgroundColor(str4);
        }
        if ((64 & j10) != 0) {
            this.f73284X.setDefaultBackgroundVisible(false);
            this.f73288b0.mo28892p0(C0433a.m810f(this.f31017d.getContext(), R.drawable.button_icon_play));
            this.f73288b0.mo28896t0(Boolean.FALSE);
            this.f73288b0.mo28893q0(String.valueOf(this.f31017d.getResources().getString(R.string.play_button)));
            this.f73288b0.getClass();
        }
        if ((74 & j10) != 0) {
            i11 = i10;
            str = str5;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73284X, str2, null, EnumC19326a.BOUNDED_BOX, EnumC12444i0.SQUARE, null, num, null, 0.0f, null);
        } else {
            str = str5;
            i11 = i10;
        }
        if (j12 != 0) {
            C2177e.m3548a(this.f73286Z, str);
        }
        if ((j10 & 68) != 0) {
            C2177e.m3548a(this.f73287a0, str3);
            if (ViewDataBinding.f31006L >= 16) {
                this.f73287a0.setImportantForAccessibility(i11);
            }
        }
        this.f73288b0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73363h0 != 0) {
                    return true;
                }
                return this.f73288b0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73363h0 = 64L;
        }
        this.f73288b0.mo11697x();
        m11684b0();
    }
}
