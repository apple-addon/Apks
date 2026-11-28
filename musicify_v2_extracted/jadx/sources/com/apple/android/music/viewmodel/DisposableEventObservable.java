package com.apple.android.music.viewmodel;

import androidx.lifecycle.C;
import androidx.lifecycle.K;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class DisposableEventObservable<T> extends MutableLiveData<T> {
    @Override // androidx.lifecycle.H
    public void observe(C c10, final K<? super T> k10) {
        super.observe(c10, new K<T>() { // from class: com.apple.android.music.viewmodel.DisposableEventObservable.1
            @Override // androidx.lifecycle.K
            public void onChanged(T t9) {
                k10.onChanged(t9);
                DisposableEventObservable.this.removeObserver(this);
            }
        });
    }
}
