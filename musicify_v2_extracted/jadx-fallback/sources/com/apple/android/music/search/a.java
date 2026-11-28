package com.apple.android.music.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends A5.b {
    public final androidx.fragment.app.ComponentCallbacksC2867o l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f48828m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f48829n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f48830o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f48831p;

    public a(androidx.fragment.app.ComponentCallbacksC2867o r1, boolean r2, int r3, int r4, int r5) {
            r0 = this;
            r0.<init>(r1)
            r0.l = r1
            r0.f48828m = r2
            r0.f48829n = r3
            r0.f48830o = r4
            r0.f48831p = r5
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
            r0 = this;
            r0 = 2
            return r0
    }

    @Override // A5.b, androidx.recyclerview.widget.RecyclerView.f
    public final long e(int r1) {
            r0 = this;
            long r0 = (long) r1
            return r0
    }

    @Override // A5.b
    public final androidx.fragment.app.ComponentCallbacksC2867o y(int r4) {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "intent_key_library_add_music"
            boolean r2 = r3.f48828m
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "intent_key_playlist_edit_ongoing"
            int r2 = r3.f48829n
            r0.putInt(r1, r2)
            java.lang.String r1 = "intent_key_playlist_track_count"
            int r2 = r3.f48830o
            r0.putInt(r1, r2)
            java.lang.String r1 = "intent_key_fragments_to_pop"
            int r2 = r3.f48831p
            r0.putInt(r1, r2)
            androidx.fragment.app.o r3 = r3.l
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.f(r3, r0)
            if (r4 != 0) goto L2e
            com.apple.android.music.search.fragments.viewpager.b r3 = new com.apple.android.music.search.fragments.viewpager.b
            r3.<init>()
            goto L33
        L2e:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r3 = new com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment
            r3.<init>()
        L33:
            r3.setArguments(r0)
            return r3
    }
}
