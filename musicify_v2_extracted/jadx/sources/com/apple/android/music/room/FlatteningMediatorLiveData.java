package com.apple.android.music.room;

import androidx.lifecycle.H;
import androidx.lifecycle.K;
import androidx.lifecycle.MediatorLiveData;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class FlatteningMediatorLiveData<T> extends MediatorLiveData<T> {
    H currentSource;

    @Override // androidx.lifecycle.MediatorLiveData
    public <S> void addSource(H<S> h3, K<? super S> k10) {
        H<S> h10 = this.currentSource;
        if (h10 != null) {
            removeSource(h10);
        }
        super.addSource(h3, k10);
        this.currentSource = h3;
    }

    @Override // androidx.lifecycle.MediatorLiveData
    public <S> void removeSource(H<S> h3) {
        if (this.currentSource != null) {
            this.currentSource = null;
        }
        super.removeSource(h3);
    }
}
