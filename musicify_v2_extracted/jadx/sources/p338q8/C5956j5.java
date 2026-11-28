package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.j5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5956j5 extends AbstractC5940i5 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f72705c0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f72706b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72705c0 = sparseIntArray;
        sparseIntArray.put(R.id.layout_reactions_base_layout, 1);
        sparseIntArray.put(R.id.emojibar, 2);
        sparseIntArray.put(R.id.tab_layout, 3);
        sparseIntArray.put(R.id.pager, 4);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f72706b0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72706b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72706b0 = 1L;
        }
        b0();
    }
}
