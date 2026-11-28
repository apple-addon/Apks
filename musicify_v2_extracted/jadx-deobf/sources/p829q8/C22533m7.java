package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.m7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22533m7 extends AbstractC22516l7 {

    /* JADX INFO: renamed from: h0 */
    public static final SparseIntArray f74663h0;

    /* JADX INFO: renamed from: g0 */
    public long f74664g0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74663h0 = sparseIntArray;
        sparseIntArray.put(R.id.start_guide, 6);
        sparseIntArray.put(R.id.end_guide, 7);
        sparseIntArray.put(R.id.lyrics_bottom_barrier, 8);
        sparseIntArray.put(R.id.chin_overlay, 9);
        sparseIntArray.put(R.id.logo, 10);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f74664g0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f74664g0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f74664g0 |= 16;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f74664g0 |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (456 == i10) {
            mo28970p0(((Boolean) obj).booleanValue());
            return true;
        }
        if (92 != i10) {
            if (278 != i10) {
                return false;
            }
            mo28969o0((CharSequence) obj);
            return true;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f74576d0 = collectionItemView;
        synchronized (this) {
            this.f74664g0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        String str;
        String title;
        CharSequence charSequence;
        int i11;
        float f10;
        String str2;
        synchronized (this) {
            j10 = this.f74664g0;
            this.f74664g0 = 0L;
        }
        boolean z10 = this.f74578f0;
        CollectionItemView collectionItemView = this.f74576d0;
        CharSequence charSequence2 = this.f74577e0;
        long j11 = j10 & 66;
        int i12 = 0;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= z10 ? 1280L : 640L;
            }
            int i13 = z10 ? 8 : 0;
            i10 = z10 ? 0 : 8;
            i12 = i13;
        } else {
            i10 = 0;
        }
        String imageUrl = null;
        float imageAspectRatio = 0.0f;
        if ((121 & j10) != 0) {
            String subTitle = ((j10 & 97) == 0 || collectionItemView == null) ? null : collectionItemView.getSubTitle();
            title = ((j10 & 81) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            if ((j10 & 73) != 0 && collectionItemView != null) {
                imageUrl = collectionItemView.getImageUrl();
            }
            if ((j10 & 65) != 0 && collectionItemView != null) {
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
            String str3 = imageUrl;
            imageUrl = subTitle;
            str = str3;
        } else {
            str = null;
            title = null;
        }
        long j12 = j10 & 68;
        if ((97 & j10) != 0) {
            C2177e.m3548a(this.f74570X, imageUrl);
        }
        if ((73 & j10) != 0) {
            charSequence = charSequence2;
            i11 = i12;
            f10 = imageAspectRatio;
            str2 = title;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74571Y, str, collectionItemView, null, EnumC12444i0.SQUARE, null, null, null, 0.0f, null);
        } else {
            charSequence = charSequence2;
            i11 = i12;
            f10 = imageAspectRatio;
            str2 = title;
        }
        if ((j10 & 65) != r4) {
            this.f31023k.mo11711p().mo16512v(this.f74571Y, f10, collectionItemView);
        }
        if (j12 != 0) {
            C2177e.m3548a(this.f74573a0, charSequence);
            C2177e.m3548a(this.f74574b0, charSequence);
        }
        if ((j10 & 66) != r4) {
            this.f74573a0.setVisibility(i10);
            this.f74574b0.setVisibility(i11);
        }
        if ((j10 & 81) != 0) {
            C2177e.m3548a(this.f74575c0, str2);
        }
    }

    @Override // p829q8.AbstractC22516l7
    /* JADX INFO: renamed from: o0 */
    public final void mo28969o0(CharSequence charSequence) {
        this.f74577e0 = charSequence;
        synchronized (this) {
            this.f74664g0 |= 4;
        }
        notifyPropertyChanged(C13449BR.lyrics);
        m11684b0();
    }

    @Override // p829q8.AbstractC22516l7
    /* JADX INFO: renamed from: p0 */
    public final void mo28970p0(boolean z10) {
        this.f74578f0 = z10;
        synchronized (this) {
            this.f74664g0 |= 2;
        }
        notifyPropertyChanged(C13449BR.useBigFont);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74664g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74664g0 = 64L;
        }
        m11684b0();
    }
}
