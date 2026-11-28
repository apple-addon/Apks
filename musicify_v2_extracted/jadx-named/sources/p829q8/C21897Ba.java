package p829q8;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import p041Bj.C0433a;

/* JADX INFO: renamed from: q8.Ba */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21897Ba extends AbstractC21880Aa {

    /* JADX INFO: renamed from: d0 */
    public static final ViewDataBinding.C8869f f71330d0;

    /* JADX INFO: renamed from: c0 */
    public long f71331c0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(3);
        f71330d0 = c8869f;
        c8869f.m11700a(0, new String[]{"stacked_reactions"}, new int[]{2}, new int[]{R.layout.stacked_reactions});
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f71331c0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (355 == i10) {
            mo28563o0((String) obj);
            return true;
        }
        if (356 != i10) {
            return false;
        }
        mo28564p0(((Integer) obj).intValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71331c0;
            this.f71331c0 = 0L;
        }
        String str = this.f71270a0;
        int i10 = this.f71271b0;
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
            this.f71267X.setVisibility(i11);
            this.f71269Z.mo28934q0(str);
        }
        if (j12 != 0) {
            this.f71269Z.mo28935r0(i10);
        }
        if ((j10 & 8) != 0) {
            this.f71269Z.mo28932o0(C0433a.m810f(this.f31017d.getContext(), R.drawable.ic_playlist_reactions_emoji_platter));
            this.f71269Z.mo28933p0(C0433a.m810f(this.f31017d.getContext(), R.drawable.ic_playlist_reactions_emoji_stackslice));
        }
        this.f71269Z.m11692m();
    }

    @Override // p829q8.AbstractC21880Aa
    /* JADX INFO: renamed from: o0 */
    public final void mo28563o0(String str) {
        this.f71270a0 = str;
        synchronized (this) {
            this.f71331c0 |= 2;
        }
        notifyPropertyChanged(355);
        m11684b0();
    }

    @Override // p829q8.AbstractC21880Aa
    /* JADX INFO: renamed from: p0 */
    public final void mo28564p0(int i10) {
        this.f71271b0 = i10;
        synchronized (this) {
            this.f71331c0 |= 4;
        }
        notifyPropertyChanged(356);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f71331c0 != 0) {
                    return true;
                }
                return this.f71269Z.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71331c0 = 8L;
        }
        this.f71269Z.mo11697x();
        m11684b0();
    }
}
