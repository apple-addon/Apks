package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.x5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22718x5 extends AbstractC22701w5 {

    /* JADX INFO: renamed from: s0 */
    public static final SparseIntArray f75535s0;

    /* JADX INFO: renamed from: r0 */
    public long f75536r0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75535s0 = sparseIntArray;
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
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f75536r0 |= 1;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f75536r0 |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (274 == i10) {
            mo29073q0(((Integer) obj).intValue());
            return true;
        }
        if (92 == i10) {
            mo29072p0((CollectionItemView) obj);
            return true;
        }
        if (74 == i10) {
            mo29071o0(((Integer) obj).intValue());
            return true;
        }
        if (379 != i10) {
            return false;
        }
        mo29074r0(((Integer) obj).intValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        boolean z10;
        long j11;
        int iM11677p;
        boolean z11;
        String imageUrl;
        boolean z12;
        int iM11677p2;
        synchronized (this) {
            j10 = this.f75536r0;
            this.f75536r0 = 0L;
        }
        int i10 = this.f75467o0;
        CollectionItemView collectionItemView = this.f75466n0;
        int i11 = this.f75468p0;
        int i12 = this.f75469q0;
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
                iM11677p = C15493F.m19335o(collectionItemView != null ? collectionItemView.getArtworkBGColor() : null);
                z11 = iM11677p != -1;
                if (j13 != 0) {
                    j10 |= z11 ? 2176L : 1088L;
                }
            } else {
                j11 = 0;
                iM11677p = 0;
                z11 = false;
            }
        } else {
            j11 = 0;
            iM11677p = 0;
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
            iM11677p2 = z11 ? iM11677p : ViewDataBinding.m11677p(this.f75464l0, R.color.artwork_background_color);
            if (!z11) {
                iM11677p = ViewDataBinding.m11677p(this.f75460h0, R.color.artwork_background_color);
            }
        } else {
            iM11677p = 0;
            iM11677p2 = 0;
        }
        String quantityString = (4096 & j10) != j11 ? this.f75461i0.getResources().getQuantityString(R.plurals.share_lyrics_lines_selected, i10, Integer.valueOf(i10)) : null;
        String string = (j10 & 256) != j11 ? this.f75454b0.getResources().getString(R.string.share_lyrics_char_count, Integer.valueOf(i11), Integer.valueOf(i12)) : null;
        long j16 = j10 & 44;
        if (j16 == j11) {
            string = null;
        } else if (z12) {
            string = this.f75454b0.getResources().getString(R.string.zero_share_lyrics_char_count);
        }
        long j17 = j10 & 34;
        if (j17 != j11) {
            if (z10) {
                quantityString = this.f75461i0.getResources().getString(R.string.zero_share_lyrics_lines_selected);
            }
            str = quantityString;
        }
        String str2 = str;
        if (j16 != j11) {
            C2177e.m3548a(this.f75454b0, string);
        }
        if (j15 != j11) {
            this.f75460h0.setCardBackgroundColor(iM11677p);
            this.f75464l0.setBackground(new ColorDrawable(iM11677p2));
        }
        if (j17 != j11) {
            C2177e.m3548a(this.f75461i0, str2);
        }
        if ((32 & j10) != j11) {
            this.f75464l0.setDefaultBackgroundVisible(false);
        }
        if ((j10 & 49) != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f75464l0, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
        }
    }

    @Override // p829q8.AbstractC22701w5
    /* JADX INFO: renamed from: o0 */
    public final void mo29071o0(int i10) {
        this.f75468p0 = i10;
        synchronized (this) {
            this.f75536r0 |= 4;
        }
        notifyPropertyChanged(74);
        m11684b0();
    }

    @Override // p829q8.AbstractC22701w5
    /* JADX INFO: renamed from: p0 */
    public final void mo29072p0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f75466n0 = collectionItemView;
        synchronized (this) {
            this.f75536r0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22701w5
    /* JADX INFO: renamed from: q0 */
    public final void mo29073q0(int i10) {
        this.f75467o0 = i10;
        synchronized (this) {
            this.f75536r0 |= 2;
        }
        notifyPropertyChanged(C13449BR.lines);
        m11684b0();
    }

    @Override // p829q8.AbstractC22701w5
    /* JADX INFO: renamed from: r0 */
    public final void mo29074r0(int i10) {
        this.f75469q0 = i10;
        synchronized (this) {
            this.f75536r0 |= 8;
        }
        notifyPropertyChanged(C13449BR.sharingCharLimit);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75536r0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75536r0 = 32L;
        }
        m11684b0();
    }
}
