package p338q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;

/* JADX INFO: renamed from: q8.pa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6063pa extends AbstractC6046oa {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final ViewDataBinding.f f73198m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final SparseIntArray f73199n0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f73200l0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(9);
        f73198m0 = fVar;
        fVar.a(0, new String[]{"layout_currently_playing_header", "layout_player_buttons"}, new int[]{2, 3}, new int[]{R.layout.layout_currently_playing_header, R.layout.layout_player_buttons});
        fVar.a(1, new String[]{"constraint_player_media_controls"}, new int[]{4}, new int[]{R.layout.constraint_player_media_controls});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73199n0 = sparseIntArray;
        sparseIntArray.put(R.id.sticky_header_clip_container, 5);
        sparseIntArray.put(R.id.sticky_header_container, 6);
        sparseIntArray.put(R.id.recycler_view_gradients, 7);
        sparseIntArray.put(R.id.queue_main_content, 8);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73200l0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73200l0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73200l0 |= 4;
            }
            return true;
        }
        if (i10 == 3) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73200l0 |= 8;
            }
            return true;
        }
        if (i10 == 4) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73200l0 |= 16;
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
            this.f73200l0 |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (330 == i10) {
            r0((Y0) obj);
            return true;
        }
        if (95 == i10) {
            q0((e1) obj);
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
        if (21 != i10) {
            return false;
        }
        setArtistId((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73200l0;
            this.f73200l0 = 0L;
        }
        Y0 y10 = this.f73146j0;
        e1 e1Var = this.f73143g0;
        CollectionItemView collectionItemView = this.f73145i0;
        PlaybackItem playbackItem = this.f73144h0;
        String str = this.f73147k0;
        long j11 = 257 & j10;
        long j12 = 320 & j10;
        long j13 = 272 & j10;
        long j14 = 288 & j10;
        long j15 = j10 & 384;
        if (j13 != 0) {
            this.f73136Z.o0(collectionItemView);
            this.f73138b0.o0(collectionItemView);
        }
        if (j14 != 0) {
            this.f73136Z.p0(playbackItem);
            this.f73138b0.p0(playbackItem);
        }
        if (j12 != 0) {
            this.f73136Z.q0(e1Var);
            this.f73137a0.o0(e1Var);
            this.f73138b0.q0(e1Var);
        }
        if (j15 != 0) {
            this.f73136Z.setArtistId(str);
        }
        if (j11 != 0) {
            this.f73137a0.p0(y10);
            this.f73138b0.w0(y10);
        }
        this.f73136Z.m();
        this.f73137a0.m();
        this.f73138b0.m();
    }

    @Override // p338q8.AbstractC6046oa
    public final void o0(CollectionItemView collectionItemView) {
        n0(4, collectionItemView);
        this.f73145i0 = collectionItemView;
        synchronized (this) {
            this.f73200l0 |= 16;
        }
        notifyPropertyChanged(91);
        b0();
    }

    @Override // p338q8.AbstractC6046oa
    public final void p0(PlaybackItem playbackItem) {
        n0(5, playbackItem);
        this.f73144h0 = playbackItem;
        synchronized (this) {
            this.f73200l0 |= 32;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.AbstractC6046oa
    public final void q0(e1 e1Var) {
        this.f73143g0 = e1Var;
        synchronized (this) {
            this.f73200l0 |= 64;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC6046oa
    public final void r0(Y0 y10) {
        n0(0, y10);
        this.f73146j0 = y10;
        synchronized (this) {
            this.f73200l0 |= 1;
        }
        notifyPropertyChanged(330);
        b0();
    }

    @Override // p338q8.AbstractC6046oa
    public final void setArtistId(String str) {
        this.f73147k0 = str;
        synchronized (this) {
            this.f73200l0 |= 128;
        }
        notifyPropertyChanged(21);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73200l0 != 0) {
                    return true;
                }
                return this.f73136Z.v() || this.f73137a0.v() || this.f73138b0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73200l0 = 256L;
        }
        this.f73136Z.x();
        this.f73137a0.x();
        this.f73138b0.x();
        b0();
    }
}
