package p338q8;

import I2.e;
import android.util.SparseIntArray;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.m7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6009m7 extends AbstractC5992l7 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final SparseIntArray f72955h0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72956g0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72955h0 = sparseIntArray;
        sparseIntArray.put(R.id.start_guide, 6);
        sparseIntArray.put(R.id.end_guide, 7);
        sparseIntArray.put(R.id.lyrics_bottom_barrier, 8);
        sparseIntArray.put(R.id.chin_overlay, 9);
        sparseIntArray.put(R.id.logo, 10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72956g0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72956g0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72956g0 |= 16;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f72956g0 |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (456 == i10) {
            p0(((Boolean) obj).booleanValue());
            return true;
        }
        if (92 != i10) {
            if (278 != i10) {
                return false;
            }
            o0((CharSequence) obj);
            return true;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f72868d0 = collectionItemView;
        synchronized (this) {
            this.f72956g0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        String str;
        String title;
        CharSequence charSequence;
        int i11;
        float f10;
        String str2;
        synchronized (this) {
            j10 = this.f72956g0;
            this.f72956g0 = 0L;
        }
        boolean z10 = this.f72870f0;
        CollectionItemView collectionItemView = this.f72868d0;
        CharSequence charSequence2 = this.f72869e0;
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
            e.a(this.f72862X, imageUrl);
        }
        if ((73 & j10) != 0) {
            charSequence = charSequence2;
            i11 = i12;
            f10 = imageAspectRatio;
            str2 = title;
            G0.m((InterfaceC6171w0) this.f30570k, this.f72863Y, str, collectionItemView, null, EnumC3607i0.SQUARE, null, null, null, 0.0f, null);
        } else {
            charSequence = charSequence2;
            i11 = i12;
            f10 = imageAspectRatio;
            str2 = title;
        }
        if ((j10 & 65) != r4) {
            this.f30570k.p().v(this.f72863Y, f10, collectionItemView);
        }
        if (j12 != 0) {
            e.a(this.f72865a0, charSequence);
            e.a(this.f72866b0, charSequence);
        }
        if ((j10 & 66) != r4) {
            this.f72865a0.setVisibility(i10);
            this.f72866b0.setVisibility(i11);
        }
        if ((j10 & 81) != 0) {
            e.a(this.f72867c0, str2);
        }
    }

    @Override // p338q8.AbstractC5992l7
    public final void o0(CharSequence charSequence) {
        this.f72869e0 = charSequence;
        synchronized (this) {
            this.f72956g0 |= 4;
        }
        notifyPropertyChanged(BR.lyrics);
        b0();
    }

    @Override // p338q8.AbstractC5992l7
    public final void p0(boolean z10) {
        this.f72870f0 = z10;
        synchronized (this) {
            this.f72956g0 |= 2;
        }
        notifyPropertyChanged(BR.useBigFont);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72956g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72956g0 = 64L;
        }
        b0();
    }
}
