package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class kg extends jg {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final SparseIntArray f72821g0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f72822f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72821g0 = sparseIntArray;
        sparseIntArray.put(R.id.artwork, 1);
        sparseIntArray.put(R.id.signin, 2);
        sparseIntArray.put(R.id.close_button, 3);
        sparseIntArray.put(R.id.guideline, 4);
        sparseIntArray.put(R.id.title, 5);
        sparseIntArray.put(R.id.message, 6);
        sparseIntArray.put(R.id.caption, 7);
        sparseIntArray.put(R.id.space_between_text_and_footnote, 8);
        sparseIntArray.put(R.id.footnote, 9);
        sparseIntArray.put(R.id.space1, 10);
        sparseIntArray.put(R.id.offer_btn, 11);
        sparseIntArray.put(R.id.base, 12);
        sparseIntArray.put(R.id.secondary_btn, 13);
        sparseIntArray.put(R.id.activity_loader, 14);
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
            this.f72822f0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72822f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72822f0 = 1L;
        }
        b0();
    }
}
