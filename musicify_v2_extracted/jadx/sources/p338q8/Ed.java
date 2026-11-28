package p338q8;

import I2.e;
import U8.d;
import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.e1;
import p199j7.a;
import p509z3.C7059w;
import p509z3.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ed extends Dd implements d.a {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final SparseIntArray f69879p0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final d f69880n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f69881o0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69879p0 = sparseIntArray;
        sparseIntArray.put(R.id.badge_artworkarea, 7);
        sparseIntArray.put(R.id.begin_barrier, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Ed(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 9, null, f69879p0);
        super(fVar, view, (CustomImageView) objArrC[1], (ImageView) objArrC[6], (CustomTextView) objArrC[5], (CustomTextView) objArrC[4], (CustomImageView) objArrC[3], (Monogram) objArrC[2], (ConstraintLayout) objArrC[0]);
        this.f69881o0 = -1L;
        this.f69800X.setTag(null);
        this.f69801Y.setTag(null);
        this.f69802Z.setTag(null);
        this.f69803a0.setTag(null);
        this.f69804b0.setTag(null);
        this.f69805c0.setTag(null);
        this.f69806d0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f69880n0 = new d(this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // U8.d.a
    public final boolean h(View view, MotionEvent motionEvent) {
        e1 e1Var = this.f69808f0;
        if (e1Var == null || e1Var.f46402W == null || motionEvent.getActionMasked() != 0) {
            return false;
        }
        p pVar = e1Var.f46402W;
        RecyclerView recyclerView = e1Var.f46400U;
        View viewF = recyclerView.F(view);
        pVar.t(viewF == null ? null : recyclerView.N(viewF));
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (223 == i10) {
            q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (350 == i10) {
            s0((C7059w) obj);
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
            o0((String) obj);
            return true;
        }
        if (342 == i10) {
            r0((String) obj);
            return true;
        }
        if (213 != i10) {
            if (95 != i10) {
                return false;
            }
            p0((e1) obj);
            return true;
        }
        this.f69813k0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f69881o0 |= 256;
        }
        notifyPropertyChanged(BR.isDarkBackground);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0078 A[PHI: r2
      0x0078: PHI (r2v1 long) = (r2v0 long), (r2v35 long) binds: [B:24:0x0065, B:30:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x0104 A[PHI: r2
      0x0104: PHI (r2v5 long) = (r2v4 long), (r2v26 long) binds: [B:68:0x00ea, B:77:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        CharSequence charSequence;
        CharSequence charSequence2;
        String str;
        int i10;
        int i11;
        boolean z10;
        int iP;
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
            j10 = this.f69881o0;
            this.f69881o0 = 0L;
        }
        boolean z11 = this.f69815m0;
        C7059w c7059w = this.f69807e0;
        String str4 = this.f69812j0;
        String str5 = this.f69810h0;
        boolean z12 = this.f69809g0;
        String str6 = this.f69811i0;
        String str7 = this.f69814l0;
        boolean z13 = this.f69813k0;
        if ((j10 & 1027) != 0) {
            y yVar = c7059w != null ? c7059w.f86992d : null;
            CharSequence charSequence3 = yVar != null ? yVar.f87169a : null;
            long j12 = j10 & 1026;
            j11 = 0;
            String string = j12 != 0 ? this.f69801Y.getResources().getString(R.string.ax_drag_instructions_with_title, charSequence3) : null;
            if (j12 == 0 || yVar == null) {
                str = string;
                charSequence2 = charSequence3;
                charSequence = null;
            } else {
                CharSequence charSequence4 = yVar.f87170b;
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
                constraintLayout = this.f69806d0;
                i17 = R.color.black_alpha_14;
            } else {
                constraintLayout = this.f69806d0;
                i17 = R.color.queue_bg;
            }
            iP = ViewDataBinding.p(constraintLayout, i17);
        } else {
            iP = 0;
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
            this.f69800X.setBackgroundColor(str4);
        }
        if ((j10 & 1032) != j11) {
            str2 = str6;
            i13 = iP;
            i14 = i11;
            i15 = i18;
            i16 = 4;
            str3 = str7;
            G0.m((InterfaceC6171w0) this.f30570k, this.f69800X, str5, null, null, null, null, null, null, 0.0f, null);
        } else {
            str2 = str6;
            str3 = str7;
            i13 = iP;
            i14 = i11;
            i15 = i18;
            i16 = 4;
        }
        if ((j10 & 1026) != j11) {
            if (ViewDataBinding.f30553L >= i16) {
                this.f69801Y.setContentDescription(str);
            }
            e.a(this.f69802Z, charSequence);
            e.a(this.f69803a0, charSequence2);
        }
        if ((j10 & 1056) != j11) {
            this.f69801Y.setVisibility(i10);
        }
        if ((j10 & 1024) != j11) {
            this.f69801Y.setOnTouchListener(this.f69880n0);
        }
        if ((j10 & 1027) != j11) {
            T1.b(this.f69803a0, z11, charSequence2);
        }
        if ((j10 & 1088) != j11) {
            this.f69804b0.setVisibility(i14);
            G0.n((InterfaceC6171w0) this.f30570k, this.f69804b0, str2, null, null, false, a.SQUARE_CENTER_CROP, EnumC3607i0.CIRCLE, null, 37, false);
        }
        if (j17 != j11) {
            this.f69805c0.setVisibility(i15);
        }
        if ((j10 & 1152) != j11) {
            this.f69805c0.setUserName(str3);
        }
        if ((j10 & 1280) != j11) {
            this.f69806d0.setBackground(new ColorDrawable(i13));
        }
    }

    @Override // p338q8.Dd
    public final void o0(String str) {
        this.f69811i0 = str;
        synchronized (this) {
            this.f69881o0 |= 64;
        }
        notifyPropertyChanged(43);
        b0();
    }

    @Override // p338q8.Dd
    public final void p0(e1 e1Var) {
        this.f69808f0 = e1Var;
        synchronized (this) {
            this.f69881o0 |= 512;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.Dd
    public final void q0(boolean z10) {
        this.f69815m0 = z10;
        synchronized (this) {
            this.f69881o0 |= 1;
        }
        notifyPropertyChanged(BR.isExplicit);
        b0();
    }

    @Override // p338q8.Dd
    public final void r0(String str) {
        this.f69814l0 = str;
        synchronized (this) {
            this.f69881o0 |= 128;
        }
        notifyPropertyChanged(BR.profileUserName);
        b0();
    }

    @Override // p338q8.Dd
    public final void s0(C7059w c7059w) {
        this.f69807e0 = c7059w;
        synchronized (this) {
            this.f69881o0 |= 2;
        }
        notifyPropertyChanged(BR.queueItem);
        b0();
    }

    @Override // p338q8.Dd
    public final void setArtworkBGColor(String str) {
        this.f69812j0 = str;
        synchronized (this) {
            this.f69881o0 |= 4;
        }
        notifyPropertyChanged(26);
        b0();
    }

    @Override // p338q8.Dd
    public final void setArtworkUrl(String str) {
        this.f69810h0 = str;
        synchronized (this) {
            this.f69881o0 |= 8;
        }
        notifyPropertyChanged(29);
        b0();
    }

    @Override // p338q8.Dd
    public final void setEditable(boolean z10) {
        this.f69809g0 = z10;
        synchronized (this) {
            this.f69881o0 |= 32;
        }
        notifyPropertyChanged(121);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69881o0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69881o0 = 1024L;
        }
        b0();
    }
}
