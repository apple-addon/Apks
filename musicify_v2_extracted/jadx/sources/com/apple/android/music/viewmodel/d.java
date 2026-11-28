package com.apple.android.music.viewmodel;

import androidx.lifecycle.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface d {
    void clearAllObservers(C c10);

    void observeAttribute(int i10, BasePropertiesChangeViewModelObserver basePropertiesChangeViewModelObserver);

    void observeEvent(int i10, BasePropertiesChangeViewModelObserver basePropertiesChangeViewModelObserver);
}
