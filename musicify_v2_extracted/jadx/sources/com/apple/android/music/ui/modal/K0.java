package com.apple.android.music.ui.modal;

import android.view.Window;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class K0 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Integer f50710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Window f50711b;

    public K0(Integer num, Window window) {
        this.f50710a = num;
        this.f50711b = window;
    }

    @Override // p506z0.Q
    public final void dispose() {
        Integer num = this.f50710a;
        if (num != null) {
            this.f50711b.setSoftInputMode(num.intValue());
        }
    }
}
