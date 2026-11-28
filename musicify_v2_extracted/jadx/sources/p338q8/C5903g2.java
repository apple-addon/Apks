package p338q8;

import U8.b;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.ConnectSharedContentImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5903g2 extends AbstractC5817b1 implements b.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ConnectSharedContentImageView f72406a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final b f72407b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f72408c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5903g2(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, null, null);
        this.f72408c0 = -1L;
        ((LinearLayout) objArrC[0]).setTag(null);
        ConnectSharedContentImageView connectSharedContentImageView = (ConnectSharedContentImageView) objArrC[1];
        this.f72406a0 = connectSharedContentImageView;
        connectSharedContentImageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72407b0 = new b(this, 1);
        x();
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
            this.f72408c0 |= 1;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f71885Y;
        int i11 = this.f71886Z;
        CollectionItemView collectionItemView = this.f71884X;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f71885Y = (R0) obj;
            synchronized (this) {
                this.f72408c0 |= 2;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f71886Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72408c0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f71884X = collectionItemView;
        synchronized (this) {
            this.f72408c0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.f72408c0;
            this.f72408c0 = 0L;
        }
        CollectionItemView collectionItemView = this.f71884X;
        long j11 = 9 & j10;
        String strH = null;
        float imageAspectRatio = 0.0f;
        if (j11 != 0) {
            if (collectionItemView != null) {
                strH = collectionItemView.getImageUrl();
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
            str = strH;
            strH = C6105s2.H(this.f30564d.getContext(), collectionItemView);
        } else {
            str = null;
        }
        if (j11 != 0) {
            this.f72406a0.setAspectRatio(imageAspectRatio);
            G0.m((InterfaceC6171w0) this.f30570k, this.f72406a0, str, null, null, null, null, null, null, 0.0f, null);
            if (ViewDataBinding.f30553L >= 4) {
                this.f72406a0.setContentDescription(strH);
            }
        }
        if ((j10 & 8) != 0) {
            this.f72406a0.setOnClickListener(this.f72407b0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72408c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72408c0 = 8L;
        }
        b0();
    }
}
