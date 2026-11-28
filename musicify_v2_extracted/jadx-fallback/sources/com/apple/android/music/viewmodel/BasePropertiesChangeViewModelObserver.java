package com.apple.android.music.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BasePropertiesChangeViewModelObserver<T> implements androidx.lifecycle.K<T> {
    private final androidx.lifecycle.C owner;

    public BasePropertiesChangeViewModelObserver(androidx.lifecycle.C r1) {
            r0 = this;
            r0.<init>()
            r0.owner = r1
            return
    }

    public androidx.lifecycle.C getOwner() {
            r0 = this;
            androidx.lifecycle.C r0 = r0.owner
            return r0
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(T r1) {
            r0 = this;
            r0.onUpdate(r1)
            return
    }

    public abstract void onUpdate(T r1);
}
