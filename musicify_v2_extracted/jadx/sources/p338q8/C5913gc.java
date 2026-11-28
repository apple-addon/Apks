package p338q8;

import I2.f;
import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.gc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5913gc extends AbstractC5896fc {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f72454b0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f72455a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72454b0 = sparseIntArray;
        sparseIntArray.put(R.id.search_no_content_available_title, 1);
        sparseIntArray.put(R.id.search_no_content_available_text, 2);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (181 != i10) {
            return false;
        }
        o0((Float) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float dimension;
        synchronized (this) {
            j10 = this.f72455a0;
            this.f72455a0 = 0L;
        }
        Float f10 = this.f72349Z;
        long j11 = j10 & 3;
        boolean z10 = false;
        if (j11 != 0) {
            z10 = f10 == null;
            if (j11 != 0) {
                j10 |= z10 ? 8L : 4L;
            }
        }
        long j12 = j10 & 3;
        if (j12 != 0) {
            dimension = z10 ? this.f72347X.getResources().getDimension(R.dimen.endMargin) : f10.floatValue();
        } else {
            dimension = 0.0f;
        }
        if (j12 != 0) {
            f.e(this.f72347X, dimension);
            f.d(this.f72347X, dimension);
        }
    }

    @Override // p338q8.AbstractC5896fc
    public final void o0(Float f10) {
        this.f72349Z = f10;
        synchronized (this) {
            this.f72455a0 |= 1;
        }
        notifyPropertyChanged(BR.horizontalMarginOverride);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72455a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72455a0 = 2L;
        }
        b0();
    }
}
