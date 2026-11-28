package p338q8;

import Bj.a;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ba extends Aa {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final ViewDataBinding.f f69622d0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f69623c0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(3);
        f69622d0 = fVar;
        fVar.a(0, new String[]{"stacked_reactions"}, new int[]{2}, new int[]{R.layout.stacked_reactions});
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f69623c0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (355 == i10) {
            o0((String) obj);
            return true;
        }
        if (356 != i10) {
            return false;
        }
        p0(((Integer) obj).intValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f69623c0;
            this.f69623c0 = 0L;
        }
        String str = this.f69562a0;
        int i10 = this.f69563b0;
        long j11 = j10 & 10;
        int i11 = 0;
        if (j11 != 0) {
            boolean z10 = str == null;
            if (j11 != 0) {
                j10 |= z10 ? 32L : 16L;
            }
            if (!z10) {
                i11 = 8;
            }
        }
        long j12 = 12 & j10;
        if ((10 & j10) != 0) {
            this.f69559X.setVisibility(i11);
            this.f69561Z.q0(str);
        }
        if (j12 != 0) {
            this.f69561Z.r0(i10);
        }
        if ((j10 & 8) != 0) {
            this.f69561Z.o0(a.f(this.f30564d.getContext(), R.drawable.ic_playlist_reactions_emoji_platter));
            this.f69561Z.p0(a.f(this.f30564d.getContext(), R.drawable.ic_playlist_reactions_emoji_stackslice));
        }
        this.f69561Z.m();
    }

    @Override // p338q8.Aa
    public final void o0(String str) {
        this.f69562a0 = str;
        synchronized (this) {
            this.f69623c0 |= 2;
        }
        notifyPropertyChanged(355);
        b0();
    }

    @Override // p338q8.Aa
    public final void p0(int i10) {
        this.f69563b0 = i10;
        synchronized (this) {
            this.f69623c0 |= 4;
        }
        notifyPropertyChanged(356);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f69623c0 != 0) {
                    return true;
                }
                return this.f69561Z.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69623c0 = 8L;
        }
        this.f69561Z.x();
        b0();
    }
}
