package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Za */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22304Za extends AbstractC22287Ya {

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f73441Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f73442a0;

    /* JADX INFO: renamed from: b0 */
    public final Space f73443b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f73444c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f73445d0;

    /* JADX INFO: renamed from: e0 */
    public final Space f73446e0;

    /* JADX INFO: renamed from: f0 */
    public final CustomTextView f73447f0;

    /* JADX INFO: renamed from: g0 */
    public final CustomTextView f73448g0;

    /* JADX INFO: renamed from: h0 */
    public long f73449h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22304Za(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 9, null, null);
        this.f73449h0 = -1L;
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[1];
        this.f73441Z = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[2];
        this.f73442a0 = customTextView2;
        customTextView2.setTag(null);
        Space space = (Space) objArrM11671C[3];
        this.f73443b0 = space;
        space.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[4];
        this.f73444c0 = customTextView3;
        customTextView3.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[5];
        this.f73445d0 = customTextView4;
        customTextView4.setTag(null);
        Space space2 = (Space) objArrM11671C[6];
        this.f73446e0 = space2;
        space2.setTag(null);
        CustomTextView customTextView5 = (CustomTextView) objArrM11671C[7];
        this.f73447f0 = customTextView5;
        customTextView5.setTag(null);
        CustomTextView customTextView6 = (CustomTextView) objArrM11671C[8];
        this.f73448g0 = customTextView6;
        customTextView6.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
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
            this.f73449h0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 == i10) {
            mo28848o0((CollectionItemView) obj);
            return true;
        }
        if (170 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (95 == i10) {
            this.f73355Y = (InterfaceC11571R0) obj;
            return true;
        }
        if (174 != i10) {
            return false;
        }
        ((Boolean) obj).getClass();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        String str;
        String str2;
        String contentTitle3;
        String contentTitle2;
        String contentBody2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        String contentBody3;
        String contentTitle1;
        synchronized (this) {
            j10 = this.f73449h0;
            this.f73449h0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73354X;
        long j12 = j10 & 33;
        String contentBody1 = null;
        int i15 = 0;
        if (j12 != 0) {
            if (collectionItemView != null) {
                contentBody1 = collectionItemView.getContentBody1();
                contentTitle1 = collectionItemView.getContentTitle1();
                contentTitle3 = collectionItemView.getContentTitle3();
                contentTitle2 = collectionItemView.getContentTitle2();
                contentBody2 = collectionItemView.getContentBody2();
                contentBody3 = collectionItemView.getContentBody3();
            } else {
                contentBody3 = null;
                contentTitle1 = null;
                contentTitle3 = null;
                contentTitle2 = null;
                contentBody2 = null;
            }
            boolean z10 = contentBody1 != null;
            boolean z11 = contentTitle1 != null;
            boolean z12 = contentTitle3 != null;
            boolean z13 = contentTitle2 != null;
            boolean z14 = contentBody2 != null;
            boolean z15 = contentBody3 != null;
            if (j12 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
            if ((j10 & 33) != 0) {
                j10 |= z11 ? 512L : 256L;
            }
            if ((j10 & 33) != 0) {
                j10 |= z12 ? 131072L : 65536L;
            }
            if ((j10 & 33) != 0) {
                j10 |= z13 ? 8192L : 4096L;
            }
            if ((j10 & 33) != 0) {
                j10 |= z14 ? 2048L : 1024L;
            }
            if ((j10 & 33) != 0) {
                j10 |= z15 ? 32768L : 16384L;
            }
            int i16 = z10 ? 0 : 8;
            int i17 = z11 ? 0 : 8;
            int i18 = z12 ? 0 : 8;
            int i19 = z13 ? 0 : 8;
            int i20 = z14 ? 0 : 8;
            i15 = z15 ? 0 : 8;
            str2 = contentBody3;
            str = contentBody1;
            contentBody1 = contentTitle1;
            i13 = i16;
            i14 = i19;
            i12 = i15;
            i15 = i17;
            i11 = i18;
            i10 = i20;
            j11 = 33;
        } else {
            j11 = 33;
            str = null;
            str2 = null;
            contentTitle3 = null;
            contentTitle2 = null;
            contentBody2 = null;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        if ((j10 & j11) != 0) {
            C2177e.m3548a(this.f73441Z, contentBody1);
            this.f73441Z.setVisibility(i15);
            C2177e.m3548a(this.f73442a0, str);
            this.f73442a0.setVisibility(i13);
            this.f73443b0.setVisibility(i14);
            C2177e.m3548a(this.f73444c0, contentTitle2);
            this.f73444c0.setVisibility(i14);
            C2177e.m3548a(this.f73445d0, contentBody2);
            this.f73445d0.setVisibility(i10);
            this.f73446e0.setVisibility(i11);
            C2177e.m3548a(this.f73447f0, contentTitle3);
            this.f73447f0.setVisibility(i11);
            C2177e.m3548a(this.f73448g0, str2);
            this.f73448g0.setVisibility(i12);
        }
    }

    @Override // p829q8.AbstractC22287Ya
    /* JADX INFO: renamed from: o0 */
    public final void mo28848o0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f73354X = collectionItemView;
        synchronized (this) {
            this.f73449h0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22287Ya
    /* JADX INFO: renamed from: p0 */
    public final void mo28849p0(InterfaceC11571R0 interfaceC11571R0) {
        this.f73355Y = interfaceC11571R0;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73449h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73449h0 = 32L;
        }
        m11684b0();
    }
}
