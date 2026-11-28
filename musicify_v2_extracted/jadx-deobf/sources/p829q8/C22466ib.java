package p829q8;

import android.text.TextUtils;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.ib */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22466ib extends AbstractC22358cb {

    /* JADX INFO: renamed from: e0 */
    public long f74345e0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (68 == i10) {
            this.f73726d0 = (String) obj;
            synchronized (this) {
                this.f74345e0 |= 1;
            }
            notifyPropertyChanged(68);
            m11684b0();
            return true;
        }
        if (170 == i10) {
            this.f73722Z = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74345e0 |= 2;
            }
            notifyPropertyChanged(C13449BR.hideEllipse);
            m11684b0();
            return true;
        }
        if (174 == i10) {
            this.f73723a0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74345e0 |= 4;
            }
            notifyPropertyChanged(C13449BR.hideSeparator);
            m11684b0();
            return true;
        }
        if (108 != i10) {
            return false;
        }
        this.f73725c0 = (String) obj;
        synchronized (this) {
            this.f74345e0 |= 8;
        }
        notifyPropertyChanged(108);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034 A[PHI: r2
      0x0034: PHI (r2v1 long) = (r2v0 long), (r2v14 long) binds: [B:7:0x001f, B:14:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[PHI: r2
      0x0059: PHI (r2v3 long) = (r2v2 long), (r2v12 long) binds: [B:22:0x0047, B:28:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        synchronized (this) {
            j10 = this.f74345e0;
            this.f74345e0 = 0L;
        }
        String str = (String) this.f73726d0;
        boolean z10 = this.f73722Z;
        boolean z11 = this.f73723a0;
        String str2 = (String) this.f73725c0;
        long j11 = j10 & 17;
        int i12 = 0;
        if (j11 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            if (j11 != 0) {
                j10 |= zIsEmpty ? 256L : 128L;
            }
            if (zIsEmpty) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        boolean z12 = (j10 & 18) != 0 ? !z10 : false;
        long j12 = j10 & 20;
        if (j12 == 0) {
            i11 = 0;
        } else {
            if (j12 != 0) {
                j10 |= z11 ? 64L : 32L;
            }
            if (z11) {
                i11 = 8;
            } else {
                i11 = 0;
            }
        }
        long j13 = j10 & 24;
        if (j13 != 0) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str2);
            if (j13 != 0) {
                j10 |= zIsEmpty2 ? 1024L : 512L;
            }
            i12 = zIsEmpty2 ? 8 : 0;
        }
        if ((j10 & 20) != 0) {
            this.f73720X.setVisibility(i11);
        }
        if ((j10 & 24) != 0) {
            C2177e.m3548a(this.f73721Y, str2);
            this.f73721Y.setVisibility(i12);
        }
        if ((j10 & 18) != 0) {
            this.f73721Y.setEllipsizeEnabled(z12);
            ((ExpandCollapseTextView) this.f73724b0).setEllipsizeEnabled(z12);
        }
        if ((j10 & 17) != 0) {
            C2177e.m3548a((ExpandCollapseTextView) this.f73724b0, str);
            ((ExpandCollapseTextView) this.f73724b0).setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74345e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74345e0 = 16L;
        }
        m11684b0();
    }
}
