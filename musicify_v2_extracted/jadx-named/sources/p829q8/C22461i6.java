package p829q8;

import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.i6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22461i6 extends AbstractC22443h6 {

    /* JADX INFO: renamed from: i0 */
    public static final ViewDataBinding.C8869f f74296i0;

    /* JADX INFO: renamed from: j0 */
    public static final SparseIntArray f74297j0;

    /* JADX INFO: renamed from: h0 */
    public long f74298h0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(6);
        f74296i0 = c8869f;
        c8869f.m11700a(0, new String[]{"header_b_common"}, new int[]{3}, new int[]{R.layout.header_b_common});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74297j0 = sparseIntArray;
        sparseIntArray.put(R.id.header_page_b_top_image_layout, 4);
        sparseIntArray.put(R.id.imageView, 5);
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
            this.f74298h0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (190 == i10) {
            this.f74237b0 = (String) obj;
            synchronized (this) {
                this.f74298h0 |= 2;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (108 == i10) {
            this.f74241f0 = (String) obj;
            synchronized (this) {
                this.f74298h0 |= 4;
            }
            notifyPropertyChanged(108);
            m11684b0();
            return true;
        }
        if (421 == i10) {
            this.f74238c0 = (String) obj;
            synchronized (this) {
                this.f74298h0 |= 8;
            }
            notifyPropertyChanged(C13449BR.subImageUrl);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f74242g0 = (String) obj;
            synchronized (this) {
                this.f74298h0 |= 16;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (359 == i10) {
            this.f74239d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74298h0 |= 32;
            }
            notifyPropertyChanged(C13449BR.removeThreeDotsIcon);
            m11684b0();
            return true;
        }
        if (384 != i10) {
            return false;
        }
        this.f74240e0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f74298h0 |= 64;
        }
        notifyPropertyChanged(C13449BR.showDescription);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0038 A[PHI: r2
      0x0038: PHI (r2v1 long) = (r2v0 long), (r2v7 long) binds: [B:7:0x001f, B:16:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f74298h0;
            this.f74298h0 = 0L;
        }
        String str = this.f74237b0;
        String str2 = this.f74241f0;
        String str3 = this.f74238c0;
        String str4 = this.f74242g0;
        boolean z10 = this.f74239d0;
        boolean z11 = this.f74240e0;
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
            this.f74233X.setDescription(str2);
        }
        if (j13 != 0) {
            this.f74233X.mo28948o0(z10);
        }
        if (j14 != 0) {
            this.f74233X.mo28949p0(z11);
        }
        if ((j10 & 144) != 0) {
            this.f74233X.setTitle(str4);
            this.f74233X.f31017d.setVisibility(i11);
        }
        if ((j10 & 136) != 0) {
            this.f74235Z.setVisibility(i10);
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74235Z, str3, null, EnumC19326a.SPECIFIC_RECTANGLE, EnumC12444i0.CIRCLE, null, null, null, 0.0f, null);
        }
        if ((j10 & 130) != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74236a0, str, null, EnumC19326a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        }
        this.f74233X.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74298h0 != 0) {
                    return true;
                }
                return this.f74233X.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74298h0 = 128L;
        }
        this.f74233X.mo11697x();
        m11684b0();
    }
}
