package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Ac */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21882Ac extends AbstractC22759zc {

    /* JADX INFO: renamed from: d0 */
    public static final SparseIntArray f71276d0;

    /* JADX INFO: renamed from: c0 */
    public long f71277c0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71276d0 = sparseIntArray;
        sparseIntArray.put(R.id.background_image_view, 2);
        sparseIntArray.put(R.id.src_song_lyrics_line_image, 3);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (273 != i10) {
            return false;
        }
        mo28565o0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71277c0;
            this.f71277c0 = 0L;
        }
        String str = this.f75796b0;
        if ((j10 & 3) != 0) {
            C2177e.m3548a(this.f75793Y, str);
        }
    }

    @Override // p829q8.AbstractC22759zc
    /* JADX INFO: renamed from: o0 */
    public final void mo28565o0(String str) {
        this.f75796b0 = str;
        synchronized (this) {
            this.f71277c0 |= 1;
        }
        notifyPropertyChanged(C13449BR.lineText);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71277c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71277c0 = 2L;
        }
        m11684b0();
    }
}
