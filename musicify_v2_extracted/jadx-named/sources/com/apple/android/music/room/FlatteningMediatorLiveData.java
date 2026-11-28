package com.apple.android.music.room;

import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MediatorLiveData;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class FlatteningMediatorLiveData<T> extends MediatorLiveData<T> {
    AbstractC9138H currentSource;

    @Override // androidx.lifecycle.MediatorLiveData
    public <S> void addSource(AbstractC9138H<S> abstractC9138H, InterfaceC9141K<? super S> interfaceC9141K) {
        AbstractC9138H<S> abstractC9138H2 = this.currentSource;
        if (abstractC9138H2 != null) {
            removeSource(abstractC9138H2);
        }
        super.addSource(abstractC9138H, interfaceC9141K);
        this.currentSource = abstractC9138H;
    }

    @Override // androidx.lifecycle.MediatorLiveData
    public <S> void removeSource(AbstractC9138H<S> abstractC9138H) {
        if (this.currentSource != null) {
            this.currentSource = null;
        }
        super.removeSource(abstractC9138H);
    }
}
