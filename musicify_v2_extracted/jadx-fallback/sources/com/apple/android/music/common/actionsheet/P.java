package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class P implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40838c;

    public /* synthetic */ P(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f40836a = r2
            r0.f40837b = r1
            r0.f40838c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            int r0 = r2.f40836a
            switch(r0) {
                case 0: goto L12;
                default: goto L5;
            }
        L5:
            r0 = 0
            java.lang.Object r1 = r2.f40837b
            com.apple.android.music.common.S0 r1 = (com.apple.android.music.common.S0) r1
            java.lang.Object r2 = r2.f40838c
            com.apple.android.music.model.BaseCollectionItemView r2 = (com.apple.android.music.model.BaseCollectionItemView) r2
            r1.z(r0, r3, r2)
            return
        L12:
            java.lang.Object r0 = r2.f40837b
            com.apple.android.music.common.actionsheet.M$a r0 = (com.apple.android.music.common.actionsheet.M.a) r0
            java.lang.Object r2 = r2.f40838c
            com.apple.android.music.common.actionsheet.PlaylistSortViewController r2 = (com.apple.android.music.common.actionsheet.PlaylistSortViewController) r2
            com.apple.android.music.common.actionsheet.PlaylistSortViewController.b(r0, r2, r3)
            return
    }
}
