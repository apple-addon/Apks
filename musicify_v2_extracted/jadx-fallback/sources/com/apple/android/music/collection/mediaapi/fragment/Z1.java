package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z1 implements androidx.recyclerview.widget.RecyclerView.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f39075a;

    public Z1(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f39075a = r1
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void a(androidx.recyclerview.widget.RecyclerView r1, android.view.MotionEvent r2) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final boolean c(androidx.recyclerview.widget.RecyclerView r2, android.view.MotionEvent r3) {
            r1 = this;
            java.lang.String r0 = "rv"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "e"
            kotlin.jvm.internal.l.g(r3, r2)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1 = r1.f39075a
            r1.dismissKeyboard()
            r1 = 0
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void e(boolean r1) {
            r0 = this;
            return
    }
}
