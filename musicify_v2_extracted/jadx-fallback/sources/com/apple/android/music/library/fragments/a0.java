package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 extends androidx.recyclerview.widget.GridLayoutManager.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.Y f43985e;

    public a0(com.apple.android.music.library.fragments.Y r1) {
            r0 = this;
            r0.f43985e = r1
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.c
    public final int f(int r2) {
            r1 = this;
            com.apple.android.music.library.fragments.Y r1 = r1.f43985e
            f9.c r0 = r1.f43970T
            boolean r2 = r0.t(r2)
            if (r2 == 0) goto L26
            android.content.Context r2 = r1.getContext()
            if (r2 == 0) goto L15
            android.content.Context r1 = r1.getContext()
            goto L1b
        L15:
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
        L1b:
            r2 = 33
            boolean r0 = com.apple.android.music.utils.f1.j(r1)
            int r1 = W.K.e(r2, r1, r0)
            return r1
        L26:
            r1 = 1
            return r1
    }
}
