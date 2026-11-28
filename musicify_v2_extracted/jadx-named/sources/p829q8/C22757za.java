package p829q8;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.za */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22757za extends AbstractC22740ya implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: l0 */
    public static final ViewDataBinding.C8869f f75760l0;

    /* JADX INFO: renamed from: i0 */
    public final ConstraintLayout f75761i0;

    /* JADX INFO: renamed from: j0 */
    public final ViewOnClickListenerC6669b f75762j0;

    /* JADX INFO: renamed from: k0 */
    public long f75763k0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(5);
        f75760l0 = c8869f;
        c8869f.m11700a(0, new String[]{"header_swiping_button_b"}, new int[]{4}, new int[]{R.layout.header_swiping_button_b});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22757za(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, f75760l0, null);
        super(interfaceC8877f, view, (AbstractC22372d7) objArrM11671C[4], (LinearLayoutCompat) objArrM11671C[1], (CustomTextView) objArrM11671C[3], (CustomTextView) objArrM11671C[2]);
        this.f75763k0 = -1L;
        AbstractC22372d7 abstractC22372d7 = this.f75654X;
        if (abstractC22372d7 != null) {
            abstractC22372d7.f31024l = this;
        }
        this.f75655Y.setTag(null);
        this.f75656Z.setTag(null);
        this.f75657a0.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[0];
        this.f75761i0 = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f75762j0 = new ViewOnClickListenerC6669b(this, 1);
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
            this.f75763k0 |= 1;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        View.OnClickListener onClickListener = this.f75662f0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (207 == i10) {
            this.f75660d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75763k0 |= 2;
            }
            notifyPropertyChanged(207);
            m11684b0();
            return true;
        }
        if (181 == i10) {
            this.f75661e0 = (Float) obj;
            synchronized (this) {
                this.f75763k0 |= 4;
            }
            notifyPropertyChanged(C13449BR.horizontalMarginOverride);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f75659c0 = (String) obj;
            synchronized (this) {
                this.f75763k0 |= 8;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (60 == i10) {
            this.f75664h0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f75763k0 |= 16;
            }
            notifyPropertyChanged(60);
            m11684b0();
            return true;
        }
        if (312 == i10) {
            this.f75662f0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f75763k0 |= 32;
            }
            notifyPropertyChanged(C13449BR.onHeaderClickListener);
            m11684b0();
            return true;
        }
        if (101 == i10) {
            this.f75663g0 = (String) obj;
            synchronized (this) {
                this.f75763k0 |= 64;
            }
            notifyPropertyChanged(101);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f75658b0 = (SpannableString) obj;
        synchronized (this) {
            this.f75763k0 |= 128;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c7 A[PHI: r2
      0x00c7: PHI (r2v4 long) = (r2v3 long), (r2v12 long) binds: [B:42:0x00ae, B:51:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float dimension;
        boolean z10;
        long j11;
        int i10;
        String string;
        int i11;
        float dimension2;
        Resources resources;
        int i12;
        synchronized (this) {
            j10 = this.f75763k0;
            this.f75763k0 = 0L;
        }
        boolean z11 = this.f75660d0;
        Float f10 = this.f75661e0;
        String str = this.f75659c0;
        int i13 = this.f75664h0;
        View.OnClickListener onClickListener = this.f75662f0;
        String str2 = this.f75663g0;
        SpannableString spannableString = this.f75658b0;
        long j12 = j10 & 258;
        if (j12 != 0) {
            if (j12 != 0) {
                j10 |= z11 ? 4096L : 2048L;
            }
            if (z11) {
                resources = this.f75761i0.getResources();
                i12 = R.dimen.listen_now_header_with_subtitle_margin_bottom;
            } else {
                resources = this.f75761i0.getResources();
                i12 = R.dimen.padding_14;
            }
            dimension = resources.getDimension(i12);
        } else {
            dimension = 0.0f;
        }
        long j13 = j10 & 260;
        int i14 = 0;
        if (j13 != 0) {
            z10 = f10 == null;
            if (j13 != 0) {
                j10 |= z10 ? 262144L : 131072L;
            }
        } else {
            z10 = false;
        }
        long j14 = j10 & 264;
        if (j14 != 0) {
            j11 = 258;
            string = this.f75656Z.getResources().getString(R.string.ax_section_subtitle_subheading, str);
            boolean zIsEmpty = TextUtils.isEmpty(str);
            if (j14 != 0) {
                j10 |= zIsEmpty ? 1024L : 512L;
            }
            i10 = zIsEmpty ? 8 : 0;
        } else {
            j11 = 258;
            i10 = 0;
            string = null;
        }
        long j15 = j10 & 288;
        if (j15 == 0) {
            i11 = 0;
        } else {
            boolean z12 = onClickListener == null;
            if (j15 != 0) {
                j10 |= z12 ? 65536L : 32768L;
            }
            if (z12) {
                i11 = 2;
            } else {
                i11 = 0;
            }
        }
        long j16 = j10 & 320;
        if (j16 != 0) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str2);
            if (j16 != 0) {
                j10 |= zIsEmpty2 ? 16384L : 8192L;
            }
            if (zIsEmpty2) {
                i14 = 8;
            }
        }
        int i15 = i14;
        long j17 = j10 & 384;
        String string2 = j17 != 0 ? this.f75657a0.getResources().getString(R.string.ax_section_title_heading, spannableString) : null;
        long j18 = j10 & 260;
        if (j18 != 0) {
            dimension2 = z10 ? this.f75761i0.getResources().getDimension(R.dimen.endMargin) : f10.floatValue();
        } else {
            dimension2 = 0.0f;
        }
        if ((j10 & 320) != 0) {
            this.f75654X.f31017d.setVisibility(i15);
            this.f75654X.mo28873q0(str2);
            this.f75654X.mo28871o0(str2);
        }
        if ((j10 & 272) != 0) {
            this.f75654X.mo28872p0(i13);
        }
        if ((j10 & 256) != 0) {
            this.f75654X.mo28874r0(Boolean.FALSE);
            this.f75655Y.setOnClickListener(this.f75762j0);
        }
        if ((j10 & 288) != 0 && ViewDataBinding.f31006L >= 16) {
            this.f75655Y.setImportantForAccessibility(i11);
        }
        if ((j10 & 264) != 0) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f75656Z.setContentDescription(string);
            }
            C2177e.m3548a(this.f75656Z, str);
            this.f75656Z.setVisibility(i10);
        }
        if (j17 != 0) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f75657a0.setContentDescription(string2);
            }
            C2177e.m3548a(this.f75657a0, spannableString);
        }
        if (j18 != 0) {
            C22014I8.m28656z(this.f75761i0, dimension2);
            C22014I8.m28655y(this.f75761i0, dimension2);
        }
        if ((j10 & j11) != 0) {
            C2178f.m3551c(this.f75761i0, dimension);
        }
        this.f75654X.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75763k0 != 0) {
                    return true;
                }
                return this.f75654X.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75763k0 = 256L;
        }
        this.f75654X.mo11697x();
        m11684b0();
    }
}
