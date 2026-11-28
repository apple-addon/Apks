package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.y5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6210y5 extends AbstractC6001m {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f73916Z;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f73917Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73916Z = sparseIntArray;
        sparseIntArray.put(R.id.privacy_radio_group, 1);
        sparseIntArray.put(R.id.radio_anyonewithlink, 2);
        sparseIntArray.put(R.id.radio_invitedppl, 3);
        sparseIntArray.put(R.id.switch_anyone_can_add_people, 4);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (441 != i10) {
            return false;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f73917Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73917Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73917Y = 2L;
        }
        b0();
    }
}
