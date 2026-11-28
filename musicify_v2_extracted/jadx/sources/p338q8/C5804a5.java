package p338q8;

import android.content.Context;
import android.provider.Settings;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.apple.android.music.utils.i1;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: q8.a5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5804a5 extends Z4 {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final ViewDataBinding.f f71819o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final SparseIntArray f71820p0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f71821n0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(11);
        f71819o0 = fVar;
        fVar.a(1, new String[]{"mini_player"}, new int[]{8}, new int[]{R.layout.mini_player});
        fVar.a(3, new String[]{"view_motion_container", "view_motion_container"}, new int[]{6, 7}, new int[]{R.layout.view_motion_container, R.layout.view_motion_container});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71820p0 = sparseIntArray;
        sparseIntArray.put(R.id.background_layers, 9);
        sparseIntArray.put(R.id.lyrics_queue_thumbnail_start_guideline, 10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        switch (i10) {
            case 0:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f71821n0 |= 1;
                    break;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f71821n0 |= 2;
                    break;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f71821n0 |= 4;
                    break;
                }
                return true;
            case 3:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f71821n0 |= 8;
                    break;
                }
                return true;
            case 4:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f71821n0 |= 16;
                    break;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f71821n0 |= 32;
                    break;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f71821n0 |= 64;
                    break;
                }
                return true;
            case 7:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f71821n0 |= 128;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f71691b0.g0(c10);
        this.f71692c0.g0(c10);
        this.f71690a0.g0(c10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (330 == i10) {
            s0((Y0) obj);
            return true;
        }
        if (91 == i10) {
            o0((CollectionItemView) obj);
            return true;
        }
        if (92 == i10) {
            p0((PlaybackItem) obj);
            return true;
        }
        if (297 == i10) {
            r0((H) obj);
            return true;
        }
        if (418 == i10) {
            t0((H) obj);
            return true;
        }
        if (95 != i10) {
            return false;
        }
        q0((e1) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        int iE0;
        Integer value;
        int iE1;
        int dimension;
        synchronized (this) {
            j10 = this.f71821n0;
            this.f71821n0 = 0L;
        }
        Y0 y10 = this.f71702m0;
        CollectionItemView collectionItemView = this.f71701l0;
        PlaybackItem playbackItem = this.f71700k0;
        H<Integer> h3 = this.f71698i0;
        H<Integer> h10 = this.f71697h0;
        e1 e1Var = this.f71699j0;
        long j12 = j10 & 544;
        int i10 = 0;
        if (j12 != 0) {
            if (j12 != 0) {
                Context context = this.f30564d.getContext();
                i1 i1Var = i1.f51301b;
                j11 = 0;
                l.g(context, "context");
                j10 = Settings.Secure.getInt(context.getContentResolver(), "navigation_mode", 0) == 2 ? j10 | 4096 : j10 | 8192;
            } else {
                j11 = 0;
            }
            value = h3 != null ? h3.getValue() : null;
            iE0 = ViewDataBinding.e0(value);
        } else {
            j11 = 0;
            iE0 = 0;
            value = null;
        }
        if ((j10 & 576) != j11) {
            iE1 = ViewDataBinding.e0(h10 != null ? h10.getValue() : null);
            dimension = ((int) this.f71689Z.getResources().getDimension(R.dimen.current_player_margin_top)) + iE1;
        } else {
            iE1 = 0;
            dimension = 0;
        }
        boolean z10 = ((j10 & 8192) == j11 || value == null) ? false : true;
        long j13 = j10 & 544;
        if (j13 != j11) {
            Context context2 = this.f30564d.getContext();
            i1 i1Var2 = i1.f51301b;
            l.g(context2, "context");
            if (Settings.Secure.getInt(context2.getContentResolver(), "navigation_mode", 0) == 2) {
                z10 = false;
            }
            if (j13 != j11) {
                j10 = z10 ? j10 | 32768 : j10 | 16384;
            }
        } else {
            z10 = false;
        }
        boolean z11 = (j10 & 32768) != j11 && iE0 > 0;
        long j14 = j10 & 544;
        if (j14 != j11) {
            if (!z10) {
                z11 = false;
            }
            if (j14 != j11) {
                j10 |= z11 ? 2048L : 1024L;
            }
            if (!z11) {
                i10 = 4;
            }
        }
        if ((j10 & 576) != j11) {
            Guideline view = this.f71689Z;
            PathInterpolator pathInterpolator = T1.f71163a;
            l.g(view, "view");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            bVar.f30222a = dimension;
            view.setLayoutParams(bVar);
            G0.B(this.f71695f0, iE1, 0.0f);
        }
        if ((768 & j10) != j11) {
            this.f71690a0.q0(e1Var);
        }
        if ((520 & j10) != j11) {
            this.f71690a0.p0(playbackItem);
        }
        if ((516 & j10) != j11) {
            this.f71690a0.o0(collectionItemView);
        }
        if ((514 & j10) != j11) {
            this.f71690a0.u0(y10);
        }
        if ((j10 & 544) != j11) {
            this.f71694e0.setVisibility(i10);
            G0.A(this.f71695f0, 0.0f, iE0);
        }
        this.f71691b0.m();
        this.f71692c0.m();
        this.f71690a0.m();
    }

    @Override // p338q8.Z4
    public final void o0(CollectionItemView collectionItemView) {
        n0(2, collectionItemView);
        this.f71701l0 = collectionItemView;
        synchronized (this) {
            this.f71821n0 |= 4;
        }
        notifyPropertyChanged(91);
        b0();
    }

    @Override // p338q8.Z4
    public final void p0(PlaybackItem playbackItem) {
        n0(3, playbackItem);
        this.f71700k0 = playbackItem;
        synchronized (this) {
            this.f71821n0 |= 8;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.Z4
    public final void q0(e1 e1Var) {
        this.f71699j0 = e1Var;
        synchronized (this) {
            this.f71821n0 |= 256;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.Z4
    public final void r0(H<Integer> h3) {
        m0(5, h3);
        this.f71698i0 = h3;
        synchronized (this) {
            this.f71821n0 |= 32;
        }
        notifyPropertyChanged(BR.navBarHeight);
        b0();
    }

    @Override // p338q8.Z4
    public final void s0(Y0 y10) {
        n0(1, y10);
        this.f71702m0 = y10;
        synchronized (this) {
            this.f71821n0 |= 2;
        }
        notifyPropertyChanged(330);
        b0();
    }

    @Override // p338q8.Z4
    public final void t0(H<Integer> h3) {
        m0(6, h3);
        this.f71697h0 = h3;
        synchronized (this) {
            this.f71821n0 |= 64;
        }
        notifyPropertyChanged(BR.statusBarHeight);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71821n0 != 0) {
                    return true;
                }
                return this.f71691b0.v() || this.f71692c0.v() || this.f71690a0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71821n0 = 512L;
        }
        this.f71691b0.x();
        this.f71692c0.x();
        this.f71690a0.x();
        b0();
    }
}
