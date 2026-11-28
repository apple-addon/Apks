package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.ke, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5982ke extends L {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f72816Z;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f72817Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72816Z = sparseIntArray;
        sparseIntArray.put(R.id.toolbar_actionbar, 1);
        sparseIntArray.put(R.id.title, 2);
        sparseIntArray.put(R.id.account_creation_webview_container, 3);
        sparseIntArray.put(R.id.store_loader, 4);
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
            this.f72817Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72817Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72817Y = 1L;
        }
        b0();
    }
}
