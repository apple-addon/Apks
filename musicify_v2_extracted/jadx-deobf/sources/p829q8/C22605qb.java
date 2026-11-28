package p829q8;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.DialogInterfaceC8598d;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.C8878g;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.MinimalSeekBar;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13652d1;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.DialogInterfaceOnClickListenerC13646b1;
import com.apple.android.music.player.DialogInterfaceOnClickListenerC13649c1;
import com.apple.android.music.util.AudioDeviceCapabilities;
import kotlin.jvm.internal.C19981l;
import p041Bj.C0433a;
import p093E5.C1000b;
import p173I2.C2175c;
import p173I2.C2177e;
import p173I2.C2178f;
import p174I3.C2212d;
import p240L7.C3479b;
import p253M0.C3578k;
import p300O6.C4398a;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.qb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22605qb extends AbstractC22588pb implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: p0 */
    public static final SparseIntArray f75001p0;

    /* JADX INFO: renamed from: j0 */
    public final ConstraintLayout f75002j0;

    /* JADX INFO: renamed from: k0 */
    public final C3578k f75003k0;

    /* JADX INFO: renamed from: l0 */
    public final C4398a f75004l0;

    /* JADX INFO: renamed from: m0 */
    public final C1000b f75005m0;

    /* JADX INFO: renamed from: n0 */
    public final ViewOnClickListenerC6669b f75006n0;

    /* JADX INFO: renamed from: o0 */
    public long f75007o0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75001p0 = sparseIntArray;
        sparseIntArray.put(R.id.audio_badge_icon, 9);
        sparseIntArray.put(R.id.karaoke_badge_text, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22605qb(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 11, null, f75001p0);
        super(interfaceC8877f, view, (ImageView) objArrM11671C[7], (CustomTextView) objArrM11671C[6], (LinearLayout) objArrM11671C[5], (CustomTextView) objArrM11671C[3], (FullWidthAlphaGradientFlexboxLayout) objArrM11671C[8], (CustomTextView) objArrM11671C[10], (MinimalSeekBar) objArrM11671C[1], (LinearLayout) objArrM11671C[0], (CustomTextView) objArrM11671C[4]);
        this.f75007o0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f74909X.setTag(null);
        this.f74910Y.setTag(null);
        this.f74911Z.setTag(null);
        this.f74912a0.setTag(null);
        this.f74913b0.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[2];
        this.f75002j0 = constraintLayout;
        constraintLayout.setTag(null);
        this.f74915d0.setTag(null);
        this.f74916e0.setTag(null);
        this.f74917f0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f75003k0 = new C3578k(this);
        this.f75004l0 = new C4398a(this);
        this.f75005m0 = new C1000b(this);
        this.f75006n0 = new ViewOnClickListenerC6669b(this, 4);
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
                this.f75007o0 |= 1;
            }
            return true;
        }
        if (i11 == 275) {
            synchronized (this) {
                this.f75007o0 |= 8;
            }
            return true;
        }
        if (i11 == 375) {
            synchronized (this) {
                this.f75007o0 |= 16;
            }
            return true;
        }
        if (i11 == 122) {
            synchronized (this) {
                this.f75007o0 |= 32;
            }
            return true;
        }
        if (i11 == 448) {
            synchronized (this) {
                this.f75007o0 |= 64;
            }
            return true;
        }
        if (i11 == 326) {
            synchronized (this) {
                this.f75007o0 |= 128;
            }
            return true;
        }
        if (i11 == 123) {
            synchronized (this) {
                this.f75007o0 |= 256;
            }
            return true;
        }
        if (i11 == 376) {
            synchronized (this) {
                this.f75007o0 |= 512;
            }
            return true;
        }
        if (i11 == 449) {
            synchronized (this) {
                this.f75007o0 |= 1024;
            }
            return true;
        }
        if (i11 != 33) {
            return false;
        }
        synchronized (this) {
            this.f75007o0 |= 2048;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        String str;
        C13655e1 c13655e1 = this.f74919h0;
        C13638Y0 c13638y0 = this.f74918g0;
        if (c13655e1 == null || c13638y0 == null) {
            return;
        }
        int i11 = c13638y0.f47570W;
        if (view.getId() != R.id.audio_badge_with_text) {
            return;
        }
        AbstractC22262X2 abstractC22262X2 = (AbstractC22262X2) C8878g.m11715d(LayoutInflater.from(c13655e1.m16067K()), R.layout.dialog_quality_disclosure, null, false, C8878g.f31039b);
        abstractC22262X2.mo28840o0(R.drawable.ic_disclosure_lossless);
        C13638Y0 c13638y1 = c13655e1.f47672V;
        float f10 = c13638y1.f47568U / 1000.0f;
        if (c13638y1.f47567T <= 0 || f10 <= 0.0f || c13638y1.f47569V == null) {
            str = null;
        } else {
            str = String.format(c13655e1.m16067K().getString(f10 % 1.0f == 0.0f ? R.string.quality_disclosure_audio_encoding_integer_pattern : R.string.quality_disclosure_audio_encoding_pattern), Integer.valueOf(c13655e1.f47672V.f47567T), Float.valueOf(f10), c13655e1.f47672V.f47569V);
        }
        if (i11 == 3) {
            abstractC22262X2.mo28843r0(R.string.player_hi_res_lossless_indicator);
            abstractC22262X2.mo28841p0(str);
        } else {
            if (i11 != 2) {
                return;
            }
            abstractC22262X2.mo28843r0(R.string.player_lossless_indicator);
            abstractC22262X2.mo28841p0(str);
            if (AudioDeviceCapabilities.m19267a(Integer.valueOf(c13655e1.f47672V.f47571X), AudioCapability.HiResLossless)) {
                abstractC22262X2.mo28842q0(c13655e1.m16067K().getString(R.string.lossless_source_message));
            }
        }
        DialogInterfaceOnClickListenerC13646b1 dialogInterfaceOnClickListenerC13646b1 = new DialogInterfaceOnClickListenerC13646b1(c13655e1, str);
        DialogInterfaceOnClickListenerC13649c1 dialogInterfaceOnClickListenerC13649c1 = new DialogInterfaceOnClickListenerC13649c1(c13655e1, str);
        DialogInterfaceC8598d.a positiveButton = new DialogInterfaceC8598d.a(c13655e1.m16067K()).setView(abstractC22262X2.f31017d).setPositiveButton(R.string.OK, dialogInterfaceOnClickListenerC13646b1);
        positiveButton.m11193b(c13655e1.m16067K().getString(R.string.settings), dialogInterfaceOnClickListenerC13649c1);
        positiveButton.create().show();
        EnumC13331b.m16923v(c13655e1.m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "AudioQualityDisclosure", null);
        EnumC13331b.m16895B(c13655e1.m16067K(), new C13652d1(c13655e1, abstractC22262X2));
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (330 == i10) {
            mo29021q0((C13638Y0) obj);
            return true;
        }
        if (182 == i10) {
            mo29020p0((Float) obj);
            return true;
        }
        if (95 != i10) {
            return false;
        }
        mo29019o0((C13655e1) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c3 A[PHI: r2
      0x00c3: PHI (r2v47 long) = (r2v46 long), (r2v53 long) binds: [B:40:0x00a9, B:49:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        long j13;
        String str;
        String strM808d;
        int i10;
        boolean z10;
        int i11;
        String strM3577d;
        boolean z11;
        boolean z12;
        int i12;
        int i13;
        boolean z13;
        synchronized (this) {
            j10 = this.f75007o0;
            this.f75007o0 = 0L;
        }
        C13638Y0 c13638y0 = this.f74918g0;
        Float f10 = this.f74920i0;
        if ((8185 & j10) != 0) {
            if ((j10 & 4193) != 0) {
                if (c13638y0 != null) {
                    i10 = c13638y0.f47575b;
                    j11 = 4113;
                    i11 = c13638y0.f47576c;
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
                Context context = this.f31017d.getContext();
                C3479b c3479b = C3479b.f11759a;
                j12 = 4353;
                C19981l.m26525g(context, "context");
                j13 = 6145;
                strM3577d = C2212d.m3577d(C0433a.m811g(context, i10), context.getString(R.string.ellapsed), C0433a.m811g(context, i11), context.getString(R.string.duration));
            } else {
                j11 = 4113;
                j12 = 4353;
                j13 = 6145;
                i10 = 0;
                i11 = 0;
                strM3577d = null;
                z13 = false;
            }
            z11 = ((j10 & 4609) == 0 || c13638y0 == null) ? false : c13638y0.f47580g;
            if ((j10 & 4225) == 0) {
                z12 = false;
            } else {
                if ((c13638y0 != null ? c13638y0.f47577d : 0) == 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            long j15 = j10 & 4105;
            if (j15 == 0) {
                i12 = 0;
            } else {
                boolean z14 = c13638y0 != null ? c13638y0.f47574a : false;
                if (j15 != 0) {
                    j10 |= z14 ? 65536L : 32768L;
                }
                if (z14) {
                    i12 = 4;
                } else {
                    i12 = 0;
                }
            }
            i13 = ((j10 & j13) == 0 || c13638y0 == null) ? 0 : c13638y0.f47570W;
            if ((j10 & j12) == 0 || c13638y0 == null) {
                strM808d = null;
            } else {
                strM808d = C0433a.m808d(c13638y0.f47575b, c13638y0.f47582j);
            }
            z10 = ((j10 & j11) == 0 || c13638y0 == null) ? false : c13638y0.f47581h;
            if ((j10 & 5121) == 0 || c13638y0 == null) {
                j10 = j10;
                str = null;
            } else {
                str = "-" + C0433a.m808d(Math.max(0, c13638y0.f47576c - c13638y0.f47575b), c13638y0.f47583k);
                j10 = j10;
            }
        } else {
            j11 = 4113;
            j12 = 4353;
            j13 = 6145;
            str = null;
            strM808d = null;
            i10 = 0;
            z10 = false;
            i11 = 0;
            strM3577d = null;
            z11 = false;
            z12 = false;
            i12 = 0;
            i13 = 0;
            z13 = false;
        }
        long j16 = j10 & 4098;
        float fM11673c0 = j16 != 0 ? ViewDataBinding.m11673c0(f10) : 0.0f;
        long j17 = j10 & 4161;
        if (j17 == 0) {
            i11 = 0;
        } else if (!z13) {
            i11 = 100;
        }
        if ((j10 & j13) != 0) {
            this.f31023k.mo11711p().m28827F(this.f74909X, i13, true);
            this.f31023k.mo11711p().m28830I(this.f74910Y, i13, true);
            this.f31023k.mo11711p().m28830I(this.f74911Z, i13, true);
            this.f31023k.mo11711p().m28827F(this.f74913b0, i13, false);
            this.f31023k.mo11711p().m28830I(this.f74913b0, i13, false);
        }
        if ((j10 & 4096) != 0) {
            this.f74911Z.setOnClickListener(this.f75006n0);
            ConstraintLayout constraintLayout = this.f75002j0;
            C21972G0.m28603A(constraintLayout, -constraintLayout.getResources().getDimension(R.dimen.minimal_seekbar_padding_vertical), 0.0f);
            MinimalSeekBar minimalSeekBar = this.f74915d0;
            C4398a c4398a = this.f75004l0;
            C1000b c1000b = this.f75005m0;
            C3578k c3578k = this.f75003k0;
            if (c4398a == null && c1000b == null && c3578k == null) {
                minimalSeekBar.setOnSeekBarChangeListener(null);
            } else {
                minimalSeekBar.setOnSeekBarChangeListener(new C2175c(c3578k, c4398a, c1000b));
            }
        }
        if ((j10 & j12) != 0) {
            C2177e.m3548a(this.f74912a0, strM808d);
        }
        if ((j10 & 4609) != 0) {
            this.f74912a0.setSelected(z11);
            this.f74917f0.setSelected(z11);
        }
        if ((j10 & j11) != 0) {
            this.f74915d0.setEnabled(z10);
        }
        if ((j10 & 4193) != 0 && ViewDataBinding.f31006L >= 4) {
            this.f74915d0.setContentDescription(strM3577d);
        }
        if ((j10 & 4225) != 0) {
            this.f74915d0.setIndeterminate(z12);
        }
        if (j17 != 0) {
            this.f74915d0.setMax(i11);
        }
        if ((j10 & 4129) != 0) {
            MinimalSeekBar minimalSeekBar2 = this.f74915d0;
            if (i10 != minimalSeekBar2.getProgress()) {
                minimalSeekBar2.setProgress(i10);
            }
        }
        if (j16 != 0) {
            LinearLayout linearLayout = this.f74916e0;
            linearLayout.setPadding(C2178f.m3549a(fM11673c0), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
            LinearLayout linearLayout2 = this.f74916e0;
            linearLayout2.setPadding(linearLayout2.getPaddingLeft(), linearLayout2.getPaddingTop(), C2178f.m3549a(fM11673c0), linearLayout2.getPaddingBottom());
        }
        if ((j10 & 4105) != 0) {
            this.f74916e0.setVisibility(i12);
        }
        if ((j10 & 5121) != 0) {
            C2177e.m3548a(this.f74917f0, str);
        }
    }

    @Override // p829q8.AbstractC22588pb
    /* JADX INFO: renamed from: o0 */
    public final void mo29019o0(C13655e1 c13655e1) {
        this.f74919h0 = c13655e1;
        synchronized (this) {
            this.f75007o0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22588pb
    /* JADX INFO: renamed from: p0 */
    public final void mo29020p0(Float f10) {
        this.f74920i0 = f10;
        synchronized (this) {
            this.f75007o0 |= 2;
        }
        notifyPropertyChanged(C13449BR.horizontalPadding);
        m11684b0();
    }

    @Override // p829q8.AbstractC22588pb
    /* JADX INFO: renamed from: q0 */
    public final void mo29021q0(C13638Y0 c13638y0) {
        m11695n0(0, c13638y0);
        this.f74918g0 = c13638y0;
        synchronized (this) {
            this.f75007o0 |= 1;
        }
        notifyPropertyChanged(330);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75007o0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75007o0 = 4096L;
        }
        m11684b0();
    }
}
