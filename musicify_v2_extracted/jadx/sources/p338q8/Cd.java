package p338q8;

import I2.e;
import U8.d;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.e1;
import p509z3.C7059w;
import p509z3.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Cd extends Bd implements d.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final SparseIntArray f69728l0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final d f69729j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f69730k0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69728l0 = sparseIntArray;
        sparseIntArray.put(R.id.begin_barrier, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Cd(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, f69728l0);
        super(fVar, view, (CustomImageView) objArrC[1], (ImageView) objArrC[4], (CustomTextView) objArrC[3], (CustomTextView) objArrC[2], (ConstraintLayout) objArrC[0]);
        this.f69730k0 = -1L;
        this.f69663X.setTag(null);
        this.f69664Y.setTag(null);
        this.f69665Z.setTag(null);
        this.f69666a0.setTag(null);
        this.f69667b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f69729j0 = new d(this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // U8.d.a
    public final boolean h(View view, MotionEvent motionEvent) {
        e1 e1Var = this.f69669d0;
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
        if (121 == i10) {
            setEditable(((Boolean) obj).booleanValue());
            return true;
        }
        if (223 == i10) {
            p0(((Boolean) obj).booleanValue());
            return true;
        }
        if (350 == i10) {
            q0((C7059w) obj);
            return true;
        }
        if (43 == i10) {
            return true;
        }
        if (342 == i10) {
            return true;
        }
        if (213 == i10) {
            this.f69673h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f69730k0 |= 32;
            }
            notifyPropertyChanged(BR.isDarkBackground);
            b0();
            return true;
        }
        if (26 == i10) {
            setArtworkBGColor((String) obj);
            return true;
        }
        if (95 == i10) {
            o0((e1) obj);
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
    public final void l() {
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
            j10 = this.f69730k0;
            this.f69730k0 = 0L;
        }
        boolean z10 = this.f69670e0;
        boolean z11 = this.f69674i0;
        C7059w c7059w = this.f69668c0;
        boolean z12 = this.f69673h0;
        String str = this.f69672g0;
        String str2 = this.f69671f0;
        long j12 = j10 & 513;
        int iP = 0;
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
            y yVar = c7059w != null ? c7059w.f86992d : null;
            j11 = 0;
            charSequence = yVar != null ? yVar.f87169a : null;
            long j13 = j10 & 516;
            string = j13 != 0 ? this.f69664Y.getResources().getString(R.string.ax_drag_instructions_with_title, charSequence) : null;
            if (j13 != 0 && yVar != null) {
                charSequence3 = yVar.f87170b;
            }
            if (j13 != 0) {
                int i12 = I8.f70159b;
                int i13 = (c7059w == null || (bundle = c7059w.f86992d.f87167J) == null) ? 0 : bundle.getInt(MediaSessionConstants.METADATA_KEY_MEDIA_ITEM_TYPE, 0);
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
                constraintLayout = this.f69667b0;
                i11 = R.color.black_alpha_14;
            } else {
                constraintLayout = this.f69667b0;
                i11 = R.color.queue_bg;
            }
            iP = ViewDataBinding.p(constraintLayout, i11);
        }
        int i14 = iP;
        long j15 = 576 & j10;
        long j16 = 768 & j10;
        if ((j10 & 516) != j11) {
            this.f69663X.setAspectRatio(f11);
            e.a(this.f69665Z, charSequence2);
            e.a(this.f69666a0, charSequence);
            if (ViewDataBinding.f30553L >= 4) {
                this.f69664Y.setContentDescription(string);
            }
        }
        if (j15 != j11) {
            this.f69663X.setBackgroundColor(str);
        }
        if (j16 != j11) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f69663X, str2, null, null, null, null, null, null, 0.0f, null);
        }
        if ((j10 & 513) != j11) {
            this.f69664Y.setVisibility(i10);
        }
        if ((512 & j10) != j11) {
            this.f69664Y.setOnTouchListener(this.f69729j0);
        }
        if ((j10 & 518) != j11) {
            T1.b(this.f69666a0, z11, charSequence);
        }
        if ((j10 & 544) != j11) {
            this.f69667b0.setBackground(new ColorDrawable(i14));
        }
    }

    @Override // p338q8.Bd
    public final void o0(e1 e1Var) {
        this.f69669d0 = e1Var;
        synchronized (this) {
            this.f69730k0 |= 128;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.Bd
    public final void p0(boolean z10) {
        this.f69674i0 = z10;
        synchronized (this) {
            this.f69730k0 |= 2;
        }
        notifyPropertyChanged(BR.isExplicit);
        b0();
    }

    @Override // p338q8.Bd
    public final void q0(C7059w c7059w) {
        this.f69668c0 = c7059w;
        synchronized (this) {
            this.f69730k0 |= 4;
        }
        notifyPropertyChanged(BR.queueItem);
        b0();
    }

    @Override // p338q8.Bd
    public final void setArtworkBGColor(String str) {
        this.f69672g0 = str;
        synchronized (this) {
            this.f69730k0 |= 64;
        }
        notifyPropertyChanged(26);
        b0();
    }

    @Override // p338q8.Bd
    public final void setArtworkUrl(String str) {
        this.f69671f0 = str;
        synchronized (this) {
            this.f69730k0 |= 256;
        }
        notifyPropertyChanged(29);
        b0();
    }

    @Override // p338q8.Bd
    public final void setEditable(boolean z10) {
        this.f69670e0 = z10;
        synchronized (this) {
            this.f69730k0 |= 1;
        }
        notifyPropertyChanged(121);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69730k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69730k0 = 512L;
        }
        b0();
    }
}
