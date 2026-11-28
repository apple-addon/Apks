package com.apple.android.music.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class FlatteningMediatorLiveData<T> extends androidx.lifecycle.MediatorLiveData<T> {
    androidx.lifecycle.H currentSource;

    public FlatteningMediatorLiveData() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.MediatorLiveData
    public <S> void addSource(androidx.lifecycle.H<S> r2, androidx.lifecycle.K<? super S> r3) {
            r1 = this;
            androidx.lifecycle.H r0 = r1.currentSource
            if (r0 == 0) goto L7
            r1.removeSource(r0)
        L7:
            super.addSource(r2, r3)
            r1.currentSource = r2
            return
    }

    @Override // androidx.lifecycle.MediatorLiveData
    public <S> void removeSource(androidx.lifecycle.H<S> r2) {
            r1 = this;
            androidx.lifecycle.H r0 = r1.currentSource
            if (r0 == 0) goto L7
            r0 = 0
            r1.currentSource = r0
        L7:
            super.removeSource(r2)
            return
    }
}
