package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.C9447p;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13655e1;
import p173I2.C2177e;
import p427U8.ViewOnTouchListenerC6671d;
import p709j7.EnumC19326a;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: q8.Ed */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21951Ed extends AbstractC21934Dd implements ViewOnTouchListenerC6671d.a {

    /* JADX INFO: renamed from: p0 */
    public static final SparseIntArray f71587p0;

    /* JADX INFO: renamed from: n0 */
    public final ViewOnTouchListenerC6671d f71588n0;

    /* JADX INFO: renamed from: o0 */
    public long f71589o0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71587p0 = sparseIntArray;
        sparseIntArray.put(R.id.badge_artworkarea, 7);
        sparseIntArray.put(R.id.begin_barrier, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21951Ed(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 9, null, f71587p0);
        super(interfaceC8877f, view, (CustomImageView) objArrM11671C[1], (ImageView) objArrM11671C[6], (CustomTextView) objArrM11671C[5], (CustomTextView) objArrM11671C[4], (CustomImageView) objArrM11671C[3], (Monogram) objArrM11671C[2], (ConstraintLayout) objArrM11671C[0]);
        this.f71589o0 = -1L;
        this.f71508X.setTag(null);
        this.f71509Y.setTag(null);
        this.f71510Z.setTag(null);
        this.f71511a0.setTag(null);
        this.f71512b0.setTag(null);
        this.f71513c0.setTag(null);
        this.f71514d0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71588n0 = new ViewOnTouchListenerC6671d(this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // p427U8.ViewOnTouchListenerC6671d.a
    /* JADX INFO: renamed from: h */
    public final boolean mo9032h(View view, MotionEvent motionEvent) {
        C13655e1 c13655e1 = this.f71516f0;
        if (c13655e1 == null || c13655e1.f47673W == null || motionEvent.getActionMasked() != 0) {
            return false;
        }
        C9447p c9447p = c13655e1.f47673W;
        RecyclerView recyclerView = c13655e1.f47671U;
        View viewM13447F = recyclerView.m13447F(view);
        c9447p.m13762t(viewM13447F == null ? null : recyclerView.m13453N(viewM13447F));
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (223 == i10) {
            mo28592q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (350 == i10) {
            mo28594s0((C25744w) obj);
            return true;
        }
        if (26 == i10) {
            setArtworkBGColor((String) obj);
            return true;
        }
        if (29 == i10) {
            setArtworkUrl((String) obj);
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (121 == i10) {
            setEditable(((Boolean) obj).booleanValue());
            return true;
        }
        if (43 == i10) {
            mo28590o0((String) obj);
            return true;
        }
        if (342 == i10) {
            mo28593r0((String) obj);
            return true;
        }
        if (213 != i10) {
            if (95 != i10) {
                return false;
            }
            mo28591p0((C13655e1) obj);
            return true;
        }
        this.f71521k0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f71589o0 |= 256;
        }
        notifyPropertyChanged(C13449BR.isDarkBackground);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0078 A[PHI: r2
      0x0078: PHI (r2v1 long) = (r2v0 long), (r2v35 long) binds: [B:24:0x0065, B:30:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x0104 A[PHI: r2
      0x0104: PHI (r2v5 long) = (r2v4 long), (r2v26 long) binds: [B:68:0x00ea, B:77:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        CharSequence charSequence;
        CharSequence charSequence2;
        String str;
        int i10;
        int i11;
        boolean z10;
        int iM11677p;
        int i12;
        String str2;
        String str3;
        int i13;
        int i14;
        int i15;
        int i16;
        ConstraintLayout constraintLayout;
        int i17;
        synchronized (this) {
            j10 = this.f71589o0;
            this.f71589o0 = 0L;
        }
        boolean z11 = this.f71523m0;
        C25744w c25744w = this.f71515e0;
        String str4 = this.f71520j0;
        String str5 = this.f71518h0;
        boolean z12 = this.f71517g0;
        String str6 = this.f71519i0;
        String str7 = this.f71522l0;
        boolean z13 = this.f71521k0;
        if ((j10 & 1027) != 0) {
            C25746y c25746y = c25744w != null ? c25744w.f88928d : null;
            CharSequence charSequence3 = c25746y != null ? c25746y.f89110a : null;
            long j12 = j10 & 1026;
            j11 = 0;
            String string = j12 != 0 ? this.f71509Y.getResources().getString(R.string.ax_drag_instructions_with_title, charSequence3) : null;
            if (j12 == 0 || c25746y == null) {
                str = string;
                charSequence2 = charSequence3;
                charSequence = null;
            } else {
                CharSequence charSequence4 = c25746y.f89111b;
                str = string;
                charSequence2 = charSequence3;
                charSequence = charSequence4;
            }
        } else {
            j11 = 0;
            charSequence = null;
            charSequence2 = null;
            str = null;
        }
        long j13 = j10 & 1056;
        int i18 = 0;
        if (j13 == j11) {
            i10 = 0;
        } else {
            if (j13 != j11) {
                j10 |= z12 ? 4096L : 2048L;
            }
            if (z12) {
                i10 = 0;
            } else {
                i10 = 4;
            }
        }
        long j14 = j10 & 1216;
        if (j14 != j11) {
            z10 = str6 == null;
            if (j14 != j11) {
                j10 = z10 ? j10 | 65536 : j10 | 32768;
            }
            if ((j10 & 1088) != j11) {
                j10 |= z10 ? 1048576L : 524288L;
            }
            i11 = ((j10 & 1088) == j11 || !z10) ? 0 : 8;
        } else {
            i11 = 0;
            z10 = false;
        }
        long j15 = j10 & 1280;
        if (j15 != j11) {
            if (j15 != j11) {
                j10 |= z13 ? 16384L : 8192L;
            }
            if (z13) {
                constraintLayout = this.f71514d0;
                i17 = R.color.black_alpha_14;
            } else {
                constraintLayout = this.f71514d0;
                i17 = R.color.queue_bg;
            }
            iM11677p = ViewDataBinding.m11677p(constraintLayout, i17);
        } else {
            iM11677p = 0;
        }
        long j16 = j10 & 65536;
        if (j16 == j11) {
            i12 = 0;
        } else {
            boolean z14 = str7 == null;
            if (j16 != j11) {
                j10 |= z14 ? 262144L : 131072L;
            }
            if (z14) {
                i12 = 8;
            } else {
                i12 = 0;
            }
        }
        long j17 = j10 & 1216;
        if (j17 != j11) {
            i18 = z10 ? i12 : 8;
        }
        if ((j10 & 1028) != j11) {
            this.f71508X.setBackgroundColor(str4);
        }
        if ((j10 & 1032) != j11) {
            str2 = str6;
            i13 = iM11677p;
            i14 = i11;
            i15 = i18;
            i16 = 4;
            str3 = str7;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f71508X, str5, null, null, null, null, null, null, 0.0f, null);
        } else {
            str2 = str6;
            str3 = str7;
            i13 = iM11677p;
            i14 = i11;
            i15 = i18;
            i16 = 4;
        }
        if ((j10 & 1026) != j11) {
            if (ViewDataBinding.f31006L >= i16) {
                this.f71509Y.setContentDescription(str);
            }
            C2177e.m3548a(this.f71510Z, charSequence);
            C2177e.m3548a(this.f71511a0, charSequence2);
        }
        if ((j10 & 1056) != j11) {
            this.f71509Y.setVisibility(i10);
        }
        if ((j10 & 1024) != j11) {
            this.f71509Y.setOnTouchListener(this.f71588n0);
        }
        if ((j10 & 1027) != j11) {
            C22193T1.m28764b(this.f71511a0, z11, charSequence2);
        }
        if ((j10 & 1088) != j11) {
            this.f71512b0.setVisibility(i14);
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f71512b0, str2, null, null, false, EnumC19326a.SQUARE_CENTER_CROP, EnumC12444i0.CIRCLE, null, 37, false);
        }
        if (j17 != j11) {
            this.f71513c0.setVisibility(i15);
        }
        if ((j10 & 1152) != j11) {
            this.f71513c0.setUserName(str3);
        }
        if ((j10 & 1280) != j11) {
            this.f71514d0.setBackground(new ColorDrawable(i13));
        }
    }

    @Override // p829q8.AbstractC21934Dd
    /* JADX INFO: renamed from: o0 */
    public final void mo28590o0(String str) {
        this.f71519i0 = str;
        synchronized (this) {
            this.f71589o0 |= 64;
        }
        notifyPropertyChanged(43);
        m11684b0();
    }

    @Override // p829q8.AbstractC21934Dd
    /* JADX INFO: renamed from: p0 */
    public final void mo28591p0(C13655e1 c13655e1) {
        this.f71516f0 = c13655e1;
        synchronized (this) {
            this.f71589o0 |= 512;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC21934Dd
    /* JADX INFO: renamed from: q0 */
    public final void mo28592q0(boolean z10) {
        this.f71523m0 = z10;
        synchronized (this) {
            this.f71589o0 |= 1;
        }
        notifyPropertyChanged(C13449BR.isExplicit);
        m11684b0();
    }

    @Override // p829q8.AbstractC21934Dd
    /* JADX INFO: renamed from: r0 */
    public final void mo28593r0(String str) {
        this.f71522l0 = str;
        synchronized (this) {
            this.f71589o0 |= 128;
        }
        notifyPropertyChanged(C13449BR.profileUserName);
        m11684b0();
    }

    @Override // p829q8.AbstractC21934Dd
    /* JADX INFO: renamed from: s0 */
    public final void mo28594s0(C25744w c25744w) {
        this.f71515e0 = c25744w;
        synchronized (this) {
            this.f71589o0 |= 2;
        }
        notifyPropertyChanged(C13449BR.queueItem);
        m11684b0();
    }

    @Override // p829q8.AbstractC21934Dd
    public final void setArtworkBGColor(String str) {
        this.f71520j0 = str;
        synchronized (this) {
            this.f71589o0 |= 4;
        }
        notifyPropertyChanged(26);
        m11684b0();
    }

    @Override // p829q8.AbstractC21934Dd
    public final void setArtworkUrl(String str) {
        this.f71518h0 = str;
        synchronized (this) {
            this.f71589o0 |= 8;
        }
        notifyPropertyChanged(29);
        m11684b0();
    }

    @Override // p829q8.AbstractC21934Dd
    public final void setEditable(boolean z10) {
        this.f71517g0 = z10;
        synchronized (this) {
            this.f71589o0 |= 32;
        }
        notifyPropertyChanged(121);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71589o0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71589o0 = 1024L;
        }
        m11684b0();
    }
}
