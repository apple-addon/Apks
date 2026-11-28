package p338q8;

import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import p199j7.a;

/* JADX INFO: renamed from: q8.i6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5941i6 extends AbstractC5924h6 {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final ViewDataBinding.f f72588i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final SparseIntArray f72589j0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f72590h0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(6);
        f72588i0 = fVar;
        fVar.a(0, new String[]{"header_b_common"}, new int[]{3}, new int[]{R.layout.header_b_common});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72589j0 = sparseIntArray;
        sparseIntArray.put(R.id.header_page_b_top_image_layout, 4);
        sparseIntArray.put(R.id.imageView, 5);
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
            this.f72590h0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (190 == i10) {
            this.f72529b0 = (String) obj;
            synchronized (this) {
                this.f72590h0 |= 2;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (108 == i10) {
            this.f72533f0 = (String) obj;
            synchronized (this) {
                this.f72590h0 |= 4;
            }
            notifyPropertyChanged(108);
            b0();
            return true;
        }
        if (421 == i10) {
            this.f72530c0 = (String) obj;
            synchronized (this) {
                this.f72590h0 |= 8;
            }
            notifyPropertyChanged(BR.subImageUrl);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f72534g0 = (String) obj;
            synchronized (this) {
                this.f72590h0 |= 16;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (359 == i10) {
            this.f72531d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72590h0 |= 32;
            }
            notifyPropertyChanged(BR.removeThreeDotsIcon);
            b0();
            return true;
        }
        if (384 != i10) {
            return false;
        }
        this.f72532e0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f72590h0 |= 64;
        }
        notifyPropertyChanged(BR.showDescription);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0038 A[PHI: r2
      0x0038: PHI (r2v1 long) = (r2v0 long), (r2v7 long) binds: [B:7:0x001f, B:16:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f72590h0;
            this.f72590h0 = 0L;
        }
        String str = this.f72529b0;
        String str2 = this.f72533f0;
        String str3 = this.f72530c0;
        String str4 = this.f72534g0;
        boolean z10 = this.f72531d0;
        boolean z11 = this.f72532e0;
        long j11 = j10 & 136;
        int i11 = 0;
        if (j11 == 0) {
            i10 = 0;
        } else {
            boolean z12 = str3 == null;
            if (j11 != 0) {
                j10 |= z12 ? 512L : 256L;
            }
            if (z12) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        long j12 = j10 & 144;
        if (j12 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str4);
            if (j12 != 0) {
                j10 |= zIsEmpty ? 2048L : 1024L;
            }
            i11 = zIsEmpty ? 8 : 0;
        }
        long j13 = j10 & 160;
        long j14 = j10 & 192;
        if ((j10 & 132) != 0) {
            this.f72525X.setDescription(str2);
        }
        if (j13 != 0) {
            this.f72525X.o0(z10);
        }
        if (j14 != 0) {
            this.f72525X.p0(z11);
        }
        if ((j10 & 144) != 0) {
            this.f72525X.setTitle(str4);
            this.f72525X.f30564d.setVisibility(i11);
        }
        if ((j10 & 136) != 0) {
            this.f72527Z.setVisibility(i10);
            G0.m((InterfaceC6171w0) this.f30570k, this.f72527Z, str3, null, a.SPECIFIC_RECTANGLE, EnumC3607i0.CIRCLE, null, null, null, 0.0f, null);
        }
        if ((j10 & 130) != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f72528a0, str, null, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        }
        this.f72525X.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72590h0 != 0) {
                    return true;
                }
                return this.f72525X.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72590h0 = 128L;
        }
        this.f72525X.x();
        b0();
    }
}
