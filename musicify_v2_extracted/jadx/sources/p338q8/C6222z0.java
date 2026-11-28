package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6222z0 extends AbstractC6188x0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f74012Z;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f74013Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74012Z = sparseIntArray;
        sparseIntArray.put(R.id.activity_loader, 1);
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
            this.f74013Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f74013Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f74013Y = 1L;
        }
        b0();
    }
}
