package p338q8;

import I2.e;
import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.F;

/* JADX INFO: renamed from: q8.x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6193x5 extends AbstractC6176w5 {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final SparseIntArray f73827s0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public long f73828r0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73827s0 = sparseIntArray;
        sparseIntArray.put(R.id.action_sheet_outside, 5);
        sparseIntArray.put(R.id.action_sheet_list, 6);
        sparseIntArray.put(R.id.rounded_corner_clip, 7);
        sparseIntArray.put(R.id.action_sheet_content, 8);
        sparseIntArray.put(R.id.background_layers, 9);
        sparseIntArray.put(R.id.header_guide_bottom, 10);
        sparseIntArray.put(R.id.header_guide_start, 11);
        sparseIntArray.put(R.id.header_guide_end, 12);
        sparseIntArray.put(R.id.header_background, 13);
        sparseIntArray.put(R.id.transition_background_blocker, 14);
        sparseIntArray.put(R.id.lyrics_picker_recycler, 15);
        sparseIntArray.put(R.id.share_destinations_carousel, 16);
        sparseIntArray.put(R.id.install_apps_message, 17);
        sparseIntArray.put(R.id.share_options_recycler, 18);
        sparseIntArray.put(R.id.header_divider, 19);
        sparseIntArray.put(R.id.lyrics_picker_divider, 20);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73828r0 |= 1;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f73828r0 |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (274 == i10) {
            q0(((Integer) obj).intValue());
            return true;
        }
        if (92 == i10) {
            p0((CollectionItemView) obj);
            return true;
        }
        if (74 == i10) {
            o0(((Integer) obj).intValue());
            return true;
        }
        if (379 != i10) {
            return false;
        }
        r0(((Integer) obj).intValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean z10;
        long j11;
        int iP;
        boolean z11;
        String imageUrl;
        boolean z12;
        int iP2;
        synchronized (this) {
            j10 = this.f73828r0;
            this.f73828r0 = 0L;
        }
        int i10 = this.f73759o0;
        CollectionItemView collectionItemView = this.f73758n0;
        int i11 = this.f73760p0;
        int i12 = this.f73761q0;
        long j12 = j10 & 34;
        if (j12 != 0) {
            z10 = i10 == 0;
            if (j12 != 0) {
                j10 = z10 ? j10 | 8192 : j10 | 4096;
            }
        } else {
            z10 = false;
        }
        String str = null;
        if ((j10 & 49) != 0) {
            imageUrl = collectionItemView != null ? collectionItemView.getImageUrl() : null;
            long j13 = j10 & 33;
            if (j13 != 0) {
                j11 = 0;
                iP = F.o(collectionItemView != null ? collectionItemView.getArtworkBGColor() : null);
                z11 = iP != -1;
                if (j13 != 0) {
                    j10 |= z11 ? 2176L : 1088L;
                }
            } else {
                j11 = 0;
                iP = 0;
                z11 = false;
            }
        } else {
            j11 = 0;
            iP = 0;
            z11 = false;
            imageUrl = null;
        }
        long j14 = j10 & 44;
        if (j14 != j11) {
            z12 = i11 == 0;
            if (j14 != j11) {
                j10 = z12 ? j10 | 512 : j10 | 256;
            }
        } else {
            z12 = false;
        }
        long j15 = j10 & 33;
        if (j15 != j11) {
            iP2 = z11 ? iP : ViewDataBinding.p(this.f73756l0, R.color.artwork_background_color);
            if (!z11) {
                iP = ViewDataBinding.p(this.f73752h0, R.color.artwork_background_color);
            }
        } else {
            iP = 0;
            iP2 = 0;
        }
        String quantityString = (4096 & j10) != j11 ? this.f73753i0.getResources().getQuantityString(R.plurals.share_lyrics_lines_selected, i10, Integer.valueOf(i10)) : null;
        String string = (j10 & 256) != j11 ? this.f73746b0.getResources().getString(R.string.share_lyrics_char_count, Integer.valueOf(i11), Integer.valueOf(i12)) : null;
        long j16 = j10 & 44;
        if (j16 == j11) {
            string = null;
        } else if (z12) {
            string = this.f73746b0.getResources().getString(R.string.zero_share_lyrics_char_count);
        }
        long j17 = j10 & 34;
        if (j17 != j11) {
            if (z10) {
                quantityString = this.f73753i0.getResources().getString(R.string.zero_share_lyrics_lines_selected);
            }
            str = quantityString;
        }
        String str2 = str;
        if (j16 != j11) {
            e.a(this.f73746b0, string);
        }
        if (j15 != j11) {
            this.f73752h0.setCardBackgroundColor(iP);
            this.f73756l0.setBackground(new ColorDrawable(iP2));
        }
        if (j17 != j11) {
            e.a(this.f73753i0, str2);
        }
        if ((32 & j10) != j11) {
            this.f73756l0.setDefaultBackgroundVisible(false);
        }
        if ((j10 & 49) != j11) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f73756l0, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
        }
    }

    @Override // p338q8.AbstractC6176w5
    public final void o0(int i10) {
        this.f73760p0 = i10;
        synchronized (this) {
            this.f73828r0 |= 4;
        }
        notifyPropertyChanged(74);
        b0();
    }

    @Override // p338q8.AbstractC6176w5
    public final void p0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f73758n0 = collectionItemView;
        synchronized (this) {
            this.f73828r0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.AbstractC6176w5
    public final void q0(int i10) {
        this.f73759o0 = i10;
        synchronized (this) {
            this.f73828r0 |= 2;
        }
        notifyPropertyChanged(BR.lines);
        b0();
    }

    @Override // p338q8.AbstractC6176w5
    public final void r0(int i10) {
        this.f73761q0 = i10;
        synchronized (this) {
            this.f73828r0 |= 8;
        }
        notifyPropertyChanged(BR.sharingCharLimit);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73828r0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73828r0 = 32L;
        }
        b0();
    }
}
