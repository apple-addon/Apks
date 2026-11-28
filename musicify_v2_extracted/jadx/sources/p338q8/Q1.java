package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q1 extends O1 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f70860b0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f70861a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70860b0 = sparseIntArray;
        sparseIntArray.put(R.id.notes_header_container, 1);
        sparseIntArray.put(R.id.close_button, 2);
        sparseIntArray.put(R.id.notes_collection_title, 3);
        sparseIntArray.put(R.id.scroll_view, 4);
        sparseIntArray.put(R.id.notes_text, 5);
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
            this.f70861a0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70861a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70861a0 = 1L;
        }
        b0();
    }
}
