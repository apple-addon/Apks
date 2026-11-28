package com.apple.android.music.viewmodel;

import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BasePropertiesChangeViewModelObserver<T> implements InterfaceC9141K<T> {
    private final InterfaceC9131C owner;

    public BasePropertiesChangeViewModelObserver(InterfaceC9131C interfaceC9131C) {
        this.owner = interfaceC9131C;
    }

    public InterfaceC9131C getOwner() {
        return this.owner;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(T t9) {
        onUpdate(t9);
    }

    public abstract void onUpdate(T t9);
}
