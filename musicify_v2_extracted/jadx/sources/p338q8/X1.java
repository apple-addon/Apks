package p338q8;

import I2.e;
import U8.b;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X1 extends W1 implements b.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final SparseIntArray f71482l0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final b f71483i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final b f71484j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f71485k0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71482l0 = sparseIntArray;
        sparseIntArray.put(R.id.banner_content, 5);
        sparseIntArray.put(R.id.top_guide, 6);
        sparseIntArray.put(R.id.bottom_guide, 7);
        sparseIntArray.put(R.id.start_guide, 8);
        sparseIntArray.put(R.id.end_guide, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public X1(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 10, null, f71482l0);
        MaterialCardView materialCardView = (MaterialCardView) objArrC[0];
        ImageView imageView = (ImageView) objArrC[4];
        CustomTextView customTextView = (CustomTextView) objArrC[3];
        CustomTextView customTextView2 = (CustomTextView) objArrC[2];
        CustomTextView customTextView3 = (CustomTextView) objArrC[1];
        super(fVar, view, materialCardView, imageView, customTextView, customTextView2, customTextView3);
        this.f71485k0 = -1L;
        this.f71405X.setTag(null);
        this.f71406Y.setTag(null);
        this.f71407Z.setTag(null);
        this.f71408a0.setTag(null);
        this.f71409b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71483i0 = new b(this, 1);
        this.f71484j0 = new b(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        View.OnClickListener onClickListener;
        if (i10 != 1) {
            if (i10 == 2 && (onClickListener = this.f71415h0) != null) {
                onClickListener.onClick(view);
                return;
            }
            return;
        }
        View.OnClickListener onClickListener2 = this.f71414g0;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (180 == i10) {
            r0(((Float) obj).floatValue());
            return true;
        }
        if (112 == i10) {
            q0((View.OnClickListener) obj);
            return true;
        }
        if (12 == i10) {
            p0((String) obj);
            return true;
        }
        if (441 == i10) {
            setTitle((String) obj);
            return true;
        }
        if (108 == i10) {
            setDescription((String) obj);
            return true;
        }
        if (8 != i10) {
            return false;
        }
        o0((View.OnClickListener) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71485k0;
            this.f71485k0 = 0L;
        }
        float f10 = this.f71410c0;
        String str = this.f71413f0;
        String str2 = this.f71411d0;
        String str3 = this.f71412e0;
        long j11 = 68 & j10;
        long j12 = 72 & j10;
        long j13 = 80 & j10;
        if ((65 & j10) != 0) {
            I8.z(this.f71405X, f10);
            I8.y(this.f71405X, f10);
        }
        if ((j10 & 64) != 0) {
            this.f71406Y.setOnClickListener(this.f71484j0);
            this.f71407Z.setOnClickListener(this.f71483i0);
        }
        if (j11 != 0) {
            e.a(this.f71407Z, str);
        }
        if (j13 != 0) {
            e.a(this.f71408a0, str3);
        }
        if (j12 != 0) {
            e.a(this.f71409b0, str2);
        }
    }

    @Override // p338q8.W1
    public final void o0(View.OnClickListener onClickListener) {
        this.f71414g0 = onClickListener;
        synchronized (this) {
            this.f71485k0 |= 32;
        }
        notifyPropertyChanged(8);
        b0();
    }

    @Override // p338q8.W1
    public final void p0(String str) {
        this.f71413f0 = str;
        synchronized (this) {
            this.f71485k0 |= 4;
        }
        notifyPropertyChanged(12);
        b0();
    }

    @Override // p338q8.W1
    public final void q0(View.OnClickListener onClickListener) {
        this.f71415h0 = onClickListener;
        synchronized (this) {
            this.f71485k0 |= 2;
        }
        notifyPropertyChanged(112);
        b0();
    }

    @Override // p338q8.W1
    public final void r0(float f10) {
        this.f71410c0 = f10;
        synchronized (this) {
            this.f71485k0 |= 1;
        }
        notifyPropertyChanged(BR.horizontalMargin);
        b0();
    }

    @Override // p338q8.W1
    public final void setDescription(String str) {
        this.f71412e0 = str;
        synchronized (this) {
            this.f71485k0 |= 16;
        }
        notifyPropertyChanged(108);
        b0();
    }

    @Override // p338q8.W1
    public final void setTitle(String str) {
        this.f71411d0 = str;
        synchronized (this) {
            this.f71485k0 |= 8;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71485k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71485k0 = 64L;
        }
        b0();
    }
}
