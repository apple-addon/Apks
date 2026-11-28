package com.apple.android.music.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class DisposableEventObservable<T> extends androidx.lifecycle.MutableLiveData<T> {


    public DisposableEventObservable() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.H
    public void observe(androidx.lifecycle.C r2, androidx.lifecycle.K<? super T> r3) {
            r1 = this;
            com.apple.android.music.viewmodel.DisposableEventObservable$1 r0 = new com.apple.android.music.viewmodel.DisposableEventObservable$1
            r0.<init>(r1, r3)
            super.observe(r2, r0)
            return
    }
}
