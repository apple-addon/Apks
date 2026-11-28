package p338q8;

import I2.c;
import I2.e;
import I3.C1283d;
import M0.k;
import O6.a;
import U8.b;
import android.content.Context;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.d;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.databinding.g;
import com.apple.android.music.R;
import com.apple.android.music.common.MinimalSeekBar;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.b1;
import com.apple.android.music.player.c1;
import com.apple.android.music.player.d1;
import com.apple.android.music.player.e1;
import com.apple.android.music.util.AudioDeviceCapabilities;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: q8.qb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6081qb extends AbstractC6064pb implements b.a {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final SparseIntArray f73293p0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final ConstraintLayout f73294j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final k f73295k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final a f73296l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final E5.b f73297m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final b f73298n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f73299o0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73293p0 = sparseIntArray;
        sparseIntArray.put(R.id.audio_badge_icon, 9);
        sparseIntArray.put(R.id.karaoke_badge_text, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6081qb(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 11, null, f73293p0);
        super(fVar, view, (ImageView) objArrC[7], (CustomTextView) objArrC[6], (LinearLayout) objArrC[5], (CustomTextView) objArrC[3], (FullWidthAlphaGradientFlexboxLayout) objArrC[8], (CustomTextView) objArrC[10], (MinimalSeekBar) objArrC[1], (LinearLayout) objArrC[0], (CustomTextView) objArrC[4]);
        this.f73299o0 = -1L;
        k(InterfaceC6171w0.class);
        this.f73201X.setTag(null);
        this.f73202Y.setTag(null);
        this.f73203Z.setTag(null);
        this.f73204a0.setTag(null);
        this.f73205b0.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[2];
        this.f73294j0 = constraintLayout;
        constraintLayout.setTag(null);
        this.f73207d0.setTag(null);
        this.f73208e0.setTag(null);
        this.f73209f0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73295k0 = new k(this);
        this.f73296l0 = new a(this);
        this.f73297m0 = new E5.b(this);
        this.f73298n0 = new b(this, 4);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73299o0 |= 1;
            }
            return true;
        }
        if (i11 == 275) {
            synchronized (this) {
                this.f73299o0 |= 8;
            }
            return true;
        }
        if (i11 == 375) {
            synchronized (this) {
                this.f73299o0 |= 16;
            }
            return true;
        }
        if (i11 == 122) {
            synchronized (this) {
                this.f73299o0 |= 32;
            }
            return true;
        }
        if (i11 == 448) {
            synchronized (this) {
                this.f73299o0 |= 64;
            }
            return true;
        }
        if (i11 == 326) {
            synchronized (this) {
                this.f73299o0 |= 128;
            }
            return true;
        }
        if (i11 == 123) {
            synchronized (this) {
                this.f73299o0 |= 256;
            }
            return true;
        }
        if (i11 == 376) {
            synchronized (this) {
                this.f73299o0 |= 512;
            }
            return true;
        }
        if (i11 == 449) {
            synchronized (this) {
                this.f73299o0 |= 1024;
            }
            return true;
        }
        if (i11 != 33) {
            return false;
        }
        synchronized (this) {
            this.f73299o0 |= 2048;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        String str;
        e1 e1Var = this.f73211h0;
        Y0 y10 = this.f73210g0;
        if (e1Var == null || y10 == null) {
            return;
        }
        int i11 = y10.f46300W;
        if (view.getId() != R.id.audio_badge_with_text) {
            return;
        }
        X2 x10 = (X2) g.d(LayoutInflater.from(e1Var.K()), R.layout.dialog_quality_disclosure, null, false, g.f30585b);
        x10.o0(R.drawable.ic_disclosure_lossless);
        Y0 y11 = e1Var.f46401V;
        float f10 = y11.f46298U / 1000.0f;
        if (y11.f46297T <= 0 || f10 <= 0.0f || y11.f46299V == null) {
            str = null;
        } else {
            str = String.format(e1Var.K().getString(f10 % 1.0f == 0.0f ? R.string.quality_disclosure_audio_encoding_integer_pattern : R.string.quality_disclosure_audio_encoding_pattern), Integer.valueOf(e1Var.f46401V.f46297T), Float.valueOf(f10), e1Var.f46401V.f46299V);
        }
        if (i11 == 3) {
            x10.r0(R.string.player_hi_res_lossless_indicator);
            x10.p0(str);
        } else {
            if (i11 != 2) {
                return;
            }
            x10.r0(R.string.player_lossless_indicator);
            x10.p0(str);
            if (AudioDeviceCapabilities.a(Integer.valueOf(e1Var.f46401V.f46301X), AudioCapability.HiResLossless)) {
                x10.q0(e1Var.K().getString(R.string.lossless_source_message));
            }
        }
        b1 b1Var = new b1(e1Var, str);
        c1 c1Var = new c1(e1Var, str);
        d.a positiveButton = new d.a(e1Var.K()).setView(x10.f30564d).setPositiveButton(R.string.OK, b1Var);
        positiveButton.b(e1Var.K().getString(R.string.settings), c1Var);
        positiveButton.create().show();
        com.apple.android.music.metrics.b.v(e1Var.K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "AudioQualityDisclosure", null);
        com.apple.android.music.metrics.b.B(e1Var.K(), new d1(e1Var, x10));
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (330 == i10) {
            q0((Y0) obj);
            return true;
        }
        if (182 == i10) {
            p0((Float) obj);
            return true;
        }
        if (95 != i10) {
            return false;
        }
        o0((e1) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c3 A[PHI: r2
      0x00c3: PHI (r2v47 long) = (r2v46 long), (r2v53 long) binds: [B:40:0x00a9, B:49:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        long j12;
        long j13;
        String str;
        String strD;
        int i10;
        boolean z10;
        int i11;
        String strD2;
        boolean z11;
        boolean z12;
        int i12;
        int i13;
        boolean z13;
        synchronized (this) {
            j10 = this.f73299o0;
            this.f73299o0 = 0L;
        }
        Y0 y10 = this.f73210g0;
        Float f10 = this.f73212i0;
        if ((8185 & j10) != 0) {
            if ((j10 & 4193) != 0) {
                if (y10 != null) {
                    i10 = y10.f46305b;
                    j11 = 4113;
                    i11 = y10.f46306c;
                } else {
                    j11 = 4113;
                    i10 = 0;
                    i11 = 0;
                }
                long j14 = j10 & 4161;
                if (j14 != 0) {
                    z13 = i11 > 0;
                    if (j14 != 0) {
                        j10 |= z13 ? 16384L : 8192L;
                    }
                } else {
                    z13 = false;
                }
                Context context = this.f30564d.getContext();
                L7.b bVar = L7.b.f11625a;
                j12 = 4353;
                l.g(context, "context");
                j13 = 6145;
                strD2 = C1283d.d(Bj.a.g(context, i10), context.getString(R.string.ellapsed), Bj.a.g(context, i11), context.getString(R.string.duration));
            } else {
                j11 = 4113;
                j12 = 4353;
                j13 = 6145;
                i10 = 0;
                i11 = 0;
                strD2 = null;
                z13 = false;
            }
            z11 = ((j10 & 4609) == 0 || y10 == null) ? false : y10.f46310g;
            if ((j10 & 4225) == 0) {
                z12 = false;
            } else {
                if ((y10 != null ? y10.f46307d : 0) == 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            long j15 = j10 & 4105;
            if (j15 == 0) {
                i12 = 0;
            } else {
                boolean z14 = y10 != null ? y10.f46304a : false;
                if (j15 != 0) {
                    j10 |= z14 ? 65536L : 32768L;
                }
                if (z14) {
                    i12 = 4;
                } else {
                    i12 = 0;
                }
            }
            i13 = ((j10 & j13) == 0 || y10 == null) ? 0 : y10.f46300W;
            if ((j10 & j12) == 0 || y10 == null) {
                strD = null;
            } else {
                strD = Bj.a.d(y10.f46305b, y10.f46312j);
            }
            z10 = ((j10 & j11) == 0 || y10 == null) ? false : y10.f46311h;
            if ((j10 & 5121) == 0 || y10 == null) {
                j10 = j10;
                str = null;
            } else {
                str = "-" + Bj.a.d(Math.max(0, y10.f46306c - y10.f46305b), y10.f46313k);
                j10 = j10;
            }
        } else {
            j11 = 4113;
            j12 = 4353;
            j13 = 6145;
            str = null;
            strD = null;
            i10 = 0;
            z10 = false;
            i11 = 0;
            strD2 = null;
            z11 = false;
            z12 = false;
            i12 = 0;
            i13 = 0;
            z13 = false;
        }
        long j16 = j10 & 4098;
        float fC0 = j16 != 0 ? ViewDataBinding.c0(f10) : 0.0f;
        long j17 = j10 & 4161;
        if (j17 == 0) {
            i11 = 0;
        } else if (!z13) {
            i11 = 100;
        }
        if ((j10 & j13) != 0) {
            this.f30570k.p().F(this.f73201X, i13, true);
            this.f30570k.p().I(this.f73202Y, i13, true);
            this.f30570k.p().I(this.f73203Z, i13, true);
            this.f30570k.p().F(this.f73205b0, i13, false);
            this.f30570k.p().I(this.f73205b0, i13, false);
        }
        if ((j10 & 4096) != 0) {
            this.f73203Z.setOnClickListener(this.f73298n0);
            ConstraintLayout constraintLayout = this.f73294j0;
            G0.A(constraintLayout, -constraintLayout.getResources().getDimension(R.dimen.minimal_seekbar_padding_vertical), 0.0f);
            MinimalSeekBar minimalSeekBar = this.f73207d0;
            a aVar = this.f73296l0;
            E5.b bVar2 = this.f73297m0;
            k kVar = this.f73295k0;
            if (aVar == null && bVar2 == null && kVar == null) {
                minimalSeekBar.setOnSeekBarChangeListener(null);
            } else {
                minimalSeekBar.setOnSeekBarChangeListener(new c(kVar, aVar, bVar2));
            }
        }
        if ((j10 & j12) != 0) {
            e.a(this.f73204a0, strD);
        }
        if ((j10 & 4609) != 0) {
            this.f73204a0.setSelected(z11);
            this.f73209f0.setSelected(z11);
        }
        if ((j10 & j11) != 0) {
            this.f73207d0.setEnabled(z10);
        }
        if ((j10 & 4193) != 0 && ViewDataBinding.f30553L >= 4) {
            this.f73207d0.setContentDescription(strD2);
        }
        if ((j10 & 4225) != 0) {
            this.f73207d0.setIndeterminate(z12);
        }
        if (j17 != 0) {
            this.f73207d0.setMax(i11);
        }
        if ((j10 & 4129) != 0) {
            MinimalSeekBar minimalSeekBar2 = this.f73207d0;
            if (i10 != minimalSeekBar2.getProgress()) {
                minimalSeekBar2.setProgress(i10);
            }
        }
        if (j16 != 0) {
            LinearLayout linearLayout = this.f73208e0;
            linearLayout.setPadding(I2.f.a(fC0), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
            LinearLayout linearLayout2 = this.f73208e0;
            linearLayout2.setPadding(linearLayout2.getPaddingLeft(), linearLayout2.getPaddingTop(), I2.f.a(fC0), linearLayout2.getPaddingBottom());
        }
        if ((j10 & 4105) != 0) {
            this.f73208e0.setVisibility(i12);
        }
        if ((j10 & 5121) != 0) {
            e.a(this.f73209f0, str);
        }
    }

    @Override // p338q8.AbstractC6064pb
    public final void o0(e1 e1Var) {
        this.f73211h0 = e1Var;
        synchronized (this) {
            this.f73299o0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC6064pb
    public final void p0(Float f10) {
        this.f73212i0 = f10;
        synchronized (this) {
            this.f73299o0 |= 2;
        }
        notifyPropertyChanged(BR.horizontalPadding);
        b0();
    }

    @Override // p338q8.AbstractC6064pb
    public final void q0(Y0 y10) {
        n0(0, y10);
        this.f73210g0 = y10;
        synchronized (this) {
            this.f73299o0 |= 1;
        }
        notifyPropertyChanged(330);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73299o0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73299o0 = 4096L;
        }
        b0();
    }
}
