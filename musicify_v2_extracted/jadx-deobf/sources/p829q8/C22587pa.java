package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;

/* JADX INFO: renamed from: q8.pa */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22587pa extends AbstractC22570oa {

    /* JADX INFO: renamed from: m0 */
    public static final ViewDataBinding.C8869f f74906m0;

    /* JADX INFO: renamed from: n0 */
    public static final SparseIntArray f74907n0;

    /* JADX INFO: renamed from: l0 */
    public long f74908l0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(9);
        f74906m0 = c8869f;
        c8869f.m11700a(0, new String[]{"layout_currently_playing_header", "layout_player_buttons"}, new int[]{2, 3}, new int[]{R.layout.layout_currently_playing_header, R.layout.layout_player_buttons});
        c8869f.m11700a(1, new String[]{"constraint_player_media_controls"}, new int[]{4}, new int[]{R.layout.constraint_player_media_controls});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74907n0 = sparseIntArray;
        sparseIntArray.put(R.id.sticky_header_clip_container, 5);
        sparseIntArray.put(R.id.sticky_header_container, 6);
        sparseIntArray.put(R.id.recycler_view_gradients, 7);
        sparseIntArray.put(R.id.queue_main_content, 8);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74908l0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74908l0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74908l0 |= 4;
            }
            return true;
        }
        if (i10 == 3) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74908l0 |= 8;
            }
            return true;
        }
        if (i10 == 4) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74908l0 |= 16;
            }
            return true;
        }
        if (i10 != 5) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f74908l0 |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (330 == i10) {
            mo29013r0((C13638Y0) obj);
            return true;
        }
        if (95 == i10) {
            mo29012q0((C13655e1) obj);
            return true;
        }
        if (91 == i10) {
            mo29010o0((CollectionItemView) obj);
            return true;
        }
        if (92 == i10) {
            mo29011p0((PlaybackItem) obj);
            return true;
        }
        if (21 != i10) {
            return false;
        }
        setArtistId((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74908l0;
            this.f74908l0 = 0L;
        }
        C13638Y0 c13638y0 = this.f74854j0;
        C13655e1 c13655e1 = this.f74851g0;
        CollectionItemView collectionItemView = this.f74853i0;
        PlaybackItem playbackItem = this.f74852h0;
        String str = this.f74855k0;
        long j11 = 257 & j10;
        long j12 = 320 & j10;
        long j13 = 272 & j10;
        long j14 = 288 & j10;
        long j15 = j10 & 384;
        if (j13 != 0) {
            this.f74844Z.mo28875o0(collectionItemView);
            this.f74846b0.mo29050o0(collectionItemView);
        }
        if (j14 != 0) {
            this.f74844Z.mo28876p0(playbackItem);
            this.f74846b0.mo29051p0(playbackItem);
        }
        if (j12 != 0) {
            this.f74844Z.mo28877q0(c13655e1);
            this.f74845a0.mo28928o0(c13655e1);
            this.f74846b0.mo29052q0(c13655e1);
        }
        if (j15 != 0) {
            this.f74844Z.setArtistId(str);
        }
        if (j11 != 0) {
            this.f74845a0.mo28929p0(c13638y0);
            this.f74846b0.mo29058w0(c13638y0);
        }
        this.f74844Z.m11692m();
        this.f74845a0.m11692m();
        this.f74846b0.m11692m();
    }

    @Override // p829q8.AbstractC22570oa
    /* JADX INFO: renamed from: o0 */
    public final void mo29010o0(CollectionItemView collectionItemView) {
        m11695n0(4, collectionItemView);
        this.f74853i0 = collectionItemView;
        synchronized (this) {
            this.f74908l0 |= 16;
        }
        notifyPropertyChanged(91);
        m11684b0();
    }

    @Override // p829q8.AbstractC22570oa
    /* JADX INFO: renamed from: p0 */
    public final void mo29011p0(PlaybackItem playbackItem) {
        m11695n0(5, playbackItem);
        this.f74852h0 = playbackItem;
        synchronized (this) {
            this.f74908l0 |= 32;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22570oa
    /* JADX INFO: renamed from: q0 */
    public final void mo29012q0(C13655e1 c13655e1) {
        this.f74851g0 = c13655e1;
        synchronized (this) {
            this.f74908l0 |= 64;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22570oa
    /* JADX INFO: renamed from: r0 */
    public final void mo29013r0(C13638Y0 c13638y0) {
        m11695n0(0, c13638y0);
        this.f74854j0 = c13638y0;
        synchronized (this) {
            this.f74908l0 |= 1;
        }
        notifyPropertyChanged(330);
        m11684b0();
    }

    @Override // p829q8.AbstractC22570oa
    public final void setArtistId(String str) {
        this.f74855k0 = str;
        synchronized (this) {
            this.f74908l0 |= 128;
        }
        notifyPropertyChanged(21);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74908l0 != 0) {
                    return true;
                }
                return this.f74844Z.mo11696v() || this.f74845a0.mo11696v() || this.f74846b0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74908l0 = 256L;
        }
        this.f74844Z.mo11697x();
        this.f74845a0.mo11697x();
        this.f74846b0.mo11697x();
        m11684b0();
    }
}
