package com.apple.android.music.library.fragments;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.utils.f1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 extends GridLayoutManager.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Y f43985e;

    public a0(Y y10) {
        this.f43985e = y10;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.c
    public final int f(int i10) {
        Context contextA;
        Y y10 = this.f43985e;
        if (!y10.f43970T.t(i10)) {
            return 1;
        }
        if (y10.getContext() != null) {
            contextA = y10.getContext();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            contextA = AppleMusicApplication.a.a();
        }
        return W.K.e(33, contextA, f1.j(contextA));
    }
}
