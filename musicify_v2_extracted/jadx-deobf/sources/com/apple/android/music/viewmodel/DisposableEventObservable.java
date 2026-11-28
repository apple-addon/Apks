package com.apple.android.music.viewmodel;

import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class DisposableEventObservable<T> extends MutableLiveData<T> {
    @Override // androidx.lifecycle.AbstractC9138H
    public void observe(InterfaceC9131C interfaceC9131C, final InterfaceC9141K<? super T> interfaceC9141K) {
        super.observe(interfaceC9131C, new InterfaceC9141K<T>() { // from class: com.apple.android.music.viewmodel.DisposableEventObservable.1
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(T t9) {
                interfaceC9141K.onChanged(t9);
                DisposableEventObservable.this.removeObserver(this);
            }
        });
    }
}
