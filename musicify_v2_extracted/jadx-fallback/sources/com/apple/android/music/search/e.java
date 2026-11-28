package com.apple.android.music.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements androidx.appcompat.widget.SearchView.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Xh.b f48835a;

    public e(Xh.b r1) {
            r0 = this;
            r0.<init>()
            r0.f48835a = r1
            return
    }

    @Override // androidx.appcompat.widget.SearchView.m
    public final boolean onQueryTextChange(java.lang.String r3) {
            r2 = this;
            Xh.b r2 = r2.f48835a
            boolean r0 = r2.p()
            r1 = 0
            if (r0 == 0) goto L11
            com.apple.android.music.search.f$a r0 = new com.apple.android.music.search.f$a
            r0.<init>(r3, r1)
            r2.c(r0)
        L11:
            return r1
    }

    @Override // androidx.appcompat.widget.SearchView.m
    public final boolean onQueryTextSubmit(java.lang.String r3) {
            r2 = this;
            com.apple.android.music.search.f$a r0 = new com.apple.android.music.search.f$a
            r1 = 1
            r0.<init>(r3, r1)
            Xh.b r2 = r2.f48835a
            r2.c(r0)
            r2 = 0
            return r2
    }
}
