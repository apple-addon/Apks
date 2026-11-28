package p829q8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.util.AudioDeviceCapabilities;
import com.apple.android.music.utils.C15493F;
import kotlin.jvm.internal.C19981l;
import p763m7.C20585d;

/* JADX INFO: renamed from: q8.Eb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21949Eb extends AbstractC21932Db {

    /* JADX INFO: renamed from: f0 */
    public long f71584f0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (26 == i10) {
            mo28587o0((Integer) obj);
            return true;
        }
        if (211 == i10) {
            mo28589q0((Boolean) obj);
            return true;
        }
        if (32 != i10) {
            return false;
        }
        mo28588p0((Integer) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        boolean z10;
        long j12;
        boolean zM19267a;
        boolean zM19267a2;
        int i10;
        int i11;
        int i12;
        boolean z11;
        int i13;
        boolean z12;
        int iM19321a;
        synchronized (this) {
            j10 = this.f71584f0;
            this.f71584f0 = 0L;
        }
        Integer num = this.f71491d0;
        Boolean bool = this.f71490c0;
        Integer num2 = this.f71492e0;
        long j13 = j10 & 12;
        int i14 = 0;
        if (j13 != 0) {
            z10 = true;
            zM19267a = AudioDeviceCapabilities.m19267a(num2, AudioCapability.DolbyAtmos);
            j11 = 0;
            zM19267a2 = AudioDeviceCapabilities.m19267a(num2, AudioCapability.HiResLossless);
            boolean zM15437h = C10746b.c.m15437h(this.f31017d.getContext(), num2);
            if (j13 != 0) {
                j10 |= zM19267a ? 655360L : 327680L;
            }
            if ((j10 & 12) != 0) {
                j10 |= zM19267a2 ? 8192L : 4096L;
            }
            if ((j10 & 524288) != 0) {
                j10 |= zM19267a2 ? 32768L : 16384L;
            }
            if ((j10 & 12) != 0) {
                j10 |= zM15437h ? 128L : 64L;
            }
            i12 = zM19267a ? 0 : 8;
            z11 = !zM19267a2;
            int i15 = zM19267a2 ? 0 : 8;
            i10 = zM15437h ? 0 : 8;
            if ((j10 & 12) != 0) {
                j10 |= !zM19267a2 ? 512L : 256L;
            }
            i11 = i15;
            j12 = 12;
        } else {
            j11 = 0;
            z10 = true;
            j12 = 12;
            zM19267a = false;
            zM19267a2 = false;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            z11 = false;
        }
        boolean zM19267a3 = (j10 & 16896) != j11 ? AudioDeviceCapabilities.m19267a(num2, AudioCapability.Lossless) : false;
        long j14 = j10 & j12;
        if (j14 != j11) {
            boolean z13 = z11 ? zM19267a3 : false;
            if (j14 != j11) {
                j10 |= z13 ? 32L : 16L;
            }
            i13 = z13 ? 0 : 8;
            z12 = z13;
        } else {
            i13 = 0;
            z12 = false;
        }
        if ((j10 & 524288) == j11) {
            z10 = false;
        } else if (!zM19267a2) {
            z10 = zM19267a3;
        }
        long j15 = j10 & j12;
        if (j15 != j11) {
            if (!zM19267a) {
                z10 = false;
            }
            if (j15 != j11) {
                j10 |= z10 ? 2048L : 1024L;
            }
            i14 = z10 ? 0 : 8;
        }
        if ((j10 & j12) != j11) {
            this.f71485X.setVisibility(i10);
            this.f71486Y.setVisibility(i12);
            this.f71486Y.setEnabled(zM19267a);
            this.f71487Z.setVisibility(i11);
            this.f71487Z.setEnabled(zM19267a2);
            this.f71488a0.setVisibility(i13);
            this.f71488a0.setEnabled(z12);
            this.f71489b0.setVisibility(i14);
        }
        if ((j10 & 11) != j11) {
            ImageView view = this.f71486Y;
            PathInterpolator pathInterpolator = C22193T1.f72871a;
            C19981l.m26525g(view, "view");
            Context context = view.getContext();
            C19981l.m26524f(context, "getContext(...)");
            if (bool == null) {
                iM19321a = context.getColor(R.color.secondary_label_color);
            } else {
                int[][] iArr = C20585d.f66773l;
                C20585d it = C20585d.b.m27131a(bool.booleanValue());
                C19981l.m26525g(it, "it");
                iM19321a = it.f66777b;
                if (num != null) {
                    iM19321a = C15493F.m19321a(num.intValue(), iM19321a, bool.booleanValue());
                }
            }
            view.setImageTintList(ColorStateList.valueOf(iM19321a));
            C22193T1.m28773k(this.f71487Z, bool, num);
            C22193T1.m28770h(this.f71487Z, bool, num);
            C22193T1.m28773k(this.f71488a0, bool, num);
            C22193T1.m28770h(this.f71488a0, bool, num);
            C22193T1.m28773k(this.f71489b0, bool, num);
        }
    }

    @Override // p829q8.AbstractC21932Db
    /* JADX INFO: renamed from: o0 */
    public final void mo28587o0(Integer num) {
        this.f71491d0 = num;
        synchronized (this) {
            this.f71584f0 |= 1;
        }
        notifyPropertyChanged(26);
        m11684b0();
    }

    @Override // p829q8.AbstractC21932Db
    /* JADX INFO: renamed from: p0 */
    public final void mo28588p0(Integer num) {
        this.f71492e0 = num;
        synchronized (this) {
            this.f71584f0 |= 4;
        }
        notifyPropertyChanged(32);
        m11684b0();
    }

    @Override // p829q8.AbstractC21932Db
    /* JADX INFO: renamed from: q0 */
    public final void mo28589q0(Boolean bool) {
        this.f71490c0 = bool;
        synchronized (this) {
            this.f71584f0 |= 2;
        }
        notifyPropertyChanged(C13449BR.isDarkArtwork);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71584f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71584f0 = 8L;
        }
        m11684b0();
    }
}
