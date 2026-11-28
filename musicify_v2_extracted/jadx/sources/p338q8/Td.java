package p338q8;

import I2.e;
import U8.b;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Td extends AbstractC5852d2 implements b.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final LinearLayout f71196c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final b f71197d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f71198e0;

    /* JADX WARN: Illegal instructions before constructor call */
    public Td(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        super(fVar, view, (CustomImageView) objArrC[2], (CustomTextView) objArrC[3]);
        this.f71198e0 = -1L;
        ((RelativeLayout) objArrC[0]).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrC[1];
        this.f71196c0 = linearLayout;
        linearLayout.setTag(null);
        this.f72107X.setTag(null);
        this.f72108Y.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71197d0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71198e0 |= 1;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f71198e0 |= 8;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f72110a0;
        int i11 = this.f72111b0;
        CollectionItemView collectionItemView = this.f72109Z;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f72110a0 = (R0) obj;
            synchronized (this) {
                this.f71198e0 |= 2;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f72111b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71198e0 |= 4;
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
        this.f72109Z = collectionItemView;
        synchronized (this) {
            this.f71198e0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String imageUrl;
        String string;
        synchronized (this) {
            j10 = this.f71198e0;
            this.f71198e0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72109Z;
        long j11 = 25 & j10;
        String str = null;
        if (j11 != 0) {
            if ((j10 & 17) != 0) {
                string = this.f72108Y.getResources().getString(R.string.social_connect_with, collectionItemView != null ? collectionItemView.getTitle() : null);
            } else {
                string = null;
            }
            imageUrl = collectionItemView != null ? collectionItemView.getImageUrl() : null;
            str = string;
        } else {
            imageUrl = null;
        }
        if ((16 & j10) != 0) {
            this.f71196c0.setOnClickListener(this.f71197d0);
        }
        if (j11 != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f72107X, imageUrl, null, null, null, null, null, null, 0.0f, null);
        }
        if ((j10 & 17) != 0) {
            e.a(this.f72108Y, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71198e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71198e0 = 16L;
        }
        b0();
    }
}
