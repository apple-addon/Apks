package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J7 extends I7 implements b.a, c.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final LinearLayout f70264c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ImageView f70265d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CustomImageView f70266e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CustomTextView f70267f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f70268g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final c f70269h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f70270i0;

    /* JADX WARN: Illegal instructions before constructor call */
    public J7(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, null);
        super(fVar, view, (View) objArrC[4]);
        this.f70270i0 = -1L;
        this.f70154X.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f70264c0 = linearLayout;
        linearLayout.setTag(null);
        ImageView imageView = (ImageView) objArrC[1];
        this.f70265d0 = imageView;
        imageView.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[2];
        this.f70266e0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[3];
        this.f70267f0 = customTextView;
        customTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70268g0 = new b(this, 2);
        this.f70269h0 = new c(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70270i0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f70270i0 |= 16;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f70270i0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f70156Z;
        int i11 = this.f70157a0;
        CollectionItemView collectionItemView = this.f70155Y;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f70156Z;
        int i10 = this.f70157a0;
        CollectionItemView collectionItemView = this.f70155Y;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f70157a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70270i0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f70155Y = collectionItemView;
            synchronized (this) {
                this.f70270i0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f70156Z = (R0) obj;
            synchronized (this) {
                this.f70270i0 |= 4;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (175 != i10) {
            return false;
        }
        this.f70158b0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f70270i0 |= 8;
        }
        notifyPropertyChanged(BR.hideSeparatorItemAtPosition);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002f A[PHI: r2
      0x002f: PHI (r2v1 long) = (r2v0 long), (r2v12 long) binds: [B:7:0x0019, B:16:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c8 A[PHI: r2
      0x00c8: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:49:0x00b0, B:56:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        long j11;
        String str;
        boolean zA;
        float f10;
        float f11;
        int i11;
        float imageAspectRatio;
        int contentType;
        synchronized (this) {
            j10 = this.f70270i0;
            this.f70270i0 = 0L;
        }
        int i12 = this.f70157a0;
        CollectionItemView collectionItemView = this.f70155Y;
        int i13 = this.f70158b0;
        long j12 = j10 & 74;
        int i14 = 0;
        if (j12 == 0) {
            i10 = 0;
        } else {
            boolean z10 = i12 == i13;
            if (j12 != 0) {
                j10 |= z10 ? 256L : 128L;
            }
            if (z10) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        String imageUrl = null;
        float dimension = 0.0f;
        if ((113 & j10) != 0) {
            String title = ((j10 & 97) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            long j13 = j10 & 65;
            if (j13 != 0) {
                if (collectionItemView != null) {
                    contentType = collectionItemView.getContentType();
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                } else {
                    contentType = 0;
                    imageAspectRatio = 0.0f;
                }
                zA = com.apple.android.music.collection.mediaapi.controller.b.c.a(Integer.valueOf(contentType));
                if (j13 != 0) {
                    j10 |= zA ? 5120L : 2560L;
                }
                j11 = 0;
                if (!zA) {
                    dimension = this.f70264c0.getResources().getDimension(R.dimen.endMargin);
                }
            } else {
                j11 = 0;
                zA = false;
                imageAspectRatio = 0.0f;
            }
            if ((j10 & 81) != j11 && collectionItemView != null) {
                imageUrl = collectionItemView.getImageUrl();
            }
            str = title;
            f10 = dimension;
            f11 = imageAspectRatio;
        } else {
            j11 = 0;
            str = null;
            zA = false;
            f10 = 0.0f;
            f11 = 0.0f;
        }
        long j14 = j10 & 4096;
        if (j14 != j11) {
            boolean zP = com.apple.android.music.collection.mediaapi.controller.b.p(collectionItemView);
            if (j14 != j11) {
                j10 |= zP ? 16384L : 8192L;
            }
            if (zP) {
                i11 = 0;
            } else {
                i11 = 4;
            }
        } else {
            i11 = 0;
        }
        long j15 = 65 & j10;
        if (j15 != j11) {
            i14 = zA ? i11 : 8;
        }
        if ((74 & j10) != j11) {
            this.f70154X.setVisibility(i10);
        }
        if ((64 & j10) != j11) {
            this.f70264c0.setOnLongClickListener(this.f70269h0);
            this.f70264c0.setOnClickListener(this.f70268g0);
        }
        if (j15 != j11) {
            I2.f.e(this.f70264c0, f10);
            this.f70265d0.setVisibility(i14);
            this.f70266e0.setAspectRatio(f11);
        }
        if ((j10 & 81) != j11) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f70266e0, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
        }
        if ((j10 & 97) != j11) {
            e.a(this.f70267f0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70270i0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70270i0 = 64L;
        }
        b0();
    }
}
