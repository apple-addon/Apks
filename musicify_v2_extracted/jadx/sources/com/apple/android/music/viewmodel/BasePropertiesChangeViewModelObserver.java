package com.apple.android.music.viewmodel;

import androidx.lifecycle.C;
import androidx.lifecycle.K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BasePropertiesChangeViewModelObserver<T> implements K<T> {
    private final C owner;

    public BasePropertiesChangeViewModelObserver(C c10) {
        this.owner = c10;
    }

    public C getOwner() {
        return this.owner;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(T t9) {
        onUpdate(t9);
    }

    public abstract void onUpdate(T t9);
}
