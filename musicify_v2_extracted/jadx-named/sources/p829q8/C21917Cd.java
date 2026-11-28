package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.C9447p;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.C13655e1;
import p173I2.C2177e;
import p427U8.ViewOnTouchListenerC6671d;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: q8.Cd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21917Cd extends AbstractC21900Bd implements ViewOnTouchListenerC6671d.a {

    /* JADX INFO: renamed from: l0 */
    public static final SparseIntArray f71436l0;

    /* JADX INFO: renamed from: j0 */
    public final ViewOnTouchListenerC6671d f71437j0;

    /* JADX INFO: renamed from: k0 */
    public long f71438k0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71436l0 = sparseIntArray;
        sparseIntArray.put(R.id.begin_barrier, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21917Cd(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, f71436l0);
        super(interfaceC8877f, view, (CustomImageView) objArrM11671C[1], (ImageView) objArrM11671C[4], (CustomTextView) objArrM11671C[3], (CustomTextView) objArrM11671C[2], (ConstraintLayout) objArrM11671C[0]);
        this.f71438k0 = -1L;
        this.f71371X.setTag(null);
        this.f71372Y.setTag(null);
        this.f71373Z.setTag(null);
        this.f71374a0.setTag(null);
        this.f71375b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71437j0 = new ViewOnTouchListenerC6671d(this);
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
        C13655e1 c13655e1 = this.f71377d0;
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
        if (121 == i10) {
            setEditable(((Boolean) obj).booleanValue());
            return true;
        }
        if (223 == i10) {
            mo28580p0(((Boolean) obj).booleanValue());
            return true;
        }
        if (350 == i10) {
            mo28581q0((C25744w) obj);
            return true;
        }
        if (43 == i10) {
            return true;
        }
        if (342 == i10) {
            return true;
        }
        if (213 == i10) {
            this.f71381h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71438k0 |= 32;
            }
            notifyPropertyChanged(C13449BR.isDarkBackground);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            setArtworkBGColor((String) obj);
            return true;
        }
        if (95 == i10) {
            mo28579o0((C13655e1) obj);
            return true;
        }
        if (29 != i10) {
            return false;
        }
        setArtworkUrl((String) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f A[PHI: r2
      0x002f: PHI (r2v1 long) = (r2v0 long), (r2v7 long) binds: [B:7:0x001d, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        long j11;
        CharSequence charSequence;
        CharSequence charSequence2;
        String string;
        ConstraintLayout constraintLayout;
        int i11;
        Bundle bundle;
        synchronized (this) {
            j10 = this.f71438k0;
            this.f71438k0 = 0L;
        }
        boolean z10 = this.f71378e0;
        boolean z11 = this.f71382i0;
        C25744w c25744w = this.f71376c0;
        boolean z12 = this.f71381h0;
        String str = this.f71380g0;
        String str2 = this.f71379f0;
        long j12 = j10 & 513;
        int iM11677p = 0;
        if (j12 == 0) {
            i10 = 0;
        } else {
            if (j12 != 0) {
                j10 |= z10 ? 2048L : 1024L;
            }
            if (z10) {
                i10 = 0;
            } else {
                i10 = 4;
            }
        }
        CharSequence charSequence3 = null;
        float f10 = 0.0f;
        if ((j10 & 518) != 0) {
            C25746y c25746y = c25744w != null ? c25744w.f88928d : null;
            j11 = 0;
            charSequence = c25746y != null ? c25746y.f89110a : null;
            long j13 = j10 & 516;
            string = j13 != 0 ? this.f71372Y.getResources().getString(R.string.ax_drag_instructions_with_title, charSequence) : null;
            if (j13 != 0 && c25746y != null) {
                charSequence3 = c25746y.f89111b;
            }
            if (j13 != 0) {
                int i12 = C22014I8.f71867b;
                int i13 = (c25744w == null || (bundle = c25744w.f88928d.f89108J) == null) ? 0 : bundle.getInt(MediaSessionConstants.METADATA_KEY_MEDIA_ITEM_TYPE, 0);
                f10 = (i13 == 2 || i13 == 3 || i13 == 4 || i13 == 6) ? 1.7777778f : 1.0f;
            }
            charSequence2 = charSequence3;
        } else {
            j11 = 0;
            charSequence = null;
            charSequence2 = null;
            string = null;
        }
        float f11 = f10;
        long j14 = j10 & 544;
        if (j14 != j11) {
            if (j14 != j11) {
                j10 |= z12 ? 8192L : 4096L;
            }
            if (z12) {
                constraintLayout = this.f71375b0;
                i11 = R.color.black_alpha_14;
            } else {
                constraintLayout = this.f71375b0;
                i11 = R.color.queue_bg;
            }
            iM11677p = ViewDataBinding.m11677p(constraintLayout, i11);
        }
        int i14 = iM11677p;
        long j15 = 576 & j10;
        long j16 = 768 & j10;
        if ((j10 & 516) != j11) {
            this.f71371X.setAspectRatio(f11);
            C2177e.m3548a(this.f71373Z, charSequence2);
            C2177e.m3548a(this.f71374a0, charSequence);
            if (ViewDataBinding.f31006L >= 4) {
                this.f71372Y.setContentDescription(string);
            }
        }
        if (j15 != j11) {
            this.f71371X.setBackgroundColor(str);
        }
        if (j16 != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f71371X, str2, null, null, null, null, null, null, 0.0f, null);
        }
        if ((j10 & 513) != j11) {
            this.f71372Y.setVisibility(i10);
        }
        if ((512 & j10) != j11) {
            this.f71372Y.setOnTouchListener(this.f71437j0);
        }
        if ((j10 & 518) != j11) {
            C22193T1.m28764b(this.f71374a0, z11, charSequence);
        }
        if ((j10 & 544) != j11) {
            this.f71375b0.setBackground(new ColorDrawable(i14));
        }
    }

    @Override // p829q8.AbstractC21900Bd
    /* JADX INFO: renamed from: o0 */
    public final void mo28579o0(C13655e1 c13655e1) {
        this.f71377d0 = c13655e1;
        synchronized (this) {
            this.f71438k0 |= 128;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC21900Bd
    /* JADX INFO: renamed from: p0 */
    public final void mo28580p0(boolean z10) {
        this.f71382i0 = z10;
        synchronized (this) {
            this.f71438k0 |= 2;
        }
        notifyPropertyChanged(C13449BR.isExplicit);
        m11684b0();
    }

    @Override // p829q8.AbstractC21900Bd
    /* JADX INFO: renamed from: q0 */
    public final void mo28581q0(C25744w c25744w) {
        this.f71376c0 = c25744w;
        synchronized (this) {
            this.f71438k0 |= 4;
        }
        notifyPropertyChanged(C13449BR.queueItem);
        m11684b0();
    }

    @Override // p829q8.AbstractC21900Bd
    public final void setArtworkBGColor(String str) {
        this.f71380g0 = str;
        synchronized (this) {
            this.f71438k0 |= 64;
        }
        notifyPropertyChanged(26);
        m11684b0();
    }

    @Override // p829q8.AbstractC21900Bd
    public final void setArtworkUrl(String str) {
        this.f71379f0 = str;
        synchronized (this) {
            this.f71438k0 |= 256;
        }
        notifyPropertyChanged(29);
        m11684b0();
    }

    @Override // p829q8.AbstractC21900Bd
    public final void setEditable(boolean z10) {
        this.f71378e0 = z10;
        synchronized (this) {
            this.f71438k0 |= 1;
        }
        notifyPropertyChanged(121);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71438k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71438k0 = 512L;
        }
        m11684b0();
    }
}
