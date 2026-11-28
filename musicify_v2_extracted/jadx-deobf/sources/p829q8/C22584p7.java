package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.p7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22584p7 extends AbstractC22567o7 implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: i0 */
    public static final SparseIntArray f74895i0;

    /* JADX INFO: renamed from: b0 */
    public final RelativeLayout f74896b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomImageView f74897c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f74898d0;

    /* JADX INFO: renamed from: e0 */
    public final CustomTextView f74899e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnLongClickListenerC6670c f74900f0;

    /* JADX INFO: renamed from: g0 */
    public final ViewOnClickListenerC6669b f74901g0;

    /* JADX INFO: renamed from: h0 */
    public long f74902h0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74895i0 = sparseIntArray;
        sparseIntArray.put(R.id.list_profile_icon, 4);
        sparseIntArray.put(R.id.list_titlelayout, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22584p7(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, f74895i0);
        this.f74902h0 = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C[0];
        this.f74896b0 = relativeLayout;
        relativeLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        this.f74897c0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f74898d0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        this.f74899e0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74900f0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f74901g0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f74902h0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f74902h0 |= 16;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f74902h0 |= 32;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f74902h0 |= 64;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74831Y;
        int i11 = this.f74832Z;
        CollectionItemView collectionItemView = this.f74830X;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74831Y;
        int i10 = this.f74832Z;
        CollectionItemView collectionItemView = this.f74830X;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f74832Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74902h0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f74831Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f74902h0 |= 4;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (45 == i10) {
            this.f74833a0 = (InterfaceC22696w0) obj;
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f74830X = collectionItemView;
        synchronized (this) {
            this.f74902h0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String str;
        boolean z10;
        synchronized (this) {
            j10 = this.f74902h0;
            this.f74902h0 = 0L;
        }
        CollectionItemView collectionItemView = this.f74830X;
        String title = null;
        boolean zIsExplicit = false;
        if ((241 & j10) != 0) {
            String imageUrl = ((j10 & 145) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            if ((j10 & 225) != 0 && collectionItemView != null) {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            String str2 = title;
            title = imageUrl;
            str = str2;
        } else {
            str = null;
        }
        if ((128 & j10) != 0) {
            this.f74896b0.setOnClickListener(this.f74901g0);
            this.f74896b0.setOnLongClickListener(this.f74900f0);
        }
        if ((145 & j10) != 0) {
            z10 = zIsExplicit;
            C21972G0.m28622m((InterfaceC22696w0) this.f74833a0, this.f74897c0, title, collectionItemView, null, EnumC12444i0.CIRCLE, null, null, null, 0.0f, null);
        } else {
            z10 = zIsExplicit;
        }
        if ((161 & j10) != r4) {
            C2177e.m3548a(this.f74898d0, str);
        }
        if ((129 & j10) != r4) {
            C21972G0.m28632w(this.f74898d0, collectionItemView);
            C21972G0.m28629t(this.f74898d0, collectionItemView);
            C21972G0.m28629t(this.f74899e0, collectionItemView);
        }
        if ((j10 & 225) != 0) {
            C22193T1.m28764b(this.f74898d0, z10, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74902h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74902h0 = 128L;
        }
        m11684b0();
    }
}
