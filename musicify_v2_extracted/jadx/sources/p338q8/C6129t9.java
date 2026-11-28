package p338q8;

import I2.e;

/* JADX INFO: renamed from: q8.t9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6129t9 extends AbstractC6112s9 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f73559Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (99 != i10) {
            return false;
        }
        o0((CharSequence) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73559Z;
            this.f73559Z = 0L;
        }
        CharSequence charSequence = this.f73456Y;
        if ((j10 & 3) != 0) {
            e.a(this.f73455X, charSequence);
        }
    }

    @Override // p338q8.AbstractC6112s9
    public final void o0(CharSequence charSequence) {
        this.f73456Y = charSequence;
        synchronized (this) {
            this.f73559Z |= 1;
        }
        notifyPropertyChanged(99);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73559Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73559Z = 2L;
        }
        b0();
    }
}
