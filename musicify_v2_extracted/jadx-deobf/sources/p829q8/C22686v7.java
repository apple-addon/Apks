package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2173a;
import p173I2.C2177e;
import p427U8.C6668a;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.v7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22686v7 extends AbstractC22669u7 implements ViewOnLongClickListenerC6670c.a, C6668a.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: m0 */
    public static final SparseIntArray f75400m0;

    /* JADX INFO: renamed from: f0 */
    public final FrameLayout f75401f0;

    /* JADX INFO: renamed from: g0 */
    public final CustomTextView f75402g0;

    /* JADX INFO: renamed from: h0 */
    public final CustomTextView f75403h0;

    /* JADX INFO: renamed from: i0 */
    public final ViewOnLongClickListenerC6670c f75404i0;

    /* JADX INFO: renamed from: j0 */
    public final C6668a f75405j0;

    /* JADX INFO: renamed from: k0 */
    public final ViewOnClickListenerC6669b f75406k0;

    /* JADX INFO: renamed from: l0 */
    public long f75407l0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75400m0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 5);
        sparseIntArray.put(R.id.text_layout, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22686v7(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, f75400m0);
        View view2 = (View) objArrM11671C[5];
        CustomCheckBox customCheckBox = (CustomCheckBox) objArrM11671C[1];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
        super(interfaceC8877f, view, view2, customCheckBox, customImageView);
        this.f75407l0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f75328X.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f75401f0 = frameLayout;
        frameLayout.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[3];
        this.f75402g0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[4];
        this.f75403h0 = customTextView2;
        customTextView2.setTag(null);
        ((CustomImageView) this.f75334d0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f75404i0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f75405j0 = new C6668a(this, 3);
        this.f75406k0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f75407l0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f75407l0 |= 128;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f75407l0 |= 256;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f75407l0 |= 512;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f75331a0;
        int i11 = this.f75332b0;
        CollectionItemView collectionItemView = this.f75329Y;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f75331a0;
        int i10 = this.f75332b0;
        CollectionItemView collectionItemView = this.f75329Y;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // p427U8.C6668a.a
    /* JADX INFO: renamed from: i */
    public final void mo9029i(int i10, CompoundButton compoundButton, boolean z10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f75331a0;
        int i11 = this.f75332b0;
        CollectionItemView collectionItemView = this.f75329Y;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2727e(compoundButton, z10, collectionItemView, i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (13 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (336 == i10) {
            this.f75332b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f75407l0 |= 8;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (45 == i10) {
            this.f75335e0 = (InterfaceC22696w0) obj;
            return true;
        }
        if (233 == i10) {
            this.f75330Z = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75407l0 |= 32;
            }
            notifyPropertyChanged(C13449BR.isItemSelected);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f75329Y = collectionItemView;
            synchronized (this) {
                this.f75407l0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f75331a0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f75407l0 |= 64;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int iM28653I;
        boolean zIsExplicit;
        String str;
        String title;
        synchronized (this) {
            j10 = this.f75407l0;
            this.f75407l0 = 0L;
        }
        boolean z10 = this.f75330Z;
        CollectionItemView collectionItemView = this.f75329Y;
        long j11 = 1056 & j10;
        String imageUrl = null;
        if ((1921 & j10) != 0) {
            iM28653I = (j10 & 1025) != 0 ? C22014I8.m28653I(collectionItemView) : 0;
            if ((j10 & 1793) == 0 || collectionItemView == null) {
                zIsExplicit = false;
                title = null;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            if ((j10 & 1153) != 0 && collectionItemView != null) {
                imageUrl = collectionItemView.getImageUrl();
            }
            String str2 = title;
            str = imageUrl;
            imageUrl = str2;
        } else {
            iM28653I = 0;
            zIsExplicit = false;
            str = null;
        }
        if (j11 != 0) {
            C2173a.m3547a(this.f75328X, z10);
        }
        if ((j10 & 1024) != 0) {
            this.f75328X.setOnCheckedChangeListener(this.f75405j0);
            this.f75401f0.setOnClickListener(this.f75406k0);
            this.f75401f0.setOnLongClickListener(this.f75404i0);
        }
        if ((1025 & j10) != 0) {
            this.f75402g0.setMaxLines(iM28653I);
            C21972G0.m28632w(this.f75402g0, collectionItemView);
            ((InterfaceC22696w0) this.f75335e0).mo11711p().mo15909s(this.f75402g0, collectionItemView);
            C21972G0.m28629t(this.f75402g0, collectionItemView);
            ((InterfaceC22696w0) this.f75335e0).mo11711p().m28829H(this.f75403h0, collectionItemView);
            C21972G0.m28629t(this.f75403h0, collectionItemView);
            ((InterfaceC22696w0) this.f75335e0).mo11711p().mo24262m(this.f75403h0, collectionItemView);
            ((InterfaceC22696w0) this.f75335e0).mo11711p().mo18848d(this.f75403h0, collectionItemView, false);
        }
        if ((1281 & j10) != 0) {
            C2177e.m3548a(this.f75402g0, imageUrl);
        }
        if ((j10 & 1793) != 0) {
            C22193T1.m28764b(this.f75402g0, zIsExplicit, imageUrl);
        }
        if ((j10 & 1153) != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f75335e0, (CustomImageView) this.f75334d0, str, collectionItemView, null, null, null, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75407l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75407l0 = 1024L;
        }
        m11684b0();
    }
}
