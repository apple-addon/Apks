package androidx.databinding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class a implements androidx.databinding.h {
    private transient androidx.databinding.n mCallbacks;

    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.databinding.h
    public void addOnPropertyChangedCallback(androidx.databinding.h.a r3) {
            r2 = this;
            monitor-enter(r2)
            androidx.databinding.n r0 = r2.mCallbacks     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L11
            androidx.databinding.n r0 = new androidx.databinding.n     // Catch: java.lang.Throwable -> Lf
            androidx.databinding.n$a r1 = androidx.databinding.n.f30592f     // Catch: java.lang.Throwable -> Lf
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lf
            r2.mCallbacks = r0     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r3 = move-exception
            goto L18
        L11:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            androidx.databinding.n r2 = r2.mCallbacks
            r2.a(r3)
            return
        L18:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r3
    }

    public void notifyChange() {
            r2 = this;
            monitor-enter(r2)
            androidx.databinding.n r0 = r2.mCallbacks     // Catch: java.lang.Throwable -> L7
            if (r0 != 0) goto L9
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7
            return
        L7:
            r0 = move-exception
            goto Lf
        L9:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7
            r1 = 0
            r0.c(r2, r1)
            return
        Lf:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7
            throw r0
    }

    public void notifyPropertyChanged(int r2) {
            r1 = this;
            monitor-enter(r1)
            androidx.databinding.n r0 = r1.mCallbacks     // Catch: java.lang.Throwable -> L7
            if (r0 != 0) goto L9
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
            return
        L7:
            r2 = move-exception
            goto Le
        L9:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
            r0.c(r1, r2)
            return
        Le:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
            throw r2
    }

    @Override // androidx.databinding.h
    public void removeOnPropertyChangedCallback(androidx.databinding.h.a r2) {
            r1 = this;
            monitor-enter(r1)
            androidx.databinding.n r0 = r1.mCallbacks     // Catch: java.lang.Throwable -> L7
            if (r0 != 0) goto L9
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
            return
        L7:
            r2 = move-exception
            goto Le
        L9:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
            r0.g(r2)
            return
        Le:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
            throw r2
    }
}
