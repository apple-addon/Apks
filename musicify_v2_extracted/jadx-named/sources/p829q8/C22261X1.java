package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.card.MaterialCardView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.X1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22261X1 extends AbstractC22244W1 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: l0 */
    public static final SparseIntArray f73190l0;

    /* JADX INFO: renamed from: i0 */
    public final ViewOnClickListenerC6669b f73191i0;

    /* JADX INFO: renamed from: j0 */
    public final ViewOnClickListenerC6669b f73192j0;

    /* JADX INFO: renamed from: k0 */
    public long f73193k0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73190l0 = sparseIntArray;
        sparseIntArray.put(R.id.banner_content, 5);
        sparseIntArray.put(R.id.top_guide, 6);
        sparseIntArray.put(R.id.bottom_guide, 7);
        sparseIntArray.put(R.id.start_guide, 8);
        sparseIntArray.put(R.id.end_guide, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22261X1(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 10, null, f73190l0);
        MaterialCardView materialCardView = (MaterialCardView) objArrM11671C[0];
        ImageView imageView = (ImageView) objArrM11671C[4];
        CustomTextView customTextView = (CustomTextView) objArrM11671C[3];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[2];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[1];
        super(interfaceC8877f, view, materialCardView, imageView, customTextView, customTextView2, customTextView3);
        this.f73193k0 = -1L;
        this.f73113X.setTag(null);
        this.f73114Y.setTag(null);
        this.f73115Z.setTag(null);
        this.f73116a0.setTag(null);
        this.f73117b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73191i0 = new ViewOnClickListenerC6669b(this, 1);
        this.f73192j0 = new ViewOnClickListenerC6669b(this, 2);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        View.OnClickListener onClickListener;
        if (i10 != 1) {
            if (i10 == 2 && (onClickListener = this.f73123h0) != null) {
                onClickListener.onClick(view);
                return;
            }
            return;
        }
        View.OnClickListener onClickListener2 = this.f73122g0;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (180 == i10) {
            mo28820r0(((Float) obj).floatValue());
            return true;
        }
        if (112 == i10) {
            mo28819q0((View.OnClickListener) obj);
            return true;
        }
        if (12 == i10) {
            mo28818p0((String) obj);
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
        mo28817o0((View.OnClickListener) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f73193k0;
            this.f73193k0 = 0L;
        }
        float f10 = this.f73118c0;
        String str = this.f73121f0;
        String str2 = this.f73119d0;
        String str3 = this.f73120e0;
        long j11 = 68 & j10;
        long j12 = 72 & j10;
        long j13 = 80 & j10;
        if ((65 & j10) != 0) {
            C22014I8.m28656z(this.f73113X, f10);
            C22014I8.m28655y(this.f73113X, f10);
        }
        if ((j10 & 64) != 0) {
            this.f73114Y.setOnClickListener(this.f73192j0);
            this.f73115Z.setOnClickListener(this.f73191i0);
        }
        if (j11 != 0) {
            C2177e.m3548a(this.f73115Z, str);
        }
        if (j13 != 0) {
            C2177e.m3548a(this.f73116a0, str3);
        }
        if (j12 != 0) {
            C2177e.m3548a(this.f73117b0, str2);
        }
    }

    @Override // p829q8.AbstractC22244W1
    /* JADX INFO: renamed from: o0 */
    public final void mo28817o0(View.OnClickListener onClickListener) {
        this.f73122g0 = onClickListener;
        synchronized (this) {
            this.f73193k0 |= 32;
        }
        notifyPropertyChanged(8);
        m11684b0();
    }

    @Override // p829q8.AbstractC22244W1
    /* JADX INFO: renamed from: p0 */
    public final void mo28818p0(String str) {
        this.f73121f0 = str;
        synchronized (this) {
            this.f73193k0 |= 4;
        }
        notifyPropertyChanged(12);
        m11684b0();
    }

    @Override // p829q8.AbstractC22244W1
    /* JADX INFO: renamed from: q0 */
    public final void mo28819q0(View.OnClickListener onClickListener) {
        this.f73123h0 = onClickListener;
        synchronized (this) {
            this.f73193k0 |= 2;
        }
        notifyPropertyChanged(112);
        m11684b0();
    }

    @Override // p829q8.AbstractC22244W1
    /* JADX INFO: renamed from: r0 */
    public final void mo28820r0(float f10) {
        this.f73118c0 = f10;
        synchronized (this) {
            this.f73193k0 |= 1;
        }
        notifyPropertyChanged(C13449BR.horizontalMargin);
        m11684b0();
    }

    @Override // p829q8.AbstractC22244W1
    public final void setDescription(String str) {
        this.f73120e0 = str;
        synchronized (this) {
            this.f73193k0 |= 16;
        }
        notifyPropertyChanged(108);
        m11684b0();
    }

    @Override // p829q8.AbstractC22244W1
    public final void setTitle(String str) {
        this.f73119d0 = str;
        synchronized (this) {
            this.f73193k0 |= 8;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73193k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73193k0 = 64L;
        }
        m11684b0();
    }
}
