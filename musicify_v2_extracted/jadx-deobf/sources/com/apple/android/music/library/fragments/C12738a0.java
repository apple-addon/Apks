package com.apple.android.music.library.fragments;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.utils.C15557f1;
import p457W.C7296K;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12738a0 extends GridLayoutManager.AbstractC9388c {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C12735Y f45211e;

    public C12738a0(C12735Y c12735y) {
        this.f45211e = c12735y;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC9388c
    /* JADX INFO: renamed from: f */
    public final int mo13363f(int i10) {
        Context contextM15193a;
        C12735Y c12735y = this.f45211e;
        if (!c12735y.f45196T.mo24581t(i10)) {
            return 1;
        }
        if (c12735y.getContext() != null) {
            contextM15193a = c12735y.getContext();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            contextM15193a = AppleMusicApplication.C10541a.m15193a();
        }
        return C7296K.m9762e(33, contextM15193a, C15557f1.m19406j(contextM15193a));
    }
}
