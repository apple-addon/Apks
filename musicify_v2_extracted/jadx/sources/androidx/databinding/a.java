package androidx.databinding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class a implements h {
    private transient n mCallbacks;

    @Override // androidx.databinding.h
    public void addOnPropertyChangedCallback(h.a aVar) {
        synchronized (this) {
            try {
                if (this.mCallbacks == null) {
                    this.mCallbacks = new n(n.f30592f);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.mCallbacks.a(aVar);
    }

    public void notifyChange() {
        synchronized (this) {
            try {
                n nVar = this.mCallbacks;
                if (nVar == null) {
                    return;
                }
                nVar.c(this, 0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void notifyPropertyChanged(int i10) {
        synchronized (this) {
            try {
                n nVar = this.mCallbacks;
                if (nVar == null) {
                    return;
                }
                nVar.c(this, i10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.h
    public void removeOnPropertyChangedCallback(h.a aVar) {
        synchronized (this) {
            try {
                n nVar = this.mCallbacks;
                if (nVar == null) {
                    return;
                }
                nVar.g(aVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
