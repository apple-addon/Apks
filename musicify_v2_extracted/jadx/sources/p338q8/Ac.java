package p338q8;

import I2.e;
import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ac extends AbstractC6234zc {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final SparseIntArray f69568d0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f69569c0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69568d0 = sparseIntArray;
        sparseIntArray.put(R.id.background_image_view, 2);
        sparseIntArray.put(R.id.src_song_lyrics_line_image, 3);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (273 != i10) {
            return false;
        }
        o0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f69569c0;
            this.f69569c0 = 0L;
        }
        String str = this.f74088b0;
        if ((j10 & 3) != 0) {
            e.a(this.f74085Y, str);
        }
    }

    @Override // p338q8.AbstractC6234zc
    public final void o0(String str) {
        this.f74088b0 = str;
        synchronized (this) {
            this.f69569c0 |= 1;
        }
        notifyPropertyChanged(BR.lineText);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69569c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69569c0 = 2L;
        }
        b0();
    }
}
