package androidx.databinding;

/* JADX INFO: renamed from: androidx.databinding.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8872a implements InterfaceC8879h {
    private transient C8887n mCallbacks;

    @Override // androidx.databinding.InterfaceC8879h
    public void addOnPropertyChangedCallback(InterfaceC8879h.a aVar) {
        synchronized (this) {
            try {
                if (this.mCallbacks == null) {
                    this.mCallbacks = new C8887n(C8887n.f31046f);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.mCallbacks.m11702a(aVar);
    }

    public void notifyChange() {
        synchronized (this) {
            try {
                C8887n c8887n = this.mCallbacks;
                if (c8887n == null) {
                    return;
                }
                c8887n.m11704c(this, 0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void notifyPropertyChanged(int i10) {
        synchronized (this) {
            try {
                C8887n c8887n = this.mCallbacks;
                if (c8887n == null) {
                    return;
                }
                c8887n.m11704c(this, i10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.InterfaceC8879h
    public void removeOnPropertyChangedCallback(InterfaceC8879h.a aVar) {
        synchronized (this) {
            try {
                C8887n c8887n = this.mCallbacks;
                if (c8887n == null) {
                    return;
                }
                c8887n.m11707g(aVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
