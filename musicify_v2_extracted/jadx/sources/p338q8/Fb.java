package p338q8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.b;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.playback.BR;
import com.apple.android.music.util.AudioDeviceCapabilities;
import com.apple.android.music.utils.F;
import kotlin.jvm.internal.l;
import p258m7.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Fb extends Db {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f69941f0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (26 == i10) {
            o0((Integer) obj);
            return true;
        }
        if (211 == i10) {
            q0((Boolean) obj);
            return true;
        }
        if (32 != i10) {
            return false;
        }
        p0((Integer) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        boolean z10;
        long j12;
        boolean zA;
        boolean zA2;
        int i10;
        int i11;
        int i12;
        boolean z11;
        int i13;
        boolean z12;
        int iA;
        synchronized (this) {
            j10 = this.f69941f0;
            this.f69941f0 = 0L;
        }
        Integer num = this.f69783d0;
        Boolean bool = this.f69782c0;
        Integer num2 = this.f69784e0;
        long j13 = j10 & 12;
        int i14 = 0;
        if (j13 != 0) {
            z10 = true;
            zA = AudioDeviceCapabilities.a(num2, AudioCapability.DolbyAtmos);
            j11 = 0;
            zA2 = AudioDeviceCapabilities.a(num2, AudioCapability.HiResLossless);
            boolean zH = b.c.h(this.f30564d.getContext(), num2);
            if (j13 != 0) {
                j10 |= zA ? 655360L : 327680L;
            }
            if ((j10 & 12) != 0) {
                j10 |= zA2 ? 8192L : 4096L;
            }
            if ((j10 & 524288) != 0) {
                j10 |= zA2 ? 32768L : 16384L;
            }
            if ((j10 & 12) != 0) {
                j10 |= zH ? 128L : 64L;
            }
            i12 = zA ? 0 : 8;
            z11 = !zA2;
            int i15 = zA2 ? 0 : 8;
            i10 = zH ? 0 : 8;
            if ((j10 & 12) != 0) {
                j10 |= !zA2 ? 512L : 256L;
            }
            i11 = i15;
            j12 = 12;
        } else {
            j11 = 0;
            z10 = true;
            j12 = 12;
            zA = false;
            zA2 = false;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            z11 = false;
        }
        boolean zA3 = (j10 & 16896) != j11 ? AudioDeviceCapabilities.a(num2, AudioCapability.Lossless) : false;
        long j14 = j10 & j12;
        if (j14 != j11) {
            boolean z13 = z11 ? zA3 : false;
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
        } else if (!zA2) {
            z10 = zA3;
        }
        long j15 = j10 & j12;
        if (j15 != j11) {
            if (!zA) {
                z10 = false;
            }
            if (j15 != j11) {
                j10 |= z10 ? 2048L : 1024L;
            }
            i14 = z10 ? 0 : 8;
        }
        if ((j10 & j12) != j11) {
            this.f69777X.setVisibility(i10);
            this.f69778Y.setVisibility(i12);
            this.f69778Y.setEnabled(zA);
            this.f69779Z.setVisibility(i11);
            this.f69779Z.setEnabled(zA2);
            this.f69780a0.setVisibility(i13);
            this.f69780a0.setEnabled(z12);
            this.f69781b0.setVisibility(i14);
        }
        if ((j10 & 11) != j11) {
            ImageView view = this.f69778Y;
            PathInterpolator pathInterpolator = T1.f71163a;
            l.g(view, "view");
            Context context = view.getContext();
            l.f(context, "getContext(...)");
            if (bool == null) {
                iA = context.getColor(R.color.secondary_label_color);
            } else {
                int[][] iArr = d.l;
                d it = d.b.a(bool.booleanValue());
                l.g(it, "it");
                iA = it.f65125b;
                if (num != null) {
                    iA = F.a(num.intValue(), iA, bool.booleanValue());
                }
            }
            view.setImageTintList(ColorStateList.valueOf(iA));
            T1.k(this.f69779Z, bool, num);
            T1.h(this.f69779Z, bool, num);
            T1.k(this.f69780a0, bool, num);
            T1.h(this.f69780a0, bool, num);
            T1.k(this.f69781b0, bool, num);
        }
    }

    @Override // p338q8.Db
    public final void o0(Integer num) {
        this.f69783d0 = num;
        synchronized (this) {
            this.f69941f0 |= 1;
        }
        notifyPropertyChanged(26);
        b0();
    }

    @Override // p338q8.Db
    public final void p0(Integer num) {
        this.f69784e0 = num;
        synchronized (this) {
            this.f69941f0 |= 4;
        }
        notifyPropertyChanged(32);
        b0();
    }

    @Override // p338q8.Db
    public final void q0(Boolean bool) {
        this.f69782c0 = bool;
        synchronized (this) {
            this.f69941f0 |= 2;
        }
        notifyPropertyChanged(BR.isDarkArtwork);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69941f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69941f0 = 8L;
        }
        b0();
    }
}
