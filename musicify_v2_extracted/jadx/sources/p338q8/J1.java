package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J1 extends I1 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f70212c0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f70213b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70212c0 = sparseIntArray;
        sparseIntArray.put(R.id.approve_btn, 3);
        sparseIntArray.put(R.id.decline_btn, 4);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (190 == i10) {
            setImageUrl((String) obj);
            return true;
        }
        if (441 != i10) {
            return false;
        }
        setTitle((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70213b0;
            this.f70213b0 = 0L;
        }
        String str = this.f70139a0;
        String str2 = this.f70138Z;
        long j11 = j10 & 5;
        int i10 = 0;
        if (j11 != 0) {
            boolean z10 = str != null;
            if (j11 != 0) {
                j10 |= z10 ? 16L : 8L;
            }
            if (!z10) {
                i10 = 8;
            }
        }
        if ((6 & j10) != 0) {
            this.f70136X.setUserName(str2);
        }
        if ((j10 & 5) != 0) {
            this.f70137Y.setVisibility(i10);
            G0.m((InterfaceC6171w0) this.f30570k, this.f70137Y, str, null, null, null, null, null, null, 0.0f, null);
        }
    }

    @Override // p338q8.I1
    public final void setImageUrl(String str) {
        this.f70139a0 = str;
        synchronized (this) {
            this.f70213b0 |= 1;
        }
        notifyPropertyChanged(BR.imageUrl);
        b0();
    }

    @Override // p338q8.I1
    public final void setTitle(String str) {
        this.f70138Z = str;
        synchronized (this) {
            this.f70213b0 |= 2;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70213b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70213b0 = 4L;
        }
        b0();
    }
}
