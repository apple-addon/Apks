package p829q8;

import android.content.Context;
import android.provider.Settings;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.utils.C15566i1;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: q8.a5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22316a5 extends AbstractC22298Z4 {

    /* JADX INFO: renamed from: o0 */
    public static final ViewDataBinding.C8869f f73527o0;

    /* JADX INFO: renamed from: p0 */
    public static final SparseIntArray f73528p0;

    /* JADX INFO: renamed from: n0 */
    public long f73529n0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(11);
        f73527o0 = c8869f;
        c8869f.m11700a(1, new String[]{"mini_player"}, new int[]{8}, new int[]{R.layout.mini_player});
        c8869f.m11700a(3, new String[]{"view_motion_container", "view_motion_container"}, new int[]{6, 7}, new int[]{R.layout.view_motion_container, R.layout.view_motion_container});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73528p0 = sparseIntArray;
        sparseIntArray.put(R.id.background_layers, 9);
        sparseIntArray.put(R.id.lyrics_queue_thumbnail_start_guideline, 10);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        switch (i10) {
            case 0:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f73529n0 |= 1;
                    break;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f73529n0 |= 2;
                    break;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f73529n0 |= 4;
                    break;
                }
                return true;
            case 3:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f73529n0 |= 8;
                    break;
                }
                return true;
            case 4:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f73529n0 |= 16;
                    break;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f73529n0 |= 32;
                    break;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f73529n0 |= 64;
                    break;
                }
                return true;
            case 7:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f73529n0 |= 128;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: g0 */
    public final void mo11685g0(InterfaceC9131C interfaceC9131C) {
        super.mo11685g0(interfaceC9131C);
        this.f73399b0.mo11685g0(interfaceC9131C);
        this.f73400c0.mo11685g0(interfaceC9131C);
        this.f73398a0.mo11685g0(interfaceC9131C);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (330 == i10) {
            mo28854s0((C13638Y0) obj);
            return true;
        }
        if (91 == i10) {
            mo28850o0((CollectionItemView) obj);
            return true;
        }
        if (92 == i10) {
            mo28851p0((PlaybackItem) obj);
            return true;
        }
        if (297 == i10) {
            mo28853r0((AbstractC9138H) obj);
            return true;
        }
        if (418 == i10) {
            mo28855t0((AbstractC9138H) obj);
            return true;
        }
        if (95 != i10) {
            return false;
        }
        mo28852q0((C13655e1) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        int iM11674e0;
        Integer value;
        int iM11674e1;
        int dimension;
        synchronized (this) {
            j10 = this.f73529n0;
            this.f73529n0 = 0L;
        }
        C13638Y0 c13638y0 = this.f73410m0;
        CollectionItemView collectionItemView = this.f73409l0;
        PlaybackItem playbackItem = this.f73408k0;
        AbstractC9138H<Integer> abstractC9138H = this.f73406i0;
        AbstractC9138H<Integer> abstractC9138H2 = this.f73405h0;
        C13655e1 c13655e1 = this.f73407j0;
        long j12 = j10 & 544;
        int i10 = 0;
        if (j12 != 0) {
            if (j12 != 0) {
                Context context = this.f31017d.getContext();
                C15566i1 c15566i1 = C15566i1.f52682b;
                j11 = 0;
                C19981l.m26525g(context, "context");
                j10 = Settings.Secure.getInt(context.getContentResolver(), "navigation_mode", 0) == 2 ? j10 | 4096 : j10 | 8192;
            } else {
                j11 = 0;
            }
            value = abstractC9138H != null ? abstractC9138H.getValue() : null;
            iM11674e0 = ViewDataBinding.m11674e0(value);
        } else {
            j11 = 0;
            iM11674e0 = 0;
            value = null;
        }
        if ((j10 & 576) != j11) {
            iM11674e1 = ViewDataBinding.m11674e0(abstractC9138H2 != null ? abstractC9138H2.getValue() : null);
            dimension = ((int) this.f73397Z.getResources().getDimension(R.dimen.current_player_margin_top)) + iM11674e1;
        } else {
            iM11674e1 = 0;
            dimension = 0;
        }
        boolean z10 = ((j10 & 8192) == j11 || value == null) ? false : true;
        long j13 = j10 & 544;
        if (j13 != j11) {
            Context context2 = this.f31017d.getContext();
            C15566i1 c15566i2 = C15566i1.f52682b;
            C19981l.m26525g(context2, "context");
            if (Settings.Secure.getInt(context2.getContentResolver(), "navigation_mode", 0) == 2) {
                z10 = false;
            }
            if (j13 != j11) {
                j10 = z10 ? j10 | 32768 : j10 | 16384;
            }
        } else {
            z10 = false;
        }
        boolean z11 = (j10 & 32768) != j11 && iM11674e0 > 0;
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
            Guideline view = this.f73397Z;
            PathInterpolator pathInterpolator = C22193T1.f72871a;
            C19981l.m26525g(view, "view");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.C8835b c8835b = (ConstraintLayout.C8835b) layoutParams;
            c8835b.f30665a = dimension;
            view.setLayoutParams(c8835b);
            C21972G0.m28604B(this.f73403f0, iM11674e1, 0.0f);
        }
        if ((768 & j10) != j11) {
            this.f73398a0.mo28810q0(c13655e1);
        }
        if ((520 & j10) != j11) {
            this.f73398a0.mo28809p0(playbackItem);
        }
        if ((516 & j10) != j11) {
            this.f73398a0.mo28808o0(collectionItemView);
        }
        if ((514 & j10) != j11) {
            this.f73398a0.mo28814u0(c13638y0);
        }
        if ((j10 & 544) != j11) {
            this.f73402e0.setVisibility(i10);
            C21972G0.m28603A(this.f73403f0, 0.0f, iM11674e0);
        }
        this.f73399b0.m11692m();
        this.f73400c0.m11692m();
        this.f73398a0.m11692m();
    }

    @Override // p829q8.AbstractC22298Z4
    /* JADX INFO: renamed from: o0 */
    public final void mo28850o0(CollectionItemView collectionItemView) {
        m11695n0(2, collectionItemView);
        this.f73409l0 = collectionItemView;
        synchronized (this) {
            this.f73529n0 |= 4;
        }
        notifyPropertyChanged(91);
        m11684b0();
    }

    @Override // p829q8.AbstractC22298Z4
    /* JADX INFO: renamed from: p0 */
    public final void mo28851p0(PlaybackItem playbackItem) {
        m11695n0(3, playbackItem);
        this.f73408k0 = playbackItem;
        synchronized (this) {
            this.f73529n0 |= 8;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22298Z4
    /* JADX INFO: renamed from: q0 */
    public final void mo28852q0(C13655e1 c13655e1) {
        this.f73407j0 = c13655e1;
        synchronized (this) {
            this.f73529n0 |= 256;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22298Z4
    /* JADX INFO: renamed from: r0 */
    public final void mo28853r0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(5, abstractC9138H);
        this.f73406i0 = abstractC9138H;
        synchronized (this) {
            this.f73529n0 |= 32;
        }
        notifyPropertyChanged(C13449BR.navBarHeight);
        m11684b0();
    }

    @Override // p829q8.AbstractC22298Z4
    /* JADX INFO: renamed from: s0 */
    public final void mo28854s0(C13638Y0 c13638y0) {
        m11695n0(1, c13638y0);
        this.f73410m0 = c13638y0;
        synchronized (this) {
            this.f73529n0 |= 2;
        }
        notifyPropertyChanged(330);
        m11684b0();
    }

    @Override // p829q8.AbstractC22298Z4
    /* JADX INFO: renamed from: t0 */
    public final void mo28855t0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(6, abstractC9138H);
        this.f73405h0 = abstractC9138H;
        synchronized (this) {
            this.f73529n0 |= 64;
        }
        notifyPropertyChanged(C13449BR.statusBarHeight);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73529n0 != 0) {
                    return true;
                }
                return this.f73399b0.mo11696v() || this.f73400c0.mo11696v() || this.f73398a0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73529n0 = 512L;
        }
        this.f73399b0.mo11697x();
        this.f73400c0.mo11697x();
        this.f73398a0.mo11697x();
        m11684b0();
    }
}
